package com.alepo.se.crm.inventory.model.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting operations on entities that
 * require auditing. It works with AOP (Aspect-Oriented Programming) to log add, update,
 * and delete actions performed on entities, ensuring that an audit trail is maintained.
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
     * Logs the audit trail for add/create operations. This method is called by an aspect
     * that intercepts add operations on entities. It captures the state of the entity
     * after it is created and logs it for auditing purposes.
     *
     * @param joinPoint The join point providing the context where the add operation is
     *            intercepted.
     * @param objectToLog The newly created entity object to be logged.
     * @throws Throwable if any issues arise during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the audit trail for update operations. This method is invoked by an aspect
     * that intercepts update operations on entities. It captures the changes made to the
     * entity and logs them for audit purposes.
     *
     * @param joinPoint The join point providing the context where the update operation is
     *            intercepted.
     * @param objectToLog The entity object that has been updated, containing the new
     *            state.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the audit trail for delete operations. This method is triggered by an aspect
     * that intercepts delete operations on entities. It captures the state of the entity
     * before deletion and logs it for auditing purposes.
     *
     * @param joinPoint The join point providing the context where the delete operation is
     *            intercepted.
     * @param objectToLog The entity object that is being deleted.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) &&  execution(* com.alepo.se.crm.inventory.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
