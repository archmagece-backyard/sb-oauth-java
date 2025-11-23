package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthAuthException
 */
@DisplayName("OAuthAuthException 테스트")
class OAuthAuthExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "Authentication failed: invalid credentials";

		// When
		OAuthAuthException exception = new OAuthAuthException(message);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지: 인증/권한 오류)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new SecurityException("Access denied");

		// When
		OAuthAuthException exception = new OAuthAuthException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("인증/권한 오류");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "OAuth authentication failed: token expired";
		Throwable cause = new IllegalStateException("Token validation error");

		// When
		OAuthAuthException exception = new OAuthAuthException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: OAuthException을 확장함")
	void inheritance_extendsOAuthException() {
		// Given
		OAuthAuthException exception = new OAuthAuthException("test");

		// Then
		assertThat(exception).isInstanceOf(OAuthException.class);
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("final class: 하위 클래스 생성 불가")
	void finalClass_cannotBeSubclassed() {
		// Given
		Class<?> clazz = OAuthAuthException.class;

		// Then - final class는 상속 불가
		assertThat(java.lang.reflect.Modifier.isFinal(clazz.getModifiers())).isTrue();
	}
}
