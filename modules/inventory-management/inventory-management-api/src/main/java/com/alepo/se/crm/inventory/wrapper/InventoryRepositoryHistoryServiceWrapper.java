package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;
import com.alepo.se.crm.inventory.service.InventoryRepositoryHistoryLocalService;
import com.alepo.se.crm.inventory.service.InventoryRepositoryHistoryLocalServiceWrapper;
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
public class InventoryRepositoryHistoryServiceWrapper extends InventoryRepositoryHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InventoryRepositoryHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InventoryRepositoryHistory entity does not belong to the current company";


    public InventoryRepositoryHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InventoryRepositoryHistoryLocalService inventoryRepositoryHistoryLocalService)
    {
        setWrappedService(inventoryRepositoryHistoryLocalService);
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
    public InventoryRepositoryHistory addInventoryRepositoryHistory(InventoryRepositoryHistory inventoryRepositoryHistory) throws SystemException
    {
        inventoryRepositoryHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    @Override
    public InventoryRepositoryHistory createInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
    {
        InventoryRepositoryHistory history = super.createInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
        history.setCompanyId(CompanyThreadLocal.getCompanyId());
        return history;
    }


    @Override
    public InventoryRepositoryHistory fetchInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex)
    {
        InventoryRepositoryHistory history = super.fetchInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
        if (history != null && history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return history;
    }


    @Override
    public InventoryRepositoryHistory getInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex) throws PortalException
    {
        InventoryRepositoryHistory history = super.getInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
        if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return history;
    }


    @Override
    public InventoryRepositoryHistory deleteInventoryRepositoryHistory(long inventoryRepositoryHistoryIndex) throws PortalException
    {
        InventoryRepositoryHistory history = getInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
        if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryRepositoryHistory(inventoryRepositoryHistoryIndex);
    }


    @Override
    public InventoryRepositoryHistory deleteInventoryRepositoryHistory(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        if (inventoryRepositoryHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    @Override
    public InventoryRepositoryHistory updateInventoryRepositoryHistory(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        if (inventoryRepositoryHistory.getCompanyId() == 0)
        {
            inventoryRepositoryHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (inventoryRepositoryHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInventoryRepositoryHistory(inventoryRepositoryHistory);
    }


    // List and Count methods
    @Override
    public List<InventoryRepositoryHistory> getInventoryRepositoryHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInventoryRepositoryHistoriesCount()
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
        if (persistedModel instanceof InventoryRepositoryHistory)
        {
            InventoryRepositoryHistory history = (InventoryRepositoryHistory) persistedModel;
            if (history.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof InventoryRepositoryHistory)
        {
            ((InventoryRepositoryHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}