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
 * UNFREEZE_BATCH event scheduler call this processor.
 * 
 * <pre>
 * Working  1. Get all current date freeze requests for processing.
 *          2. If list is not empty then pick one by one freeze request and process this.
 *          3. If list is empty then skipping unfreeze batch operation.
 * </pre>
 * 
 * @author KailasChougule
 *
 */
public class UnfreezeBatchProcessor
{

    private static Log logger = LogFactoryUtil.getLog(UnfreezeBatchProcessor.class);


    /**
     * 
     */
    public UnfreezeBatchProcessor()
    {
    }


    public static UnfreezeBatchProcessor getInstance()
    {
        return new UnfreezeBatchProcessor();
    }


    /**
     * This method will be invoked from UNFREEZE_BATCH event scheduler.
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
     * Return the list if active freeze request which needs to be served on current date.
     * 
     * @return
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
