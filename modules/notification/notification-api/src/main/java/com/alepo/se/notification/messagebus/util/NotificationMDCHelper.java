package com.alepo.se.notification.messagebus.util;

import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Optional;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;

import org.apache.commons.lang.math.NumberUtils;


/**
 * The NotificationMDCHelper class provides static utility methods for transferring MDC
 * (Mapped Diagnostic Context) between different messaging contexts and the current
 * thread. It is primarily used for preserving logging context across asynchronous
 * boundaries in a distributed system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class NotificationMDCHelper
{

    /**
     * Captures the MDC (Mapped Diagnostic Context) from the current thread and attaches
     * it to a generic MessageBus object. This is useful for propagating logging context
     * information along with the message to other components in the system.
     *
     * @param message The MessageBus object to which the MDC context will be attached.
     *
     * @AIGeneratedComment.
     */
    public static void fromMDCContextToMessageBusObject(Message message)
    {
        message.put("subscriberIndex", MDCHelper.get("subscriberIndex"));
        message.put("subscriberId", MDCHelper.get("subscriberId"));
        message.put("RequestId", MDCHelper.get("RequestId"));
        message.put("companyId", MDCHelper.get("companyId"));
    }


    /**
     * Transfers the MDC (Mapped Diagnostic Context) from a generic MessageBus object to
     * the current thread's MDC context. This method is used to maintain logging context
     * information when processing messages received from a message bus.
     *
     * @param message The MessageBus object containing the MDC context data.
     *
     * @AIGeneratedComment.
     */
    public static void toMDCContextFromMessageBusObject(Message message)
    {
        String subscriberIndex = GetterUtil.getString(message.get("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.get("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.get("RequestId"), StringPool.BLANK);
        String companyId = GetterUtil.get(message.get("companyId"), StringPool.BLANK);
        MDCHelper.put("subscriberIndex", subscriberIndex);
        MDCHelper.put("subscriberId", subscriberId);
        MDCHelper.put("RequestId", RequestId);
        MDCHelper.put("companyId", companyId);

        // Set CompanyThreadLocal to ensure correct tenant context during notification processing
        Optional.ofNullable(NumberUtils.toLong(companyId)).filter(id -> id > 0).ifPresent(id -> {
            CompanyThreadLocal.setCompanyId(id);
            Company company = CompanyLocalServiceUtil.fetchCompany(id);
            if (company != null) {
                MDCHelper.put("webId", company.getWebId());
            }
        });
    }


    /**
     * Extracts the MDC (Mapped Diagnostic Context) from the current thread and sets it
     * into an ActiveMQ ObjectMessage. This allows for the MDC context to be passed along
     * with the message to other systems or threads for consistent logging.
     *
     * @param message The ActiveMQ ObjectMessage where the MDC context will be set.
     * @throws JMSException If an error occurs during the setting of MDC context into the
     *             message.
     *
     * @AIGeneratedComment.
     */
    public static void fromMDCContextToActiveMQObject(ObjectMessage message) throws JMSException
    {
        message.setStringProperty("subscriberIndex", MDCHelper.get("subscriberIndex"));
        message.setStringProperty("subscriberId", MDCHelper.get("subscriberId"));
        message.setStringProperty("RequestId", MDCHelper.get("RequestId"));
        message.setStringProperty("companyId", MDCHelper.get("companyId"));
    }


    /**
     * Transfers the MDC (Mapped Diagnostic Context) from an ActiveMQ ObjectMessage to the
     * current thread's MDC context. This is typically used to preserve logging context
     * information across different threads or systems.
     *
     * @param message The ActiveMQ ObjectMessage containing the MDC context to be
     *            transferred.
     * @throws JMSException If an error occurs during the transfer of MDC context from the
     *             message.
     *
     * @AIGeneratedComment.
     */
    public static void toMDCContextFromActiveMQObject(ObjectMessage message) throws JMSException
    {
        String subscriberIndex = GetterUtil.getString(message.getStringProperty("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.getStringProperty("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.getStringProperty("RequestId"), StringPool.BLANK);
        String companyId = GetterUtil.get(message.getStringProperty("companyId"), StringPool.BLANK);
        MDCHelper.put("subscriberIndex", subscriberIndex);
        MDCHelper.put("subscriberId", subscriberId);
        MDCHelper.put("RequestId", RequestId);
        MDCHelper.put("companyId", companyId);

        // Set CompanyThreadLocal to ensure correct tenant context during notification processing
        Optional.ofNullable(NumberUtils.toLong(companyId)).filter(id -> id > 0).ifPresent(id -> {
            CompanyThreadLocal.setCompanyId(id);
            Company company = CompanyLocalServiceUtil.fetchCompany(id);
            if (company != null) {
                MDCHelper.put("webId", company.getWebId());
            }
        });
    }
}
