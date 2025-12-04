package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.CustomQuery;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalService;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceWrapper;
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
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class CustomQueryServiceWrapper extends CustomQueryLocalServiceWrapper
{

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


    // Custom Implementation Method
    @Override
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount)
    {
        // Pass through to the original implementation as this is a custom finder method
        return super.queryResultSet(customQuery, filters, entityMap, filterClause, startCount, maxCount);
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
    public CustomQuery updateCustomQuery(CustomQuery customQuery)
    {
        if (customQuery.getCompanyId() == 0)
        {
            customQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return super.updateCustomQuery(customQuery);
    }


    @Override
    public CustomQuery deleteCustomQuery(long queryId) throws PortalException
    {
        CustomQuery customQuery = super.fetchCustomQuery(queryId);
        if (customQuery != null && customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException("CustomQuery does not belong to the current company");
        }
        return super.deleteCustomQuery(queryId);
    }


    @Override
    public CustomQuery fetchCustomQuery(long queryId)
    {
        CustomQuery customQuery = super.fetchCustomQuery(queryId);
        if (customQuery != null && customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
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
            throw new PortalException("CustomQuery does not belong to the current company");
        }
        return customQuery;
    }


    // List and Count Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof CustomQuery)
        {
            CustomQuery customQuery = (CustomQuery) persistedModel;
            if (customQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException("CustomQuery does not belong to the current company");
            }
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