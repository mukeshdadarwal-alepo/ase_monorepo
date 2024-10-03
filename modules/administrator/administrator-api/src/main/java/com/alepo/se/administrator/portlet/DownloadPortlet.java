package com.alepo.se.administrator.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The DownloadPortlet class extends the GenericPortlet and provides functionality for
 * serving downloadable resources.
 *
 * This class is designed to handle resource requests and serve content such as files or
 * dynamic resources generated on-the-fly. It overrides the serveResource method to
 * implement custom resource serving logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DownloadPortlet extends GenericPortlet
{

    private static Log logger = LogFactoryUtil.getLog(DownloadPortlet.class);


    /**
     * Serves a resource request within a portlet. This method is invoked to handle AJAX
     * requests or to serve any resources like files or images. It processes the request
     * based on the parameters and writes the response directly to the output stream of
     * the ResourceResponse.
     *
     * @param resourceRequest The request object representing the client's request for a
     *            resource.
     * @param resourceResponse The response object where the portlet must set the content
     *            type and write the binary or text data.
     * @throws IOException if an I/O error occurs while handling the request.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws IOException, PortletException
    {
        if (StringUtils.isNotBlank(resourceRequest.getParameter("downloadRequest"))
                && StringUtils.isNotBlank(resourceRequest.getParameter("fileName")))
        {
            generateAndDownloadFile(resourceRequest, resourceResponse, null);
        }
        else
        {
            super.serveResource(resourceRequest, resourceResponse);
        }
    }
}
