package org.scriptonbasestar.oauth.client.o20.type;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for VerifierResponseType enum
 */
@DisplayName("VerifierResponseType 테스트")
class VerifierResponseTypeTest {

	@Test
	@DisplayName("CODE: 값 확인")
	void code_shouldHaveCorrectValue() {
		assertThat(VerifierResponseType.CODE.getValue()).isEqualTo("code");
	}

	@Test
	@DisplayName("TOKEN: 값 확인")
	void token_shouldHaveCorrectValue() {
		assertThat(VerifierResponseType.TOKEN.getValue()).isEqualTo("token");
	}

	@Test
	@DisplayName("열거형: 모든 값의 일관성 확인")
	void allValues_shouldReturnConsistentValues() {
		for (VerifierResponseType type : VerifierResponseType.values()) {
			assertThat(type.getValue()).isNotNull();
			assertThat(type.getValue()).isNotEmpty();
		}
	}

	@Test
	@DisplayName("toString: 값 반환 확인")
	void toString_shouldReturnValue() {
		assertThat(VerifierResponseType.CODE.toString()).isEqualTo("code");
		assertThat(VerifierResponseType.TOKEN.toString()).isEqualTo("token");
	}

	@Test
	@DisplayName("열거형: 모든 값 확인")
	void values_shouldContainAllTypes() {
		VerifierResponseType[] types = VerifierResponseType.values();
		assertThat(types).hasSize(2);
		assertThat(types).containsExactly(VerifierResponseType.CODE, VerifierResponseType.TOKEN);
	}
}
