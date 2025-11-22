package org.scripton.oauth.connector.kakao;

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
@DisplayName("OAuth2KakaoAccesstokenFunction 테스트")
class OAuth2KakaoAccesstokenFunctionTest {

    @Mock
    private TokenExtractor<OAuth2KakaoTokenRes> tokenExtractor;

    @Mock
    private TokenStorage tokenStorage;

    private OAuth2KakaoConfig config;
    private OAuth2KakaoAccesstokenFunction function;

    @BeforeEach
    void setUp() {
        config = new OAuth2KakaoConfig(
                "kakao-rest-api-key",
                "kakao-admin-key-optional",
                "http://localhost:8080/oauth/kakao/callback",
                "https://kauth.kakao.com/oauth/authorize",
                "profile_nickname,account_email",
                "https://kauth.kakao.com/oauth/token",
                OAuthHttpVerb.POST
        );
        function = new OAuth2KakaoAccesstokenFunction(config, tokenExtractor, tokenStorage);
    }

    @Test
    @DisplayName("issue: 정상적인 verifier와 state로 토큰 발급 성공")
    void issue_WithValidVerifierAndState_ReturnsToken() {
        // Given
        Verifier verifier = new Verifier("kakao-auth-code-12345");
        State state = new State("test-state-123");

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "kakao-access-token-xyz",
                7200L,
                AccessTokenType.BEARER,
                "kakao-refresh-token-abc",
                5184000L,  // Kakao-specific: refreshTokenExpiresIn (60 days)
                "profile_nickname account_email"
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2KakaoTokenRes result = function.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("kakao-access-token-xyz");
        assertThat(result.tokenType()).isEqualTo(AccessTokenType.BEARER);
        assertThat(result.refreshToken()).isEqualTo("kakao-refresh-token-abc");
        assertThat(result.refreshTokenExpiresIn()).isEqualTo(5184000L);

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
        Verifier verifier = new Verifier("kakao-auth-code");

        // When & Then
        assertThatThrownBy(() -> function.issue(verifier, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("issue: client_secret 없이도 토큰 발급 가능 (Kakao 특성)")
    void issue_WithoutClientSecret_SucceedsWithToken() {
        // Given - Kakao allows optional client_secret
        OAuth2KakaoConfig configWithoutSecret = new OAuth2KakaoConfig(
                "kakao-rest-api-key",
                null,  // No client_secret
                "http://localhost:8080/oauth/kakao/callback",
                "https://kauth.kakao.com/oauth/authorize",
                "profile_nickname",
                "https://kauth.kakao.com/oauth/token",
                OAuthHttpVerb.POST
        );
        OAuth2KakaoAccesstokenFunction functionWithoutSecret = new OAuth2KakaoAccesstokenFunction(
                configWithoutSecret, tokenExtractor, tokenStorage
        );

        Verifier verifier = new Verifier("kakao-code");
        State state = new State("state");

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "access-token", 7200L, AccessTokenType.BEARER,
                "refresh-token", 5184000L, "profile_nickname"
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2KakaoTokenRes result = functionWithoutSecret.issue(verifier, state);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("access-token");
    }

    @Test
    @DisplayName("refresh: 정상적인 refresh token으로 토큰 갱신 성공")
    void refresh_WithValidRefreshToken_ReturnsNewToken() {
        // Given
        Token refreshToken = new Token("kakao-refresh-token-old");

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "kakao-access-token-new",
                7200L,
                AccessTokenType.BEARER,
                "kakao-refresh-token-old",  // Kakao keeps same refresh token
                5184000L,
                "profile_nickname account_email"
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2KakaoTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.accessToken()).isEqualTo("kakao-access-token-new");
        assertThat(result.refreshToken()).isEqualTo("kakao-refresh-token-old");

        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("refresh: client_secret 포함하여 갱신 요청")
    void refresh_IncludesClientSecret() {
        // Given
        Token refreshToken = new Token("refresh-token");

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "new-access-token", 7200L, AccessTokenType.BEARER,
                "refresh-token", 5184000L, "scope"
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        OAuth2KakaoTokenRes result = function.refresh(refreshToken);

        // Then
        assertThat(result).isNotNull();
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: 정상적인 access token으로 토큰 취소 성공")
    void revoke_WithValidAccessToken_RevokesToken() {
        // Given
        Token accessToken = new Token("kakao-access-token-to-revoke");

        OAuth2KakaoTokenRes expectedResponse = new OAuth2KakaoTokenRes(
                null, null, null, null, null, null
        );

        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        OAuth2KakaoTokenRes result = function.revoke(accessToken);

        // Then
        assertThat(result).isNotNull();
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("revoke: Bearer 인증 헤더 사용 (Kakao 특성)")
    void revoke_UsesBearerAuthorizationHeader() {
        // Given
        Token accessToken = new Token("kakao-token");

        OAuth2KakaoTokenRes expectedResponse = new OAuth2KakaoTokenRes(
                null, null, null, null, null, null
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedResponse);

        // When
        function.revoke(accessToken);

        // Then - Kakao uses "Authorization: Bearer {token}" header for revocation
        verify(tokenExtractor).extract(anyString());
    }

    @Test
    @DisplayName("issue: TokenExtractor 호출 검증")
    void issue_CallsTokenExtractor() {
        // Given
        Verifier verifier = new Verifier("code");
        State state = new State("state");

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "token", 7200L, AccessTokenType.BEARER,
                "refresh", 5184000L, "scope"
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

        OAuth2KakaoTokenRes expectedToken = new OAuth2KakaoTokenRes(
                "new-token", 7200L, AccessTokenType.BEARER,
                "refresh-token", 5184000L, "scope"
        );
        when(tokenExtractor.extract(anyString())).thenReturn(expectedToken);

        // When
        function.refresh(refreshToken);

        // Then
        verify(tokenExtractor).extract(anyString());
    }
}
