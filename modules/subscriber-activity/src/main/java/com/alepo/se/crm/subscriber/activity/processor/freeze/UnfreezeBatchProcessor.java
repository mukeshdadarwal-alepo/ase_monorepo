package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * Manages the batch processing of unfreeze requests in the system.
 *
 * The UnfreezeBatchProcessor class is responsible for coordinating the batch unfreeze
 * operations, ensuring that all freeze requests are processed efficiently and in a timely
 * manner.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class UnfreezeBatchProcessor
{

    private static Log logger = LogFactoryUtil.getLog(UnfreezeBatchProcessor.class);


    /**
     * Constructor for UnfreezeBatchProcessor. Initializes the processor for handling
     * unfreeze batch operations.
     *
     * @AIGeneratedComment.
     */
    public UnfreezeBatchProcessor()
    {
    }


    /**
     * Provides access to the singleton instance of the UnfreezeBatchProcessor. This
     * static method ensures that the same instance is used throughout the application,
     * following the singleton design pattern.
     *
     * @return The singleton instance of UnfreezeBatchProcessor.
     *
     * @AIGeneratedComment.
     */
    public static UnfreezeBatchProcessor getInstance()
    {
        return new UnfreezeBatchProcessor();
    }


    /**
     * Initiates the process of unfreezing batches. This method is responsible for
     * starting the batch operation that will handle the unfreezing of multiple requests.
     *
     * @AIGeneratedComment.
     */
    public void startUnfreezeBatch()
    {
        List<Object> listOfFreezeRequest;
        try
        {
            listOfFreezeRequest = getFreezeRequestsList();
            if (listOfFreezeRequest.isEmpty())
            {
                logger.error("Current date active freeze request list is empty, skipping unfreezeing batch operation.");
            }
            else
            {
                for (Object obj : listOfFreezeRequest)
                {
                    logger.info("Current date freeze requests found, start unfreezeing batch operation.");
                    Long freezeRequestIndex = Long.parseLong(obj.toString());
                    logger.debug("Freeze Request Index : " + freezeRequestIndex);
                    FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(freezeRequestIndex);
                    DelegateResponse responseBatch = new DelegateResponse();
                    DelegateContext unfreezeBatch = new DelegateContext();
                    logger.debug("Subscriber index to unfreeze : " + freezeRequests.getSubscriberIndex());
                    unfreezeBatch.setValue("subscriberIndex", String.valueOf(freezeRequests.getSubscriberIndex()));
                    unfreezeBatch.setValue("freezeRequestIndex", freezeRequests.getFreezeRequestIndex());
                    unfreezeBatch.setValue("unFreezeComments", "Unfreeze operation performed by Scheduler");
                    unfreezeBatch.setValue("oldObject", SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex()));
                    unfreezeBatch.setOperationCode("ScheduledUnfreezeJob");
                    try
                    {
                        responseBatch = DelegateHandler.getInstance().process(unfreezeBatch);
                        logger.info("Unfreeze Response code " + responseBatch.getStatusCode());
                        if (responseBatch.getStatusCode() == 0)
                        {
                            FreezeRequestsLocalServiceUtil.updateFreezeRequestStatus(freezeRequests.getFreezeRequestIndex(),
                                    responseBatch.getStatusCode(), responseBatch.getStatusMessage());
                            responseBatch.setStatusKey(unfreezeBatch.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_FREEZE_SUCCESS);
                        }
                        else
                        {
                            FreezeRequestsLocalServiceUtil.updateFreezeRequestStatus(freezeRequests.getFreezeRequestIndex(),
                                    responseBatch.getStatusCode(), responseBatch.getStatusMessage());
                            logger.info("Fail to process scheduled unfreeze request. Response message : " + responseBatch.getStatusMessage());
                        }
                    }
                    catch (Exception e)
                    {
                        logger.debug(e);
                        logger.error(e.getCause());
                    }
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
        }
    }


    /**
     * Retrieves a list of freeze requests that are pending processing. This private
     * method is used internally to manage the batch unfreeze operations.
     *
     * @return A list of objects representing the freeze requests.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getFreezeRequestsList()
    {
        List<Object> freezeRequestsList = new ArrayList<Object>();
        try
        {
            String queryId = "ACTIVEFREEZEREQUEST.LIST";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            logger.debug("Executing Query : " + queryId + " : " + query);
            freezeRequestsList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        return freezeRequestsList;
    }
}
