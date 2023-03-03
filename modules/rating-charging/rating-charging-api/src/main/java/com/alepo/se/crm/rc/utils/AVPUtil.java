/*
 * Alepo Copyright
 */
package com.alepo.se.crm.rc.utils;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.config.management.factory.CMProcessingFactory;
import com.alepo.se.crm.rc.model.ChargeableEvent;
import com.alepo.se.crm.rc.model.MessageAttributes;
import com.alepo.se.crm.rc.service.ChargeableEventLocalServiceUtil;
import com.alepo.se.crm.rc.service.MessageAttributesLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.portlet.ActionRequest;

import org.apache.commons.lang.StringEscapeUtils;


// TODO: Auto-generated Javadoc
/**
 * The class AVPUtil is used to manage the key value pair of PCRF.
 */
public final class AVPUtil
{

    /** The Constant VENDORID. */
    private static final String VENDORID = "vendorId";
    /** The Constant RAWTYPES. */
    private static final String RAWTYPES = "rawtypes";
    /** The Constant LITERAL_TAB. */
    private static final String LITERAL_TAB = "\t \t \t";
    /** The instance. */
    private static AVPUtil instance = new AVPUtil();
    /** The _log. */
    private final Log _log = LogFactoryUtil.getLog(AVPUtil.class);
    /** The ase home. */
    private static String ASE_HOME = StringPool.BLANK;


    /**
     * Instantiates a new AVP util.
     */
    private AVPUtil()
    {
    }


    /**
     * Returns the single instance of AVP util.
     * 
     * @return single instance of AVPUtil
     */
    public static AVPUtil getInstance()
    {
        ASE_HOME = System.getProperty("catalina.base");
        return instance;
    }


