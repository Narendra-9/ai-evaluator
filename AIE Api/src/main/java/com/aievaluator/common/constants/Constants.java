package com.aievaluator.common.constants;

/**
 * Constants is a utility class that holds common constant values
 * used throughout the application.
 */
public class Constants {
	
    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * @throws UnsupportedOperationException if an attempt is made to instantiate this class
     */
    private Constants() {
        throw new UnsupportedOperationException("Cannot instantiate utility class");
    }
    

    public static final String LOGIN_MESSAGE = "Welcome Back";
    public static final String INALID_CREDENTIALS = "Invalid Credentials";

}
