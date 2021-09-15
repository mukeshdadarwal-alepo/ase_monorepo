package com.alepo.se.rest.api.impl;

import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.pojo.KeyParam;
import com.alepo.se.workflow.pojo.KeyParamArray;
import com.alepo.se.workflow.pojo.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class WSConverter {

	/**
	 * Creates the response object.
	 *
	 * @param delegateResponse the delegate response
	 * @return the response
	 */
	public static Response createResponseObject(DelegateResponse delegateResponse) {
		Response webserviceResponse = new Response();
		webserviceResponse.setErrorCode(String.valueOf(delegateResponse.getStatusCode()));
		webserviceResponse.setErrorMessage(delegateResponse.getStatusMessage());
		if (delegateResponse.getStatusCode() == 0 || delegateResponse.getStatusCode() == 1016001
				|| delegateResponse.getStatusCode() == 1018001) {
			List<KeyParam> listKeyParam = new ArrayList<KeyParam>();
			List<KeyParamArray> listKeyParamArray = new ArrayList<KeyParamArray>();
			KeyParamArray[] keyParamArrays = null;
			for (Entry<String, Object> entry : delegateResponse.getKeyparamMap().entrySet()) {
				if (entry.getKey().equals("rowMap")) {
					keyParamArrays = getKeyParams(entry);
				} else {
					String value = String.valueOf(entry.getValue());
					if (value != null && !value.equalsIgnoreCase("") && !value.equalsIgnoreCase("NULL")) {
						KeyParam keyParam = new KeyParam();
						keyParam.setKey(entry.getKey());
						keyParam.setValue(value);
						listKeyParam.add(keyParam);
					}
				}
			}
			webserviceResponse = setKeyParamsInResponse(webserviceResponse, listKeyParam, listKeyParamArray,
					keyParamArrays);
		}
		return webserviceResponse;
	}

	/**
	 * Sets the key params in response.
	 *
	 * @param webserviceResponse the webservice response
	 * @param listKeyParam       the list key param
	 * @param listKeyParamArray  the list key param array
	 * @param keyParamArrays     the key param arrays
	 * @return the response
	 */
	private static Response setKeyParamsInResponse(Response webserviceResponse, List<KeyParam> listKeyParam,
			List<KeyParamArray> listKeyParamArray, KeyParamArray[] keyParamArrays) {
		KeyParam[] keyParams = new KeyParam[listKeyParam.size()];
		int count = 0;
		for (KeyParam keyParam : listKeyParam) {
			keyParams[count++] = keyParam;
		}
		for (KeyParamArray keyParamArray : listKeyParamArray) {
			keyParamArrays[count++] = keyParamArray;
		}
		webserviceResponse.setKeyParam(keyParams);
		webserviceResponse.setKeyParamArray(keyParamArrays);
		return webserviceResponse;
	}

	/**
	 * Gets the key params.
	 *
	 * @param entry the entry
	 * @return the key params
	 */
	@SuppressWarnings("unchecked")
	private static KeyParamArray[] getKeyParams(Entry<String, Object> entry) {
		KeyParamArray[] keyParamArrays;
		Map<String, String>[] maps = (Map[]) entry.getValue();
		keyParamArrays = new KeyParamArray[maps.length];
		int count = 0;
		for (Map<String, String> map : maps) {
			keyParamArrays[count] = new KeyParamArray();
			List keyParamList = new ArrayList();
			KeyParam[] keyParams = null;
			for (Entry<String, String> newEntry : map.entrySet()) {
				String value = String.valueOf(newEntry.getValue());
				if (value != null && !value.equalsIgnoreCase("") && !value.equalsIgnoreCase("NULL")) {
					KeyParam kp = new KeyParam();
					kp.setKey(newEntry.getKey());
					kp.setValue(value);
					keyParamList.add(kp);
				}
			}
			keyParams = new KeyParam[keyParamList.size()];
			int counter = 0;
			for (Object obj : keyParamList) {
				keyParams[counter++] = (KeyParam) obj;
			}
			keyParamArrays[count++].setKeyParam(keyParams);
		}
		return keyParamArrays;
	}
}
