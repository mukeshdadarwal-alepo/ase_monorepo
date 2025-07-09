package com.alepo.se.crm.inventory.advice;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryImpl;
import com.alepo.se.crm.inventory.service.InventoryRepositoryHistoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * Provides aspect-oriented advice for tracking changes and actions in the inventory
 * repository. This class is designed to log or audit operations performed on inventory
 * items, such as additions, updates, and deletions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class InventoryRepoHistoryAdvice
{

    private static Log logger = LogFactoryUtil.getLog(InventoryRepoHistoryAdvice.class);


    /**
     * Acts as an advice method for aspect-oriented programming around inventory
     * repository methods. It is triggered before or after the execution of
     * inventory-related methods, depending on the configuration.
     *
     * @param jp The join point providing reflective access to both the method being
     *            called and its arguments.
     *
     * @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.updateInventoryRepository(..))")
    public void inventoryRepoHistoryAdvice(JoinPoint jp)
    {
        InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
        String username = getUsername();
        String subscriberId;
        long companyId = CompanyThreadLocal.getCompanyId();
        if (DelegateHandlerThreadLocal.getThreadObect().getContext() != null)
        {
            subscriberId = (String) DelegateHandlerThreadLocal.getThreadObect().getContext().getValue("subscriberId");
        }
        else
        {
            subscriberId = getUserId(String.valueOf(inventoryRepository.getUserIndex()));
        }
        Object[] oldData = getOldInventoryStatusFromDataBase(inventoryRepository.getInventoryRepositoryIndex());
        if (oldData != null && oldData.length > 0)
        {
            (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
            {

                /**
                 * The entry point for the thread or runnable task. Implements the
                 * business logic to be executed in this thread. This method is expected
                 * to be overridden when implementing a Runnable interface or extending a
                 * Thread class.
                 *
                 * @AIGeneratedComment.
                 */
                public void run()
                {
                    try
                    {
                        CompanyThreadLocal.setCompanyId(companyId);
                        Integer oldStatus = (Integer) oldData[0];
                        String oldLocation = String.valueOf(oldData[1]);
                        String oldUserIndex = String.valueOf(oldData[2]);
                        Integer oldEsimStatus = (Integer) oldData[3];
                        if (oldStatus != inventoryRepository.getStatus())
                        {
                            logger.debug("inventoryRepository " + inventoryRepository.getInventoryItem() + " new Status  "
                                    + inventoryRepository.getStatus() + " old Status " + oldStatus);
                            writeInventoryRepoHistory(inventoryRepository, oldData, username, subscriberId);
                        }
                        // inventory type auto accept case
                        else if (oldStatus == 0 && inventoryRepository.getStatus() == 0
                                && !oldLocation.equalsIgnoreCase(inventoryRepository.getLocation()))
                        {
                            logger.debug("inventoryRepository " + inventoryRepository.getInventoryItem() + " new location "
                                    + inventoryRepository.getLocation() + " old Location " + oldLocation);
                            writeInventoryRepoHistory(inventoryRepository, oldData, username, subscriberId);
                        }
                        // reserver inventory case
                        else if (oldStatus == 0 && inventoryRepository.getStatus() == 0 && oldUserIndex.equals("0")
                                && inventoryRepository.getUserIndex() != 0)
                        {
                            logger.debug("inventoryRepository " + inventoryRepository.getInventoryItem() + " new userindex "
                                    + inventoryRepository.getUserIndex() + " old userindex " + oldUserIndex);
                            writeInventoryRepoHistory(inventoryRepository, oldData, username, subscriberId);
                        }
                        // release inventory case
                        else if (oldStatus == 0 && inventoryRepository.getStatus() == 0 && !oldUserIndex.equals("0")
                                && inventoryRepository.getUserIndex() == 0)
                        {
                            logger.debug("inventoryRepository " + inventoryRepository.getInventoryItem() + " new userindex "
                                    + inventoryRepository.getUserIndex() + " old userindex  " + oldUserIndex);
                            writeInventoryRepoHistory(inventoryRepository, oldData, username, subscriberId);
                        }
                        else if (oldEsimStatus != inventoryRepository.getEsimStatus())
                        {
                            logger.debug("inventoryRepository " + inventoryRepository.getInventoryItem() + " new eSIM profile Status "
                                    + inventoryRepository.getEsimStatus() + " old eSIM profile Status " + oldEsimStatus);
                            writeInventoryRepoHistory(inventoryRepository, oldData, username, subscriberId);
                        }
                    }
                    catch (Exception e)
                    {
                        logger.error("error in writing inventory history" + e);
                    }
                }
            }).start();
        }
        else
        {
            logger.info("unable to find old object from database ");
        }
    }


    /**
     * Retrieves the username of the currently authenticated user. This method is used
     * internally to associate actions with the user who is currently logged in.
     *
     * @return The username of the authenticated user.
     *
     * @AIGeneratedComment.
     */
    private String getUsername()
    {
        try
        {
            if (UserObjectThreadLocal.getObject() != null)
            {
                return UserObjectThreadLocal.getObject().getUser().getScreenName();
            }
            else
            {
                return UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId()).getScreenName();
            }
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    /**
     * Refreshes the inventory repository for a specific item. This method is used to
     * update the cache or state of the inventory repository to ensure it reflects the
     * most current data after changes have been made.
     *
     * @param item The item for which the inventory repository needs to be refreshed.
     * @return The refreshed InventoryRepository object.
     *
     * @AIGeneratedComment.
     */
    private InventoryRepository refreshInventoryRepo(String item)
    {
        try
        {
            return InventoryRepositoryLocalServiceUtil.getInventoryRepository(item);
        }
        catch (Exception e)
        {
            logger.error("error in refeshing inventory" + e);
            return null;
        }
    }


    /**
     * Acts as an advice for aspect-oriented programming that is invoked to add a history
     * record for inventory repository actions. It is triggered by a join point that
     * matches certain pointcuts, such as inventory item updates or deletions.
     *
     * @param jp The join point providing the context where the advice is
     *            executed. @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.addInventoryRepository(..))")
    public void addInventoryRepoHistoryAdvice(JoinPoint jp)
    {
        String username = getUsername();
        InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
        long companyId = CompanyThreadLocal.getCompanyId();
        final InventoryRepository refreshInventoryRepository = refreshInventoryRepo(inventoryRepository.getInventoryItem());
        if (refreshInventoryRepository != null)
        {
            (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
            {

                /**
                 * The run method is the entry point of a thread in a multi-threaded
                 * environment. It contains the core logic that the thread will execute
                 * once it's started. This method is typically overridden from the
                 * Runnable interface.
                 *
                 * @AIGeneratedComment.
                 */
                public void run()
                {
                    try
                    {
                        CompanyThreadLocal.setCompanyId(companyId);
                        writeInventoryRepoHistory(refreshInventoryRepository, null, username, null);
                    }
                    catch (Exception e)
                    {
                        logger.error("error in writing history" + e);
                    }
                }
            }).start();
        }
        else
        {
            logger.info("unable to refresh inventory");
        }
    }


    /**
     * Retrieves the old inventory status from the database using the inventory repository
     * index. This method is used to fetch the previous state of an inventory item before
     * an update or deletion operation, which is essential for logging and rollback
     * procedures.
     *
     * @param inventoryRepositoryIndex The index of the inventory repository item in the
     *            database.
     * @return An array of objects representing the old inventory status.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Object[] getOldInventoryStatusFromDataBase(Long inventoryRepositoryIndex)
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("INVENTORY.REPOSITORY.SELECT_STATUS_BY_INDEX");
            query = query.replace("${INVENTORY_REPOSITORY_INDEX}", String.valueOf(inventoryRepositoryIndex));
            logger.debug("Query to fetch status and location " + query);
            List<Object[]> status = (List) CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
            if (status.size() == 1)
            {
                return status.get(0);
            }
            else
            {
                return null;
            }
        }
        catch (SystemException e)
        {
            logger.error("Error in fetching old data from database " + e);
            return null;
        }
    }


    /**
     * Checks whether the specified user is configured in the system. This method is used
     * to verify if a user has the necessary setup completed before allowing them to
     * perform certain actions within the system.
     *
     * @param username The name of the user to check.
     * @return true if the user is configured; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean checkUserIsConfigured(String username)
    {
        String SYSTEM_USERS_NAME = ConfUtil.get("restrictedUsers");
        List<String> restrictedUsersList = Stream.of(SYSTEM_USERS_NAME.split(",")).collect(Collectors.toList());
        if (restrictedUsersList.contains(username))
        {
            return true;
        }
        return false;
    }


    /**
     * Records the changes made to the inventory repository in a historical log. This
     * method is typically called after an update operation to maintain a history of
     * inventory changes for auditing and tracking purposes.
     *
     * @param inventoryRepository The updated inventory repository object.
     * @param oldInventory The state of the inventory before the update.
     * @param userName The name of the user who performed the operation.
     * @param subscriberId The identifier of the subscriber linked to the inventory
     *            change.
     *
     * @AIGeneratedComment.
     */
    private void writeInventoryRepoHistory(InventoryRepository inventoryRepository, Object[] oldInventory, String userName, String subscriberId)
    {
        try
        {
            String username = userName;
            logger.debug("username " + username);
            String userNameType = "System User";
            InventoryRepositoryHistory invRepoHistory = new InventoryRepositoryHistoryImpl();
            invRepoHistory.setInventoryRepositoryHistoryIndex(CounterLocalServiceUtil.increment(InventoryRepositoryHistory.class.getName()));
            if (checkUserIsConfigured(username))
            {
                userNameType = "Customer";
                if (inventoryRepository.getStatus() == 1 && inventoryRepository.getUserIndex() != 0)
                {
                    if (subscriberId != null)
                    {
                        username = subscriberId;
                    }
                    else
                    {
                        username = getUserId(String.valueOf(inventoryRepository.getUserIndex()));
                    }
                }
                else if (oldInventory != null && oldInventory[2] != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 1
                        && inventoryRepository.getStatus() == 0)
                {
                    if (subscriberId != null)
                    {
                        username = subscriberId;
                    }
                    else
                    {
                        username = getUserId(String.valueOf(oldInventory[2]));
                    }
                }
            }
            invRepoHistory.setPerformedBy(username);
            invRepoHistory.setPerformedByType(userNameType);
            invRepoHistory.setInventoryRepositoryIndex(inventoryRepository.getInventoryRepositoryIndex());
            invRepoHistory.setPerformedOn(new Date());
            invRepoHistory.setNewStatus(inventoryRepository.getStatus());
            invRepoHistory.setNewEsimStatus(inventoryRepository.getEsimStatus());
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType((long) inventoryRepository.getInventoryTypeIndex());
            if (inventoryRepository.getQuarantinePeriod() != 0)
            {
                invRepoHistory.setQuarantinePeriod(inventoryRepository.getQuarantinePeriod());
            }
            else if (inventoryType.getQuarantinePeriod() != null)
            {
                invRepoHistory.setQuarantinePeriod(inventoryType.getQuarantinePeriod());
            }
            else
            {
                invRepoHistory.setQuarantinePeriod(0);
            }
            invRepoHistory.setReleaseDate(inventoryRepository.getReleaseDate());
            if (oldInventory != null && oldInventory[0] != null)
            {
                invRepoHistory.setOldStatus((Integer) oldInventory[0]);
            }
            if (oldInventory != null && oldInventory[3] != null)
            {
                invRepoHistory.setOldEsimStatus((Integer) oldInventory[3]);
            }
            invRepoHistory.setOperation(getOperationName(inventoryRepository, oldInventory));
            // inventory Transfer case with or without auto approved
            if (inventoryRepository.getStatus() == 5 || inventoryRepository.getStatus() == 9
                    || (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && inventoryRepository.getStatus() == 0
                            && !String.valueOf(oldInventory[1]).equalsIgnoreCase(inventoryRepository.getLocation())))
            {
                invRepoHistory.setFromLocation(oldInventory != null ? (String) oldInventory[1] : null);
                invRepoHistory.setFromLocationType("Affiliate");
                invRepoHistory.setToLocation(inventoryRepository.getLocation());
                invRepoHistory.setToLocationType("Affiliate");
            }
            // inventory Allocation and inventory reserver
            else if ((oldInventory != null && oldInventory[0] != null && inventoryRepository.getStatus() == 1)
                    || (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && String.valueOf(oldInventory[2]).equals("0")
                            && inventoryRepository.getStatus() == 0 && inventoryRepository.getUserIndex() != 0))
            {
                invRepoHistory.setFromLocation(inventoryRepository.getLocation());
                invRepoHistory.setFromLocationType("Affiliate");
                if (subscriberId != null)
                {
                    invRepoHistory.setToLocation(subscriberId);
                }
                else
                {
                    invRepoHistory.setToLocation(getUserId(String.valueOf(inventoryRepository.getUserIndex())));
                }
                invRepoHistory.setToLocationType("Customer");
            }
            // inventory Release and reserver inventory release
            else if (oldInventory != null && oldInventory[0] != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 1
                    && inventoryRepository.getStatus() == 0
                    || (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && !String.valueOf(oldInventory[2]).equals("0")
                            && inventoryRepository.getUserIndex() == 0 && inventoryRepository.getStatus() == 0))
            {
                if (subscriberId != null)
                {
                    invRepoHistory.setFromLocation(subscriberId);
                }
                else
                {
                    invRepoHistory.setFromLocation(getUserId(String.valueOf(oldInventory[2])));
                }
                invRepoHistory.setFromLocationType("Customer");
                invRepoHistory.setToLocation(inventoryRepository.getLocation());
                invRepoHistory.setToLocationType("Affiliate");
            }
            logger.debug("inventory repostiry history " + invRepoHistory);
            InventoryRepositoryHistoryLocalServiceUtil.addInventoryRepositoryHistory(invRepoHistory);
        }
        catch (Exception e)
        {
            logger.error("Error in writing inventory repo history: " + e);
        }
    }


    /**
     * Fetches the user's ID based on the provided user index. This method is used for
     * mapping a user index to a unique user identifier, which is required for various
     * database operations that need to authenticate or identify a user.
     *
     * @param userIndex The index or key representing the user in a collection or
     *            database.
     * @return The unique ID of the user.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private String getUserId(String userIndex)
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("INVENTORY.USERS.SELECT_USER_BY_INDEX");
            query = query.replace("${USER_INDEX}", userIndex);
            logger.debug("Query to fetch userId " + query);
            List<Object[]> userIds = (List) CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 1);
            if (userIds.size() == 1)
            {
                Object[] obj = userIds.get(0);
                return String.valueOf(obj[0]);
            }
            else
            {
                return null;
            }
        }
        catch (Exception e)
        {
            logger.error("Error in fetching old data from database " + e);
            return null;
        }
    }


    /**
     * Retrieves the operation name for the inventory repository change based on the old
     * inventory state. This method compares the old inventory data with the current state
     * to determine the type of operation performed.
     *
     * @param inventoryRepository The current state of the inventory repository.
     * @param oldInventory The previous state of the inventory before the operation.
     * @return The name of the operation performed.
     *
     * @AIGeneratedComment.
     */
    private String getOperationName(InventoryRepository inventoryRepository, Object[] oldInventory)
    {
        String operationName = StringPool.BLANK;
        int status = inventoryRepository.getStatus();
        if (oldInventory == null)
        {
            operationName = "Add inventory";
        }
        else if (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && status == 0
                && !String.valueOf(oldInventory[1]).equalsIgnoreCase(inventoryRepository.getLocation()))
        {
            operationName = "Inventory transferred";
        }
        else if (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && status == 0
                && String.valueOf(oldInventory[2]).equalsIgnoreCase("0") && inventoryRepository.getUserIndex() != 0)
        {
            operationName = "Inventory reserved";
        }
        else if (oldInventory != null && Integer.parseInt(String.valueOf(oldInventory[0])) == 0 && status == 0
                && !String.valueOf(oldInventory[2]).equalsIgnoreCase("0") && inventoryRepository.getUserIndex() == 0)
        {
            operationName = "Reserved inventory released";
        }
        else if (oldInventory != null && oldInventory[3] != null
                && Integer.parseInt(String.valueOf(oldInventory[3])) != inventoryRepository.getEsimStatus())
        {
            operationName = "Updated eSIM profile status";
        }
        else if (status == 1)
        {
            operationName = "Allocate inventory";
        }
        else if (oldInventory != null && status == 0 || status == 2 || status == 3 || status == 7 || status == 4)
        {
            operationName = "Update Inventory";
        }
        else if (status == 5)
        {
            operationName = "Inventory transferred";
        }
        else if (status == 6)
        {
            operationName = "Inventory rejected";
        }
        else if (status == 8)
        {
            operationName = "Inventory sold";
        }
        else if (status == 9)
        {
            operationName = "Inventory returned";
        }
        return operationName;
    }


    /**
     * Deletes historical records from the Inventory Repository based on the join point
     * context. This method is likely to be used as an advice in aspect-oriented
     * programming around the pointcut that matches the deletion of inventory items.
     *
     * @param jp The join point providing the context where the advice is
     *            executed. @AIGeneratedComment.
     */
    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.deleteInventoryRepository(..))")
    public void deleteInventoryRepoHistory(JoinPoint jp)
    {
        long companyId = CompanyThreadLocal.getCompanyId();
        (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
        {

            /**
             * The run method is the entry point of a thread in a multi-threaded
             * environment. It contains the core logic that the thread will execute once
             * it's started.
             *
             * @AIGeneratedComment.
             */
            public void run()
            {
                try
                {
                    CompanyThreadLocal.setCompanyId(companyId);
                    InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
                    DynamicQuery query = InventoryRepositoryHistoryLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("inventoryRepositoryIndex").eq(inventoryRepository.getInventoryRepositoryIndex()));
                    List<Object> inventoryHistoryList = InventoryRepositoryHistoryLocalServiceUtil.dynamicQuery(query);
                    for (Object obj : inventoryHistoryList)
                    {
                        InventoryRepositoryHistory inventoryRepositoryHistory = (InventoryRepositoryHistory) obj;
                        logger.debug("InventoryRepositoryHistory " + inventoryRepositoryHistory);
                        InventoryRepositoryHistoryLocalServiceUtil.deleteInventoryRepositoryHistory(inventoryRepositoryHistory);
                    }
                }
                catch (Exception e)
                {
                    logger.error("error in deleting inventory history " + e);
                }
            }
        }).start();
    }
}