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
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.SuppressAjWarnings;


/**
 * 
 * The class InventoryUpdateAdvice provides advice on update of the every Inventory Item.
 *
 */
@Aspect
@SuppressAjWarnings("adviceDidNotMatch")
public class InventoryRepoHistoryAdvice
{

    /**
     * 
     * @param jp
     */
    private static Log logger = LogFactoryUtil.getLog(InventoryRepoHistoryAdvice.class);


    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.updateInventoryRepository(..))")
    public void inventoryRepoHistoryAdvice(JoinPoint jp)
    {
        InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
        String username = getUsername();
        String subscriberId = (String) DelegateHandlerThreadLocal.getThreadObect().getContext().getValue("subscriberId");
        Object[] oldData = getOldInventoryStatusFromDataBase(inventoryRepository.getInventoryRepositoryIndex());
        if (oldData != null && oldData.length > 0)
        {
            (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
            {

                public void run()
                {
                    try
                    {
                        Integer oldStatus = (Integer) oldData[0];
                        String oldLocation = String.valueOf(oldData[1]);
                        String oldUserIndex = String.valueOf(oldData[2]);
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
                return UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId()).getScreenName();
            }
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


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


    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.addInventoryRepository(..))")
    public void addInventoryRepoHistoryAdvice(JoinPoint jp)
    {
        String username = getUsername();
        InventoryRepository inventoryRepository = (InventoryRepository) jp.getArgs()[0];
        final InventoryRepository refreshInventoryRepository = refreshInventoryRepo(inventoryRepository.getInventoryItem());
        if (refreshInventoryRepository != null)
        {
            (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
            {

                public void run()
                {
                    try
                    {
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


    @SuppressWarnings({"unchecked", "rawtypes"})
    private Object[] getOldInventoryStatusFromDataBase(Long inventoryRepositoryIndex)
    {
        try
        {
            String query = "Select Status,Location, UserIndex from inventoryrepository where inventoryRepositoryIndex=" + inventoryRepositoryIndex;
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
            if (oldInventory != null)
            {
                invRepoHistory.setOldStatus((Integer) oldInventory[0]);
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


    @SuppressWarnings({"unchecked", "rawtypes"})
    private String getUserId(String userIndex)
    {
        try
        {
            String query = "Select userId,userIndex from users where userIndex=" + userIndex;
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


    @AfterReturning(
            pointcut = "within(com.alepo.se.crm.inventory.service.base.*) && execution(* com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl.deleteInventoryRepository(..))")
    public void deleteInventoryRepoHistory(JoinPoint jp)
    {
        (new Thread(Thread.currentThread().getName() + " -InventoryRepoHistoryAdvice-ExecutorThread")
        {

            public void run()
            {
                try
                {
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
