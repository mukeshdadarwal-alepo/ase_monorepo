package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CustomerViewTab;
import com.alepo.se.crm.subscriber.service.CustomerViewTabLocalService;
import com.alepo.se.crm.subscriber.service.CustomerViewTabLocalServiceWrapper;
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
public class CustomerViewTabServiceWrapper extends CustomerViewTabLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CustomerViewTabServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CustomerViewTab entity does not belong to the current company";


    public CustomerViewTabServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CustomerViewTabLocalService customerViewTabLocalService)
    {
        setWrappedService(customerViewTabLocalService);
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
    public CustomerViewTab addCustomerViewTab(CustomerViewTab customerViewTab) throws SystemException
    {
        customerViewTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCustomerViewTab(customerViewTab);
    }


    @Override
    public CustomerViewTab createCustomerViewTab(long tabIndex)
    {
        CustomerViewTab customerViewTab = super.createCustomerViewTab(tabIndex);
        customerViewTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customerViewTab;
    }


    @Override
    public CustomerViewTab deleteCustomerViewTab(long tabIndex) throws PortalException
    {
        CustomerViewTab customerViewTab = fetchCustomerViewTab(tabIndex);
        if (customerViewTab == null)
        {
            throw new PortalException("CustomerViewTab with ID " + tabIndex + " does not exist");
        }
        if (customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomerViewTab(tabIndex);
    }


    @Override
    public CustomerViewTab deleteCustomerViewTab(CustomerViewTab customerViewTab) throws SystemException
    {
        if (customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomerViewTab(customerViewTab);
    }


    @Override
    public CustomerViewTab fetchCustomerViewTab(long tabIndex)
    {
        CustomerViewTab customerViewTab = super.fetchCustomerViewTab(tabIndex);
        if (customerViewTab != null && customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch CustomerViewTab belonging to different company");
            return null;
        }
        return customerViewTab;
    }


    @Override
    public CustomerViewTab getCustomerViewTab(long tabIndex) throws PortalException
    {
        CustomerViewTab customerViewTab = super.getCustomerViewTab(tabIndex);
        if (customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return customerViewTab;
    }


    @Override
    public CustomerViewTab updateCustomerViewTab(CustomerViewTab customerViewTab)
    {
        if (customerViewTab.getCompanyId() == 0)
        {
            customerViewTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCustomerViewTab(customerViewTab);
    }


    // List and Count Methods
    @Override
    public List<CustomerViewTab> getCustomerViewTabs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCustomerViewTabsCount()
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
        if (persistedModel instanceof CustomerViewTab)
        {
            CustomerViewTab customerViewTab = (CustomerViewTab) persistedModel;
            if (customerViewTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CustomerViewTab)
        {
            ((CustomerViewTab) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}