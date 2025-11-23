package org.scriptonbasestar.oauth.client;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Test class for OAuthConstants
 */
@DisplayName("OAuthConstants 테스트")
class OAuthConstantsTest {

	@Test
	@DisplayName("상수: 모든 값 검증")
	void constants_shouldHaveCorrectValues() {
		assertThat(OAuthConstants.REALM).isEqualTo("realm");
		assertThat(OAuthConstants.PARAM_PREFIX).isEqualTo("oauth_");
		assertThat(OAuthConstants.OUT_OF_BAND).isEqualTo("oob");
		assertThat(OAuthConstants.SCOPE).isEqualTo("scope");
	}

	@Test
	@DisplayName("PARAM_PREFIX: OAuth 파라미터명 생성에 사용 가능")
	void paramPrefix_shouldBeUsableForBuilding() {
		String paramName = OAuthConstants.PARAM_PREFIX + "token";
		assertThat(paramName).isEqualTo("oauth_token");
	}

	@Test
	@DisplayName("생성자: 유틸리티 클래스 인스턴스화 방지")
	void constructor_utilityClass_throwsAssertionError() {
		assertThatThrownBy(() -> {
			var constructor = OAuthConstants.class.getDeclaredConstructor();
			constructor.setAccessible(true);
			constructor.newInstance();
		})
			.hasCauseInstanceOf(AssertionError.class)
			.hasRootCauseMessage("Utility class should not be instantiated");
	}

	@Test
	@DisplayName("상수: 불변성 검증 (public static final)")
	void constants_areFinalFields() throws NoSuchFieldException {
		// Given - 모든 public static final 상수 필드
		var realmField = OAuthConstants.class.getDeclaredField("REALM");
		var paramPrefixField = OAuthConstants.class.getDeclaredField("PARAM_PREFIX");
		var outOfBandField = OAuthConstants.class.getDeclaredField("OUT_OF_BAND");
		var scopeField = OAuthConstants.class.getDeclaredField("SCOPE");

		// Then - 모든 필드가 final이어야 함
		assertThat(java.lang.reflect.Modifier.isFinal(realmField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isFinal(paramPrefixField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isFinal(outOfBandField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isFinal(scopeField.getModifiers())).isTrue();

		// Then - 모든 필드가 static이어야 함
		assertThat(java.lang.reflect.Modifier.isStatic(realmField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isStatic(paramPrefixField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isStatic(outOfBandField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isStatic(scopeField.getModifiers())).isTrue();

		// Then - 모든 필드가 public이어야 함
		assertThat(java.lang.reflect.Modifier.isPublic(realmField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isPublic(paramPrefixField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isPublic(outOfBandField.getModifiers())).isTrue();
		assertThat(java.lang.reflect.Modifier.isPublic(scopeField.getModifiers())).isTrue();
	}
}
