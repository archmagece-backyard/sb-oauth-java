package org.scriptonbasestar.oauth.client.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HexFormat;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test class for SBStringDigestUtil
 */
@DisplayName("SBStringDigestUtil 테스트")
class SBStringDigestUtilTest {

  @Test
  void md5_shouldReturnCorrectHash() {
    byte[] result = SBStringDigestUtil.md5("test");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(16); // MD5 produces 16 bytes
  }

  @Test
  void md5_withEmptyString_shouldReturnHash() {
    byte[] result = SBStringDigestUtil.md5("");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(16);
  }

  @Test
  void sha1_shouldReturnCorrectHash() {
    byte[] result = SBStringDigestUtil.sha1("test");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(20); // SHA-1 produces 20 bytes
  }

  @Test
  void sha1_withEmptyString_shouldReturnHash() {
    byte[] result = SBStringDigestUtil.sha1("");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(20);
  }

  @Test
  void sha256_shouldReturnCorrectHash() {
    byte[] result = SBStringDigestUtil.sha256("test");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(32); // SHA-256 produces 32 bytes
  }

  @Test
  void sha256_withEmptyString_shouldReturnHash() {
    byte[] result = SBStringDigestUtil.sha256("");

    assertThat(result).isNotNull();
    assertThat(result).hasSize(32);
  }

  @Test
  void md5_shouldProduceConsistentResults() {
    byte[] result1 = SBStringDigestUtil.md5("hello");
    byte[] result2 = SBStringDigestUtil.md5("hello");

    assertThat(result1).isEqualTo(result2);
  }

  @Test
  void sha1_shouldProduceConsistentResults() {
    byte[] result1 = SBStringDigestUtil.sha1("hello");
    byte[] result2 = SBStringDigestUtil.sha1("hello");

    assertThat(result1).isEqualTo(result2);
  }

  @Test
  void sha256_shouldProduceConsistentResults() {
    byte[] result1 = SBStringDigestUtil.sha256("hello");
    byte[] result2 = SBStringDigestUtil.sha256("hello");

    assertThat(result1).isEqualTo(result2);
  }

  @Test
  void differentInputs_shouldProduceDifferentHashes() {
    byte[] md5Result1 = SBStringDigestUtil.md5("test1");
    byte[] md5Result2 = SBStringDigestUtil.md5("test2");

    assertThat(md5Result1).isNotEqualTo(md5Result2);
  }

  @Test
  @DisplayName("생성자: 유틸리티 클래스 인스턴스화 방지")
  void constructor_utilityClass_throwsAssertionError() {
    assertThatThrownBy(() -> {
      var constructor = SBStringDigestUtil.class.getDeclaredConstructor();
      constructor.setAccessible(true);
      constructor.newInstance();
    })
      .hasCauseInstanceOf(AssertionError.class)
      .hasRootCauseMessage("Utility class should not be instantiated");
  }

  @Test
  @DisplayName("MD5: 알려진 해시 값 검증")
  void md5_withKnownInput_producesKnownHash() {
    // Given - "test" 문자열의 알려진 MD5 해시
    String input = "test";
    String expectedHashHex = "098f6bcd4621d373cade4e832627b4f6";

    // When
    byte[] result = SBStringDigestUtil.md5(input);
    String actualHashHex = HexFormat.of().formatHex(result);

    // Then
    assertThat(actualHashHex).isEqualTo(expectedHashHex);
  }

  @Test
  @DisplayName("SHA-1: 알려진 해시 값 검증")
  void sha1_withKnownInput_producesKnownHash() {
    // Given - "test" 문자열의 알려진 SHA-1 해시
    String input = "test";
    String expectedHashHex = "a94a8fe5ccb19ba61c4c0873d391e987982fbbd3";

    // When
    byte[] result = SBStringDigestUtil.sha1(input);
    String actualHashHex = HexFormat.of().formatHex(result);

    // Then
    assertThat(actualHashHex).isEqualTo(expectedHashHex);
  }

  @Test
  @DisplayName("SHA-256: 알려진 해시 값 검증")
  void sha256_withKnownInput_producesKnownHash() {
    // Given - "test" 문자열의 알려진 SHA-256 해시
    String input = "test";
    String expectedHashHex = "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08";

    // When
    byte[] result = SBStringDigestUtil.sha256(input);
    String actualHashHex = HexFormat.of().formatHex(result);

    // Then
    assertThat(actualHashHex).isEqualTo(expectedHashHex);
  }

  @Test
  @DisplayName("UTF-8: 한글 문자열 해시 처리")
  void md5_withKoreanCharacters_handlesUtf8Correctly() {
    // Given
    String koreanText = "안녕하세요";

    // When
    byte[] result = SBStringDigestUtil.md5(koreanText);

    // Then - UTF-8로 인코딩되어 일관된 결과 생성
    assertThat(result).isNotNull();
    assertThat(result).hasSize(16);

    // Same input produces same output
    byte[] result2 = SBStringDigestUtil.md5(koreanText);
    assertThat(result).isEqualTo(result2);
  }

  @Test
  @DisplayName("UTF-8: 이모지 문자열 해시 처리")
  void sha256_withEmojiCharacters_handlesUtf8Correctly() {
    // Given
    String emojiText = "Hello 👋 World 🌍";

    // When
    byte[] result = SBStringDigestUtil.sha256(emojiText);

    // Then
    assertThat(result).isNotNull();
    assertThat(result).hasSize(32);

    // Consistency check
    byte[] result2 = SBStringDigestUtil.sha256(emojiText);
    assertThat(result).isEqualTo(result2);
  }
}
