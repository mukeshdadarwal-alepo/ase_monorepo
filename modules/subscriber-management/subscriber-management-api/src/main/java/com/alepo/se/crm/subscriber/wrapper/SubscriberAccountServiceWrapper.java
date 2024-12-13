package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberAccountException;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;
import com.alepo.se.crm.subscriber.service.SubscriberAccountLocalService;
import com.alepo.se.crm.subscriber.service.SubscriberAccountLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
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
public class SubscriberAccountServiceWrapper extends SubscriberAccountLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SubscriberAccountServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SubscriberAccount entity does not belong to the current company";


    public SubscriberAccountServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SubscriberAccountLocalService subscriberAccountLocalService)
    {
        setWrappedService(subscriberAccountLocalService);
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


    // Custom Method Implementation
    @Override
    public SubscriberAccount getSubscriberAccountBySubscriberIndex(long subscriberIndex)
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
            query.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
            List<SubscriberAccount> results = super.dynamicQuery(query);
            return results.isEmpty() ? null : results.get(0);
        }
        catch (Exception e)
        {
            _logger.error("Error retrieving subscriber account for index: " + subscriberIndex, e);
            return null;
        }
    }


    // CRUD Operations
    @Override
    public SubscriberAccount addSubscriberAccount(SubscriberAccount subscriberAccount) throws SystemException
    {
        subscriberAccount.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSubscriberAccount(subscriberAccount);
    }


    @Override
    public SubscriberAccount createSubscriberAccount(long accountIndex)
    {
        SubscriberAccount subscriberAccount = super.createSubscriberAccount(accountIndex);
        subscriberAccount.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberAccount;
    }


    @Override
    public SubscriberAccount deleteSubscriberAccount(long accountIndex) throws PortalException
    {
        SubscriberAccount subscriberAccount = fetchSubscriberAccount(accountIndex);
        if (subscriberAccount == null)
        {
            throw new NoSuchSubscriberAccountException("SubscriberAccount with index " + accountIndex + " does not exist");
        }
        if (subscriberAccount.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSubscriberAccount(accountIndex);
    }


    @Override
    public SubscriberAccount fetchSubscriberAccount(long accountIndex)
    {
        SubscriberAccount subscriberAccount = super.fetchSubscriberAccount(accountIndex);
        if (subscriberAccount != null && subscriberAccount.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return subscriberAccount;
    }


    @Override
    public SubscriberAccount getSubscriberAccount(long accountIndex) throws PortalException
    {
        SubscriberAccount subscriberAccount = super.getSubscriberAccount(accountIndex);
        if (subscriberAccount.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return subscriberAccount;
    }


    @Override
    public SubscriberAccount updateSubscriberAccount(SubscriberAccount subscriberAccount)
    {
        if (subscriberAccount.getCompanyId() == 0)
        {
            subscriberAccount.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (subscriberAccount.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSubscriberAccount(subscriberAccount);
    }


    // List and Count Methods
    @Override
    public List<SubscriberAccount> getSubscriberAccounts(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getSubscriberAccountsCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SubscriberAccount)
        {
            SubscriberAccount subscriberAccount = (SubscriberAccount) persistedModel;
            if (subscriberAccount.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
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