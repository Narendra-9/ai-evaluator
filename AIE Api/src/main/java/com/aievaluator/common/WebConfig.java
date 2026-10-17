package com.aievaluator.common;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;


/**
 * Web configuration class that sets up Cross-Origin Resource Sharing (CORS) settings
 * for the entire Spring WebFlux application.
 * 
 * <p>This configuration allows requests from any origin without credentials (cookies, headers),
 * and supports common HTTP methods and headers. This is suitable for public APIs or development environments.
 * 
 * <p><b>Note:</b> When using {@code allowedOrigins("*")}, {@code allowCredentials} must be set to {@code false}
 * due to CORS security restrictions.
 * 
 * @see <a href="https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS">MDN CORS documentation</a>
 * @see <a href="https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/reactive/config/CorsRegistry.html">Spring CorsRegistry</a>
 */
@Configuration
public class WebConfig implements WebFluxConfigurer {
	
	
    /**
     * Configure CORS settings to allow cross-origin requests.
     * 
     * <ul>
     *   <li>Allows all origins ({@code *})</li>
     *   <li>Supports HTTP methods: GET, POST, PUT, DELETE, OPTIONS</li>
     *   <li>Allows all headers</li>
     *   <li>Does not allow credentials due to use of wildcard origin</li>
     * </ul>
     * 
     * @param registry the {@link CorsRegistry} to apply CORS settings to
     */
	@Override
	public void addCorsMappings(CorsRegistry registry) {
	    registry.addMapping("/**")
	            .allowedOrigins("*")
	            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
	            .allowedHeaders("*")
	            .allowCredentials(false);
	}
}
