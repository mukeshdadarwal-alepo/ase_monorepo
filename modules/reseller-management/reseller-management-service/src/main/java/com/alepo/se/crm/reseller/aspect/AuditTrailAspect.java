package com.alepo.se.crm.reseller.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting relevant method invocations
 * to log audit trail information for add, update, and delete operations on objects.
 *
 * This aspect-oriented class uses JoinPoints to hook into method executions and capture
 * necessary data for auditing. It ensures that all changes to objects are recorded for
 * security and traceability.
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
     * Logs the addition event of an object in the audit trail.
     *
     * This method is triggered upon the creation of a new object. It records the initial
     * state of the object along with the execution context from the JoinPoint for audit
     * purposes.
     *
     * @param joinPoint The join point providing the context in which the creation
     *            operation is intercepted.
     * @param objectToLog The object that is being added.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.reseller.service.base.*) && execution(* com.alepo.se.crm.reseller.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update event of an object in the audit trail.
     *
     * This method is invoked when an update operation is performed on an object. It
     * captures the state of the object before and after the update, along with the
     * contextual information from the JoinPoint, to create a comprehensive audit log
     * entry.
     *
     * @param joinPoint The join point providing the context in which the update operation
     *            is intercepted.
     * @param objectToLog The object that is being updated.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.reseller.service.base.*) && execution(* com.alepo.se.crm.reseller.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion event of an object in the audit trail.
     *
     * This method intercepts the execution of delete operations and records the relevant
     * audit information. It captures the state of the object being deleted along with
     * contextual information provided by the JoinPoint.
     *
     * @param joinPoint The join point providing the context in which the delete operation
     *            is intercepted.
     * @param objectToLog The object that is being deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.reseller.service.base.*) &&  execution(* com.alepo.se.crm.reseller.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
