/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.model.impl.BaseModelImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.portlet.ActionRequest;
import javax.portlet.PortletRequest;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;


/**
 * The class UIHelper is a user interface helper class containing utility methods
 * responsible for handling the presentation or user interface.
 * 
 */
public final class UIHelper
{

    /** The Constant PROBLE_SETTING_THE_PROPERTY. */
    private static final String PROBLE_SETTING_THE_PROPERTY = "problem setting the property ";
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(UIHelper.class);


    /**
     * Instantiates a new UI helper.
     */
    private UIHelper()
    {
    }


    /**
     * Returns the object.
     * 
     * @param portletRequest the portlet request
     * @param clas the clas
     * @return the object
     * @throws AlepoCustomException the alepo custom exception
     */
    public static Object getObject(PortletRequest portletRequest, Class<?> clas) throws AlepoCustomException
    {
        HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(portletRequest);
        return getObject(httpRequest, clas);
    }


    /**
     * Returns the object.
     * 
     * @param propertyMap the property map
     * @param clas the clas
     * @return the object
     * @throws AlepoCustomException the alepo custom exception
     */
    public static Object getObject(Map<String, Object> propertyMap, Class<?> clas) throws AlepoCustomException
    {
        Object object = null;
        try
        {
            object = clas.newInstance();
        }
        catch (Exception e)
        {
            _log.error(e.getMessage());
            return object;
        }
        Method[] methods = clas.getMethods();
        for (int i = 0; i < methods.length; i++)
        {
            String methodName = methods[i].getName();
            if (!methodName.startsWith(StringPoolExt.SET))
            {
                continue;
            }
            Class[] parameterTypes = methods[i].getParameterTypes();
            if (parameterTypes.length > 1)
            {
                continue;
            }
            String field = String.valueOf(methodName.charAt(3)).toLowerCase(Locale.getDefault()) + methodName.substring(4);
            String type = parameterTypes[0].getName();
            Object values = propertyMap.get(field);
            if (values != null)
            {
                if (values instanceof String[])
                {
                    setObject(type, methods[i], object, (String[]) values);
                }
                else
                {
                    if (values instanceof Date)
                    {
                        DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
                        values = dateFormat.format(values);
                    }
                    setObject(type, methods[i], object, String.valueOf(values));
                }
            }
        }
        return object;
    }


    /**
     * Returns the object based on type.
     * 
     * @param propertyMap the property map
     * @param clas the clas
     * @return the object by type
     * @throws AlepoCustomException the alepo custom exception
     * @throws NumberFormatException the number format exception
     * @throws IllegalArgumentException the illegal argument exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     */
    public static Object getObjectByType(Map<String, Object> propertyMap, Class<?> clas)
            throws AlepoCustomException, NumberFormatException, IllegalArgumentException, IllegalAccessException, InvocationTargetException
    {
        return getObject(propertyMap, clas);
    }


    /**
     * Sets the object.
     * 
     * @param type the type
     * @param method the method
     * @param object the object
     * @param values the values
     * @throws AlepoCustomException the alepo custom exception
     */
    private static void setObject(String type, Method method, Object object, String values) throws AlepoCustomException
    {
        String[] valuesArray = new String[1];
        valuesArray[0] = values;
        setObject(type, method, object, valuesArray);
    }


    /**
     * Returns the object.
     * 
     * @param httpRequest the http request
     * @param clas the clas
     * @return the object
     * @throws AlepoCustomException the alepo custom exception
     */
    public static Object getObject(HttpServletRequest httpRequest, Class clas) throws AlepoCustomException
    {
        Object object = null;
        try
        {
            object = clas.newInstance();
        }
        catch (Exception e)
        {
            _log.error(e.getMessage());
            return object;
        }
        Method[] methods = clas.getMethods();
        for (int i = 0; i < methods.length; i++)
        {
            String methodName = methods[i].getName();
            if (!methodName.startsWith(StringPoolExt.SET))
            {
                continue;
            }
            Class[] parameterTypes = methods[i].getParameterTypes();
            if (parameterTypes.length > 1)
            {
                continue;
            }
            String field = String.valueOf(methodName.charAt(3)).toLowerCase(Locale.getDefault()) + methodName.substring(4);
            String type = parameterTypes[0].getName();
            String[] values = httpRequest.getParameterValues(field);
            setObject(type, methods[i], object, values);
        }
        return object;
    }


