package com.alepo.se.crm.subscriber.threadlocal;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;


public class CanceledServiceOptionThreadLocal
{

    private static Log _logger = LogFactoryUtil.getLog(CanceledServiceOptionThreadLocal.class);
    private static ThreadLocal<CanceledServiceOptionLocal> _threadLocal = new ThreadLocal<>();


    public static Map<Long, List<Long>> getCanceledServiceOption()
    {
        if ((CanceledServiceOptionLocal) _threadLocal.get() != null)
            return ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionsIndices();
        return null;
    }


    public static String getOperationName()
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        if (((CanceledServiceOptionLocal) _threadLocal.get()).getOperationName() == null)
            return "";
        return ((CanceledServiceOptionLocal) _threadLocal.get()).getOperationName();
    }


    public static void setOperationName(String operationName)
    {
        _logger.trace("setting operationName to: " + operationName);
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        _logger.info("setting operationName to: " + operationName);
        ((CanceledServiceOptionLocal) _threadLocal.get()).setOperationName(operationName);
    }


    public static Map<Long, List<Long>> addServiceOptionIndex(Long serviceOptionIndex, Long SubscriberIndex)
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        Long serviceOptionIndexClone = new Long(serviceOptionIndex.longValue());
        return ((CanceledServiceOptionLocal) _threadLocal.get()).addServiceOptionItem(serviceOptionIndexClone, SubscriberIndex);
    }


    public static void reset()
    {
        _logger.trace("Resetting the Thread Local object");
        if (_threadLocal.get() != null)
        {
            ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionsIndices().clear();
            ((CanceledServiceOptionLocal) _threadLocal.get()).setOperationName(null);
        }
    }


    public static void createServiceOptionList(Long subscriberIndex)
    {
        if ((CanceledServiceOptionLocal) _threadLocal.get() != null)
            ((CanceledServiceOptionLocal) _threadLocal.get()).createServiceOptionList(subscriberIndex);
    }


    public static List<Long> getServiceOptionList(Long subscriberIndex)
    {
        return ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionList(subscriberIndex);
    }


    public static Map<Long, List<Long>> removeServiceOption(long subscriberIndex)
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        return ((CanceledServiceOptionLocal) _threadLocal.get()).removeServiceOption(subscriberIndex);
    }
}