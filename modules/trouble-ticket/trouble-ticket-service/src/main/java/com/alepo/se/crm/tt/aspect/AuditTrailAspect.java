package com.alepo.se.crm.tt.aspect;

import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;

import java.util.Map;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The AuditTrailAspect class is responsible for intercepting operations that affect the
 * state of the system and logging them for audit purposes.
 *
 * This aspect-oriented class uses join points to capture the context of operations such
 * as add, update, and delete, and logs the relevant data to maintain an audit trail. It
 * is an integral part of the system's security and compliance measures.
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
     * Logs the addition action in the audit trail.
     *
     * This method is responsible for capturing the context and data of an add operation
     * through the join point. It ensures that any add action performed on the system is
     * properly recorded in the audit logs for future reference.
     *
     * @param joinPoint The join point providing the context where the add action
     *            occurred.
     * @param objectToLog The object that was added, to be logged in the audit trail.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.tt.service.base.*) && execution(* com.alepo.se.crm.tt.service.base.*ServiceBaseImpl.add*(..))",
            returning = "objectToLog")
    public void logAddAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(ADD, objectToLog));
    }


    /**
     * Logs the update action in the audit trail.
     *
     * This method is invoked when an update operation is intercepted. It records the
     * details of the operation such as the object that was updated and the context in
     * which the update occurred. The information is then logged for auditing purposes.
     *
     * @param joinPoint The join point providing the context where the update action
     *            occurred.
     * @param objectToLog The object containing the updated data, to be logged in the
     *            audit trail.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.tt.service.base.*) && execution(* com.alepo.se.crm.tt.service.base.*ServiceBaseImpl.update*(..))",
            returning = "objectToLog")
    public void logUpdateAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(UPDATE, objectToLog));
    }


    /**
     * Logs the deletion action in the audit trail.
     *
     * This method captures the necessary information from the join point where a delete
     * operation is performed and logs it for audit purposes. The objectToLog parameter
     * contains the data that was deleted, which is included in the audit log.
     *
     * @param joinPoint The join point providing the context where the delete action
     *            occurred.
     * @param objectToLog The object that was deleted, to be logged in the audit trail.
     * @throws Throwable if any error occurs during the logging process.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.tt.service.base.*) &&  execution(* com.alepo.se.crm.tt.service.base.*ServiceBaseImpl.delete*(..))",
            returning = "objectToLog")
    public void logDeleteAuditTrail(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        AuditTrailThreadLocal.getThreadObect().add(Map.of(DELETE, objectToLog));
    }
}