    /**
     * Maps the tree based on vendor name.
     * 
     * @param vendorName the vendor name
     * @return the list
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    public List treeMap(String vendorName)
    {
        List treeMap = new ArrayList();
        try
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(MessageAttributes.class)
                    .add(PropertyFactoryUtil.forName("parentAttributeId").eq(0L)).add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName));
            List subAttributes = MessageAttributesLocalServiceUtil.dynamicQuery(query);
            Map childAttr = new HashMap();
            for (Object attr : subAttributes)
            {
                MessageAttributes attrObj = (MessageAttributes) attr;
                childAttr.put(attrObj, getChildMap(vendorName, attrObj.getMessageAttributeIndex()));
                treeMap.add(childAttr);
            }
        }
        catch (SystemException ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
        }
        return treeMap;
    }


    /**
     * Maps the tree based on vendor name and form id.
     * 
     * @param vendorName the vendor name
     * @param formId the form id
     * @return the list
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    public List treeMap(String vendorName, int formId)
    {
        List treeMap = new ArrayList();
        try
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(MessageAttributes.class)
                    .add(PropertyFactoryUtil.forName("parentAttributeId").eq(0L)).add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName))
                    .add(PropertyFactoryUtil.forName("formId").eq(formId));
            List subAttributes = MessageAttributesLocalServiceUtil.dynamicQuery(query);
            Map childAttr = new HashMap();
            for (Object attr : subAttributes)
            {
                MessageAttributes attrObj = (MessageAttributes) attr;
                childAttr.put(attrObj, getChildMap(vendorName, attrObj.getMessageAttributeIndex()));
                treeMap.add(childAttr);
            }
        }
        catch (SystemException ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
        }
        return treeMap;
    }


    /**
     * Returns the child map.
     * 
     * @param vendorName the vendor name
     * @param parentIndex the parent index
     * @return the child map
     * @throws SystemException the system exception
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    private List getChildMap(String vendorName, long parentIndex) throws SystemException
    {
        List treeMap = new ArrayList();
        DynamicQuery query = DynamicQueryFactoryUtil.forClass(MessageAttributes.class)
                .add(PropertyFactoryUtil.forName("parentAttributeId").eq(parentIndex)).add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName));
        List subAttributes = MessageAttributesLocalServiceUtil.dynamicQuery(query);
        Map childAttr = new HashMap();
        for (Object attr : subAttributes)
        {
            MessageAttributes attrObj = (MessageAttributes) attr;
            childAttr.put(attrObj, getChildMap(vendorName, attrObj.getMessageAttributeIndex()));
            treeMap.add(childAttr);
        }
        return treeMap;
    }


    /**
     * Returns the vendor attribute list.
     *
     * @return the vendor attribute list
     * @throws SystemException the system exception
     */
    @SuppressWarnings(RAWTYPES)
    public JSONArray getVendorAttributeList() throws SystemException
    {
        JSONArray methodNameArray = JSONFactoryUtil.createJSONArray();
        DynamicQuery querylist = DynamicQueryFactoryUtil.forClass(MessageAttributes.class).add(RestrictionsFactoryUtil.isNotNull(VENDORID))
                .setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property(VENDORID)));
        List<Object> vendors = MessageAttributesLocalServiceUtil.dynamicQuery(querylist);
        for (Object vendor : vendors)
        {
            String vendorName = (String) vendor;
            List vendorChildMap = treeMap(vendorName);
            generateTreeNode(vendorChildMap, methodNameArray, StringPool.BLANK);
        }
        return methodNameArray;
    }


    /**
     * Generates the tree node.
     *
     * @param obj the obj
     * @param methodNameArray the method name array
     * @param appendString the append string
     */
    @SuppressWarnings(RAWTYPES)
    public void generateTreeNode(Object obj, JSONArray methodNameArray, String appendString)
    {
        StringBuffer buffer = new StringBuffer(appendString);
        if (obj instanceof List)
        {
            List listObj = (List) obj;
            for (Object innerObj : listObj)
            {
                this.generateTreeNode(innerObj, methodNameArray, buffer.toString());
            }
        }
        else if (obj instanceof Map)
        {
            Map<String, Object> mapObj = (Map<String, Object>) obj;
            for (Map.Entry<String, Object> entry : mapObj.entrySet())
            {
                MessageAttributes attr = (MessageAttributes) entry.getValue();
                JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
                jsonObject.put("name", buffer.toString() + attr.getAttributeName());
                methodNameArray.put(jsonObject);
                buffer.append(attr.getAttributeName());
                buffer.append(StringPool.PERIOD);
                this.generateTreeNode(mapObj.get(entry.getKey()), methodNameArray, buffer.toString());
            }
        }
    }


    /**
     * Generates the lua file.
     *
     * @param luaScriptFileName the lua script file name
     * @param fileType the file type
     * @throws SystemException the system exception
     * @throws IOException Signals that an I/O exception has occurred.
     * @throws AlepoCustomException the alepo custom exception
     */
    public void generateLuaFile(String luaScriptFileName, String fileType) throws SystemException, IOException, AlepoCustomException
    {
        TreeMap<String, String> luaFileMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", StringPool.BLANK, "PCRF");
        String luaFilePath = ASE_HOME + File.separator + luaFileMap.get("LUACONFIGS_FILE_PATH");
        String luaFileName = StringPool.BLANK;
        String luaFileHeader = StringPool.BLANK;
        String luaFileFooter = StringPool.BLANK;
        String luaScriptHeader = StringPool.BLANK;
        if (fileType.equalsIgnoreCase("CHARGINGEVENT"))
        {
            luaFileHeader = luaFileMap.get("CHARGINGLUAFILEHEADER");
            luaFileFooter = luaFileMap.get("CHARGINGLUAFILEFOOTER");
            luaScriptHeader = luaFileMap.get("CHARGINGLUASCRIPTHEADER");
            luaFileName = luaFileMap.get(luaScriptFileName);
            processLuaFile(luaFilePath, luaFileName, luaFileHeader, luaFileFooter, luaScriptHeader, fileType);
        }
    }


    /**
     * Processes the lua file.
     * 
     * @param luaFilePath the lua file path
     * @param luaFileName the lua file name
     * @param luaFileHeader the lua file header
     * @param luaFileFooter the lua file footer
     * @param luaScriptHeader the lua script header
     * @param fileType the file type
     * @throws IOException Signals that an I/O exception has occurred.
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     */
    public void processLuaFile(String luaFilePath, String luaFileName, String luaFileHeader, String luaFileFooter, String luaScriptHeader,
            String fileType) throws IOException, SystemException, AlepoCustomException
    {
        createLuaFile(luaFilePath, luaFileName);
        OutputStreamWriter fstream = new OutputStreamWriter(new FileOutputStream(luaFilePath + System.getProperty("file.separator") + luaFileName),
                "UTF-8");
        BufferedWriter out = new BufferedWriter(fstream);
        out.write(StringEscapeUtils.unescapeJava(luaFileHeader + StringPool.NEW_LINE));
        if (fileType.equalsIgnoreCase("CHARGINGEVENT"))
        {
            com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("priority");
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(ChargeableEvent.class).addOrder(defaultOrder);
            List<Object> chargeableLua = ChargeableEventLocalServiceUtil.dynamicQuery(query);
            if (chargeableLua != null && !chargeableLua.isEmpty())
            {
                for (int i = 0; i < chargeableLua.size(); i++)
                {
                    ChargeableEvent avpListObj = (ChargeableEvent) chargeableLua.get(i);
                    _log.debug("Chargeable event is active  = " + avpListObj.getIsActive());
                    _log.debug("Start Writing Chargeable event LUA " + avpListObj.getChargingEventLabel());
                    out.write("\n--[[" + StringEscapeUtils.unescapeJava(luaScriptHeader) + " " + avpListObj.getChargingEventLabel() + " :START]] \n");
                    if (avpListObj.getCreatedOn() != null && avpListObj.getLastUpdatedOn() == null && avpListObj.getRequestLuaUpdatedOn() == null)
                    {
                        if (avpListObj.getGeneratedRequestScript().equals(StringPool.BLANK))
                        {
                            _log.info("Initial Script generation but generated script is empty so writing Modified script in file");
                            out.write(StringEscapeUtils.unescapeJava(avpListObj.getModifiedRequestScript()).replaceAll(LITERAL_TAB,
                                    StringPool.NEW_LINE));
                        }
                        else
                        {
                            _log.info("Initial Script generation so writing Generated script in file");
                            out.write(StringEscapeUtils.unescapeJava(avpListObj.getGeneratedRequestScript()).replaceAll(LITERAL_TAB,
                                    StringPool.NEW_LINE));
                        }
                    }
                    else if (avpListObj.getLastUpdatedOn() != null && avpListObj.getRequestLuaUpdatedOn() != null)
                    {
                        if (avpListObj.getLastUpdatedOn().compareTo(avpListObj.getRequestLuaUpdatedOn()) > 0
                                && !avpListObj.getGeneratedRequestScript().equals(StringPool.BLANK))
                        {
                            _log.info("Recently updated the generated script so writing Generated script in file");
                            out.write(StringEscapeUtils.unescapeJava(avpListObj.getGeneratedRequestScript()).replaceAll(LITERAL_TAB,
                                    StringPool.NEW_LINE));
                        }
                        else if (avpListObj.getRequestLuaUpdatedOn().compareTo(avpListObj.getLastUpdatedOn()) > 0
                                && !avpListObj.getModifiedRequestScript().equals(StringPool.BLANK))
                        {
                            _log.info("Recently updated the Modified script so writing Modified script in file");
                            out.write(StringEscapeUtils.unescapeJava(avpListObj.getModifiedRequestScript()).replaceAll(LITERAL_TAB,
                                    StringPool.NEW_LINE));
                        }
                        else
                        {
                            _log.info("Writing Default generated script in file");
                            out.write(StringEscapeUtils.unescapeJava(avpListObj.getGeneratedRequestScript()).replaceAll(LITERAL_TAB,
                                    StringPool.NEW_LINE));
                        }
                    }
                    else if (avpListObj.getLastUpdatedOn() == null && avpListObj.getGeneratedRequestScript() != null)
                    {
                        _log.info("getLastUpdatetime is null so writing modified script in file");
                        out.write(StringEscapeUtils.unescapeJava(avpListObj.getModifiedRequestScript()).replaceAll(LITERAL_TAB, StringPool.NEW_LINE));
                    }
                    else if (avpListObj.getGeneratedRequestScript() == null && avpListObj.getLastUpdatedOn() != null)
                    {
                        _log.info("getScriptUpdatedon is null so writing generated script in file");
                        out.write(
                                StringEscapeUtils.unescapeJava(avpListObj.getGeneratedRequestScript()).replaceAll(LITERAL_TAB, StringPool.NEW_LINE));
                    }
                    else
                    {
                        _log.error("No date specified for reply List, so writing generated script " + avpListObj.getChargingEventLabel());
                    }
                    out.write("\n--[[" + StringEscapeUtils.unescapeJava(luaScriptHeader) + " " + avpListObj.getChargingEventLabel() + " :END]]");
                    _log.debug("End Writing Chargeable event LUA " + avpListObj.getChargingEventLabel());
                }
            }
        }
        else
        {
            throw new IOException("Invalid file type process request");
        }
        out.write(StringEscapeUtils.unescapeJava(luaFileFooter));
        out.flush();
        out.close();
    }


    /**
     * Creates the lua file.
     * 
     * @param luaFilePath the lua file path
     * @param luaFileName the lua file name
     * @return true, if successful
     * @throws AlepoCustomException the alepo custom exception
     */
    private boolean createLuaFile(String luaFilePath, String luaFileName) throws AlepoCustomException
    {
        _log.info("luaFilePath::" + luaFilePath + "luaFileName::" + luaFileName);
        boolean isLuaFileCreated = false;
        File luaFolder = new File(luaFilePath);
        File luaFile;
        try
        {
            boolean isFilePathCreated = luaFolder.mkdirs();
            _log.info("Lua folder created at ::" + luaFolder + "::" + isFilePathCreated);
            luaFile = new File(luaFolder, luaFileName);
            _log.info("Lua file path::" + luaFile);
            isLuaFileCreated = luaFile.createNewFile();
            _log.debug("Lua file created at::" + luaFile + "isLuaFileCreated::" + isLuaFileCreated);
        }
        catch (IOException ioException)
        {
            _log.error("Error While creating lua file::" + ioException.getMessage());
            _log.trace(ioException);
            throw new AlepoCustomException("createLuaFile",
                    "Error While Createing Lua File::" + luaFilePath + System.getProperty("file.separator") + luaFileName);
        }
        return isLuaFileCreated;
    }


    /**
     * Pushes the file to cluster.
     * 
     * @param req the req
     * @param clusterName the cluster name
     * @param fileName the file name
     */
    public void pushFileOnCluster(ActionRequest req, String clusterName, String fileName)
    {
        String luaFileName = StringPool.BLANK;
        try
        {
            TreeMap<String, String> luaFileMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", StringPool.BLANK, "PCRF");
            if (luaFileMap != null && !luaFileMap.isEmpty())
            {
                String luaFilePath = luaFileMap.get("LUACONFIGS_FILE_PATH");
                luaFileName = luaFileMap.get(fileName);
                _log.info("Pushing LUA file named :" + luaFileName + " To all nodes under Cluster :" + clusterName);
                File f = new File(luaFilePath + System.getProperty("file.separator") + luaFileName);
                CMProcessingFactory.getInstance().savePCRFLuaFile(req, luaFileName, f, clusterName);
            }
        }
        catch (Exception exception)
        {
            _log.error("Error while Pushing LUA file to cluster :" + clusterName + "with following error \n" + exception.getCause());
        }
    }
}
