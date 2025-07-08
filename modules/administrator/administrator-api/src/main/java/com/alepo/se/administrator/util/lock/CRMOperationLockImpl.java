package com.alepo.se.administrator.util.lock;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.dao.db.DBType;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.osgi.service.component.annotations.Component;


/**
 * The CRMOperationLockImpl class implements the OperationLockService interface, providing
 * a concrete implementation for handling operation locks in a CRM system. This class
 * ensures that concurrent operations do not interfere with each other, maintaining data
 * integrity and consistency across the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = {"service.ranking:Integer=10"}, service = OperationLockService.class)
public class CRMOperationLockImpl implements OperationLockService
{

    /**
     * The static instance of the CRMOperationLockImpl class that is initialized at the
     * time of class loading. This instance is private and static, ensuring that it is
     * accessible only within the class and that only one instance is created as per the
     * Singleton design pattern.
     *
     * @AIGeneratedComment.
     */
    private static CRMOperationLockImpl instance = new CRMOperationLockImpl();
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Private constructor for CRMOperationLockImpl class to prevent instantiation. This
     * class follows the Singleton design pattern to ensure that only one instance of the
     * operation lock service is created, providing a centralized control mechanism.
     *
     * @AIGeneratedComment.
     */
    private CRMOperationLockImpl()
    {
    }


    /**
     * Provides the singleton instance of the CRMOperationLockImpl class. This method
     * ensures that only one instance of the lock implementation is used throughout the
     * system, providing a centralized locking mechanism.
     *
     * @return The singleton instance of CRMOperationLockImpl.
     *
     * @AIGeneratedComment.
     */
    protected static CRMOperationLockImpl getInstance()
    {
        return instance;
    }


    /**
     * Retrieves a set of operation names that are lockable. This method provides a list
     * of operation names that require synchronization to prevent concurrent access
     * issues.
     *
     * @return A Set of operation names that can be locked.
     *
     * @AIGeneratedComment.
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
     * Creates a lock object for user operations within the given delegate context. This
     * method is a higher-level operation that abstracts the details of lock object
     * creation based on the context of the operation.
     *
     * @param ctx The delegate context for which the lock object needs to be created.
     *
     * @AIGeneratedComment.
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
     * Creates a lock object for a user operation based on the user index. This method is
     * responsible for initializing the lock object that will be used to synchronize
     * access to a particular user's data.
     *
     * @param userIndex The index of the user for whom the lock object is to be created.
     * @throws SystemException if there is an error during lock object creation.
     *
     * @AIGeneratedComment.
     */
    private void createOperationLockObject(long userIndex) throws SystemException
    {
        if (userIndex != 0L)
        {
            String checkQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USEROPERATIONLOCK.CHECK_EXISTS");
            checkQuery = checkQuery.replace("${USERINDEX}", String.valueOf(userIndex));
            List<Object> lockObject = CustomQueryLocalServiceUtil.queryResultSet(checkQuery, 1);
            if (lockObject.isEmpty())
            {
                logger_.info("Creating lock object for userIndex " + userIndex);
                String insertQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USEROPERATIONLOCK.INSERT");
                insertQuery = insertQuery.replace("${USERINDEX}", String.valueOf(userIndex));
                insertQuery = insertQuery.replace("${companyId}", String.valueOf(CompanyThreadLocal.getCompanyId()));
                CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
            }
        }
    }


    /**
     * Extracts the user index from the delegate context. This method is used to identify
     * the user associated with a particular context, which is necessary for locking and
     * other user-specific operations.
     *
     * @param ctx The delegate context containing the user information.
     * @return The user index extracted from the context.
     *
     * @AIGeneratedComment.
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
     * Checks if the delegate context contains a subscriber identifier. This method is
     * used to determine if the context has the necessary information to proceed with
     * subscriber-related operations.
     *
     * @param ctx The delegate context to be checked.
     * @return true if the context contains a subscriber identifier; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean hasSubscriberIdenfier(DelegateContext ctx)
    {
        return ctx.containsKey("subscriberIndex") || ctx.containsKey("subscriberId");
    }


    /**
     * Retrieves the subscriber index associated with the given subscriber ID. This method
     * is used to convert the subscriber ID to an index used for locking purposes.
     *
     * @param subscriberId The ID of the subscriber to look up.
     * @return The index of the subscriber.
     * @throws SystemException if there is an error retrieving the subscriber index.
     *
     * @AIGeneratedComment.
     */
    private long getSubscriberIndexFromSubscriberId(String subscriberId) throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("ADMIN.USERS.GET_USERINDEX_BY_USERID");
        query = query.replace("${companyId}", String.valueOf(CompanyThreadLocal.getCompanyId()));
        query = query.replace("${USERID}", subscriberId);
        List<Object> userList_ = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
        if (userList_ != null && !userList_.isEmpty())
        {
            return ((Number) userList_.get(0)).longValue();
        }
        return 0;
    }


    /**
     * Obtains a lock for user operations within the given delegate context. This method
     * is used to synchronize access to user-related operations to prevent concurrent
     * modifications.
     *
     * @param ctx The delegate context containing user information for locking.
     *
     * @AIGeneratedComment.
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
     * Acquires a lock for a user based on the user index provided. This method ensures
     * that concurrent operations on the same user are not allowed, by locking the user
     * record.
     *
     * @param userIndex The index of the user for whom the lock needs to be acquired.
     *
     * @AIGeneratedComment.
     */
    private void acquireLock(long userIndex)
    {
        if (userIndex != 0L)
        {
            try
            {
                Session session = TransactionHandlerLocalServiceUtil.getSession();
                String lockQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.USEROPERATIONLOCK.ACQUIRE_LOCK");
                lockQuery = lockQuery.replace("${USERINDEX}", String.valueOf(userIndex));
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
     * Throws a specific LockException when an ORMException occurs during lock operations.
     * This method abstracts the exception throwing mechanism for lock-related exceptions.
     *
     * @param e The ORMException encountered during lock operations.
     *
     * @AIGeneratedComment.
     */
    private void throwLockException(ORMException e)
    {
        if (e.getMessage() != null && e.getMessage().startsWith("Lock"))
        {
            throw e;
        }
    }
}
