package com.alepo.se.crm.subscriber.wrapper;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.query.DynamicQueryUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalService;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceWrapper;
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
public class UserBankLogServiceWrapper extends UserBankLogLocalServiceWrapper
{

    private static final Log _logger = LogFactoryUtil.getLog(UserBankLogServiceWrapper.class);
    private static final String COMPANY_MISMATCH_MESSAGE = "UserBankLog entity does not belong to the current company";


    public UserBankLogServiceWrapper()
    {
        super(null);
    }


    @Reference(unbind = "-")
    private void serviceSetter(UserBankLogLocalService userBankLogLocalService)
    {
        setWrappedService(userBankLogLocalService);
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
    public UserBankLog addUserBankLog(UserBankLog userBankLog)
    {
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return super.addUserBankLog(userBankLog);
    }


    @Override
    public UserBankLog createUserBankLog(long userBanklogIndex)
    {
        UserBankLog userBankLog = super.createUserBankLog(userBanklogIndex);
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userBankLog;
    }


    @Override
    public UserBankLog deleteUserBankLog(long userBanklogIndex) throws PortalException
    {
        UserBankLog userBankLog = fetchUserBankLog(userBanklogIndex);
        if (userBankLog == null)
        {
            throw new PortalException("UserBankLog with index " + userBanklogIndex + " does not exist");
        }
        if (userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserBankLog(userBanklogIndex);
    }


    @Override
    public UserBankLog deleteUserBankLog(UserBankLog userBankLog) throws SystemException
    {
        if (userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.deleteUserBankLog(userBankLog);
    }


    @Override
    public UserBankLog fetchUserBankLog(long userBanklogIndex)
    {
        UserBankLog userBankLog = super.fetchUserBankLog(userBanklogIndex);
        if (userBankLog != null && userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            _logger.debug("Attempted to fetch UserBankLog belonging to different company");
            return null;
        }
        return userBankLog;
    }


    @Override
    public UserBankLog getUserBankLog(long userBanklogIndex) throws PortalException
    {
        UserBankLog userBankLog = super.getUserBankLog(userBanklogIndex);
        if (userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new PortalException(COMPANY_MISMATCH_MESSAGE);
        }
        return userBankLog;
    }


    @Override
    public UserBankLog updateUserBankLog(UserBankLog userBankLog)
    {
        if (userBankLog.getCompanyId() == 0)
        {
            userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        else if (userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
        {
            throw new SystemException(COMPANY_MISMATCH_MESSAGE);
        }
        return super.updateUserBankLog(userBankLog);
    }


    // List and Count methods
    @Override
    public List<UserBankLog> getUserBankLogs(int start, int end)
    {
        return super.dynamicQuery(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()), start, end);
    }


    @Override
    public int getUserBankLogsCount()
    {
        return (int) super.dynamicQueryCount(DynamicQueryUtil.addCompanyIdRestriction(super.dynamicQuery()));
    }


    // Custom business methods with company ID handling
    @Override
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(0);
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        super.addUserBankLog(userIndex, balance, bankTypeIndex, transactionType);
    }


    @Override
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(0);
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        super.addUserBankLog(userIndex, balance, bankTypeIndex, transactionType, remark);
    }


    @Override
    public void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(0);
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        super.addBankLog(userIndex, balance, bankTypeIndex, transactionType);
    }


    @Override
    public List<UserBankLog> getAuditBankListOfSubscriber(Subscriber subscriber)
    {
        DynamicQuery query = super.dynamicQuery();
        query.add(DynamicQueryUtil.addCompanyIdRestriction(query));
        return super.getAuditBankListOfSubscriber(subscriber);
    }


    // Persisted Model methods
    @Override
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        PersistedModel persistedModel = super.getPersistedModel(primaryKeyObj);
        if (persistedModel instanceof UserBankLog)
        {
            UserBankLog userBankLog = (UserBankLog) persistedModel;
            if (userBankLog.getCompanyId() != CompanyThreadLocal.getCompanyId())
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
        if (persistedModel instanceof UserBankLog)
        {
            ((UserBankLog) persistedModel).setCompanyId(CompanyThreadLocal.getCompanyId());
        }
        return persistedModel;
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


    @Override
    public <T> T dslQuery(DSLQuery dslQuery)
    {
        return super.dslQuery(dslQuery);
    }
}