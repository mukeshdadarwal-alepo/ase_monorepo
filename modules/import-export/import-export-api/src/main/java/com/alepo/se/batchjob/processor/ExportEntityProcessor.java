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


public class ExportEntityProcessor extends GenericEntityRequest
{

    private static Log log = LogFactoryUtil.getLog(ExportEntityProcessor.class);


    public ExportEntityProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }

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


    protected String getPackageName(String entity)
    {
        return "com.alepo.product.ase.model." + entity;
    }


    protected String getServiceUtil(String entity)
    {
        return "com.alepo.product.ase.service." + entity + "LocalServiceUtil";
    }


    protected String getMethodName(String entity)
    {
        return "get" + entity;
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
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
                log.error("Error occurred: "+e.getMessage());
            }
            catch (Exception e)
            {
                log.error("Error occurred: "+e.getMessage());
            }
            if (!map.isEmpty())
            {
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
            log.error("Error occurred: "+e.getMessage());
        }
        return jsonObj;
    }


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


    private JSONObject getChildData(String entity, String entityToRefer, String entityToMap, JSONObject currentObject, String value,
            Map<String, Set<String>> map) throws ClassNotFoundException, NoSuchMethodException, SecurityException, IllegalAccessException,
            IllegalArgumentException, InvocationTargetException, SystemException
    {
        JSONObject fkMapping = currentObject.getJSONObject(FK_MAPPING.toString());
        String keyIndex = fkMapping.getString(KEYNAME.toString());
        String indexToMap = fkMapping.getString(MAPS_TO.toString());
        String type = fkMapping.getString(NUMTYPE.toString());
        String keyType = fkMapping.getString(PRIMARY_KEY_TYPE.toString());
        // TODO Auto-generated method stub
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
                                log.error("Error occurred: "+e.getMessage());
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
                log.error("Error occurred: "+e.getMessage());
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
                log.error("Error occurred: "+e.getMessage());();
            }
            return returnParentData;
        }
        return null;
    }


    protected JSONObject getTemplate(String entity) throws Exception
    {
        if (entity == null)
        {
            throw new Exception("Upload data incorrect, missing : 'entity'");
        }
        Path templateFilePath = Paths.get(System.getenv("ASE_HOME"), "/tpl_files/" + StringUtils.lowerCase(entity) + ".tpl");
        return JSONFactoryUtil.createJSONObject(new String(Files.readAllBytes(templateFilePath), Charset.defaultCharset()));
    }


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
        else if (type.matches("long"))
        {
            indexValue = Long.parseLong(value);
        }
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
            // TODO Auto-generated catch block
            log.warn("Error Occured no such method exist: "+e.getMessage());
        }
        catch (SecurityException e)
        {
            // TODO Auto-generated catch block
            log.error("Error occurred: "+e.getMessage());
        }
        catch (IllegalAccessException e)
        {
            // TODO Auto-generated catch block
            log.error("Error occurred: "+e.getMessage());
        }
        catch (IllegalArgumentException e)
        {
            // TODO Auto-generated catch block
            log.error("Error occurred: "+e.getMessage());
        }
        catch (InvocationTargetException e)
        {
            // TODO Auto-generated catch block
            log.error("Error occurred in invocation of target: "+e.getMessage());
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
                log.error("Error in instantiation: "+e.getMessage());
            }
            catch (IllegalAccessException e)
            {
                log.error(e);
                log.error("Error occurred: "+e.getMessage());
            }
            catch (IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e)
            {
                log.error("Error occurred: "+e.getMessage());
            }
        }
        return object;
    }
}
