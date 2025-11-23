package org.scripton.oauth.connector.google;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.VerifierResponseType;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2GoogleConfig 테스트")
class OAuth2GoogleConfigTest {

    private static final String CLIENT_ID = "google-client-id.apps.googleusercontent.com";
    private static final String CLIENT_SECRET = "google-client-secret";
    private static final String REDIRECT_URI = "http://localhost:8080/oauth/google/callback";
    private static final String AUTHORIZE_ENDPOINT = "https://accounts.google.com/o/oauth2/v2/auth";
    private static final String SCOPE = "https://www.googleapis.com/auth/userinfo.profile https://www.googleapis.com/auth/userinfo.email";
    private static final String ACCESS_TOKEN_ENDPOINT = "https://www.googleapis.com/oauth2/v4/token";
    private static final OAuthHttpVerb ACCESS_TOKEN_VERB = OAuthHttpVerb.POST;
    private static final String REVOKE_URL = "https://accounts.google.com/o/oauth2/revoke";

    @Test
    @DisplayName("생성: 정상적인 파라미터로 Config 생성 성공")
    void constructor_WithValidParameters_CreatesConfig() {
        // When
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getClientId()).isEqualTo(CLIENT_ID);
        assertThat(config.getClientSecret()).isEqualTo(CLIENT_SECRET);
        assertThat(config.getRedirectUri()).isEqualTo(REDIRECT_URI);
        assertThat(config.getAuthorizeEndpoint()).isEqualTo(AUTHORIZE_ENDPOINT);
        assertThat(config.getScope()).isEqualTo(SCOPE);
        assertThat(config.getAccessTokenEndpoint()).isEqualTo(ACCESS_TOKEN_ENDPOINT);
        assertThat(config.getAccessTokenVerb()).isEqualTo(ACCESS_TOKEN_VERB);
        assertThat(config.getRevokeUrl()).isEqualTo(REVOKE_URL);
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }

    @Test
    @DisplayName("생성: revokeUrl 포함 (Google 특성)")
    void constructor_IncludesRevokeUrl() {
        // When - Google has separate revoke endpoint
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        );

        // Then
        assertThat(config.getRevokeUrl()).isEqualTo(REVOKE_URL);
        assertThat(config.getRevokeUrl()).isNotEqualTo(config.getAccessTokenEndpoint());
    }

    @Test
    @DisplayName("생성: null authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, null,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: 잘못된 형식의 authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithInvalidAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, "invalid-url",
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, null, ACCESS_TOKEN_VERB, REVOKE_URL
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenVerb로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenVerb_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, null, REVOKE_URL
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenVerb");
    }

    @Test
    @DisplayName("생성: null scope로 생성 시 예외 발생")
    void constructor_WithNullScope_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                null, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("scope");
    }

    @Test
    @DisplayName("생성: 빈 scope로 생성 성공")
    void constructor_WithEmptyScope_CreatesConfig() {
        // When
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                "", ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getScope()).isEmpty();
    }

    @Test
    @DisplayName("생성: 여러 scope를 공백으로 구분하여 설정 (Google 특성)")
    void constructor_WithMultipleScopes_CreatesConfig() {
        // When - Google uses space-separated scopes
        String multipleScopes = "https://www.googleapis.com/auth/userinfo.profile " +
                                "https://www.googleapis.com/auth/userinfo.email " +
                                "https://www.googleapis.com/auth/calendar";
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                multipleScopes, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        );

        // Then
        assertThat(config.getScope()).isEqualTo(multipleScopes);
        assertThat(config.getScope()).contains("userinfo.profile");
        assertThat(config.getScope()).contains("userinfo.email");
        assertThat(config.getScope()).contains("calendar");
    }

    @Test
    @DisplayName("getters: ResponseType은 항상 CODE 반환")
    void getResponseType_AlwaysReturnsCode() {
        // Given
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, REVOKE_URL
        );

        // When & Then
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }

    @Test
    @DisplayName("생성: Google API 엔드포인트 설정 검증")
    void constructor_ValidatesGoogleApiEndpoints() {
        // When
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI,
                "https://accounts.google.com/o/oauth2/v2/auth",
                SCOPE,
                "https://www.googleapis.com/oauth2/v4/token",
                ACCESS_TOKEN_VERB,
                "https://accounts.google.com/o/oauth2/revoke"
        );

        // Then
        assertThat(config.getAuthorizeEndpoint()).startsWith("https://accounts.google.com");
        assertThat(config.getAccessTokenEndpoint()).startsWith("https://www.googleapis.com");
        assertThat(config.getRevokeUrl()).startsWith("https://accounts.google.com");
    }

    @Test
    @DisplayName("생성: null revokeUrl로 생성 가능 (선택적)")
    void constructor_WithNullRevokeUrl_CreatesConfig() {
        // When - revokeUrl is optional
        OAuth2GoogleConfig config = new OAuth2GoogleConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB, null
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getRevokeUrl()).isNull();
    }
}
