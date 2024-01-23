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
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.util.LinkedCaseInsensitiveMap;


@Component(service = RequestProcessorAbstract.class)
public class GetRedemptionHistoryProcessor extends RequestProcessorAbstract
{

    public GetRedemptionHistoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Long subscriberId = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        try
        {
            String query1 = "select HISTORYINDEX from rewardpointsstatement where SUBSCRIBERINDEX=" + subscriberId + " order by HISTORYINDEX asc";
            String query2 = "select rewardpointhistoryindex from subscriberrewardpointhistory where userindex=" + subscriberId
                    + " order by rewardpointhistoryindex asc";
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
            e.printStackTrace();
        }
        return response;
    }
}
