package com.alepo.se.batchjob.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityRequest;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.Criterion;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


/**
 * The ExportEntityProcessor class handles the processing of entity export requests.
 *
 * This class is responsible for managing the export lifecycle, including data retrieval,
 * transformation, and delivery. It extends the GenericEntityRequest class to leverage
 * common request handling functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExportEntityProcessor extends GenericEntityRequest
{

    private static Log log = LogFactoryUtil.getLog(ExportEntityProcessor.class);


    /**
     * Constructs an ExportEntityProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configuration to handle
     * export operations.
     *
     * @param configurationParam The configuration parameter needed for the processor.
     * @throws AlepoCustomException If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public ExportEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }

    /**
     * Defines an enumeration of keys used within the context of the
     * ExportEntityProcessor. This enum provides a type-safe way to represent a set of
     * predefined constants.
     *
     * @AIGeneratedComment.
     */
    enum keys {
        Class, fk_parent, fk_child, parent_keys, child_keys, type, keyType, maps_to, entity, uploadValues, fk_mapping, multipleKeys, key, entityIndex, entityToRefer
    };

    keys FK_PARENT = keys.fk_parent;
    keys CLASSNAME = keys.Class;
    keys FK_CHILD = keys.fk_child;
    keys PARENT_KEYS = keys.parent_keys;
    keys CHILD_KEYS = keys.child_keys;
    keys KEYNAME = keys.key;
    keys NUMTYPE = keys.type;
    keys PRIMARY_KEY_TYPE = keys.keyType;
    keys MAPS_TO = keys.maps_to;
    keys UPLOAD_VALUES = keys.uploadValues;
    keys ENTITY_NAME = keys.entity;
    keys ENTITY_REFER = keys.entityToRefer;
    keys FK_MAPPING = keys.fk_mapping;
    keys MULTI_KEYS = keys.multipleKeys;
    keys ENTITY_INDEX = keys.entityIndex;


    /**
     * Retrieves the package name for the specified entity. This method is used to
     * organize classes into namespaces, aiding in class resolution and loading.
     *
     * @param entity The entity for which the package name is to be retrieved.
     * @return The package name as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getPackageName(String entity)
    {
        return "com.alepo.product.ase.model." + entity;
    }


    /**
     * Retrieves the service utility class name for the specified entity. This is often
     * used to get the utility class responsible for service operations related to the
     * entity.
     *
     * @param entity The entity for which the service utility class name is required.
     * @return The name of the service utility class as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getServiceUtil(String entity)
    {
        return "com.alepo.product.ase.service." + entity + "LocalServiceUtil";
    }


    /**
     * Retrieves the method name associated with the given entity. This method is
     * typically used for reflection or dynamic invocation scenarios.
     *
     * @param entity The name of the entity for which to retrieve the method name.
     * @return The method name as a String.
     *
     * @AIGeneratedComment.
     */
    protected String getMethodName(String entity)
    {
        return "get" + entity;
    }


    /**
     * Processes the incoming request and generates an appropriate response. This method
     * acts as a delegate, handling the specifics of the request processing logic.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            /**
             * Initializes a new HashMap to store mappings between Strings and sets of
             * Strings.
             *
             * @AIGeneratedComment.
             */
            Map<String, Set<String>> map = new HashMap<String, Set<String>>();
            Map<String, Object> Params = ctx.getKeyparamMap();
            String entityClass = Params.get("ENTITY").toString();
            String entity = ((String) entityClass).substring(((String) entityClass).lastIndexOf(StringPool.PERIOD) + 1);
            String json = "json";
            Object indexes = Params.get("indices");
            String[] index = indexes.toString().split(StringPool.COMMA);
            JSONObject jObj = JSONFactoryUtil.createJSONObject();
            JSONObject newJobj = JSONFactoryUtil.createJSONObject();
            try
            {
                jObj = exportEntity(entity, map, index);
            }
            catch (PortalException e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            catch (Exception e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            if (!map.isEmpty())
            {
                /**
                 * Initializes a new map with String keys and Set<String> values. This map
                 * is typically used for storing and organizing data for processing
                 * purposes.
                 *
                 * @AIGeneratedComment.
                 */
                Map<String, Set<String>> newMap = new HashMap<String, Set<String>>();
                JSONArray array = JSONFactoryUtil.createJSONArray();
                for (Entry<String, Set<String>> e : map.entrySet())
                {
                    newJobj = exportEntity(e.getKey(), newMap, Arrays.copyOf(e.getValue().toArray(), e.getValue().size(), String[].class));
                    if (newJobj.length() > 0)
                    {
                        array.put(newJobj);
                    }
                }
                if (array.length() > 0)
                {
                    jObj.put("Others", array);
                }
            }
            response.getKeyparamMap().put(json, jObj.toString());
            response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        return response;
    }


    /**
     * Exports the data for a given entity as a JSONObject. This method uses a map for
     * context and variable arguments for additional filtering and sorting. It may throw a
     * generic Exception for any errors encountered during the export process.
     *
     * @param entity The entity whose data is to be exported.
     * @param map A map containing sets of strings for additional data processing.
     * @param index Variable arguments used for filtering and sorting the data.
     * @return A JSONObject representing the exported data for the specified entity.
     * @throws Exception If any error occurs during the data export process.
     *
     * @AIGeneratedComment.
     */
    public JSONObject exportEntity(String entity, Map<String, Set<String>> map, String... index) throws Exception
    {
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();
        JSONObject tpl = JSONFactoryUtil.createJSONObject();
        jsonObj.put(ENTITY_NAME.toString(), entity);
        try
        {
            tpl = getTemplate(entity);
            JSONArray valueArr = JSONFactoryUtil.createJSONArray();
            valueArr = getData(entity, tpl, map, index);
            jsonObj.put(UPLOAD_VALUES.toString(), valueArr);
            if (!tpl.isNull("ManytoMany"))
            {
                jsonObj.put("ManytoMany", tpl.getJSONArray("ManytoMany"));
            }
        }
        catch (InvocationTargetException e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        return jsonObj;
    }


    /**
     * Fetches data in the form of a JSONArray for a given entity using a template and a
     * map. This method allows for additional filtering and sorting through the use of
     * variable arguments (index). It may throw a NoSuchMethodException if a required
     * method is not found.
     *
     * @param entity The entity for which data is to be fetched.
     * @param tpl The template JSONObject used as a basis for data structure.
     * @param map A map containing sets of strings for additional data processing.
     * @param index Variable arguments used for filtering and sorting the data.
     * @return A JSONArray containing the data for the specified entity.
     * @throws NoSuchMethodException If a method required for data processing is not
     *             found.
     *
     * @AIGeneratedComment.
     */
    protected JSONArray getData(String entity, JSONObject tpl, Map<String, Set<String>> map, String... index) throws NoSuchMethodException,
            SecurityException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, ClassNotFoundException, SystemException
    {
        JSONArray returnArray = JSONFactoryUtil.createJSONArray();
        for (int i = 0; i < index.length; i++)
        {
            List<Object> object = getObjectList(entity, tpl.getString(NUMTYPE.toString()), tpl.getString(PRIMARY_KEY_TYPE.toString()),
                    UIHelper.firstCharectorToLower(tpl.getString(ENTITY_INDEX.toString())), index[i], map);
            JSONObject row = JSONFactoryUtil.createJSONObject();
            for (Object obj : object)
            {
                row = UIHelper.getJSONObject(obj);
            }
            row.remove(CLASSNAME.toString());
            if (!tpl.isNull(FK_PARENT.toString()))
            {
                JSONArray parentArray = tpl.getJSONArray(FK_PARENT.toString());
                JSONArray parentReturnArray = JSONFactoryUtil.createJSONArray();
                for (int j = 0; j < parentArray.length(); j++)
                {
                    JSONObject currentObject = parentArray.getJSONObject(j);
                    String parentEntity = currentObject.getString(ENTITY_NAME.toString());
                    String key = null;
                    if (!currentObject.isNull(FK_MAPPING.toString()))
                    {
                        JSONObject fkMapping = currentObject.getJSONObject(FK_MAPPING.toString());
                        key = fkMapping.getString(KEYNAME.toString());
                    }
                    JSONObject parentReturnObj = getParentData(parentEntity, currentObject, row.getString(UIHelper.firstCharectorToUpper(key)), map);
                    if (parentReturnObj != null && (parentReturnObj.length() > 0))
                    {
                        parentReturnArray.put(parentReturnObj);
                    }
                }
                if (parentReturnArray.length() > 0 && !parentReturnArray.isNull(0))
                {
                    row.put(FK_PARENT.toString(), parentReturnArray);
                }
            }
            if (!tpl.isNull(FK_CHILD.toString()))
            {
                JSONArray childArray = tpl.getJSONArray(FK_CHILD.toString());
                JSONArray childReturnArray = JSONFactoryUtil.createJSONArray();
                for (int j = 0; j < childArray.length(); j++)
                {
                    JSONObject currentObject = childArray.getJSONObject(j);
                    String entityToRefer = currentObject.getString(ENTITY_REFER.toString());
                    String entityToMap = null;
                    String mapsTo = null;
                    if (!currentObject.isNull(FK_MAPPING.toString()))
                    {
                        JSONObject fkMapping = currentObject.getJSONObject(FK_MAPPING.toString());
                        entityToMap = fkMapping.getString(ENTITY_NAME.toString());
                        mapsTo = fkMapping.getString(MAPS_TO.toString());
                    }
                    JSONObject childReturnObject = getChildData(entity, entityToRefer, entityToMap, currentObject,
                            row.getString(UIHelper.firstCharectorToUpper(mapsTo)), map);
                    if (childReturnObject != null && (childReturnObject.length() > 0))
                    {
                        childReturnArray.put(childReturnObject);
                    }
                }
                if (childReturnArray.length() > 0 && !childReturnArray.isNull(0))
                {
                    row.put(FK_CHILD.toString(), childReturnArray);
                }
            }
            if (!tpl.isNull(PARENT_KEYS.toString()))
            {
                String[] parentKeys = tpl.getString(PARENT_KEYS.toString()).split(StringPool.COMMA);
                for (String s : parentKeys)
                {
                    String[] entityKeyArray = s.split("\\.");
                    row.remove(entityKeyArray[1]);
                }
                row.put("foreignKeys", tpl.getString(PARENT_KEYS.toString()));
            }
            row.remove(tpl.getString(ENTITY_INDEX.toString()));
            row.remove("Original" + tpl.getString(ENTITY_INDEX.toString()));
            row.remove("PrimaryKey");
            row.remove("PrimaryKeyObj");
            returnArray.put(row);
        }
        return returnArray;
    }


    /**
     * Retrieves the child data for a given entity. This method is responsible for
     * obtaining related child information by referencing another entity and mapping it to
     * the current object's state. The process may throw various exceptions related to
     * class and method access.
     *
     * @param entity The entity for which child data is to be retrieved.
     * @param entityToRefer The entity to reference for obtaining the child data.
     * @param entityToMap The entity to which the child data will be mapped.
     * @param currentObject The current state of the object for which child data is
     *            needed.
     * @param value The value used to identify or filter the child data.
     * @param map A map containing sets of strings for additional data processing.
     * @return A JSONObject containing the child data for the specified entity.
     * @throws ClassNotFoundException If the class for the referenced entity cannot be
     *             found.
     * @throws NoSuchMethodException If a method needed for data retrieval is not found.
     * @throws SecurityException If a security violation is encountered.
     * @throws IllegalAccessException If there is illegal access to a class or method.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getChildData(String entity, String entityToRefer, String entityToMap, JSONObject currentObject, String value,
            Map<String, Set<String>> map) throws ClassNotFoundException, NoSuchMethodException, SecurityException, IllegalAccessException,
            IllegalArgumentException, InvocationTargetException, SystemException
    {
        JSONObject fkMapping = currentObject.getJSONObject(FK_MAPPING.toString());
        String keyIndex = fkMapping.getString(KEYNAME.toString());
        String indexToMap = fkMapping.getString(MAPS_TO.toString());
        String type = fkMapping.getString(NUMTYPE.toString());
        String keyType = fkMapping.getString(PRIMARY_KEY_TYPE.toString());
        if (!StringUtils.isEmpty(keyIndex) && !StringUtils.isEmpty(value) && !StringUtils.isEmpty(indexToMap))
        {
            List<Object> list = new ArrayList<Object>();
            if (fkMapping.getString(MULTI_KEYS.toString()).matches("true"))
            {
                String[] values = value.split(",");
                for (int i = 0; i < values.length; i++)
                {
                    List<Object> object = getObjectList(entityToRefer, type, keyType, indexToMap, values[i], map);
                    for (Object obj : object)
                    {
                        list.add(obj);
                    }
                }
            }
            else
            {
                list = getObjectList(entityToRefer, type, keyType, indexToMap, value, map);
            }
            JSONArray childArray = JSONFactoryUtil.createJSONArray();
            JSONObject returnObj = JSONFactoryUtil.createJSONObject();
            try
            {
                String prevValue = null;
                for (Object object : list)
                {
                    JSONObject listObj = UIHelper.getJSONObject(object);
                    if (!entityToRefer.equals(entityToMap))
                    {
                        value = listObj.getString(UIHelper.firstCharectorToUpper(keyIndex));
                        if (!value.equals(prevValue))
                        {
                            List<Object> listChildObj = new ArrayList<Object>();
                            if (fkMapping.getString(MULTI_KEYS.toString()).matches("true"))
                            {
                                String[] values = value.split(StringPool.COMMA);
                                for (int i = 0; i < values.length; i++)
                                {
                                    List<Object> objectChild = getObjectList(entityToMap, type, keyType, keyIndex, values[i], map);
                                    for (Object obj : objectChild)
                                    {
                                        listChildObj.add(obj);
                                    }
                                }
                            }
                            else
                            {
                                listChildObj = getObjectList(entityToMap, type, keyType, keyIndex, value, map);
                            }
                            try
                            {
                                for (Object object2 : listChildObj)
                                {
                                    listObj = UIHelper.getJSONObject(object2);
                                    listObj = getReturnObject(entity, listObj, currentObject, map);
                                }
                            }
                            catch (Exception e)
                            {
                                log.warn("Error occurred: " + e.getMessage());
                            }
                            prevValue = value;
                        }
                        else
                        {
                            continue;
                        }
                    }
                    else
                    {
                        listObj = getReturnObject(entity, listObj, currentObject, map);
                    }
                    childArray.put(listObj);
                }
            }
            catch (Exception e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            if (childArray.length() > 0)
            {
                returnObj.put(ENTITY_NAME.toString(), entityToMap);
                returnObj.put(UPLOAD_VALUES.toString(), childArray);
            }
            return returnObj;
        }
        return null;
    }


    /**
     * Retrieves the parent data for a given entity. This method is used to fetch
     * associated parent information based on the current object's state and provided
     * value, potentially using a map for additional context or constraints.
     *
     * @param entity The entity for which parent data is to be retrieved.
     * @param currentObject The current state of the object whose parent data is needed.
     * @param value The value used to identify or filter the parent data.
     * @param map A map containing sets of strings used for additional context or
     *            constraints.
     * @return A JSONObject containing the parent data for the specified entity.
     *
     * @AIGeneratedComment.
     */
    protected JSONObject getParentData(String entity, JSONObject currentObject, String value, Map<String, Set<String>> map)
            throws NoSuchMethodException, SecurityException, IllegalAccessException, IllegalArgumentException, InvocationTargetException,
            ClassNotFoundException, SystemException
    {
        JSONObject fkMapping = currentObject.getJSONObject(FK_MAPPING.toString());
        String indexToMap = fkMapping.getString(MAPS_TO.toString());
        String numberType = fkMapping.getString(NUMTYPE.toString());
        String keyType = fkMapping.getString(PRIMARY_KEY_TYPE.toString());
        if (StringUtils.isNotEmpty(indexToMap) && StringUtils.isNotEmpty(value))
        {
            List<Object> list = new ArrayList<Object>();
            if (fkMapping.getString(MULTI_KEYS.toString()).matches("true"))
            {
                String[] values = value.split(StringPool.COMMA);
                for (int i = 0; i < values.length; i++)
                {
                    List<Object> object = getObjectList(entity, numberType, keyType, indexToMap, values[i], map);
                    for (Object obj : object)
                    {
                        list.add(obj);
                    }
                }
            }
            else
            {
                list = getObjectList(entity, numberType, keyType, indexToMap, value, map);
            }
            JSONArray Array = JSONFactoryUtil.createJSONArray();
            JSONObject returnParentData = JSONFactoryUtil.createJSONObject();
            try
            {
                for (Object object : list)
                {
                    JSONObject listObj = UIHelper.getJSONObject(object);
                    listObj = getReturnObject(entity, listObj, currentObject, map);
                    Array.put(listObj);
                    // reflection ends
                    returnParentData.put(ENTITY_NAME.toString(), entity);
                    returnParentData.put(UPLOAD_VALUES.toString(), Array);
                }
            }
            catch (Exception e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
            return returnParentData;
        }
        return null;
    }


    /**
     * Retrieves the template JSONObject for a given entity. This template may define the
     * structure and default values for the entity's data representation.
     *
     * @param entity The entity for which the template is to be retrieved.
     * @return The template JSONObject for the specified entity.
     * @throws Exception If there is an error in retrieving the template.
     *
     * @AIGeneratedComment.
     */
    protected JSONObject getTemplate(String entity) throws Exception
    {
        if (entity == null)
        {
            throw new Exception("Upload data incorrect, missing : 'entity'");
        }
        Path templateFilePath = Paths.get(System.getenv("ASE_HOME"), "/tpl_files/" + StringUtils.lowerCase(entity) + ".tpl");
        return JSONFactoryUtil.createJSONObject(new String(Files.readAllBytes(templateFilePath), Charset.defaultCharset()));
    }


    /**
     * Constructs the return object for a given entity by merging information from a list
     * object and a template JSON object. This method may also use a map for additional
     * data filtering and manipulation during the merge process.
     *
     * @param entity The entity for which the return object is to be constructed.
     * @param listObj The JSON object containing the list data.
     * @param tplJsonObject The template JSON object to be merged with the list data.
     * @param map A map containing sets of strings used for additional filtering or data
     *            enrichment.
     * @return A JSONObject representing the merged result of the list and template
     *         objects.
     *
     * @AIGeneratedComment.
     */
    protected JSONObject getReturnObject(String entity, JSONObject listObj, JSONObject tplJsonObject, Map<String, Set<String>> map)
            throws ClassNotFoundException, NoSuchMethodException, SecurityException, IllegalAccessException, IllegalArgumentException,
            InvocationTargetException, SystemException
    {
        JSONObject fk_Mapping = tplJsonObject.getJSONObject(FK_MAPPING.toString());
        String keyIndex = fk_Mapping.getString(KEYNAME.toString());
        String entityIndex = fk_Mapping.getString(ENTITY_INDEX.toString());
        String indexToMap = null;
        if (!tplJsonObject.isNull(FK_CHILD.toString()))
        {
            JSONArray array = tplJsonObject.getJSONArray(FK_CHILD.toString());
            JSONArray returnArray = JSONFactoryUtil.createJSONArray();
            for (int i = 0; i < array.length(); i++)
            {
                JSONObject obj = array.getJSONObject(i);
                String entityToMap = null;
                String entityToRefer = obj.getString(ENTITY_REFER.toString());
                fk_Mapping = obj.getJSONObject(FK_MAPPING.toString());
                if (!obj.isNull(FK_MAPPING.toString()))
                {
                    entityToMap = fk_Mapping.getString(ENTITY_NAME.toString());
                    indexToMap = fk_Mapping.getString(MAPS_TO.toString());
                }
                JSONObject returnObject = getChildData(entity, entityToRefer, entityToMap, obj,
                        listObj.getString(UIHelper.firstCharectorToUpper(indexToMap)), map);
                if (returnObject != null && returnObject.length() > 0)
                {
                    returnArray.put(returnObject);
                }
            }
            if (returnArray.length() > 0 && !returnArray.isNull(0))
            {
                listObj.put(FK_CHILD.toString(), returnArray);
            }
        }
        else if (!tplJsonObject.isNull(FK_PARENT.toString()))
        {
            JSONArray parentArray = tplJsonObject.getJSONArray(FK_PARENT.toString());
            JSONArray parentReturnArray = JSONFactoryUtil.createJSONArray();
            for (int i = 0; i < parentArray.length(); i++)
            {
                JSONObject currObj = parentArray.getJSONObject(i);
                String parentEntity = currObj.getString(ENTITY_NAME.toString());
                if (!currObj.isNull(FK_MAPPING.toString()))
                {
                    fk_Mapping = currObj.getJSONObject(FK_MAPPING.toString());
                    keyIndex = fk_Mapping.getString(KEYNAME.toString());
                }
                JSONObject parentReturnObj = getParentData(parentEntity, currObj, listObj.getString(UIHelper.firstCharectorToUpper(keyIndex)), map);
                if (parentReturnObj != null && (parentReturnObj.length() > 0))
                {
                    parentReturnArray.put(parentReturnObj);
                }
            }
            if (parentReturnArray.length() > 0 && !parentReturnArray.isNull(0))
            {
                listObj.put(FK_PARENT.toString(), parentReturnArray);
            }
        }
        if (!tplJsonObject.isNull(PARENT_KEYS.toString()))
        {
            String[] parentKeys = tplJsonObject.getString(PARENT_KEYS.toString()).split(StringPool.COMMA);
            for (String s : parentKeys)
            {
                String[] entityKeyArray = s.split("\\.");
                listObj.remove(entityKeyArray[1]);
            }
            listObj.put("foreignKeys", tplJsonObject.getString(PARENT_KEYS.toString()));
        }
        if (!tplJsonObject.isNull("ManytoMany"))
        {
            listObj.put("ManytoMany", tplJsonObject.getJSONObject("ManytoMany"));
        }
        listObj.remove(CLASSNAME.toString());
        listObj.remove(entityIndex);
        listObj.remove("Original" + entityIndex);
        listObj.remove("PrimaryKey");
        listObj.remove("PrimaryKeyObj");
        return listObj;
    }


    /**
     * Retrieves a list of objects based on the specified criteria. This method is used to
     * collect data that matches a specific entity and type, which is then mapped and
     * filtered according to the provided keyType, mapsTo, and value parameters.
     *
     * @param entity The entity for which objects are to be retrieved.
     * @param type The type of objects to be retrieved.
     * @param keyType The key type used for mapping objects.
     * @param mapsTo The attribute to which the keyType maps.
     * @param value The value to be used for filtering the list.
     * @param map A map containing sets of strings used for additional filtering.
     * @return A list of objects matching the criteria.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    protected List<Object> getObjectList(String entity, String type, String keyType, String mapsTo, String value, Map<String, Set<String>> map)
            throws ClassNotFoundException
    {
        Object indexValue = null;
        if (entity.equals("BankTypes"))
        {
            value = value.split(StringPool.DASH)[0];
        }
        if (type.matches("int"))
        {
            indexValue = Integer.parseInt(value);
        }
        /**
         * Checks if the provided type matches the primitive data type 'long'.
         *
         * @AIGeneratedComment.
         */
        else if (type.matches("long"))
        {
            indexValue = Long.parseLong(value);
        }
        /**
         * Checks if the provided type is a String.
         *
         * @AIGeneratedComment.
         */
        else if (type.equals("String"))
        {
            indexValue = value.toString();
        }
        else
        {
            indexValue = Long.parseLong(value);
        }
        Criterion criteria = null;
        if (keyType.matches("composite"))
        {
            criteria = PropertyFactoryUtil.forName(("primaryKey." + mapsTo)).eq(indexValue);
        }
        else
        {
            criteria = PropertyFactoryUtil.forName(mapsTo).eq(indexValue);
        }
        DynamicQuery query = DynamicQueryFactoryUtil.forClass(Class.forName(getPackageName(entity)), this.getClass().getClassLoader());
        query.add(criteria);
        Method queryMethod = null;
        List<Object> object = new ArrayList<Object>();
        try
        {
            queryMethod = Class.forName(getServiceUtil(entity)).getDeclaredMethod("dynamicQuery", DynamicQuery.class);
            object = (List<Object>) queryMethod.invoke(null, query);
        }
        catch (NoSuchMethodException e)
        {
            log.warn("Error Occured no such method exist: " + e.getMessage());
        }
        catch (SecurityException e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        catch (IllegalAccessException e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        catch (IllegalArgumentException e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        catch (InvocationTargetException e)
        {
            log.error("Error occurred in invocation of target: " + e.getMessage());
        }
        if (entity.equals("ServiceOptions"))
        {
            ImportExportHook planserviceOptionHook = null;
            try
            {
                // TODO:CRM - check if the instance is getting initialized
                Class<?> c = Class.forName("com.alepo.se.crm.subscriber.importhook.PlanServiceOptionHook");
                Constructor<?> constructor = c.getConstructor();
                planserviceOptionHook = (ImportExportHook) constructor.newInstance();
                map = planserviceOptionHook.process(entity, object, map);
            }
            catch (InstantiationException e)
            {
                log.error(e);
                log.error("Error in instantiation: " + e.getMessage());
            }
            catch (IllegalAccessException e)
            {
                log.error(e);
                log.error("Error occurred: " + e.getMessage());
            }
            catch (IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e)
            {
                log.error("Error occurred: " + e.getMessage());
            }
        }
        return object;
    }
}
