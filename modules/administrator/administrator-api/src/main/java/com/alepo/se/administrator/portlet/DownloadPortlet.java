/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The class ImportUtilityAction allows to perform and manage the bulk import operation of
 * data/records into the system.
 */
public class DownloadPortlet extends GenericPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(DownloadPortlet.class);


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
