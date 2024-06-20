package com.alepo.se.workflow.handler.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class, provides aspect-oriented features to log different types of
 * operations such as add, update, and delete within the system's audit trail. It is
 * intended to be applied across various points in the application to ensure that all
 * relevant data changes are captured for audit purposes.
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
     * Logs the creation of a new entity in the system's audit trail. This method is
     * activated when a new entity is added to the system. It captures the initial state
     * of the entity along with any relevant creation details.
     *
     * @param joinPoint The join point providing the context where the entity was added.
     * @param objectToLog The new entity that was added, to be logged in the audit trail.
     * @throws Throwable if any exception occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.administrator.service.base.*) && execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.add*(..)) && !execution(* com.alepo.se.administrator.service.base.ActionLogLocalServiceBaseImpl.addActionLog(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update of an entity within the system's audit trail. This method is
     * invoked after an update operation has been performed on an entity. It records the
     * state of the entity both before and after the update, capturing the changes made.
     *
     * @param joinPoint The join point providing the context where the update operation
     *            took place.
     * @param objectToLog The entity that has been updated, to be logged in the audit
     *            trail.
     * @throws Throwable if any exception occurs during the logging process.
     * 
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.administrator.service.base.*) && execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion of an entity in the system's audit trail. This method is
     * triggered after an entity has been successfully deleted. It captures the relevant
     * details about the deletion operation and the state of the entity just before
     * deletion.
     *
     * @param joinPoint The join point providing the context where the delete operation
     *            occurred.
     * @param objectToLog The entity that was deleted, to be logged in the audit trail.
     * @throws Throwable if any exception occurs during the logging process.
     * 
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.administrator.service.base.*) &&  execution(* com.alepo.se.administrator.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
