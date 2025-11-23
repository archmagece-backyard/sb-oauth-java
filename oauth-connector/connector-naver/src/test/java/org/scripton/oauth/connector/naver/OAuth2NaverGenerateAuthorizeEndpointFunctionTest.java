package org.scripton.oauth.connector.naver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.model.State;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2NaverGenerateAuthorizeEndpointFunction 테스트")
class OAuth2NaverGenerateAuthorizeEndpointFunctionTest {

    private OAuth2NaverConfig config;
    private OAuth2NaverGenerateAuthorizeEndpointFunction function;

    @BeforeEach
    void setUp() {
        config = new OAuth2NaverConfig(
                "naver-client-id",
                "naver-client-secret",
                "http://localhost:8080/oauth/naver/callback",
                "https://nid.naver.com/oauth2.0/authorize",
                "", // Naver doesn't use scope parameter
                "https://nid.naver.com/oauth2.0/token",
                OAuthHttpVerb.POST
        );
        function = new OAuth2NaverGenerateAuthorizeEndpointFunction(config);
    }

    @Test
    @DisplayName("generate: 정상적인 state로 authorization URL 생성 성공")
    void generate_WithValidState_ReturnsAuthorizationUrl() {
        State state = new State("test-state-123");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotNull();
        assertThat(authUrl).startsWith("https://nid.naver.com/oauth2.0/authorize?");
        assertThat(authUrl).contains("client_id=naver-client-id");
        assertThat(authUrl).contains("redirect_uri=");
        assertThat(authUrl).contains("response_type=code");
        assertThat(authUrl).contains("state=test-state-123");
    }

    @Test
    @DisplayName("generate: null state로 호출 시 예외 발생")
    void generate_WithNullState_ThrowsException() {
        assertThatThrownBy(() -> function.generate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("state must not null");
    }

    @Test
    @DisplayName("generate: scope 파라미터 미포함 (Naver 특성)")
    void generate_DoesNotIncludeScopeParameter() {
        // Naver does not use scope parameter (commented out in implementation)
        State state = new State("test-state");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotNull();
        assertThat(authUrl).doesNotContain("scope=");
    }

    @Test
    @DisplayName("generate: authorization URL 형식 검증")
    void generate_ValidatesUrlFormat() {
        State state = new State("test-state");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotEmpty();
        assertThat(authUrl).startsWith("https://");
        assertThat(authUrl).contains("nid.naver.com");
    }

    @Test
    @DisplayName("generate: 동일한 state로 여러 번 호출 시 동일한 URL 반환")
    void generate_WithSameState_ReturnsSameUrl() {
        State state = new State("same-state");
        String authUrl1 = function.generate(state);
        String authUrl2 = function.generate(state);

        assertThat(authUrl1).isEqualTo(authUrl2);
    }
}
