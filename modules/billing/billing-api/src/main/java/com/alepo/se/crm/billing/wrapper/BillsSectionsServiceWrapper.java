package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.BillsSections;
import com.alepo.se.crm.billing.service.BillsSectionsLocalService;
import com.alepo.se.crm.billing.service.BillsSectionsLocalServiceWrapper;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPK;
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
public class BillsSectionsServiceWrapper extends BillsSectionsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(BillsSectionsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "BillsSections entity does not belong to the current company";


    public BillsSectionsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(BillsSectionsLocalService billsSectionsLocalService)
    {
        setWrappedService(billsSectionsLocalService);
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
    public BillsSections addBillsSections(BillsSections billsSections)
    {
        billsSections.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addBillsSections(billsSections);
    }


    @Override
    public BillsSections createBillsSections(BillsSectionsPK billsSectionsPK)
    {
        BillsSections billsSections = super.createBillsSections(billsSectionsPK);
        billsSections.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billsSections;
    }


    @Override
    public BillsSections deleteBillsSections(BillsSectionsPK billsSectionsPK) throws PortalException
    {
        BillsSections billsSections = fetchBillsSections(billsSectionsPK);
        if (billsSections == null)
        {
            throw new PortalException("BillsSections with ID " + billsSectionsPK + " does not exist");
        }
        if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillsSections(billsSectionsPK);
    }


    @Override
    public BillsSections deleteBillsSections(BillsSections billsSections)
    {
        if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteBillsSections(billsSections);
    }


    @Override
    public BillsSections fetchBillsSections(BillsSectionsPK billsSectionsPK)
    {
        BillsSections billsSections = super.fetchBillsSections(billsSectionsPK);
        if (billsSections != null && billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return billsSections;
    }


    @Override
    public BillsSections getBillsSections(BillsSectionsPK billsSectionsPK) throws PortalException
    {
        BillsSections billsSections = super.getBillsSections(billsSectionsPK);
        if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return billsSections;
    }


    @Override
    public BillsSections updateBillsSections(BillsSections billsSections)
    {
        if (billsSections.getCompanyId() == 0)
        {
            billsSections.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateBillsSections(billsSections);
    }


    // List and Count Methods
    @Override
    public List<BillsSections> getBillsSectionses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getBillsSectionsesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


    // ActionableDynamicQuery Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillsSections)
        {
            ((BillsSections) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof BillsSections)
        {
            BillsSections billsSections = (BillsSections) persistedModel;
            if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof BillsSections)
        {
            BillsSections billsSections = (BillsSections) persistedModel;
            if (billsSections.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}