package org.scriptonbasestar.oauth.client.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.google.gson.Gson;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test class for SBSingleInstances utility
 */
@DisplayName("SBSingleInstances 테스트")
class SBSingleInstancesTest {

	@Test
	@DisplayName("getObjectMapper: 항상 동일한 인스턴스 반환")
	void getObjectMapper_returnsSameInstance() {
		// When
		ObjectMapper mapper1 = SBSingleInstances.getObjectMapper();
		ObjectMapper mapper2 = SBSingleInstances.getObjectMapper();

		// Then
		assertThat(mapper1).isNotNull();
		assertThat(mapper1).isSameAs(mapper2);
	}

	@Test
	@DisplayName("getObjectMapper: snake_case 네이밍 전략 설정됨")
	void getObjectMapper_configuredWithSnakeCaseNaming() {
		// When
		ObjectMapper mapper = SBSingleInstances.getObjectMapper();

		// Then
		assertThat(mapper.getPropertyNamingStrategy())
			.isInstanceOf(PropertyNamingStrategies.SnakeCaseStrategy.class);
	}

	@Test
	@DisplayName("getObjectMapper: Enum 직렬화 시 소문자로 변환")
	void getObjectMapper_serializesEnumAsLowercase() throws Exception {
		// Given
		ObjectMapper mapper = SBSingleInstances.getObjectMapper();
		TestEnum testEnum = TestEnum.TEST_VALUE;

		// When
		String json = mapper.writeValueAsString(testEnum);

		// Then
		assertThat(json).isEqualTo("\"test_value\"");
	}

	@Test
	@DisplayName("getObjectMapper: Enum 역직렬화 시 대소문자 무시")
	void getObjectMapper_deserializesEnumCaseInsensitive() throws Exception {
		// Given
		ObjectMapper mapper = SBSingleInstances.getObjectMapper();

		// When - 소문자 입력
		TestEnum result1 = mapper.readValue("\"test_value\"", TestEnum.class);
		// When - 대문자 입력
		TestEnum result2 = mapper.readValue("\"TEST_VALUE\"", TestEnum.class);
		// When - 혼합 케이스 입력
		TestEnum result3 = mapper.readValue("\"Test_Value\"", TestEnum.class);

		// Then
		assertThat(result1).isEqualTo(TestEnum.TEST_VALUE);
		assertThat(result2).isEqualTo(TestEnum.TEST_VALUE);
		assertThat(result3).isEqualTo(TestEnum.TEST_VALUE);
	}

	@Test
	@DisplayName("getGson: 항상 동일한 인스턴스 반환")
	void getGson_returnsSameInstance() {
		// When
		Gson gson1 = SBSingleInstances.getGson();
		Gson gson2 = SBSingleInstances.getGson();

		// Then
		assertThat(gson1).isNotNull();
		assertThat(gson1).isSameAs(gson2);
	}

	@Test
	@DisplayName("생성자: 유틸리티 클래스 인스턴스화 방지")
	void constructor_utilityClass_throwsAssertionError() {
		// When & Then
		assertThatThrownBy(() -> {
			var constructor = SBSingleInstances.class.getDeclaredConstructor();
			constructor.setAccessible(true);
			constructor.newInstance();
		})
			.hasCauseInstanceOf(AssertionError.class)
			.hasRootCauseMessage("Utility class should not be instantiated");
	}

	@Test
	@DisplayName("getObjectMapper: 멀티스레드 환경에서 동일 인스턴스 반환")
	void getObjectMapper_threadSafe_returnsSameInstance() throws InterruptedException {
		// Given
		int threadCount = 10;
		ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
		CountDownLatch latch = new CountDownLatch(threadCount);
		AtomicReference<ObjectMapper> firstMapper = new AtomicReference<>();

		// When - 여러 스레드에서 동시에 getObjectMapper 호출
		for (int i = 0; i < threadCount; i++) {
			executorService.submit(() -> {
				try {
					ObjectMapper mapper = SBSingleInstances.getObjectMapper();
					firstMapper.compareAndSet(null, mapper);
					assertThat(mapper).isSameAs(firstMapper.get());
				} finally {
					latch.countDown();
				}
			});
		}

		// Then
		assertThat(latch.await(5, TimeUnit.SECONDS)).isTrue();
		executorService.shutdown();
	}

	@Test
	@DisplayName("getGson: 멀티스레드 환경에서 동일 인스턴스 반환")
	void getGson_threadSafe_returnsSameInstance() throws InterruptedException {
		// Given
		int threadCount = 10;
		ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
		CountDownLatch latch = new CountDownLatch(threadCount);
		AtomicReference<Gson> firstGson = new AtomicReference<>();

		// When - 여러 스레드에서 동시에 getGson 호출
		for (int i = 0; i < threadCount; i++) {
			executorService.submit(() -> {
				try {
					Gson gson = SBSingleInstances.getGson();
					firstGson.compareAndSet(null, gson);
					assertThat(gson).isSameAs(firstGson.get());
				} finally {
					latch.countDown();
				}
			});
		}

		// Then
		assertThat(latch.await(5, TimeUnit.SECONDS)).isTrue();
		executorService.shutdown();
	}

	/**
	 * Test enum for serialization/deserialization testing
	 */
	private enum TestEnum {
		TEST_VALUE,
		ANOTHER_VALUE
	}
}
