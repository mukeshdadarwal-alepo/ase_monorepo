package com.alepo.se.crm.billing.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting audit-related method calls
 * and logging them accordingly. It utilizes Aspect-Oriented Programming (AOP) to provide
 * cross-cutting concerns such as logging and security for the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class AuditTrailAspect
{

    public static final int ADD = 1;
    public static final int UPDATE = 2;
    public static final int DELETE = 3;


    /**
     * Logs the addition of an entity to the audit trail. This method intercepts method
     * execution points annotated with @AuditAdd to record the addition event.
     *
     * @param joinPoint The join point providing the context where the addition has
     *            occurred.
     * @param objectToLog The entity that is being added.
     * @throws Throwable if any exception occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.billing.service.base.*) && execution(* com.alepo.se.crm.billing.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update of an entity to the audit trail. This method intercepts method
     * execution points annotated with @AuditUpdate to record the update event.
     *
     * @param joinPoint The join point providing the context where the update has
     *            occurred.
     * @param objectToLog The entity that has been updated.
     * @throws Throwable if any exception occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.billing.service.base.*) && execution(* com.alepo.se.crm.billing.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion of an entity to the audit trail. This method intercepts method
     * execution points annotated with @AuditDelete to record the deletion event.
     *
     * @param joinPoint The join point providing the context where the deletion has
     *            occurred.
     * @param objectToLog The entity that is being deleted.
     * @throws Throwable if any exception occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.billing.service.base.*) &&  execution(* com.alepo.se.crm.billing.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
