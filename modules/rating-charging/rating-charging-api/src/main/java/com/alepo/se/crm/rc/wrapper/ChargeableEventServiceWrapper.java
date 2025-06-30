package com.alepo.se.crm.rc.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.rc.model.ChargeableEvent;
import com.alepo.se.crm.rc.service.ChargeableEventLocalService;
import com.alepo.se.crm.rc.service.ChargeableEventLocalServiceWrapper;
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
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Service wrapper for ChargeableEventLocalService that provides multi-tenancy support by
 * automatically filtering operations based on the current company context.
 * 
 * This wrapper ensures that all CRUD operations and queries are scoped to the current
 * company, preventing data leakage between different tenant companies in a multi-tenant
 * Liferay deployment.
 * 
 * @author mukesh.dadarwal
 *
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class ChargeableEventServiceWrapper extends ChargeableEventLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(ChargeableEventServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "ChargeableEvent entity does not belong to the current company";


    /**
     * Default constructor for ChargeableEventServiceWrapper. Initializes a new instance
     * of the wrapper for chargeable event service operations.
     */
    public ChargeableEventServiceWrapper()
    {
        super(null);
    }


    /**
     * Sets the local chargeable event service instance. This method is used internally to
     * inject the chargeable event service dependency.
     *
     * @param chargeableEventLocalService The ChargeableEventLocalService instance to be
     *            used by this wrapper.
     */
    @Reference(unbind = "-")
    private void serviceSetter(ChargeableEventLocalService chargeableEventLocalService)
    {
        setWrappedService(chargeableEventLocalService);
    }


    // Dynamic Query Methods with Company ID Restriction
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


    // CRUD Operations with Company Context
    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ChargeableEvent addChargeableEvent(ChargeableEvent chargeableEvent)
    {
        chargeableEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addChargeableEvent(chargeableEvent);
    }


    @Override
    @Transactional(enabled = false)
    public ChargeableEvent createChargeableEvent(long chargeableEventIndex)
    {
        ChargeableEvent chargeableEvent = super.createChargeableEvent(chargeableEventIndex);
        chargeableEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        return chargeableEvent;
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ChargeableEvent deleteChargeableEvent(long chargeableEventIndex) throws PortalException
    {
        ChargeableEvent chargeableEvent = fetchChargeableEvent(chargeableEventIndex);
        if (chargeableEvent == null)
        {
            throw new PortalException("ChargeableEvent with index " + chargeableEventIndex + " does not exist");
        }
        if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteChargeableEvent(chargeableEventIndex);
    }


    @Override
    @Indexable(type = IndexableType.DELETE)
    public ChargeableEvent deleteChargeableEvent(ChargeableEvent chargeableEvent)
    {
        if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteChargeableEvent(chargeableEvent);
    }


    @Override
    public ChargeableEvent fetchChargeableEvent(long chargeableEventIndex)
    {
        ChargeableEvent chargeableEvent = super.fetchChargeableEvent(chargeableEventIndex);
        if (chargeableEvent != null && chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch ChargeableEvent belonging to different company");
            return null;
        }
        return chargeableEvent;
    }


    @Override
    public ChargeableEvent getChargeableEvent(long chargeableEventIndex) throws PortalException
    {
        ChargeableEvent chargeableEvent = super.getChargeableEvent(chargeableEventIndex);
        if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return chargeableEvent;
    }


    @Override
    @Indexable(type = IndexableType.REINDEX)
    public ChargeableEvent updateChargeableEvent(ChargeableEvent chargeableEvent)
    {
        if (chargeableEvent.getCompanyId() == 0)
        {
            chargeableEvent.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateChargeableEvent(chargeableEvent);
    }


    // List and Count methods with Company Filtering
    @Override
    public List<ChargeableEvent> getChargeableEvents(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getChargeableEventsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // ActionableDynamicQuery methods with Company Context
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


    // PersistedModel methods with Company Context
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof ChargeableEvent)
        {
            ChargeableEvent chargeableEvent = (ChargeableEvent) persistedModel;
            if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof ChargeableEvent)
        {
            ((ChargeableEvent) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof ChargeableEvent)
        {
            ChargeableEvent chargeableEvent = (ChargeableEvent) persistedModel;
            if (chargeableEvent.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    // DSL Query - passed through without modification as it's typically used for complex
    // queries
    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}