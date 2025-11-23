package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthInitException
 */
@DisplayName("OAuthInitException 테스트")
class OAuthInitExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "Initialization failed: missing configuration";

		// When
		OAuthInitException exception = new OAuthInitException(message);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지: 초기화 실패)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new IllegalStateException("Invalid state");

		// When
		OAuthInitException exception = new OAuthInitException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("초기화 실패");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "OAuth client initialization failed: invalid credentials";
		Throwable cause = new NullPointerException("Client ID is null");

		// When
		OAuthInitException exception = new OAuthInitException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: OAuthException을 확장함")
	void inheritance_extendsOAuthException() {
		// Given
		OAuthInitException exception = new OAuthInitException("test");

		// Then
		assertThat(exception).isInstanceOf(OAuthException.class);
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("final class: 하위 클래스 생성 불가")
	void finalClass_cannotBeSubclassed() {
		// Given
		Class<?> clazz = OAuthInitException.class;

		// Then - final class는 상속 불가
		assertThat(java.lang.reflect.Modifier.isFinal(clazz.getModifiers())).isTrue();
	}
}
