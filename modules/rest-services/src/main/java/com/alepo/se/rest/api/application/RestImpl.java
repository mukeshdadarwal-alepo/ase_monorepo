package com.alepo.se.rest.api.application;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.rest.api.service.RestService;
import com.alepo.se.rest.api.util.RestConverter;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.audit.AuditRequestThreadLocal;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.servlet.PortalSessionContext;
import com.liferay.portal.kernel.servlet.PortalSessionThreadLocal;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.PortalUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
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
        clearSession(httpServletRequest);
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
        clearSession(httpServletRequest);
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
        }
        catch (AlepoCustomException ae)
        {
            delegateResponse.setStatus(ae);
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey("", BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
        }
        clearSession(httpServletRequest);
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


    private void clearSession(HttpServletRequest httpServletRequest)
    {
        HttpSession session = httpServletRequest.getSession(false);
        if (session != null)
        {
            session.setMaxInactiveInterval(1);
            httpServletRequest.removeAttribute("HTTPS_INITIAL");
            PortalSessionContext.remove(session.getId());
            SessionMessages.clear(httpServletRequest);
            session.invalidate();
        }
        AuditRequestThreadLocal.removeAuditThreadLocal();
        ServiceContextThreadLocal.pushServiceContext(null);
        if (PortalSessionThreadLocal.getHttpSession() != null)
        {
            PortalSessionThreadLocal.setHttpSession(null);
        }
    }
}
