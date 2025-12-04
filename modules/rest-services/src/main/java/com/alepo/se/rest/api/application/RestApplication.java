package com.alepo.se.rest.api.application;

import com.alepo.se.rest.api.filter.InputValidationSecurityFilter;
import com.alepo.se.rest.api.filter.SecurityFilter;
import com.alepo.se.rest.api.filter.SessionClearingFilter;
import com.alepo.se.rest.api.mapper.CustomExceptionMapper;
import com.alepo.se.rest.api.resource.ApplicationResource;
import com.alepo.se.rest.api.resource.GenericResource;
import com.alepo.se.rest.api.resource.ResellerResource;
import com.alepo.se.rest.api.resource.SubscriberResource;
import com.alepo.se.rest.api.resource.SubscriptionResource;
import com.alepo.se.rest.api.resource.WhatsAppSubscriberResource;
import com.alepo.se.rest.api.service.RestService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.ConfigurationPolicy;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.jaxrs.whiteboard.JaxrsWhiteboardConstants;


/**
 * @author jitendra.jaware
 */
@Component(
        property = {"auth.verifier.SSOAuthVerifier.urls.includes=/*", JaxrsWhiteboardConstants.JAX_RS_APPLICATION_BASE + "=/rest-services",
                JaxrsWhiteboardConstants.JAX_RS_NAME + "=RestServices",
                JaxrsWhiteboardConstants.JAX_RS_MEDIA_TYPE + "=application/xml," + "application/json, " + "application/x-www-form-urlencoded,"
                        + MediaType.MULTIPART_FORM_DATA},
        configurationPid = "com.alepo.se.rest.api.config.RESTConfiguration", configurationPolicy = ConfigurationPolicy.OPTIONAL,
        service = Application.class)
public class RestApplication extends Application
{

    @Reference(target = "(component.name=com.alepo.se.rest.api.application.RestImpl)")
    public void setRestLocalService(RestService restService)
    {
        this._restLocalService = restService;
    }

    private RestService _restLocalService;
    private static final Log _log = LogFactoryUtil.getLog(RestApplication.class);


    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("Rest service activated");
        }
    }


    public Set<Object> getSingletons()
    {
        Collections.<Object> singleton(this);
        Set<Object> singletons = new HashSet<Object>();
        // Add InputValidationSecurityFilter first to validate all requests before authentication
        singletons.add(new InputValidationSecurityFilter());
        singletons.add(new SecurityFilter());
        singletons.add(this);
        singletons.add(new SubscriberResource(this._restLocalService));
        singletons.add(new GenericResource(this._restLocalService));
        singletons.add(new ApplicationResource(this._restLocalService));
        singletons.add(new ResellerResource(this._restLocalService));
        singletons.add(new WhatsAppSubscriberResource(this._restLocalService));
        singletons.add(new SubscriptionResource(this._restLocalService));
        singletons.add(new CustomExceptionMapper());
        singletons.add(new SessionClearingFilter());
        return singletons;
    }


    public RestService getRestLocalService()
    {
        return _restLocalService;
    }
}