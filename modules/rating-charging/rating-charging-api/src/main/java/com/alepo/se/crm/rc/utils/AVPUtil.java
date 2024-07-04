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


/**
 * Provides utility functions for Attribute-Value Pair (AVP) processing.
 *
 * This class is designed to be used as a singleton to ensure that utility methods are
 * easily accessible throughout the application without instantiating the class multiple
 * times.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class AVPUtil
{

    private static final String VENDORID = "vendorId";
    private static final String RAWTYPES = "rawtypes";
    private static final String LITERAL_TAB = "\t \t \t";
    /**
     * The singleton instance of AVPUtil class.
     *
     * Initialized on class loading to ensure thread safety.
     *
     * @AIGeneratedComment.
     */
    private static AVPUtil instance = new AVPUtil();
    private final Log _log = LogFactoryUtil.getLog(AVPUtil.class);
    private static String ASE_HOME = StringPool.BLANK;


    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * @AIGeneratedComment.
     */
    private AVPUtil()
    {
    }


    /**
     * Retrieves the singleton instance of the AVPUtil class. This method provides a
     * global point of access to the AVPUtil instance, ensuring that only one instance is
     * used throughout the application.
     *
     * @return The singleton instance of the AVPUtil class.
     *
     * @AIGeneratedComment.
     */
    public static AVPUtil getInstance()
    {
        ASE_HOME = System.getProperty("catalina.base");
        return instance;
    }


    /**
     * Generates a tree map structure for vendor-specific configurations without
     * specifying a form ID. This method is a variant of the treeMap method that defaults
     * to creating a hierarchical structure for all configurations related to the vendor.
     *
     * @param vendorName The name of the vendor for which the tree map is to be created.
     * @return A List representing the tree map of configurations.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    public List treeMap(String vendorName)
    {
        List treeMap = new ArrayList<>();
        try
        {
            DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("parentAttributeId").eq(0L))
                    .add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName));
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
     * Creates a tree map of vendor-specific configurations for a given form ID. This
     * method is used to organize and present configuration data in a hierarchical
     * structure, facilitating easier navigation and understanding of the relationships
     * between elements.
     *
     * @param vendorName The name of the vendor for which the tree map is to be created.
     * @param formId The identifier of the form to which the configurations are related.
     * @return A List representing the tree map of configurations.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    public List treeMap(String vendorName, int formId)
    {
        List treeMap = new ArrayList<>();
        try
        {
            DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("parentAttributeId").eq(0L))
                    .add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName)).add(PropertyFactoryUtil.forName("formId").eq(formId));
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
     * Retrieves a list of child mappings for a given vendor and parent index. This method
     * is used to fetch the hierarchical relationship of vendor-specific configurations
     * based on a parent-child relationship defined by the parent index.
     *
     * @param vendorName The name of the vendor for which the child mappings are to be
     *            retrieved.
     * @param parentIndex The index of the parent element in the hierarchy.
     * @return A List containing the child mappings.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({RAWTYPES, "unchecked"})
    private List getChildMap(String vendorName, long parentIndex) throws SystemException
    {
        List treeMap = new ArrayList<>();
        DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("parentAttributeId").eq(parentIndex))
                .add(PropertyFactoryUtil.forName(VENDORID).eq(vendorName));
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
     * Retrieves a list of vendor-specific attributes in the form of a JSON array. This
     * method is typically used to fetch configuration details or properties that are
     * unique to a particular vendor's implementation.
     *
     * @return A JSONArray containing vendor-specific attributes.
     * @throws SystemException If a system-level error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings(RAWTYPES)
    public JSONArray getVendorAttributeList() throws SystemException
    {
        JSONArray methodNameArray = JSONFactoryUtil.createJSONArray();
        DynamicQuery querylist = MessageAttributesLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.isNotNull(VENDORID))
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
     * Generates a tree node structure based on the provided object and method names. This
     * method is used to create a hierarchical representation of methods or properties
     * that are associated with a given object, appending additional information as
     * specified.
     *
     * @param obj The object from which the tree node structure will be generated.
     * @param methodNameArray A JSON array of method names to include in the tree node.
     * @param appendString A string to append to each node in the tree structure.
     *
     * @AIGeneratedComment.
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
     * Generates a new Lua file with the specified file name and type. This method creates
     * a Lua script file that can be used for executing custom logic within the system.
     * The file type parameter determines the kind of Lua file to be generated.
     *
     * @param luaScriptFileName The name of the Lua script file to be generated.
     * @param fileType The type of the Lua file indicating its intended use or format.
     * @throws SystemException If a system-level error occurs during file generation.
     * @throws IOException If an I/O error occurs during file generation.
     * @throws AlepoCustomException If a custom exception occurs specific to Alepo
     *             systems.
     *
     * @AIGeneratedComment.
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
     * Processes the Lua file by adding headers, footers, and script content. This
     * involves reading and modifying the Lua file to include the provided content
     * segments and prepare it for execution or distribution.
     *
     * @param luaFilePath The path to the Lua file to be processed.
     * @param luaFileName The name of the Lua file.
     * @param luaFileHeader The header content to be added to the Lua file.
     * @param luaFileFooter The footer content to be added to the Lua file.
     * @param luaScriptHeader The script header content to be added to the Lua file.
     * @param fileType The type of the Lua file being processed.
     * @throws IOException If an I/O error occurs during file processing.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoCustomException If a custom exception occurs specific to Alepo
     *             systems.
     *
     * @AIGeneratedComment.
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
            DynamicQuery query = ChargeableEventLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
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
     * Creates a new Lua file at the specified path with the given file name. This method
     * is responsible for generating the Lua script file which is used for custom
     * scripting within the system.
     *
     * @param luaFilePath The directory path where the Lua file will be created.
     * @param luaFileName The name of the Lua file to create.
     * @return True if the file was successfully created, false otherwise.
     * @throws AlepoCustomException If there is an error during file creation.
     *
     * @AIGeneratedComment.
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
     * Pushes a file to the specified cluster. This method is used to distribute files
     * across different nodes in a cluster environment, ensuring that the file specified
     * by 'fileName' is available on the cluster named 'clusterName'.
     *
     * @param req The action request containing necessary information.
     * @param clusterName The name of the cluster where the file should be pushed.
     * @param fileName The name of the file to be pushed to the cluster.
     *
     * @AIGeneratedComment.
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