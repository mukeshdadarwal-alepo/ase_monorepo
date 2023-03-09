/*
 * Alepo Copyright
 */
package com.alepo.product.ase.provisioning.advice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.aspectj.lang.JoinPoint;

import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.provisioning.model.ProvisioningConstants;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceTxnUpdateProvisioningAdvice provides advice on update of the service
 * transaction provisioning operation.
 */
public class ServiceTxnUpdateProvisioningAdvice
{

    /** The _log. */
    static Log logger = LogFactoryUtil.getLog(ServiceTxnUpdateProvisioningAdvice.class);

    /**
     * Updates the service transaction based on the provisioning advice.
     * 
     * @param jp the jp
     * @param objectToLog the object to log
     * @throws Throwable the throwable
     */
    public void serviceTxnUpdateProvisioningAdvice(JoinPoint jp, Object objectToLog) throws Throwable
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
        //
        Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
        entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
        List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
        for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
        {
            ProvisioningAdviceUtil.commonServiceHelper(provisioningTargets, servicesTransactions, provisioningCommand, entityMap);
        }
    }
}
