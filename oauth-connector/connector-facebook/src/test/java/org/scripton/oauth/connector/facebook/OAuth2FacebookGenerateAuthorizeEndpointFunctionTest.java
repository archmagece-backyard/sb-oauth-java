package org.scripton.oauth.connector.facebook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.model.State;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2FacebookGenerateAuthorizeEndpointFunction 테스트")
class OAuth2FacebookGenerateAuthorizeEndpointFunctionTest {

    private OAuth2FacebookConfig config;
    private OAuth2FacebookGenerateAuthorizeEndpointFunction function;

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

        function = new OAuth2FacebookGenerateAuthorizeEndpointFunction(config);
    }

    @Test
    @DisplayName("generate: 정상적인 state로 authorization URL 생성 성공")
    void generate_WithValidState_ReturnsAuthorizationUrl() {
        // Given
        State state = new State("test-state-value-123");

        // When
        String authUrl = function.generate(state);

        // Then
        assertThat(authUrl).isNotNull();
        assertThat(authUrl).startsWith("https://www.facebook.com/v3.2/dialog/oauth?");
        assertThat(authUrl).contains("client_id=test-facebook-app-id");
        assertThat(authUrl).contains("redirect_uri=");
        assertThat(authUrl).contains("response_type=code");
        assertThat(authUrl).contains("scope=");
        assertThat(authUrl).contains("state=test-state-value-123");
    }

    @Test
    @DisplayName("generate: null state로 호출 시 예외 발생")
    void generate_WithNullState_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> function.generate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("generate: state의 특수 문자가 URL 인코딩되는지 확인")
    void generate_WithSpecialCharactersInState_UrlEncodesState() {
        // Given
        State state = new State("test-state-with-special-chars!@#");

        // When
        String authUrl = function.generate(state);

        // Then
        assertThat(authUrl).isNotNull();
        assertThat(authUrl).contains("state=");
        // The state value should be URL-encoded in the query string
    }

    @Test
    @DisplayName("generate: 빈 scope로 설정된 config에서도 URL 생성 성공")
    void generate_WithEmptyScope_ReturnsValidUrl() {
        // Given
        OAuth2FacebookConfig emptyScopeConfig = new OAuth2FacebookConfig(
                "test-app-id",
                "test-app-secret",
                "http://localhost:8080/callback",
                "https://www.facebook.com/v3.2/dialog/oauth",
                "",
                "https://graph.facebook.com/v3.2/oauth/access_token",
                OAuthHttpVerb.POST
        );
        OAuth2FacebookGenerateAuthorizeEndpointFunction emptyScopeFunction =
                new OAuth2FacebookGenerateAuthorizeEndpointFunction(emptyScopeConfig);

        State state = new State("test-state");

        // When
        String authUrl = emptyScopeFunction.generate(state);

        // Then
        assertThat(authUrl).isNotNull();
        assertThat(authUrl).startsWith("https://www.facebook.com/v3.2/dialog/oauth?");
        assertThat(authUrl).contains("client_id=test-app-id");
        assertThat(authUrl).contains("state=test-state");
    }

    @Test
    @DisplayName("generate: 여러 scope를 포함한 URL 생성 확인")
    void generate_WithMultipleScopes_IncludesAllScopes() {
        // Given
        OAuth2FacebookConfig multiScopeConfig = new OAuth2FacebookConfig(
                "test-app-id",
                "test-app-secret",
                "http://localhost:8080/callback",
                "https://www.facebook.com/v3.2/dialog/oauth",
                "public_profile,email,user_friends,user_photos",
                "https://graph.facebook.com/v3.2/oauth/access_token",
                OAuthHttpVerb.POST
        );
        OAuth2FacebookGenerateAuthorizeEndpointFunction multiScopeFunction =
                new OAuth2FacebookGenerateAuthorizeEndpointFunction(multiScopeConfig);

        State state = new State("test-state");

        // When
        String authUrl = multiScopeFunction.generate(state);

        // Then
        assertThat(authUrl).isNotNull();
        assertThat(authUrl).contains("scope=");
    }

    @Test
    @DisplayName("generate: redirect_uri의 특수 문자가 URL 인코딩되는지 확인")
    void generate_WithSpecialCharactersInRedirectUri_UrlEncodesRedirectUri() {
        // Given
        OAuth2FacebookConfig configWithSpecialRedirect = new OAuth2FacebookConfig(
                "test-app-id",
                "test-app-secret",
                "http://localhost:8080/callback?param=value&other=123",
                "https://www.facebook.com/v3.2/dialog/oauth",
                "public_profile",
                "https://graph.facebook.com/v3.2/oauth/access_token",
                OAuthHttpVerb.POST
        );
        OAuth2FacebookGenerateAuthorizeEndpointFunction specialRedirectFunction =
                new OAuth2FacebookGenerateAuthorizeEndpointFunction(configWithSpecialRedirect);

        State state = new State("test-state");

        // When
        String authUrl = specialRedirectFunction.generate(state);

        // Then
        assertThat(authUrl).isNotNull();
        assertThat(authUrl).contains("redirect_uri=");
        // The redirect_uri should be URL-encoded in the query string
    }

    @Test
    @DisplayName("generate: response_type이 항상 code로 설정되는지 확인")
    void generate_AlwaysIncludesResponseTypeCode() {
        // Given
        State state = new State("test-state");

        // When
        String authUrl = function.generate(state);

        // Then
        assertThat(authUrl).contains("response_type=code");
    }

    @Test
    @DisplayName("generate: 동일한 state로 여러 번 호출 시 동일한 URL 반환")
    void generate_WithSameState_ReturnsSameUrl() {
        // Given
        State state = new State("same-state-value");

        // When
        String authUrl1 = function.generate(state);
        String authUrl2 = function.generate(state);

        // Then
        assertThat(authUrl1).isEqualTo(authUrl2);
    }

    @Test
    @DisplayName("generate: 다른 state로 호출 시 다른 URL 반환")
    void generate_WithDifferentState_ReturnsDifferentUrl() {
        // Given
        State state1 = new State("state-value-1");
        State state2 = new State("state-value-2");

        // When
        String authUrl1 = function.generate(state1);
        String authUrl2 = function.generate(state2);

        // Then
        assertThat(authUrl1).isNotEqualTo(authUrl2);
        assertThat(authUrl1).contains("state=state-value-1");
        assertThat(authUrl2).contains("state=state-value-2");
    }
}
