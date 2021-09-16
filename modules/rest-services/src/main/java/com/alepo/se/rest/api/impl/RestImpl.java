package com.alepo.se.rest.api.impl;

import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.pojo.KeyParam;
import com.alepo.se.workflow.pojo.KeyParamArray;
import com.alepo.se.workflow.pojo.Response;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(service = RestService.class)
public class RestImpl implements RestService {

	/** The _logger. */
	private static final Log _logger = LogFactoryUtil.getLog(RestImpl.class);

	@Override
	public RestResponse get(String operation, MultivaluedMap<String, String> queryParams,
			HttpServletRequest httpServletRequest) {
		DelegateContext context = new DelegateContext();
		context.setOperationCode(operation);
		context.getKeyparamMap().putAll(queryParams);
		context.setUser(getUser(httpServletRequest));
		DelegateResponse delegateResponse = _delegateHandlerService.process(context);
		Response responseObject = WSConverter.createResponseObject(delegateResponse);
		//
		RestResponse restResponse = new RestResponse();
		restResponse.setErrorCode(responseObject.getErrorCode());
		restResponse.setErrorMessage(responseObject.getErrorMessage());

		KeyParam[] responseKeyParam = responseObject.getKeyParam();
		// Set RestResponse Object values
		if (responseKeyParam != null) {
			JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
			for (KeyParam param : responseKeyParam) {
				repObjKeyParam.put(param.getKey(), param.getValue());
			}
			restResponse.setKeyParam(repObjKeyParam);
		}
		//
		KeyParamArray[] responseKeyParamArray = responseObject.getKeyParamArray();

		if (responseKeyParamArray != null) {
			JSONArray keyParamArray = JSONFactoryUtil.createJSONArray();

			for (KeyParamArray paramArray : responseKeyParamArray) {
				KeyParam[] responseKeyParam1 = paramArray.getKeyParam();
				JSONObject repObjKeyParam = JSONFactoryUtil.createJSONObject();
				for (KeyParam param : responseKeyParam1) {
					repObjKeyParam.put(param.getKey(), param.getValue());
				}
				keyParamArray.put(repObjKeyParam);
			}
			restResponse.setKeyParamArray(keyParamArray);
		}

		return restResponse;
	}

	@Override
	public RestResponse post(String operation, MultivaluedMap<String, String> queryParams,
			HttpServletRequest httpServletRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RestResponse put(String operation, MultivaluedMap<String, String> queryParams,
			HttpServletRequest httpServletRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RestResponse delete(String operation, MultivaluedMap<String, String> queryParams,
			HttpServletRequest httpServletRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	private User getUser(HttpServletRequest httpServletRequest) {
		try {
			return PortalUtil.getUser(httpServletRequest);
		} catch (PortalException e) {
			return null;
		}

	}

	@Reference
	public void setDelegateHandlerService(DelegateHandlerService delegateHandlerService) {
		this._delegateHandlerService = delegateHandlerService;
	}

	private DelegateHandlerService _delegateHandlerService;
}