    /**
     * Sets the object.
     * 
     * @param type the type
     * @param method the method
     * @param object the object
     * @param values the values
     * @throws AlepoCustomException the alepo custom exception
     */
    private static void setObject(String type, Method method, Object object, String[] values) throws AlepoCustomException
    {
        if (values == null)
        {
            return;
        }
        String value = values[0];
        try
        {
            if (StringUtils.isEmpty(value) || StringPool.NULL.equalsIgnoreCase(value))
            {
                return;
            }
            else if (value.startsWith("[ip]"))
            {
                value = value.replace("[ip]", StringPool.BLANK);
                value = String.valueOf(CommonUtils.getInstance().convertStringIntoInt(value));
            }
            if (type.equals(StringPoolExt.INT) || type.equals(Integer.class.getName()))
            {
                if (values.length >= 2)
                {
                    method.invoke(object, new Object[]{GetterUtil.getInteger(values[1])});
                }
                else
                {
                    method.invoke(object, new Object[]{GetterUtil.getInteger(value)});
                }
            }
            else if (type.equals(StringPoolExt.LONG) || type.equals(Long.class.getName()))
            {
                method.invoke(object, new Object[]{GetterUtil.getLong(value)});
            }
            else if (type.equals(StringPoolExt.BOOLEAN) || type.equals(Boolean.class.getName()))
            {
                method.invoke(object, new Object[]{GetterUtil.getBoolean(value)});
            }
            else if (type.equals(StringPoolExt.FLOAT) || type.equals(Float.class.getName()))
            {
                method.invoke(object, new Object[]{GetterUtil.getFloat(value)});
            }
            else if (type.equals(StringPoolExt.DOUBLE) || type.equals(Double.class.getName()))
            {
                method.invoke(object, new Object[]{GetterUtil.getDouble(value)});
            }
            else if (type.equals(Date.class.getName()))
            {
                try
                {
                    method.invoke(object, new Object[]{AjaxHelper.convertStringToDate(value)});
                }
                catch (Exception e)
                {
                    _log.debug(e.getMessage(), e);
                }
            }
            else if (type.endsWith("PK"))
            {
                Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
                Class<?> appClass = appBundle.loadClass(type);
                method.invoke(object, AjaxHelper.getValueByType(appClass, values[0]));
            }
            else
            { // String
                method.invoke(object, new Object[]{getInvocationStringFromValues(values)});
            }
        }
        catch (RuntimeException e)
        {
            _log.info(e.getMessage());
            _log.debug(e);
            throw new AlepoCustomException(StringPool.BLANK, BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, e,
                    method.getName().replaceFirst(StringPoolExt.SET, StringPool.BLANK), value);
        }
        catch (Exception e)
        {
            _log.info(e.getMessage());
            _log.debug(e);
            if (e.getCause() instanceof AlepoRollBackException)
            {
                AlepoRollBackException rollbackException = (AlepoRollBackException) e.getCause();
                throw new AlepoCustomException(rollbackException);
            }
            throw new AlepoCustomException(StringPool.BLANK, BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, e,
                    method.getName().replaceFirst(StringPoolExt.SET, StringPool.BLANK), value);
        }
    }


    /**
     * Returns the invocation string from value.
     *
     * @param values the values
     * @return the invocation string from values
     */
    private static String getInvocationStringFromValues(String[] values)
    {
        return StringUtils.join(values, StringPool.COMMA).trim();
    }


