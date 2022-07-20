package com.alepo.se.rest.api.application;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(service = RestService.class)
public class RestImpl implements RestService
{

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


    @Reference
    public void setDelegateHandlerService(DelegateHandlerService delegateHandlerService)
    {
        this._delegateHandlerService = delegateHandlerService;
    }


    @Override
    public DelegateHandlerService getDelegateHandlerService()
    {
        return this._delegateHandlerService;
    }

    private DelegateHandlerService _delegateHandlerService;
}
