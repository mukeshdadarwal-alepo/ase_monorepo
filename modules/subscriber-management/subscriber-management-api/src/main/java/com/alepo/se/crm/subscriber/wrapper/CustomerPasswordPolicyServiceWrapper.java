package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalService;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceWrapper;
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
public class CustomerPasswordPolicyServiceWrapper extends CustomerPasswordPolicyLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CustomerPasswordPolicyServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CustomerPasswordPolicy does not exist for current company";


    public CustomerPasswordPolicyServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CustomerPasswordPolicyLocalService customerPasswordPolicyLocalService)
    {
        setWrappedService(customerPasswordPolicyLocalService);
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
    public CustomerPasswordPolicy addCustomerPasswordPolicy(CustomerPasswordPolicy customerPasswordPolicy) throws SystemException
    {
        customerPasswordPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCustomerPasswordPolicy(customerPasswordPolicy);
    }


    @Override
    public CustomerPasswordPolicy createCustomerPasswordPolicy(long policyIndex)
    {
        CustomerPasswordPolicy customerPasswordPolicy = super.createCustomerPasswordPolicy(policyIndex);
        customerPasswordPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customerPasswordPolicy;
    }


    @Override
    public CustomerPasswordPolicy deleteCustomerPasswordPolicy(long policyIndex) throws PortalException
    {
        CustomerPasswordPolicy customerPasswordPolicy = fetchCustomerPasswordPolicy(policyIndex);
        if (customerPasswordPolicy == null)
        {
            throw new PortalException("CustomerPasswordPolicy with index " + policyIndex + " does not exist");
        }
        if (customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomerPasswordPolicy(policyIndex);
    }


    @Override
    public CustomerPasswordPolicy deleteCustomerPasswordPolicy(CustomerPasswordPolicy customerPasswordPolicy) throws SystemException
    {
        if (customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomerPasswordPolicy(customerPasswordPolicy);
    }


    @Override
    public CustomerPasswordPolicy fetchCustomerPasswordPolicy(long policyIndex)
    {
        CustomerPasswordPolicy customerPasswordPolicy = super.fetchCustomerPasswordPolicy(policyIndex);
        if (customerPasswordPolicy != null && customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch CustomerPasswordPolicy belonging to different company");
            return null;
        }
        return customerPasswordPolicy;
    }


    @Override
    public CustomerPasswordPolicy getCustomerPasswordPolicy(long policyIndex) throws PortalException
    {
        CustomerPasswordPolicy customerPasswordPolicy = super.getCustomerPasswordPolicy(policyIndex);
        if (customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return customerPasswordPolicy;
    }


    @Override
    public CustomerPasswordPolicy updateCustomerPasswordPolicy(CustomerPasswordPolicy customerPasswordPolicy)
    {
        if (customerPasswordPolicy.getCompanyId() == 0)
        {
            customerPasswordPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCustomerPasswordPolicy(customerPasswordPolicy);
    }


    // List and Count methods
    @Override
    public List<CustomerPasswordPolicy> getCustomerPasswordPolicies(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCustomerPasswordPoliciesCount()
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
        if (persistedModel instanceof CustomerPasswordPolicy)
        {
            CustomerPasswordPolicy customerPasswordPolicy = (CustomerPasswordPolicy) persistedModel;
            if (customerPasswordPolicy.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CustomerPasswordPolicy)
        {
            ((CustomerPasswordPolicy) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}