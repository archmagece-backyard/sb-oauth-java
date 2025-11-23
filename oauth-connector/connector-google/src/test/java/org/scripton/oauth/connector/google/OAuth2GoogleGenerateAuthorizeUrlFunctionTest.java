package org.scripton.oauth.connector.google;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.model.State;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2GoogleGenerateAuthorizeUrlFunction 테스트")
class OAuth2GoogleGenerateAuthorizeUrlFunctionTest {

    private OAuth2GoogleConfig config;
    private OAuth2GoogleGenerateAuthorizeUrlFunction function;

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
        function = new OAuth2GoogleGenerateAuthorizeUrlFunction(config);
    }

    @Test
    @DisplayName("generate: 정상적인 state로 authorization URL 생성 성공")
    void generate_WithValidState_ReturnsAuthorizationUrl() {
        State state = new State("test-state-123");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotNull();
        assertThat(authUrl).startsWith("https://accounts.google.com/o/oauth2/v2/auth?");
        assertThat(authUrl).contains("client_id=");
        assertThat(authUrl).contains("redirect_uri=");
        assertThat(authUrl).contains("response_type=code");
        assertThat(authUrl).contains("state=test-state-123");
        assertThat(authUrl).contains("scope=");
    }

    @Test
    @DisplayName("generate: null state로 호출 시 예외 발생")
    void generate_WithNullState_ThrowsException() {
        assertThatThrownBy(() -> function.generate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("generate: Google scope 형식 검증 (공백 구분)")
    void generate_ValidatesGoogleScopeFormat() {
        State state = new State("test-state");
        String authUrl = function.generate(state);

        assertThat(authUrl).contains("scope=");
        // Google uses space-separated scopes (URL-encoded as +)
        assertThat(authUrl).containsAnyOf(
                "userinfo.profile",
                "userinfo.email"
        );
    }

    @Test
    @DisplayName("generate: response_type은 항상 code")
    void generate_AlwaysIncludesResponseTypeCode() {
        State state = new State("state");
        String authUrl = function.generate(state);

        assertThat(authUrl).contains("response_type=code");
    }

    @Test
    @DisplayName("generate: 동일한 state로 여러 번 호출 시 동일한 URL 반환")
    void generate_WithSameState_ReturnsSameUrl() {
        State state = new State("same-state");
        String authUrl1 = function.generate(state);
        String authUrl2 = function.generate(state);

        assertThat(authUrl1).isEqualTo(authUrl2);
    }

    @Test
    @DisplayName("generate: authorization URL 형식 검증")
    void generate_ValidatesUrlFormat() {
        State state = new State("test-state");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotEmpty();
        assertThat(authUrl).startsWith("https://");
        assertThat(authUrl).contains("accounts.google.com");
    }

    @Test
    @DisplayName("generate: client_id 포함 확인")
    void generate_IncludesClientId() {
        State state = new State("state");
        String authUrl = function.generate(state);

        assertThat(authUrl).contains("client_id=");
        assertThat(authUrl).contains("google-client-id");
    }

    @Test
    @DisplayName("generate: redirect_uri 포함 확인")
    void generate_IncludesRedirectUri() {
        State state = new State("state");
        String authUrl = function.generate(state);

        assertThat(authUrl).contains("redirect_uri=");
    }
}
