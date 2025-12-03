package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalService;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceWrapper;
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
public class SubscriptionIdentifierServiceWrapper extends SubscriptionIdentifierLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriptionIdentifierServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriptionIdentifier entity does not belong to the current company";


    public SubscriptionIdentifierServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriptionIdentifierLocalService subscriptionIdentifierLocalService)
    {
        setWrappedService(subscriptionIdentifierLocalService);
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
    public SubscriptionIdentifier addSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier) throws SystemException
    {
        subscriptionIdentifier.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public SubscriptionIdentifier createSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        SubscriptionIdentifier subscriptionIdentifier = super.createSubscriptionIdentifier(subscriptionIdentifierIndex);
        subscriptionIdentifier.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriptionIdentifier;
    }


    @Override
    public SubscriptionIdentifier deleteSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchSubscriptionIdentifier(subscriptionIdentifierIndex);
        if (subscriptionIdentifier == null)
        {
            throw new PortalException("SubscriptionIdentifier with ID " + subscriptionIdentifierIndex + " does not exist");
        }
        if (subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    @Override
    public SubscriptionIdentifier deleteSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        if (subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public SubscriptionIdentifier fetchSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        SubscriptionIdentifier subscriptionIdentifier = super.fetchSubscriptionIdentifier(subscriptionIdentifierIndex);
        if (subscriptionIdentifier != null && subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SubscriptionIdentifier belonging to different company");
            return null;
        }
        return subscriptionIdentifier;
    }


    @Override
    public SubscriptionIdentifier getSubscriptionIdentifier(long subscriptionIdentifierIndex) throws PortalException
    {
        SubscriptionIdentifier subscriptionIdentifier = super.getSubscriptionIdentifier(subscriptionIdentifierIndex);
        if (subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriptionIdentifier;
    }


    @Override
    public SubscriptionIdentifier updateSubscriptionIdentifier(SubscriptionIdentifier subscriptionIdentifier)
    {
        if (subscriptionIdentifier.getCompanyId() == 0)
        {
            subscriptionIdentifier.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriptionIdentifier(subscriptionIdentifier);
    }


    // List and Count methods
    @Override
    public List<SubscriptionIdentifier> getSubscriptionIdentifiers(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSubscriptionIdentifiersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriptionIdentifier)
        {
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) persistedModel;
            if (subscriptionIdentifier.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SubscriptionIdentifier)
        {
            ((SubscriptionIdentifier) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}