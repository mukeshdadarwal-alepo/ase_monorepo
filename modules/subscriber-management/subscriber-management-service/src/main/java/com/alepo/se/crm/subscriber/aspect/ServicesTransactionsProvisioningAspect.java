package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.crm.subscriber.advice.helper.ProvisioningAdviceHelper;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * The ServicesTransactionsProvisioningAspect class is responsible for providing
 * cross-cutting concerns to service transaction operations, such as logging and security,
 * using Aspect-Oriented Programming (AOP). This class defines advices for create and
 * update operations on service transactions, ensuring that these concerns are
 * consistently applied across the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class ServicesTransactionsProvisioningAspect
{

    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsProvisioningAspect.class);


    /**
     * The method serviceTransactionCreateAdvice intercepts the execution of service
     * transaction creation operations. It leverages Aspect-Oriented Programming (AOP) to
     * apply additional logic before or after the create method execution. This advice is
     * triggered when a new transaction is created, enabling activities such as logging or
     * transaction validation.
     *
     * @param joinPoint Provides reflective access to both the state available at the join
     *            point and the static part of the join point.
     * @param objectToLog The object to log, typically containing the details of the
     *            transaction being created.
     * @throws Throwable if there is an exception during the execution of the advice.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.ServicesTransactionsLocalServiceBaseImpl.addServicesTransactions(..))",
            returning = "objectToLog")
    public void serviceTransactionCreateAdvice(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        // SER-4834:Provisioning failure on running purchaseService API on multi thread
        ServicesTransactions servicesTransactions = (ServicesTransactions) objectToLog;
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        context.setValue(ServicesTransactions.class.getName(), servicesTransactions);
        context.setValue("event.create.service", StringPoolExt.TRUE);
        ProvisioningAdviceHelper.serviceTransactionProvisioningAdviceWrapper(servicesTransactions, ProvisioningConstants.SERVICESONADDCOMMAND);
    }


    /**
     * The method serviceTransactionUpdateAdvice intercepts the execution of service
     * transaction update operations. It uses Aspect-Oriented Programming (AOP) to apply
     * additional logic before or after the update method execution. This advice is
     * invoked when an update transaction is performed, allowing for logging or other
     * cross-cutting concerns.
     *
     * @param joinPoint Provides reflective access to both the state available at the join
     *            point and the static part of the join point.
     * @param objectToLog The object that is being logged, which is the target object of
     *            the update operation.
     * @throws Throwable if any error occurs during the advice execution.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.ServicesTransactionsLocalServiceBaseImpl.updateServicesTransactions(..))",
            returning = "objectToLog")
    public void serviceTransactionUpdateAdvice(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        ServicesTransactions servicesTransactions = (ServicesTransactions) objectToLog;
        logger.debug("Provisioning queue initiated :" + servicesTransactions);
        String provisioningCommand = servicesTransactions.getState() == 2
                ? ProvisioningConstants.SERVICESONREMOVECOMMAND
                : ProvisioningConstants.SERVICESONUPDATECOMMAND;
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        context.setValue(ServicesTransactions.class.getName(), servicesTransactions);
        context.setValue("event.update.service", provisioningCommand);
        ProvisioningAdviceHelper.serviceTransactionProvisioningAdviceWrapper(servicesTransactions, provisioningCommand);
    }
}