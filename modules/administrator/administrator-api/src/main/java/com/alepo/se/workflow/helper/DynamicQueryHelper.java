package com.alepo.se.workflow.helper;

import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;


/**
 * The DynamicQueryHelper class is a utility for constructing and executing dynamic
 * queries based on variable column names and values.
 *
 * This class provides a way to abstract the complexity of creating queries where the
 * criteria may change at runtime. It is typically used in scenarios where the schema of
 * the database is not fixed, or when queries need to be generated on-the-fly based on
 * user input or other variables.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class DynamicQueryHelper
{

    public static List<?> getListByColumnFilter(Map<String, Object> filterMap, Class clas) throws ClassNotFoundException, IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, SecurityException, NoSuchMethodException
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(clas, DynamicQueryHelper.class.getClassLoader());
        for (Entry<String, Object> e : filterMap.entrySet())
        {
            dynamicQuery.add(PropertyFactoryUtil.forName(e.getKey()).eq(e.getValue()));
        }
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(clas);
        Method method = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
        return (List) method.invoke(null, dynamicQuery);
    }


    public static List<?> getListByColumnFilter(String key, Object value, Class clas) throws ClassNotFoundException, IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, SecurityException, NoSuchMethodException
    {
        Map<String, Object> map = new HashMap<String, Object>();
        map.put(key, value);
        return getListByColumnFilter(map, clas);
    }


    /**
     * Retrieves an object of the specified class where the column corresponding to the
     * key matches the provided value. This method is commonly used to fetch a single
     * record from a database where the column name is dynamic based on the key. It throws
     * IllegalArgumentException if the key or value provided are not suitable for the
     * query construction. SecurityException may be thrown if there is a security
     * violation in accessing the class's field.
     *
     * @param key The name of the column to filter on.
     * @param value The value to match in the specified column.
     * @param clas The Class object of the entity to be retrieved.
     * @return The object of the specified class with the matching column value, or null
     *         if no match is found.
     * @throws IllegalArgumentException If the key or value arguments do not allow for a
     *             proper query to be constructed.
     * @throws SecurityException If access to the specified class's field is not
     *             permitted.
     *
     * @AIGeneratedComment.
     */
    public static Object getObjectByColumnFilter(String key, Object value, Class clas) throws IllegalArgumentException, SecurityException,
            ClassNotFoundException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        Map<String, Object> map = new HashMap<String, Object>();
        map.put(key, value);
        List<?> list = getListByColumnFilter(map, clas);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }
}
