package org.scriptonbasestar.oauth.core.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.util.OAuthEncodeUtil;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author archmagece
 * @since 2016-10-26 14
 */
@DisplayName("OAuthEncodeUtil 테스트")
class OAuthEncodeUtilTest {

	@Test
	void encode_withSimpleString_shouldReturnSameString() {
		String result = OAuthEncodeUtil.encode("test");
		assertThat(result).isEqualTo("test");
	}

	@Test
	void encode_withSpaces_shouldEncodeSpaces() {
		String result = OAuthEncodeUtil.encode("hello world");
		assertThat(result).isEqualTo("hello+world");
	}

	@Test
	void encode_withSpecialCharacters_shouldEncodeSpecialChars() {
		String result = OAuthEncodeUtil.encode("test@example.com");
		assertThat(result).isEqualTo("test%40example.com");
	}

	@Test
	void encode_withKoreanCharacters_shouldEncodeKorean() {
		String result = OAuthEncodeUtil.encode("테스트");
		assertThat(result).isNotEmpty();
		assertThat(result).contains("%");
	}

	@Test
	void encode_withMultipleSpecialChars_shouldEncodeAll() {
		String result = OAuthEncodeUtil.encode("a=b&c=d");
		assertThat(result).isEqualTo("a%3Db%26c%3Dd");
	}

	@Test
	void encodeArray_withSimpleStrings_shouldReturnSameArray() {
		String[] input = {"test1", "test2", "test3"};
		String[] result = OAuthEncodeUtil.encodeArray(input);
		assertThat(result).containsExactly("test1", "test2", "test3");
	}

	@Test
	void encodeArray_withSpecialCharacters_shouldEncodeAll() {
		String[] input = {"hello world", "test@example.com", "a=b"};
		String[] result = OAuthEncodeUtil.encodeArray(input);
		assertThat(result).containsExactly("hello+world", "test%40example.com", "a%3Db");
	}

	@Test
	void encodeArray_withEmptyArray_shouldReturnEmptyArray() {
		String[] input = new String[0];
		String[] result = OAuthEncodeUtil.encodeArray(input);
		assertThat(result).isEmpty();
	}

	@Test
	@DisplayName("생성자: 유틸리티 클래스 인스턴스화 방지")
	void constructor_utilityClass_throwsAssertionError() {
		assertThatThrownBy(() -> {
			var constructor = OAuthEncodeUtil.class.getDeclaredConstructor();
			constructor.setAccessible(true);
			constructor.newInstance();
		})
			.hasCauseInstanceOf(AssertionError.class)
			.hasRootCauseMessage("Utility class should not be instantiated");
	}

	@Test
	@DisplayName("encode: 빈 문자열 인코딩")
	void encode_withEmptyString_shouldReturnEmptyString() {
		String result = OAuthEncodeUtil.encode("");
		assertThat(result).isEmpty();
	}

	@Test
	@DisplayName("encode: URL 안전하지 않은 문자들 인코딩")
	void encode_withUrlUnsafeCharacters_shouldEncodeAll() {
		// Given - URLEncoder는 application/x-www-form-urlencoded 스펙 따름
		String input = "!();:@&=+$,/?#[]";

		// When
		String result = OAuthEncodeUtil.encode(input);

		// Then - 특수문자가 %XX 형식으로 인코딩됨
		assertThat(result).contains("%");
		assertThat(result).doesNotContain("!");
		assertThat(result).doesNotContain("(");
		assertThat(result).doesNotContain("@");
		assertThat(result).doesNotContain("#");
		assertThat(result).doesNotContain("[");
	}

	@Test
	@DisplayName("encode: 퍼센트 문자 자체도 인코딩")
	void encode_withPercentCharacter_shouldEncodePercent() {
		String result = OAuthEncodeUtil.encode("100%");
		assertThat(result).isEqualTo("100%25");
	}

	@Test
	@DisplayName("encodeArray: 단일 요소 배열")
	void encodeArray_withSingleElement_shouldReturnSingleEncodedElement() {
		String[] input = {"hello world"};
		String[] result = OAuthEncodeUtil.encodeArray(input);
		assertThat(result).hasSize(1);
		assertThat(result[0]).isEqualTo("hello+world");
	}

	@Test
	@DisplayName("encodeArray: null 요소 없이 모두 인코딩")
	void encodeArray_preservesArrayLength() {
		String[] input = {"a", "b", "c", "d", "e"};
		String[] result = OAuthEncodeUtil.encodeArray(input);
		assertThat(result).hasSize(5);
		assertThat(result).containsExactly("a", "b", "c", "d", "e");
	}
}
