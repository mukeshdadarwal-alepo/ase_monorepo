/**
 * 
 */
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
 * @author PratikUpare
 *
 *         The class DunningSubscriberActionFacade is used to finalize subscriber from CM
 *         if exists in dunning.
 */
public final class DunningSubscriberActionFacade
{

    /** The _log. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private static DunningSubscriberActionFacade dunningSubscriberActionFacade;


    private DunningSubscriberActionFacade()
    {
    }


    /**
     * provide instance of the this class.
     * 
     * @return
     */
    public static DunningSubscriberActionFacade getInstance()
    {
        if (dunningSubscriberActionFacade == null)
            dunningSubscriberActionFacade = new DunningSubscriberActionFacade();
        return dunningSubscriberActionFacade;
    }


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
