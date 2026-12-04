package fr.asr.calculator.exception;

import static fr.asr.calculator.exception.ExceptionType.AUTH_INVALID_CREDENTIALS;
import static org.assertj.core.api.Assertions.assertThat;

import fr.asr.calculator.data.dto.error.ErrorResponseDTO;
import fr.asr.calculator.exception.functionnal.AuthException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void authExceptionReturnsUnauthorized() {
        ResponseEntity<ErrorResponseDTO> response =
                handler.handleAuthException(new AuthException(AUTH_INVALID_CREDENTIALS));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getStatus()).isEqualTo(HttpStatus.UNAUTHORIZED.value());
        assertThat(response.getBody().getError()).isEqualTo(AUTH_INVALID_CREDENTIALS);
    }
}
