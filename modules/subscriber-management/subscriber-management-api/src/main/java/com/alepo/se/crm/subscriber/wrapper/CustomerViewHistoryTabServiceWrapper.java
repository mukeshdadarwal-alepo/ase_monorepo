package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab;
import com.alepo.se.crm.subscriber.service.CustomerViewHistoryTabLocalService;
import com.alepo.se.crm.subscriber.service.CustomerViewHistoryTabLocalServiceWrapper;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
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
public class CustomerViewHistoryTabServiceWrapper extends CustomerViewHistoryTabLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "CustomerViewHistoryTab entity does not belong to the current company";


    public CustomerViewHistoryTabServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CustomerViewHistoryTabLocalService customerViewHistoryTabLocalService)
    {
        setWrappedService(customerViewHistoryTabLocalService);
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


    // CRUD Operations with Company ID handling
    @Override
    public CustomerViewHistoryTab addCustomerViewHistoryTab(CustomerViewHistoryTab customerViewHistoryTab) throws SystemException
    {
        customerViewHistoryTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCustomerViewHistoryTab(customerViewHistoryTab);
    }


    @Override
    public CustomerViewHistoryTab createCustomerViewHistoryTab(long tabIndex)
    {
        CustomerViewHistoryTab customerViewHistoryTab = super.createCustomerViewHistoryTab(tabIndex);
        customerViewHistoryTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customerViewHistoryTab;
    }


    @Override
    public CustomerViewHistoryTab fetchCustomerViewHistoryTab(long tabIndex)
    {
        CustomerViewHistoryTab customerViewHistoryTab = super.fetchCustomerViewHistoryTab(tabIndex);
        if (customerViewHistoryTab != null && customerViewHistoryTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return customerViewHistoryTab;
    }


    @Override
    public CustomerViewHistoryTab getCustomerViewHistoryTab(long tabIndex) throws PortalException
    {
        CustomerViewHistoryTab customerViewHistoryTab = super.getCustomerViewHistoryTab(tabIndex);
        if (customerViewHistoryTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return customerViewHistoryTab;
    }


    @Override
    public CustomerViewHistoryTab updateCustomerViewHistoryTab(CustomerViewHistoryTab customerViewHistoryTab)
    {
        if (customerViewHistoryTab.getCompanyId() == 0)
        {
            customerViewHistoryTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (customerViewHistoryTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCustomerViewHistoryTab(customerViewHistoryTab);
    }


    @Override
    public CustomerViewHistoryTab deleteCustomerViewHistoryTab(long tabIndex) throws PortalException
    {
        CustomerViewHistoryTab customerViewHistoryTab = fetchCustomerViewHistoryTab(tabIndex);
        if (customerViewHistoryTab == null)
        {
            throw new PortalException("CustomerViewHistoryTab with ID " + tabIndex + " does not exist");
        }
        if (customerViewHistoryTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomerViewHistoryTab(tabIndex);
    }


    // List and Count methods
    @Override
    public List<CustomerViewHistoryTab> getCustomerViewHistoryTabs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCustomerViewHistoryTabsCount()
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
        if (persistedModel instanceof CustomerViewHistoryTab)
        {
            CustomerViewHistoryTab customerViewHistoryTab = (CustomerViewHistoryTab) persistedModel;
            if (customerViewHistoryTab.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CustomerViewHistoryTab)
        {
            ((CustomerViewHistoryTab) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}