package org.scripton.oauth.connector.facebook;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.VerifierResponseType;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2FacebookConfig 테스트")
class OAuth2FacebookConfigTest {

    private static final String CLIENT_ID = "test-facebook-client-id";
    private static final String CLIENT_SECRET = "test-facebook-client-secret";
    private static final String REDIRECT_URI = "http://localhost:8080/oauth/facebook/callback";
    private static final String AUTHORIZE_ENDPOINT = "https://www.facebook.com/v3.2/dialog/oauth";
    private static final String SCOPE = "public_profile,email";
    private static final String ACCESS_TOKEN_ENDPOINT = "https://graph.facebook.com/v3.2/oauth/access_token";
    private static final OAuthHttpVerb ACCESS_TOKEN_VERB = OAuthHttpVerb.POST;

    @Test
    @DisplayName("생성: 정상적인 파라미터로 Config 생성 성공")
    void constructor_WithValidParameters_CreatesConfig() {
        // When
        OAuth2FacebookConfig config = new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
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
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }

    @Test
    @DisplayName("생성: null authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                null,
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: 빈 문자열 authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithEmptyAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                "",
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: 잘못된 형식의 authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithInvalidAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                "invalid-url",
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                SCOPE,
                null,
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenEndpoint");
    }

    @Test
    @DisplayName("생성: 잘못된 형식의 accessTokenEndpoint로 생성 시 예외 발생")
    void constructor_WithInvalidAccessTokenEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                SCOPE,
                "not-a-valid-url",
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenVerb로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenVerb_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                null
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenVerb");
    }

    @Test
    @DisplayName("생성: null scope로 생성 시 예외 발생")
    void constructor_WithNullScope_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                null,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("scope");
    }

    @Test
    @DisplayName("생성: 빈 scope로 생성 성공 (빈 문자열 허용)")
    void constructor_WithEmptyScope_CreatesConfig() {
        // When
        OAuth2FacebookConfig config = new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                "",
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getScope()).isEmpty();
    }

    @Test
    @DisplayName("생성: HTTP URL로 authorizeEndpoint 생성 성공")
    void constructor_WithHttpAuthorizeEndpoint_CreatesConfig() {
        // When
        OAuth2FacebookConfig config = new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                "http://localhost:8080/oauth/authorize",
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getAuthorizeEndpoint()).isEqualTo("http://localhost:8080/oauth/authorize");
    }

    @Test
    @DisplayName("생성: 포트 번호 포함 URL로 생성 성공")
    void constructor_WithPortInUrl_CreatesConfig() {
        // When
        OAuth2FacebookConfig config = new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                "https://api.facebook.com:8443/oauth/authorize",
                SCOPE,
                "https://api.facebook.com:8443/oauth/token",
                ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getAuthorizeEndpoint()).isEqualTo("https://api.facebook.com:8443/oauth/authorize");
        assertThat(config.getAccessTokenEndpoint()).isEqualTo("https://api.facebook.com:8443/oauth/token");
    }

    @Test
    @DisplayName("getters: ResponseType은 항상 CODE 반환")
    void getResponseType_AlwaysReturnsCode() {
        // Given
        OAuth2FacebookConfig config = new OAuth2FacebookConfig(
                CLIENT_ID,
                CLIENT_SECRET,
                REDIRECT_URI,
                AUTHORIZE_ENDPOINT,
                SCOPE,
                ACCESS_TOKEN_ENDPOINT,
                ACCESS_TOKEN_VERB
        );

        // When & Then
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }
}
