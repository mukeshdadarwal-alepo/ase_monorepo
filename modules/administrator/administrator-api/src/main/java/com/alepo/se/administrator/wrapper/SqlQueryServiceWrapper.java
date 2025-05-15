package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.SqlQuery;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.SqlQueryLocalService;
import com.alepo.se.administrator.service.SqlQueryLocalServiceWrapper;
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
public class SqlQueryServiceWrapper extends SqlQueryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SqlQueryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SqlQuery entity does not belong to the current company";


    public SqlQueryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SqlQueryLocalService sqlQueryLocalService)
    {
        setWrappedService(sqlQueryLocalService);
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


    // Custom Implementation Methods
    @Override
    public List<SqlQuery> findByDatabaseType(String databaseType) throws SystemException
    {
        // No need to modify as the underlying implementation already uses
        // CompanyThreadLocal
        return super.findByDatabaseType(databaseType);
    }


    @Override
    public Map<String, String> getSQLMapByDatabaseType(String databaseType) throws SystemException
    {
        // No need to modify as it uses findByDatabaseType which already handles company
        // ID
        return super.getSQLMapByDatabaseType(databaseType);
    }


    // CRUD Operations
    @Override
    public SqlQuery addSqlQuery(SqlQuery sqlQuery)
    {
        sqlQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSqlQuery(sqlQuery);
    }


    @Override
    public SqlQuery createSqlQuery(long sqlid)
    {
        SqlQuery sqlQuery = super.createSqlQuery(sqlid);
        sqlQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        return sqlQuery;
    }


    @Override
    public SqlQuery deleteSqlQuery(long sqlid) throws PortalException
    {
        SqlQuery sqlQuery = fetchSqlQuery(sqlid);
        if (sqlQuery == null)
        {
            throw new PortalException("SqlQuery not found with ID: " + sqlid);
        }
        if (sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSqlQuery(sqlid);
    }


    @Override
    public SqlQuery deleteSqlQuery(SqlQuery sqlQuery)
    {
        if (sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSqlQuery(sqlQuery);
    }


    @Override
    public SqlQuery fetchSqlQuery(long sqlid)
    {
        SqlQuery sqlQuery = super.fetchSqlQuery(sqlid);
        if (sqlQuery != null && sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SqlQuery belonging to different company");
            return null;
        }
        return sqlQuery;
    }


    @Override
    public SqlQuery getSqlQuery(long sqlid) throws PortalException
    {
        SqlQuery sqlQuery = super.getSqlQuery(sqlid);
        if (sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return sqlQuery;
    }


    @Override
    public SqlQuery updateSqlQuery(SqlQuery sqlQuery)
    {
        if (sqlQuery.getCompanyId() == 0)
        {
            sqlQuery.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSqlQuery(sqlQuery);
    }


    // List and Count methods
    @Override
    public List<SqlQuery> getSqlQueries(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSqlQueriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery methods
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


    // PersistedModel methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SqlQuery)
        {
            SqlQuery sqlQuery = (SqlQuery) persistedModel;
            if (sqlQuery.getCompanyId() != CompanyThreadLocal.getCompanyId())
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