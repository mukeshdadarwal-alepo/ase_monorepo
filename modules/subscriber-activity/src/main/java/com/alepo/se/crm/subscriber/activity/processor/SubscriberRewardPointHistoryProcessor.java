package com.alepo.se.crm.subscriber.activity.processor;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.SubscriberRewardPointHistory;
import com.alepo.product.ase.model.impl.SubscriberRewardPointHistoryImpl;
import com.alepo.product.ase.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class SubscriberRewardPointHistoryProcessor extends RequestProcessor {
	
	protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());

	public SubscriberRewardPointHistoryProcessor() throws AlepoCustomException
	{
		super(null, false);
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {
		DelegateResponse response = new DelegateResponse();
		response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
		try {
			if(ctx.getKeyparamMap().containsKey("pcOfferJSON") && ctx.getKeyparamMap().get("pcOfferJSON").toString().contains("rewardPoints")){
				String pcOfferName = "";
				long rPoints = 0;
			
				JSONObject jsonObj = new JSONObject(ctx.getKeyparamMap().get("pcOfferJSON").toString());
					pcOfferName = jsonObj.getString("description");
					String rewardDetail = jsonObj.getJSONObject("features").getString("rewardPoints");
					JSONArray jsonArray = new JSONArray(rewardDetail);
					rPoints = Long.parseLong(jsonArray.getJSONObject(0).getString("points"));
					if (rPoints > 0) {
						SubscriberRewardPointHistory subscriberRewardPointHistory = new SubscriberRewardPointHistoryImpl();
						subscriberRewardPointHistory.setUserIndex(Long.parseLong(ctx.getStringValue("subscriberIndex")));
						subscriberRewardPointHistory.setPcOfferName(pcOfferName);
						subscriberRewardPointHistory.setOperationCode(ctx.getOperationCode());
						subscriberRewardPointHistory.setRewardPoints(rPoints);
						SubscriberRewardPointHistoryLocalServiceUtil.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
					}
			}
		} catch (SystemException | JSONException e) {
			logger_.error("Error while adding subscriberRewardPointHistory to DB " + e.getMessage());
		}
		return response;
	}

}
