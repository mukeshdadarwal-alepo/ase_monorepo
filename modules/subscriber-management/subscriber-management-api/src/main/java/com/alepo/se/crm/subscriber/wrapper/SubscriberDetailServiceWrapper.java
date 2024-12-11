package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceWrapper;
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
public class SubscriberDetailServiceWrapper extends SubscriberDetailLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberDetailServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberDetail entity does not belong to the current company";


    public SubscriberDetailServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberDetailLocalService subscriberDetailLocalService)
    {
        setWrappedService(subscriberDetailLocalService);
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


    // CRUD Operations
    @Override
    public SubscriberDetail addSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        subscriberDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberDetail(subscriberDetail);
    }


    @Override
    public SubscriberDetail createSubscriberDetail(long userIndex)
    {
        SubscriberDetail subscriberDetail = super.createSubscriberDetail(userIndex);
        subscriberDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberDetail;
    }


    @Override
    public SubscriberDetail deleteSubscriberDetail(long userIndex) throws PortalException
    {
        SubscriberDetail subscriberDetail = fetchSubscriberDetail(userIndex);
        if (subscriberDetail == null)
        {
            throw new PortalException("SubscriberDetail with ID " + userIndex + " does not exist");
        }
        if (subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberDetail(userIndex);
    }


    @Override
    public SubscriberDetail deleteSubscriberDetail(SubscriberDetail subscriberDetail)
    {
        if (subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberDetail(subscriberDetail);
    }


    @Override
    public SubscriberDetail fetchSubscriberDetail(long userIndex)
    {
        SubscriberDetail subscriberDetail = super.fetchSubscriberDetail(userIndex);
        if (subscriberDetail != null && subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SubscriberDetail belonging to different company");
            return null;
        }
        return subscriberDetail;
    }


    @Override
    public SubscriberDetail getSubscriberDetail(long userIndex) throws PortalException
    {
        SubscriberDetail subscriberDetail = super.getSubscriberDetail(userIndex);
        if (subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberDetail;
    }


    @Override
    public SubscriberDetail updateSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException
    {
        if (subscriberDetail.getCompanyId() == 0)
        {
            subscriberDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberDetail(subscriberDetail);
    }


    // List and Count methods
    @Override
    public List<SubscriberDetail> getSubscriberDetails(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberDetailsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberDetail)
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) persistedModel;
            if (subscriberDetail.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriberDetail)
        {
            ((SubscriberDetail) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}