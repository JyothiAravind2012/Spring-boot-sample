package com.example.springbootsample.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoginAspect {
	
	private static final Logger logger = LoggerFactory.getLogger(LoginAspect.class);
	
	
	@Pointcut("execution(* com.example.springbootsample.service.*.*(..))")
	public void serviceLayer() {
		
	}
	
	@Around("serviceLayer()")
	public Object doLoggingAroundExecution(ProceedingJoinPoint pjp) throws Throwable {
		
		long start = System.currentTimeMillis();
		logger.info("Calling method {}", pjp.getSignature().getName());
		Object result = pjp.proceed();
		long end = System.currentTimeMillis();
		logger.info("Exited from method {}", pjp.getSignature().getName());
		logger.info("Time taken {} ms", end-start);
		return result;
	}

}
