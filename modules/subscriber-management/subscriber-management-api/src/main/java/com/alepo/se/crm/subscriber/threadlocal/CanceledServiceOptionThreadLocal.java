package com.alepo.se.crm.subscriber.threadlocal;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;


/**
 * Manages thread-local storage for canceled service options. This class provides static
 * methods to manipulate and access the service options that have been canceled within the
 * current thread.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CanceledServiceOptionThreadLocal
{

    /**
     * ThreadLocal storage for holding the CanceledServiceOptionLocal instances. This
     * provides a thread-safe way to store data specific to the current thread, such as
     * canceled service options.
     *
     * @AIGeneratedComment.
     */
    private static Log _logger = LogFactoryUtil.getLog(CanceledServiceOptionThreadLocal.class);
    private static ThreadLocal<CanceledServiceOptionLocal> _threadLocal = new ThreadLocal<>();


    /**
     * Gets the map of canceled service options from the thread-local storage. This map
     * tracks which service options have been canceled for subscribers during the current
     * operation.
     *
     * @return A map of subscriber indices to their corresponding list of canceled service
     *         options.
     *
     * @AIGeneratedComment.
     */
    public static Map<Long, List<Long>> getCanceledServiceOption()
    {
        if ((CanceledServiceOptionLocal) _threadLocal.get() != null)
            return ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionsIndices();
        return null;
    }


    /**
     * Retrieves the name of the current operation from the thread-local storage. This
     * method can be used to obtain the operation name for logging or debugging.
     *
     * @return The name of the current operation.
     *
     * @AIGeneratedComment.
     */
    public static String getOperationName()
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        if (((CanceledServiceOptionLocal) _threadLocal.get()).getOperationName() == null)
            return "";
        return ((CanceledServiceOptionLocal) _threadLocal.get()).getOperationName();
    }


    /**
     * Sets the name of the current operation in the thread-local storage. This is
     * typically used to track the name of the operation being performed for logging or
     * debugging purposes.
     *
     * @param operationName The name of the operation to set.
     *
     * @AIGeneratedComment.
     */
    public static void setOperationName(String operationName)
    {
        _logger.trace("setting operationName to: " + operationName);
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        _logger.info("setting operationName to: " + operationName);
        ((CanceledServiceOptionLocal) _threadLocal.get()).setOperationName(operationName);
    }


    /**
     * Adds a service option index to the list associated with a specific subscriber
     * index. If the list does not exist, it will be created. This method is used to track
     * service options for subscribers.
     *
     * @param serviceOptionIndex The index of the service option to be added.
     * @param SubscriberIndex The index of the subscriber to which the service option is
     *            to be associated.
     * @return A map of subscriber indices to their updated list of service options.
     *
     * @AIGeneratedComment.
     */
    public static Map<Long, List<Long>> addServiceOptionIndex(Long serviceOptionIndex, Long SubscriberIndex)
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        Long serviceOptionIndexClone = new Long(serviceOptionIndex.longValue());
        return ((CanceledServiceOptionLocal) _threadLocal.get()).addServiceOptionItem(serviceOptionIndexClone, SubscriberIndex);
    }


    /**
     * Resets the thread-local storage by clearing all the service option associations.
     * This method is used to clean up the thread-local storage, for example, at the end
     * of a request or transaction.
     *
     * @AIGeneratedComment.
     */
    public static void reset()
    {
        _logger.trace("Resetting the Thread Local object");
        if (_threadLocal.get() != null)
        {
            ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionsIndices().clear();
            ((CanceledServiceOptionLocal) _threadLocal.get()).setOperationName(null);
        }
    }


    /**
     * Initializes a new list of service options for a given subscriber index in the
     * thread-local storage. This method should be called before adding service options to
     * ensure that a list exists for the subscriber.
     *
     * @param subscriberIndex The index of the subscriber for whom a new list of service
     *            options is to be created.
     *
     * @AIGeneratedComment.
     */
    public static void createServiceOptionList(Long subscriberIndex)
    {
        if ((CanceledServiceOptionLocal) _threadLocal.get() != null)
            ((CanceledServiceOptionLocal) _threadLocal.get()).createServiceOptionList(subscriberIndex);
    }


    /**
     * Retrieves the list of service options associated with a specific subscriber index.
     * This method provides access to the service options that are currently linked to a
     * subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose service options are being
     *            requested.
     * @return A list of service option indices for the specified subscriber index.
     *
     * @AIGeneratedComment.
     */
    public static List<Long> getServiceOptionList(Long subscriberIndex)
    {
        return ((CanceledServiceOptionLocal) _threadLocal.get()).getServiceOptionList(subscriberIndex);
    }


    /**
     * Removes the service option associated with the given subscriber index from the
     * thread-local storage. This method is typically called when a service option is no
     * longer valid for a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose service option needs to be
     *            removed.
     * @return A map of subscriber indices to their corresponding list of service options
     *         after removal.
     *
     * @AIGeneratedComment.
     */
    public static Map<Long, List<Long>> removeServiceOption(long subscriberIndex)
    {
        if (_threadLocal.get() == null)
            _threadLocal.set(new CanceledServiceOptionLocal());
        return ((CanceledServiceOptionLocal) _threadLocal.get()).removeServiceOption(subscriberIndex);
    }
}