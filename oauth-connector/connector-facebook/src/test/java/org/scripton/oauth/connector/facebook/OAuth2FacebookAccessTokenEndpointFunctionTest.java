package org.scripton.oauth.connector.facebook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.scriptonbasestar.oauth.client.model.State;
import org.scriptonbasestar.oauth.client.model.Token;
import org.scriptonbasestar.oauth.client.model.Verifier;
import org.scriptonbasestar.oauth.client.nobi.TokenStorage;
import org.scriptonbasestar.oauth.client.nobi.token.TokenExtractor;
import org.scriptonbasestar.oauth.client.o20.type.AccessTokenType;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("OAuth2FacebookAccessTokenEndpointFunction 테스트")
class OAuth2FacebookAccessTokenEndpointFunctionTest {

    @Mock
    private TokenExtractor<OAuth2FacebookTokenRes> tokenExtractor;

    @Mock
    private TokenStorage tokenStorage;

    private OAuth2FacebookConfig config;
    private OAuth2FacebookAccessTokenEndpointFunction function;

    @BeforeEach
    void setUp() {
        config = new OAuth2FacebookConfig(
                "test-facebook-app-id",
                "test-facebook-app-secret",
                "http://localhost:8080/oauth/facebook/callback",
                "https://www.facebook.com/v3.2/dialog/oauth",
                "public_profile,email",
                "https://graph.facebook.com/v3.2/oauth/access_token",
                OAuthHttpVerb.POST
        );

        function = new OAuth2FacebookAccessTokenEndpointFunction(config, tokenExtractor, tokenStorage);
    }

