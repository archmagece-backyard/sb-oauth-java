package org.scriptonbasestar.oauth.client.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test class for Preconditions utility
 */
@DisplayName("Preconditions 테스트")
class PreconditionsTest {

	@Test
	@DisplayName("생성자: 유틸리티 클래스 인스턴스화 방지")
	void constructor_utilityClass_throwsAssertionError() {
		assertThatThrownBy(() -> {
			var constructor = Preconditions.class.getDeclaredConstructor();
			constructor.setAccessible(true);
			constructor.newInstance();
		})
			.hasCauseInstanceOf(AssertionError.class)
			.hasRootCauseMessage("Utility class should not be instantiated");
	}

	@Test
	@DisplayName("notNull: 유효한 값 반환")
	void notNull_withValidValue_shouldReturnValue() {
		String value = "test";
		String result = Preconditions.notNull(value, "value must not be null");
		assertThat(result).isEqualTo("test");
	}

	@Test
	@DisplayName("notNull: null 값 예외 발생")
	void notNull_withNullValue_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notNull(null, "value must not be null"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("value must not be null");
	}

	@Test
	@DisplayName("notEmptyString: 유효한 문자열 반환")
	void notEmptyString_withValidString_shouldReturnString() {
		String value = "test";
		String result = Preconditions.notEmptyString(value, "string must not be empty");
		assertThat(result).isEqualTo("test");
	}

	@Test
	@DisplayName("notEmptyString: null 문자열 예외 발생")
	void notEmptyString_withNullString_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notEmptyString(null, "string must not be empty"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("string must not be empty");
	}

	@Test
	@DisplayName("notEmptyString: 빈 문자열 예외 발생")
	void notEmptyString_withEmptyString_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notEmptyString("", "string must not be empty"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("string must not be empty");
	}

	@Test
	@DisplayName("notBlank: 유효한 문자열 반환")
	void notBlank_withValidString_shouldReturnString() {
		String value = "test";
		String result = Preconditions.notBlank(value, "string must not be blank");
		assertThat(result).isEqualTo("test");
	}

	@Test
	@DisplayName("notBlank: null 문자열 예외 발생")
	void notBlank_withNullString_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notBlank(null, "string must not be blank"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("string must not be blank");
	}

	@Test
	@DisplayName("notBlank: 공백 문자열 예외 발생")
	void notBlank_withBlankString_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notBlank("   ", "string must not be blank"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("string must not be blank");
	}

	@Test
	@DisplayName("notEmpty: 유효한 배열 반환")
	void notEmpty_withValidArray_shouldReturnArray() {
		String[] array = {"test1", "test2"};
		String[] result = Preconditions.notEmpty(array, "array must not be empty");
		assertThat(result).containsExactly("test1", "test2");
	}

	@Test
	@DisplayName("notEmpty: null 배열 예외 발생")
	void notEmpty_withNullArray_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.notEmpty(null, "array must not be empty"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("array must not be empty");
	}

	@Test
	@DisplayName("notEmpty: 빈 배열 예외 발생")
	void notEmpty_withEmptyArray_shouldThrowException() {
		String[] emptyArray = new String[0];
		assertThatThrownBy(() -> Preconditions.notEmpty(emptyArray, "array must not be empty"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("array must not be empty");
	}

	@Test
	@DisplayName("customPattern: 패턴 일치 문자열 반환")
	void customPattern_withMatchingString_shouldReturnString() {
		String email = "test@example.com";
		String pattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		String result = Preconditions.customPattern(email, pattern, "invalid email");
		assertThat(result).isEqualTo("test@example.com");
	}

	@Test
	@DisplayName("customPattern: 패턴 불일치 예외 발생")
	void customPattern_withNonMatchingString_shouldThrowException() {
		String invalid = "not-an-email";
		String pattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		assertThatThrownBy(() -> Preconditions.customPattern(invalid, pattern, "invalid email"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("invalid email");
	}

	@Test
	@DisplayName("customPattern: null 문자열 예외 발생")
	void customPattern_withNullString_shouldThrowException() {
		String pattern = "^test$";
		assertThatThrownBy(() -> Preconditions.customPattern(null, pattern, "string must not be null"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("string must not be null");
	}

	@Test
	@DisplayName("validUrl: 유효한 HTTP URL 반환")
	void validUrl_withValidHttpUrl_shouldReturnUrl() {
		String url = "http://example.com/path";
		String result = Preconditions.validUrl(url, "invalid URL");
		assertThat(result).isEqualTo(url);
	}

	@Test
	@DisplayName("validUrl: 유효한 HTTPS URL 반환")
	void validUrl_withValidHttpsUrl_shouldReturnUrl() {
		String url = "https://example.com:8080/path";
		String result = Preconditions.validUrl(url, "invalid URL");
		assertThat(result).isEqualTo(url);
	}

	@Test
	@DisplayName("validUrl: 잘못된 URL 예외 발생")
	void validUrl_withInvalidUrl_shouldThrowException() {
		String invalid = "not-a-url";
		assertThatThrownBy(() -> Preconditions.validUrl(invalid, "invalid URL"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("invalid URL");
	}

	@Test
	@DisplayName("validUrl: FTP URL 예외 발생 (HTTP/HTTPS만 허용)")
	void validUrl_withFtpUrl_shouldThrowException() {
		String ftpUrl = "ftp://example.com/path";
		assertThatThrownBy(() -> Preconditions.validUrl(ftpUrl, "invalid URL"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("invalid URL");
	}

	@Test
	@DisplayName("validUrl: null URL 예외 발생")
	void validUrl_withNullUrl_shouldThrowException() {
		assertThatThrownBy(() -> Preconditions.validUrl(null, "URL must not be null"))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("URL must not be null");
	}
}
