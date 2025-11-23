package org.scripton.oauth.connector.naver;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.o20.type.VerifierResponseType;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2NaverConfig 테스트")
class OAuth2NaverConfigTest {

    private static final String CLIENT_ID = "naver-client-id";
    private static final String CLIENT_SECRET = "naver-client-secret";
    private static final String REDIRECT_URI = "http://localhost:8080/oauth/naver/callback";
    private static final String AUTHORIZE_ENDPOINT = "https://nid.naver.com/oauth2.0/authorize";
    private static final String SCOPE = ""; // Naver doesn't use scope
    private static final String ACCESS_TOKEN_ENDPOINT = "https://nid.naver.com/oauth2.0/token";
    private static final OAuthHttpVerb ACCESS_TOKEN_VERB = OAuthHttpVerb.POST;

    @Test
    @DisplayName("생성: 정상적인 파라미터로 Config 생성 성공")
    void constructor_WithValidParameters_CreatesConfig() {
        // When
        OAuth2NaverConfig config = new OAuth2NaverConfig(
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
        assertThat(config.getAccessTokenUri()).isEqualTo(ACCESS_TOKEN_ENDPOINT);
        assertThat(config.getAccessTokenVerb()).isEqualTo(ACCESS_TOKEN_VERB);
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }

    @Test
    @DisplayName("getters: ResponseType은 항상 CODE 반환")
    void getResponseType_AlwaysReturnsCode() {
        // Given
        OAuth2NaverConfig config = new OAuth2NaverConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI, AUTHORIZE_ENDPOINT,
                SCOPE, ACCESS_TOKEN_ENDPOINT, ACCESS_TOKEN_VERB
        );

        // When & Then
        assertThat(config.getResponseType()).isEqualTo(VerifierResponseType.CODE);
    }

    @Test
    @DisplayName("생성: Naver 엔드포인트 설정 검증")
    void constructor_ValidatesNaverEndpoints() {
        // When
        OAuth2NaverConfig config = new OAuth2NaverConfig(
                CLIENT_ID, CLIENT_SECRET, REDIRECT_URI,
                "https://nid.naver.com/oauth2.0/authorize",
                SCOPE,
                "https://nid.naver.com/oauth2.0/token",
                ACCESS_TOKEN_VERB
        );

        // Then
        assertThat(config.getAuthorizeEndpoint()).startsWith("https://nid.naver.com");
        assertThat(config.getAccessTokenUri()).startsWith("https://nid.naver.com");
    }
}
