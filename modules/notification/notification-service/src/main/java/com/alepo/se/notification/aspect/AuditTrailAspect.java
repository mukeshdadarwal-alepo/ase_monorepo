package com.alepo.se.notification.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;



/**
 * The AuditTrailAspect class provides aspect-oriented features to log audit trail
 * information.
 *
 * This class is designed to intercept and log operations related to adding, updating, and
 * deleting entities within the application. It utilizes AOP techniques to weave logging
 * behavior into the application's execution at runtime.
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
     * Logs the addition of a new entity to the audit trail.
     *
     * This method is responsible for logging the creation of new entities. It works with
     * an aspect-oriented programming approach to automatically log the event when a new
     * entity is added to the system.
     *
     * @param joinPoint The join point providing the context of the add operation.
     * @param objectToLog The newly created object that needs to be logged.
     * @throws Throwable if there is an issue during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.notification.service.base.*) && execution(* com.alepo.se.notification.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update of an entity in the audit trail.
     *
     * This method captures the event of an entity update and logs necessary information.
     * It is invoked by an AOP framework when an update operation is performed, allowing
     * for transparent logging of changes made to the entity.
     *
     * @param joinPoint The join point that encapsulates details of the intercepted update
     *            operation.
     * @param objectToLog The object that contains the updated state of the entity.
     * @throws Throwable if logging fails or an exception is thrown during the update
     *             process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.notification.service.base.*) && execution(* com.alepo.se.notification.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion of an entity in the audit trail.
     *
     * This method intercepts the deletion operation and logs the relevant details such as
     * the entity being deleted and the context of the operation. It is designed to be
     * triggered by an aspect-oriented programming framework around the delete method.
     *
     * @param joinPoint The join point providing the context in which the deletion occurs.
     * @param objectToLog The object representing the entity being deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.notification.service.base.*) &&  execution(* com.alepo.se.notification.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
