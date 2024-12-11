package com.alepo.se.crm.provisioning.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalService;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceWrapper;
import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK;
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
public class CorrelationIdsServiceWrapper extends CorrelationIdsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(CorrelationIdsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "CorrelationIds entity does not belong to the current company";


    public CorrelationIdsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(CorrelationIdsLocalService correlationIdsLocalService)
    {
        setWrappedService(correlationIdsLocalService);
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
    public CorrelationIds addCorrelationIds(CorrelationIds correlationIds) throws SystemException
    {
        correlationIds.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addCorrelationIds(correlationIds);
    }


    @Override
    public CorrelationIds createCorrelationIds(CorrelationIdsPK correlationIdsPK)
    {
        CorrelationIds correlationIds = super.createCorrelationIds(correlationIdsPK);
        correlationIds.setCompanyId(CompanyThreadLocal.getCompanyId());
        return correlationIds;
    }


    @Override
    public CorrelationIds fetchCorrelationIds(CorrelationIdsPK correlationIdsPK)
    {
        CorrelationIds correlationIds = super.fetchCorrelationIds(correlationIdsPK);
        if (correlationIds != null && correlationIds.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return correlationIds;
    }


    @Override
    public CorrelationIds getCorrelationIds(CorrelationIdsPK correlationIdsPK) throws PortalException
    {
        CorrelationIds correlationIds = super.getCorrelationIds(correlationIdsPK);
        if (correlationIds.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return correlationIds;
    }


    @Override
    public CorrelationIds updateCorrelationIds(CorrelationIds correlationIds)
    {
        if (correlationIds.getCompanyId() == 0)
        {
            correlationIds.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (correlationIds.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateCorrelationIds(correlationIds);
    }


    // List and Count methods
    @Override
    public List<CorrelationIds> getCorrelationIdses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getCorrelationIdsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Actionable Dynamic Query methods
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
        if (persistedModel instanceof CorrelationIds)
        {
            CorrelationIds correlationIds = (CorrelationIds) persistedModel;
            if (correlationIds.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof CorrelationIds)
        {
            ((CorrelationIds) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}