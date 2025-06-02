package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs;
import com.alepo.se.crm.provisioning.service.ProvisioningRetryLogsLocalService;
import com.alepo.se.crm.provisioning.service.ProvisioningRetryLogsLocalServiceWrapper;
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
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ProvisioningRetryLogsServiceWrapper extends ProvisioningRetryLogsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ProvisioningRetryLogsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ProvisioningRetryLogs entity does not belong to the current company";


    public ProvisioningRetryLogsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(ProvisioningRetryLogsLocalService provisioningRetryLogsLocalService)
    {
        setWrappedService(provisioningRetryLogsLocalService);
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
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningRetryLogs addProvisioningRetryLogs(ProvisioningRetryLogs provisioningRetryLogs) throws SystemException
    {
        provisioningRetryLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addProvisioningRetryLogs(provisioningRetryLogs);
    }


    @Override
    public ProvisioningRetryLogs createProvisioningRetryLogs(long provisioningRetryLogIndex)
    {
        ProvisioningRetryLogs provisioningRetryLogs = super.createProvisioningRetryLogs(provisioningRetryLogIndex);
        provisioningRetryLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningRetryLogs;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningRetryLogs deleteProvisioningRetryLogs(long provisioningRetryLogIndex) throws PortalException
    {
        ProvisioningRetryLogs provisioningRetryLogs = fetchProvisioningRetryLogs(provisioningRetryLogIndex);
        if (provisioningRetryLogs == null)
        {
            throw new PortalException("ProvisioningRetryLogs with ID " + provisioningRetryLogIndex + " does not exist");
        }
        if (provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningRetryLogs(provisioningRetryLogIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningRetryLogs deleteProvisioningRetryLogs(ProvisioningRetryLogs provisioningRetryLogs) throws SystemException
    {
        if (provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteProvisioningRetryLogs(provisioningRetryLogs);
    }


    @Override
    public ProvisioningRetryLogs fetchProvisioningRetryLogs(long provisioningRetryLogIndex)
    {
        ProvisioningRetryLogs provisioningRetryLogs = super.fetchProvisioningRetryLogs(provisioningRetryLogIndex);
        if (provisioningRetryLogs != null && provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ProvisioningRetryLogs belonging to different company");
            return null;
        }
        return provisioningRetryLogs;
    }


    @Override
    public ProvisioningRetryLogs getProvisioningRetryLogs(long provisioningRetryLogIndex) throws PortalException
    {
        ProvisioningRetryLogs provisioningRetryLogs = super.getProvisioningRetryLogs(provisioningRetryLogIndex);
        if (provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return provisioningRetryLogs;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningRetryLogs updateProvisioningRetryLogs(ProvisioningRetryLogs provisioningRetryLogs)
    {
        if (provisioningRetryLogs.getCompanyId() == 0)
        {
            provisioningRetryLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateProvisioningRetryLogs(provisioningRetryLogs);
    }


    // List and Count methods
    @Override
    public List<ProvisioningRetryLogs> getProvisioningRetryLogses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getProvisioningRetryLogsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ProvisioningRetryLogs)
        {
            ProvisioningRetryLogs provisioningRetryLogs = (ProvisioningRetryLogs) persistedModel;
            if (provisioningRetryLogs.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ProvisioningRetryLogs)
        {
            ((ProvisioningRetryLogs) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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