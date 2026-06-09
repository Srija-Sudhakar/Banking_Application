package edu.project.Banking_Application.Exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class NotFoudException extends RuntimeException {
	
	private String resourceName;
	private String fieldName;
	private Long fieldId;
	
	@Override
	public String getMessage() {
		return resourceName + "Not found for " + fieldName + "=" + fieldId;
	}
}
