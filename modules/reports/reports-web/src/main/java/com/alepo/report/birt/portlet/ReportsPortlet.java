package com.alepo.report.birt.portlet;

import com.alepo.report.birt.constants.ReportsPortletKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import java.io.IOException;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;


/**
 * @author jitendra.jaware
 */
@Component(
        immediate = true,
        property = {"com.liferay.portlet.display-category=Reports", "com.liferay.portlet.header-portlet-css=/css/main.css",
                "com.liferay.portlet.instanceable=true", "javax.portlet.display-name=Reports", "javax.portlet.init-param.template-path=/",
                "javax.portlet.init-param.view-template=/view.jsp", "javax.portlet.name=" + ReportsPortletKeys.REPORTS,
                "javax.portlet.resource-bundle=content.Language", "javax.portlet.security-role-ref=power-user,user"},
        service = Portlet.class)
public class ReportsPortlet extends MVCPortlet
{

    private static Log logger = LogFactoryUtil.getLog(ReportsPortlet.class);


    @Override
    public void processAction(ActionRequest req, ActionResponse res) throws IOException, PortletException
    {
        logger.info("processAction method of Repors Portlet.");
    }


    @Override
    public final void render(RenderRequest req, RenderResponse res) throws IOException, PortletException
    {
    }
}