/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package com.alepo.se.rest.api.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import org.json.JSONObject;

import java.util.Map;

import javax.ws.rs.core.MultivaluedMap;

import org.osgi.annotation.versioning.ProviderType;


@ProviderType
public interface RestService
{

    Log _logger = LogFactoryUtil.getLog(RestService.class);


    public DelegateHandlerService getDelegateHandlerService();


    public default RestResponse get(String operation, MultivaluedMap<String, String> queryParams)
    {
        _logger.debug("GET request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, queryParams);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse get(String operation, Map<String, String[]> parameterMap)
    {
        _logger.debug("GET request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, parameterMap);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse post(String operation, MultivaluedMap<String, String> formParams)
    {
        _logger.debug("POST request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, formParams);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse post(String operation, Map<String, String[]> parameterMap)
    {
        _logger.debug("POST request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, parameterMap);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse put(String operation, MultivaluedMap<String, String> formParams)
    {
        _logger.debug("PUT request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, formParams);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse put(String operation, Map<String, String[]> parameterMap)
    {
        _logger.debug("PUT request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, parameterMap);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse delete(String operation, MultivaluedMap<String, String> formParams)
    {
        _logger.debug("DELETE request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, formParams);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse delete(String operation, Map<String, String[]> parameterMap)
    {
        _logger.debug("DELETE request started, returning response !");
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(operation, parameterMap);
            delegateResponse = this.getDelegateHandlerService().process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse importPipeline()
    {
        _logger.debug("ImportPipeline request started, returning response !");
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey("importPipeline", BasicErrorCodes.KEY_SUCCESS);
        try
        {
            PipelineImportHelper helper = new PipelineImportHelper();
            helper.importPipeline();
        }
        catch (RuntimeException e)
        {
            _logger.debug("RuntimeException ..." + e.getLocalizedMessage());
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse initializePipeline()
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey("initializePipeline", BasicErrorCodes.KEY_SUCCESS);
        try
        {
            PipelineImportHelper helper = new PipelineImportHelper();
            helper.initializePipeline();
        }
        catch (RuntimeException e)
        {
            _logger.debug("RuntimeException ..." + e.getLocalizedMessage());
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse clearQueries()
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey("clearQueries", BasicErrorCodes.KEY_SUCCESS);
        SqlQueriesUtil.getInstance().clearAllQueries();
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse notFound(MultivaluedMap<String, String> formParams)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(GetterUtil.getString(formParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK),
                BasicErrorCodes.KEY_MESSAGE_RECORD_NOT_FOUND);
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse resourceNotFound(MultivaluedMap<String, String> formParams)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(GetterUtil.getString(formParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK),
                BasicErrorCodes.KEY_RESOURCE_NOT_FOUND);
        return RestConverter.createRestResponse(delegateResponse);
    }


    public default RestResponse invalidQueryParamResponse(MultivaluedMap<String, String> queryParams)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        String operationName = GetterUtil.getString(queryParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK);
        delegateResponse.setStatusKey(operationName, "INVALID_PARAMETER_NAME", queryParams.entrySet().stream().findFirst().get().getKey());
        return RestConverter.createRestResponse(delegateResponse);
    }

	/**
	 * Handle POST requests with JSON payload
	 *
	 * @param operation The operation name
	 * @param jsonInput The JSON input as a string
	 * @return RestResponse containing the processed response
	 */
	public default RestResponse post(String operation, String jsonInput) {
		DelegateResponse delegateResponse = new DelegateResponse();
		try {
			// Parse the JSON input
			JSONObject jsonObject = new JSONObject(jsonInput);

			// Convert JSON to DelegateContext
			DelegateContext context = RestConverter.convertJsonToDelegateContext(operation, jsonObject);

			// Process the context
			delegateResponse = this.getDelegateHandlerService().process(context);
		} catch (AlepoCustomException ae) {
			delegateResponse.setStatus(ae);
		} catch (Exception e) {
			 _logger.error("Error in processing request " + e.getMessage());
			delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_JSON_RECEIVED);
		}
		return RestConverter.createRestResponse(delegateResponse);
	}
}