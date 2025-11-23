package org.scriptonbasestar.oauth.client.type;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for GrantType enum
 */
@DisplayName("GrantType 테스트")
class GrantTypeTest {

	@Test
	@DisplayName("AUTHORIZATION_CODE: 값 확인")
	void authorization_code_shouldHaveCorrectValue() {
		assertThat(GrantType.AUTHORIZATION_CODE.getValue()).isEqualTo("authorization_code");
	}

	@Test
	@DisplayName("PASSWORD: 값 확인")
	void password_shouldHaveCorrectValue() {
		assertThat(GrantType.PASSWORD.getValue()).isEqualTo("password");
	}

	@Test
	@DisplayName("IMPLICIT: 값 확인")
	void implicit_shouldHaveCorrectValue() {
		assertThat(GrantType.IMPLICIT.getValue()).isEqualTo("implicit");
	}

	@Test
	@DisplayName("CLIENT_CREDENTIALS: 값 확인")
	void client_credentials_shouldHaveCorrectValue() {
		assertThat(GrantType.CLIENT_CREDENTIALS.getValue()).isEqualTo("client_credentials");
	}

	@Test
	@DisplayName("REFRESH_TOKEN: 값 확인")
	void refresh_token_shouldHaveCorrectValue() {
		assertThat(GrantType.REFRESH_TOKEN.getValue()).isEqualTo("refresh_token");
	}

	@Test
	@DisplayName("열거형: 모든 값의 일관성 확인")
	void allValues_shouldReturnConsistentValues() {
		for (GrantType type : GrantType.values()) {
			assertThat(type.getValue()).isNotNull();
			assertThat(type.getValue()).isNotEmpty();
		}
	}

	@Test
	@DisplayName("toString: 값 반환 확인")
	void toString_shouldReturnValue() {
		assertThat(GrantType.AUTHORIZATION_CODE.toString()).isEqualTo("authorization_code");
		assertThat(GrantType.PASSWORD.toString()).isEqualTo("password");
		assertThat(GrantType.IMPLICIT.toString()).isEqualTo("implicit");
		assertThat(GrantType.CLIENT_CREDENTIALS.toString()).isEqualTo("client_credentials");
		assertThat(GrantType.REFRESH_TOKEN.toString()).isEqualTo("refresh_token");
	}

	@Test
	@DisplayName("열거형: 모든 값 확인")
	void values_shouldContainAllTypes() {
		GrantType[] types = GrantType.values();
		assertThat(types).hasSize(5);
		assertThat(types).containsExactly(
			GrantType.AUTHORIZATION_CODE,
			GrantType.PASSWORD,
			GrantType.IMPLICIT,
			GrantType.CLIENT_CREDENTIALS,
			GrantType.REFRESH_TOKEN
		);
	}
}
