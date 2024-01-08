/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.service.facade;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.product.ase.NoSuchProvisioningTargetsException;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.provisioning.helper.ProvisioningHelper;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.service.schedulers.MauticUpdateSubscriberExecutor;
import com.alepo.utils.SqlQueriesUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author PratikUpare
 *
 *         The class MauticSubscriberUpdateFacade is used update subscriber on mautic.
 */
public final class MauticSubscriberUpdateFacade
{

    /** The _log. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private final String MAUTIC_SUB_COUNT_QUERY_ID = "MAUTIC_SUBSCRIBERS.COUNT";
    private AlepoRESTClient ffmClient = null;
    private ProvisioningTargets provisioningTarget = null;
    private static MauticSubscriberUpdateFacade mauticSubscriberUpdateFacade;
    private String mauticParam = null;
    private int threadCount;


    private MauticSubscriberUpdateFacade(int threadCount) throws AlepoCustomException
    {
        try
        {
            this.threadCount = threadCount;
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("Mautic");
            ffmClient = ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
            mauticParam = ConfUtil.getInstance().getKeyValue("Misc", "MauticParameters", "admin.conf");
        }
        catch (NoSuchProvisioningTargetsException | SystemException ex)
        {
            logger.error("Error while provisioning target for mautic");
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
    }


    /**
     * provide instance of the this class.
     * 
     * @return
     */
    public static MauticSubscriberUpdateFacade getInstance(int threadCount) throws AlepoCustomException
    {
        if (mauticSubscriberUpdateFacade == null)
            mauticSubscriberUpdateFacade = new MauticSubscriberUpdateFacade(threadCount);
        return mauticSubscriberUpdateFacade;
    }


    public void updateSubscribers()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(MAUTIC_SUB_COUNT_QUERY_ID);
            List<Object> subscriberCount = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String countString = String.valueOf(subscriberCount.get(0));
            logger.debug("Count :" + countString);
            Integer maxCount = Integer.valueOf(countString);
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += threadCount)
                {
                    executor.execute(new MauticUpdateSubscriberExecutor(ffmClient, provisioningTarget, mauticParam, i, threadCount));
                }
            }
            executor.shutdown();
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching subscriber count for mautic update");
            logger.error(e.getMessage());
        }
    }
}
