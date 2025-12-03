package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.ChatbotLogs;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalService;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ChatbotLogsServiceWrapper extends ChatbotLogsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ChatbotLogsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ChatbotLogs entity does not belong to the current company";


    public ChatbotLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ChatbotLogsLocalService chatbotLogsLocalService)
    {
        setWrappedService(chatbotLogsLocalService);
    }


    // Dynamic Query Methods
    @Override
    public DynamicQuery dynamicQuery()
    {
        return DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end);
    }


    @Override
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), start, end, orderByComparator);
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
    }


    @Override
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection)
    {
        return super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery), projection);
    }


    // Finder Methods
    @Override
    public List<ChatbotLogs> findBySubscriberIndex(long subscriberIndex)
    {
        try
        {
            return super.findBySubscriberIndex(subscriberIndex);
        }
        catch (SystemException e)
        {
            _logger.error("Error fetching chatbot logs by subscriber index", e);
            return null;
        }
    }


    @Override
    public List<ChatbotLogs> findBySubscriberId(String subscriberId)
    {
        try
        {
            return super.findBySubscriberId(subscriberId);
        }
        catch (SystemException e)
        {
            _logger.error("Error fetching chatbot logs by subscriber ID", e);
            return null;
        }
    }


    // CRUD Operations
    @Override
    public ChatbotLogs addChatbotLogs(ChatbotLogs chatbotLogs) throws SystemException
    {
        chatbotLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addChatbotLogs(chatbotLogs);
    }


    @Override
    public ChatbotLogs createChatbotLogs(long chatbotLogIndex)
    {
        ChatbotLogs chatbotLogs = super.createChatbotLogs(chatbotLogIndex);
        chatbotLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return chatbotLogs;
    }


    @Override
    public ChatbotLogs deleteChatbotLogs(long chatbotLogIndex) throws PortalException
    {
        ChatbotLogs chatbotLogs = fetchChatbotLogs(chatbotLogIndex);
        if (chatbotLogs == null)
        {
            throw new PortalException("ChatbotLogs with index " + chatbotLogIndex + " does not exist");
        }
        if (chatbotLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteChatbotLogs(chatbotLogIndex);
    }


    @Override
    public ChatbotLogs fetchChatbotLogs(long chatbotLogIndex)
    {
        ChatbotLogs chatbotLogs = super.fetchChatbotLogs(chatbotLogIndex);
        if (chatbotLogs != null && chatbotLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return chatbotLogs;
    }


    @Override
    public ChatbotLogs getChatbotLogs(long chatbotLogIndex) throws PortalException
    {
        ChatbotLogs chatbotLogs = super.getChatbotLogs(chatbotLogIndex);
        if (chatbotLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return chatbotLogs;
    }


    @Override
    public ChatbotLogs updateChatbotLogs(ChatbotLogs chatbotLogs)
    {
        if (chatbotLogs.getCompanyId() == 0)
        {
            chatbotLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (chatbotLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateChatbotLogs(chatbotLogs);
    }


    // List and Count Methods
    @Override
    public List<ChatbotLogs> getChatbotLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getChatbotLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query Methods
    @Override
    public ActionableDynamicQuery getActionableDynamicQuery()
    {
        ActionableDynamicQuery actionableDynamicQuery = super.getActionableDynamicQuery();
        actionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return actionableDynamicQuery;
    }


    @Override
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        IndexableActionableDynamicQuery indexableActionableDynamicQuery = super.getIndexableActionableDynamicQuery();
        indexableActionableDynamicQuery.setAddCriteriaMethod(dynamicQuery -> DynamicQueryUtil.addCompanyIdRestriction(dynamicQuery));
        return indexableActionableDynamicQuery;
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ChatbotLogs)
        {
            ChatbotLogs chatbotLogs = (ChatbotLogs) persistedModel;
            if (chatbotLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ChatbotLogs)
        {
            ((ChatbotLogs) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}