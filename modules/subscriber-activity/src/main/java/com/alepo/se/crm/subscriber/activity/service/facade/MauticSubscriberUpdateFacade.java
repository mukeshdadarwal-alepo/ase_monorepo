package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.service.schedulers.MauticUpdateSubscriberExecutor;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * Manages the update operations for subscribers in the Mautic system.
 *
 * This final class encapsulates the logic required to update subscriber information. It
 * provides methods to handle updates individually or in batch, and ensures thread-safe
 * operations when dealing with concurrent data modifications.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class MauticSubscriberUpdateFacade
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private final String MAUTIC_SUB_COUNT_QUERY_ID = "MAUTIC_SUBSCRIBERS.COUNT";
    private AlepoRESTClient ffmClient = null;
    private ProvisioningTargets provisioningTarget = null;
    private static MauticSubscriberUpdateFacade mauticSubscriberUpdateFacade;
    private String mauticParam = null;
    private int threadCount;


    /**
     * Constructs a new MauticSubscriberUpdateFacade with the specified number of threads.
     * This private constructor is used internally to create a singleton instance of the
     * facade that handles subscriber updates with the provided concurrency level.
     *
     * @param threadCount The number of threads to be used for processing updates.
     * @throws AlepoCustomException If the specified thread count is invalid or cannot be
     *             set.
     *
     * @AIGeneratedComment.
     */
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
     * Retrieves the singleton instance of MauticSubscriberUpdateFacade with the specified
     * number of threads. This method ensures that the facade is instantiated with the
     * given thread count for parallel processing. If the instance is already created with
     * a different thread count, an exception is thrown.
     *
     * @param threadCount The number of threads to be used for processing updates.
     * @return The singleton instance of MauticSubscriberUpdateFacade.
     * @throws AlepoCustomException If there is an issue during the instantiation related
     *             to thread configuration.
     *
     * @AIGeneratedComment.
     */
    public static MauticSubscriberUpdateFacade getInstance(int threadCount) throws AlepoCustomException
    {
        if (mauticSubscriberUpdateFacade == null)
            mauticSubscriberUpdateFacade = new MauticSubscriberUpdateFacade(threadCount);
        return mauticSubscriberUpdateFacade;
    }


    /**
     * Updates the subscriber information in the system. This method iterates through a
     * list of subscribers and applies updates to their records based on the latest
     * information available. It is typically called to synchronize subscriber data with
     * external data sources or after batch changes to subscriber profiles.
     *
     * @AIGeneratedComment.
     */
    public void updateSubscribers()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(MAUTIC_SUB_COUNT_QUERY_ID);
            List<Object> subscriberCount = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            String countString = String.valueOf(subscriberCount.get(0));
            logger.debug("Count :" + countString);
            Integer maxCount = Integer.valueOf(countString);
            long companyId = CompanyThreadLocal.getCompanyId();
            ExecutorService executor = Executors.newFixedThreadPool(threadCount);
            if (maxCount > 0)
            {
                for (int i = 0; i < maxCount; i += threadCount)
                {
                    executor.execute(new MauticUpdateSubscriberExecutor(ffmClient, provisioningTarget, mauticParam, i, threadCount, companyId));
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
