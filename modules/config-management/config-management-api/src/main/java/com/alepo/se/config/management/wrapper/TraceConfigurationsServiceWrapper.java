package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.TraceConfigurations;
import com.alepo.se.config.management.service.TraceConfigurationsLocalService;
import com.alepo.se.config.management.service.TraceConfigurationsLocalServiceWrapper;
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
public class TraceConfigurationsServiceWrapper extends TraceConfigurationsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(TraceConfigurationsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "TraceConfigurations entity does not belong to the current company";


    public TraceConfigurationsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(TraceConfigurationsLocalService traceConfigurationsLocalService)
    {
        setWrappedService(traceConfigurationsLocalService);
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
    public TraceConfigurations addTraceConfigurations(TraceConfigurations traceConfigurations)
    {
        traceConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addTraceConfigurations(traceConfigurations);
    }


    @Override
    public TraceConfigurations createTraceConfigurations(long recId)
    {
        TraceConfigurations traceConfigurations = super.createTraceConfigurations(recId);
        traceConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return traceConfigurations;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public TraceConfigurations deleteTraceConfigurations(long recId) throws PortalException
    {
        TraceConfigurations traceConfigurations = fetchTraceConfigurations(recId);
        if (traceConfigurations == null)
        {
            throw new PortalException("TraceConfigurations with ID " + recId + " does not exist");
        }
        if (traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTraceConfigurations(recId);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public TraceConfigurations deleteTraceConfigurations(TraceConfigurations traceConfigurations) throws SystemException
    {
        if (traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteTraceConfigurations(traceConfigurations);
    }


    @Override
    public TraceConfigurations fetchTraceConfigurations(long recId)
    {
        TraceConfigurations traceConfigurations = super.fetchTraceConfigurations(recId);
        if (traceConfigurations != null && traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch TraceConfigurations belonging to different company");
            return null;
        }
        return traceConfigurations;
    }


    @Override
    public TraceConfigurations getTraceConfigurations(long recId) throws PortalException
    {
        TraceConfigurations traceConfigurations = super.getTraceConfigurations(recId);
        if (traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return traceConfigurations;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public TraceConfigurations updateTraceConfigurations(TraceConfigurations traceConfigurations)
    {
        if (traceConfigurations.getCompanyId() == 0)
        {
            traceConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateTraceConfigurations(traceConfigurations);
    }


    // List and Count methods
    @Override
    public List<TraceConfigurations> getTraceConfigurationses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getTraceConfigurationsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TraceConfigurations)
        {
            ((TraceConfigurations) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof TraceConfigurations)
        {
            TraceConfigurations traceConfigurations = (TraceConfigurations) persistedModel;
            if (traceConfigurations.getCompanyId() != CompanyThreadLocal.getCompanyId())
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