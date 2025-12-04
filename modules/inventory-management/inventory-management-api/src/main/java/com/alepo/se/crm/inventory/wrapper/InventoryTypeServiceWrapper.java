package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalService;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceWrapper;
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
import java.util.Set;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class InventoryTypeServiceWrapper extends InventoryTypeLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InventoryTypeServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InventoryType entity does not belong to the current company";


    public InventoryTypeServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InventoryTypeLocalService inventoryTypeLocalService)
    {
        setWrappedService(inventoryTypeLocalService);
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
    public InventoryType addInventoryType(InventoryType inventoryType) throws SystemException
    {
        inventoryType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInventoryType(inventoryType);
    }


    @Override
    public InventoryType createInventoryType(long inventoryTypeIndex)
    {
        InventoryType inventoryType = super.createInventoryType(inventoryTypeIndex);
        inventoryType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryType;
    }


    @Override
    public InventoryType deleteInventoryType(long inventoryTypeIndex) throws PortalException
    {
        InventoryType inventoryType = fetchInventoryType(inventoryTypeIndex);
        if (inventoryType == null)
        {
            throw new PortalException("InventoryType with index " + inventoryTypeIndex + " does not exist");
        }
        if (inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryType(inventoryTypeIndex);
    }


    @Override
    public InventoryType deleteInventoryType(InventoryType inventoryType) throws SystemException, AlepoRollBackException
    {
        if (inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryType(inventoryType);
    }


    @Override
    public InventoryType fetchInventoryType(long inventoryTypeIndex)
    {
        InventoryType inventoryType = super.fetchInventoryType(inventoryTypeIndex);
        if (inventoryType != null && inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch InventoryType belonging to different company");
            return null;
        }
        return inventoryType;
    }


    @Override
    public InventoryType getInventoryType(long inventoryTypeIndex) throws PortalException
    {
        InventoryType inventoryType = super.getInventoryType(inventoryTypeIndex);
        if (inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return inventoryType;
    }


    @Override
    public InventoryType updateInventoryType(InventoryType inventoryType)
    {
        if (inventoryType.getCompanyId() == 0)
        {
            inventoryType.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInventoryType(inventoryType);
    }


    // Persisted Model Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof InventoryType)
        {
            InventoryType inventoryType = (InventoryType) persistedModel;
            if (inventoryType.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    // Custom Service Methods from InventoryTypeLocalServiceImpl
    @Override
    public InventoryType getInventoryType(String inventoryTypeName) throws NoSuchInventoryTypeException, SystemException
    {
        DynamicQuery query = DynamicQueryUtil
                .addCompanyIdRestriction(super.dynamicQuery().add(PropertyFactoryUtil.forName("inventoryTypeName").eq(inventoryTypeName)));
        try
        {
            return (InventoryType) super.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    @Override
    public List<InventoryType> getSaleableDevices() throws NoSuchInventoryTypeException, SystemException
    {
        return super.getSaleableDevices(); // Already handles company ID in persistence
    }


    @Override
    public List<InventoryType> getSaleableVouchers() throws NoSuchInventoryTypeException, SystemException
    {
        return super.getSaleableVouchers(); // Already handles company ID in persistence
    }


    @Override
    public List<InventoryType> getAllSaleableInventory() throws SystemException
    {
        return super.getAllSaleableInventory(); // Already handles company ID in
                                                // persistence
    }


    @Override
    public List<InventoryType> getAllInventoryBySalableTag(String tagName) throws SystemException
    {
        return super.getAllInventoryBySalableTag(tagName); // Already handles company ID
                                                           // in persistence
    }


    @Override
    public Set<String> getAllSaleableTags() throws SystemException
    {
        return super.getAllSaleableTags(); // Uses getAllSaleableInventory which handles
                                           // company ID
    }


    @Override
    public List<InventoryType> getByCategoryAndSubcategory(int category, int subCategory) throws NoSuchInventoryTypeException, SystemException
    {
        return super.getByCategoryAndSubcategory(category, subCategory); // Already
                                                                         // handles
                                                                         // company ID in
                                                                         // persistence
    }


    // List and Count Methods
    @Override
    public List<InventoryType> getInventoryTypes(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInventoryTypesCount()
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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}