package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthParsingException
 */
@DisplayName("OAuthParsingException 테스트")
class OAuthParsingExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "Failed to parse JSON response";

		// When
		OAuthParsingException exception = new OAuthParsingException(message);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지: 파싱 오류)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new com.fasterxml.jackson.core.JsonParseException(null, "Unexpected character");

		// When
		OAuthParsingException exception = new OAuthParsingException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("파싱 오류");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "Cannot parse OAuth token response";
		Throwable cause = new IllegalArgumentException("Invalid JSON format");

		// When
		OAuthParsingException exception = new OAuthParsingException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: OAuthException을 확장함")
	void inheritance_extendsOAuthException() {
		// Given
		OAuthParsingException exception = new OAuthParsingException("test");

		// Then
		assertThat(exception).isInstanceOf(OAuthException.class);
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("final class: 하위 클래스 생성 불가")
	void finalClass_cannotBeSubclassed() {
		// Given
		Class<?> clazz = OAuthParsingException.class;

		// Then - final class는 상속 불가
		assertThat(java.lang.reflect.Modifier.isFinal(clazz.getModifiers())).isTrue();
	}
}
