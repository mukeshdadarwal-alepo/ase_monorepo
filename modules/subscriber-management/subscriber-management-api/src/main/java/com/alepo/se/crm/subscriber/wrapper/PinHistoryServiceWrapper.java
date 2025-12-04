package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.service.PinHistoryLocalService;
import com.alepo.se.crm.subscriber.service.PinHistoryLocalServiceWrapper;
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
public class PinHistoryServiceWrapper extends PinHistoryLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(PinHistoryServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "PinHistory entity does not belong to the current company";


    public PinHistoryServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(PinHistoryLocalService pinHistoryLocalService)
    {
        setWrappedService(pinHistoryLocalService);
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
    public PinHistory addPinHistory(PinHistory pinHistory) throws SystemException
    {
        pinHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addPinHistory(pinHistory);
    }


    @Override
    public PinHistory createPinHistory(long pinHistoryIndex)
    {
        PinHistory pinHistory = super.createPinHistory(pinHistoryIndex);
        pinHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pinHistory;
    }


    @Override
    public PinHistory deletePinHistory(long pinHistoryIndex) throws PortalException
    {
        PinHistory pinHistory = fetchPinHistory(pinHistoryIndex);
        if (pinHistory == null)
        {
            throw new PortalException("PinHistory with index " + pinHistoryIndex + " does not exist");
        }
        if (pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePinHistory(pinHistoryIndex);
    }


    @Override
    public PinHistory deletePinHistory(PinHistory pinHistory)
    {
        if (pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deletePinHistory(pinHistory);
    }


    @Override
    public PinHistory fetchPinHistory(long pinHistoryIndex)
    {
        PinHistory pinHistory = super.fetchPinHistory(pinHistoryIndex);
        if (pinHistory != null && pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch PinHistory belonging to different company");
            return null;
        }
        return pinHistory;
    }


    @Override
    public PinHistory getPinHistory(long pinHistoryIndex) throws PortalException
    {
        PinHistory pinHistory = super.getPinHistory(pinHistoryIndex);
        if (pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return pinHistory;
    }


    @Override
    public PinHistory updatePinHistory(PinHistory pinHistory)
    {
        if (pinHistory.getCompanyId() == 0)
        {
            pinHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updatePinHistory(pinHistory);
    }


    // List and Count methods
    @Override
    public List<PinHistory> getPinHistories(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getPinHistoriesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom finder methods
    @Override
    public List<PinHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        try
        {
            // Original implementation already includes company ID restriction in the
            // persistence layer
            return super.findBySubscriberIndex(subscriberIndex);
        }
        catch (Exception e)
        {
            _logger.error("Error finding pin history by subscriber index: " + subscriberIndex, e);
            return null;
        }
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


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof PinHistory)
        {
            PinHistory pinHistory = (PinHistory) persistedModel;
            if (pinHistory.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof PinHistory)
        {
            ((PinHistory) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}