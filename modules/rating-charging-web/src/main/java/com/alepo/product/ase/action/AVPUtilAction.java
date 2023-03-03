/*
 * Alepo Copyright
 */
package com.alepo.product.ase.action;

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
import javax.portlet.PortletConfig;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.utils.AVPUtil;
import com.alepo.util.StringPoolExt;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.struts.ActionConstants;
import com.liferay.portal.struts.PortletAction;
import com.liferay.portal.util.PortalUtil;


// TODO: Auto-generated Javadoc
/**
 * The class AVPUtilAction is used to manage the key value pair of PCRF.
 */
public class AVPUtilAction extends PortletAction
{

    /** The Constant logger. */
    private final static Log logger = LogFactoryUtil.getLog(AVPUtilAction.class);


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.struts.PortletAction#processAction(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm,
     * javax.portlet.PortletConfig, javax.portlet.ActionRequest, javax.portlet.ActionResponse)
     */
    @Override
    public void processAction(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, ActionRequest req, ActionResponse res)
            throws Exception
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
        if (StringUtils.isEmpty(forward))
        {
            setForward(req, ActionConstants.COMMON_NULL);
        }
        else
        {
            setForward(req, forward);
        }
        pw.write(obj.toString());
        pw.close();
    }


    /**
     * Returns the entity columns.
     *
     * @param req the req
     * @return the entity columns
     * @throws SystemException the system exception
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.struts.PortletAction#render(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm,
     * javax.portlet.PortletConfig, javax.portlet.RenderRequest, javax.portlet.RenderResponse)
     */
    @Override
    public ActionForward render(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, RenderRequest req, RenderResponse renderResponse)
            throws Exception
    {
        String cmd = req.getParameter("CMD");
        if (!StringUtils.isEmpty(cmd))
        {
            return mapping.findForward("ase.avputil" + "." + cmd);
        }
        else
            return mapping.findForward("ase.avputil" + ".view");
    }
}
