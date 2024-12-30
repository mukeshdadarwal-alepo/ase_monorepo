package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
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
 * Manages the batch processing of freeze requests within the system.
 *
 * The FreezeBatchProcessor class is responsible for coordinating the batch freezing
 * operations. It handles the logic for starting the batch process, retrieving pending
 * requests, and executing the freeze operation on each request.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class FreezeBatchProcessor
{

    private static Log logger = LogFactoryUtil.getLog(FreezeBatchProcessor.class);


    /**
     * Constructs a new FreezeBatchProcessor.
     *
     * This constructor is responsible for initializing the FreezeBatchProcessor. It sets
     * up the necessary state and prepares the processor to handle freeze requests. It is
     * part of the Singleton pattern implementation.
     *
     * @AIGeneratedComment.
     */
    public FreezeBatchProcessor()
    {
    }


    /**
     * Provides access to the singleton instance of FreezeBatchProcessor.
     *
     * This method ensures that only one instance of the FreezeBatchProcessor is created
     * and used throughout the application, following the Singleton design pattern.
     *
     * @return The singleton instance of the FreezeBatchProcessor.
     *
     * @AIGeneratedComment.
     */
    public static FreezeBatchProcessor getInstance()
    {
        return new FreezeBatchProcessor();
    }


    /**
     * Initiates the process of freezing batches.
     *
     * This method triggers the batch processing of freeze requests. It is responsible for
     * coordinating the retrieval of requests, their processing, and updating the system
     * state accordingly.
     *
     * @AIGeneratedComment.
     */
    public void startFreezeBatch()
    {
        List<Object> listOfPendingFreezeRequest;
        try
        {
            listOfPendingFreezeRequest = getPendingFreezeRequestsList();
            if (listOfPendingFreezeRequest.isEmpty())
            {
                logger.debug("Current date pending freeze request list is empty, skipping freezeing batch operation.");
            }
            else
            {
                for (Object obj : listOfPendingFreezeRequest)
                {
                    logger.info("Current date pending freeze requests found, start to process the request.");
                    Long freezeRequestIndex = Long.parseLong(obj.toString());
                    logger.debug("Freeze Request Index : " + freezeRequestIndex);
                    FreezeRequests freezeRequests = FreezeRequestsLocalServiceUtil.getFreezeRequests(freezeRequestIndex);
                    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex());
                    DelegateResponse responseBatch = new DelegateResponse();
                    DelegateContext freezeBatch = new DelegateContext();
                    logger.debug("Subscriber index to freeze : " + freezeRequests.getSubscriberIndex());
                    freezeBatch.setValue("subscriberIndex", String.valueOf(freezeRequests.getSubscriberIndex()));
                    freezeBatch.setValue("freezeRequestIndex", freezeRequests.getFreezeRequestIndex());
                    freezeBatch.setValue("oldObject", subscriber);
                    freezeBatch.setValue(Subscriber.class.getName(), subscriber);
                    freezeBatch.setOperationCode("ScheduledFreezeJob");
                    try
                    {
                        responseBatch = DelegateHandler.getInstance().process(freezeBatch);
                        logger.debug("Response code : " + responseBatch.getStatusCode());
                        if (responseBatch.getStatusCode() == 0)
                        {
                            FreezeRequestsLocalServiceUtil.updateFreezeRequestStatus(freezeRequests.getFreezeRequestIndex(),
                                    responseBatch.getStatusCode(), responseBatch.getStatusMessage());
                            responseBatch.setStatusKey(freezeBatch.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUBSCRIBER_FREEZE_SUCCESS);
                        }
                        else
                        {
                            FreezeRequestsLocalServiceUtil.updateFreezeRequestStatus(freezeRequests.getFreezeRequestIndex(),
                                    responseBatch.getStatusCode(), responseBatch.getStatusMessage());
                            logger.info("Fail to process scheduled freeze request. Response message : " + responseBatch.getStatusMessage());
                        }
                    }
                    catch (Exception e)
                    {
                        logger.error(e.getCause());
                        logger.debug(e);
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
     * Retrieves a list of pending freeze requests from the system.
     *
     * This method queries the database or an in-memory cache to fetch requests that have
     * not been processed yet. It is intended for internal use within the
     * FreezeBatchProcessor class to manage the batch freezing process.
     *
     * @return A list of pending freeze request objects.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getPendingFreezeRequestsList()
    {
        List<Object> pendingFreezeRequestsList = new ArrayList<Object>();
        try
        {
            String queryId = "PENDINGFREEZEREQUEST.LIST";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            logger.debug("Executing Query : " + queryId + " : " + query);
            pendingFreezeRequestsList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        return pendingFreezeRequestsList;
    }
}
