package com.aievaluator.common;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AieLoggingAspect {
	
	private static final Logger logger = LogManager.getLogger(AieLoggingAspect.class);

	@Pointcut("execution(* com.aievaluator..*(..))")
	public void aiePointcut() {
		logger.info("Pointcut is set.");
	}

	@Before("aiePointcut()")
	public void logMethodEntry(JoinPoint joinPoint) {
		String className = joinPoint.getTarget().getClass().getSimpleName();
		String methodName = joinPoint.getSignature().getName();
		logger.info(">>> Entering: {}.{}", className, methodName);
	}

	@After("aiePointcut()")
	public void logMethodExit(JoinPoint joinPoint) {
		String className = joinPoint.getTarget().getClass().getSimpleName();
		String methodName = joinPoint.getSignature().getName();
		logger.info("<<< Exiting: {}.{}", className, methodName);
	}

}

