package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;
import com.alepo.se.crm.inventory.service.InventoryDepletionThresholdLocalService;
import com.alepo.se.crm.inventory.service.InventoryDepletionThresholdLocalServiceWrapper;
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
public class InventoryDepletionThresholdServiceWrapper extends InventoryDepletionThresholdLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InventoryDepletionThresholdServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InventoryDepletionThreshold entity does not belong to the current company";


    public InventoryDepletionThresholdServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InventoryDepletionThresholdLocalService inventoryDepletionThresholdLocalService)
    {
        setWrappedService(inventoryDepletionThresholdLocalService);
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
    public InventoryDepletionThreshold addInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold) throws SystemException
    {
        inventoryDepletionThreshold.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    @Override
    public InventoryDepletionThreshold createInventoryDepletionThreshold(long thresholdIndex)
    {
        InventoryDepletionThreshold threshold = super.createInventoryDepletionThreshold(thresholdIndex);
        threshold.setCompanyId(CompanyThreadLocal.getCompanyId());
        return threshold;
    }


    @Override
    public InventoryDepletionThreshold deleteInventoryDepletionThreshold(long thresholdIndex) throws PortalException
    {
        InventoryDepletionThreshold threshold = fetchInventoryDepletionThreshold(thresholdIndex);
        if (threshold == null)
        {
            throw new PortalException("InventoryDepletionThreshold with index " + thresholdIndex + " does not exist");
        }
        if (threshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryDepletionThreshold(thresholdIndex);
    }


    @Override
    public InventoryDepletionThreshold deleteInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        if (inventoryDepletionThreshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    @Override
    public InventoryDepletionThreshold fetchInventoryDepletionThreshold(long thresholdIndex)
    {
        InventoryDepletionThreshold threshold = super.fetchInventoryDepletionThreshold(thresholdIndex);
        if (threshold != null && threshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch InventoryDepletionThreshold belonging to different company");
            return null;
        }
        return threshold;
    }


    @Override
    public InventoryDepletionThreshold getInventoryDepletionThreshold(long thresholdIndex) throws PortalException
    {
        InventoryDepletionThreshold threshold = super.getInventoryDepletionThreshold(thresholdIndex);
        if (threshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return threshold;
    }


    @Override
    public InventoryDepletionThreshold updateInventoryDepletionThreshold(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        if (inventoryDepletionThreshold.getCompanyId() == 0)
        {
            inventoryDepletionThreshold.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (inventoryDepletionThreshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInventoryDepletionThreshold(inventoryDepletionThreshold);
    }


    // List and Count Methods
    @Override
    public List<InventoryDepletionThreshold> getInventoryDepletionThresholds(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInventoryDepletionThresholdsCount()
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof InventoryDepletionThreshold)
        {
            InventoryDepletionThreshold threshold = (InventoryDepletionThreshold) persistedModel;
            if (threshold.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof InventoryDepletionThreshold)
        {
            ((InventoryDepletionThreshold) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    // Custom Methods from LocalServiceImpl
    @Override
    public InventoryDepletionThreshold getInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex)
    {
        return super.getInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex);
    }


    @Override
    public List<InventoryDepletionThreshold> getByAffiliateIndex(long affiliateIndex)
    {
        return super.getByAffiliateIndex(affiliateIndex);
    }


    @Override
    public java.util.Map<Long, Long> getDepletionThresholdList(long affiliateIndex)
    {
        return super.getDepletionThresholdList(affiliateIndex);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}