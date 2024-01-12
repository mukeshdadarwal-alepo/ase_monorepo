/**
 * 
 */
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
 * FREEZE_BATCH event scheduler call this processor.
 * 
 * <pre>
 * Working  1. Get all current date pending freeze requests for processing. 
 *          2. If list is not empty then pick one by one freeze request and process this. 
 *          3. If list is empty then skipping freeze batch operation.
 * 
 * </pre>
 * 
 * @author KailasChougule
 *
 */
public class FreezeBatchProcessor
{

    private static Log logger = LogFactoryUtil.getLog(FreezeBatchProcessor.class);


    /**
     * 
     */
    public FreezeBatchProcessor()
    {
    }


    public static FreezeBatchProcessor getInstance()
    {
        return new FreezeBatchProcessor();
    }


    /**
     * This method will be invoked from FREEZE_BATCH event scheduler.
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
                    DelegateResponse responseBatch = new DelegateResponse();
                    DelegateContext freezeBatch = new DelegateContext();
                    logger.debug("Subscriber index to freeze : " + freezeRequests.getSubscriberIndex());
                    freezeBatch.setValue("subscriberIndex", String.valueOf(freezeRequests.getSubscriberIndex()));
                    freezeBatch.setValue("freezeRequestIndex", freezeRequests.getFreezeRequestIndex());
                    freezeBatch.setValue("oldObject", SubscriberLocalServiceUtil.getSubscriber(freezeRequests.getSubscriberIndex()));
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
     * Return the list if pending freeze request which needs to be served on current date.
     * 
     * @return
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
