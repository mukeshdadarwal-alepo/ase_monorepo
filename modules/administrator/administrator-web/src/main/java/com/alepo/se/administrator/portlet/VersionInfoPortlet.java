package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.portlet.util.AdministratorUtilPortlet;
import com.alepo.se.administrator.util.DelegateProcessotClassFinder;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;


/**
 * @author jitendra.jaware
 */
public class VersionInfoPortlet extends GenericPortlet
{

    /** The Constant logger. */
    protected final static Log _logger = LogFactoryUtil.getLog(VersionInfoPortlet.class);


    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        Bundle[] bundles = AdministratorUtilPortlet.getBundles();
        List<VersionInfo> versionInfoList = new ArrayList<VersionInfo>();
        for (Bundle bundle : bundles)
        {
            String symbolicName = bundle.getSymbolicName();
            if (StringUtils.contains(symbolicName, "alepo"))
            {
                VersionInfo versionInfo = new VersionInfo().build(bundle);
                versionInfoList.add(versionInfo);
            }
        }
        request.setAttribute("versionInfoList", versionInfoList);
        super.renderSpecific(request, response);
    }
}