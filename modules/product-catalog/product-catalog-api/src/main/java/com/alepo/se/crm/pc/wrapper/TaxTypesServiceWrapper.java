package com.alepo.se.crm.pc.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.TaxTypesLocalService;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceWrapper;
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
public class TaxTypesServiceWrapper extends TaxTypesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TaxTypesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "TaxTypes entity does not belong to the current company";


    public TaxTypesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TaxTypesLocalService taxTypesLocalService)
    {
        setWrappedService(taxTypesLocalService);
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
    public TaxTypes addTaxTypes(TaxTypes taxTypes) throws SystemException
    {
        taxTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTaxTypes(taxTypes);
    }


    @Override
    public TaxTypes createTaxTypes(long taxTypeIndex)
    {
        TaxTypes taxTypes = super.createTaxTypes(taxTypeIndex);
        taxTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return taxTypes;
    }


    @Override
    public TaxTypes deleteTaxTypes(long taxTypeIndex) throws PortalException
    {
        TaxTypes taxTypes = fetchTaxTypes(taxTypeIndex);
        if (taxTypes == null)
        {
            throw new PortalException("TaxTypes with ID " + taxTypeIndex + " does not exist");
        }
        if (taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTaxTypes(taxTypeIndex);
    }


    @Override
    public TaxTypes deleteTaxTypes(TaxTypes taxTypes) throws AlepoRollBackException, SystemException
    {
        if (taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTaxTypes(taxTypes);
    }


    @Override
    public TaxTypes fetchTaxTypes(long taxTypeIndex)
    {
        TaxTypes taxTypes = super.fetchTaxTypes(taxTypeIndex);
        if (taxTypes != null && taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch TaxTypes belonging to different company");
            return null;
        }
        return taxTypes;
    }


    @Override
    public TaxTypes getTaxTypes(long taxTypeIndex) throws PortalException
    {
        TaxTypes taxTypes = super.getTaxTypes(taxTypeIndex);
        if (taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return taxTypes;
    }


    @Override
    public TaxTypes updateTaxTypes(TaxTypes taxTypes)
    {
        if (taxTypes.getCompanyId() == 0)
        {
            taxTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateTaxTypes(taxTypes);
    }


    // Custom methods from LocalServiceImpl
    @Override
    public TaxTypes getTaxTypes(String name) throws SystemException
    {
        // Wrap the dynamic query with company ID restriction
        DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name)));
        try
        {
            List<TaxTypes> results = super.dynamicQuery(query);
            return results.isEmpty() ? null : results.get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    // List and Count methods
    @Override
    public List<TaxTypes> getTaxTypeses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTaxTypesesCount()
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
        if (persistedModel instanceof TaxTypes)
        {
            TaxTypes taxTypes = (TaxTypes) persistedModel;
            if (taxTypes.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof TaxTypes)
        {
            ((TaxTypes) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}