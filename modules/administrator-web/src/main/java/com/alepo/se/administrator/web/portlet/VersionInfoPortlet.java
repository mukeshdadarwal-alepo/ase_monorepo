package com.alepo.se.administrator.web.portlet;

import com.alepo.se.administrator.portlet.AdministratorUtilPortlet;
import com.alepo.se.administrator.portlet.GenericPortlet;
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
 * The VersionInfoPortlet class extends the GenericPortlet and provides functionality to
 * display version information about the software. This class handles portlet lifecycle
 * methods and defines custom rendering behavior specific to the display of version
 * information.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class VersionInfoPortlet extends GenericPortlet
{

    protected final static Log _logger = LogFactoryUtil.getLog(VersionInfoPortlet.class);


    /**
     * Renders a specific view for the VersionInfoPortlet. This method is called when the
     * portlet framework requests the portlet to render its view. It handles the rendering
     * logic specific to the portlet's requirements, such as displaying version
     * information.
     *
     * @param request The render request object containing the client's request
     *            information.
     * @param response The render response object used to send the HTML response to the
     *            client.
     * @throws IOException If an input or output exception occurs while the portlet is
     *             handling the render request.
     * @throws PortletException If the portlet encounters difficulty fulfilling the
     *             rendering request.
     *
     * @AIGeneratedComment.
     */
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