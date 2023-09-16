package com.alepo.se.administrator.util.lock;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.osgi.service.component.annotations.Component;


/**
 * The class CustomerOperationLockService is used to create the lock object and lock the
 * operation service for a customer.
 */
@Component(property = {"service.ranking:Integer=10"}, service = OperationLockService.class)
public class CRMOperationLockImpl implements OperationLockService
{

    /** The instance. */
    private static CRMOperationLockImpl instance = new CRMOperationLockImpl();
    /** The logger_. */
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Instantiates a new customer operation lock service.
     */
    private CRMOperationLockImpl()
    {
    }


    /**
     * Returns the single instance of customer operation lock service.
     *
     * @return single instance of CustomerOperationLockService
     */
    protected static CRMOperationLockImpl getInstance()
    {
        return instance;
    }


    /**
     * Returns the operation name.
     *
     * @return the operation names
     */
    private Set<String> getOperationNames()
    {
        Set<String> operationNames = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            String confOperationNames = SystemConfigurationsLocalServiceUtil.get("LockOperationNames");
            if (confOperationNames != null)
            {
                operationNames.addAll(Arrays.asList(confOperationNames.split(",")));
            }
        }
        catch (Exception ex)
        {
            logger_.error("Failed to load operation names for locking");
        }
        return operationNames;
    }


    /**
     * Creates the lock object.
     *
     * @param ctx the ctx
     */
    @Override
    public void createLockObject(DelegateContext ctx)
    {
        if (ctx.getOperationCode() != null && getOperationNames().contains(ctx.getOperationCode()))
        {
            try
            {
                long userIndex = getUserIndexFromContext(ctx);
                createOperationLockObject(userIndex);
            }
            catch (SystemException ex)
            {
                logger_.error("Failed to create lock object, lock entry might be present in database");
            }
        }
    }


    /**
     * Creates the operation lock object.
     *
     * @param userIndex the user index
     * @throws SystemException the system exception
     */
    private void createOperationLockObject(long userIndex) throws SystemException
    {
        if (userIndex != 0L)
        {
            List<Object> lockObject = CustomQueryLocalServiceUtil
                    .queryResultSet("select userIndex from useroperationlock where userindex  = " + userIndex, 1);
            if (lockObject.isEmpty())
            {
                logger_.info("Creating lock object for userIndex " + userIndex);
                CustomQueryLocalServiceUtil.queryExecute("insert into useroperationlock (userindex) values (" + userIndex + ")", null);
            }
        }
    }


    /**
     * Returns the user index from context.
     *
     * @param ctx the ctx
     * @return the user index from context
     */
    private long getUserIndexFromContext(DelegateContext ctx)
    {
        try
        {
            if (ctx != null && hasSubscriberIdenfier(ctx))
            {
                long userIndex = 0;
                if (ctx.containsKey("subscriberId"))
                {
                    userIndex = getSubscriberIndexFromSubscriberId((String) ctx.getValue("subscriberId"));
                }
                else
                {
                    userIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
                }
                return userIndex;
            }
        }
        catch (SystemException ex)
        {
            logger_.error("failed to get subscriber index to create lock" + ex);
        }
        return 0;
    }


    /**
     * Checks for subscriber identifier.
     *
     * @param ctx the ctx
     * @return true, if successful
     */
    private boolean hasSubscriberIdenfier(DelegateContext ctx)
    {
        return ctx.containsKey("subscriberIndex") || ctx.containsKey("subscriberId");
    }


    /**
     * Returns the subscriber index from subscriber id.
     *
     * @param subscriberId the subscriber id
     * @return the subscriber index from subscriber id
     * @throws SystemException the system exception
     */
    private long getSubscriberIndexFromSubscriberId(String subscriberId) throws SystemException
    {
        List<Object> userList_ = CustomQueryLocalServiceUtil.queryResultSet("Select userIndex from users where userId=\'" + subscriberId + "\'", null,
                null, null, 1);
        if (userList_ != null && !userList_.isEmpty())
        {
            return ((Number) userList_.get(0)).longValue();
        }
        return 0;
    }


    /**
     * Returns the user operation lock.
     *
     * @param ctx the ctx
     * @return the user operation lock
     */
    @Override
    public void getUserOperationLock(DelegateContext ctx)
    {
        if (ctx.getOperationCode() != null && getOperationNames().contains(ctx.getOperationCode()))
        {
            long userIndex = getUserIndexFromContext(ctx);
            acquireLock(userIndex);
        }
    }


    /**
     * Acquires the lock.
     *
     * @param userIndex the user index
     */
    private void acquireLock(long userIndex)
    {
        if (userIndex != 0L)
        {
            try
            {
                Session session = TransactionHandlerLocalServiceUtil.getSession();
                String lockQuery = "select userindex from useroperationlock where userindex = " + userIndex + " limit 1 for update";
                if (DBManagerUtil.getDB().getDBType() == DBType.ORACLE)
                {
                    lockQuery = "SELECT userindex FROM useroperationlock WHERE userindex = " + userIndex + "  AND ROWNUM <= 1 FOR UPDATE";
                }
                SQLQuery query = session.createSQLQuery(lockQuery);
                query.list();
                logger_.info("Thread got the lock on " + userIndex + " for update");
            }
            catch (ORMException e)
            {
                throwLockException(e);
                logger_.info("Failed to acquire lock on  " + userIndex + ", allowing to process operation.");
            }
            catch (Exception ex)
            {
                logger_.info("Failed to acquire lock on  " + userIndex + ", allowing to process operation.");
            }
        }
    }


    /**
     * Throws the lock exception.
     *
     * @param e the e
     */
    private void throwLockException(ORMException e)
    {
        if (e.getMessage() != null && e.getMessage().startsWith("Lock"))
        {
            throw e;
        }
    }
}