    @Test
    @DisplayName("issue: 정상적인 verifier와 state로 토큰 발급 성공")
    void issue_WithValidVerifierAndState_ReturnsToken() {
        // Given
        Verifier verifier = new Verifier("test-authorization-code-abc123");
        State state = new State("test-state-value");

        OAuth2FacebookTokenRes expectedToken = new OAuth2FacebookTokenRes(
                "facebook-access-token-xyz789",
                AccessTokenType.BEARER,
                null, // Facebook may not always return refresh tokens
                5183944L, // Approximately 60 days in seconds
                null,
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2FacebookTokenRes result = function.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("facebook-access-token-xyz789");
        assertThat(result.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(result.expiresIn()).isEqualTo(5183944L);

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("issue: null verifier로 호출 시 예외 발생")
    void issue_WithNullVerifier_ThrowsException() {
        // Given
        State state = new State("test-state");

        // When & Then
        assertThatThrownBy(() -> function.issue(null, state))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("verifier must not null");
    }

    @Test
    @DisplayName("issue: null state로 호출 시 예외 발생")
    void issue_WithNullState_ThrowsException() {
        // Given
        Verifier verifier = new Verifier("test-code");

        // When & Then
        assertThatThrownBy(() -> function.issue(verifier, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("issue: 짧은 수명 토큰 발급 성공 (단기 액세스 토큰)")
    void issue_WithShortLivedToken_ReturnsToken() {
        // Given
        Verifier verifier = new Verifier("short-lived-code");
        State state = new State("test-state");

        OAuth2FacebookTokenRes expectedToken = new OAuth2FacebookTokenRes(
                "short-lived-access-token",
                AccessTokenType.BEARER,
                null,
                3600L, // 1 hour
                null,
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2FacebookTokenRes result = function.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("short-lived-access-token");
        assertThat(result.expiresIn()).isEqualTo(3600L);

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: 정상적인 refresh token으로 토큰 갱신 성공")
    void refresh_WithValidRefreshToken_ReturnsNewToken() {
        // Given
        Token refreshToken = new Token("test-facebook-refresh-token");

        OAuth2FacebookTokenRes expectedToken = new OAuth2FacebookTokenRes(
                "new-facebook-access-token",
                AccessTokenType.BEARER,
                "new-facebook-refresh-token",
                5183944L,
                null,
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2FacebookTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("new-facebook-access-token");
        assertThat(result.refreshToken()).isEqualTo("new-facebook-refresh-token");

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: refresh token이 없는 응답도 처리 가능")
    void refresh_WithoutRefreshTokenInResponse_ReturnsToken() {
        // Given
        Token refreshToken = new Token("test-refresh-token");

        OAuth2FacebookTokenRes expectedToken = new OAuth2FacebookTokenRes(
                "refreshed-access-token",
                AccessTokenType.BEARER,
                null, // No new refresh token
                5183944L,
                null,
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2FacebookTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("refreshed-access-token");
        assertThat(result.refreshToken()).isNull();

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: 정상적인 access token으로 토큰 폐기 성공")
    void revoke_WithValidAccessToken_ReturnsSuccessResponse() {
        // Given
        Token accessToken = new Token("test-facebook-access-token");

        OAuth2FacebookTokenRes expectedResponse = new OAuth2FacebookTokenRes(
                null,
                null,
                null,
                null,
                "success",
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        OAuth2FacebookTokenRes result = function.revoke(accessToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.result()).isEqualTo("success");

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("issue: 에러 응답 처리 - 잘못된 authorization code")
    void issue_WithInvalidCode_ReturnsErrorResponse() {
        // Given
        Verifier invalidVerifier = new Verifier("invalid-code");
        State state = new State("test-state");

        OAuth2FacebookTokenRes errorResponse = new OAuth2FacebookTokenRes(
                null,
                null,
                null,
                null,
                null,
                "invalid_grant",
                "The provided authorization code is invalid"
        );

        when(tokenExtractor.extract(anyString())).thenReturn(errorResponse);

        // When
        OAuth2FacebookTokenRes result = function.issue(invalidVerifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.error()).isEqualTo("invalid_grant");
        assertThat(result.errorDescription()).isEqualTo("The provided authorization code is invalid");
        assertThat(result.accessToken()).isNull();

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: 에러 응답 처리 - 만료된 refresh token")
    void refresh_WithExpiredRefreshToken_ReturnsErrorResponse() {
        // Given
        Token expiredRefreshToken = new Token("expired-refresh-token");

        OAuth2FacebookTokenRes errorResponse = new OAuth2FacebookTokenRes(
                null,
                null,
                null,
                null,
                null,
                "invalid_request",
                "The refresh token is expired"
        );

        when(tokenExtractor.extract(anyString())).thenReturn(errorResponse);

        // When
        OAuth2FacebookTokenRes result = function.refresh(expiredRefreshToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.error()).isEqualTo("invalid_request");
        assertThat(result.errorDescription()).isEqualTo("The refresh token is expired");

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("Config: 설정값이 올바르게 주입되는지 확인")
    void config_ShouldBeInjectedCorrectly() {
        // Then
        assertThat(config.getClientId()).isEqualTo("test-facebook-app-id");
        assertThat(config.getClientSecret()).isEqualTo("test-facebook-app-secret");
        assertThat(config.getRedirectUri()).isEqualTo("http://localhost:8080/oauth/facebook/callback");
        assertThat(config.getAuthorizeEndpoint()).isEqualTo("https://www.facebook.com/v3.2/dialog/oauth");
        assertThat(config.getScope()).isEqualTo("public_profile,email");
        assertThat(config.getAccessTokenEndpoint()).isEqualTo("https://graph.facebook.com/v3.2/oauth/access_token");
        assertThat(config.getAccessTokenVerb()).isEqualTo(OAuthHttpVerb.POST);
    }

    @Test
    @DisplayName("issue: 긴 authorization code도 처리 가능")
    void issue_WithLongAuthorizationCode_ReturnsToken() {
        // Given
        String longCode = "very-long-authorization-code-".repeat(10);
        Verifier verifier = new Verifier(longCode);
        State state = new State("test-state");

        OAuth2FacebookTokenRes expectedToken = new OAuth2FacebookTokenRes(
                "access-token",
                AccessTokenType.BEARER,
                null,
                3600L,
                null,
                null,
                null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2FacebookTokenRes result = function.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("access-token");

        verify(tokenExtractor).extract(anyString());
    }
}
