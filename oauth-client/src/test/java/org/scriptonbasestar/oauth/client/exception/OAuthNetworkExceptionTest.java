package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthNetworkException
 */
@DisplayName("OAuthNetworkException 테스트")
class OAuthNetworkExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "Network connection failed: timeout";

		// When
		OAuthNetworkException exception = new OAuthNetworkException(message);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지: 네트워크 오류)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new java.io.IOException("Connection reset");

		// When
		OAuthNetworkException exception = new OAuthNetworkException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("네트워크 오류");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "Failed to connect to OAuth server: host unreachable";
		Throwable cause = new java.net.UnknownHostException("oauth.example.com");

		// When
		OAuthNetworkException exception = new OAuthNetworkException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: OAuthException을 확장함")
	void inheritance_extendsOAuthException() {
		// Given
		OAuthNetworkException exception = new OAuthNetworkException("test");

		// Then
		assertThat(exception).isInstanceOf(OAuthException.class);
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("final class: 하위 클래스 생성 불가")
	void finalClass_cannotBeSubclassed() {
		// Given
		Class<?> clazz = OAuthNetworkException.class;

		// Then - final class는 상속 불가
		assertThat(java.lang.reflect.Modifier.isFinal(clazz.getModifiers())).isTrue();
	}
}
