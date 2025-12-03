package com.alepo.se.crm.tt.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.tt.model.EntityLocks;
import com.alepo.se.crm.tt.service.EntityLocksLocalService;
import com.alepo.se.crm.tt.service.EntityLocksLocalServiceWrapper;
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
public class EntityLocksServiceWrapper extends EntityLocksLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(EntityLocksServiceWrapper.class);


    public EntityLocksServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(EntityLocksLocalService entityLocksLocalService)
    {
        setWrappedService(entityLocksLocalService);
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


    // Override custom methods from EntityLocksLocalServiceImpl
    @Override
    public EntityLocks deleteEntityLocks(String entityName, long lockIndex) throws PortalException, SystemException
    {
        try
        {
            EntityLocks lockObj = super.createEntityLocks(0L);
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("lockID").eq(lockIndex)).add(PropertyFactoryUtil.forName("entity").eq(entityName)));
            List<Object> listEntity = super.dynamicQuery(query);
            if (!listEntity.isEmpty())
            {
                for (Object object : listEntity)
                {
                    lockObj = (EntityLocks) object;
                }
                if (lockObj.getCompanyId() != CompanyThreadLocal.getCompanyId())
                {
                    throw new PortalException("EntityLocks does not exist for current company");
                }
            }
            _logger.debug("Deleting the EntityLocks record with ID: " + lockIndex);
            return super.deleteEntityLocks(lockObj.getLockIndex());
        }
        catch (Exception e)
        {
            _logger.error("Error while deleting the EntityLocks record with ID: " + lockIndex + " - " + e.getMessage());
            throw new SystemException(e);
        }
    }


    @Override
    public EntityLocks getEntityLocks(String entityName, long lockIndex) throws PortalException, SystemException
    {
        EntityLocks lockObj = super.createEntityLocks(0L);
        try
        {
            DynamicQuery query = DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("lockID").eq(lockIndex)).add(PropertyFactoryUtil.forName("entity").eq(entityName)));
            List<Object> listEntity = super.dynamicQuery(query);
            if (!listEntity.isEmpty())
            {
                for (Object object : listEntity)
                {
                    lockObj = (EntityLocks) object;
                }
                if (lockObj.getCompanyId() != CompanyThreadLocal.getCompanyId())
                {
                    throw new PortalException("EntityLocks does not exist for current company");
                }
            }
            _logger.debug("Reading the EntityLocks record with ID: " + lockIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error while getting the EntityLocks record with ID: " + lockIndex + " - " + e.getMessage());
            throw new SystemException(e);
        }
        return lockObj;
    }


    // Base CRUD operations with company ID handling
    @Override
    public EntityLocks addEntityLocks(EntityLocks entityLocks) throws SystemException
    {
        entityLocks.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addEntityLocks(entityLocks);
    }


    @Override
    public EntityLocks createEntityLocks(long lockIndex)
    {
        EntityLocks entityLocks = super.createEntityLocks(lockIndex);
        entityLocks.setCompanyId(CompanyThreadLocal.getCompanyId());
        return entityLocks;
    }


    @Override
    public EntityLocks updateEntityLocks(EntityLocks entityLocks)
    {
        if (entityLocks.getCompanyId() == 0)
        {
            entityLocks.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateEntityLocks(entityLocks);
    }


    @Override
    public EntityLocks fetchEntityLocks(long lockIndex)
    {
        EntityLocks entityLocks = super.fetchEntityLocks(lockIndex);
        if (entityLocks != null && entityLocks.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return entityLocks;
    }


    @Override
    public EntityLocks getEntityLocks(long lockIndex) throws PortalException
    {
        EntityLocks entityLocks = super.getEntityLocks(lockIndex);
        if (entityLocks.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("EntityLocks does not exist for current company");
        }
        return entityLocks;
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
    public List<EntityLocks> getEntityLockses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getEntityLocksesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof EntityLocks)
        {
            EntityLocks entityLocks = (EntityLocks) persistedModel;
            if (entityLocks.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("EntityLocks does not exist for current company");
            }
        }
        return persistedModel;
    }
}