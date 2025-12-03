/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.factory;

import com.alepo.jmx.beans.AlepoConfigurationMBean;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.config.management.exception.CMBeanException;
import com.alepo.se.config.management.exception.CMException;
import com.alepo.se.config.management.helpers.SVNHelper;
import com.alepo.se.config.management.intf.CMConstants;
import com.alepo.se.config.management.model.ConfFilePath;
import com.alepo.se.config.management.model.ConfNode;
import com.alepo.se.config.management.model.ConfNodeType;
import com.alepo.se.config.management.model.ConfOperations;
import com.alepo.se.config.management.model.ConfigurationNodes;
import com.alepo.se.config.management.model.Configurations;
import com.alepo.se.config.management.model.DSCNotification;
import com.alepo.se.config.management.model.LogPath;
import com.alepo.se.config.management.service.ConfFilePathLocalServiceUtil;
import com.alepo.se.config.management.service.ConfNodeLocalServiceUtil;
import com.alepo.se.config.management.service.ConfNodeTypeLocalServiceUtil;
import com.alepo.se.config.management.service.ConfOperationsLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationNodesLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationsLocalServiceUtil;
import com.alepo.se.config.management.service.DSCNotificationLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.management.JMX;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.management.remote.JMXConnector;
import javax.management.remote.JMXConnectorFactory;
import javax.management.remote.JMXServiceURL;
import javax.portlet.ActionRequest;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;


/**
 * The class CMProcessingFactory acts as a factory for creating CM processing objects.
 * 
 */
public final class CMProcessingFactory
{

    /** The factory. */
    private static CMProcessingFactory factory = new CMProcessingFactory();
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(CMProcessingFactory.class);
    /** The connection map. */
    private Map<String, MBeanServerConnection> connectionMap = new HashMap<String, MBeanServerConnection>();
    /** The file paths. */
    private static String filePaths = System.getProperty("catalina.base") + File.separator + "temp" + File.separator + "configmanagement";


    /**
     * Instantiates a new CM processing factory.
     */
    private CMProcessingFactory()
    {
    }


    /**
     * Returns the single instance of CM processing factory.
     *
     * @return single instance of CMProcessingFactory
     */
    public static CMProcessingFactory getInstance()
    {
        return factory;
    }


    /**
     * Returns the JMX connection.
     *
     * @param connectUrl the connect url
     * @param clean the clean
     * @return the JMX connection
     * @throws Exception the exception
     */
    private MBeanServerConnection getJMXConnection(String connectUrl, boolean clean) throws Exception
    {
        if (!connectionMap.containsKey(connectUrl) || clean)
        {
            JMXServiceURL url = new JMXServiceURL(connectUrl);
            Map<String, Object> arg = new HashMap<>();
            String timeout = "100";
            // arg.put("jmx.remote.credentials", new String[]{"admin","password123"});//
            // TODO: make credentials configurable
            arg.put("jmx.remote.credentials", getJMXAgentCredentials());
            JMXConnector jmxc = JMXConnectorFactory.connect(url, arg);
            MBeanServerConnection mbsc = jmxc.getMBeanServerConnection();
            connectionMap.put(connectUrl, mbsc);
        }
        return connectionMap.get(connectUrl);
    }


    /**
     * Return JMX Agent credentinal from file in enviroment variable
     * 
     */
    private String[] getJMXAgentCredentials() throws CMException
    {
        BufferedReader br = null;
        FileReader fileReader = null;
        try
        {
            String path = System.getProperty("com.sun.management.jmxremote.password.file");
            String[] credentailArray;
            _log.info("JMX remote credential file path " + path);
            fileReader = new FileReader(path);
            br = new BufferedReader(fileReader);
            String line;
            line = br.readLine();
            _log.info("Reading JMX remote credential file " + line);
            if (!line.isEmpty() && line.split(" ").length == 2)
            {
                credentailArray = line.split(" ");
                credentailArray[1] = new String(Base64.getDecoder().decode(credentailArray[1]));
                return credentailArray;
            }
            else
            {
                // throw new ("No Credential prensent in file "+path);
                throw new CMException(new Exception("No Credential prensent in file" + path));
            }
        }
        catch (IOException e)
        {
            throw new CMException(e);
        }
        finally
        {
            try
            {
                if (br != null)
                {
                    br.close();
                }
                if (fileReader != null)
                {
                    fileReader.close();
                }
            }
            catch (IOException e)
            {
                throw new CMException(e);
            }
        }
    }


    /**
     * Returns the configuration bean.
     *
     * @param node the node
     * @return the configuration bean
     * @throws CMException the CM exception
     */
    protected AlepoConfigurationMBean getConfigurationBean(ConfNode node) throws CMException
    {
        try
        {
            _log.info("Trying to get connection for " + node.getJmxUri());
            MBeanServerConnection mbsc = null;
            try
            {
                mbsc = getJMXConnection(node.getJmxUri(), false);
                ObjectName listenerName = new ObjectName("ConfigurationManagementAgent:name=AlepoConfigurationManagement");
                if (mbsc.isInstanceOf(listenerName, AlepoConfigurationMBean.class.getName()))
                {
                    return JMX.newMBeanProxy(mbsc, listenerName, AlepoConfigurationMBean.class, true);
                }
            }
            catch (Exception e)
            {
                mbsc = getJMXConnection(node.getJmxUri(), true);
                ObjectName listenerName = new ObjectName("ConfigurationManagementAgent:name=AlepoConfigurationManagement");
                if (mbsc.isInstanceOf(listenerName, AlepoConfigurationMBean.class.getName()))
                {
                    return JMX.newMBeanProxy(mbsc, listenerName, AlepoConfigurationMBean.class, true);
                }
            }
        }
        catch (Exception e)
        {
            _log.info("Exception in getting configuration bean for " + node.getJmxUri());
            _log.error(e);
            throw new CMBeanException(e.getMessage(), e);
        }
        throw new CMBeanException("Failed to connect to JMXServer", new Exception("Failed to connect to JMXServer"));
    }


