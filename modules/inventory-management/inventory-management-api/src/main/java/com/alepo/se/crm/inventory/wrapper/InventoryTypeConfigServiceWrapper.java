package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.InventoryTypeConfig;
import com.alepo.se.crm.inventory.service.InventoryTypeConfigLocalService;
import com.alepo.se.crm.inventory.service.InventoryTypeConfigLocalServiceWrapper;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.model.TaxTypes;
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
public class InventoryTypeConfigServiceWrapper extends InventoryTypeConfigLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InventoryTypeConfigServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InventoryTypeConfig entity does not belong to the current company";


    public InventoryTypeConfigServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InventoryTypeConfigLocalService inventoryTypeConfigLocalService)
    {
        setWrappedService(inventoryTypeConfigLocalService);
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


    // Override base CRUD operations with company ID handling
    @Override
    public InventoryTypeConfig addInventoryTypeConfig(InventoryTypeConfig inventoryTypeConfig) throws SystemException
    {
        inventoryTypeConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInventoryTypeConfig(inventoryTypeConfig);
    }


    @Override
    public InventoryTypeConfig createInventoryTypeConfig(long configIndex)
    {
        InventoryTypeConfig inventoryTypeConfig = super.createInventoryTypeConfig(configIndex);
        inventoryTypeConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryTypeConfig;
    }


    @Override
    public InventoryTypeConfig fetchInventoryTypeConfig(long configIndex)
    {
        InventoryTypeConfig inventoryTypeConfig = super.fetchInventoryTypeConfig(configIndex);
        if (inventoryTypeConfig != null && inventoryTypeConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return inventoryTypeConfig;
    }


    @Override
    public InventoryTypeConfig getInventoryTypeConfig(long configIndex) throws PortalException
    {
        InventoryTypeConfig inventoryTypeConfig = super.getInventoryTypeConfig(configIndex);
        if (inventoryTypeConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return inventoryTypeConfig;
    }


    @Override
    public InventoryTypeConfig updateInventoryTypeConfig(InventoryTypeConfig inventoryTypeConfig)
    {
        if (inventoryTypeConfig.getCompanyId() == 0)
        {
            inventoryTypeConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (inventoryTypeConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInventoryTypeConfig(inventoryTypeConfig);
    }


    // Implementation specific methods with company ID handling
    @Override
    public InventoryTypeConfig getConfigByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery());
            return super.getConfigByInventoryTypeIndex(inventoryTypeIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error fetching config for inventory type index: " + inventoryTypeIndex, e);
            return null;
        }
    }


    @Override
    public DiscountPolicies getDiscountPolicyByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            return super.getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error fetching discount policy for inventory type index: " + inventoryTypeIndex, e);
            return null;
        }
    }


    @Override
    public TaxTypes getTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            return super.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error fetching tax types for inventory type index: " + inventoryTypeIndex, e);
            return null;
        }
    }


    @Override
    public List<TaxTypes> getStateTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            return super.getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error fetching state tax types for inventory type index: " + inventoryTypeIndex, e);
            return null;
        }
    }


    // Additional wrapper methods for base operations
    @Override
    public List<InventoryTypeConfig> getInventoryTypeConfigs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInventoryTypeConfigsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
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
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof InventoryTypeConfig)
        {
            InventoryTypeConfig inventoryTypeConfig = (InventoryTypeConfig) persistedModel;
            if (inventoryTypeConfig.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}