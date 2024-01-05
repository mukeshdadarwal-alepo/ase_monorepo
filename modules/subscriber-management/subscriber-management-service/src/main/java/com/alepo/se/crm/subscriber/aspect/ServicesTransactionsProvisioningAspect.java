package com.alepo.se.crm.subscriber.aspect;

import com.alepo.se.crm.subscriber.advice.helper.ProvisioningAdviceHelper;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class ServicesTransactionsProvisioningAspect
{

    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsProvisioningAspect.class);


    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.ServicesTransactionsLocalServiceBaseImpl.addServicesTransactions(..))",
            returning = "objectToLog")
    public void serviceTransactionCreateAdvice(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        // SER-4834:Provisioning failure on running purchaseService API on multi thread
        ServicesTransactions servicesTransactions = (ServicesTransactions) objectToLog;
        ProvisioningAdviceHelper.serviceTransactionProvisioningAdviceWrapper(servicesTransactions, ProvisioningConstants.SERVICESONADDCOMMAND);
    }


    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.subscriber.service.base.*) && execution(* com.alepo.se.crm.subscriber.service.base.ServicesTransactionsLocalServiceBaseImpl.updateServicesTransactions(..))",
            returning = "objectToLog")
    public void serviceTransactionUpdateAdvice(JoinPoint joinPoint, Object objectToLog) throws Throwable
    {
        ServicesTransactions servicesTransactions = (ServicesTransactions) objectToLog;
        logger.debug("Provisioning queue initiated :" + servicesTransactions);
        /**
         * jp - joinpoint will be null in case it is intended to do provisioning without
         * storing the data in DB and provisioning the form data directly. It is required
         * because we want to initiate change from external system. So if jp is null then
         * data needs to be directly provisioned without storing in DB. In that case for
         * parsing provisioning it will not read record from database.
         * 
         */
        /*
         * if (jp == null) { paramKeyValueMap.put("SERVICESTRANSACTIONS",
         * servicesTransactions); }
         */
        String provisioningCommand = servicesTransactions.getState() == 2
                ? ProvisioningConstants.SERVICESONREMOVECOMMAND
                : ProvisioningConstants.SERVICESONUPDATECOMMAND;
        ProvisioningAdviceHelper.serviceTransactionProvisioningAdviceWrapper(servicesTransactions, provisioningCommand);
    }
}