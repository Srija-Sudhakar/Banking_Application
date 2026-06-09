package edu.project.Banking_Application.Exception;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler (value = NotFoundException.class)
	public ResponseEntity<String> handleNotFoundException(NotFoundException ex){
	
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler (value = MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
		
		LinkedHashMap<String,String> map = new LinkedHashMap<>();
		
		List<FieldError> errors = ex.getBindingResult(). getFieldErrors();
		
		for (FieldError err : errors) {
			map.put(err.getField(), err.getDefaultMessage());
		}
		return new ResponseEntity<Map<String, String>> (map, HttpStatus.BAD_REQUEST);
	} 
	
}
