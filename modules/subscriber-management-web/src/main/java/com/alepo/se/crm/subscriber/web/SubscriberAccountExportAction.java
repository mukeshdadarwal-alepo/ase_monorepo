package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.struts.model.ActionForward;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The SubscriberAccountExportAction class extends the GenericPortlet class to provide
 * custom portlet functionality for exporting subscriber account data. It overrides the
 * serveResource method to handle resource serving specific to subscriber account exports.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberAccountExportAction extends GenericPortlet
{

    static String ASE_HOME = System.getProperty("catalina.base");
    /**
     * A static SimpleDateFormat object used for formatting dates in a specific pattern.
     * The pattern "ddMMyyyy_HHmmssSSS" is commonly used to generate timestamps for
     * filenames or logs.
     *
     * @AIGeneratedComment.
     */
    static SimpleDateFormat format = new SimpleDateFormat("ddMMyyyy_HHmmssSSS");


    /**
     * Handles the serving of resources such as files or dynamic content in response to
     * AJAX calls or resource URLs. This method processes resource requests and generates
     * the appropriate output on the resource response.
     *
     * @param actionRequest The resource request object containing request data.
     * @param actionResponse The resource response object used for sending back the
     *            response.
     * @throws IOException If an input or output exception occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException
    {
        String CMD = ParamUtil.getString(actionRequest, StringPoolExt.CMD, StringPool.BLANK);
        try
        {
            if ("exportOperation".equalsIgnoreCase(CMD))
            {
                File exportFile = SubscriberAccountExportHelper.performExportOperation(actionRequest);
                String password = GetterUtil.getString(actionRequest.getParameter("password"), "");
                String fileName = SubscriberAccountExportHelper.createZip(exportFile, password).getString("fileName");
                actionResponse.setContentType("application/json");
                JSONObject jsonResponse = JSONFactoryUtil.createJSONObject();
                jsonResponse.put("exportedFileName", fileName);
                PrintWriter writer = actionResponse.getWriter();
                writer.print(jsonResponse.toString());
                actionRequest.setAttribute("exportedFileName", fileName);
            }
            else if ("downloadFile".equalsIgnoreCase(CMD))
            {
                String fileNameRe = actionRequest.getParameter("fileName");
                File file = new File(ASE_HOME + File.separator + "Exportdata" + File.separator + fileNameRe);
                super.downloadFile(actionResponse, file.getAbsolutePath());
            }
        }
        catch (AlepoCustomException e)
        {
        }
    }
}