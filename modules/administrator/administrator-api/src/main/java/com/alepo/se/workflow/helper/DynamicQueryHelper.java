/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class DynamicQueryHelper is used to create the dynamic queries providing methods to
 * construct and execute those queries.
 */
public final class DynamicQueryHelper
{

    /**
     * Returns the list based on column filter.
     * 
     * @param filterMap the filter map
     * @param clas the clas
     * @return the list by column filter
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalArgumentException the illegal argument exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws SecurityException the security exception
     * @throws NoSuchMethodException the no such method exception
     */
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


    /**
     * Returns the list based on column filter.
     * 
     * @param key the key
     * @param value the value
     * @param clas the clas
     * @return the list by column filter
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalArgumentException the illegal argument exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws SecurityException the security exception
     * @throws NoSuchMethodException the no such method exception
     */
    public static List<?> getListByColumnFilter(String key, Object value, Class clas) throws ClassNotFoundException, IllegalArgumentException,
            IllegalAccessException, InvocationTargetException, SecurityException, NoSuchMethodException
    {
        Map<String, Object> map = new HashMap<String, Object>();
        map.put(key, value);
        return getListByColumnFilter(map, clas);
    }


    /**
     * Returns the object based on column filter.
     * 
     * @param key the key
     * @param value the value
     * @param clas the clas
     * @return the object by column filter
     * @throws IllegalArgumentException the illegal argument exception
     * @throws SecurityException the security exception
     * @throws ClassNotFoundException the class not found exception
     * @throws IllegalAccessException the illegal access exception
     * @throws InvocationTargetException the invocation target exception
     * @throws NoSuchMethodException the no such method exception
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
