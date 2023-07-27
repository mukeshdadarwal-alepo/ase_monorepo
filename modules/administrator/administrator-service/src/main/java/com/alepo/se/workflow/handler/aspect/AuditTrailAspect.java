package com.alepo.se.workflow.handler.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;

@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AuditTrailAspect {

	/** The Constant ADD. */
	public static final int ADD = 1;
	/** The Constant UPDATE. */
	public static final int UPDATE = 2;
	/** The Constant DELETE. */
	public static final int DELETE = 3;

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.impl.*) && execution(* com.alepo.se.administrator.service.impl.*LocalServiceImpl.add*(..)) && !execution(* com.alepo.se.administrator.service.impl.ActionLogLocalLocalServiceImpl.addActionLog(..))", returning = "objectToLog")
	public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
	}

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.impl.*) && execution(* com.alepo.se.administrator.service.impl.*LocalServiceImpl.update*(..))", returning = "objectToLog")
	public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
	}

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.impl.*) &&  execution(* com.alepo.se.administrator.service.impl.*LocalServiceImpl.delete*(..))", returning = "objectToLog")
	public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
	}

}
