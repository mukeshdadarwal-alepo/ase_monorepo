package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.MessageAttributes;
import com.alepo.se.crm.rc.service.MessageAttributesLocalService;
import com.alepo.se.crm.rc.service.MessageAttributesLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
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
public class MessageAttributesServiceWrapper extends MessageAttributesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(MessageAttributesServiceWrapper.class);


    public MessageAttributesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(MessageAttributesLocalService messageAttributesLocalService)
    {
        setWrappedService(messageAttributesLocalService);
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


    // Custom Methods from ServiceImpl with company ID restrictions
    @Override
    public List<Object> getDistinctVendorList() throws SystemException
    {
        DynamicQuery query = dynamicQuery().setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")));
        return dynamicQuery(query);
    }


    @Override
    public List<Object> getDistinctVendorListByFormId(int formId) throws SystemException
    {
        DynamicQuery query = dynamicQuery().setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")))
                .add(RestrictionsFactoryUtil.eq("formId", formId));
        return dynamicQuery(query);
    }


    // ActionableDynamicQuery methods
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


    // Standard CRUD operations with company ID handling
    @Override
    public MessageAttributes addMessageAttributes(MessageAttributes messageAttributes) throws SystemException
    {
        messageAttributes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addMessageAttributes(messageAttributes);
    }


    @Override
    public MessageAttributes createMessageAttributes(long messageAttributesId)
    {
        MessageAttributes messageAttributes = super.createMessageAttributes(messageAttributesId);
        messageAttributes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return messageAttributes;
    }


    @Override
    public MessageAttributes fetchMessageAttributes(long messageAttributesId)
    {
        MessageAttributes messageAttributes = super.fetchMessageAttributes(messageAttributesId);
        if (messageAttributes != null && messageAttributes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return messageAttributes;
    }


    @Override
    public MessageAttributes getMessageAttributes(long messageAttributesId) throws PortalException
    {
        MessageAttributes messageAttributes = super.getMessageAttributes(messageAttributesId);
        if (messageAttributes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("MessageAttributes does not exist for current company");
        }
        return messageAttributes;
    }


    @Override
    public MessageAttributes updateMessageAttributes(MessageAttributes messageAttributes)
    {
        if (messageAttributes.getCompanyId() == 0)
        {
            messageAttributes.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateMessageAttributes(messageAttributes);
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof MessageAttributes)
        {
            MessageAttributes messageAttributes = (MessageAttributes) persistedModel;
            if (messageAttributes.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("MessageAttributes does not exist for current company");
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}