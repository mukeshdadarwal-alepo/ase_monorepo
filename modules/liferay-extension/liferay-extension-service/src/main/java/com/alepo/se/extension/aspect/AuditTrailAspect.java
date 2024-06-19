package com.alepo.se.extension.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for providing audit logging functionality
 * across the system. It uses Aspect-Oriented Programming (AOP) to intercept relevant
 * operations such as add, update, and delete to maintain a comprehensive audit trail. The
 * class defines advice that is applied at various join points to ensure that all
 * significant entity lifecycle events are captured for auditing purposes.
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


    @AfterReturning(
            pointcut = "within(com.alepo.se.extension.service.base.*) && execution(* com.alepo.se.extension.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    /**
     * Records the addition of new entities to the system for audit tracking. This method
     * intercepts the creation of new entities and logs relevant information such as the
     * type of entity and its initial state upon creation.
     *
     * @param joinPoint The join point that provides the context where the creation
     *            operation is intercepted.
     * @param objectToLog The new entity that is being added to the system.
     * @throws Throwable if an error occurs during the audit logging process.
     *
     * @AIGeneratedComment.
     */
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    @AfterReturning(
            pointcut = "within(com.alepo.se.extension.service.base.*) && execution(* com.alepo.se.extension.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    /**
     * Captures the update events of entities within the system for auditing. This method
     * hooks into the update process, logging the state of an entity before and after the
     * update to provide a comprehensive audit trail.
     *
     * @param joinPoint The join point that provides the context in which the update
     *            operation occurs.
     * @param objectToLog The entity that has been updated, containing the new state.
     * @throws Throwable if any exception arises during the logging of the update event.
     *
     * @AIGeneratedComment.
     */
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    @AfterReturning(
            pointcut = "within(com.alepo.se.extension.service.base.*) &&  execution(* com.alepo.se.extension.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    /**
     * Logs the deletion of an entity in the system for audit purposes. This method
     * intercepts the execution of delete operations and records necessary information
     * such as the type of entity and the specific instance that was deleted.
     *
     * @param joinPoint The join point providing the context where the delete operation is
     *            intercepted.
     * @param objectToLog The specific instance of the entity that was deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