    /**
     * Reads the logs.
     *
     * @param node the node
     * @param path the path
     * @param filePath the file path
     * @param pageno the pageno
     * @return the map
     * @throws CMException the CM exception
     */
    public Map<String, String> readLogs(ConfNode node, LogPath path, String filePath, long pageno) throws CMException
    {
        Map<String, String> responseMap = new HashMap<String, String>();
        AlepoConfigurationMBean bean = getConfigurationBean(node);
        String logpath = path.getPath();
        if (!logpath.endsWith("/"))
        {
            logpath = logpath + "/";
        }
        logpath = logpath + filePath;
        try
        {
            Map<String, String> reqMap = new HashMap<String, String>();
            reqMap.put("filePath", logpath);
            reqMap.put("startIndex", String.valueOf(pageno));
            reqMap.put("chunkSize", String.valueOf(CMConstants.BYTES_PER_PAGE));
            Map<String, String> beanMap = bean.readTailLogs(reqMap);
            if (beanMap != null)
            {
                responseMap.put("contents", beanMap.get("contents"));
                responseMap.put("currentPosition", beanMap.get("currentPosition"));
                responseMap.put("endOfFile", beanMap.get("endOfFile"));
                responseMap.put("statusCode", "1");
                responseMap.put("statusMessage", "Read Success");
            }
            else
            {
                responseMap.put("statusCode", "0");
                responseMap.put("statusMessage", "File Not Found!!!");
            }
        }
        catch (Exception e)
        {
            _log.error(e);
            responseMap.put("statusCode", "0");
            responseMap.put("statusMessage", e.getMessage());
        }
        return responseMap;
    }


    /**
     * Reads the configuration file.
     *
     * @param node the node
     * @param path the path
     * @return the map
     * @throws CMException the CM exception
     */
    public Map<String, String> readConfigFile(ConfNode node, ConfFilePath path) throws CMException
    {
        Map<String, String> responseMap = new HashMap<String, String>();
        String contents = "";
        try
        {
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            contents = bean.readLogs(path.getPath());
            if (contents != null)
            {
                responseMap.put("contents", contents);
                responseMap.put("nodeInfo", node.getHost());
                responseMap.put("statusCode", "1");
                responseMap.put("statusMessage", "Read Success");
            }
            else
            {
                responseMap.put("statusCode", "0");
                responseMap.put("statusMessage", "File Not Found!!!");
            }
        }
        catch (Exception e)
        {
            if (e instanceof FileNotFoundException)
            {
                responseMap.put("statusCode", "2");
                responseMap.put("statusMessage", "File Not Found!!!");
            }
            else if (e instanceof CMBeanException)
            {
                responseMap.put("statusCode", "0");
                responseMap.put("statusMessage", "JMXAGENT is not running on " + node.getHost());
            }
            else
            {
                responseMap.put("statusCode", "0");
                responseMap.put("statusMessage", "Failed to read configuration file, Please check server logs.");
            }
            _log.error(e);
        }
        return responseMap;
    }


