package ra.edu.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.dto.ApiResponse;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> badRequest(BadRequestException ex) {
        log.error("Bad request", ex);
        return ResponseEntity.badRequest().body(new ApiResponse<>(400, ex.getMessage(), null));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> notFound(NotFoundException ex) {
        log.error("Not found", ex);
        return ResponseEntity.status(404).body(new ApiResponse<>(404, ex.getMessage(), null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> system(Exception ex) {
        log.error("System error", ex);
        return ResponseEntity.status(500).body(new ApiResponse<>(500, "Internal Server Error", null));
    }
}
