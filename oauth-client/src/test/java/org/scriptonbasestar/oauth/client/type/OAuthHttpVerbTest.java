package org.scriptonbasestar.oauth.client.type;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthHttpVerb enum
 */
@DisplayName("OAuthHttpVerb 테스트")
class OAuthHttpVerbTest {

	@Test
	@DisplayName("열거형: 모든 값 확인")
	void values_shouldContainAllHttpVerbs() {
		OAuthHttpVerb[] verbs = OAuthHttpVerb.values();

		assertThat(verbs).hasSize(2);
		assertThat(verbs).containsExactly(OAuthHttpVerb.POST, OAuthHttpVerb.GET);
	}

	@Test
	@DisplayName("valueOf: POST 값 확인")
	void valueOf_shouldReturnPostVerb() {
		OAuthHttpVerb verb = OAuthHttpVerb.valueOf("POST");

		assertThat(verb).isEqualTo(OAuthHttpVerb.POST);
	}

	@Test
	@DisplayName("valueOf: GET 값 확인")
	void valueOf_shouldReturnGetVerb() {
		OAuthHttpVerb verb = OAuthHttpVerb.valueOf("GET");

		assertThat(verb).isEqualTo(OAuthHttpVerb.GET);
	}

	@Test
	@DisplayName("열거형: 순서 확인")
	void ordinal_shouldReturnCorrectOrder() {
		assertThat(OAuthHttpVerb.POST.ordinal()).isEqualTo(0);
		assertThat(OAuthHttpVerb.GET.ordinal()).isEqualTo(1);
	}

	@Test
	@DisplayName("열거형: name() 확인")
	void name_shouldReturnCorrectName() {
		assertThat(OAuthHttpVerb.POST.name()).isEqualTo("POST");
		assertThat(OAuthHttpVerb.GET.name()).isEqualTo("GET");
	}
}
