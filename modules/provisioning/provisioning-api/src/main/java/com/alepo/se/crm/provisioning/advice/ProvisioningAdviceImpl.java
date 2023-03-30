/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.advice;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.aspect.api.ProvisioningService;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.helper.BaseModalComparator.Result;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningQueueUtil contains utility methods which stores the command for
 * performing the provisioning queue operation.
 */
@Component(property = {"service.ranking:Integer=10"}, service = ProvisioningService.class)
public class ProvisioningAdviceImpl implements ProvisioningService
{

    private static final Log logger = LogFactoryUtil.getLog(ProvisioningAdviceImpl.class);


    @Override
    public void checkProvisioningForUpdateOperation(Subscriber subscriber, Map<String, Result> detailedCompareResult) throws AlepoCustomException
    {
        ProvisioningAdviceUtil.checkProvisioningForUpdateOperation(subscriber, detailedCompareResult);
    }


    @Override
    public void serviceTransactionProvisioningAdviceWrapper(ServicesTransactions servicesTransactions, String provisioningCommand)
            throws AlepoCustomException
    {
        try
        {
            // SER-4834:Provisioning failure on running purchaseService API on multi
            // thread
            // ServicesTransactions servicesTransactions = (ServicesTransactions)
            // objectToLog;
            logger.debug("Provisioning queue initiated :" + servicesTransactions);
            // servicesTransactions =
            // ServicesTransactionsLocalServiceUtil.getServiceTransactionFromDB(servicesTransactions);
            //
            Map<String, Object> entityMap = new LinkedHashMap<String, Object>();
            entityMap.put(ServicesTransactions.class.getSimpleName(), servicesTransactions);
            List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
            for (ProvisioningTargets provisioningTargets : provisioningTargetsList)
            {
                ProvisioningAdviceUtil.commonServiceHelper(provisioningTargets, servicesTransactions, provisioningCommand, entityMap);
            }
        }
        catch (ClassNotFoundException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | SystemException
                | PortalException e)
        {
            logger.debug("Provisioning queue initiated :" + servicesTransactions);
        }
    }
}
