package com.aievaluator.common.exceptions;

/**
 * Exception thrown when invalid credentials are provided during authentication.
 * This custom exception indicates that the user has entered incorrect login
 * credentials, such as a wrong username or password, and is not authorized to 
 * access the system.
 * 
 * This class extends {@link RuntimeException} and can be thrown at runtime 
 * without being explicitly declared in the method signature.
 */
public class InvalidCredentialsException extends RuntimeException {

	private static final long serialVersionUID = 1L;

    /**
     * Constructs a new {@code InvalidCredentialsException} with the specified 
     * detail message.
     * 
     * @param message the detail message describing the error
     */
	public InvalidCredentialsException(String message) {
		super(message);
	}

}
