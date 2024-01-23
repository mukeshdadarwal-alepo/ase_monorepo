package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


@Component(service = RequestProcessorAbstract.class)
public class SubscriberRewardPointHistoryProcessor extends RequestProcessorAbstract
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public SubscriberRewardPointHistoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            if (ctx.getKeyparamMap().containsKey("pcOfferJSON") && ctx.getKeyparamMap().get("pcOfferJSON").toString().contains("rewardPoints"))
            {
                String pcOfferName = "";
                long rPoints = 0;
                JSONObject jsonObj = new JSONObject(ctx.getKeyparamMap().get("pcOfferJSON").toString());
                pcOfferName = jsonObj.getString("description");
                String rewardDetail = jsonObj.getJSONObject("features").getString("rewardPoints");
                JSONArray jsonArray = new JSONArray(rewardDetail);
                rPoints = Long.parseLong(jsonArray.getJSONObject(0).getString("points"));
                if (rPoints > 0)
                {
                    SubscriberRewardPointHistory subscriberRewardPointHistory = SubscriberRewardPointHistoryLocalServiceUtil
                            .createSubscriberRewardPointHistory(0L);
                    subscriberRewardPointHistory.setUserIndex(Long.parseLong(ctx.getStringValue("subscriberIndex")));
                    subscriberRewardPointHistory.setPcOfferName(pcOfferName);
                    subscriberRewardPointHistory.setOperationCode(ctx.getOperationCode());
                    subscriberRewardPointHistory.setRewardPoints(rPoints);
                    SubscriberRewardPointHistoryLocalServiceUtil.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
                }
            }
        }
        catch (SystemException | JSONException e)
        {
            logger_.error("Error while adding subscriberRewardPointHistory to DB " + e.getMessage());
        }
        return response;
    }
}
