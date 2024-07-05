package com.alepo.se.rest.api.application;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.rest.api.util.RestUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.PortalUtil;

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
            User user = PortalUtil.getUser(httpServletRequest);
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            DelegateContext context = RestConverter.convertRequestToDelegateContext(queryParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey("", BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        if (queryParams.containsKey("listName"))
        {
            delegateResponse.setValue("listName", queryParams.getFirst("listName"));
        }
        RestUtil.clearAndInvalidateSession(httpServletRequest);
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse post(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            User user = PortalUtil.getUser(httpServletRequest);
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            DelegateContext context = RestConverter.convertRequestToDelegateContext(formParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey("", BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        RestUtil.clearAndInvalidateSession(httpServletRequest);
        return RestConverter.createRestResponse(delegateResponse);
    }


    @Override
    public RestResponse put(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            User user = PortalUtil.getUser(httpServletRequest);
            ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
            serviceContext.setUserId(user.getUserId());
            DelegateContext context = RestConverter.convertRequestToDelegateContext(formParams, httpServletRequest);
            delegateResponse = _delegateHandlerService.process(context);
            RestUtil.clearAndInvalidateSession(httpServletRequest);
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey("", BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        RestUtil.clearAndInvalidateSession(httpServletRequest);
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
