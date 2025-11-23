package org.scriptonbasestar.oauth.client.http;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.scriptonbasestar.oauth.client.OAuth20Constants;
import org.scriptonbasestar.oauth.client.model.State;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test class for Param
 */
@DisplayName("Param 테스트")
class ParamTest {

	@Test
	@DisplayName("생성: 유효한 키와 값으로 Param 생성")
	void constructor_withValidKeyAndValue_shouldCreateParam() {
		Param param = new Param("key", "value");
		assertThat(param.getKey()).isEqualTo("key");
		assertThat(param.getValues()).containsExactly("value");
	}

	@Test
	@DisplayName("생성: 다중 값으로 Param 생성")
	void constructor_withMultipleValues_shouldStoreAllValues() {
		Param param = new Param("key", "value1", "value2", "value3");
		assertThat(param.getKey()).isEqualTo("key");
		assertThat(param.getValues()).containsExactly("value1", "value2", "value3");
	}

	@Test
	@DisplayName("생성: OAuth20Constants 키로 Param 생성")
	void constructor_withOAuth20Constants_shouldCreateParam() {
		Param param = new Param(OAuth20Constants.CLIENT_ID, "my-client-id");
		assertThat(param.getKey()).isEqualTo("client_id");
		assertThat(param.getValues()).containsExactly("my-client-id");
	}

	@Test
	@DisplayName("생성: ValueModel 배열로 Param 생성")
	void constructor_withValueModels_shouldCreateParam() {
		State state1 = new State("state1");
		State state2 = new State("state2");

		Param param = new Param("state", state1, state2);

		assertThat(param.getKey()).isEqualTo("state");
		assertThat(param.getValues()).containsExactly("state1", "state2");
	}

	@Test
	@DisplayName("생성: OAuth20Constants 키와 ValueModel 배열로 Param 생성")
	void constructor_withOAuth20ConstantsAndValueModels_shouldCreateParam() {
		State state = new State("my-state-value");

		Param param = new Param(OAuth20Constants.STATE, state);

		assertThat(param.getKey()).isEqualTo("state");
		assertThat(param.getValues()).containsExactly("my-state-value");
	}

	@Test
	@DisplayName("생성: 빈 키로 예외 발생")
	void constructor_withEmptyKey_shouldThrowException() {
		assertThatThrownBy(() -> new Param("", new String[]{"value"}))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("Param.key will not empty");
	}

	@Test
	@DisplayName("생성: null 키로 예외 발생")
	void constructor_withNullKey_shouldThrowException() {
		assertThatThrownBy(() -> new Param((String) null, "value"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("생성: 빈 값 배열로 예외 발생")
	void constructor_withEmptyValues_shouldThrowException() {
		assertThatThrownBy(() -> new Param("key", new String[0]))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("Param.value will not empty");
	}

	@Test
	@DisplayName("equals: 동일한 키와 값으로 true 반환")
	void equals_withSameKeyAndValues_shouldReturnTrue() {
		Param param1 = new Param("key", "value1", "value2");
		Param param2 = new Param("key", "value1", "value2");
		assertThat(param1).isEqualTo(param2);
	}

	@Test
	@DisplayName("equals: 다른 키로 false 반환")
	void equals_withDifferentKey_shouldReturnFalse() {
		Param param1 = new Param("key1", "value");
		Param param2 = new Param("key2", "value");
		assertThat(param1).isNotEqualTo(param2);
	}

	@Test
	@DisplayName("equals: 다른 값으로 false 반환")
	void equals_withDifferentValues_shouldReturnFalse() {
		Param param1 = new Param("key", "value1");
		Param param2 = new Param("key", "value2");
		assertThat(param1).isNotEqualTo(param2);
	}

	@Test
	@DisplayName("equals: 동일 인스턴스로 true 반환")
	void equals_withSameInstance_shouldReturnTrue() {
		Param param = new Param("key", "value");
		assertThat(param).isEqualTo(param);
	}

	@Test
	@DisplayName("equals: null로 false 반환")
	void equals_withNull_shouldReturnFalse() {
		Param param = new Param("key", "value");
		assertThat(param).isNotEqualTo(null);
	}

	@Test
	@DisplayName("equals: 다른 클래스 타입으로 false 반환")
	void equals_withDifferentClass_shouldReturnFalse() {
		Param param = new Param("key", "value");
		String differentClass = "not a Param";
		assertThat(param).isNotEqualTo(differentClass);
	}

	@Test
	@DisplayName("hashCode: 동일한 키와 값으로 동일한 해시 반환")
	void hashCode_withSameKeyAndValues_shouldReturnSameHash() {
		Param param1 = new Param("key", "value1", "value2");
		Param param2 = new Param("key", "value1", "value2");
		assertThat(param1.hashCode()).isEqualTo(param2.hashCode());
	}

	@Test
	@DisplayName("hashCode: 다른 파라미터로 다른 해시 반환")
	void hashCode_withDifferentParams_shouldReturnDifferentHash() {
		Param param1 = new Param("key1", "value");
		Param param2 = new Param("key2", "value");
		assertThat(param1.hashCode()).isNotEqualTo(param2.hashCode());
	}
}
