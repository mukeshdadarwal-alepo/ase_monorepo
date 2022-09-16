/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.bean.PortalBeanLocatorUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The class BaseModalComparator is used to compare the result with the original value.
 */
public final class BaseModalComparator
{

    /** The log. */
    private static Log log = LogFactoryUtil.getLog(BaseModalComparator.class);

    /**
     * The class Result.
     */
    public static class Result
    {

        /** The original value_. */
        private final Object originalValue_;
        /** The current value_. */
        private final Object currentValue_;


        /**
         * Instantiates a new result.
         * 
         * @param originalValue the original value
         * @param currentValue the current value
         */
        public Result(Object originalValue, Object currentValue)
        {
            super();
            this.originalValue_ = originalValue;
            this.currentValue_ = currentValue;
        }


        /**
         * Returns the original value.
         * 
         * @return the original value
         */
        public Object getOriginalValue()
        {
            return originalValue_;
        }


        /**
         * Returns the current value.
         * 
         * @return the current value
         */
        public Object getCurrentValue()
        {
            return currentValue_;
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.lang.Object#toString()
         */
        public String toString()
        {
            return "[Database Value=" + originalValue_ + ", Object Value=" + currentValue_ + "]";
        }
    }


    /**
     * Compares the result with original value.
     * 
     * @param currentObj the current obj
     * @param keyToAppend the key to append
     * @return the map
     */
    public static Map<String, Result> compareWithOriginal(BaseModel<?> currentObj, String keyToAppend)
    {
        Map<String, Result> compareResult = new TreeMap<String, Result>();
        SessionFactory factory = (SessionFactory) PortalBeanLocatorUtil.getBeanLocator().locate("liferaySessionFactory");
        Session session = factory.openSession();
        try
        {
            session.evict(currentObj);
            BaseModel original = (BaseModel) BeanUtils.cloneBean(currentObj);
            BaseModel copy = (BaseModel) session.load(currentObj.getClass(), currentObj.getPrimaryKeyObj());
            Map<String, Method> methodMap = UIHelper.getGetterMethodsFromObject(copy);
            for (Map.Entry<String, Method> mapEntry : methodMap.entrySet())
            {
                try
                {
                    Object origValue = mapEntry.getValue().invoke(copy);
                    Object newValue = mapEntry.getValue().invoke(original);
                    Object previousValue = origValue;
                    if (origValue == null)
                    {
                        previousValue = StringPool.BLANK;
                    }
                    Object currentValue = newValue;
                    if (newValue == null)
                    {
                        currentValue = StringPool.BLANK;
                    }
                    if (!previousValue.equals(currentValue))
                    {
                        Result result = new Result(origValue, newValue);
                        String key = mapEntry.getKey();
                        if (!StringUtils.isEmpty(keyToAppend))
                        {
                            key = keyToAppend + StringPool.PERIOD + key;
                        }
                        compareResult.put(key.toUpperCase(), result);
                    }
                }
                catch (InvocationTargetException ie)
                {
                    log.warn("Exception while Invoking method [" + mapEntry.getValue().getName() + "] - " + ie.getCause().getMessage());
                }
                catch (Exception e)
                {
                    log.trace("Exception while Invoking method [" + mapEntry.getValue().getName() + "] - ", e);
                }
            }
            // removed reassigning of object
            Object mergeObject = session.merge(original);
            log.trace("Compare modal object result [" + compareResult + "]");
            log.trace("Current Merged Object " + mergeObject.toString());
        }
        catch (RuntimeException e)
        {
            log.error(e);
        }
        catch (Exception e)
        {
            log.error(e);
        }
        finally
        {
            factory.closeSession(session);
        }
        return compareResult;
    }
}
