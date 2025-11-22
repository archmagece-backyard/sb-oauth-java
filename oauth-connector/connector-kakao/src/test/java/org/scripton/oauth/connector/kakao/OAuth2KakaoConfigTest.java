package org.scripton.oauth.connector.kakao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.VerifierResponseType;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2KakaoConfig 테스트")
class OAuth2KakaoConfigTest {

    private static final String CLIENT_ID = "kakao-rest-api-key";
    private static final String CLIENT_SECRET = "kakao-admin-key-optional";
    private static final String REDIRECT_URI = "http://localhost:8080/oauth/kakao/callback";
    private static final String AUTHORIZE_ENDPOINT = "https://kauth.kakao.com/oauth/authorize";
    private static final String SCOPE = "profile_nickname,profile_image,account_email";
    private static final String ACCESS_TOKEN_ENDPOINT = "https://kauth.kakao.com/oauth/token";
    private static final OAuthHttpVerb ACCESS_TOKEN_VERB = OAuthHttpVerb.POST;

    @Test
    @DisplayName("생성: 정상적인 파라미터로 Config 생성 성공")
    void constructor_WithValidParameters_CreatesConfig() {
        // When
        OAuth2KakaoConfig config = new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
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
    @DisplayName("생성: client_secret 없이 생성 가능 (선택적)")
    void constructor_WithoutClientSecret_CreatesConfig() {
        // When - Kakao allows optional client_secret
        OAuth2KakaoConfig config = new OAuth2KakaoConfig(
                CLIENT_ID, null, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getClientId()).isEqualTo(CLIENT_ID);
        assertThat(config.getClientSecret()).isNull();
    }

    @Test
    @DisplayName("생성: null authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, null,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: 잘못된 형식의 authorizeEndpoint로 생성 시 예외 발생")
    void constructor_WithInvalidAuthorizeEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, "invalid-url",
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("authorizeEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenEndpoint로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenEndpoint_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, null, ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenEndpoint");
    }

    @Test
    @DisplayName("생성: null accessTokenVerb로 생성 시 예외 발생")
    void constructor_WithNullAccessTokenVerb_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, null
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("accessTokenVerb");
    }

    @Test
    @DisplayName("생성: null scope로 생성 시 예외 발생")
    void constructor_WithNullScope_ThrowsException() {
        // When & Then
        assertThatThrownBy(() -> new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                null, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("scope");
    }

    @Test
    @DisplayName("생성: 빈 scope로 생성 성공")
    void constructor_WithEmptyScope_CreatesConfig() {
        // When
        OAuth2KakaoConfig config = new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                "", ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config).isNotNull();
        assertThat(config.getScope()).isEmpty();
    }

    @Test
    @DisplayName("생성: 여러 scope를 쉼표로 구분하여 설정")
    void constructor_WithMultipleScopes_CreatesConfig() {
        // When
        String multipleScopes = "profile_nickname,profile_image,account_email,friends,talk_message";
        OAuth2KakaoConfig config = new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                multipleScopes, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config.getScope()).isEqualTo(multipleScopes);
    }

    @Test
    @DisplayName("getters: ResponseType은 항상 CODE 반환")
    void getResponseType_AlwaysReturnsCode() {
        // Given
        OAuth2KakaoConfig config = new OAuth2KakaoConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        );

        // When & Then
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }
}
