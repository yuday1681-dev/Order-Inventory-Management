package springboot.Exception_Handling;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {

	@ExceptionHandler(value = InsufficientStockException.class)
	public ResponseEntity<String> handleStock(InsufficientStockException Exception)
	{
		return ResponseEntity.badRequest().body(Exception.getMessage());
	}

	@ExceptionHandler(value = RuntimeException.class)
	public ResponseEntity<String> handleStock(RuntimeException Exception)
    {
		return ResponseEntity.badRequest().body(Exception.getMessage());
	}

}