    /**
     * Copies the bean.
     * 
     * @param destBean destination to copy the bean.
     * @param sourceBean Source from the bean to be copied.
     * @param copyArgs the arguments to be copied.
     */
    public static void copyBean(Object destBean, Object sourceBean, String[] copyArgs)
    {
        if (sourceBean != null)
        {
            // clone not null data to dest bean from source bean
            Map<String, Method> methods = getGetterMethodsFromObject(sourceBean);
            Iterator<String> iter = methods.keySet().iterator();
            while (iter.hasNext())
            {
                Method m = methods.get(iter.next());
                String fieldName = m.getName();
                fieldName = firstCharectorToLower(m.getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                try
                {
                    setBeanProperties(destBean, sourceBean, fieldName, true);
                }
                catch (IllegalArgumentException ie)
                {
                    _log.trace(PROBLE_SETTING_THE_PROPERTY + fieldName + " " + ie.getMessage());
                }
                catch (Exception e)
                {
                    _log.trace(PROBLE_SETTING_THE_PROPERTY + fieldName + " " + e.getMessage());
                }
            }
            // non context values copying done....
            List<String> argumentList = Arrays.asList(copyArgs).stream().filter(item -> {
                return methods.containsKey(item);
            }).collect(Collectors.toList());
            for (int i = 0; i < argumentList.size(); i++)
            {
                String fieldName = argumentList.get(i);
                Method m = methods.get(fieldName);
                if (m != null)
                {
                    fieldName = firstCharectorToLower(m.getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                }
                try
                {
                    setBeanProperties(destBean, sourceBean, fieldName, false);
                }
                catch (Exception e)
                {
                    _log.trace(PROBLE_SETTING_THE_PROPERTY + fieldName + StringPool.SPACE + e.getMessage());
                }
            }
        }
    }


    /**
     * Sets the bean properties.
     *
     * @param destBean the dest bean
     * @param sourceBean the source bean
     * @param fieldName the field name
     * @param blankValueCheck the blank value check
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
     */
    private static void setBeanProperties(Object destBean, Object sourceBean, String fieldName, boolean blankValueCheck)
            throws IllegalAccessException, InvocationTargetException, NoSuchMethodException, AlepoCustomException
    {
        Class<?> cls = PropertyUtils.getPropertyType(sourceBean, fieldName);
        if (cls.getName().endsWith("Date"))
        {
            String dateValue = getValue(sourceBean, fieldName);
            Date fieldValue = null;
            if (dateValue != null)
            {
                fieldValue = AjaxHelper.convertStringToDate(dateValue);
            }
            if (blankValueCheck && fieldValue != null)
            {
                BeanUtils.setProperty(destBean, fieldName, fieldValue);
            }
            else if (!blankValueCheck)
            {
                BeanUtils.setProperty(destBean, fieldName, fieldValue);
            }
        }
        else
        {
            Object fieldValue = BeanUtils.getProperty(sourceBean, fieldName);
            if (blankValueCheck)
            {
                if (fieldValue != null && !String.valueOf(fieldValue).equals(StringPool.BLANK) && !"0".equals(String.valueOf(fieldValue))
                        && !"0.0".equals(String.valueOf(fieldValue)) && !"true".equals(String.valueOf(fieldValue))
                        && !"false".equals(String.valueOf(fieldValue)) && !"null".equals(String.valueOf(fieldValue)))
                {
                    BeanUtils.setProperty(destBean, fieldName, fieldValue);
                }
            }
            else
            {
                BeanUtils.setProperty(destBean, fieldName, fieldValue);
            }
        }
    }


    /**
     * Copies the field into bean.
     * 
     * @param destBean the dest bean
     * @param sourceFieldName the source field name
     * @param sourceFieldValue the source field value
     */
    public static void copyFieldIntoBean(Object destBean, String sourceFieldName, String sourceFieldValue)
    {
        if (destBean != null)
        {
            try
            {
                Class<?> fieldClass = PropertyUtils.getPropertyType(destBean, sourceFieldName);
                if (fieldClass.getName().endsWith("Date"))
                {
                    String dateValue = getValue(destBean, sourceFieldName);
                    Date fieldValue = AjaxHelper.convertStringToDate(dateValue);
                    if (fieldValue != null)
                    {
                        BeanUtils.setProperty(destBean, sourceFieldName, fieldValue);
                    }
                }
                else
                {
                    Object fieldValue = AjaxHelper.getValueByType(fieldClass, sourceFieldValue);
                    BeanUtils.setProperty(destBean, sourceFieldName, fieldValue);
                }
            }
            catch (Exception e)
            {
                _log.error(PROBLE_SETTING_THE_PROPERTY + sourceFieldName + " " + e.getMessage());
            }
        }
    }


    /**
     * Copies the bean.
     * 
     * @param destBean the dest bean
     * @param sourceBean the source bean
     * @param portletRequest the portlet request
     * @throws Exception the exception
     */
    public static void copyBean(Object destBean, Object sourceBean, PortletRequest portletRequest) throws Exception
    {
        HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(portletRequest);
        copyBean(destBean, sourceBean, httpRequest, null);
    }


    /**
     * Copies the bean.
     * 
     * @param destBean the dest bean
     * @param sourceBean the source bean
     * @param httpRequest the http request
     * @throws Exception the exception
     */
    public static void copyBean(Object destBean, Object sourceBean, HttpServletRequest httpRequest) throws Exception
    {
        copyBean(destBean, sourceBean, httpRequest, null);
    }


    /**
     * Copies the bean.
     *
     * @param destBean destination to copy the bean.
     * @param sourceBean Source from the bean to be copied.
     * @param httpReq the request to be handled.
     * @param entityNameArg the entity name arg
     * @throws Exception the exception
     */
    public static void copyBean(Object destBean, Object sourceBean, HttpServletRequest httpReq, String entityNameArg) throws Exception
    {
        List<String> argList = new ArrayList<String>();
        String entityName = GetterUtil.getString(entityNameArg, StringPool.BLANK);
        Method[] methods = sourceBean.getClass().getMethods();
        for (int i = 0; i < methods.length; i++)
        {
            String methodName = methods[i].getName();
            if (!methodName.startsWith(StringPoolExt.SET))
            {
                continue;
            }
            String fieldName = String.valueOf(methodName.charAt(3)).toLowerCase(Locale.getDefault()) + methodName.substring(4);
            Class<?> type = PropertyUtils.getPropertyType(sourceBean, fieldName);
            if (type == null)
            {
                continue;
            }
            else
            {
                String[] values = httpReq.getParameterValues(entityName + fieldName);
                if (values != null && values.length > 0)
                {
                    argList.add(fieldName);
                }
            }
        }
        String[] copyArgs = new String[argList.size()];
        argList.toArray(copyArgs);
        copyBean(destBean, sourceBean, copyArgs);
    }


    /**
     * Returns the value of a particular field from bean.
     * 
     * @param obj the object from which value to be fetched
     * @param field the field name that have setter method in the bean.
     * @return value which is there in the bean.
     * 
     */
    public static String getValue(Object obj, String field)
    {
        return invokeMethod(obj, field);
    }


    public static Object getValue(Object obj, String field, boolean castToString)
    {
        return invokeMethod(obj, field, castToString);
    }


    /**
     * 
     * Converts the first letter of string to upper case.
     * 
     * @param str the string to be modified.
     * @return String
     * 
     */
    public static String firstCharectorToUpper(String str)
    {
        if (str == null || str.equals(StringPool.BLANK))
        {
            return str;
        }
        return str.substring(0, 1).toUpperCase(Locale.getDefault()) + str.substring(1);
    }


    /**
     * Converts the first character to lower case.
     * 
     * @param str the str
     * @return the string
     */
    public static String firstCharectorToLower(String str)
    {
        if (str == null || str.equals(StringPool.BLANK))
        {
            return str;
        }
        return str.substring(0, 1).toLowerCase(Locale.getDefault()) + str.substring(1);
    }


    /**
     * Returns the getter method from object.
     * 
     * @param obj the obj
     * @return the getter methods from object
     */
    public static Map<String, Method> getGetterMethodsFromObject(Object obj)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = obj.getClass().getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            if (mth[i].getName().startsWith(StringPoolExt.GET) && !mth[i].getName().equalsIgnoreCase("getExpandoBridge")
                    && !mth[i].getName().startsWith("getAttribute") && !mth[i].getName().startsWith("getColumn")
                    && !mth[i].getName().equalsIgnoreCase("getModelAttributes") && !mth[i].getName().equalsIgnoreCase("getPrimaryKeyObj")
                    && !mth[i].getName().equalsIgnoreCase("getClass") && !mth[i].getName().equalsIgnoreCase("getModelClass")
                    && !mth[i].getName().equalsIgnoreCase("getEnc"))
            {
                String columnName = mth[i].getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Returns the getter method from object which do not contains the string passed.
     * 
     * @param obj the obj
     * @param String the methodNameNotContains
     * @return the getter methods from object
     */
    public static Map<String, Method> getGetterMethodsFromObject(Object obj, String methodNameNotContains)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = obj.getClass().getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            String methodName = mth[i].getName();
            if (methodName.startsWith(StringPoolExt.GET) && !methodName.equalsIgnoreCase("getExpandoBridge"))
            {
                if (methodName.contains(methodNameNotContains))
                {
                    continue;
                }
                String columnName = methodName.replaceFirst(StringPoolExt.GET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods;
    }


    /**
     * Returns the method.
     * 
     * @param clas the clas
     * @param coulmnName the coulmn name
     * @return the method
     */
    public static Method getMethod(Class<?> clas, String coulmnName)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = clas.getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            if (mth[i].getName().startsWith("get"))
            {
                String columnName = mth[i].getName().replaceFirst("get", "").toUpperCase(Locale.getDefault());
                methods.put(columnName, mth[i]);
            }
        }
        return methods.get(coulmnName.toUpperCase(Locale.getDefault()));
    }


    /**
     * Invokes the method.
     * 
     * @param obj the obj
     * @param coulmnName the coulmn name
     * @return the string
     */
    public static Object invokeMethod(Object obj, String coulmnName, boolean castToString)
    {
        try
        {
            Map<String, Method> methods = getGetterMethodsFromObject(obj);
            if (methods.get(coulmnName.toUpperCase(Locale.getDefault())).invoke(obj) == null)
            {
                return null;
            }
            Object returnVal = methods.get(coulmnName.toUpperCase(Locale.getDefault())).invoke(obj);
            if (!castToString)
            {
                return returnVal;
            }
            String returnType = methods.get(coulmnName.toUpperCase(Locale.getDefault())).getReturnType().getName();
            if (returnType.equals(Date.class.getName()))
            {
                returnVal = AjaxHelper.formatDate((Date) returnVal);
            } 
            else if (returnType.equals("double") || returnType.equals(Double.class.getName())) {
                DecimalFormat formatter = new DecimalFormat("#.####");
                returnVal =  formatter.format(returnVal);
            }
            if (returnVal == null)
            {
                return null;
            }
            return String.valueOf(returnVal);
        }
        catch (Exception e)
        {
            _log.debug("Failed to invoke method for column [" + coulmnName + "] on object [" + obj + "] :" + e.getMessage());
            _log.trace(e);
            return null;
        }
    }


    /**
     * Invokes the method.
     * 
     * @param obj the obj
     * @param coulmnName the coulmn name
     * @return the string
     */
    public static String invokeMethod(Object obj, String coulmnName)
    {
        return (String) invokeMethod(obj, coulmnName, true);
    }


    /**
     * Returns the map.
     * 
     * @param o the o
     * @return the map
     * @throws Exception the exception
     */
    public static Map<String, Object> getObjectPropertiesAsMap(Object o) throws Exception
    {
        Map<String, Object> modelMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            BaseModel<?> model = (BaseModel<?>) o;
            modelMap.putAll(model.getModelAttributes());
            return modelMap;
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /**
     * Returns the JSON object.
     *
     * @param entity the entity
     * @return the JSON object
     */
    public static JSONObject getJSONObject(Object entity)
    {
        if (entity instanceof Map)
        {
            return getJSONObjectFromMap(entity);
        }
        else if (entity instanceof List)
        {
            return getJSONObjectFromList(entity);
        }
        else
        {
            return getEntityJSONObject(entity);
        }
    }


    /**
     * Returns the JSON object from list.
     *
     * @param entity the entity
     * @return the JSON object from list
     */
    private static JSONObject getJSONObjectFromList(Object entity)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        List<Object> entityList = new ArrayList<Object>((List) entity);
        JSONArray array = JSONFactoryUtil.createJSONArray();
        String entityObjectName = null;
        for (Object entityObj : entityList)
        {
            if (entityObj instanceof String)
            {
                array.put(String.valueOf(entityObj));
            }
            else
            {
                array.put(getEntityJSONObject(entityObj));
            }
            entityObjectName = entityObj.getClass().getInterfaces()[0].getSimpleName();
        }
        object.put(entityObjectName, array);
        return object;
    }


    /**
     * Returns the JSON object from map.
     *
     * @param entity the entity
     * @return the JSON object from map
     */
    private static JSONObject getJSONObjectFromMap(Object entity)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        HashMap<String, Object> entityDataMap = new HashMap<String, Object>((Map) entity);
        for (Map.Entry<String, Object> entry : entityDataMap.entrySet())
        {
            Object o = entry.getValue();
            if (o instanceof Object[])
            {
                Object[] objArray = (Object[]) o;
                JSONArray array = JSONFactoryUtil.createJSONArray();
                for (Object obj : objArray)
                {
                    if (obj instanceof Map || obj instanceof List)
                    {
                        array.put(getJSONObject(obj));
                    }
                    else
                    {
                        array.put(String.valueOf(obj));
                    }
                }
                object.put(entry.getKey(), array);
            }
            else
            {
                if (entry.getValue() instanceof Map || entry.getValue() instanceof List)
                {
                    object.put(entry.getKey(), getJSONObject(entry.getValue()));
                }
                else
                {
                    if (entry.getValue() instanceof BaseModelImpl<?>)
                    {
                        object.put(entry.getKey(), getEntityJSONObject(entry.getValue()));
                    }
                    else
                    {
                        object.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
        return object;
    }


    /**
     * Returns the entity JSON object.
     * 
     * @param entityObject the entity object
     * @return the entity json object
     */
    private static JSONObject getEntityJSONObject(Object entityObject)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        Method[] methods = entityObject.getClass().getMethods();
        for (Method m : methods)
        {
            String fieldName = m.getName();
            if (m.getName().startsWith(StringPoolExt.GET) && !fieldName.equalsIgnoreCase("getExpandoBridge"))
            {
                try
                {
                    fieldName = firstCharectorToUpper(m.getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                    Object fieldValue = m.invoke(entityObject);
                    if (fieldValue == null)
                    {
                        object.put(fieldName, StringPool.BLANK);
                    }
                    else
                    {
                        object.put(fieldName, String.valueOf(fieldValue));
                    }
                }
                catch (RuntimeException ex)
                {
                    object.put(fieldName, StringPool.BLANK);
                }
                catch (Exception ex)
                {
                    object.put(fieldName, StringPool.BLANK);
                }
            }
        }
        return object;
    }


    /**
     * Returns the entity impl.
     * 
     * @param entity the entity
     * @return the class
     * @throws ClassNotFoundException the class not found exception
     */
    public static Class<?> returnEntityIMPL(Class<?> entity) throws ClassNotFoundException
    {
        String implClass = entity.getPackage().getName() + ".impl." + entity.getSimpleName() + "Impl";
        Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
        Class<?> appClass = appBundle.loadClass(implClass);
        return appClass;
    }


    /**
     * Returns the entity util.
     * 
     * @param entity the entity
     * @return the class
     * @throws ClassNotFoundException the class not found exception
     */
    public static Class<?> returnEntityUTIL(Class<?> entity) throws ClassNotFoundException
    {
        Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
        Class<?> localServiceUtil = appBundle
                .loadClass(AjaxHelper.getServicePackage(entity.getPackage().getName()) + entity.getSimpleName() + "LocalServiceUtil");
        return localServiceUtil;
    }


    /**
     * Returns the string value.
     *
     * @param request the request
     * @param param the param
     * @return the string values
     */
    public static String[] getStringValues(ActionRequest request, String param)
    {
        Map<String, String[]> keyparamMap = request.getParameterMap();
        if (keyparamMap.containsKey(param))
        {
            return keyparamMap.get(param);
        }
        else if (keyparamMap.containsKey(param + "[]"))
        {
            return keyparamMap.get(param + "[]");
        }
        else
        {
            return new String[0];
        }
    }


    /**
     * Returns the string value.
     *
     * @param request the request
     * @param param the param
     * @param defaultValue the default value
     * @return the string values
     */
    public static String[] getStringValues(ActionRequest request, String param, String[] defaultValue)
    {
        return getStringValues(request.getParameterValues(param), defaultValue);
    }


    /**
     * Returns the string value.
     *
     * @param parameterValues the parameter values
     * @param defaultValue the default value
     * @return the string values
     */
    private static String[] getStringValues(String[] parameterValues, String[] defaultValue)
    {
        if (parameterValues == null && defaultValue == null)
        {
            return new String[0];
        }
        else if (parameterValues == null && defaultValue != null)
        {
            return defaultValue;
        }
        return parameterValues;
    }


    // TODO
    /*
     * public static Object convertXMLToObject(String className, String xmlString) throws
     * UnsupportedEncodingException { try { Class clazz = xyz_deprecated(className);
     * JAXBContext context = JAXBContext.newInstance(clazz); Unmarshaller un =
     * context.createUnmarshaller(); InputStream stream = new
     * ByteArrayInputStream(xmlString.getBytes("UTF-8")); return un.unmarshal(stream); }
     * catch (JAXBException | ClassNotFoundException e) { _log.error(e);
     * _log.debug("Error Occurred while unmarshalling ....." + e.getMessage()); return
     * null; } }
     */
    public static String getNonNullStringValue(Object string)
    {
        return string == null ? StringPool.BLANK : GetterUtil.getString(String.valueOf(string));
    }


    /**
     * 
     * @param name
     * @param checkList
     * @return
     */
    public static boolean isInList(String name, String[] checkList)
    {
        boolean exists = false;
        for (int i = 0; i < checkList.length; i++)
        {
            if (name.equals(checkList[i]))
            {
                exists = true;
                break;
            }
        }
        return exists;
    }


    public static String[] getStringValues(Map<String, Object> keyparamMap, String param)
    {
        if (keyparamMap.containsKey(param))
        {
            return Arrays.stream(String.valueOf(keyparamMap.get(param)).split(StringPoolExt.COMMA)).toArray(String[]::new);
        }
        else if (keyparamMap.containsKey(param + "[]"))
        {
            return Arrays.stream(String.valueOf(keyparamMap.get(param + "[]")).split(StringPoolExt.COMMA)).toArray(String[]::new);
        }
        else
        {
            return new String[0];
        }
    }


    public static Class<?> returnEntityModelIMPL(Class<?> entity) throws ClassNotFoundException
    {
        String implClass = entity.getPackage().getName() + ".impl." + entity.getSimpleName() + "ModelImpl";
        Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
        Class<?> appClass = appBundle.loadClass(implClass);
        return appClass;
    }


    public static Map<String, Object> convertPojoObjectToMap(Object obj)
    {
        Map<String, Object> result = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        // Get all methods of the object's class
        Method[] methods = obj.getClass().getMethods();
        for (Method method : methods)
        {
            try
            {
                // Check if the method is a getter method (starts with "get" and has no
                // parameters)
                if (method.getName().startsWith(StringPoolExt.GET) && method.getParameterCount() == 0)
                {
                    // Extract the property name from the method name
                    String propertyName = method.getName().substring(3); // Remove "get"
                    propertyName = Character.toLowerCase(propertyName.charAt(0)) + propertyName.substring(1);
                    // Invoke the getter method to get the property value
                    Object propertyValue = method.invoke(obj);
                    // Add the property name and value to the result map
                    result.put(propertyName, propertyValue);
                }
            }
            catch (Exception e)
            {
                _log.warn("Error occurred while getting value: " + e.getMessage());
            }
        }
        return result;
    }
}
