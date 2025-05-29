package com.alepo.se.workflow.helper;

import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


/**
 * The MDCHelper class provides static utility methods for managing the MDC (Mapped
 * Diagnostic Context). It allows for storing and retrieving contextual information such
 * as request identifiers and instance IDs, which are useful for logging and tracking the
 * execution of threads across the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class MDCHelper
{

    public static String SUBSCRIBER_INDEX = "subscriberIndex";
    public static String SUBSCRIBER_ID = "subscriberId";
    public static String REQUEST_ID = "RequestId";
    //
    public static String USER_INDEX = "userIndex";
    public static String USER_ID = "userId";
    public static String TRANSACTION_ID = "transactionId";
    public static String COMPANY_ID = "companyId";
    public static String WEB_ID = "webId";


    /**
     * Populates the MDC with values from the given context map. This is typically used to
     * initialize logging context at the start of a request's processing.
     *
     * @param context The map containing key-value pairs to be added to the MDC.
     *
     * @AIGeneratedComment.
     */
    public static void putMDCValuesInContext(Map<String, Object> context)
    {
        String subscriberIndex = GetterUtil.getString(context.get(SUBSCRIBER_INDEX), GetterUtil.getString(context.get(USER_INDEX), StringPool.BLANK));
        String subscriberId = GetterUtil.get(context.get(SUBSCRIBER_ID), GetterUtil.getString(context.get(USER_ID), StringPool.BLANK));
        MDC.put(SUBSCRIBER_INDEX, subscriberIndex);
        MDC.put(SUBSCRIBER_ID, subscriberId);
        MDC.put(REQUEST_ID, getRequestId(context));
        MDC.put(COMPANY_ID, String.valueOf(CompanyThreadLocal.getCompanyId()));
        Optional.ofNullable(CompanyThreadLocal.getCompanyId()).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                .ifPresent(webId -> MDCHelper.put("webId", webId));
    }


    /**
     * Retrieves the request identifier from a given context map. This identifier is used
     * to uniquely identify and track a request within the system.
     *
     * @param context The map containing the context information from which to extract the
     *            request identifier.
     * @return The request identifier if present in the context, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public static String getRequestId(Map<String, Object> context)
    {
        String transactionId = GetterUtil.get(MDC.get(REQUEST_ID), GetterUtil.getString(context.get(TRANSACTION_ID), UUID.randomUUID().toString()));
        return StringUtils.isNotEmpty(transactionId) ? transactionId : UUID.randomUUID().toString();
    }


    /**
     * Extracts the request identifier from the provided DelegateContext. This identifier
     * is used to track the request across different layers of the application for logging
     * and debugging purposes.
     *
     * @param context The DelegateContext from which to retrieve the request identifier.
     * @return The request identifier if available, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public static String getRequestId(DelegateContext context)
    {
        String transactionId = GetterUtil.get(MDC.get(REQUEST_ID),
                GetterUtil.getString(context.getValue(TRANSACTION_ID), UUID.randomUUID().toString()));
        return StringUtils.isNotEmpty(transactionId) ? transactionId : UUID.randomUUID().toString();
    }


    /**
     * Clears all the values stored in the MDC. This method is typically called at the end
     * of a thread's execution to ensure that the context is clean for subsequent use.
     *
     * @AIGeneratedComment.
     */
    public static void removeMDCValuesFromContext()
    {
        MDC.remove(SUBSCRIBER_INDEX);
        MDC.remove(SUBSCRIBER_ID);
        MDC.remove(REQUEST_ID);
        MDC.remove(COMPANY_ID);
        MDC.remove(WEB_ID);
    }


    /**
     * Retrieves a value from the MDC using the specified key. If the key does not exist
     * in the context, null is returned.
     *
     * @param string The key for the value to retrieve from the MDC.
     * @return The value associated with the key, or null if the key is not found.
     *
     * @AIGeneratedComment.
     */
    public static String get(String string)
    {
        return GetterUtil.get(MDC.get(string), StringPool.BLANK);
    }


    /**
     * Stores a value in the MDC under the given key. This method can be used to save
     * context-specific data that should be available for logging or tracking throughout
     * the lifetime of the current thread.
     *
     * @param key The key under which the value should be stored.
     * @param value The value to store in the MDC.
     *
     * @AIGeneratedComment.
     */
    public static void put(String key, String value)
    {
        MDC.put(key, value);
    }


    /**
     * Retrieves the unique identifier of the current instance from the MDC (Mapped
     * Diagnostic Context). This identifier is typically used for logging and tracking
     * instances across different components of an application.
     *
     * @return The unique identifier of the current instance.
     *
     * @AIGeneratedComment.
     */
    public static String getInstanceId()
    {
        return GetterUtil.getString(System.getenv("INSTANCE_ID"), StringPool.BLANK);
    }


    public static long getCompanyId()
    {
        return GetterUtil.getLong(MDC.get(COMPANY_ID), 0);
    }


    public static void remove(String key)
    {
        MDC.remove(key);
    }
}