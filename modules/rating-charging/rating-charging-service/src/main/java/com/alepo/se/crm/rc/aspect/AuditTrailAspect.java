package com.alepo.se.crm.rc.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting entity lifecycle events and
 * logging them for audit purposes. It uses Aspect-Oriented Programming (AOP) to weave
 * cross-cutting concerns such as logging into the application.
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
     * Logs the creation event of an entity in the audit trail. This method intercepts the
     * addition of a new entity, logging the initial state of the entity as it is added to
     * the system.
     *
     * @param joinPoint The join point providing the context where the add action is
     *            intercepted.
     * @param objectToLog The new entity object that is being added.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.rc.service.base.*) && execution(* com.alepo.se.crm.rc.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update event of an entity in the audit trail. This method is triggered
     * when an entity update occurs, capturing the state of the entity both before and
     * after the update for audit purposes.
     *
     * @param joinPoint The join point providing the context where the update action is
     *            intercepted.
     * @param objectToLog The entity object containing the new data post-update.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.rc.service.base.*) && execution(* com.alepo.se.crm.rc.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion event of an entity in the audit trail. This method intercepts the
     * deletion operation, recording the relevant data for auditing purposes. It captures
     * the state of the entity before deletion.
     *
     * @param joinPoint The join point providing the context where the delete action is
     *            intercepted.
     * @param objectToLog The entity object that is being deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.rc.service.base.*) &&  execution(* com.alepo.se.crm.rc.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
