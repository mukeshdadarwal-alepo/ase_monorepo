package com.alepo.se.rest.api.impl;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.hooks.PipelineWorkflowImportHook;
import com.alepo.se.workflow.service.PipelineWorkflowProcessService;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.ws.rs.core.MultivaluedMap;

import org.osgi.service.component.annotations.Component;

@Component(service = RestService.class)
public class RestImpl implements RestService {

	/** The _logger. */
	private static final Log _logger = LogFactoryUtil.getLog(RestImpl.class);

	@Override
	public RestResponse get(String operation, MultivaluedMap<String, String> queryParams) {
		DelegateContext context = new DelegateContext();
		context.setOperationCode(operation);
		context.getKeyparamMap().putAll(queryParams);

		DelegateHandler.createNewInstance();
		DelegateResponse response = DelegateHandler.getInstance().process(context);
		_logger.info("response.getStatusCode:" + response.getStatusCode());

		//
		RestResponse restResponse = new RestResponse();
		JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
		JSONArray keyParamArray = JSONFactoryUtil.createJSONArray();

		// Set RestResponse Object values
		if (repObjKeyParam != null) {
			restResponse.setKeyParam(repObjKeyParam);
		}
		if (keyParamArray != null) {
			restResponse.setKeyParamArray(keyParamArray);
		}
		restResponse.setErrorCode("0");
		restResponse.setErrorMessage("Success");
		return restResponse;
	}

	@Override
	public RestResponse post(String operation, MultivaluedMap<String, String> queryParams) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RestResponse put(String operation, MultivaluedMap<String, String> queryParams) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RestResponse delete(String operation, MultivaluedMap<String, String> queryParams) {
		// TODO Auto-generated method stub
		return null;
	}

}
