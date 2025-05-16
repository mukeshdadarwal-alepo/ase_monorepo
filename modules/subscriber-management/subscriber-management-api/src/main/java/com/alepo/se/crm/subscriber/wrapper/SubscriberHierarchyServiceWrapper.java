package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceWrapper;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class SubscriberHierarchyServiceWrapper extends SubscriberHierarchyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberHierarchyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberHierarchy entity does not belong to the current company";


    public SubscriberHierarchyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberHierarchyLocalService subscriberHierarchyLocalService)
    {
        setWrappedService(subscriberHierarchyLocalService);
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
    public SubscriberHierarchy addSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy) throws SystemException
    {
        subscriberHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberHierarchy(subscriberHierarchy);
    }


    @Override
    public SubscriberHierarchy createSubscriberHierarchy(long subscriberIndex)
    {
        SubscriberHierarchy subscriberHierarchy = super.createSubscriberHierarchy(subscriberIndex);
        subscriberHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberHierarchy;
    }


    @Override
    public SubscriberHierarchy fetchSubscriberHierarchy(long subscriberIndex)
    {
        SubscriberHierarchy subscriberHierarchy = super.fetchSubscriberHierarchy(subscriberIndex);
        if (subscriberHierarchy != null && subscriberHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subscriberHierarchy;
    }


    @Override
    public SubscriberHierarchy getSubscriberHierarchy(long subscriberIndex) throws PortalException
    {
        SubscriberHierarchy subscriberHierarchy = super.getSubscriberHierarchy(subscriberIndex);
        if (subscriberHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberHierarchy;
    }


    @Override
    public SubscriberHierarchy updateSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy)
    {
        if (subscriberHierarchy.getCompanyId() == 0)
        {
            subscriberHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberHierarchy(subscriberHierarchy);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public SubscriberHierarchy findBySubscriberIndex(long subscriberIndex)
    {
        try
        {
            return super.findBySubscriberIndex(subscriberIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error in findBySubscriberIndex: " + e.getMessage(), e);
            return null;
        }
    }


    @Override
    public SubscriberHierarchy findBySubscriberId(String subscriberId)
    {
        try
        {
            return super.findBySubscriberId(subscriberId);
        }
        catch (Exception e)
        {
            _logger.error("Error in findBySubscriberId: " + e.getMessage(), e);
            return null;
        }
    }


    @Override
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex) throws SystemException
    {
        try
        {
            return super.findByParentSubscriberIndex(parentSubscriberIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error in findByParentSubscriberIndex: " + e.getMessage(), e);
            throw new SystemException(e);
        }
    }


    @Override
    public Map<Integer, SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex)
    {
        return super.getHierarchyForSubscriber(subscriberIndex);
    }


    // Additional overrides for base methods
    @Override
    public List<SubscriberHierarchy> getSubscriberHierarchies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriberHierarchiesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberHierarchy)
        {
            SubscriberHierarchy subscriberHierarchy = (SubscriberHierarchy) persistedModel;
            if (subscriberHierarchy.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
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