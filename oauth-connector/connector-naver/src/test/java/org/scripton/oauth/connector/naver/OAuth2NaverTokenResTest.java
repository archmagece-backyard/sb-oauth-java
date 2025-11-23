package org.scripton.oauth.connector.naver;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.AccessTokenType;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OAuth2NaverTokenRes 테스트")
class OAuth2NaverTokenResTest {

    @Test
    @DisplayName("생성: 모든 필드로 TokenRes 생성 성공")
    void constructor_WithAllFields_CreatesTokenRes() {
        // When
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "naver-access-token-xyz",
                AccessTokenType.BEARER,
                "naver-refresh-token-abc",
                3600L,
                null,
                null,
                null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isEqualTo("naver-access-token-xyz");
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(tokenRes.refreshToken()).isEqualTo("naver-refresh-token-abc");
        assertThat(tokenRes.expiresIn()).isEqualTo(3600L);
    }

    @Test
    @DisplayName("생성: result 필드 포함 (revoke 응답용)")
    void constructor_IncludesResultField() {
        // Given - Naver returns "success" on successful revocation
        // When
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                null, null, null, null,
                "success", null, null
        );

        // Then
        assertThat(tokenRes.result()).isEqualTo("success");
    }

    @Test
    @DisplayName("생성: error 필드 포함 (에러 응답용)")
    void constructor_IncludesErrorFields() {
        // Given - Naver returns error and error_description on failures
        // When
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                null, null, null, null,
                null, "invalid_request", "The request is missing a required parameter"
        );

        // Then
        assertThat(tokenRes.error()).isEqualTo("invalid_request");
        assertThat(tokenRes.errorDescription()).isEqualTo("The request is missing a required parameter");
    }

    @Test
    @DisplayName("getAccessToken: TokenPack 인터페이스 구현 검증")
    void getAccessToken_ReturnsTokenString() {
        // Given
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "naver-token-value", AccessTokenType.BEARER, "refresh-token",
                3600L, null, null, null
        );

        // When
        String accessToken = tokenRes.getAccessToken();

        // Then
        assertThat(accessToken).isNotNull();
        assertThat(accessToken).isEqualTo("naver-token-value");
    }

    @Test
    @DisplayName("getRefreshToken: TokenPack 인터페이스 구현 검증")
    void getRefreshToken_ReturnsTokenString() {
        // Given
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "access-token", AccessTokenType.BEARER, "naver-refresh-value",
                3600L, null, null, null
        );

        // When
        String refreshToken = tokenRes.getRefreshToken();

        // Then
        assertThat(refreshToken).isNotNull();
        assertThat(refreshToken).isEqualTo("naver-refresh-value");
    }

    @Test
    @DisplayName("getRefreshToken: refresh token이 null인 경우 null 반환")
    void getRefreshToken_WithNullRefreshToken_ReturnsNull() {
        // Given
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "access-token", AccessTokenType.BEARER, null,
                3600L, null, null, null
        );

        // When
        String refreshToken = tokenRes.getRefreshToken();

        // Then
        assertThat(refreshToken).isNull();
    }

    @Test
    @DisplayName("equals: 동일한 필드 값으로 생성된 객체는 동등")
    void equals_WithSameValues_ReturnsTrue() {
        // Given
        OAuth2NaverTokenRes tokenRes1 = new OAuth2NaverTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                null, null, null
        );
        OAuth2NaverTokenRes tokenRes2 = new OAuth2NaverTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                null, null, null
        );

        // When & Then
        assertThat(tokenRes1).isEqualTo(tokenRes2);
        assertThat(tokenRes1.hashCode()).isEqualTo(tokenRes2.hashCode());
    }

    @Test
    @DisplayName("toString: 모든 필드 값 포함")
    void toString_ContainsAllFields() {
        // Given
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "access-token-xyz", AccessTokenType.BEARER, "refresh-token-abc",
                3600L, null, null, null
        );

        // When
        String result = tokenRes.toString();

        // Then
        assertThat(result).contains("access-token-xyz");
        assertThat(result).contains("BEARER");
        assertThat(result).contains("refresh-token-abc");
        assertThat(result).contains("3600");
    }

    @Test
    @DisplayName("record: 불변성 검증")
    void record_IsImmutable() {
        // Given
        OAuth2NaverTokenRes tokenRes = new OAuth2NaverTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                null, null, null
        );

        // When - Record는 불변이므로 필드 변경 불가능
        String accessTokenBefore = tokenRes.accessToken();
        Long expiresInBefore = tokenRes.expiresIn();

        // Then - 동일한 값 반환 (불변성 보장)
        assertThat(tokenRes.accessToken()).isSameAs(accessTokenBefore);
        assertThat(tokenRes.expiresIn()).isEqualTo(expiresInBefore);
    }
}
