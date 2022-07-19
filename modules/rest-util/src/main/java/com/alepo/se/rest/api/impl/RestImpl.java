package com.alepo.se.rest.api.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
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

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(service = RestService.class)
public class RestImpl implements RestService
{

    /** The _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(RestImpl.class);


    @Override
    public RestResponse get(MultivaluedMap<String, String> queryParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(queryParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
            delegateResponse.setValue("errorMsg", context.getValue("errorMsg"));
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        if (queryParams.containsKey("listName"))
        {
            delegateResponse.setValue("listName", queryParams.getFirst("listName"));
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse post(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(formParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
            delegateResponse.setValue("errorMsg", context.getValue("errorMsg"));
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse put(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(formParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
            delegateResponse.setValue("errorMsg", context.getValue("errorMsg"));
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse delete(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            DelegateContext context = RestConverter.convertRequestToDelegateContext(formParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Reference
    public void setDelegateHandlerService(DelegateHandlerService delegateHandlerService)
    {
        this._delegateHandlerService = delegateHandlerService;
    }

    private DelegateHandlerService _delegateHandlerService;


    @Override
    public RestResponse importPipeline()
    {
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


    @Override
    public RestResponse initializePipeline()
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


    @Override
    public RestResponse clearQueries()
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey("clearQueries", BasicErrorCodes.KEY_SUCCESS);
        SqlQueriesUtil.getInstance().clearAllQueries();
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse notFound(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(GetterUtil.getString(formParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK),
                BasicErrorCodes.KEY_MESSAGE_RECORD_NOT_FOUND);
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse invalidQueryParamResponse(MultivaluedMap<String, String> queryParams)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        String operationName = GetterUtil.getString(queryParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK);
        delegateResponse.setStatusKey(operationName, "INVALID_PARAMETER_NAME", queryParams.entrySet().stream().findFirst().get().getKey());
        return RestConverter.createRestResponse(delegateResponse);
    }
}
