package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalService;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalServiceWrapper;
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
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class AirtimeReversalsServiceWrapper extends AirtimeReversalsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(AirtimeReversalsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "AirtimeReversals entity does not belong to the current company";


    public AirtimeReversalsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(AirtimeReversalsLocalService airtimeReversalsLocalService)
    {
        setWrappedService(airtimeReversalsLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public AirtimeReversals addAirtimeReversals(AirtimeReversals airtimeReversals) throws SystemException
    {
        airtimeReversals.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addAirtimeReversals(airtimeReversals);
    }


    @Override
    public AirtimeReversals createAirtimeReversals(long airtimeReversalIndex)
    {
        AirtimeReversals airtimeReversals = super.createAirtimeReversals(airtimeReversalIndex);
        airtimeReversals.setCompanyId(CompanyThreadLocal.getCompanyId());
        return airtimeReversals;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public AirtimeReversals deleteAirtimeReversals(long airtimeReversalIndex) throws PortalException
    {
        AirtimeReversals airtimeReversals = fetchAirtimeReversals(airtimeReversalIndex);
        if (airtimeReversals == null)
        {
            throw new PortalException("AirtimeReversals with index " + airtimeReversalIndex + " does not exist");
        }
        if (airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeReversals(airtimeReversalIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public AirtimeReversals deleteAirtimeReversals(AirtimeReversals airtimeReversals)
    {
        if (airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteAirtimeReversals(airtimeReversals);
    }


    @Override
    public AirtimeReversals fetchAirtimeReversals(long airtimeReversalIndex)
    {
        AirtimeReversals airtimeReversals = super.fetchAirtimeReversals(airtimeReversalIndex);
        if (airtimeReversals != null && airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return airtimeReversals;
    }


    @Override
    public AirtimeReversals getAirtimeReversals(long airtimeReversalIndex) throws PortalException
    {
        AirtimeReversals airtimeReversals = super.getAirtimeReversals(airtimeReversalIndex);
        if (airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return airtimeReversals;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public AirtimeReversals updateAirtimeReversals(AirtimeReversals airtimeReversals)
    {
        if (airtimeReversals.getCompanyId() == 0)
        {
            airtimeReversals.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateAirtimeReversals(airtimeReversals);
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long index)
    {
        AirtimeReversals reversals = super.fetchBydispatchOrderDetailIndex(index);
        if (reversals != null && reversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return reversals;
    }


    // List and Count methods
    @Override
    public List<AirtimeReversals> getAirtimeReversalses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getAirtimeReversalsesCount()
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
        if (persistedModel instanceof AirtimeReversals)
        {
            AirtimeReversals airtimeReversals = (AirtimeReversals) persistedModel;
            if (airtimeReversals.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof AirtimeReversals)
        {
            ((AirtimeReversals) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}