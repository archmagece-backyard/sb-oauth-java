package org.scripton.oauth.connector.facebook;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.AccessTokenType;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("OAuth2FacebookTokenRes 테스트")
class OAuth2FacebookTokenResTest {

    @Test
    @DisplayName("생성: 모든 필드를 포함한 토큰 응답 생성 성공")
    void constructor_WithAllFields_CreatesTokenResponse() {
        // When
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "facebook-access-token",
                AccessTokenType.BEARER,
                "facebook-refresh-token",
                5183944L,
                null,
                null,
                null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isEqualTo("facebook-access-token");
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(tokenRes.refreshToken()).isEqualTo("facebook-refresh-token");
        assertThat(tokenRes.expiresIn()).isEqualTo(5183944L);
        assertThat(tokenRes.result()).isNull();
        assertThat(tokenRes.error()).isNull();
        assertThat(tokenRes.errorDescription()).isNull();
    }

    @Test
    @DisplayName("생성: 에러 응답 생성 성공")
    void constructor_WithErrorFields_CreatesErrorResponse() {
        // When
        OAuth2FacebookTokenRes errorRes = new OAuth2FacebookTokenRes(
                null,
                null,
                null,
                null,
                null,
                "invalid_grant",
                "The provided authorization code is invalid"
        );

        // Then
        assertThat(errorRes).isNotNull();
        assertThat(errorRes.accessToken()).isNull();
        assertThat(errorRes.error()).isEqualTo("invalid_grant");
        assertThat(errorRes.errorDescription()).isEqualTo("The provided authorization code is invalid");
    }

    @Test
    @DisplayName("생성: refresh token 없이 생성 성공")
    void constructor_WithoutRefreshToken_CreatesTokenResponse() {
        // When
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "facebook-access-token",
                AccessTokenType.BEARER,
                null, // Facebook short-lived tokens may not have refresh tokens
                3600L,
                null,
                null,
                null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.accessToken()).isEqualTo("facebook-access-token");
        assertThat(tokenRes.refreshToken()).isNull();
        assertThat(tokenRes.expiresIn()).isEqualTo(3600L);
    }

    @Test
    @DisplayName("생성: 폐기 성공 응답 생성")
    void constructor_WithRevocationSuccess_CreatesSuccessResponse() {
        // When
        OAuth2FacebookTokenRes revokeRes = new OAuth2FacebookTokenRes(
                null,
                null,
                null,
                null,
                "success",
                null,
                null
        );

        // Then
        assertThat(revokeRes).isNotNull();
        assertThat(revokeRes.result()).isEqualTo("success");
        assertThat(revokeRes.accessToken()).isNull();
    }

    @Test
    @DisplayName("TokenPack 인터페이스: getAccessToken() 메서드 동작 확인")
    void tokenPackInterface_GetAccessToken_ReturnsAccessToken() {
        // Given
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "test-access-token",
                AccessTokenType.BEARER,
                "test-refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes.getAccessToken()).isEqualTo("test-access-token");
        assertThat(tokenRes.accessToken()).isEqualTo("test-access-token");
    }

    @Test
    @DisplayName("TokenPack 인터페이스: getTokenType() 메서드 동작 확인")
    void tokenPackInterface_GetTokenType_ReturnsTokenType() {
        // Given
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "test-access-token",
                AccessTokenType.BEARER,
                "test-refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes.getTokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.BEARER);
    }

    @Test
    @DisplayName("TokenPack 인터페이스: getRefreshToken() 메서드 동작 확인")
    void tokenPackInterface_GetRefreshToken_ReturnsRefreshToken() {
        // Given
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "test-access-token",
                AccessTokenType.BEARER,
                "test-refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes.getRefreshToken()).isEqualTo("test-refresh-token");
        assertThat(tokenRes.refreshToken()).isEqualTo("test-refresh-token");
    }

    @Test
    @DisplayName("TokenPack 인터페이스: getExpiresIn() 메서드 동작 확인")
    void tokenPackInterface_GetExpiresIn_ReturnsExpiresIn() {
        // Given
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "test-access-token",
                AccessTokenType.BEARER,
                "test-refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes.getExpiresIn()).isEqualTo(3600L);
        assertThat(tokenRes.expiresIn()).isEqualTo(3600L);
    }

    @Test
    @DisplayName("equals: 동일한 값을 가진 두 객체는 동등함")
    void equals_WithSameValues_ReturnsTrue() {
        // Given
        OAuth2FacebookTokenRes tokenRes1 = new OAuth2FacebookTokenRes(
                "access-token",
                AccessTokenType.BEARER,
                "refresh-token",
                3600L,
                null,
                null,
                null
        );

        OAuth2FacebookTokenRes tokenRes2 = new OAuth2FacebookTokenRes(
                "access-token",
                AccessTokenType.BEARER,
                "refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes1).isEqualTo(tokenRes2);
        assertThat(tokenRes1.hashCode()).isEqualTo(tokenRes2.hashCode());
    }

    @Test
    @DisplayName("equals: 다른 값을 가진 두 객체는 다름")
    void equals_WithDifferentValues_ReturnsFalse() {
        // Given
        OAuth2FacebookTokenRes tokenRes1 = new OAuth2FacebookTokenRes(
                "access-token-1",
                AccessTokenType.BEARER,
                "refresh-token-1",
                3600L,
                null,
                null,
                null
        );

        OAuth2FacebookTokenRes tokenRes2 = new OAuth2FacebookTokenRes(
                "access-token-2",
                AccessTokenType.BEARER,
                "refresh-token-2",
                7200L,
                null,
                null,
                null
        );

        // When & Then
        assertThat(tokenRes1).isNotEqualTo(tokenRes2);
    }

    @Test
    @DisplayName("toString: 모든 필드가 포함된 문자열 반환")
    void toString_IncludesAllFields() {
        // Given
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "test-access-token",
                AccessTokenType.BEARER,
                "test-refresh-token",
                3600L,
                null,
                null,
                null
        );

        // When
        String toString = tokenRes.toString();

        // Then
        assertThat(toString).contains("test-access-token");
        assertThat(toString).contains("BEARER");
        assertThat(toString).contains("test-refresh-token");
        assertThat(toString).contains("3600");
    }

    @Test
    @DisplayName("생성: MAC 토큰 타입도 지원")
    void constructor_WithMacTokenType_CreatesTokenResponse() {
        // When
        OAuth2FacebookTokenRes tokenRes = new OAuth2FacebookTokenRes(
                "mac-access-token",
                AccessTokenType.MAC,
                null,
                3600L,
                null,
                null,
                null
        );

        // Then
        assertThat(tokenRes).isNotNull();
        assertThat(tokenRes.tokenType()).isEqualTo(AccessTokenType.MAC);
    }
}
