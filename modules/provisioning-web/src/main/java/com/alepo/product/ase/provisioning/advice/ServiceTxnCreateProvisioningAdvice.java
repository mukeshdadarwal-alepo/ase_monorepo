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
 * The class ServiceTxnCreateProvisioningAdvice provides advice on creation of a new
 * service transaction provisioning operation.
 */
public class ServiceTxnCreateProvisioningAdvice
{

    /** The _log. */
    static Log logger = LogFactoryUtil.getLog(ServiceTxnCreateProvisioningAdvice.class);

    /**
     * Creates the provisioning advice for service transactions.
     *
     * @param jp the jp
     * @param objectToLog the object to log
     * @throws Throwable the throwable
     */
    public void serviceTxnCreateProvisioningAdvice(JoinPoint jp, Object objectToLog) throws Throwable
    {
        // SER-4834:Provisioning failure on running purchaseService API on multi thread
        ServicesTransactions servicesTransactions = (ServicesTransactions) objectToLog;
        logger.debug("Provisioning queue initiated :" + servicesTransactions);
        // servicesTransactions =
        // ServicesTransactionsLocalServiceUtil.getServiceTransactionFromDB(servicesTransactions);
        //
        Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
        entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
        List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
        for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
        {
            ProvisioningAdviceUtil.commonServiceHelper(provisioningTargets, servicesTransactions, ProvisioningConstants.SERVICESONADDCOMMAND,
                    entityMap);
        }
    }
}
