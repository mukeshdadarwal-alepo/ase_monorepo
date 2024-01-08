package com.alepo.se.crm.subscriber.activity.processor.userhierarchy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;

import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.model.SubscriberHierarchy;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


import antlr.StringUtils;

public class FetchSubscriberHierarchyProcessor extends RequestProcessor {

	private final static Log logger = LogFactoryUtil.getLog(FetchSubscriberHierarchyProcessor.class);

	public FetchSubscriberHierarchyProcessor() throws AlepoCustomException {
		super(null, false);
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {
		DelegateResponse delegateResponse = new DelegateResponse();
		delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
		try {
			getUserHierarchy(ctx, delegateResponse);
		} catch (SystemException | JSONException e) {
			logger.error("Error occured while getting User Hierarchy", e);
		}
		return delegateResponse;
	}

	private void getUserHierarchy(DelegateContext ctx, DelegateResponse delegateResponse)
			throws SystemException, JSONException {
		if (!ctx.containsKey("subscriberIndex")) {
			delegateResponse.setStatusKey(ctx.getOperationCode(),
					BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,"subscriberIndex");
		}
		long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));

		try {
			SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);

			Map<Integer, SubscriberHierarchy> hierarchyMap = SubscriberHierarchyLocalServiceUtil
					.getHierarchyForSubscriber(subscriberIndex);
			if (MapUtils.isEmpty(hierarchyMap)) {
				logger.info("Subscriber entry not found in hierarchy");
				return;
			}
			
			List<SubscriberHierarchy> hierarchies = new ArrayList<>();

			for (Map.Entry<Integer, SubscriberHierarchy> entry : hierarchyMap.entrySet()) {
				SubscriberHierarchy value = entry.getValue();
				if(value.getIsRoot()==1 || value.getSubscriberIndex()==subscriberIndex || value.getSubscriberIndex()==subscriberDetail.getMbrUserIndex())
					hierarchies.add(value);
				else
					continue;
			}
			
			List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil
					.findByParentSubscriberIndex(subscriberIndex);

			hierarchies.addAll(children);
			logger.info("hierarchies:"+ hierarchies);
			createJsonResponse(hierarchies, delegateResponse, subscriberIndex);
		} catch (PortalException e) {
			delegateResponse.setStatusKey(ctx.getOperationCode(),
					BasicErrorCodes.KEY_SUBSCRIBER_NOT_EXIST);
		}
	}

	private void createJsonResponse(List<SubscriberHierarchy> hierarchies, DelegateResponse delegateResponse,
			Long subscriberIndex) throws JSONException, PortalException, SystemException {

		List<JSONObject> array = new ArrayList<>();
		for (SubscriberHierarchy hierarchy : hierarchies) {
			
			SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(hierarchy.getSubscriberIndex());
			JSONObject json = new JSONObject();
			
			boolean isRoot = hierarchy.getIsRoot() == 1 ? true : false;
			String id = hierarchy.getSubscriberId();
			Long userIndex = hierarchy.getSubscriberIndex();
			boolean isParent = hierarchy.getIsParent() == 1 ? true : false;
			int level = hierarchy.getLevel();
			String firstName = subscriberDetail.getFirstName();
			String middleName = subscriberDetail.getMiddleName();
			String lastname = subscriberDetail.getLastName();
			logger.info("hierarchy:"+hierarchy);
			
			json.put("firstName", firstName);
			json.put("middleName", middleName);
			json.put("lastname",lastname );
			json.put("subscriberId", id);
			json.put("isParent", isParent);
			json.put("isRoot", isRoot);
			json.put("level", level);
			json.put("userIndex", userIndex);
			array.add(json);
			
		}
		delegateResponse.setValue("SubscriberHierarchy", array);
	}
}
