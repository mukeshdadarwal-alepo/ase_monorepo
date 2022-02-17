package com.alepo.se.config.management.web.portlet;

import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.config.management.service.ConfNodeTypeLocalService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(service = ConfigPortlet.class)
public class ConfigPortlet extends GenericCRUDPortlet
{

    private static final Log _log = LogFactoryUtil.getLog(ConfigPortlet.class);
    @Reference
    ConfNodeTypeLocalService confNodeTypeLocalService;


    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("ConfigPortlet" + confNodeTypeLocalService);
        }
    }


    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        _log.info("renderSpecific");
        super.renderSpecific(request, response);
    }
}
