package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


/**
 * The DunningSubscriberActionFacade class provides a facade for actions related to
 * dunning subscribers.
 *
 * This final class encapsulates the logic for subscriber finalization and other
 * dunning-related operations. It follows the singleton design pattern to ensure that only
 * one instance manages the dunning actions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class DunningSubscriberActionFacade
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private static DunningSubscriberActionFacade dunningSubscriberActionFacade;


    /**
     * Private constructor to prevent instantiation from outside the class. This enforces
     * the singleton pattern, ensuring that only one instance of
     * DunningSubscriberActionFacade exists throughout the application.
     *
     * @AIGeneratedComment.
     */
    private DunningSubscriberActionFacade()
    {
    }


    /**
     * Retrieves the singleton instance of DunningSubscriberActionFacade. This method
     * provides access to the instance that is used to perform actions related to dunning
     * subscribers.
     *
     * @return The singleton instance of DunningSubscriberActionFacade.
     *
     * @AIGeneratedComment.
     */
    public static DunningSubscriberActionFacade getInstance()
    {
        if (dunningSubscriberActionFacade == null)
            dunningSubscriberActionFacade = new DunningSubscriberActionFacade();
        return dunningSubscriberActionFacade;
    }


    /**
     * Performs the finalization process on subscribers who meet the criteria based on the
     * date difference. It triggers the finalization logic for all subscribers whose
     * status has not been updated within the specified number of days represented by
     * finalizedDateDifference.
     *
     * @param finalizedDateDifference The number of days to check against subscriber
     *            status update dates.
     *
     * @AIGeneratedComment.
     */
    public void performFinalize(int finalizedDateDifference)
    {
        String queryId = "FINALIZE_CMSUBSCRIBER.LIST";
        String queryStr = SqlQueriesUtil.getInstance().getQuery(queryId);
        try
        {
            queryStr = queryStr + " AND DATEDIFF(NOW(), u.accountStatusDate) = " + finalizedDateDifference;
            @SuppressWarnings("unchecked")
            List<Object[]> extractedList = (List) CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null, 1000000);
            logger.debug("subscribers count : " + extractedList.size());
            for (Object[] string : extractedList)
            {
                String userId = String.valueOf(string[0]);
                logger.debug("user Id :" + userId);
                finalizeCMSubscriber(userId);
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
        }
    }


    /**
     * Finalizes the CM subscriber based on the provided user ID. This method is
     * responsible for performing cleanup and finalization tasks for a subscriber in the
     * CM (Customer Management) system.
     *
     * @param userId The unique identifier of the user to be finalized.
     *
     * @AIGeneratedComment.
     */
    private void finalizeCMSubscriber(String userId)
    {
        DelegateContext finalizeCM = new DelegateContext();
        finalizeCM.setOperationCode("finalizeCMSubscriber");
        finalizeCM.setValue("subscriberId", userId);
        finalizeCM.setValue("callMethod", "finalizeCMSubscriber");
        finalizeCM.setValue("operationComment", "Finalized");
        DelegateResponse response = DelegateHandler.getInstance().process(finalizeCM);
        if (response.getStatusCode() != 0)
        {
            logger.debug("finalizeCMSubscriber error  :" + response.getKeyparamMap());
            SubscriberOperationsErrorHistoryUtil errorHistory = new SubscriberOperationsErrorHistoryUtil();
            errorHistory.writeErrorHistory(finalizeCM, response);
        }
        else
        {
            logger.debug("finalizeCMSubscriber response  :" + response);
        }
    }
}
