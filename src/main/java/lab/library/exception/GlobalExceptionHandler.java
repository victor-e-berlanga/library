package lab.library.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PrestamoNoEncontradoException.class)
    public ProblemDetail ausente(PrestamoNoEncontradoException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
    @ExceptionHandler({MethodArgumentNotValidException.class, IllegalArgumentException.class})
    public ProblemDetail invalido() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
            "Revisa el cuerpo y el formato de los campos.");
    }
}
