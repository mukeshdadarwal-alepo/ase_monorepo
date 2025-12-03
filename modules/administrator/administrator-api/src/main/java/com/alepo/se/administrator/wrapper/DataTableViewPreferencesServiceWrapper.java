package com.alepo.se.administrator.wrapper;

import com.alepo.se.administrator.model.DataTableViewPreferences;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.administrator.service.DataTableViewPreferencesLocalService;
import com.alepo.se.administrator.service.DataTableViewPreferencesLocalServiceWrapper;
import com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK;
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
public class DataTableViewPreferencesServiceWrapper extends DataTableViewPreferencesLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(DataTableViewPreferencesServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "DataTableViewPreferences entity does not belong to the current company";


    public DataTableViewPreferencesServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DataTableViewPreferencesLocalService dataTableViewPreferencesLocalService)
    {
        setWrappedService(dataTableViewPreferencesLocalService);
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


    // CRUD Operations with Company ID handling
    @Override
    public DataTableViewPreferences addDataTableViewPreferences(DataTableViewPreferences dataTableViewPreferences) throws SystemException
    {
        dataTableViewPreferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDataTableViewPreferences(dataTableViewPreferences);
    }


    @Override
    public DataTableViewPreferences createDataTableViewPreferences(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        DataTableViewPreferences preferences = super.createDataTableViewPreferences(dataTableViewPreferencesPK);
        preferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        return preferences;
    }


    @Override
    public DataTableViewPreferences deleteDataTableViewPreferences(DataTableViewPreferencesPK dataTableViewPreferencesPK) throws PortalException
    {
        DataTableViewPreferences preferences = fetchDataTableViewPreferences(dataTableViewPreferencesPK);
        if (preferences == null)
        {
            throw new PortalException("DataTableViewPreferences not found with ID: " + dataTableViewPreferencesPK);
        }
        if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDataTableViewPreferences(dataTableViewPreferencesPK);
    }


    @Override
    public DataTableViewPreferences fetchDataTableViewPreferences(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        DataTableViewPreferences preferences = super.fetchDataTableViewPreferences(dataTableViewPreferencesPK);
        if (preferences != null && preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch DataTableViewPreferences belonging to different company");
            return null;
        }
        return preferences;
    }


    @Override
    public DataTableViewPreferences getDataTableViewPreferences(DataTableViewPreferencesPK dataTableViewPreferencesPK) throws PortalException
    {
        DataTableViewPreferences preferences = super.getDataTableViewPreferences(dataTableViewPreferencesPK);
        if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return preferences;
    }


    @Override
    public DataTableViewPreferences updateDataTableViewPreferences(DataTableViewPreferences dataTableViewPreferences)
    {
        if (dataTableViewPreferences.getCompanyId() == 0)
        {
            dataTableViewPreferences.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (dataTableViewPreferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateDataTableViewPreferences(dataTableViewPreferences);
    }


    // List and Count methods with company restriction
    @Override
    public List<DataTableViewPreferences> getDataTableViewPreferenceses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDataTableViewPreferencesesCount()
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
        if (persistedModel instanceof DataTableViewPreferences)
        {
            DataTableViewPreferences preferences = (DataTableViewPreferences) persistedModel;
            if (preferences.getCompanyId() != CompanyThreadLocal.getCompanyId())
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