package org.scriptonbasestar.oauth.client.type;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for SignatureType enum
 */
@DisplayName("SignatureType 테스트")
class SignatureTypeTest {

	@Test
	@DisplayName("열거형: 모든 값 확인")
	void values_shouldContainAllSignatureTypes() {
		SignatureType[] types = SignatureType.values();

		assertThat(types).hasSize(2);
		assertThat(types).containsExactly(SignatureType.Header, SignatureType.QueryString);
	}

	@Test
	@DisplayName("valueOf: Header 값 확인")
	void valueOf_shouldReturnHeaderType() {
		SignatureType type = SignatureType.valueOf("Header");

		assertThat(type).isEqualTo(SignatureType.Header);
	}

	@Test
	@DisplayName("valueOf: QueryString 값 확인")
	void valueOf_shouldReturnQueryStringType() {
		SignatureType type = SignatureType.valueOf("QueryString");

		assertThat(type).isEqualTo(SignatureType.QueryString);
	}

	@Test
	@DisplayName("열거형: 순서 확인")
	void ordinal_shouldReturnCorrectOrder() {
		assertThat(SignatureType.Header.ordinal()).isEqualTo(0);
		assertThat(SignatureType.QueryString.ordinal()).isEqualTo(1);
	}

	@Test
	@DisplayName("열거형: name() 확인")
	void name_shouldReturnCorrectName() {
		assertThat(SignatureType.Header.name()).isEqualTo("Header");
		assertThat(SignatureType.QueryString.name()).isEqualTo("QueryString");
	}
}