    /**
     * Reads the configuration file.
     *
     * @param nodeType the node type
     * @param path the path
     * @return the map
     * @throws CMException the CM exception
     */
    public Map<String, String> readConfigFile(ConfNodeType nodeType, ConfFilePath path) throws CMException
    {
        try
        {
            Map<String, String> responseMap = new HashMap<String, String>();
            DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(path.getNodeType()));
            List<Object> nodes = ConfNodeLocalServiceUtil.dynamicQuery(query);
            if (nodes.size() > 0)
            {
                ConfNode node = null;
                AlepoConfigurationMBean bean = null;
                for (Object nObj : nodes)
                {
                    try
                    {
                        node = (ConfNode) nObj;
                        bean = getConfigurationBean(node);
                    }
                    catch (Throwable e)
                    {
                        _log.info(e.getMessage());
                    }
                    if (bean != null)
                        break;
                }
                if (bean != null)
                {
                    // change logic here...
                    String contents = "";
                    try
                    {
                        contents = bean.readLogs(path.getPath());
                        if (contents != null)
                        {
                            responseMap.put("contents", contents);
                            responseMap.put("nodeInfo", node.getHost());
                            responseMap.put("statusCode", "1");
                            responseMap.put("statusMessage", "Read Success");
                        }
                        else
                        {
                            responseMap.put("statusCode", "0");
                            responseMap.put("statusMessage", "File Not Found!!!");
                        }
                    }
                    catch (Exception e)
                    {
                        if (e instanceof FileNotFoundException)
                        {
                            responseMap.put("statusCode", "2");
                            responseMap.put("statusMessage", "File Not Found!!!");
                        }
                        else if (e instanceof CMBeanException)
                        {
                            responseMap.put("statusCode", "0");
                            responseMap.put("statusMessage", "JMXAGENT is not running on " + node.getHost());
                        }
                        else
                        {
                            responseMap.put("statusCode", "0");
                            responseMap.put("statusMessage", "Failed to read configuration file, Please check server logs.");
                        }
                        _log.error(e);
                    }
                }
                else
                {
                    responseMap.put("statusCode", "0");
                    responseMap.put("statusMessage", "JMXAGENT's are not running on Cluster " + nodeType.getTypeName());
                }
            }
            else
            {
                responseMap.put("statusCode", "0");
                responseMap.put("statusMessage", "No Node present for this node type.");
            }
            return responseMap;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new CMException(e);
        }
    }


    public Map<String, String> uploadLicenseFile(Map<String, Object> map, String licenseFileContents, String fileName) throws Exception
    {
        _log.info("-- Start of uploadLicenseFile ---");
        String filePath = null;
        Set<String> keys = map.keySet();
        Map<String, String> respMap = null;
        HashMap<String, String> newMap = new HashMap<String, String>();
        HashMap<String, String> allHost = new HashMap<String, String>();
        HashMap<String, String> unprocessNodes = new HashMap<String, String>();
        String progressfileName = "LicenseStatus.txt";
        String filePathForProgress = System.getProperty("catalina.base") + File.separator + "logs" + File.separator;
        File progressFile = new File(filePathForProgress);
        File file = new File(progressFile, progressfileName);
        if (file.exists())
        {
            _log.info("LicenseStatus file is already exist.Deleting old and creating new.");
            file.delete();
            file.createNewFile();
        }
        BufferedWriter writer1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charset.defaultCharset()));
        StringBuilder sb = new StringBuilder();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (String recId : keys)
        {
            Long nodeId = GetterUtil.getLong((String) recId);
            _log.info("Printing nodeid : " + nodeId);
            ConfNode node = ConfNodeLocalServiceUtil.getConfNode((long) nodeId);
            _log.info("Node detail :: " + node);
            filePath = fileName;
            _log.info("File path : " + filePath + "File contents :" + licenseFileContents);
            respMap = this.applyLicense(node, filePath, licenseFileContents);
            if (respMap.get("statusCode").contains("1"))
            {
                _log.info("Need to exist because of failure occured");
                newMap.put(node.getHostAddress(), respMap.get("statusMsg"));
                newMap.put("statusCode", respMap.get("statusCode"));
                for (Map.Entry<String, String> entry : newMap.entrySet())
                {
                    if (!entry.getKey().equals("statusCode"))
                    {
                        sb1.append(entry.getValue() + "\r\n");
                        _log.info("Output of failure node  : " + sb1.toString());
                    }
                }
                writer1.write(sb1.toString());
                /*
                 * Get unprocessed node due to failure exist
                 */
                for (String recId1 : keys)
                {
                    Long nodeId1 = GetterUtil.getLong((String) recId1);
                    ConfNode node1 = ConfNodeLocalServiceUtil.getConfNode((long) nodeId1);
                    String hostAddress = node1.getHostAddress();
                    allHost.put(hostAddress, "Node for applying license");
                    _log.info("Nodes for applying license : " + allHost);
                }
                Set<String> hostAddress = allHost.keySet();
                for (String temp : hostAddress)
                {
                    if (!newMap.containsKey(temp))
                    {
                        unprocessNodes.put(temp, "License is not applied yet for " + temp);
                        _log.info("Unprocess node/nodes : " + unprocessNodes);
                    }
                    else
                    {
                        _log.info("License is applied may be success/failure");
                    }
                }
                _log.info("All unprocess node/nodes :" + unprocessNodes);
                for (Map.Entry<String, String> entry2 : unprocessNodes.entrySet())
                {
                    sb2.append(entry2.getValue() + "\r\n");
                    _log.info("Output of unprocess node : " + sb2.toString());
                }
                writer1.write(sb2.toString());
                writer1.close();
                return respMap;
            }
            else
            {
                newMap.put(node.getHostAddress(), respMap.get("statusMsg"));
                newMap.put("statusCode", respMap.get("statusCode"));
                for (Map.Entry<String, String> entry1 : newMap.entrySet())
                {
                    if (!entry1.getKey().equals("statusCode"))
                    {
                        sb.append(entry1.getValue() + "\r\n");
                        _log.info("Output of success node : " + sb.toString());
                    }
                }
            }
        }
        writer1.write(sb.toString());
        _log.info("Printing newMap " + newMap.keySet());
        writer1.close();
        _log.info("-- End of uploadLicenseFile ---");
        return respMap;
    }


    public Map<String, String> applyLicense(ConfNode node, String filePath, String licenseFileContents) throws Exception
    {
        _log.info("-- Start of applyLicense in CMProcessing ---");
        String operation = "uploadLicenseFile";
        boolean synchOps = false;
        boolean updated = true;
        ConfOperations confOperation = null;
        Map<String, String> respMap = null;
        if (node != null)
        {
            String hostAddress = node.getHostAddress();
            DynamicQuery query = ConfOperationsLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil
                    .and(PropertyFactoryUtil.forName("nodeType").eq(node.getNodeType()), PropertyFactoryUtil.forName("operationName").eq(operation)));
            List<Object> l = ConfOperationsLocalServiceUtil.dynamicQuery(query);
            if (l.size() > 0)
            {
                _log.info("Printing confoperation list :  " + l);
                confOperation = (ConfOperations) l.get(0);
                _log.info("Confoperation : " + confOperation.toString());
            }
            else
            {
                _log.error("No operation Present with name " + operation);
                throw new CMException(new Exception("No operation present with name " + operation));
            }
            try
            {
                AlepoConfigurationMBean bean = getConfigurationBean(node);
                updated = bean.uploadLicenseFile(filePath, licenseFileContents);
                if (updated)
                {
                    _log.info("Executing operation ");
                    respMap = executeOperation(node, confOperation, synchOps);
                    if (respMap.get("statusCode").contains("1"))
                    {
                        _log.info("Statuscode 1 is for error");
                        respMap.put("statusMsg", "Failed to apply license on Node : " + hostAddress + "\n");
                        return respMap;
                    }
                    else
                    {
                        respMap.put("statusMsg", "License applied successfully on Node : " + hostAddress + "\n");
                    }
                }
            }
            catch (Exception ex)
            {
                _log.error("Error in processing..");
                _log.error(ex.getMessage());
                return respMap;
            }
        }
        _log.info("-- End of applyLicense ---");
        return respMap;
    }


    /**
     * Executes the operation.
     *
     * @param node the node
     * @param confOperation the conf operation
     * @param synchOps the synch ops
     * @return the map
     * @throws Exception the exception
     */
    public Map<String, String> executeOperation(ConfNode node, ConfOperations confOperation, boolean synchOps) throws Exception
    {
        ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType());
        AlepoConfigurationMBean bean = getConfigurationBean(node);
        Map<String, Object> requestMap = populateRequestMap(node, nodeType, confOperation, null, null);
        requestMap.put("async", "" + synchOps);
        return bean.executeCommand(requestMap);
    }


    /**
     * Populates the request map.
     *
     * @param node the node
     * @param nodeType the node type
     * @param confOperation the conf operation
     * @param confFilePath the conf file path
     * @param configuration the configuration
     * @return the map
     * @throws Exception the exception
     */
    private Map<String, Object> populateRequestMap(ConfNode node, ConfNodeType nodeType, ConfOperations confOperation, ConfFilePath confFilePath,
            Configurations configuration) throws Exception
    {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        if (node != null)
        {
            Map<String, Method> methods = UIHelper.getGetterMethodsFromObject(node);
            for (Map.Entry<String, Method> entry : methods.entrySet())
            {
                if (!entry.getKey().equals("EXPANDOBRIDGE"))
                {
                    Method m = methods.get(entry.getKey());
                    String resp = m.invoke(node).toString();
                    resultMap.put("NODE_" + entry.getValue(), resp);
                }
            }
        }
        if (nodeType != null)
        {
            Map<String, Method> methods = UIHelper.getGetterMethodsFromObject(nodeType);
            for (Map.Entry<String, Method> entry : methods.entrySet())
            {
                if (!entry.getKey().equals("EXPANDOBRIDGE"))
                {
                    Method m = methods.get(entry.getKey());
                    String resp = m.invoke(nodeType).toString();
                    resultMap.put("NODE_" + entry.getValue(), resp);
                }
            }
        }
        if (confOperation != null)
        {
            Map<String, Method> methods = UIHelper.getGetterMethodsFromObject(confOperation);
            for (Entry<String, Method> method : methods.entrySet())
            {
                if (!method.getKey().equals("EXPANDOBRIDGE"))
                {
                    Method m = method.getValue();
                    String resp = m.invoke(confOperation).toString();
                    resultMap.put("OPERATION_" + method.getKey(), resp);
                }
            }
        }
        if (confFilePath != null)
        {
            Map<String, Method> methods = UIHelper.getGetterMethodsFromObject(confFilePath);
            for (Entry<String, Method> method : methods.entrySet())
            {
                if (!method.getKey().equals("EXPANDOBRIDGE"))
                {
                    Method m = method.getValue();
                    String resp = m.invoke(confFilePath).toString();
                    resultMap.put("FILEPATH_" + method.getKey(), resp);
                }
            }
        }
        if (configuration != null)
        {
            Map<String, Method> methods = UIHelper.getGetterMethodsFromObject(configuration);
            for (Entry<String, Method> method : methods.entrySet())
            {
                if (!method.getKey().equals("EXPANDOBRIDGE"))
                {
                    Method m = method.getValue();
                    String resp = m.invoke(configuration).toString();
                    resultMap.put("CONFIGURATION_" + method.getKey(), resp);
                }
            }
        }
        return resultMap;
    }


    /**
     * Saves the file to SVN before creating configuration.
     *
     * @param req the req
     * @param res the res
     * @return the map
     * @throws Exception the exception
     */
    public Map<String, String> saveConfigurationFile(ActionRequest req) throws Exception
    {
        Map<String, String> resultMap = new HashMap<String, String>();
        String configFolderPath = CMProcessingFactory.getFilePath("config");;
        if (configFolderPath != null)
        {
            _log.debug("Configuration Folder == " + configFolderPath);
            String configFileContents = GetterUtil.getString(req.getParameter("configFile"));
            String comments = GetterUtil.getString(req.getParameter("comments"));
            File f = new File(configFolderPath);
            if (!f.exists())
            {
                boolean flag = f.mkdir();
                if (!flag)
                {
                    _log.debug("Failed to create File");
                }
            }
            boolean global = GetterUtil.getInteger(req.getParameter("global")) == 1 ? true : false;
            long confPathId = GetterUtil.getLong(req.getParameter("recId"));
            ConfFilePath confFile = ConfFilePathLocalServiceUtil.getConfFilePath(confPathId);
            SVNHelper svnHelper = SVNHelper.getInstance();
            long svnVersion = svnHelper.updateSVN(configFileContents, comments, confFile, global);
            long confId = CounterLocalServiceUtil.increment(Configurations.class.getName());
            Configurations conf = ConfigurationsLocalServiceUtil.createConfigurations(confId);
            conf.setOperationIds(confFile.getOperationIds().substring(1, confFile.getOperationIds().length()));
            conf.setConfPathId(confFile.getRecId());
            conf.setDateAdded(new Date());
            conf.setConfigType("configuration");
            conf.setUpdatingHost(getHostAddress());
            File f1 = new File(confFile.getPath());
            File localfile = new File(f, confFile.getPrimaryKey() + "_" + f1.getName());
            if (localfile.exists())
            {
                boolean flag = localfile.delete();
                if (!flag)
                {
                    _log.debug("Failed to delete File");
                }
            }
            boolean createFileFlag = localfile.createNewFile();
            if (!createFileFlag)
            {
                _log.debug("Failed to create File");
            }
            Writer w = new OutputStreamWriter(new FileOutputStream(localfile), Charset.defaultCharset());
            PrintWriter writer = new PrintWriter(w);
            writer.write(configFileContents);
            writer.close();
            conf.setConfigurationFile(localfile.getName());
            conf.setUpdatingUser(PortalUtil.getUser(req).getLogin());
            if (global)
            {
                conf.setClusterOperation(1);
                conf.setNodeTypeId(GetterUtil.getLong(req.getParameter("nodeTypeId")));
            }
            else
            {
                conf.setClusterOperation(0);
                conf.setNodeTypeId(GetterUtil.getLong(req.getParameter("nodeId")));
            }
            ConfigurationsLocalServiceUtil.addConfigurations(conf);
            List<ConfNode> nodes = new ArrayList<ConfNode>();
            if (global)
            {
                ConfNodeType type = ConfNodeTypeLocalServiceUtil.getConfNodeType(GetterUtil.getLong(req.getParameter("nodeTypeId")));
                DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
                List nodes1 = ConfNodeLocalServiceUtil.dynamicQuery(query);
                nodes = (List<ConfNode>) nodes1;
            }
            else
            {
                ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
                nodes.add(node);
            }
            for (ConfNode node : nodes)
            {
                long confNodeId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
                ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(confNodeId);
                confNode.setNodeId(node.getRecId());
                confNode.setConfigId(conf.getConfigId());
                confNode.setIsProcessed(0);
                confNode.setSvnVersion(svnVersion);
                confNode.setUpdatedDate(new Date());
                ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
                applyConfiguration(node, conf);
            }
            resultMap.put("statusCode", "0");
            resultMap.put("statusText", "Configuration Queued Successfully.");
        }
        else
        {
            throw new CMException(new Exception("Configuration folder path don't have proper permissions"));
        }
        return resultMap;
    }


    /**
     * Returns the host address.
     *
     * @return the host address
     */
    public String getHostAddress()
    {
        Enumeration<NetworkInterface> nicList;
        NetworkInterface nic;
        Enumeration<InetAddress> nicAddrList;
        InetAddress nicAddr;
        try
        {
            nicList = NetworkInterface.getNetworkInterfaces();
            while (nicList.hasMoreElements())
            {
                nic = nicList.nextElement();
                if (!nic.isLoopback() && nic.isUp())
                {
                    nicAddrList = nic.getInetAddresses();
                    while (nicAddrList.hasMoreElements())
                    {
                        nicAddr = nicAddrList.nextElement();
                        try
                        {
                            Inet4Address nicAddrIPv4 = (Inet4Address) nicAddr;
                            return nicAddr.getHostAddress();
                        }
                        catch (Exception e)
                        {
                        }
                    }
                }
            }
        }
        catch (SocketException e1)
        {
            _log.error("SocketException handled in Networking.getIPAddress!.");
        }
        return "";
    }


    /**
     * Applies the configuration.
     *
     * @param node the node
     * @param conf the conf
     * @return true, if successful
     * @throws CMException the CM exception
     */
    public boolean applyConfiguration(ConfNode node, Configurations conf) throws CMException
    {
        boolean updated = true;
        try
        {
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            String contents = null;
            if (conf.getOperationIds().contains("-99"))
            {
                contents = getFileStream(conf.getConfigurationFile(), conf.getConfigType());
            }
            Map<String, Object> requestMap = null;
            if (conf.getConfigType().equals("operation"))
            {
                ConfOperations confFile = ConfOperationsLocalServiceUtil.getConfOperations((int) conf.getConfPathId());
                requestMap = populateRequestMap(node, null, confFile, null, conf);
            }
            else
            {
                // create configuration Map....
                ConfFilePath confFile = ConfFilePathLocalServiceUtil.getConfFilePath(conf.getConfPathId());
                requestMap = populateRequestMap(node, null, null, confFile, conf);
            }
            // get opereations...
            String v[] = conf.getOperationIds().split(",");
            DynamicQuery query = ConfOperationsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("recId").in(convertOperationArray(v)));
            List l = ConfOperationsLocalServiceUtil.dynamicQuery(query);
            List<ConfOperations> operations = (List<ConfOperations>) l;
            for (ConfOperations operation : operations)
            {
                requestMap.put("OPERATIONS_" + operation.getRecId(), populateRequestMap(null, null, operation, null, null));
            }
            bean.queueConfiguration(requestMap, contents);
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            // update failure status here...
            return false;
        }
        return updated;
    }


    /**
     * Returns the file path.
     *
     * @param type the type
     * @return the file path
     */
    public static String getFilePath(String type)
    {
        if (type.equals("operation"))
        {
            File path = new File(filePaths + File.separator + "operationFiles");
            if (!path.exists())
            {
                boolean flag = path.mkdirs();
                if (!flag)
                {
                    _log.debug("Failed to create File");
                }
            }
            return path.getAbsolutePath();
        }
        else
        {
            File path = new File(filePaths + File.separator + "configurationFiles");
            if (!path.exists())
            {
                boolean flag = path.mkdirs();
                if (!flag)
                {
                    _log.debug("Failed to create File");
                }
            }
            return path.getAbsolutePath();
        }
    }


    /**
     * Returns the file stream.
     *
     * @param filePath the file path
     * @param type the type
     * @return the file stream
     * @throws Exception the exception
     */
    private String getFileStream(String filePath, String type) throws Exception
    {
        String configFolderPath = null;
        configFolderPath = getFilePath(type);
        File f = new File(configFolderPath, filePath);
        if (f.exists())
        {
            try
            {
                Runtime.getRuntime().exec("dos2unix " + f.getAbsolutePath()).destroy();
            }
            catch (Exception ex)
            {
                _log.error("error in converting dos2unix");
            }
            BufferedReader reader = null;
            try
            {
                StringBuilder contents = new StringBuilder();
                reader = new BufferedReader(new InputStreamReader(new FileInputStream(f), Charset.defaultCharset()));
                String c = null;
                while ((c = reader.readLine()) != null)
                {
                    contents.append(c);
                    contents.append("\n");
                }
                return contents.toString();
            }
            catch (Exception e)
            {
                throw new CMException(e);
            }
            finally
            {
                if (reader != null)
                    reader.close();
            }
        }
        else
        {
            throw new CMException("Configuration is not updated through this node", new Exception("Configuration is not updated through this node"));
        }
    }


    /**
     * Converts the operation array.
     *
     * @param sarray the sarray
     * @return the integer[]
     * @throws Exception the exception
     */
    public Long[] convertOperationArray(String[] sarray) throws Exception
    {
        if (sarray != null)
        {
            Long intarray[] = new Long[sarray.length];
            for (int i = 0; i < sarray.length; i++)
            {
                intarray[i] = Long.parseLong(sarray[i]);
            }
            return intarray;
        }
        return new Long[0];
    }


    /**
     * Returns the application version.
     *
     * @param serverType the server type
     * @param installPath the install path
     * @param node the node
     * @return the application version
     */
    public Map<String, Object> getApplicationVersion(String serverType, String installPath, ConfNode node)
    {
        Map<String, String> inputMap = new HashMap<String, String>();
        Map<String, Object> outMap = new HashMap<String, Object>();
        Map<String, Object> finalMap = new HashMap<String, Object>();
        Map<String, Object> rootMap = new HashMap<String, Object>();
        inputMap.put("NODETYPE_INSTALLATIONPATH", installPath);
        inputMap.put("NODE_SERVERTYPE", serverType);
        _log.debug("Install Path = " + installPath);
        _log.debug("Server Type = " + serverType);
        try
        {
            AlepoConfigurationMBean conf = getConfigurationBean(node);
            outMap = conf.getApplicationVersion(inputMap);
            _log.debug("outMap = " + outMap);
            if (outMap != null && outMap.size() > 0)
            {
                if (outMap.containsKey("ERROR"))
                {
                    finalMap.put("ERROR", outMap.get("ERROR"));
                    finalMap.put("ROOT", rootMap);
                    finalMap.put("SUBMODULES", outMap);
                    return finalMap;
                }
                else
                {
                    for (int i = 1; i <= outMap.size(); i++)
                    {
                        Map<String, Object> result = (Map<String, Object>) outMap.get("" + i);
                        _log.debug("Module Names = " + result);
                        if (String.valueOf(result.get("module.name")).trim().equalsIgnoreCase("ROOT")
                                || String.valueOf(result.get("module.name")).trim().equalsIgnoreCase("RBS")
                                || String.valueOf(result.get("module.name")).trim().equalsIgnoreCase("ALEPOWSRC"))
                        {
                            rootMap.put("module.name", (String.valueOf(result.get("module.name"))));
                            rootMap.put("module.label", (String.valueOf(result.get("module.label"))));
                            rootMap.put("module.revision", (String.valueOf(result.get("module.revision"))));
                            rootMap.put("module.branch", (String.valueOf(result.get("module.branch"))));
                            rootMap.put("build.date", (String.valueOf(result.get("build.date"))));
                        }
                    }
                }
            }
        }
        catch (CMException e)
        {
            _log.error(e);
        }
        finalMap.put("ROOT", rootMap);
        finalMap.put("SUBMODULES", outMap);
        return finalMap;
    }


    /**
     * Returns the license information.
     *
     * @param nodeId the node id
     * @return the lincence info
     */
    public String getLincenceInfo(long nodeId)
    {
        try
        {
            ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
            ConfNodeType type = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType());
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            Map<String, Object> requestMap = populateRequestMap(node, type, null, null, null);
            return bean.viewLicenseInfo(requestMap);
        }
        catch (Exception e)
        {
            _log.error(e);
            return e.toString();
        }
    }


    /**
     * Imports the license key.
     *
     * @param map the map
     * @param file the file
     * @return true, if successful
     */
    public boolean importLincenceKey(Map<String, Object> map, String file)
    {
        try
        {
            long nodeId = GetterUtil.getLong(String.valueOf(map.get("NODEID")));
            ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
            ConfNodeType type = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType());
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            Map<String, Object> requestMap = populateRequestMap(node, type, null, null, null);
            return bean.importLincense(requestMap, file);
        }
        catch (Exception e)
        {
            _log.error(e);
            return false;
        }
    }


    /**
     * Checks whether the configuration is updated.
     *
     * @param node the node
     * @param conf the conf
     * @return true, if is configuration updated
     */
    public boolean isConfigurationUpdated(ConfNode node, Configurations conf)
    {
        try
        {
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            if (bean.isConfigurationUpdated(conf.getConfigId()))
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            // update failure status here...
            return false;
        }
    }


    /**
     * Processes the log folder.
     *
     * @param node the node
     * @param path the path
     * @return the list
     * @throws CMException the CM exception
     */
    public List<String> processLogFolder(ConfNode node, LogPath path) throws CMException
    {
        try
        {
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            return bean.getFileList(path.getPath());
        }
        catch (Exception ex)
        {
            throw new CMException(ex);
        }
    }


    /**
     * Processes the trace log folder.
     *
     * @param node the node
     * @param path the path
     * @return the list
     * @throws CMException the CM exception
     */
    public List<String> processTraceLogFolder(ConfNode node, String path) throws CMException
    {
        try
        {
            AlepoConfigurationMBean bean = getConfigurationBean(node);
            return bean.getFileList(path);
        }
        catch (Exception ex)
        {
            throw new CMException(ex);
        }
    }


    /**
     * Returns the file mode.
     *
     * @param path the path
     * @return the file mode
     */
    public String getFileMode(String path)
    {
        String mode = "text/x-properties";
        int mid = path.lastIndexOf(".");
        String ext = GetterUtil.getString(path.substring(mid + 1, path.length()));
        if (ext.equalsIgnoreCase("lua"))
        {
            mode = "text/x-lua";
        }
        else if (ext.equalsIgnoreCase("java") || ext.equalsIgnoreCase("jsp"))
        {
            mode = "text/x-java";
        }
        else if (ext.equalsIgnoreCase("properties"))
        {
            mode = "text/x-properties";
        }
        return mode;
    }


    /**
     * Generates the map audit trail.
     *
     * @param req the req
     * @param tableName the table name
     * @param recordId the record id
     * @param obj the obj
     * @param operation the operation
     */
    public void generateMapAuditTrails(ActionRequest req, String tableName, String recordId, String obj, int operation)
    {
        try
        {
            ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
            actionLog.setActionTime(new Date());
            actionLog.setOperation(operation);
            actionLog.setUserId(PortalUtil.getUser(req).getScreenName());
            String actionlog = obj.toString();
            actionlog = actionlog.replace("null", "");
            if (actionlog.startsWith("{"))
            {
                actionlog = actionlog.substring(1, actionlog.length() - 1);
            }

            if (!StringUtils.isEmpty(UserObjectThreadLocal.getObject().getRemoteIp())) {
                String ipAddress = UserObjectThreadLocal.getObject().getRemoteIp();
                actionLog.setIPAddress(CommonUtils.getInstance().convertIpIntoLong(ipAddress));
            }

            actionLog.setActionLogData(actionlog);
            actionLog.setTableName(tableName);
            actionLog.setRecordId(recordId);
            ActionLogLocalServiceUtil.addActionLog(actionLog);
        }
        catch (Exception e)
        {
            _log.debug(e.getMessage());
        }
    }


    /**
     * Saves the PCRF configuration file.
     *
     * @param req the req
     * @param configFileName the config file name
     * @param file the file
     * @param modifiedKeys the modified keys
     * @param notifyPort the notify port
     * @param auditString the audit string
     * @throws Exception the exception
     */
    public void savePCRFConfigurationFile(ActionRequest req, String configFileName, File file, Map<String, Object> modifiedKeys, String notifyPort,
            StringBuilder auditString) throws Exception
    {
        Map<String, String> configurations = ConfUtil.getConfiguration("admin", "", "PCRF");
        if (configurations != null && configurations.size() > 0)
        {
            String configFolderPath = CMProcessingFactory.getFilePath("config");
            if (configFolderPath != null)
            {
                File f = new File(configFolderPath);
                if (!f.exists())
                {
                    boolean flag = f.mkdir();
                    if (!flag)
                    {
                        _log.debug("Failed to create File");
                    }
                }
                ConfFilePath confFile = null;
                DynamicQuery query2 = ConfFilePathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("pathName").eq(configFileName));
                List confFiles = ConfFilePathLocalServiceUtil.dynamicQuery(query2);
                if (confFiles.size() > 0)
                    confFile = (ConfFilePath) confFiles.get(0);
                if (confFile != null)
                {
                    DynamicQuery query1 = ConfNodeTypeLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("typeName").eq(configurations.get("pcrfclustername")));
                    List confNodeType = ConfNodeTypeLocalServiceUtil.dynamicQuery(query1);
                    if (confNodeType.size() > 0)
                    {
                        ConfNodeType type = (ConfNodeType) confNodeType.get(0);
                        List<ConfNode> nodes = getNodes(type);
                        File localfile = createLocalFile(confFile, f, file);
                        Configurations conf = addConfigurations(confFile, localfile, type, PortalUtil.getUser(req).getLogin());
                        auditString.append(conf);
                        SVNHelper svnHelper = SVNHelper.getInstance();
                        long svnVersion = svnHelper.updateSVN(FileUtils.readFileToString(localfile),
                                "DSC Configuaration updated by " + PortalUtil.getUser(req).getLogin() + ", Modified keys ==" + modifiedKeys, confFile,
                                true);
                        for (ConfNode node : nodes)
                        {
                            ConfigurationNodes confNode = addConfigurationNode(node, conf, svnVersion);
                            applyConfiguration(node, conf);
                            auditString.append(" " + confNode);
                            if (modifiedKeys != null && notifyPort != null)
                            {
                                long notificationId = CounterLocalServiceUtil.increment(DSCNotification.class.getName());
                                DSCNotification notification = DSCNotificationLocalServiceUtil.createDSCNotification(notificationId);
                                notification.setConfigurationId(conf.getConfigId());
                                notification.setNodeId(node.getRecId());
                                notification.setNotifyPort(notifyPort);
                                notification.setModifiedData(new JSONObject(modifiedKeys).toString());
                                DSCNotificationLocalServiceUtil.addDSCNotification(notification);
                            }
                        }
                    }
                }
            }
            else
            {
                throw new CMException(new Exception("Failed to create config File Path"));
            }
        }
        else
        {
            throw new CMException(new Exception("Missing System configuration for PCRF"));
        }
    }


    /**
     * Saves the PCRF Lua file.
     *
     * @param req the req
     * @param configFileName the config file name
     * @param file the file
     * @param clusterName the cluster name
     * @throws Exception the exception
     */
    public void savePCRFLuaFile(ActionRequest req, String configFileName, File file, String clusterName) throws Exception
    {
        savePCRFLuaFile(req, configFileName, file, clusterName, "PCRF");
    }


    /**
     * Saves the PCRF Lua file.
     *
     * @param req the req
     * @param configFileName the config file name
     * @param file the file
     * @param clusterName the cluster name
     * @param groupName the group name
     * @throws Exception the exception
     */
    public void savePCRFLuaFile(ActionRequest req, String configFileName, File file, String clusterName, String groupName) throws Exception
    {
        Map<String, String> configurations = ConfUtil.getConfiguration("admin", "", groupName);
        if (configurations != null && configurations.size() > 0)
        {
            String configFolderPath = CMProcessingFactory.getFilePath("config");
            if (configFolderPath != null)
            {
                File f = new File(configFolderPath);
                if (!f.exists())
                {
                    boolean flag = f.mkdir();
                    if (!flag)
                    {
                        _log.debug("Failed to create File");
                    }
                }
                ConfFilePath confFile = null;
                DynamicQuery query1 = ConfNodeTypeLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("typeName").eq(configurations.get(clusterName)));
                List confNodeType = ConfNodeTypeLocalServiceUtil.dynamicQuery(query1);
                if (confNodeType.size() > 0)
                {
                    ConfNodeType type = (ConfNodeType) confNodeType.get(0);
                    DynamicQuery query2 = ConfFilePathLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("pathName").eq(configFileName));
                    query2.add(PropertyFactoryUtil.forName("isGlobal").eq(1));
                    query2.add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
                    List confFiles = ConfFilePathLocalServiceUtil.dynamicQuery(query2);
                    if (confFiles.size() > 0)
                        confFile = (ConfFilePath) confFiles.get(0);
                    if (confFile != null)
                    {
                        List<ConfNode> nodes = getNodes(type);
                        File localfile = createLocalFile(confFile, f, file);
                        Configurations conf = addConfigurations(confFile, localfile, type, PortalUtil.getUser(req).getLogin());
                        SVNHelper svnHelper = SVNHelper.getInstance();
                        long svnVersion = svnHelper.updateSVN(FileUtils.readFileToString(localfile),
                                "LUA Configuaration updated by " + PortalUtil.getUser(req).getLogin(), confFile, true);
                        for (ConfNode node : nodes)
                        {
                            addConfigurationNode(node, conf, svnVersion);
                            applyConfiguration(node, conf);
                        }
                    }
                }
            }
            else
            {
                throw new CMException(new Exception("Failed to create temporary storage path"));
            }
        }
        else
        {
            throw new CMException(new Exception("Missing System configuration for PCRF"));
        }
    }


    /**
     * Adds the configuration node.
     *
     * @param node the node
     * @param conf the conf
     * @param svnVersion the svn version
     * @return the configuration nodes
     * @throws SystemException the system exception
     */
    private ConfigurationNodes addConfigurationNode(ConfNode node, Configurations conf, long svnVersion) throws SystemException
    {
        long confNodeId = CounterLocalServiceUtil.increment(ConfigurationNodes.class.getName());
        ConfigurationNodes confNode = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(confNodeId);
        confNode.setNodeId(node.getRecId());
        confNode.setConfigId(conf.getConfigId());
        confNode.setIsProcessed(0);
        confNode.setSvnVersion(svnVersion);
        confNode.setUpdatedDate(new Date());
        return ConfigurationNodesLocalServiceUtil.addConfigurationNodes(confNode);
    }


    /**
     * Adds the configurations.
     *
     * @param confFile the conf file
     * @param localfile the localfile
     * @param type the type
     * @param user the user
     * @return the configurations
     * @throws SystemException the system exception
     */
    private Configurations addConfigurations(ConfFilePath confFile, File localfile, ConfNodeType type, String user) throws SystemException
    {
        long confId = CounterLocalServiceUtil.increment(Configurations.class.getName());
        Configurations conf = ConfigurationsLocalServiceUtil.createConfigurations(confId);
        conf.setOperationIds(confFile.getOperationIds().substring(1, confFile.getOperationIds().length()));
        conf.setConfPathId(confFile.getRecId());
        conf.setDateAdded(new Date());
        conf.setConfigType("configuration");
        conf.setUpdatingHost(getHostAddress());
        conf.setConfigurationFile(localfile.getName());
        conf.setUpdatingUser(user);
        conf.setClusterOperation(1);
        conf.setNodeTypeId(type.getRecId());
        return ConfigurationsLocalServiceUtil.addConfigurations(conf);
    }


    /**
     * Creates a new CM processing object.
     *
     * @param confFile the conf file
     * @param f the f
     * @param file the file
     * @return the file
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private File createLocalFile(ConfFilePath confFile, File f, File file) throws IOException
    {
        File f1 = new File(confFile.getPath());
        File localfile = new File(f, confFile.getPrimaryKey() + "_" + f1.getName());
        if (localfile.exists())
        {
            boolean flag = localfile.delete();
            if (!flag)
            {
                _log.debug("Failed to delete file");
            }
        }
        FileUtils.copyFile(file, localfile);
        return localfile;
    }


    /**
     * Returns the nodes.
     *
     * @param type the type
     * @return the nodes
     * @throws SystemException the system exception
     */
    private List<ConfNode> getNodes(ConfNodeType type) throws SystemException
    {
        DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("nodeType").eq(type.getRecId()));
        List nodes1 = ConfNodeLocalServiceUtil.dynamicQuery(query);
        return (List<ConfNode>) nodes1;
    }
}