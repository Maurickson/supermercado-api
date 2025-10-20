package br.com.supermercado.gerenciador.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

// @ControllerAdvice informa ao Spring que esta classe irá
// "aconselhar" ou interceptar exceções de todos os Controllers.
@ControllerAdvice
public class RestExceptionHandler {

    // @ExceptionHandler diz: Quando uma exceção do tipo ResourceNotFoundException
    // for lançada, execute este métod
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {

        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "Recurso não encontrado",
                ex.getMessage(), // A mensagem que definimos (ex: "Produto 99 não encontrado")
                Instant.now()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    // Você pode adicionar outros métodos aqui para tratar outras exceções
    // ex: @ExceptionHandler(MethodArgumentNotValidException.class) para erros de validação
}
