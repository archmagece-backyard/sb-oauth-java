package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthParamException
 */
@DisplayName("OAuthParamException 테스트")
class OAuthParamExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "Invalid parameter: client_id is required";

		// When
		OAuthParamException exception = new OAuthParamException(message);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지: 파라미터 오류)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new IllegalArgumentException("Missing required field");

		// When
		OAuthParamException exception = new OAuthParamException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("파라미터 오류");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "Parameter validation failed: redirect_uri is invalid";
		Throwable cause = new IllegalArgumentException("Malformed URL");

		// When
		OAuthParamException exception = new OAuthParamException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: OAuthException을 확장함")
	void inheritance_extendsOAuthException() {
		// Given
		OAuthParamException exception = new OAuthParamException("test");

		// Then
		assertThat(exception).isInstanceOf(OAuthException.class);
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("final class: 하위 클래스 생성 불가")
	void finalClass_cannotBeSubclassed() throws NoSuchMethodException {
		// Given
		Class<?> clazz = OAuthParamException.class;

		// Then - final class는 상속 불가
		assertThat(java.lang.reflect.Modifier.isFinal(clazz.getModifiers())).isTrue();
	}
}
