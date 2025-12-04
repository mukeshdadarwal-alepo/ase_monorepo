package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.util.LinkedCaseInsensitiveMap;


/**
 * Handles the processing of redemption history requests.
 *
 * This class extends the abstract RequestProcessorAbstract class and is responsible for
 * implementing the logic to process requests related to the redemption history of users.
 * It may involve querying databases, validating request data, and formatting the
 * response.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetRedemptionHistoryProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetRedemptionHistoryProcessor. It initializes the processor and
     * ensures that any necessary setup or checks are performed before processing
     * redemption history requests. It may throw an AlepoCustomException if there are
     * issues during initialization.
     *
     * @throws AlepoCustomException if initialization fails due to custom conditions.
     *
     * @AIGeneratedComment.
     */
    public GetRedemptionHistoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response based on the delegate
     * context. This method acts as a core business logic handler for the request
     * processing flow. It should be implemented to perform specific actions based on the
     * context, such as validating the request, interacting with the database, and
     * preparing the response.
     *
     * @param ctx The delegate context containing information and state for the request
     *            processing.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Long subscriberId = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        try
        {
            String query1 = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.REWARD_POINTS_STATEMENT.SELECT_HISTORY_INDEX");
            query1 = query1.replace("${SUBSCRIBER_INDEX}", String.valueOf(subscriberId));
            String query2 = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.SUBSCRIBER_REWARD_POINT_HISTORY.SELECT_HISTORY_INDEX");
            query2 = query2.replace("${USER_INDEX}", String.valueOf(subscriberId));
            logger_.info("Executing query1:" + query1);
            logger_.info("Executing query2:" + query2);
            List<Object> rewardPointStatmentList = CustomQueryLocalServiceUtil.queryResultSet(query1, 100);
            List<Object> subscriberRewardPointHistoryList = CustomQueryLocalServiceUtil.queryResultSet(query2, 100);
            logger_.info("rewardPointStatmentList : " + rewardPointStatmentList);
            List<Long> lll = new ArrayList<Long>();
            for (Object SRPH : subscriberRewardPointHistoryList)
            {
                Long sId = Long.parseLong(String.valueOf(SRPH));
                lll.add(sId);
            }
            Map<String, Object> responseMap = new HashMap<String, Object>();
            int i = 0;
            Map<String, String>[] rowMap = new Map[rewardPointStatmentList.size()];
            for (Object re : rewardPointStatmentList)
            {
                Long id = Long.parseLong(String.valueOf(re));
                Map tempMap = new LinkedCaseInsensitiveMap(rewardPointStatmentList.size());
                RewardPointsStatement rewardPointsStatement = RewardPointsStatementLocalServiceUtil.getRewardPointsStatement((long) id);
                tempMap.put("transactionDate", rewardPointsStatement.getTransactionDate());
                tempMap.put("offerName", rewardPointsStatement.getOfferName());
                tempMap.put("transactionType", rewardPointsStatement.getTransactionType());
                tempMap.put("performedBy", rewardPointsStatement.getPerformedBy());
                tempMap.put("transactionValue", rewardPointsStatement.getTransactionValue());
                OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(rewardPointsStatement.getOperationsEventIndex());
                tempMap.put("operationName", operationsEvent.getCommandName());
                if (lll.size() > 0)
                {
                    SubscriberRewardPointHistory subscriberRewardPointHistory = SubscriberRewardPointHistoryLocalServiceUtil
                            .getSubscriberRewardPointHistory(lll.remove(0));
                    tempMap.put("operationcode", subscriberRewardPointHistory.getOperationCode());
                    if (subscriberRewardPointHistory.getOperationCode().equalsIgnoreCase("purchaseService"))
                    {
                        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil
                                .getServiceOptions(subscriberRewardPointHistory.getServiceOptionIndex());
                        tempMap.put("serviceOptionName", serviceOptions.getServiceOptionName());
                    }
                    if (subscriberRewardPointHistory.getOperationCode().equalsIgnoreCase("refillAccountByOffer"))
                    {
                        tempMap.put("pcOffer", subscriberRewardPointHistory.getPcOfferName());
                    }
                }
                rowMap[i++] = tempMap;
            }
            responseMap.put("rowMap", rowMap);
            response.putKeyparamMap(responseMap);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Error while sending the response" + e.getMessage());
        }
        return response;
    }
}
