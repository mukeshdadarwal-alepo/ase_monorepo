package com.alepo.se.crm.subscriber.threadlocal;

import java.util.List;
import java.util.Map;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class CanceledBankInstancesThreadLocal
{

    private static Log _logger = LogFactoryUtil.getLog(CanceledBankInstancesThreadLocal.class);
    private static ThreadLocal<CanceledBankInstancesLocal> _threadLocal = new ThreadLocal();


    public static Map<Long, List<BankInstances>> getCanceledBankInstances()
    {
        if ((CanceledBankInstancesLocal) _threadLocal.get() != null)
        {
            return ((CanceledBankInstancesLocal) _threadLocal.get()).getBankInstancesItems();
        }
        else
        {
            return null;
        }
    }


    public static String getOperationName()
    {
        if (_threadLocal.get() == null)
        {
            _threadLocal.set(new CanceledBankInstancesLocal());
        }
        if (((CanceledBankInstancesLocal) _threadLocal.get()).getOperationName() == null)
        {
            return "";
        }
        return ((CanceledBankInstancesLocal) _threadLocal.get()).getOperationName();
    }


    public static void setOperationName(String operationName)
    {
        _logger.trace("setting operationName to: " + operationName);
        if (_threadLocal.get() == null)
        {
            _threadLocal.set(new CanceledBankInstancesLocal());
        }
        _logger.info("setting operationName to: " + operationName);
        ((CanceledBankInstancesLocal) _threadLocal.get()).setOperationName(operationName);
    }


    public static Map<Long, List<BankInstances>> addBankInstancesItem(BankInstances bankInstances, Long SubscriberIndex)
    {
        if (_threadLocal.get() == null)
        {
            _threadLocal.set(new CanceledBankInstancesLocal());
        }
        BankInstances bankInstancesClone = (BankInstances) bankInstances.clone();
        return ((CanceledBankInstancesLocal) _threadLocal.get()).addBankInstancesItem(bankInstancesClone, SubscriberIndex);
    }


    public static void reset()
    {
        _logger.trace("Resetting the Thread Local object");
        if (_threadLocal.get() != null)
        {
            ((CanceledBankInstancesLocal) _threadLocal.get()).getBankInstancesItems().clear();
            ((CanceledBankInstancesLocal) _threadLocal.get()).setOperationName(null);
        }
    }


    public static void createBankInstancesList(Long subscriberIndex)
    {
        if ((CanceledBankInstancesLocal) _threadLocal.get() != null)
        {
            ((CanceledBankInstancesLocal) _threadLocal.get()).createBankInstancesList(subscriberIndex);
        }
    }


    public static List<BankInstances> getBankInstancesList(Long subscriberIndex)
    {
        return ((CanceledBankInstancesLocal) _threadLocal.get()).getBankInstancesList(subscriberIndex);
    }


    public static Map<Long, List<BankInstances>> removeBankInstances(long subscriberIndex)
    {
        if (_threadLocal.get() == null)
        {
            _threadLocal.set(new CanceledBankInstancesLocal());
        }
        return _threadLocal.get().removeBankInstances(subscriberIndex);
    }
}