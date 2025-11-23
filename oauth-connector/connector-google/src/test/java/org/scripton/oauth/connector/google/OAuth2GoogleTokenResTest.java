package org.scripton.oauth.connector.google;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.AccessTokenType;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OAuth2GoogleTokenRes 테스트")
class OAuth2GoogleTokenResTest {

    @Test
    @DisplayName("생성: 모든 필드로 TokenRes 생성 성공")
    void constructor_WithAllFields_CreatesTokenRes() {
        // When
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "google-access-token-xyz",
                AccessTokenType.BEARER,
                "google-refresh-token-abc",
                3600L,
                "eyJhbGciOiJSUzI1NiIsImtpZCI6IjEifQ.eyJzdWIiOiIxMjM0NTY3ODkwIn0.sig",
                "https://www.googleapis.com/auth/userinfo.profile https://www.googleapis.com/auth/userinfo.email",
                null,
                null,
                null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isEqualTo("google-access-token-xyz");
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(tokenRes.refreshToken()).isEqualTo("google-refresh-token-abc");
        assertThat(tokenRes.expiresIn()).isEqualTo(3600L);
        assertThat(tokenRes.idToken()).isNotNull();
        assertThat(tokenRes.scope()).contains("userinfo.profile");
    }

    @Test
    @DisplayName("생성: idToken 필드 포함 (Google OIDC 특성)")
    void constructor_IncludesIdToken() {
        // Given - Google returns ID token for OIDC
        String idToken = "eyJhbGciOiJSUzI1NiIsImtpZCI6IjEifQ.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIn0.signature";

        // When
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "access-token", AccessTokenType.BEARER, "refresh-token",
                3600L, idToken, "scope", null, null, null
        );

        // Then
        assertThat(tokenRes.idToken()).isEqualTo(idToken);
        assertThat(tokenRes.idToken()).startsWith("eyJ"); // JWT format
    }

    @Test
    @DisplayName("생성: result 필드 포함 (revoke 응답용)")
    void constructor_IncludesResultField() {
        // Given - Google returns "success" on successful revocation
        // When
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null,
                "success", null, null
        );

        // Then
        assertThat(tokenRes.result()).isEqualTo("success");
    }

    @Test
    @DisplayName("생성: error 필드 포함 (에러 응답용)")
    void constructor_IncludesErrorFields() {
        // Given - Google returns error and error_description on failures
        // When
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null,
                null, "invalid_grant", "The refresh token is invalid"
        );

        // Then
        assertThat(tokenRes.error()).isEqualTo("invalid_grant");
        assertThat(tokenRes.errorDescription()).isEqualTo("The refresh token is invalid");
    }

    @Test
    @DisplayName("생성: null 값으로 TokenRes 생성 가능")
    void constructor_WithNullValues_CreatesTokenRes() {
        // When
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null, null, null, null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isNull();
        assertThat(tokenRes.tokenType()).isNull();
        assertThat(tokenRes.refreshToken()).isNull();
        assertThat(tokenRes.expiresIn()).isNull();
        assertThat(tokenRes.idToken()).isNull();
        assertThat(tokenRes.scope()).isNull();
        assertThat(tokenRes.result()).isNull();
        assertThat(tokenRes.error()).isNull();
        assertThat(tokenRes.errorDescription()).isNull();
    }

    @Test
    @DisplayName("getAccessToken: TokenPack 인터페이스 구현 검증")
    void getAccessToken_ReturnsTokenString() {
        // Given
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "google-token-value", AccessTokenType.BEARER, "refresh-token",
                3600L, "id-token", "scope", null, null, null
        );

        // When
        String accessToken = tokenRes.getAccessToken();

        // Then
        assertThat(accessToken).isNotNull();
        assertThat(accessToken).isEqualTo("google-token-value");
    }

    @Test
    @DisplayName("getRefreshToken: TokenPack 인터페이스 구현 검증")
    void getRefreshToken_ReturnsTokenString() {
        // Given
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "access-token", AccessTokenType.BEARER, "google-refresh-value",
                3600L, "id-token", "scope", null, null, null
        );

        // When
        String refreshToken = tokenRes.getRefreshToken();

        // Then
        assertThat(refreshToken).isNotNull();
        assertThat(refreshToken).isEqualTo("google-refresh-value");
    }

    @Test
    @DisplayName("getRefreshToken: refresh token이 null인 경우 null 반환")
    void getRefreshToken_WithNullRefreshToken_ReturnsNull() {
        // Given
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "access-token", AccessTokenType.BEARER, null,
                3600L, "id-token", "scope", null, null, null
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
        OAuth2GoogleTokenRes tokenRes1 = new OAuth2GoogleTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                "id-token", "scope", null, null, null
        );
        OAuth2GoogleTokenRes tokenRes2 = new OAuth2GoogleTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                "id-token", "scope", null, null, null
        );

        // When & Then
        assertThat(tokenRes1).isEqualTo(tokenRes2);
        assertThat(tokenRes1.hashCode()).isEqualTo(tokenRes2.hashCode());
    }

    @Test
    @DisplayName("equals: 다른 필드 값으로 생성된 객체는 동등하지 않음")
    void equals_WithDifferentValues_ReturnsFalse() {
        // Given
        OAuth2GoogleTokenRes tokenRes1 = new OAuth2GoogleTokenRes(
                "token1", AccessTokenType.BEARER, "refresh1", 3600L,
                "id-token1", "scope1", null, null, null
        );
        OAuth2GoogleTokenRes tokenRes2 = new OAuth2GoogleTokenRes(
                "token2", AccessTokenType.BEARER, "refresh2", 3600L,
                "id-token2", "scope2", null, null, null
        );

        // When & Then
        assertThat(tokenRes1).isNotEqualTo(tokenRes2);
    }

    @Test
    @DisplayName("toString: 모든 필드 값 포함")
    void toString_ContainsAllFields() {
        // Given
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "access-token-xyz", AccessTokenType.BEARER, "refresh-token-abc",
                3600L, "id-token-jwt", "userinfo.profile", null, null, null
        );

        // When
        String result = tokenRes.toString();

        // Then
        assertThat(result).contains("access-token-xyz");
        assertThat(result).contains("BEARER");
        assertThat(result).contains("refresh-token-abc");
        assertThat(result).contains("3600");
        assertThat(result).contains("id-token-jwt");
        assertThat(result).contains("userinfo.profile");
    }

    @Test
    @DisplayName("record: 불변성 검증")
    void record_IsImmutable() {
        // Given
        OAuth2GoogleTokenRes tokenRes = new OAuth2GoogleTokenRes(
                "token", AccessTokenType.BEARER, "refresh", 3600L,
                "id-token", "scope", null, null, null
        );

        // When - Record는 불변이므로 필드 변경 불가능
        String accessTokenBefore = tokenRes.accessToken();
        Long expiresInBefore = tokenRes.expiresIn();

        // Then - 동일한 값 반환 (불변성 보장)
        assertThat(tokenRes.accessToken()).isSameAs(accessTokenBefore);
        assertThat(tokenRes.expiresIn()).isEqualTo(expiresInBefore);
    }
}
