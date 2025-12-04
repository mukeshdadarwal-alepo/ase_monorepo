package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.TaxTypesExtended;
import com.alepo.se.crm.pc.service.TaxTypesExtendedLocalService;
import com.alepo.se.crm.pc.service.TaxTypesExtendedLocalServiceWrapper;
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
public class TaxTypesExtendedServiceWrapper extends TaxTypesExtendedLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TaxTypesExtendedServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "TaxTypesExtended entity does not belong to the current company";


    public TaxTypesExtendedServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TaxTypesExtendedLocalService taxTypesExtendedLocalService)
    {
        setWrappedService(taxTypesExtendedLocalService);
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
    public TaxTypesExtended addTaxTypesExtended(TaxTypesExtended taxTypesExtended)
    {
        taxTypesExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTaxTypesExtended(taxTypesExtended);
    }


    @Override
    public TaxTypesExtended createTaxTypesExtended(long taxTypeExtendedIndex)
    {
        TaxTypesExtended taxTypesExtended = super.createTaxTypesExtended(taxTypeExtendedIndex);
        taxTypesExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return taxTypesExtended;
    }


    @Override
    public TaxTypesExtended deleteTaxTypesExtended(long taxTypeExtendedIndex) throws PortalException
    {
        TaxTypesExtended taxTypesExtended = fetchTaxTypesExtended(taxTypeExtendedIndex);
        if (taxTypesExtended == null)
        {
            throw new PortalException("TaxTypesExtended with ID " + taxTypeExtendedIndex + " does not exist");
        }
        if (taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTaxTypesExtended(taxTypeExtendedIndex);
    }


    @Override
    public TaxTypesExtended deleteTaxTypesExtended(TaxTypesExtended taxTypesExtended)
    {
        if (taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTaxTypesExtended(taxTypesExtended);
    }


    @Override
    public TaxTypesExtended fetchTaxTypesExtended(long taxTypeExtendedIndex)
    {
        TaxTypesExtended taxTypesExtended = super.fetchTaxTypesExtended(taxTypeExtendedIndex);
        if (taxTypesExtended != null && taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch TaxTypesExtended belonging to different company");
            return null;
        }
        return taxTypesExtended;
    }


    @Override
    public TaxTypesExtended getTaxTypesExtended(long taxTypeExtendedIndex) throws PortalException
    {
        TaxTypesExtended taxTypesExtended = super.getTaxTypesExtended(taxTypeExtendedIndex);
        if (taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return taxTypesExtended;
    }


    @Override
    public TaxTypesExtended updateTaxTypesExtended(TaxTypesExtended taxTypesExtended)
    {
        if (taxTypesExtended.getCompanyId() == 0)
        {
            taxTypesExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateTaxTypesExtended(taxTypesExtended);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex)
    {
        // Company ID is already handled in the persistence layer call
        return super.findByTaxTypeIndex(taxTypeIndex);
    }


    // List and Count methods
    @Override
    public List<TaxTypesExtended> getTaxTypesExtendeds(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTaxTypesExtendedsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TaxTypesExtended)
        {
            TaxTypesExtended taxTypesExtended = (TaxTypesExtended) persistedModel;
            if (taxTypesExtended.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof TaxTypesExtended)
        {
            ((TaxTypesExtended) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}