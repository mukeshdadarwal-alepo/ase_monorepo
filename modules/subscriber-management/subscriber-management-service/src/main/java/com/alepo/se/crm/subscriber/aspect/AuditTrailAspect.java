package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting actions such as add, update,
 * and delete on entities and logging them for audit purposes. It uses Aspect-Oriented
 * Programming (AOP) to weave cross-cutting concerns like auditing into the application.
 * It ensures that all the relevant entity state changes are captured without polluting
 * the business logic with audit code.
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
     * Records the creation of a new entity in the audit trail. This method is called
     * through AOP based on the annotation @AuditAdd on the target method. It captures the
     * initial state of the newly created entity for future auditing.
     *
     * @param joinPoint The join point that provides the context in which the entity
     *            creation is taking place.
     * @param objectToLog The new entity object that has been created and needs to be
     *            logged.
     * @throws Throwable if an error occurs during the logging of the audit information.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update action of an entity in the audit trail. This method is invoked
     * through AOP when a method annotated with @AuditUpdate is executed. It captures the
     * before and after state of the entity being updated to ensure that changes can be
     * reviewed and audited later.
     *
     * @param joinPoint The join point providing the context where the update action has
     *            been invoked.
     * @param objectToLog The entity object that has been updated, typically containing
     *            the new state.
     * @throws Throwable if any exception occurs during the audit logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion action of an entity in the audit trail. This method is triggered
     * via aspect-oriented programming (AOP) around a method annotated with @AuditDelete.
     * It captures the state of the entity being deleted and records it for auditing
     * purposes.
     *
     * @param joinPoint The join point providing the context where the deletion action has
     *            been invoked.
     * @param objectToLog The entity object that is being deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) &&  execution(* com.alepo.se.crm.subscriber.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
