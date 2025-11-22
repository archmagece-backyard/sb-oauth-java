package org.scripton.oauth.connector.kakao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.model.State;
import org.scriptonbasestar.oauth.client.type.OAuthHttpVerb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("OAuth2KakaoGenerateAuthorizeEndpointFunction 테스트")
class OAuth2KakaoGenerateAuthorizeEndpointFunctionTest {

    private OAuth2KakaoConfig config;
    private OAuth2KakaoGenerateAuthorizeEndpointFunction function;

    @BeforeEach
    void setUp() {
        config = new OAuth2KakaoConfig(
                "kakao-rest-api-key", "kakao-admin-key",
                "http://localhost:8080/oauth/kakao/callback",
                "https://kauth.kakao.com/oauth/authorize",
                "profile_nickname,account_email",
                "https://kauth.kakao.com/oauth/token",
                OAuthHttpVerb.POST
        );
        function = new OAuth2KakaoGenerateAuthorizeEndpointFunction(config);
    }

    @Test
    @DisplayName("generate: 정상적인 state로 authorization URL 생성 성공")
    void generate_WithValidState_ReturnsAuthorizationUrl() {
        State state = new State("test-state-123");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotNull();
        assertThat(authUrl).startsWith("https://kauth.kakao.com/oauth/authorize?");
        assertThat(authUrl).contains("client_id=kakao-rest-api-key");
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
    @DisplayName("generate: authorization URL 형식 검증")
    void generate_ValidatesUrlFormat() {
        State state = new State("test-state");
        String authUrl = function.generate(state);

        assertThat(authUrl).isNotEmpty();
        assertThat(authUrl).startsWith("https://");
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
