package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalService;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceWrapper;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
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
public class SwitchProductConfigEOPDetailsServiceWrapper extends SwitchProductConfigEOPDetailsLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(SwitchProductConfigEOPDetailsServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "SwitchProductConfigEOPDetails entity does not belong to the current company";


    public SwitchProductConfigEOPDetailsServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(SwitchProductConfigEOPDetailsLocalService service)
    {
        setWrappedService(service);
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
    public SwitchProductConfigEOPDetails addSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails details) throws SystemException
    {
        details.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addSwitchProductConfigEOPDetails(details);
    }


    @Override
    public SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        SwitchProductConfigEOPDetails details = super.createSwitchProductConfigEOPDetails(planChangeDetailsIndex);
        details.setCompanyId(CompanyThreadLocal.getCompanyId());
        return details;
    }


    @Override
    public SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(Subscriber subscriber, SubscriberDetail subscriberDetail,
            ServiceOptions serviceOption, Map<String, String> inputDataParam, long servicesTransactionIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        SwitchProductConfigEOPDetails details = super.createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption, inputDataParam,
                servicesTransactionIndex);
        details.setCompanyId(CompanyThreadLocal.getCompanyId());
        return details;
    }


    @Override
    public SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(long planChangeDetailsIndex) throws PortalException
    {
        SwitchProductConfigEOPDetails details = fetchSwitchProductConfigEOPDetails(planChangeDetailsIndex);
        if (details == null)
        {
            throw new PortalException("SwitchProductConfigEOPDetails with ID " + planChangeDetailsIndex + " does not exist");
        }
        if (details.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSwitchProductConfigEOPDetails(planChangeDetailsIndex);
    }


    @Override
    public SwitchProductConfigEOPDetails deleteSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails details)
    {
        if (details.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteSwitchProductConfigEOPDetails(details);
    }


    @Override
    public SwitchProductConfigEOPDetails fetchSwitchProductConfigEOPDetails(long planChangeDetailsIndex)
    {
        SwitchProductConfigEOPDetails details = super.fetchSwitchProductConfigEOPDetails(planChangeDetailsIndex);
        if (details != null && details.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch SwitchProductConfigEOPDetails belonging to different company");
            return null;
        }
        return details;
    }


    @Override
    public SwitchProductConfigEOPDetails getSwitchProductConfigEOPDetails(long planChangeDetailsIndex) throws PortalException
    {
        SwitchProductConfigEOPDetails details = super.getSwitchProductConfigEOPDetails(planChangeDetailsIndex);
        if (details.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return details;
    }


    @Override
    public SwitchProductConfigEOPDetails updateSwitchProductConfigEOPDetails(SwitchProductConfigEOPDetails details)
    {
        if (details.getCompanyId() == 0)
        {
            details.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (details.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateSwitchProductConfigEOPDetails(details);
    }


    // Custom finder methods with company ID restriction
    @Override
    public List<SwitchProductConfigEOPDetails> getByPlanChangeRequest(long planChangeRequestIndex) throws SystemException
    {
        return super.getByPlanChangeRequest(planChangeRequestIndex);
    }


    @Override
    public SwitchProductConfigEOPDetails getByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex) throws SystemException, NoSuchSwitchProductConfigEOPDetailsException
    {
        return super.getByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex);
    }


    @Override
    public SwitchProductConfigEOPDetails getByServiceTransactionIndex(long serviceTransactionIndex)
            throws SystemException, NoSuchSwitchProductConfigEOPDetailsException
    {
        return super.getByServiceTransactionIndex(serviceTransactionIndex);
    }


    @Override
    public List<SwitchProductConfigEOPDetails> getByUserIndex(long userIndex) throws SystemException
    {
        return super.getByUserIndex(userIndex);
    }


    @Override
    public List<SwitchProductConfigEOPDetails> getByUserIndexAndCommandState(long userIndex, int commandState) throws SystemException
    {
        return super.getByUserIndexAndCommandState(userIndex, commandState);
    }


    // List and Count methods
    @Override
    public List<SwitchProductConfigEOPDetails> getSwitchProductConfigEOPDetailses(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getSwitchProductConfigEOPDetailsesCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof SwitchProductConfigEOPDetails)
        {
            SwitchProductConfigEOPDetails details = (SwitchProductConfigEOPDetails) persistedModel;
            if (details.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof SwitchProductConfigEOPDetails)
        {
            ((SwitchProductConfigEOPDetails) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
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