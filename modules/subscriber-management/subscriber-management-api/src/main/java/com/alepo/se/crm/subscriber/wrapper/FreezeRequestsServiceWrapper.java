package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalService;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class FreezeRequestsServiceWrapper extends FreezeRequestsLocalServiceWrapper
{

    public FreezeRequestsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(FreezeRequestsLocalService freezeRequestsLocalService)
    {
        setWrappedService(freezeRequestsLocalService);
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


    // Override custom service methods to add company ID restrictions
    @Override
    public List<FreezeRequests> getSubscriberCurrentYearPendingFreezeRequests(Long subscriberIndex) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("status").eq(0));
        return dynamicQuery(query);
    }


    @Override
    public List<FreezeRequests> getSubscriberCurrentYearActiveFreezeRequests(Long subscriberIndex) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("status").eq(1));
        return dynamicQuery(query);
    }


    @Override
    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("status").eq(2)).addOrder(OrderFactoryUtil.desc("unFreezeRequestDate"));
        return dynamicQuery(query);
    }


    @Override
    public List<FreezeRequests> getSubscriberCurrentYearUnFreezeRequests(Long subscriberIndex, int maxLimit) throws SystemException
    {
        DynamicQuery query = super.dynamicQuery().add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("status").eq(2)).addOrder(OrderFactoryUtil.desc("unFreezeRequestDate"));
        if (maxLimit > 0)
        {
            return dynamicQuery(query, 0, maxLimit);
        }
        return dynamicQuery(query);
    }


    // CRUD Operations
    @Override
    public FreezeRequests addFreezeRequests(FreezeRequests freezeRequests) throws SystemException
    {
        freezeRequests.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addFreezeRequests(freezeRequests);
    }


    @Override
    public FreezeRequests createFreezeRequests(long freezeRequestIndex)
    {
        FreezeRequests freezeRequests = super.createFreezeRequests(freezeRequestIndex);
        freezeRequests.setCompanyId(CompanyThreadLocal.getCompanyId());
        return freezeRequests;
    }


    @Override
    public FreezeRequests updateFreezeRequests(FreezeRequests freezeRequests)
    {
        if (freezeRequests.getCompanyId() == 0)
        {
            freezeRequests.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateFreezeRequests(freezeRequests);
    }


    @Override
    public FreezeRequests fetchFreezeRequests(long freezeRequestIndex)
    {
        FreezeRequests freezeRequests = super.fetchFreezeRequests(freezeRequestIndex);
        if (freezeRequests != null && freezeRequests.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return freezeRequests;
    }


    @Override
    public FreezeRequests getFreezeRequests(long freezeRequestIndex) throws PortalException
    {
        FreezeRequests freezeRequests = super.getFreezeRequests(freezeRequestIndex);
        if (freezeRequests.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("FreezeRequests does not belong to the current company");
        }
        return freezeRequests;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof FreezeRequests)
        {
            FreezeRequests freezeRequests = (FreezeRequests) persistedModel;
            if (freezeRequests.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("FreezeRequests does not belong to the current company");
            }
        }
        return persistedModel;
    }


    @Override
    public List<FreezeRequests> getFreezeRequestses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getFreezeRequestsesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}