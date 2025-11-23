package org.scriptonbasestar.oauth.client.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for OAuthException
 */
@DisplayName("OAuthException 테스트")
class OAuthExceptionTest {

	@Test
	@DisplayName("생성: 메시지만으로 예외 생성")
	void constructor_withMessage_createsException() {
		// Given
		String message = "OAuth authentication failed";

		// When
		OAuthException exception = new OAuthParamException(message); // Using subclass since OAuthException is sealed

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isNull();
	}

	@Test
	@DisplayName("생성: Throwable만으로 예외 생성 (기본 메시지 사용)")
	void constructor_withThrowable_createsExceptionWithDefaultMessage() {
		// Given
		Throwable cause = new IllegalStateException("Invalid state");

		// When
		OAuthException exception = new OAuthParamException(cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo("파라미터 오류");
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("생성: 메시지와 Throwable로 예외 생성")
	void constructor_withMessageAndThrowable_createsException() {
		// Given
		String message = "OAuth token validation failed";
		Throwable cause = new IllegalArgumentException("Invalid token format");

		// When
		OAuthException exception = new OAuthParamException(message, cause);

		// Then
		assertThat(exception).isNotNull();
		assertThat(exception.getMessage()).isEqualTo(message);
		assertThat(exception.getCause()).isSameAs(cause);
	}

	@Test
	@DisplayName("상속: RuntimeException을 확장함")
	void inheritance_extendsRuntimeException() {
		// Given
		OAuthException exception = new OAuthParamException("test");

		// Then
		assertThat(exception).isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("sealed class: 허용된 하위 클래스만 존재")
	void sealedClass_permitsOnlyDeclaredSubclasses() {
		// Given - OAuthException의 허용된 하위 클래스들
		Class<?>[] permittedSubclasses = OAuthException.class.getPermittedSubclasses();

		// Then - sealed class는 허용된 하위 클래스 목록을 가짐
		assertThat(permittedSubclasses).isNotNull();
		assertThat(permittedSubclasses).containsExactlyInAnyOrder(
			OAuthAuthException.class,
			OAuthInitException.class,
			OAuthNetworkException.class,
			OAuthNetworkRemoteException.class,
			OAuthParamException.class,
			OAuthParsingException.class,
			OAuthUnknownException.class
		);
	}
}
