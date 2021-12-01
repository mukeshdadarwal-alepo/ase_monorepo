package com.alepo.se.workflow.handler.aspect;

import com.alepo.se.workflow.annotations.Loggable;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.SuppressAjWarnings;
import org.aspectj.lang.reflect.MethodSignature;

@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class LoggingAspect {

	@Before("@annotation(com.alepo.se.workflow.annotations.Loggable)")
	public void beforeLogAspect(JoinPoint joinPoint) {
		_logger.info("LoggingAspect 1");
		// Method Information
		MethodSignature signature = (MethodSignature) joinPoint.getSignature();
		String methodName = joinPoint.getSignature().getName();
		_logger.info("LoggingAspect.logMyAspect()" + methodName);
		//
		_logger.info("Method args names:" + signature.getParameterNames().length);
		Arrays.stream(signature.getParameterNames()).forEach(s -> _logger.info("arg name: " + s));
		// Method annotation
		Method method = signature.getMethod();
		Loggable loggable = method.getAnnotation(Loggable.class);
		_logger.info("Account operation annotation: " + loggable);
		_logger.info("Account operation value: " + loggable.level());
	}

	@Around("@annotation(com.alepo.se.workflow.annotations.Loggable)")
	public Object aroundLogAspect(ProceedingJoinPoint pJoinPoint) throws Throwable {
		Object returnValue = null;
		returnValue = pJoinPoint.proceed();
		_logger.info("LoggingAspect 2");
		// Method Information
		MethodSignature signature = (MethodSignature) pJoinPoint.getSignature();
		String methodName = pJoinPoint.getSignature().getName();
		_logger.info("LoggingAspect.aroundLogAspect()" + methodName);
		// Method annotation
		Method method = signature.getMethod();
		Loggable loggable = method.getAnnotation(Loggable.class);
		_logger.info("Account operation annotation: " + loggable);
		_logger.info("Account operation value: " + loggable.level());
		// Method Information
		_logger.info("LoggingAspect.aroundLogAspect");

		_logger.info("Before Proceeding");

		return returnValue;
	}

	@After("@annotation(com.alepo.se.workflow.annotations.Loggable)")
	public void afterLogAspect(JoinPoint joinPoint) {
		_logger.info("LoggingAspect 3");
		// Method Information
		MethodSignature signature = (MethodSignature) joinPoint.getSignature();
		String methodName = joinPoint.getSignature().getName();
		_logger.info("LoggingAspect.afterLogAspect()" + methodName);
		// Method annotation
		Method method = signature.getMethod();
		Loggable loggable = method.getAnnotation(Loggable.class);
		_logger.info("Account operation annotation: " + loggable);
		_logger.info("Account operation value: " + loggable.level());
	}

	@AfterReturning("@annotation(com.alepo.se.workflow.annotations.Loggable)")
	public void afterReturningLogAspect(JoinPoint joinPoint) {
		_logger.info("LoggingAspect 4");
		// Method Information
		MethodSignature signature = (MethodSignature) joinPoint.getSignature();
		String methodName = joinPoint.getSignature().getName();
		_logger.info("LoggingAspect.afterReturningLogAspect()" + methodName);
		// Method annotation
		Method method = signature.getMethod();
		Loggable loggable = method.getAnnotation(Loggable.class);
		_logger.info("Account operation annotation: " + loggable);
		_logger.info("Account operation value: " + loggable.level());

	}

	@AfterReturning(pointcut = "execution(* com.alepo.se.workflow.handler.DelegateHandler.process(..))", returning = "responseValue")
	public void logAfterReturningWithoutAnnotation(Object responseValue) throws Throwable {
		System.out.println("****LoggingAspect.logAfterReturningGetEmployee() 5");
	}

	@AfterReturning(pointcut = "execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.update*(..))", returning = "objectToLog")
	public void logAfterReturningUpdateEntity(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		_logger.info(("****Entity Update 6" + objectToLog.getClass().getName());

		// Method Information
		MethodSignature signature = (MethodSignature) joinPoint.getSignature();
		String methodName = joinPoint.getSignature().getName();
		_logger.info("LoggingAspect.logAfterReturningUpdateEntity()" + methodName);
		// Method annotation
		_logger.info("Signature: " + signature.getDeclaringType());
		// Method Information
		_logger.info("LoggingAspect.logAfterReturningUpdateEntity");
	}

	private static Log _logger = LogFactoryUtil.getLog(DelegateHandler.class);
}
