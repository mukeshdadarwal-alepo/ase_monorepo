package com.alepo.se.crm.subscriber.model.util;

import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.beanutils.BeanUtils;


/**
 * The class BaseModalComparator is used to compare the result with the original value.
 */
public final class BaseModelComparator<T>
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(SubscriberLocalServiceImpl.class);


    @SuppressWarnings("unchecked")
    public Map<String, Result> compareWithOriginal(Session session, BaseModel<T> object)
    {
        Map<String, Result> compareResult = new TreeMap<String, Result>();
        try
        {
            session.evict(object);
            BaseModel<T> original = (BaseModel<T>) BeanUtils.cloneBean(object);
            BaseModel<T> copy = (BaseModel<T>) session.load(object.getClass(), object.getPrimaryKeyObj());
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
                        key = object.getModelClass().getSimpleName() + StringPool.PERIOD + key;
                        compareResult.put(key.toUpperCase(), result);
                    }
                }
                catch (InvocationTargetException ie)
                {
                    logger.warn("Exception while Invoking method [" + mapEntry.getValue().getName() + "] - " + ie.getCause().getMessage());
                }
                catch (Exception e)
                {
                    logger.trace("Exception while Invoking method [" + mapEntry.getValue().getName() + "] - ", e);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Error occurred  !" + e.getMessage());
        }
        return compareResult;
    }
}