package com.alepo.se.config.management.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.config.management.model.DSCNotification;
import com.alepo.se.config.management.service.DSCNotificationLocalService;
import com.alepo.se.config.management.service.DSCNotificationLocalServiceWrapper;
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
public class DSCNotificationServiceWrapper extends DSCNotificationLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(DSCNotificationServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "DSCNotification entity does not belong to the current company";


    public DSCNotificationServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(DSCNotificationLocalService dscNotificationLocalService)
    {
        setWrappedService(dscNotificationLocalService);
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
    public DSCNotification addDSCNotification(DSCNotification dscNotification) throws SystemException
    {
        dscNotification.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addDSCNotification(dscNotification);
    }


    @Override
    public DSCNotification createDSCNotification(long recId)
    {
        DSCNotification dscNotification = super.createDSCNotification(recId);
        dscNotification.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dscNotification;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public DSCNotification deleteDSCNotification(long recId) throws PortalException
    {
        DSCNotification dscNotification = fetchDSCNotification(recId);
        if (dscNotification == null)
        {
            throw new PortalException("DSCNotification with ID " + recId + " does not exist");
        }
        if (dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDSCNotification(recId);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public DSCNotification deleteDSCNotification(DSCNotification dscNotification) throws SystemException
    {
        if (dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteDSCNotification(dscNotification);
    }


    @Override
    public DSCNotification fetchDSCNotification(long recId)
    {
        DSCNotification dscNotification = super.fetchDSCNotification(recId);
        if (dscNotification != null && dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch DSCNotification belonging to different company");
            return null;
        }
        return dscNotification;
    }


    @Override
    public DSCNotification getDSCNotification(long recId) throws PortalException
    {
        DSCNotification dscNotification = super.getDSCNotification(recId);
        if (dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return dscNotification;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public DSCNotification updateDSCNotification(DSCNotification dscNotification)
    {
        if (dscNotification.getCompanyId() == 0)
        {
            dscNotification.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateDSCNotification(dscNotification);
    }


    // List and Count methods
    @Override
    public List<DSCNotification> getDSCNotifications(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getDSCNotificationsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof DSCNotification)
        {
            DSCNotification dscNotification = (DSCNotification) persistedModel;
            if (dscNotification.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof DSCNotification)
        {
            ((DSCNotification) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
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
}