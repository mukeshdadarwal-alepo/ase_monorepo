package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.stream.Collectors;

import javax.portlet.ActionRequest;
import javax.portlet.PortletRequest;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;


/**
 * UIHelper is a utility class providing methods to handle common UI-related tasks such as
 * retrieving and setting values on objects from requests or property maps. It is designed
 * to simplify interactions with the user interface layer by abstracting the underlying
 * details of data conversion and object manipulation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class UIHelper
{

    private static final String PROBLE_SETTING_THE_PROPERTY = "problem setting the property ";
    private static Log _log = LogFactoryUtil.getLog(UIHelper.class);
    //
    private static final List<String> EXCLUDED_METHODS = Arrays.asList("getAttributeGetterFunctions", "getAttributeSetterBiConsumers",
            "getModelAttributes", "getModelClass", "getModelClassName", "getExpandoBridge", "getModelAttributes", "getPrimaryKeyObj", "getClass",
            "getColumnOriginalValue", "getColumnValue", "getEnc", "getColumnBitmask");
    //
    private static final List<String> EXCLUDED_SETTER_METHODS = Arrays.asList("setAttributeGetterFunctions", "setAttributeSetterBiConsumers",
            "setModelAttributes", "setModelClass", "setModelClassName", "setExpandoBridge", "setPrimaryKeyObj", "setClass", "setColumnOriginalValue",
            "setColumnValue", "setEnc", "setColumnBitmask");

    // Performance optimization: Cache for method maps to avoid repeated reflection
    private static final Map<Class<?>, Map<String, Method>> METHOD_CACHE = new ConcurrentHashMap<>();
    private static final Map<Class<?>, Map<String, Method>> OPTIMIZED_GETTER_CACHE = new ConcurrentHashMap<>();

    // Cache size limit to prevent memory issues
    private static final int MAX_CACHE_SIZE = 1000;

    // HashSet for faster lookup than List.contains()
    private static final Set<String> EXCLUDED_METHODS_SET = new HashSet<>(EXCLUDED_METHODS);
    private static final Set<String> EXCLUDED_SETTER_METHODS_SET = new HashSet<>(EXCLUDED_SETTER_METHODS);


    /**
     * Private constructor to prevent instantiation of this utility class.
     *
     * @AIGeneratedComment.
     */
    private UIHelper()
    {
    }


    /**
     * Retrieves an object of the specified class from the portlet request. It uses the
     * request parameters to populate the fields of the object.
     *
     * @param portletRequest The PortletRequest containing the parameters to populate the
     *            object.
     * @param clas The class type of the object to be retrieved.
     * @throws AlepoCustomException if there is an error during object retrieval or field
     *             population.
     *
     * @AIGeneratedComment.
     */
    public static Object getObject(PortletRequest portletRequest, Class<?> clas) throws AlepoCustomException
    {
        HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(portletRequest);
        return getObject(httpRequest, clas);
    }


    /**
     * Retrieves an object of the specified class from a map of properties. It uses the
     * map entries to populate the fields of the object.
     *
     * @param propertyMap The map containing the properties to populate the object.
     * @param clas The class type of the object to be retrieved.
     * @throws AlepoCustomException if there is an error during object retrieval or field
     *             population.
     *
     * @AIGeneratedComment.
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
     * Creates an instance of the specified class and populates its fields with values
     * from the property map. The keys in the property map should correspond to the field
     * names of the class.
     *
     * @param propertyMap A map containing the properties to set on the object's fields.
     * @param clas The class type of the object to be created and populated.
     * @throws AlepoCustomException if there is an error during object creation or field
     *             population.
     *
     * @AIGeneratedComment.
     */
    public static Object getObjectByType(Map<String, Object> propertyMap, Class<?> clas) throws AlepoCustomException
    {
        try
        {
            return getObject(propertyMap, clas);
        }
        catch (RuntimeException e)
        {
            throw new AlepoCustomException("getObjectByType", BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
    }


    /**
     * Sets the value on the given object's field as determined by the method parameter
     * using a single string value. The method is assumed to be a setter method
     * corresponding to the field that needs to be updated. The value is converted from
     * String to the appropriate type before being set.
     *
     * @param type The type of the field to which the value needs to be set.
     * @param method The setter method to be invoked on the object.
     * @param object The object on which the setter method is to be invoked.
     * @param values The string containing the value to be set on the object's field.
     * @throws AlepoCustomException if there is any error during the method invocation or
     *             type conversion.
     *
     * @AIGeneratedComment.
     */
    private static void setObject(String type, Method method, Object object, String values) throws AlepoCustomException
    {
        String[] valuesArray = new String[1];
        valuesArray[0] = values;
        setObject(type, method, object, valuesArray);
    }


    /**
     * Retrieves an object of the specified class from the HTTP request. It uses the
     * request parameters to populate the fields of the object.
     *
     * @param httpRequest The HttpServletRequest containing the parameters to populate the
     *            object.
     * @param clas The class type of the object to be retrieved.
     * @throws AlepoCustomException if there is an error during object retrieval or field
     *             population.
     *
     * @AIGeneratedComment.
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
     * Sets the value on the given object's field as determined by the method parameter.
     * The method is assumed to be a setter method corresponding to the field that needs
     * to be updated. The values are converted from String array to the appropriate type
     * before being set.
     *
     * @param type The type of the field to which the values need to be set.
     * @param method The setter method to be invoked on the object.
     * @param object The object on which the setter method is to be invoked.
     * @param values The string array containing the values to be set on the object's
     *            field.
     * @throws AlepoCustomException if there is any error during the method invocation or
     *             type conversion.
     *
     * @AIGeneratedComment.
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
            {
                // String
                method.invoke(object, new Object[]{getInvocationStringFromValues(values)});
            }
        }
        catch (RuntimeException e)
        {
            _log.warn(e.getMessage());
            throw new AlepoCustomException(StringPool.BLANK, BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, e,
                    method.getName().replaceFirst(StringPoolExt.SET, StringPool.BLANK), value);
        }
        catch (ClassNotFoundException | IllegalAccessException | InvocationTargetException e)
        {
            _log.warn("Error occurred" + e.getMessage());
            throw new AlepoCustomException(StringPool.BLANK, BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, e,
                    method.getName().replaceFirst(StringPoolExt.SET, StringPool.BLANK), value);
        }
    }


    /**
     * Constructs a string representation of an invocation using an array of values. This
     * method is private and typically used to generate log or error messages.
     *
     * @param values The array of strings representing the values to be included in the
     *            invocation string.
     * @return A string representing the invocation, constructed from the provided values.
     *
     * @AIGeneratedComment.
     */
    private static String getInvocationStringFromValues(String[] values)
    {
        return StringUtils.join(values, StringPool.COMMA).trim();
    }


    /**
     * Copies properties from the source bean to the destination bean based on a list of
     * property names. This allows selective copying of properties.
     *
     * @param destBean The bean into which the properties are to be copied.
     * @param sourceBean The source bean from which the properties are to be copied.
     * @param copyArgs An array of strings representing the property names to be copied.
     *
     * @AIGeneratedComment.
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
                String methodName = m.getName();
                methodName = firstCharectorToLower(methodName.replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                try
                {
                    setBeanProperties(destBean, sourceBean, methodName, true);
                }
                catch (IllegalArgumentException ie)
                {
                    _log.trace(PROBLE_SETTING_THE_PROPERTY + methodName + " " + ie.getMessage());
                }
                catch (Exception e)
                {
                    _log.trace(PROBLE_SETTING_THE_PROPERTY + methodName + " " + e.getMessage());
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
     * Sets the properties of the destination bean from the source bean based on the given
     * field name. If blankValueCheck is true, it avoids copying blank values. This method
     * is private and used internally by other bean copying methods.
     *
     * @param destBean The bean into which the properties are to be set.
     * @param sourceBean The source bean from which the properties are to be copied.
     * @param fieldName The field name that is to be copied.
     * @param blankValueCheck If true, blank values are not copied over to the destination
     *            bean.
     *
     * @AIGeneratedComment.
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
                BeanUtilsBean.getInstance().getConvertUtils().register(false, false, 0);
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
     * Copies a specific field value into a property of the destination bean. If the
     * property does not exist or is not writable, the operation is skipped.
     *
     * @param destBean The bean into which the value is to be copied.
     * @param sourceFieldName The name of the source field.
     * @param sourceFieldValue The value to be copied into the destination bean's
     *            property.
     *
     * @AIGeneratedComment.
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
     * Copies properties from one bean to another using the data provided in a
     * PortletRequest. This is useful for portlet environments where form data needs to be
     * transferred to a data object. An exception is thrown if the copying fails.
     *
     * @param destBean The target bean onto which properties should be copied.
     * @param sourceBean The source bean from which properties are to be copied.
     * @param portletRequest The PortletRequest containing form data.
     * @throws Exception If the copying process fails.
     *
     * @AIGeneratedComment.
     */
    public static void copyBean(Object destBean, Object sourceBean, PortletRequest portletRequest) throws Exception
    {
        HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(portletRequest);
        copyBean(destBean, sourceBean, httpRequest, null);
    }


    /**
     * Copies properties from one bean to another using the data provided in an HTTP
     * request. This method allows for easy transfer of form data to a data object. An
     * exception is thrown if the copying fails.
     *
     * @param destBean The target bean onto which properties should be copied.
     * @param sourceBean The source bean from which properties are to be copied.
     * @param httpRequest The HttpServletRequest containing form data.
     * @throws Exception If the copying process fails.
     *
     * @AIGeneratedComment.
     */
    public static void copyBean(Object destBean, Object sourceBean, HttpServletRequest httpRequest) throws Exception
    {
        copyBean(destBean, sourceBean, httpRequest, null);
    }


    /**
     * Copies properties from one bean to another based on a provided HTTP request and
     * entity name argument. This method is typically used to overlay data from a form
     * submission onto a data object. An exception is thrown if the copying fails.
     *
     * @param destBean The target bean onto which properties should be copied.
     * @param sourceBean The source bean from which properties are to be copied.
     * @param httpReq The HttpServletRequest containing form data.
     * @param entityNameArg The entity name argument that may be used to filter the
     *            properties to be copied.
     * @throws Exception If the copying process fails.
     *
     * @AIGeneratedComment.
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
     * Retrieves the string value of a specified field from an object. If the field does
     * not exist, is inaccessible, or the value is not a string, null is returned.
     *
     * @param obj The object from which to retrieve the value.
     * @param field The name of the field whose value is to be retrieved.
     * @return The string value of the field, or null if the field is not accessible or
     *         value is not a string.
     *
     * @AIGeneratedComment.
     */
    public static String getValue(Object obj, String field)
    {
        return invokeMethod(obj, field);
    }


    /**
     * Retrieves the value of a specified field from an object. Optionally casts the value
     * to a string. If the field does not exist or is inaccessible, null is returned.
     *
     * @param obj The object from which to retrieve the value.
     * @param field The name of the field whose value is to be retrieved.
     * @param castToString If true, the value is cast to a String before returning.
     * @return The value of the field, possibly cast to a string, or null if the field is
     *         not accessible.
     *
     * @AIGeneratedComment.
     */
    public static Object getValue(Object obj, String field, boolean castToString)
    {
        return invokeMethod(obj, field, castToString);
    }


    /**
     * Converts the first character of the given string to uppercase. If the string is
     * empty or null, it returns the string as is.
     *
     * @param str The input string whose first character is to be converted to uppercase.
     * @return A string with the first character converted to uppercase, or the original
     *         string if it is empty or null.
     *
     * @AIGeneratedComment.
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
     * Converts the first character of a String to lowercase. This method is commonly used
     * to manipulate strings to match certain coding conventions, such as property names
     * or variable names.
     *
     * @param str The String whose first character is to be converted to lowercase.
     * @return The String with its first character converted to lowercase.
     *
     * @AIGeneratedComment.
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
     * Retrieves all getter methods from an object as a Map. This method uses reflection
     * to find all getter methods of an object's class and maps their names to the
     * corresponding Method objects. This is useful for programmatically accessing all
     * properties of an object.
     *
     * @param obj The object from which to retrieve getter methods.
     * @return A Map of method names to Method objects for all getter methods of the
     *         object.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Method> getGetterMethodsFromObject(Object obj)
    {
        Map<String, Method> methods = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = obj.getClass().getMethods();
        for (Method method : mth)
        { // Using enhanced for loop for better readability
            String methodName = method.getName();
            if (isValidGetterMethod(methodName))
            {
                String columnName = methodName.replaceFirst(StringPoolExt.GET, StringPool.BLANK).toUpperCase(Locale.getDefault());
                methods.put(columnName, method);
            }
        }
        return methods;
    }


    /**
     * Retrieves a map of getter methods from an object, excluding those whose names
     * contain a specified substring. This method is useful for filtering out methods that
     * should not be considered in certain contexts, such as serialization or cloning.
     *
     * @param obj The object from which to retrieve getter methods.
     * @param methodNameNotContains The substring that should not be contained in the
     *            method names.
     * @return A Map of method names to Method objects, excluding methods with the
     *         specified substring in their names.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Method> getGetterMethodsFromObject(Object obj, String methodNameNotContains)
    {
        Map<String, Method> methods = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
        Method[] mth = obj.getClass().getMethods();
        for (int i = 0; i < mth.length; i++)
        {
            String methodName = mth[i].getName();
            if (isValidGetterMethod(methodName))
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
     * Retrieves a Method object corresponding to a getter method of a given class, based
     * on the column name. This method is used for reflection purposes to dynamically
     * access a method of a class at runtime.
     *
     * @param clas The Class object from which to retrieve the method.
     * @param coulmnName The name of the column/property whose getter method is to be
     *            retrieved.
     * @return The Method object corresponding to the getter of the specified property.
     *
     * @AIGeneratedComment.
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
     * Invokes a getter method on an object, with an option to cast the result to a
     * String. This method allows for dynamic invocation of a property's getter method
     * based on the column name. If castToString is true, the result is converted to a
     * String, otherwise, the raw Object is returned.
     *
     * @param obj The object on which to invoke the getter method.
     * @param coulmnName The name of the column/property whose getter method is to be
     *            invoked.
     * @param castToString Flag to determine whether to cast the result to a String or
     *            return the Object.
     * @return The value returned by the getter method, either as an Object or a String.
     *
     * @AIGeneratedComment.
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
            else if (returnType.equals("double") || returnType.equals(Double.class.getName()))
            {
                DecimalFormat formatter = new DecimalFormat("#.####");
                returnVal = formatter.format(returnVal);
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
     * Invokes a getter method on an object and returns the result as a String. This
     * method is used to dynamically call a getter method based on the column name
     * provided, which corresponds to the property name of the object. The result is then
     * converted to a String.
     *
     * @param obj The object on which to invoke the getter method.
     * @param coulmnName The name of the column/property whose getter method is to be
     *            invoked.
     * @return The value returned by the getter method, as a String.
     *
     * @AIGeneratedComment.
     */
    public static String invokeMethod(Object obj, String coulmnName)
    {
        return (String) invokeMethod(obj, coulmnName, true);
    }


    /**
     * Retrieves the properties of an object as a Map. This method uses reflection to
     * inspect the given object and extract its properties, mapping them to their
     * corresponding values. This is useful for dynamic inspection and manipulation of
     * object properties.
     *
     * @param o The object whose properties are to be extracted.
     * @return A Map representing the properties and values of the object.
     * @throws Exception If reflection fails to access the properties.
     *
     * @AIGeneratedComment.
     */
    public static Map<String, Object> getObjectPropertiesAsMap(Object o) throws Exception
    {
        Map<String, Method> methodMap = UIHelper.getGetterMethodsFromObject(o);
        _log.trace("method Map: " + methodMap);
        Map<String, Object> modelMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        if (o != null)
        {
            for (Entry<String, Method> e : methodMap.entrySet())
            {
                try
                {
                    _log.trace("columnName: " + e.getKey() + " value: " + e.getValue());
                    String fieldName = UIHelper.firstCharectorToLower(e.getValue().getName().replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                    Object fieldvalue = e.getValue().invoke(o);
                    if (fieldvalue == null)
                    {
                        fieldvalue = StringPool.BLANK;
                    }
                    modelMap.put(fieldName, fieldvalue);
                }
                catch (Throwable th)
                {
                    _log.error("value fetch failed for: " + e.getKey());
                }
            }
        }
        return modelMap;
    }

    /**
     * Optimized version of getObjectPropertiesAsMap with caching and performance improvements.
     * This method reduces reflection overhead by caching method lookups and using more efficient
     * data structures for exclusion checks.
     *
     * Key optimizations:
     * 1. Caches reflection results per class
     * 2. Uses HashSet for O(1) exclusion checks vs O(n) list checks
     * 3. Reduces string operations with pre-computed field names
     * 4. Batch processes methods to reduce iteration overhead
     * 5. Uses method.setAccessible(true) for faster invocation
     *
     * @param o The object whose properties are to be retrieved.
     * @return A Map representing the properties and values of the object.
     * @throws Exception If reflection fails to access the properties.
     */
    public static Map<String, Object> getObjectPropertiesAsMapOptimized(Object o) throws Exception
    {
        if (o == null)
        {
            return new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);
        }

        Class<?> clazz = o.getClass();

        // Get cached method map or compute if not present
        Map<String, Method> methodMap = OPTIMIZED_GETTER_CACHE.computeIfAbsent(clazz, k -> {
            // Clean cache if it gets too large
            if (OPTIMIZED_GETTER_CACHE.size() > MAX_CACHE_SIZE)
            {
                OPTIMIZED_GETTER_CACHE.clear();
            }
            return getOptimizedGetterMethodsFromClass(k);
        });

        Map<String, Object> modelMap = new TreeMap<String, Object>(String.CASE_INSENSITIVE_ORDER);

        // Process methods with optimized invocation
        for (Entry<String, Method> entry : methodMap.entrySet())
        {
            String fieldName = entry.getKey();
            Method method = entry.getValue();

            try
            {
                // Invoke method and get value
                Object fieldValue = method.invoke(o);

                // Use ternary operator instead of if-else for better performance
                modelMap.put(fieldName, fieldValue != null ? fieldValue : StringPool.BLANK);
            }
            catch (Throwable th)
            {
                // Only log debug level to reduce I/O overhead
                if (_log.isDebugEnabled())
                {
                    _log.debug("Value fetch failed for: " + fieldName + ", error: " + th.getMessage());
                }
                // Still put empty value to maintain consistency
                modelMap.put(fieldName, StringPool.BLANK);
            }
        }

        return modelMap;
    }

    /**
     * Helper method to get optimized getter methods from a class.
     * Pre-computes field names and sets methods accessible for faster invocation.
     */
    private static Map<String, Method> getOptimizedGetterMethodsFromClass(Class<?> clazz)
    {
        Map<String, Method> methods = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

        // Get all public methods
        Method[] allMethods = clazz.getMethods();

        for (Method method : allMethods)
        {
            String methodName = method.getName();

            // Quick check for getter prefix
            if (!methodName.startsWith(StringPoolExt.GET) || methodName.length() <= 3)
            {
                continue;
            }

            // Use HashSet for O(1) lookup instead of stream operations
            if (EXCLUDED_METHODS_SET.contains(methodName))
            {
                continue;
            }

            // Check for excluded prefixes
            if (methodName.startsWith("getAttribute") || methodName.startsWith("getColumn"))
            {
                continue;
            }

            // Check parameter count - getters should have no parameters
            if (method.getParameterCount() > 0)
            {
                continue;
            }

            // Pre-compute field name during caching
            String fieldName = firstCharectorToLower(methodName.substring(3));

            // Make method accessible for faster invocation
            if (!method.isAccessible())
            {
                try
                {
                    method.setAccessible(true);
                }
                catch (SecurityException se)
                {
                    // Continue without setting accessible
                }
            }

            methods.put(fieldName, method);
        }

        return methods;
    }


    /**
     * Serializes an entity to a JSONObject. This method is a generic serializer that
     * takes an object and attempts to convert it to a JSONObject. It delegates the
     * serialization to more specific methods based on whether the entity is a List or a
     * Map.
     *
     * @param entity The object to be serialized to JSONObject.
     * @return A JSONObject representing the serialized data of the entity.
     *
     * @AIGeneratedComment.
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
     * Converts a List to a JSONObject. This method takes an entity, which is expected to
     * be a List, and converts each element into a JSONObject, encapsulating the entire
     * list within a single JSONObject. This can be used to serialize list data for
     * JSON-based communication or storage.
     *
     * @param entity The List object to be converted to JSONObject.
     * @return A JSONObject containing the serialized List elements.
     *
     * @AIGeneratedComment.
     */
    private static JSONObject getJSONObjectFromList(Object entity)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        List<Object> entityList = new ArrayList<Object>((List) entity);
        JSONArray array = JSONFactoryUtil.createJSONArray();
        String entityObjectName = "items";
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
            Class<?>[] interfaces = entityObj.getClass().getInterfaces();
            if (interfaces != null && interfaces.length > 0)
            {
                entityObjectName = interfaces[0].getSimpleName();
            }
            else
            {
                entityObjectName = entityObj.getClass().getSimpleName();
            }
        }
        object.put(entityObjectName, array);
        return object;
    }


    /**
     * Converts a Map to a JSONObject. This method takes an entity, which is expected to
     * be a Map, and converts it into a JSONObject representation. This is useful for
     * serializing Map data structures to a JSON format, which can then be used for data
     * interchange or storage.
     *
     * @param entity The Map object to be converted to JSONObject.
     * @return A JSONObject representing the Map's data.
     *
     * @AIGeneratedComment.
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
     * Converts an entity object into a JSONObject. This method is typically used to
     * serialize an object to JSON format for communication or storage.
     *
     * @param entityObject The object to be converted to a JSONObject.
     * @return A JSONObject that represents the entityObject.
     *
     * @AIGeneratedComment.
     */
    private static JSONObject getEntityJSONObject(Object entityObject)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        Method[] methods = entityObject.getClass().getMethods();
        for (Method m : methods)
        {
            String methodName = m.getName();
            if (isValidGetterMethod(methodName))
            {
                try
                {
                    methodName = firstCharectorToUpper(methodName.replaceFirst(StringPoolExt.GET, StringPool.BLANK));
                    Object fieldValue = m.invoke(entityObject);
                    if (fieldValue == null)
                    {
                        object.put(methodName, StringPool.BLANK);
                    }
                    else
                    {
                        object.put(methodName, String.valueOf(fieldValue));
                    }
                }
                catch (RuntimeException ex)
                {
                    object.put(methodName, StringPool.BLANK);
                }
                catch (Exception ex)
                {
                    object.put(methodName, StringPool.BLANK);
                }
            }
        }
        return object;
    }


    public static Class<?> returnEntityIMPL(Class<?> entity) throws ClassNotFoundException
    {
        String implClass = entity.getPackage().getName() + ".impl." + entity.getSimpleName() + "Impl";
        Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
        Class<?> appClass = appBundle.loadClass(implClass);
        return appClass;
    }


    public static Class<?> returnEntityUTIL(Class<?> entity) throws ClassNotFoundException
    {
        Bundle appBundle = FrameworkUtil.getBundle(UIHelper.class);
        Class<?> localServiceUtil = appBundle
                .loadClass(AjaxHelper.getServicePackage(entity.getPackage().getName()) + entity.getSimpleName() + "LocalServiceUtil");
        return localServiceUtil;
    }


    /**
     * Extracts an array of string values from an ActionRequest based on the specified
     * parameter name. If the parameter is not found, an empty array is returned.
     *
     * @param request The ActionRequest containing parameters.
     * @param param The name of the parameter to retrieve string values for.
     * @return An array of string values for the specified parameter, or an empty array if
     *         the parameter is not found.
     *
     * @AIGeneratedComment.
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
     * Extracts an array of string values from an ActionRequest based on the specified
     * parameter name. If the parameter is not found, the provided default value is
     * returned.
     *
     * @param request The ActionRequest containing parameters.
     * @param param The name of the parameter to retrieve string values for.
     * @param defaultValue The default array of strings to return if the parameter is not
     *            found.
     * @return An array of string values for the specified parameter, or the defaultValue
     *         if the parameter is not found.
     *
     * @AIGeneratedComment.
     */
    public static String[] getStringValues(ActionRequest request, String param, String[] defaultValue)
    {
        return getStringValues(request.getParameterValues(param), defaultValue);
    }


    /**
     * Returns the provided parameterValues array if it is not null; otherwise, returns
     * the defaultValue array. This method is used to provide default values for string
     * arrays when the intended values are not available.
     *
     * @param parameterValues The primary array of string values to be returned if not
     *            null.
     * @param defaultValue The default array of string values to return if the primary
     *            array is null.
     * @return The parameterValues array if not null; otherwise, defaultValue.
     *
     * @AIGeneratedComment.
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


    /**
     * Ensures that a string representation of an object is returned without null values.
     * If the input object is null, an empty string is returned instead.
     *
     * @param string The object whose non-null string value is to be obtained.
     * @return A non-null String representation of the object.
     *
     * @AIGeneratedComment.
     */
    public static String getNonNullStringValue(Object string)
    {
        return string == null ? StringPool.BLANK : GetterUtil.getString(String.valueOf(string));
    }


    /**
     * Checks if the given name exists within the provided array of strings (checkList).
     * This method is commonly used to verify the presence of a string in a list of
     * allowed or known values.
     *
     * @param name The string to be checked.
     * @param checkList The array of strings against which the name will be checked.
     * @return true if name is present in checkList, false otherwise.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves an array of String values from a map given a specific parameter key. If
     * the key is present, its value is returned as an array; otherwise, an empty array is
     * returned.
     *
     * @param keyparamMap The map containing the key-value pairs.
     * @param param The key for which the String array values are to be retrieved.
     * @return An array of String values associated with the key, or an empty array if the
     *         key is not found.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Converts a POJO (Plain Old Java Object) to a Map with string keys and object
     * values. This is useful for converting objects to a more generic data structure for
     * further processing.
     *
     * @param obj The POJO to be converted.
     * @return A Map representing the fields and values of the POJO.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines whether a given method name corresponds to a getter method that should
     * be skipped. Typically used to filter out getter methods during reflection
     * operations.
     *
     * @param methodName The name of the method to check.
     * @return true if the method is a getter and should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public static boolean skipGetterMethods(String methodName)
    {
        List<String> excludedMethods = Arrays.asList("getAttributeGetterFunctions", "getAttributeSetterBiConsumers", "getModelAttributes",
                "getModelClass", "getModelClassName", "getExpandoBridge", "getModelAttributes", "getPrimaryKeyObj", "getClass",
                "getColumnOriginalValue", "getColumnValue", "getEnc");
        List<String> excludedMethodsStartWith = Arrays.asList("getAttribute", "getColumn");
        return methodName.startsWith(StringPoolExt.GET) && excludedMethods.stream().noneMatch(methodName::equalsIgnoreCase)
                && excludedMethodsStartWith.stream().noneMatch(methodName::startsWith);
    }


    public static boolean isValidGetterMethod(String methodName)
    {
        if (!methodName.startsWith(StringPoolExt.GET))
        {
            return false;
        }
        // Check if method name is in excluded list - use HashSet for O(1) lookup
        if (EXCLUDED_METHODS_SET.contains(methodName))
        {
            return false;
        }
        return true;
    }

    /**
     * Optimized version using HashSet for O(1) lookup performance.
     * This is significantly faster than stream operations for repeated checks.
     */
    public static boolean isValidGetterMethodOptimized(String methodName)
    {
        // Quick prefix check
        if (!methodName.startsWith(StringPoolExt.GET) || methodName.length() <= 3)
        {
            return false;
        }

        // Use HashSet for O(1) lookup instead of O(n) stream operations
        if (EXCLUDED_METHODS_SET.contains(methodName))
        {
            return false;
        }

        // Check for excluded prefixes
        if (methodName.startsWith("getAttribute") || methodName.startsWith("getColumn"))
        {
            return false;
        }

        return true;
    }


    /**
     * Determines whether a given method name corresponds to a setter method that should
     * be skipped. Typically used to filter out setter methods during reflection
     * operations.
     *
     * @param methodName The name of the method to check.
     * @return true if the method is a setter and should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public static boolean skipSetterMethods(String methodName)
    {
        List<String> excludedMethods = Arrays.asList("setAttributeGetterFunctions", "setAttributeSetterBiConsumers", "setModelAttributes",
                "setModelClass", "setModelClassName", "setExpandoBridge", "setModelAttributes", "setPrimaryKeyObj", "setClass",
                "setColumnOriginalValue", "setColumnValue");
        List<String> excludedMethodsStartWith = Arrays.asList("setAttribute", "setColumn", "setEnc");
        return methodName.startsWith(StringPoolExt.SET) && excludedMethods.stream().noneMatch(methodName::equalsIgnoreCase)
                && excludedMethodsStartWith.stream().noneMatch(methodName::startsWith);
    }


    public static boolean isValidSetterMethod(String methodName)
    {
        if (!methodName.startsWith(StringPoolExt.SET))
        {
            return false;
        }
        // Check if method name is in excluded list
        if (EXCLUDED_SETTER_METHODS.stream().anyMatch(methodName::equalsIgnoreCase))
        {
            return false;
        }
        return true;
    }
}
