package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.model.ChatbotLogs;
import com.alepo.se.crm.subscriber.service.base.ChatbotLogsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing ChatbotLogs entities. This class
 * handles data access operations for chatbot logs, such as retrieval and storage of
 * chatbot interaction records. It extends the base service implementation, adding
 * specific data handling methods for chatbot logs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ChatbotLogs", service = AopService.class)
public class ChatbotLogsLocalServiceImpl extends ChatbotLogsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.ChatbotLogsLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceUtil</code>.
     */

    /**
     * Fetches chatbot logs by a numeric subscriber index. This method is useful when logs
     * are indexed by a numeric ID rather than a string-based subscriber ID.
     *
     * @param SubscriberIndex The index of the subscriber for which to retrieve the
     *            chatbot logs.
     * @return A list of ChatbotLogs entities that correspond to the specified
     *         SubscriberIndex. If no logs are found, an empty list is returned.
     *
     * @AIGeneratedComment.
     */
    public List<ChatbotLogs> findBySubscriberIndex(long SubscriberIndex)
    {
        try
        {
            return this.chatbotLogsPersistence.findBySubscriberIndex(SubscriberIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a list of ChatbotLogs entities based on the provided subscriberId. This
     * method is typically used to fetch all chatbot interaction logs for a specific
     * subscriber.
     *
     * @param subscriberId The unique identifier of the subscriber whose logs are to be
     *            retrieved.
     * @return A list of ChatbotLogs entities associated with the given subscriberId. If
     *         no logs are found, an empty list is returned.
     *
     * @AIGeneratedComment.
     */
    public List<ChatbotLogs> findBySubscriberId(String subscriberId)
    {
        try
        {
            return this.chatbotLogsPersistence.findBySubscriberId(subscriberId, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }
}
