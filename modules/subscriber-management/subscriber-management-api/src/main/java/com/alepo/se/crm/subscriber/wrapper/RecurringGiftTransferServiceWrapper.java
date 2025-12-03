package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;
import com.alepo.se.crm.subscriber.service.RecurringGiftTransferLocalService;
import com.alepo.se.crm.subscriber.service.RecurringGiftTransferLocalServiceWrapper;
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
public class RecurringGiftTransferServiceWrapper extends RecurringGiftTransferLocalServiceWrapper
{

    private static final String COMPANY_MISMATCH_MESSAGE = "RecurringGiftTransfer entity does not belong to the current company";


    public RecurringGiftTransferServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(RecurringGiftTransferLocalService recurringGiftTransferLocalService)
    {
        setWrappedService(recurringGiftTransferLocalService);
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
    public RecurringGiftTransfer addRecurringGiftTransfer(RecurringGiftTransfer recurringGiftTransfer) throws SystemException
    {
        recurringGiftTransfer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addRecurringGiftTransfer(recurringGiftTransfer);
    }


    @Override
    public RecurringGiftTransfer createRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        RecurringGiftTransfer recurringGiftTransfer = super.createRecurringGiftTransfer(recurringGiftTransferIndex);
        recurringGiftTransfer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return recurringGiftTransfer;
    }


    @Override
    public RecurringGiftTransfer deleteRecurringGiftTransfer(long recurringGiftTransferIndex) throws PortalException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchRecurringGiftTransfer(recurringGiftTransferIndex);
        if (recurringGiftTransfer == null)
        {
            throw new PortalException("RecurringGiftTransfer with index " + recurringGiftTransferIndex + " does not exist");
        }
        if (recurringGiftTransfer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteRecurringGiftTransfer(recurringGiftTransferIndex);
    }


    @Override
    public RecurringGiftTransfer fetchRecurringGiftTransfer(long recurringGiftTransferIndex)
    {
        RecurringGiftTransfer recurringGiftTransfer = super.fetchRecurringGiftTransfer(recurringGiftTransferIndex);
        if (recurringGiftTransfer != null && recurringGiftTransfer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return recurringGiftTransfer;
    }


    @Override
    public RecurringGiftTransfer getRecurringGiftTransfer(long recurringGiftTransferIndex) throws PortalException
    {
        RecurringGiftTransfer recurringGiftTransfer = super.getRecurringGiftTransfer(recurringGiftTransferIndex);
        if (recurringGiftTransfer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return recurringGiftTransfer;
    }


    @Override
    public RecurringGiftTransfer updateRecurringGiftTransfer(RecurringGiftTransfer recurringGiftTransfer)
    {
        if (recurringGiftTransfer.getCompanyId() == 0)
        {
            recurringGiftTransfer.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (recurringGiftTransfer.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateRecurringGiftTransfer(recurringGiftTransfer);
    }


    // List and Count methods
    @Override
    public List<RecurringGiftTransfer> getRecurringGiftTransfers(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getRecurringGiftTransfersCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof RecurringGiftTransfer)
        {
            RecurringGiftTransfer recurringGiftTransfer = (RecurringGiftTransfer) persistedModel;
            if (recurringGiftTransfer.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof RecurringGiftTransfer)
        {
            ((RecurringGiftTransfer) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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