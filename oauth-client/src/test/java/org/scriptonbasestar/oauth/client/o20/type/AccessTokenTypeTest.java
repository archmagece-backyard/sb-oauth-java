package org.scriptonbasestar.oauth.client.o20.type;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for AccessTokenType enum
 */
@DisplayName("AccessTokenType 테스트")
class AccessTokenTypeTest {

	@Test
	@DisplayName("BEARER: 값 확인")
	void bearer_shouldHaveCorrectValue() {
		assertThat(AccessTokenType.BEARER.getValue()).isEqualToIgnoringCase("bearer");
	}

	@Test
	@DisplayName("MAC: 값 확인")
	void mac_shouldHaveCorrectValue() {
		assertThat(AccessTokenType.MAC.getValue()).isEqualToIgnoringCase("mac");
	}

	@Test
	@DisplayName("열거형: 모든 값의 대문자 일관성 확인")
	void allValues_shouldReturnConsistentUpperCaseValues() {
		for (AccessTokenType type : AccessTokenType.values()) {
			assertThat(type.getValue()).isNotNull();
			assertThat(type.getValue()).isNotEmpty();
			assertThat(type.getValue()).isEqualTo(type.getValue().toUpperCase());
		}
	}

	@Test
	@DisplayName("toString: 값 반환 확인")
	void toString_shouldReturnValue() {
		assertThat(AccessTokenType.BEARER.toString()).isEqualToIgnoringCase("BEARER");
		assertThat(AccessTokenType.MAC.toString()).isEqualToIgnoringCase("MAC");
	}

	@Test
	@DisplayName("열거형: 모든 값 확인")
	void values_shouldContainAllTypes() {
		AccessTokenType[] types = AccessTokenType.values();
		assertThat(types).hasSize(2);
		assertThat(types).containsExactly(AccessTokenType.BEARER, AccessTokenType.MAC);
	}
}
