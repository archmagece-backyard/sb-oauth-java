package org.scripton.oauth.connector.kakao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.AccessTokenType;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OAuth2KakaoTokenRes 테스트")
class OAuth2KakaoTokenResTest {

    @Test
    @DisplayName("생성: 모든 필드로 TokenRes 생성 성공")
    void constructor_WithAllFields_CreatesTokenRes() {
        // When
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "kakao-access-token-xyz",
                7200L,
                AccessTokenType.BEARER,
                "kakao-refresh-token-abc",
                5184000L,  // Kakao-specific: refreshTokenExpiresIn (60 days)
                "profile_nickname account_email"
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isEqualTo("kakao-access-token-xyz");
        assertThat(tokenRes.expiresIn()).isEqualTo(7200L);
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(tokenRes.refreshToken()).isEqualTo("kakao-refresh-token-abc");
        assertThat(tokenRes.refreshTokenExpiresIn()).isEqualTo(5184000L);
        assertThat(tokenRes.scope()).isEqualTo("profile_nickname account_email");
    }

    @Test
    @DisplayName("생성: refreshTokenExpiresIn 필드 포함 (Kakao 특성)")
    void constructor_IncludesRefreshTokenExpiresIn() {
        // Given - Kakao includes refreshTokenExpiresIn field (60 days = 5184000 seconds)
        Long refreshTokenExpiresIn = 5184000L;

        // When
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "access-token", 7200L, AccessTokenType.BEARER,
                "refresh-token", refreshTokenExpiresIn, "scope"
        );

        // Then
        assertThat(tokenRes.refreshTokenExpiresIn()).isEqualTo(refreshTokenExpiresIn);
    }

    @Test
    @DisplayName("생성: null 값으로 TokenRes 생성 가능")
    void constructor_WithNullValues_CreatesTokenRes() {
        // When
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                null, null, null, null, null, null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isNull();
        assertThat(tokenRes.expiresIn()).isNull();
        assertThat(tokenRes.tokenType()).isNull();
        assertThat(tokenRes.refreshToken()).isNull();
        assertThat(tokenRes.refreshTokenExpiresIn()).isNull();
        assertThat(tokenRes.scope()).isNull();
    }

    @Test
    @DisplayName("getAccessToken: TokenPack 인터페이스 구현 검증")
    void getAccessToken_ReturnsTokenString() {
        // Given
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "kakao-token-value",
                7200L,
                AccessTokenType.BEARER,
                "refresh-token",
                5184000L,
                "scope"
        );

        // When
        String accessToken = tokenRes.getAccessToken();

        // Then
        assertThat(accessToken).isNotNull();
        assertThat(accessToken).isEqualTo("kakao-token-value");
    }

    @Test
    @DisplayName("getRefreshToken: TokenPack 인터페이스 구현 검증")
    void getRefreshToken_ReturnsTokenString() {
        // Given
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "access-token",
                7200L,
                AccessTokenType.BEARER,
                "kakao-refresh-value",
                5184000L,
                "scope"
        );

        // When
        String refreshToken = tokenRes.getRefreshToken();

        // Then
        assertThat(refreshToken).isNotNull();
        assertThat(refreshToken).isEqualTo("kakao-refresh-value");
    }

    @Test
    @DisplayName("getRefreshToken: refresh token이 null인 경우 null 반환")
    void getRefreshToken_WithNullRefreshToken_ReturnsNull() {
        // Given
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "access-token", 7200L, AccessTokenType.BEARER,
                null, null, "scope"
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
        OAuth2KakaoTokenRes tokenRes1 = new OAuth2KakaoTokenRes(
                "token", 7200L, AccessTokenType.BEARER,
                "refresh", 5184000L, "scope"
        );
        OAuth2KakaoTokenRes tokenRes2 = new OAuth2KakaoTokenRes(
                "token", 7200L, AccessTokenType.BEARER,
                "refresh", 5184000L, "scope"
        );

        // When & Then
        assertThat(tokenRes1).isEqualTo(tokenRes2);
        assertThat(tokenRes1.hashCode()).isEqualTo(tokenRes2.hashCode());
    }

    @Test
    @DisplayName("equals: 다른 필드 값으로 생성된 객체는 동등하지 않음")
    void equals_WithDifferentValues_ReturnsFalse() {
        // Given
        OAuth2KakaoTokenRes tokenRes1 = new OAuth2KakaoTokenRes(
                "token1", 7200L, AccessTokenType.BEARER,
                "refresh1", 5184000L, "scope1"
        );
        OAuth2KakaoTokenRes tokenRes2 = new OAuth2KakaoTokenRes(
                "token2", 7200L, AccessTokenType.BEARER,
                "refresh2", 5184000L, "scope2"
        );

        // When & Then
        assertThat(tokenRes1).isNotEqualTo(tokenRes2);
    }

    @Test
    @DisplayName("toString: 모든 필드 값 포함")
    void toString_ContainsAllFields() {
        // Given
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "access-token-xyz",
                7200L,
                AccessTokenType.BEARER,
                "refresh-token-abc",
                5184000L,
                "profile_nickname"
        );

        // When
        String result = tokenRes.toString();

        // Then
        assertThat(result).contains("access-token-xyz");
        assertThat(result).contains("7200");
        assertThat(result).contains("BEARER");
        assertThat(result).contains("refresh-token-abc");
        assertThat(result).contains("5184000");
        assertThat(result).contains("profile_nickname");
    }

    @Test
    @DisplayName("record: 불변성 검증")
    void record_IsImmutable() {
        // Given
        OAuth2KakaoTokenRes tokenRes = new OAuth2KakaoTokenRes(
                "token", 7200L, AccessTokenType.BEARER,
                "refresh", 5184000L, "scope"
        );

        // When - Record는 불변이므로 필드 변경 불가능
        String accessTokenBefore = tokenRes.accessToken();
        Long expiresInBefore = tokenRes.expiresIn();

        // Then - 동일한 값 반환 (불변성 보장)
        assertThat(tokenRes.accessToken()).isSameAs(accessTokenBefore);
        assertThat(tokenRes.expiresIn()).isEqualTo(expiresInBefore);
    }
}
