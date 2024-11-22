package com.alepo.se.crm.rc.web.action;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.rc.utils.AVPUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletException;

import org.apache.commons.lang.StringUtils;


/**
 * The AVPUtilAction class extends the MVCPortlet class to provide action utilities
 * specific to AVP (Attribute-Value Pair) processing. It contains methods to handle action
 * requests and responses within the portlet.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AVPUtilAction extends MVCPortlet
{

    private final static Log logger = LogFactoryUtil.getLog(AVPUtilAction.class);


    /**
     * Processes the action request and generates the appropriate action response. This
     * method is invoked to handle a specific action triggered within the portlet, such as
     * form submissions or interactive commands.
     *
     * @param req The action request object containing the action data.
     * @param res The action response object used to send a response to the client.
     * @throws IOException If an input or output error occurs while processing the action.
     * @throws PortletException If a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processAction(ActionRequest req, ActionResponse res) throws IOException, PortletException
    {
        PortalUtil.getHttpServletResponse(res).setContentType("application/json");
        PortalUtil.getHttpServletResponse(res).setHeader("Cache-Control", "no-store");
        PrintWriter pw = PortalUtil.getHttpServletResponse(res).getWriter();
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        logger.warn("In AVPUtilAction Process Action ");
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD);
        String forward = req.getParameter("forward");
        try
        {
            if (cmd.equals("getcolumnnames"))
            {
                obj = getEntityColumns(req);
            }
            else if (cmd.equalsIgnoreCase("getLuaScipt"))
            {
                String InterfaceId = GetterUtil.getString(req.getParameter("INTERFACEID"));
                String lua = StringPool.BLANK;
                TreeMap<String, String> luaFileMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", StringPool.BLANK, "PCRF");
                String luaFilePath = luaFileMap.get("LUACONFIGS_FILE_PATH");
                if (InterfaceId.equalsIgnoreCase("GXREQUEST_LUANAME"))
                {
                    lua = luaFileMap.get("GXREQUEST_LUANAME");
                }
                else if (InterfaceId.equalsIgnoreCase("SOAPREQUEST_LUANAME"))
                {
                    lua = luaFileMap.get("SOAPREQUEST_LUANAME");
                }
                else if (InterfaceId.equalsIgnoreCase("RADIUSREQUEST_LUANAME"))
                {
                    lua = luaFileMap.get("RADIUSREQUEST_LUANAME");
                }
                String filePath = luaFilePath + lua;
                BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), Charset.defaultCharset()));;
                try
                {
                    // Initializes a StringBuilder instance for efficient string
                    // manipulation.
                    // @AIGeneratedComment.
                    StringBuilder sb = new StringBuilder();
                    String line = br.readLine();
                    while (line != null)
                    {
                        sb.append(line);
                        sb.append(StringPool.NEW_LINE);
                        line = br.readLine();
                    }
                    String everything = sb.toString();
                    obj.put("fileContents", everything);
                    br.close();
                }
                catch (FileNotFoundException e)
                {
                    logger.info("FileNotFoundException Exception... ");
                    logger.error(e);
                }
                catch (IOException e)
                {
                    logger.error("IOException Exception..." + e.getMessage());
                }
                obj.put("statusCode", 0);
                obj.put("FilePath", filePath);
            }
        }
        catch (SystemException systemException)
        {
            logger.error(systemException.getMessage());
            logger.debug(systemException);
            logger.warn("Exception In Generic:" + systemException.getMessage());
            obj.put("statusCode", 99999);
            if (systemException.getMessage() == null)
            {
                obj.put("statusText", "Unknown Error. Contact Administrator for Details.");
            }
            else
            {
                obj.put("statusText", systemException.getMessage());
            }
        }
        pw.write(obj.toString());
        pw.close();
    }


    /**
     * Retrieves the column details of an entity from the action request. This method
     * parses the request parameters to extract the necessary column information and
     * constructs a JSONObject representing the entity's columns.
     *
     * @param req The action request containing the entity column data.
     * @return A JSONObject representing the entity's columns.
     * @throws SystemException If there is an issue processing the request or constructing
     *             the JSONObject.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getEntityColumns(ActionRequest req) throws SystemException
    {
        Map<String, String> _configProperties = ConfUtil.getConfiguration("admin", StringPool.BLANK, "PCRFENTITYCOLUMNS");
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entity = GetterUtil.getString(req.getParameter("ENTITY"));
        JSONArray methodNameArray = JSONFactoryUtil.createJSONArray();
        if ("RequestList".equals(entity))
        {
            entity = "Request";
            logger.info("Fetching record from entity  " + entity);
            methodNameArray = AVPUtil.getInstance().getVendorAttributeList();
        }
        else
        {
            if ("Session".equals(entity))
            {
                entity = "Sessions";
            }
            else if ("Subscription".equals(entity))
            {
                entity = "Subscriptions";
            }
            logger.info("Fetching record from entity  " + entity);
            String entityName = StringUtils.upperCase(entity.substring(entity.lastIndexOf('.') + 1));
            if (_configProperties.containsKey(entityName))
            {
                String[] colNames = StringUtils.split(_configProperties.get(entityName), StringPool.COMMA);
                for (String name : colNames)
                {
                    methodNameArray.put(JSONFactoryUtil.createJSONObject().put("name", name));
                }
            }
        }
        obj.put("statusCode", 0);
        obj.put("methods", methodNameArray);
        return obj;
    }
}