package com.alepo.se.workflow.handler.aspect;

import com.alepo.se.workflow.audit.AuditTrailHelper;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;

@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AuditTrailAspect {

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.base.*) && execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.add*(..)) && !execution(* com.alepo.se.administrator.service.base.ActionLogLocalServiceBaseImpl.addActionLog(..))", returning = "objectToLog")
	public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailHelper.getInstance().logUpdateAuditTrail(objectToLog);
	}

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.base.*) && execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.update*(..))", returning = "objectToLog")
	public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailHelper.getInstance().logUpdateAuditTrail(objectToLog);
	}

	@AfterReturning(pointcut = "within(com.alepo.se.administrator.service.base.*) &&  execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.delete*(..))", returning = "objectToLog")
	public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable {
		AuditTrailHelper.getInstance().logUpdateAuditTrail(objectToLog);
	}

}
