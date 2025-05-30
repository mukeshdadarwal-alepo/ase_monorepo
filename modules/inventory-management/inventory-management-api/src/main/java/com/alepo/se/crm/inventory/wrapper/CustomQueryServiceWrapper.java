package com.alepo.se.crm.inventory.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.inventory.model.CustomQuery;
import com.alepo.se.crm.inventory.service.CustomQueryLocalService;
import com.alepo.se.crm.inventory.service.CustomQueryLocalServiceWrapper;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class CustomQueryServiceWrapper extends CustomQueryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CustomQueryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CustomQuery entity does not belong to the current company";


    public CustomQueryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CustomQueryLocalService customQueryLocalService)
    {
        setWrappedService(customQueryLocalService);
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
    public CustomQuery addCustomQuery(CustomQuery customQuery) throws SystemException
    {
        customQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCustomQuery(customQuery);
    }


    @Override
    public CustomQuery createCustomQuery(long queryId)
    {
        CustomQuery customQuery = super.createCustomQuery(queryId);
        customQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customQuery;
    }


    @Override
    public CustomQuery deleteCustomQuery(long queryId) throws PortalException
    {
        CustomQuery customQuery = fetchCustomQuery(queryId);
        if (customQuery == null)
        {
            throw new PortalException("CustomQuery with ID " + queryId + " does not exist");
        }
        if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomQuery(queryId);
    }


    @Override
    public CustomQuery deleteCustomQuery(CustomQuery customQuery) throws SystemException
    {
        if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteCustomQuery(customQuery);
    }


    @Override
    public CustomQuery fetchCustomQuery(long queryId)
    {
        CustomQuery customQuery = super.fetchCustomQuery(queryId);
        if (customQuery != null && customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch CustomQuery belonging to different company");
            return null;
        }
        return customQuery;
    }


    @Override
    public CustomQuery getCustomQuery(long queryId) throws PortalException
    {
        CustomQuery customQuery = super.getCustomQuery(queryId);
        if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return customQuery;
    }


    @Override
    public CustomQuery updateCustomQuery(CustomQuery customQuery)
    {
        if (customQuery.getCompanyId() == 0)
        {
            customQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCustomQuery(customQuery);
    }


    // List and Count methods
    @Override
    public List<CustomQuery> getCustomQueries(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCustomQueriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom method from CustomQueryLocalServiceImpl
    @Override
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount)
    {
        // Delegate to finder while maintaining company context
        return super.queryResultSet(customQuery, filters, entityMap, filterClause, startCount, maxCount);
    }


    // Persistence Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CustomQuery)
        {
            CustomQuery customQuery = (CustomQuery) persistedModel;
            if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CustomQuery)
        {
            ((CustomQuery) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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