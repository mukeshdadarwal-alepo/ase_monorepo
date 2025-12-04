package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalService;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceWrapper;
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
public class InventoryRepositoryServiceWrapper extends InventoryRepositoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(InventoryRepositoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "InventoryRepository entity does not belong to the current company";


    public InventoryRepositoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(InventoryRepositoryLocalService inventoryRepositoryLocalService)
    {
        setWrappedService(inventoryRepositoryLocalService);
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
    public InventoryRepository addInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        inventoryRepository.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addInventoryRepository(inventoryRepository);
    }


    @Override
    public InventoryRepository createInventoryRepository(long inventoryRepositoryIndex)
    {
        InventoryRepository inventoryRepository = super.createInventoryRepository(inventoryRepositoryIndex);
        inventoryRepository.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryRepository;
    }


    @Override
    public InventoryRepository deleteInventoryRepository(long inventoryRepositoryIndex) throws PortalException
    {
        InventoryRepository inventoryRepository = fetchInventoryRepository(inventoryRepositoryIndex);
        if (inventoryRepository == null)
        {
            throw new PortalException("InventoryRepository with index " + inventoryRepositoryIndex + " does not exist");
        }
        if (inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryRepository(inventoryRepositoryIndex);
    }


    @Override
    public InventoryRepository deleteInventoryRepository(InventoryRepository inventoryRepository)
            throws SystemException, PortalException, AlepoRollBackException
    {
        if (inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteInventoryRepository(inventoryRepository);
    }


    @Override
    public InventoryRepository fetchInventoryRepository(long inventoryRepositoryIndex)
    {
        InventoryRepository inventoryRepository = super.fetchInventoryRepository(inventoryRepositoryIndex);
        if (inventoryRepository != null && inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch InventoryRepository belonging to different company");
            return null;
        }
        return inventoryRepository;
    }


    @Override
    public InventoryRepository getInventoryRepository(long inventoryRepositoryIndex) throws PortalException
    {
        InventoryRepository inventoryRepository = super.getInventoryRepository(inventoryRepositoryIndex);
        if (inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return inventoryRepository;
    }


    @Override
    public InventoryRepository updateInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        if (inventoryRepository.getCompanyId() == 0)
        {
            inventoryRepository.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateInventoryRepository(inventoryRepository);
    }


    // List and Count methods
    @Override
    public List<InventoryRepository> getInventoryRepositories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getInventoryRepositoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) persistedModel;
            if (inventoryRepository.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof InventoryRepository)
        {
            ((InventoryRepository) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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