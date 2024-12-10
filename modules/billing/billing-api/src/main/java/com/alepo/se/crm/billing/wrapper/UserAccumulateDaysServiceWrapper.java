package com.alepo.se.crm.billing.wrapper;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.billing.model.UserAccumulateDays;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalService;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceWrapper;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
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
public class UserAccumulateDaysServiceWrapper extends UserAccumulateDaysLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserAccumulateDaysServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "UserAccumulateDays entity does not belong to the current company";


    public UserAccumulateDaysServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserAccumulateDaysLocalService userAccumulateDaysLocalService)
    {
        setWrappedService(userAccumulateDaysLocalService);
    }


    // Custom Business Methods
    @Override
    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            String bankName) throws SystemException, NoSuchBankTypesException, NoSuchOperationsEventException
    {
        UserAccumulateDays userAccumulateDays = super.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration,
                bankName);
        userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userAccumulateDays;
    }


    @Override
    public UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            List<Long> adjustServices, String serviceIndifers) throws SystemException
    {
        UserAccumulateDays userAccumulateDays = super.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration,
                adjustServices, serviceIndifers);
        userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userAccumulateDays;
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
    public UserAccumulateDays addUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserAccumulateDays(userAccumulateDays);
    }


    @Override
    public UserAccumulateDays createUserAccumulateDays(long accumulateDaysIndex)
    {
        UserAccumulateDays userAccumulateDays = super.createUserAccumulateDays(accumulateDaysIndex);
        userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userAccumulateDays;
    }


    @Override
    public UserAccumulateDays deleteUserAccumulateDays(long accumulateDaysIndex) throws PortalException
    {
        UserAccumulateDays userAccumulateDays = fetchUserAccumulateDays(accumulateDaysIndex);
        if (userAccumulateDays == null)
        {
            throw new PortalException("UserAccumulateDays with ID " + accumulateDaysIndex + " does not exist");
        }
        if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserAccumulateDays(accumulateDaysIndex);
    }


    @Override
    public UserAccumulateDays deleteUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserAccumulateDays(userAccumulateDays);
    }


    @Override
    public UserAccumulateDays fetchUserAccumulateDays(long accumulateDaysIndex)
    {
        UserAccumulateDays userAccumulateDays = super.fetchUserAccumulateDays(accumulateDaysIndex);
        if (userAccumulateDays != null && userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            return null;
        }
        return userAccumulateDays;
    }


    @Override
    public UserAccumulateDays getUserAccumulateDays(long accumulateDaysIndex) throws PortalException
    {
        UserAccumulateDays userAccumulateDays = super.getUserAccumulateDays(accumulateDaysIndex);
        if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return userAccumulateDays;
    }


    @Override
    public UserAccumulateDays updateUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        if (userAccumulateDays.getCompanyId() == 0)
        {
            userAccumulateDays.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateUserAccumulateDays(userAccumulateDays);
    }


    // List and Count Methods
    @Override
    public List<UserAccumulateDays> getUserAccumulateDayses(int start, int end)
    {
        return dynamicQuery(dynamicQuery(), start, end);
    }


    @Override
    public int getUserAccumulateDaysesCount()
    {
        return (int) dynamicQueryCount(dynamicQuery());
    }


    // ActionableDynamicQuery Methods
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


    // PersistedModel Methods
    @Override
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.createPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserAccumulateDays)
        {
            ((UserAccumulateDays) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
    }


    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserAccumulateDays)
        {
            UserAccumulateDays userAccumulateDays = (UserAccumulateDays) persistedModel;
            if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return persistedModel;
    }


    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        if (persistedModel instanceof UserAccumulateDays)
        {
            UserAccumulateDays userAccumulateDays = (UserAccumulateDays) persistedModel;
            if (userAccumulateDays.getCompanyId() != CompanyThreadLocal.getCompanyId())
            {
                throw new PortalException(COMPANY_MISMATCH_MESSAGE);
            }
        }
        return super.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}