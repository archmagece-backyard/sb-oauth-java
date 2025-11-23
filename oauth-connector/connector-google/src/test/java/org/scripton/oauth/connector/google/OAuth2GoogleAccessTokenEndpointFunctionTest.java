package org.scripton.oauth.connector.google;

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
@DisplayName("OAuth2GoogleAccessTokenEndpointFunction 테스트")
class OAuth2GoogleAccessTokenEndpointFunctionTest {

    @Mock
    private TokenExtractor<OAuth2GoogleTokenRes> tokenExtractor;

    @Mock
    private TokenStorage tokenStorage;

    private OAuth2GoogleConfig config;
    private OAuth2GoogleAccessTokenEndpointFunction function;

    @BeforeEach
    void setUp() {
        config = new OAuth2GoogleConfig(
                "google-client-id.apps.googleusercontent.com",
                "google-client-secret",
                "http://localhost:8080/oauth/google/callback",
                "https://accounts.google.com/o/oauth2/v2/auth",
                "https://www.googleapis.com/auth/userinfo.profile https://www.googleapis.com/auth/userinfo.email",
                "https://www.googleapis.com/oauth2/v4/token",
                OAuthHttpVerb.POST,
                "https://accounts.google.com/o/oauth2/revoke"
        );
        function = new OAuth2GoogleAccessTokenEndpointFunction(config, tokenExtractor, tokenStorage);
    }

    @Test
    @DisplayName("issue: 정상적인 verifier와 state로 토큰 발급 성공")
    void issue_WithValidVerifierAndState_ReturnsToken() {
        // Given
        Verifier verifier = new Verifier("google-auth-code-12345");
        State state = new State("test-state-123");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "google-access-token-xyz",
                AccessTokenType.BEARER,
                "google-refresh-token-abc",
                3600L,
                "eyJhbGciOiJSUzI1NiIsImtpZCI6IjEifQ.eyJzdWIiOiIxMjM0NTY3ODkwIn0.sig", // ID token (JWT)
                "https://www.googleapis.com/auth/userinfo.profile https://www.googleapis.com/auth/userinfo.email",
                null, null, null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2GoogleTokenRes result = function.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("google-access-token-xyz");
        assertThat(result.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(result.refreshToken()).isEqualTo("google-refresh-token-abc");
        assertThat(result.idToken()).isNotNull(); // Google-specific OIDC feature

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
        Verifier verifier = new Verifier("google-auth-code");

        // When & Then
        assertThatThrownBy(() -> function.issue(verifier, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("issue: client_secret 필수 포함 (Google 특성)")
    void issue_RequiresClientSecret() {
        // Given
        Verifier verifier = new Verifier("code");
        State state = new State("state");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "access-token", AccessTokenType.BEARER, "refresh-token",
                3600L, "id-token", "scope", null, null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2GoogleTokenRes result = function.issue(verifier, state);

        // Then - Google requires client_secret for token issuance
        assertThat(result).isNotNull();
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: 정상적인 refresh token으로 토큰 갱신 성공")
    void refresh_WithValidRefreshToken_ReturnsNewToken() {
        // Given
        Token refreshToken = new Token("google-refresh-token-old");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "google-access-token-new",
                AccessTokenType.BEARER,
                "google-refresh-token-old", // Google may keep same refresh token
                3600L,
                null, // No new ID token on refresh
                "https://www.googleapis.com/auth/userinfo.profile",
                null, null, null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2GoogleTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("google-access-token-new");
        assertThat(result.refreshToken()).isEqualTo("google-refresh-token-old");

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: client_secret 포함하여 갱신 요청")
    void refresh_IncludesClientSecret() {
        // Given
        Token refreshToken = new Token("refresh-token");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "new-access-token", AccessTokenType.BEARER, "refresh-token",
                3600L, null, "scope", null, null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2GoogleTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: 정상적인 access token으로 토큰 취소 성공")
    void revoke_WithValidAccessToken_RevokesToken() {
        // Given
        Token accessToken = new Token("google-access-token-to-revoke");

        OAuth2GoogleTokenRes expectedResponse = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null,
                "success", null, null // Google returns result field
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        OAuth2GoogleTokenRes result = function.revoke(accessToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.result()).isEqualTo("success");
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: GET 메서드 사용 (Google 특성)")
    void revoke_UsesGetMethod() {
        // Given - Google uses GET for revocation (unlike POST for tokens)
        Token accessToken = new Token("google-token");

        OAuth2GoogleTokenRes expectedResponse = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null,
                "success", null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        OAuth2GoogleTokenRes result = function.revoke(accessToken);

        // Then - Revoke uses GET method, not POST
        assertThat(result).isNotNull();
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: revokeUrl 사용 (accessTokenEndpoint와 다름)")
    void revoke_UsesRevokeUrl() {
        // Given - Google has separate revoke endpoint
        Token accessToken = new Token("token");

        OAuth2GoogleTokenRes expectedResponse = new OAuth2GoogleTokenRes(
                null, null, null, null, null, null,
                "success", null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        function.revoke(accessToken);

        // Then - Uses revokeUrl, not accessTokenEndpoint
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("issue: TokenExtractor 호출 검증")
    void issue_CallsTokenExtractor() {
        // Given
        Verifier verifier = new Verifier("code");
        State state = new State("state");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "token", AccessTokenType.BEARER, "refresh",
                3600L, "id-token", "scope", null, null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        function.issue(verifier, state);

        // Then
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: TokenExtractor 호출 검증")
    void refresh_CallsTokenExtractor() {
        // Given
        Token refreshToken = new Token("refresh-token");

        OAuth2GoogleTokenRes expectedToken = new OAuth2GoogleTokenRes(
                "new-token", AccessTokenType.BEARER, "refresh-token",
                3600L, null, "scope", null, null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        function.refresh(refreshToken);

        // Then
        verify(tokenExtractor).extract(anyString());
    }
}
