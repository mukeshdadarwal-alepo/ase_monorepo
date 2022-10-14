package com.alepo.se.config.management.web.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.datatable.list.DataTableColumnSpecs;
import com.alepo.se.administrator.datatable.list.DataTableRequest;
import com.alepo.se.administrator.model.ServerNode;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.server.cachereload.CacheReloadClient;
import com.alepo.se.administrator.service.ServerNodeLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.config.management.exception.CMException;
import com.alepo.se.config.management.factory.CMProcessingFactory;
import com.alepo.se.config.management.helpers.SVNHelper;
import com.alepo.se.config.management.model.ConfFilePath;
import com.alepo.se.config.management.model.ConfNode;
import com.alepo.se.config.management.model.ConfNodeType;
import com.alepo.se.config.management.model.ConfOperations;
import com.alepo.se.config.management.model.ConfigurationNodes;
import com.alepo.se.config.management.model.Configurations;
import com.alepo.se.config.management.model.LogPath;
import com.alepo.se.config.management.model.TraceConfigurations;
import com.alepo.se.config.management.service.ConfFilePathLocalServiceUtil;
import com.alepo.se.config.management.service.ConfNodeLocalServiceUtil;
import com.alepo.se.config.management.service.ConfNodeTypeLocalServiceUtil;
import com.alepo.se.config.management.service.ConfOperationsLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationNodesLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationsLocalServiceUtil;
import com.alepo.se.config.management.service.LogPathLocalServiceUtil;
import com.alepo.se.config.management.service.TraceConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.audit.AuditTrailHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ConfManagementPortlet extends GenericCRUDPortlet
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(ConfManagementPortlet.class);


    @Override
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) throws IOException, PortletException
    {
        String strutsAction = ParamUtil.getString(actionRequest, StringPoolExt.STRUTS_ACTION);
        if (strutsAction.equalsIgnoreCase("/ase/nodetypes_action"))
        {
            super.processAction(actionRequest, actionResponse);
        }
        else
        {
            oldProcessAction(actionRequest, actionResponse);
        }
    }


    public void oldProcessAction(ActionRequest req, ActionResponse res) throws IOException, PortletException
    {
        _log.info("process action");
        PortalUtil.getHttpServletResponse(res).setContentType("application/json");
        PortalUtil.getHttpServletResponse(res).setHeader("Cache-Control", "no-store");
        PrintWriter pw = PortalUtil.getHttpServletResponse(res).getWriter();
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD, StringPool.BLANK);
        _log.info("CMD ==" + cmd);
        try
        {
            if (cmd.equalsIgnoreCase("showlogs"))
            {
                obj = readLogs(req);
            }
            else if (cmd.equalsIgnoreCase("showconfig"))
            {
                obj = readConfig(req);
            }
            else if (cmd.equalsIgnoreCase("createoperation"))
            {
                obj = processOperation(req);
            }
            else if (cmd.equalsIgnoreCase("executeOperation"))
            {
                obj = executeOperation(req);
            }
            else if (cmd.equalsIgnoreCase("saveconfig"))
            {
                obj = saveConfigurationFile(req);
            }
            else if (cmd.equalsIgnoreCase("opsdelete") || cmd.equalsIgnoreCase("delete") || StringPoolExt.DELETE.equals(cmd))
            {
                obj = deleteOperations(req);
            }
            else if (cmd.equalsIgnoreCase("deletetrace"))
            {
                obj = deleteTrace(req);
            }
            else if (cmd.equalsIgnoreCase("importlicence"))
            {
                obj = importLicenceKey(req);
            }
            else if (cmd.equalsIgnoreCase("getSVNFile"))
            {
                obj = getSVNFile(req);
            }
            else if (cmd.equalsIgnoreCase("editnode") || cmd.equalsIgnoreCase("processnode") || cmd.equalsIgnoreCase("cloneNode"))
            {
                obj = processNode(req);
            }
            else if (cmd.equalsIgnoreCase("editlog") || cmd.equalsIgnoreCase("processlog"))
            {
                obj = processLog(req);
            }
            else if (cmd.equalsIgnoreCase("editfile") || cmd.equalsIgnoreCase("processfile"))
            {
                obj = processfile(req);
            }
            else if (cmd.equalsIgnoreCase("createtraceentity"))
            {
                obj = processTraceEntity(req);
            }
            else if (cmd.equalsIgnoreCase("enabletrace"))
            {
                obj = enableTrace(req);
            }
            else if (cmd.equalsIgnoreCase("disabletrace"))
            {
                obj = disableTrace(req);
            }
            else if (cmd.equalsIgnoreCase("savelic"))
            {
                obj = saveLicenseFile(req);
            }
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage(), ex);
            obj.put("statusCode", 99999);
            obj.put("statusText", ex.getMessage());
        }
        pw.write(obj.toString());
        pw.close();
    }


    /**
     * Enables the trace.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject enableTrace(ActionRequest req) throws Exception
    {
        return toggleTrace(req, true);
    }


    /**
     * Toggles the trace.
     * 
     * @param req the req
     * @param enable the enable
     * @return the JSON object
     * @throws ClassNotFoundException the class not found exception
     * @throws Exception the exception
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private JSONObject toggleTrace(ActionRequest req, boolean enable) throws ClassNotFoundException, Exception, SystemException, PortalException
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String commandName = null;
        String nodeType = req.getParameter("nodeType");
        String[] pKeys = req.getParameterValues("Tracecmd");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        commandName = req.getParameter("commandName");
        parameterMap.put("pKeys", pKeys);
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                String[] pKeyValues = pKeys[i].split(":");
                String compositeKeyArray2 = pKeyValues[1];
                String compositeKeyArray3 = pKeyValues[2];
                String compositeKeyArray4 = pKeyValues[3];
                if (compositeKeyArray4.equalsIgnoreCase("IMSI"))
                {
                    compositeKeyArray4 = "Subscription-Id:Subscription-Id-Type = 1:Subscription-Id-Data";
                    _log.info("compositeKeyArray4= " + compositeKeyArray4);
                }
                else if (compositeKeyArray4.equalsIgnoreCase("MSISDN"))
                {
                    compositeKeyArray4 = "Subscription-Id:Subscription-Id-Type = 0:Subscription-Id-Data";
                    _log.info("compositeKeyArray4= " + compositeKeyArray4);
                }
                else if (compositeKeyArray4.equalsIgnoreCase("SIP_URI"))
                {
                    compositeKeyArray4 = "Subscription-Id:Subscription-Id-Type = 2:Subscription-Id-Data";
                    _log.info("compositeKeyArray4= " + compositeKeyArray4);
                }
                else if (compositeKeyArray4.equalsIgnoreCase("USER_NAI"))
                {
                    compositeKeyArray4 = "Subscription-Id:Subscription-Id-Type = 3:Subscription-Id-Data";
                    _log.info("compositeKeyArray4= " + compositeKeyArray4);
                }
                else
                {
                    _log.info("compositeKeyArray4= " + compositeKeyArray4);
                }
                String param = compositeKeyArray3 + ":" + compositeKeyArray4 + " = " + "\"" + compositeKeyArray2 + "\"";
                _log.info("parameter is:=" + param);
                Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[ServerControl]", "rbs.conf");
                String notifySecret = configMap.get("ServerNotifySecret");
                CacheReloadClient requestClientSocket = CacheReloadClient.getInstance();
                boolean globalInt = GetterUtil.getInteger(req.getParameter("global")) == 1 ? true : false;
                ConfNode confnode = null;
                if (globalInt)
                {
                    // method1.invoke(obj1, commandName, param);
                    List<ServerNode> targetServersList = ServerNodeLocalServiceUtil.getServerNodes(0,
                            ServerNodeLocalServiceUtil.getServerNodesCount());
                    for (Iterator<ServerNode> iterator = targetServersList.iterator(); iterator.hasNext();)
                    {
                        ServerNode targetServerVO = iterator.next();
                        String ip = String.valueOf(CommonUtils.getInstance().convertIpToString(targetServerVO.getServerIp()));
                        boolean isRequested = requestClientSocket.sendRequest(commandName, param, ip, notifySecret);
                        if (isRequested == true)
                        {
                            logger.info("Requested command sent to server through socket.");
                        }
                        else
                        {
                            logger.info("Requested command not passed to server through socket.");
                        }
                    }
                }
                else
                {
                    DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("recId").eq(GetterUtil.getLong(nodeType)));
                    List<ConfNode> listConfNode = (List) ConfNodeLocalServiceUtil.dynamicQuery(query);
                    if (listConfNode != null && listConfNode.size() > 0)
                    {
                        confnode = listConfNode.get(0);
                        boolean isRequested = requestClientSocket.sendRequest(commandName, param, GetterUtil.getString(confnode.getHostAddress()),
                                notifySecret);
                        if (isRequested == true)
                        {
                            logger.info("Requested command sent to server through socket.");
                        }
                        else
                        {
                            logger.info("Requested command not passed to server through socket.");
                        }
                    }
                }
            }
        }
        String recId = req.getParameter("recId");
        StringBuffer statusMsg;
        TraceConfigurations operation_ = null;
        long operationIndex = GetterUtil.getLong(recId);
        operation_ = TraceConfigurationsLocalServiceUtil.getTraceConfigurations(operationIndex);
        operation_.setTraceFlag(enable);
        TraceConfigurationsLocalServiceUtil.updateTraceConfigurations(operation_);
        obj.put("statusCode", "0");
        statusMsg = enable ? new StringBuffer("Enabled") : new StringBuffer("Disabled");
        obj.put("statusText", statusMsg.append(" Trace Successfully"));
        return obj;
    }


    /**
     * Disables the trace.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject disableTrace(ActionRequest req) throws Exception
    {
        return toggleTrace(req, false);
    }


    /**
     * Deletes the trace.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject deleteTrace(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entityString = req.getParameter("ENTITY");
        Class<?> entity = Class.forName(entityString);
        String[] pKeys = ParamUtil.getParameterValues(req, StringPoolExt.DELETEITEM);
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        int deleted = 0;
        parameterMap.put("pKeys", pKeys);
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                String[] pKeyValues = pKeys[i].split(":");
                String compositeKeyArray1 = pKeyValues[0];
                if (methods.containsKey("primaryKey"))
                {
                    Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                    getMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), compositeKeyArray1));
                    Method delMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                    logger.debug("Deleting " + compositeKeyArray1);
                    delMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), compositeKeyArray1));
                    deleted++;
                }
            }
        }
        obj.put("statusCode", "0");
        obj.put("statusText", deleted + " Record(s) Deleted Successfully");
        return obj;
    }


    /**
     * Processes the trace entity.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public JSONObject processTraceEntity(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String fileName = null;
        String commandName = null;
        String attributeName = req.getParameter("attributeName");
        String attributeValue = req.getParameter("attributeValue");
        fileName = req.getParameter("recId");
        String recId = req.getParameter("recId");
        String nodeType = req.getParameter("nodeType");
        String global = req.getParameter("global");
        commandName = req.getParameter("commandName");
        long operationId = 0;
        TreeMap<String, String> TraceLogMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Tracelogs");
        String maxAllowedTraceInstance = TraceLogMap.get("MaxAllowedTraceInstance");
        // Get the total number of trace instance that are configured in system.
        DynamicQuery queryTracelog = TraceConfigurationsLocalServiceUtil.dynamicQuery();
        List total_rows = TraceConfigurationsLocalServiceUtil.dynamicQuery(queryTracelog);
        _log.info("maxAllowedTraceInstance is :=" + maxAllowedTraceInstance);
        if (total_rows.size() >= Integer.parseInt(maxAllowedTraceInstance))
        {
            _log.error("Cannot create the Trace Entity, Maximum number of allowed Trace =" + maxAllowedTraceInstance);
            obj.put("statusCode", 1);
            obj.put("statusText", "Cannot create the Trace Instance, Maximum number of allowed Trace Instance exceeded");
        }
        else
        {
            try
            {
                DynamicQuery query1 = TraceConfigurationsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("attributeName").eq(attributeName))
                        .add(PropertyFactoryUtil.forName("attributeValue").eq(attributeValue));
                if (recId != null && !recId.equals("0"))
                {
                    long operationIndex = GetterUtil.getLong(recId);
                    query1.add(PropertyFactoryUtil.forName("recId").ne(operationIndex));
                }
                query1.add(PropertyFactoryUtil.forName("nodeType").eq(GetterUtil.getLong(nodeType)));
                query1.add(PropertyFactoryUtil.forName("isGlobal").eq(GetterUtil.getInteger(global)));
                List rows = TraceConfigurationsLocalServiceUtil.dynamicQuery(query1);
                boolean globalInt = GetterUtil.getInteger(req.getParameter("global")) == 1 ? true : false;
                if (rows.size() <= 0)
                {
                    TraceConfigurations operation_ = null;
                    if (recId == null || recId.equals("0"))
                    {
                        long operationIndex = CounterLocalServiceUtil.increment(TraceConfigurations.class.getName());
                        operation_ = TraceConfigurationsLocalServiceUtil.createTraceConfigurations(operationIndex);
                    }
                    else
                    {
                        long operationIndex = GetterUtil.getLong(recId);
                        operation_ = TraceConfigurationsLocalServiceUtil.getTraceConfigurations(operationIndex);
                        operation_.setTraceFlag(false);
                        String parameter = null;
                        commandName = "DisableTrace";
                        if (operation_.getAttributeName().equalsIgnoreCase("IMSI"))
                        {
                            parameter = "Subscription-Id:Subscription-Id-Type = 1:Subscription-Id-Data";
                            _log.info("parameter= " + parameter);
                        }
                        else if (operation_.getAttributeName().equalsIgnoreCase("MSISDN"))
                        {
                            parameter = "Subscription-Id:Subscription-Id-Type = 0:Subscription-Id-Data";
                            _log.info("parameter= " + parameter);
                        }
                        else if (operation_.getAttributeName().equalsIgnoreCase("SIP_URI"))
                        {
                            parameter = "Subscription-Id:Subscription-Id-Type = 2:Subscription-Id-Data";
                            _log.info("parameter= " + parameter);
                        }
                        else if (operation_.getAttributeName().equalsIgnoreCase("USER_NAI"))
                        {
                            parameter = "Subscription-Id:Subscription-Id-Type = 3:Subscription-Id-Data";
                            _log.info("parameter= " + parameter);
                        }
                        else
                        {
                            parameter = operation_.getAttributeName();
                        }
                        String param = operation_.getRecId() + fileName + ":" + parameter + " = " + "\"" + operation_.getAttributeValue() + "\"";
                        Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[ServerControl]", "rbs.conf");
                        String notifySecret = configMap.get("ServerNotifySecret");
                        CacheReloadClient requestClientSocket = CacheReloadClient.getInstance();
                        if (globalInt)
                        {
                            // method1.invoke(obj1, commandName, param);
                            List<ServerNode> targetServersList = ServerNodeLocalServiceUtil.getServerNodes(0,
                                    ServerNodeLocalServiceUtil.getServerNodesCount());
                            for (Iterator<ServerNode> iterator = targetServersList.iterator(); iterator.hasNext();)
                            {
                                ServerNode targetServerVO = iterator.next();
                                String ip = String.valueOf(CommonUtils.getInstance().convertIpToString(targetServerVO.getServerIp()));
                                boolean isRequested = requestClientSocket.sendRequest(commandName, param, ip, notifySecret);
                                if (isRequested == true)
                                {
                                    logger.info("Requested command sent to server through socket.");
                                }
                                else
                                {
                                    logger.info("Requested command not passed to server through socket.");
                                }
                            }
                        }
                        else
                        {
                            // method2.invoke(obj1, commandName,
                            // param,operation_.getHostAddress());
                            ConfNode confnode = null;
                            DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery()
                                    .add(PropertyFactoryUtil.forName("recId").eq(GetterUtil.getLong(nodeType)));
                            List<ConfNode> listConfNode = (List) ConfNodeLocalServiceUtil.dynamicQuery(query);
                            if (listConfNode != null && listConfNode.size() > 0)
                            {
                                confnode = listConfNode.get(0);
                                boolean isRequested = requestClientSocket.sendRequest(commandName, param,
                                        GetterUtil.getString(confnode.getHostAddress()), notifySecret);
                                if (isRequested == true)
                                {
                                    logger.info("Requested command sent to server through socket.");
                                }
                                else
                                {
                                    logger.info("Requested command not passed to server through socket.");
                                }
                            }
                        }
                    }
                    ConfNode confnode = null;
                    if (!globalInt)
                    {
                        DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery()
                                .add(PropertyFactoryUtil.forName("recId").eq(GetterUtil.getLong(nodeType)));
                        List<ConfNode> listConfNode = (List) ConfNodeLocalServiceUtil.dynamicQuery(query);
                        if (listConfNode != null && listConfNode.size() > 0)
                        {
                            confnode = listConfNode.get(0);
                            operation_.setHostAddress(GetterUtil.getString(confnode.getHostAddress()));
                        }
                    }
                    operation_.setAttributeName(GetterUtil.getString(attributeName));
                    operation_.setAttributeValue(GetterUtil.getString(req.getParameter("attributeValue")));
                    operation_.setIsGlobal(GetterUtil.getInteger(global));
                    operation_.setNodeType(GetterUtil.getInteger(nodeType));
                    operationId = operation_.getRecId();
                    operation_.setFileName(operationId + "");
                    TraceConfigurationsLocalServiceUtil.updateTraceConfigurations(operation_);
                    obj.put("statusCode", 0);
                    obj.put("statusText", "Trace Instance created Successfully");
                }
                else
                {
                    obj.put("statusCode", 9999);
                    obj.put("statusText", "Trace is already added for this Instance");
                }
            }
            catch (RuntimeException re)
            {
                throw re;
            }
            catch (Exception e)
            {
                _log.error("Cannot create the Trace Entity " + e.getMessage());
                obj.put("statusCode", 1);
                obj.put("statusText", "Cannot create the Trace Instance");
            }
        }
        return obj;
    }


    /**
     * Returns the SVN file.
     * 
     * @param req the req
     * @param res the res
     * @return the SVN file
     * @throws Exception the exception
     */
    private JSONObject getSVNFile(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        long recId = ParamUtil.getLong(req, "filePathId");
        long revision = ParamUtil.getLong(req, "revision");
        ConfFilePath record = ConfFilePathLocalServiceUtil.getConfFilePath(recId);
        obj.put("contents", SVNHelper.getInstance().readFile(record, revision));
        return obj;
    }


    /**
     * Deletes the operation.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject deleteOperations(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entityString = req.getParameter("ENTITY");
        Class<?> entity = Class.forName(entityString);
        String[] pKeys = ParamUtil.getParameterValues(req, "deleteItem[]");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
        int deleted = 0;
        int failedDeleted = 0;
        parameterMap.put("pKeys", pKeys);
        if ((pKeys != null) && (pKeys.length != 0))
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                if (methods.containsKey("primaryKey"))
                {
                    String pkey = String.valueOf(pKeys[i]);
                    List<Object> list = ConfFilePathLocalServiceUtil.dynamicQuery(ConfFilePathLocalServiceUtil.dynamicQuery()
                            .add(RestrictionsFactoryUtil.ilike("operationIds", "%," + String.valueOf(pkey) + ",%")));
                    if (list.size() > 0)
                    {
                        failedDeleted++;
                    }
                    else
                    {
                        Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                        getMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                        Method delMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(), methods.get("primaryKey").getReturnType());
                        logger.debug("Deleting " + pKeys[i]);
                        delMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                        deleted++;
                    }
                }
            }
        }
        obj.put("statusCode", "0");
        if (failedDeleted == 0)
        {
            obj.put("statusText", deleted + " Record(s) Deleted");
        }
        else
        {
            obj.put("statusText", deleted + " Record(s) Deleted, " + failedDeleted + " Record(s) are linked can not be delete");
        }
        return obj;
    }


    public JSONObject saveLicenseFile(ActionRequest req) throws Exception
    {
        _log.info(" ---- Start of saveLicenseFile ----");
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        Map<String, Object> parameterMap = new HashMap<String, Object>();
        String licenseFileContents = null, fileName = "Alepo-License.lic", progressfileName = "Progress.txt";
        Map<String, String> respMap = null;
        if (GetterUtil.getString(req.getParameter("licensefile")).equals(""))
        {
            _log.info(" File doesn't have content");
            return obj;
        }
        else
        {
            // write file at localhost
            _log.info("Write license file at localhost");
            licenseFileContents = GetterUtil.getString(req.getParameter("licensefile"));
            String configFolderPath = CMProcessingFactory.getFilePath("licFile");
            _log.info("Creating licence file at " + configFolderPath);
            File f = new File(configFolderPath);
            if (!f.exists())
                f.mkdir();
            File localfile = new File(f, fileName);
            if (localfile.exists())
                localfile.delete();
            localfile.createNewFile();
            _log.info("Writing contents into file");
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(localfile), Charset.defaultCharset()));
            writer.write(licenseFileContents);
            writer.close();
        }
        try
        {
            String[] pKeys = req.getParameterValues("deleteItem");
            if ((pKeys != null) && (pKeys.length > 0))
            {
                for (int i = 0; i < pKeys.length; i++)
                {
                    Long nodeId = GetterUtil.getLong(pKeys[i]);
                    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
                    parameterMap.put(pKeys[i], node);
                }
            }
            if (parameterMap.size() > 0)
            {
                _log.info(" Number of node selected to apply license -----" + parameterMap.size());
                respMap = CMProcessingFactory.getInstance().uploadLicenseFile(parameterMap, licenseFileContents, fileName);
                _log.info("Response Map : " + respMap);
            }
            else
            {
                _log.info("No node selected to apply license.");
                obj.put("statusCode", 9999);
                obj.put("statusText", " Please select node...!");
            }
            if (respMap.get("statusCode").equals("0"))
            {
                obj.put("statusCode", 0);
                obj.put("statusText", respMap.get("statusMsg"));
                _log.info("Uploaded license file successfully...!");
            }
            if (respMap.get("statusCode").equals("1"))
            {
                obj.put("statusCode", 1);
                obj.put("statusText", respMap.get("statusMsg"));
                _log.info("Failure occured while applying license...!");
            }
        }
        catch (Exception e)
        {
            _log.error("Could not upload License file.");
            obj.put("statusCode", 99999);
            obj.put("statusText", "Could not upload License file...!");
        }
        _log.info(" ---- End of saveLicenseFile ----");
        return obj;
    }


    /**
     * Processes the node.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings("rawtypes")
    private JSONObject processNode(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entity = req.getParameter("ENTITY");
        Class<?> entityClass = Class.forName(entity);
        ActionResponseClass actionResponseClass = null;
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        if (cmd.equalsIgnoreCase("processnode") || cmd.equalsIgnoreCase("cloneNode"))
        {
            actionResponseClass = processCreate(req, entityClass);
            // copy configurations to node..., copy operation files...,
            // from cluster...
            ConfNode node = (ConfNode) actionResponseClass.getEntity();
            logger.info("primary key of node added is " + node.getRecId());
            if (actionResponseClass.isSucceeded())
            {
                // cluster operations...
                // operations...
                DynamicQuery query = ConfigurationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("clusterOperation").eq(1))
                        .add(PropertyFactoryUtil.forName("nodeTypeId").eq(node.getNodeType()))
                        .addOrder(PropertyFactoryUtil.forName("configId").asc());
                List configs = ConfigurationsLocalServiceUtil.dynamicQuery(query);
                for (Object c : configs)
                {
                    Configurations config = (Configurations) c;
                    long recId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                    ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(recId);
                    confNode.setNodeId(node.getRecId());
                    confNode.setConfigId(config.getConfigId());
                    confNode.setIsProcessed(0);
                    confNode.setUpdatedDate(new Date());
                    ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                    // CMProcessingFactory.getInstance().applyConfiguration(node,
                    // config);
                }
                // create configuration file configuration for this node...
                if (cmd.equalsIgnoreCase("cloneNode"))
                {
                    ConfNode cloneNode = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("cloneNodeId")));
                    // copy config files...
                    DynamicQuery query3 = ConfFilePathLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("nodeType").eq(cloneNode.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(0));
                    List configfilesnode = ConfFilePathLocalServiceUtil.dynamicQuery(query3);
                    for (Object o : configfilesnode)
                    {
                        long recId = CounterLocalServiceUtil.increment(ConfFilePath.class.getName());
                        ConfFilePath file = (ConfFilePath) o;
                        ConfFilePath confFile = ConfFilePathLocalServiceUtil.createConfFilePath(recId);
                        confFile.setNodeType(node.getRecId());
                        confFile.setOperationIds(file.getOperationIds());
                        confFile.setPath(file.getPath());
                        confFile.setPathName(file.getPathName());
                        confFile.setIsGlobal(file.getIsGlobal());
                        ConfFilePathLocalServiceUtil.addConfFilePath(confFile);
                    }
                    DynamicQuery query4 = ConfOperationsLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("nodeType").eq(cloneNode.getRecId())).add(PropertyFactoryUtil.forName("isGlobal").eq(0));
                    List configOperations = ConfOperationsLocalServiceUtil.dynamicQuery(query4);
                    for (Object o : configOperations)
                    {
                        long recId = CounterLocalServiceUtil.increment(ConfOperations.class.getName());
                        ConfOperations ops = (ConfOperations) o;
                        ConfOperations operations = (ConfOperations) ops.clone();
                        operations.setNodeType(node.getRecId());
                        operations.setRecId(recId);
                        ConfOperationsLocalServiceUtil.addConfOperations(operations);
                    }
                    DynamicQuery lquery = ConfigurationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("clusterOperation").eq(0))
                            .add(PropertyFactoryUtil.forName("nodeTypeId").eq(cloneNode.getRecId()));
                    List cconfigs = ConfigurationsLocalServiceUtil.dynamicQuery(lquery);
                    for (Object c : cconfigs)
                    {
                        Configurations config = (Configurations) c;
                        long recId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                        ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(recId);
                        confNode.setNodeId(node.getRecId());
                        confNode.setConfigId(config.getConfigId());
                        confNode.setIsProcessed(0);
                        confNode.setUpdatedDate(new Date());
                        ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                        // CMProcessingFactory.getInstance().applyConfiguration(node,
                        // config);
                    }
                }
            }
        }
        else if (cmd.equalsIgnoreCase("editnode"))
        {
            actionResponseClass = processUpdate(req, entityClass);
        }
        if (null != actionResponseClass)
        {
            obj.put("statusCode", actionResponseClass.getStatusCode());
            obj.put("statusText", actionResponseClass.getStatusText());
        }
        else
        {
            obj.put("statusCode", 9999999);
            obj.put("statusText", "unkonwm error");
        }
        return obj;
    }


    /**
     * Processes the log.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings("rawtypes")
    private JSONObject processLog(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entity = req.getParameter("ENTITY");
        Class<?> entityClass = Class.forName(entity);
        ActionResponseClass actionResponseClass = null;
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        if (cmd.equalsIgnoreCase("processlog"))
        {
            actionResponseClass = processCreate(req, entityClass);
            // copy configurations to node..., copy operation files...,
            // from cluster...
            LogPath node = (LogPath) actionResponseClass.getEntity();
            logger.info("primary key of node added is " + node.getRecId());
            if (actionResponseClass.isSucceeded())
            {
                // cluster operations...
                // operations...
                DynamicQuery query = ConfigurationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("clusterOperation").eq(1))
                        .add(PropertyFactoryUtil.forName("nodeTypeId").eq(node.getNodeType()))
                        .addOrder(PropertyFactoryUtil.forName("configId").asc());
                List configs = ConfigurationsLocalServiceUtil.dynamicQuery(query);
                for (Object c : configs)
                {
                    Configurations config = (Configurations) c;
                    long recId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                    ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(recId);
                    confNode.setNodeId(node.getRecId());
                    confNode.setConfigId(config.getConfigId());
                    confNode.setIsProcessed(0);
                    confNode.setUpdatedDate(new Date());
                    ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                    // CMProcessingFactory.getInstance().applyConfiguration(node,
                    // config);
                }
                // create configuration file configuration for this node...
            }
        }
        else if (cmd.equalsIgnoreCase("editlog"))
        {
            actionResponseClass = processUpdate(req, entityClass);
        }
        if (null != actionResponseClass)
        {
            obj.put("statusCode", actionResponseClass.getStatusCode());
            obj.put("statusText", actionResponseClass.getStatusText());
        }
        else
        {
            obj.put("statusCode", 9999999);
            obj.put("statusText", "unkonwm error");
        }
        return obj;
    }


    /**
     * Processes the log.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings("rawtypes")
    private JSONObject processfile(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String entity = req.getParameter("ENTITY");
        Class<?> entityClass = Class.forName(entity);
        ActionResponseClass actionResponseClass = null;
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        if (cmd.equalsIgnoreCase("processfile"))
        {
            actionResponseClass = processCreate(req, entityClass);
            // copy configurations to node..., copy operation files...,
            // from cluster...
            ConfFilePath node = (ConfFilePath) actionResponseClass.getEntity();
            logger.info("primary key of node added is " + node.getRecId());
            if (actionResponseClass.isSucceeded())
            {
                // cluster operations...
                // operations...
                DynamicQuery query = ConfigurationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("clusterOperation").eq(1))
                        .add(PropertyFactoryUtil.forName("nodeTypeId").eq(node.getNodeType()))
                        .addOrder(PropertyFactoryUtil.forName("configId").asc());
                List configs = ConfigurationsLocalServiceUtil.dynamicQuery(query);
                for (Object c : configs)
                {
                    Configurations config = (Configurations) c;
                    long recId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                    ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(recId);
                    confNode.setNodeId(node.getRecId());
                    confNode.setConfigId(config.getConfigId());
                    confNode.setIsProcessed(0);
                    confNode.setUpdatedDate(new Date());
                    ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                    // CMProcessingFactory.getInstance().applyConfiguration(node,
                    // config);
                }
                // create configuration file configuration for this node...
            }
        }
        else if (cmd.equalsIgnoreCase("editfile"))
        {
            actionResponseClass = processUpdate(req, entityClass);
        }
        if (null != actionResponseClass)
        {
            obj.put("statusCode", actionResponseClass.getStatusCode());
            obj.put("statusText", actionResponseClass.getStatusText());
        }
        else
        {
            obj.put("statusCode", 9999999);
            obj.put("statusText", "unkonwm error");
        }
        return obj;
    }


    /*
     * Serves the resource.
     * 
     * @see
     * com.alepo.action.GenericAction#serveResource(org.apache.struts.action.ActionMapping
     * , org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
     */
    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        String cmd = ParamUtil.getString(actionRequest, StringPoolExt.CMD);
        if (cmd.equalsIgnoreCase("showlogfolder") || cmd.equalsIgnoreCase("showTracelogs"))
            oldServceResource(actionRequest, actionResponse);
        else
            super.serveResource(actionRequest, actionResponse);
    }


    private void oldServceResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException
    {
        PrintWriter pw = PortalUtil.getHttpServletResponse(actionResponse).getWriter();
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        try
        {
            HttpServletRequest request = PortalUtil.getHttpServletRequest(actionRequest);
            HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
            String cmd = ParamUtil.getString(actionRequest, StringPoolExt.CMD);
            if (cmd.equalsIgnoreCase("showlogfolder"))
            {
                obj = showLogFolder(request, response);
            }
            else if (cmd.equalsIgnoreCase("showTracelogs"))
            {
                obj = showTraceLogs(request, response);
            }
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage(), ex);
        }
        pw.write(obj.toString());
        pw.close();
    }


    /**
     * Shows the log folder.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws CMException the CM exception
     * @throws JSONException the JSON exception
     */
    private JSONObject showLogFolder(HttpServletRequest req, HttpServletResponse actionResponse)
            throws PortalException, SystemException, CMException, JSONException
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
        LogPath path = LogPathLocalServiceUtil.getLogPath(GetterUtil.getLong(req.getParameter("recId")));
        List<String> responseMap = CMProcessingFactory.getInstance().processLogFolder(node, path);
        if (responseMap == null)
            responseMap = new ArrayList<String>();
        String aValues = ParamUtil.getString(req, "search[value]");
        if ((aValues == null || aValues.equals("")) && !ParamUtil.getBoolean(req, "DISPLAY_ALL", true))
        {
            logger.debug("Search Not Required.. Returning");
        }
        else
        {
            List<String> resMapTmp = new ArrayList<String>();
            for (String s : responseMap)
            {
                if (s.contains(aValues))
                {
                    resMapTmp.add(s);
                }
            }
            responseMap = resMapTmp;
        }
        DataTableRequest dataTableRequest = new DataTableRequest(req);
        List<String> sColumns = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getName).collect(Collectors.toList());
        List<String> dataColumnName = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getData).collect(Collectors.toList());
        obj.put("data", getJSONOArray(dataTableRequest, req, sColumns, responseMap, dataColumnName));
        obj.put("recordsTotal", responseMap.size());
        obj.put("recordsFiltered", responseMap.size());
        obj.put("draw", ParamUtil.getInteger(req, "draw"));
        return obj;
    }


    /**
     * Shows the trace logs.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws CMException the CM exception
     * @throws JSONException the JSON exception
     */
    private JSONObject showTraceLogs(HttpServletRequest req, HttpServletResponse res)
            throws PortalException, SystemException, CMException, JSONException
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
        LogPath path = LogPathLocalServiceUtil.getLogPath(GetterUtil.getLong(req.getParameter("recId")));
        long traceInstaceId = GetterUtil.getLong(req.getParameter("traceInstace"));
        String traceLogPath = path.getPath() + "/" + Long.toString(traceInstaceId);
        List<String> responseMap = CMProcessingFactory.getInstance().processTraceLogFolder(node, traceLogPath);
        if (responseMap == null)
            responseMap = new ArrayList<String>();
        String aValues = ParamUtil.getString(req, "sSearch");
        if ((aValues == null || aValues.equals("")) && !ParamUtil.getBoolean(req, "DISPLAY_ALL", true))
        {
            logger.debug("Search Not Required.. Returning");
        }
        else
        {
            List<String> resMapTmp = new ArrayList<String>();
            for (String s : responseMap)
            {
                if (s.contains(aValues))
                {
                    resMapTmp.add(s);
                }
            }
            responseMap = resMapTmp;
        }
        DataTableRequest dataTableRequest = new DataTableRequest(req);
        List<String> sColumns = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getName).collect(Collectors.toList());
        List<String> dataColumnName = dataTableRequest.getColumns().stream().map(DataTableColumnSpecs::getData).collect(Collectors.toList());
        obj.put("data", getJSONOArray(dataTableRequest, req, sColumns, responseMap, dataColumnName));
        obj.put("recordsTotal", responseMap.size());
        obj.put("recordsFiltered", responseMap.size());
        obj.put("draw", ParamUtil.getInteger(req, "draw"));
        return obj;
    }


    /**
     * Returns the JSON array.
     * 
     * @param request_ the request_
     * @param sColumns the s columns
     * @param items the items
     * @return the JSONO array
     * @throws JSONException the JSON exception
     */
    @SuppressWarnings("rawtypes")
    protected JSONArray getJSONOArray(DataTableRequest dataTableRequest, HttpServletRequest request, List<String> sColumns, List items,
            List<String> dataColumnName) throws RuntimeException
    {
        JSONArray array = JSONFactoryUtil.createJSONArray();
        int startIndex = dataTableRequest.getStart();
        logger.debug("startIndex => " + startIndex);
        int amount = dataTableRequest.getLength();
        if (amount < 0)
        {
            amount = items.size();
        }
        if (amount < 0)
        {
            amount = items.size();
        }
        logger.debug("amount => " + amount);
        int endIndex = startIndex + amount;
        logger.debug("endIndex => " + endIndex);
        logger.debug("Resultset Size=" + items.size());
        if (items.size() < endIndex)
        {
            endIndex = items.size();
        }
        if (startIndex > items.size())
        {
            startIndex = 1;
        }
        List<String> subList = items.subList(startIndex, endIndex);
        for (String item : subList)
        {
            JSONObject ja = JSONFactoryUtil.createJSONObject();
            String itemVal[] = item.split(",");
            for (int i = 0; i < sColumns.size(); i++)
            {
                String columnName = sColumns.get(i);
                if (columnName.equals("filename"))
                {
                    ja.put(columnName, itemVal[0]);
                }
                else if (columnName.equals("path"))
                {
                    ja.put(columnName, itemVal[1]);
                }
                else if (columnName.equals("length"))
                {
                    long kbSize = GetterUtil.getLong(itemVal[2]) / 1024;
                    ja.put(columnName, kbSize + "KB");
                }
                else if (columnName.equals("view"))
                {
                    ja.put(columnName, "");
                }
            }
            array.put(ja);
        }
        return array;
    }


    /**
     * Saves the configuration file.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject saveConfigurationFile(ActionRequest req) throws Exception
    {
        StringBuilder auditString = new StringBuilder();
        _log.info("SaveConfigurationFile Action");
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        Map<String, String> respMap = CMProcessingFactory.getInstance().saveConfigurationFile(req);
        String global = GetterUtil.getInteger(req.getParameter("global")) == 1 ? "Cluster" : "Node";
        long confPathId = GetterUtil.getLong(req.getParameter("recId"));
        CMProcessingFactory.getInstance().generateMapAuditTrails(req, "cmconfigurationfile", global + "_" + confPathId, auditString.toString(),
                AuditTrailHelper.UPDATE);
        for (Entry<String, String> entity : respMap.entrySet())
        {
            obj.put(entity.getKey(), entity.getValue());
        }
        _log.debug("saveConfigurationFile response = " + obj);
        return obj;
    }


    /**
     * Executes the operation.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings("rawtypes")
    private JSONObject executeOperation(ActionRequest req) throws Exception
    {
        _log.debug("executeOperation");
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        long nodeId = GetterUtil.getLong(req.getParameter("nodeid"));
        boolean fetchIdFromName = GetterUtil.getBoolean(req.getParameter("fetchIdFromName"));
        boolean synchOps = GetterUtil.getBoolean(req.getParameter("async"));
        String operation = req.getParameter("operationId");
        if (nodeId != 0)
        {
            int operationId = GetterUtil.getInteger(operation);
            ConfOperations confOperation = null;
            ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
            if (operation != null)
            {
                if (!fetchIdFromName)
                {
                    confOperation = ConfOperationsLocalServiceUtil.getConfOperations(operationId);
                }
                else
                {
                    DynamicQuery query = ConfOperationsLocalServiceUtil.dynamicQuery()
                            .add(RestrictionsFactoryUtil.and(
                                    RestrictionsFactoryUtil.or(
                                            RestrictionsFactoryUtil.and(PropertyFactoryUtil.forName("nodeType").eq(node.getNodeType()),
                                                    PropertyFactoryUtil.forName("isGlobal").eq(1)),
                                            RestrictionsFactoryUtil.and(PropertyFactoryUtil.forName("nodeType").eq(node.getRecId()),
                                                    PropertyFactoryUtil.forName("isGlobal").eq(0))),
                                    PropertyFactoryUtil.forName("operationName").eq(operation)));
                    List l = ConfOperationsLocalServiceUtil.dynamicQuery(query);
                    if (l.size() > 0)
                    {
                        confOperation = (ConfOperations) l.get(0);
                    }
                    else
                    {
                        throw new CMException(new Exception("No Operation Present with name " + operation));
                    }
                }
                Map<String, String> respMap = CMProcessingFactory.getInstance().executeOperation(node, confOperation, synchOps);
                for (Entry<String, String> entity : respMap.entrySet())
                {
                    obj.put(entity.getKey(), entity.getValue());
                }
                String auditString = node.toString();
                auditString += " " + confOperation.toString();
                CMProcessingFactory.getInstance().generateMapAuditTrails(req, "cmoperationfile", String.valueOf(operationId), auditString,
                        AuditTrailHelper.UPDATE);
            }
            else
            {
                throw new CMException("Invalid Operation", new Exception("Invalid Operation"));
            }
        }
        else
        {
            throw new CMException("Invalid Node", new Exception("Invalid Node"));
        }
        return obj;
    }


    /**
     * Reads the configuration file path.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject readConfig(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        Map<String, String> logs = null;
        ConfFilePath path = ConfFilePathLocalServiceUtil.getConfFilePath(GetterUtil.getLong(req.getParameter("recId")));
        if (req.getParameter("global").equals("0"))
        {
            ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
            logs = CMProcessingFactory.getInstance().readConfigFile(node, path);
        }
        else
        {
            ConfNodeType node = ConfNodeTypeLocalServiceUtil.getConfNodeType(GetterUtil.getLong(req.getParameter("nodeTypeId")));
            logs = CMProcessingFactory.getInstance().readConfigFile(node, path);
        }
        for (Entry<String, String> entity : logs.entrySet())
        {
            obj.put(entity.getKey(), entity.getValue());
        }
        return obj;
    }


    /**
     * Reads the logs.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    private JSONObject readLogs(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        CMProcessingFactory factory = CMProcessingFactory.getInstance();
        long pageno = 0;
        if (req.getParameter("page") != null)
            pageno = Long.parseLong(req.getParameter("page"));
        ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
        LogPath path = LogPathLocalServiceUtil.getLogPath(GetterUtil.getLong(req.getParameter("recId")));
        String filePath = GetterUtil.getString(req.getParameter("filePath"));
        Map<String, String> logs = factory.readLogs(node, path, filePath, pageno);
        for (Entry<String, String> entity : logs.entrySet())
        {
            obj.put(entity.getKey(), entity.getValue());
        }
        return obj;
    }


    /**
     * Processes the operation.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public JSONObject processOperation(ActionRequest req) throws Exception
    {
        // PortletContext pc = req.getPortletSession().getPortletContext();
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        Map<String, String[]> parameterMap = req.getParameterMap();
        String operationFilePath = CMProcessingFactory.getFilePath("operation");
        String fileName = null;
        String operationName = req.getParameter("operationName");
        String recId = req.getParameter("recId");
        String nodeType = req.getParameter("nodeType");
        String global = req.getParameter("global");
        long operationId = 0;
        try
        {
            DynamicQuery query1 = ConfOperationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("operationName").eq(operationName));
            if (recId != null && !recId.equals("0"))
            {
                long operationIndex = GetterUtil.getLong(recId);
                query1.add(PropertyFactoryUtil.forName("recId").ne(operationIndex));
            }
            query1.add(PropertyFactoryUtil.forName("nodeType").eq(GetterUtil.getLong(nodeType)));
            query1.add(PropertyFactoryUtil.forName("isGlobal").eq(GetterUtil.getInteger(global)));
            List rows = ConfOperationsLocalServiceUtil.dynamicQuery(query1);
            int operation = 0;
            if (rows.size() <= 0)
            {
                ConfOperations operation_ = null;
                if (recId == null || recId.equals("0"))
                {
                    long operationIndex = CounterLocalServiceUtil.increment(ConfOperations.class.getName());
                    operation_ = ConfOperationsLocalServiceUtil.createConfOperations((int) operationIndex);
                    operation = AuditTrailHelper.ADD;
                }
                else
                {
                    operation = AuditTrailHelper.UPDATE;
                    int operationIndex = GetterUtil.getInteger(recId);
                    operation_ = ConfOperationsLocalServiceUtil.getConfOperations(operationIndex);
                }
                operation_.setOperationName(GetterUtil.getString(operationName));
                operation_.setOperationDescription(GetterUtil.getString(req.getParameter("operationDesc")));
                operation_.setNodeType(GetterUtil.getLong(nodeType));
                operation_.setIsGlobal(GetterUtil.getInteger(global));
                operation_.setIsAsync(GetterUtil.getInteger(req.getParameter("isAsync")));
                operationId = operation_.getRecId();
                boolean fileUploaded = false;
                if (!GetterUtil.getString(req.getParameter("dataFile")).equals(""))
                {
                    operation_.setOperationType(GetterUtil.getString(req.getParameter("type")));
                    if (parameterMap.get("type")[0].equalsIgnoreCase("java"))
                        fileName = operationName + ".bsh";
                    else
                        fileName = operationName + ".sh";
                    operation_.setFilePath(operation_.getRecId() + fileName);
                    File f = new File(operationFilePath, operation_.getRecId() + fileName);
                    FileUtils.remoteFileUpload(req, f, "dataFile");
                    // f.setExecutable(true);
                    // f.setWritable(true);
                    fileUploaded = true;
                }
                ConfOperationsLocalServiceUtil.updateConfOperations(operation_);
                if (fileUploaded)
                {
                    long confIndex = CounterLocalServiceUtil.increment(Configurations.class.getName());
                    Configurations _config = ConfigurationsLocalServiceUtil.createConfigurations(confIndex);
                    _config.setConfigurationFile(operation_.getRecId() + fileName);
                    _config.setDateAdded(new Date());
                    _config.setOperationIds("-99");
                    _config.setConfPathId(operationId);
                    String updatingHost = CMProcessingFactory.getInstance().getHostAddress();
                    _config.setUpdatingHost(updatingHost);
                    _config.setConfigType("operation");
                    _config.setUpdatingUser(PortalUtil.getUser(req).getLogin());
                    boolean globalops = GetterUtil.getInteger(req.getParameter("global")) == 1 ? true : false;
                    if (globalops)
                    {
                        _config.setClusterOperation(1);
                        _config.setNodeTypeId(GetterUtil.getLong(req.getParameter("nodeType")));
                    }
                    else
                    {
                        _config.setClusterOperation(0);
                        _config.setNodeTypeId(GetterUtil.getLong(req.getParameter("nodeType")));
                    }
                    ConfigurationsLocalServiceUtil.addConfigurations(_config);
                    boolean globalInt = GetterUtil.getInteger(req.getParameter("global")) == 1 ? true : false;
                    List<ConfNode> nodes = new ArrayList<ConfNode>();
                    if (globalInt)
                    {
                        ConfNodeType type = ConfNodeTypeLocalServiceUtil.getConfNodeType(GetterUtil.getLong(req.getParameter("nodeType")));
                        DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
                        List nodes1 = ConfNodeLocalServiceUtil.dynamicQuery(query);
                        nodes = (List<ConfNode>) nodes1;
                    }
                    else
                    {
                        ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeType")));
                        nodes.add(node);
                    }
                    for (ConfNode node : nodes)
                    {
                        long confNodeId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                        ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(confNodeId);
                        confNode.setNodeId(node.getRecId());
                        confNode.setConfigId(_config.getConfigId());
                        int isProcessed = 0;
                        // if (updatingHost.trim().equals(node.getHost()))
                        // {
                        // isProcessed = 1;
                        // }
                        confNode.setIsProcessed(isProcessed);
                        confNode.setUpdatedDate(new Date());
                        ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                        CMProcessingFactory.getInstance().applyConfiguration(node, _config);
                    }
                }
                obj.put("statusCode", 0);
                obj.put("statusText", "Operation created Successfully");
            }
            else
            {
                obj.put("statusCode", 9999);
                obj.put("statusText", "Duplicate Operation Name.");
            }
        }
        catch (RuntimeException re)
        {
            throw re;
        }
        catch (Exception e)
        {
            _log.error("Cannot create the operation " + e.getMessage());
            obj.put("statusCode", 1);
            obj.put("statusText", "Cannot create the Operation");
        }
        return obj;
    }


    /**
     * Imports the licence key.
     * 
     * @param req the req
     * @param res the res
     * @return the JSON object
     * @throws Exception the exception
     */
    public JSONObject importLicenceKey(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        Map<String, Object> inputMap = new HashMap<String, Object>();
        boolean statusCode = false;
        if (!GetterUtil.getString(req.getParameter("dataFile")).equals(""))
        {
            try
            {
                inputMap.put("NODEID", GetterUtil.getString(String.valueOf(req.getParameter("nodeType"))));
                _log.debug("NODEID is " + req.getParameter("nodeType"));
                statusCode = CMProcessingFactory.getInstance().importLincenceKey(inputMap, GetterUtil.getString(req.getParameter("dataFile")));
                _log.debug("Return status  code from import licence is :" + statusCode);
            }
            catch (Exception e)
            {
                statusCode = false;
                _log.error("Exception : " + e.getMessage());
                throw new CMException(e);
            }
        }
        if (statusCode)
        {
            CMProcessingFactory.getInstance().generateMapAuditTrails(req, "licenceFile", GetterUtil.getString(req.getParameter("nodeType")),
                    inputMap.toString(), AuditTrailHelper.ADD);
            obj.put("statusCode", 0);
            obj.put("statusText", "License key imported Successfully...!");
        }
        else
        {
            obj.put("statusCode", 99999);
            obj.put("statusText", "Could not import License key...!");
        }
        return obj;
    }
}
