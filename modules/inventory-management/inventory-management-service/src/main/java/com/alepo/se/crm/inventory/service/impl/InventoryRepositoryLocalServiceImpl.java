package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryImpl;
import com.alepo.se.crm.inventory.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.InventoryRepositoryLocalServiceBaseImpl;
import com.alepo.se.crm.inventory.util.InventoryDepletionThread;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Implements local service methods for managing InventoryRepository instances. This class
 * provides a concrete implementation of the local services that are specific to inventory
 * repository operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryRepository", service = AopService.class)
public class InventoryRepositoryLocalServiceImpl extends InventoryRepositoryLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(InventoryRepository.class);
    private static final int AVAVILABLE_INVENTORY = 0;
    private static final int HELD_INVENTORY = 0;
    private static final int ALLOCATED_INVENTORY = 1;
    private static final int NOTWORKING_INVENTORY = 2;
    private static final int BLOCKED_INVENTORY = 3;
    private long releaseInventoryAssociatedSubscriberIndex = 0;


    /**
     * Adds a new InventoryRepository instance to the system.
     *
     * @param inventoryRepository The InventoryRepository instance to be added.
     * @return The added InventoryRepository instance.
     * @throws SystemException if there is a system-level error during the addition
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public InventoryRepository addInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        if (inventoryRepository.getCreateDate() == null)
        {
            inventoryRepository.setCreateDate(new Date());
        }
        if (StringUtils.isEmpty(inventoryRepository.getSerialNumber()))
        {
            inventoryRepository.setSerialNumber(String.valueOf(inventoryRepository.getPrimaryKey()));
        }
        super.addInventoryRepository(inventoryRepository);
        return getInventoryRepositoryDB(inventoryRepository.getInventoryItem());
    }


    /**
     * Retrieves a map of all inventory items associated with a given subscriber index.
     *
     * @param subscriberIndex The index or identifier of the subscriber.
     * @return A HashMap containing the inventory items associated with the subscriber
     *         indexed by inventory item names.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws SystemException, PortalException
    {
        logger.info("Fetching the  inventoryitems for the subscriber: " + subscriberIndex);
        /**
         * A HashMap to maintain the mapping between subscribers and their associated
         * inventory items.
         *
         * @AIGeneratedComment.
         */
        HashMap<String, String> subscriberInventoryMap = new HashMap<String, String>();
        List<InventoryRepository> inventoryList = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, ALLOCATED_INVENTORY,
                CompanyThreadLocal.getCompanyId());
        String value = null;
        if (inventoryList.size() != 0)
        {
            for (InventoryRepository inRe : inventoryList)
            {
                InventoryType invType = InventoryTypeLocalServiceUtil.getInventoryType((long) inRe.getInventoryTypeIndex());
                if (subscriberInventoryMap.size() == 0)
                {
                    subscriberInventoryMap.put(invType.getInventoryTypeName(), inRe.getInventoryItem());
                }
                else
                {
                    if (subscriberInventoryMap.containsKey(invType.getInventoryTypeName()))
                    {
                        value = subscriberInventoryMap.get(invType.getInventoryTypeName());
                        value = value + "," + inRe.getInventoryItem();
                        subscriberInventoryMap.put(invType.getInventoryTypeName(), value);
                    }
                    else
                    {
                        subscriberInventoryMap.put(invType.getInventoryTypeName(), inRe.getInventoryItem());
                    }
                }
            }
        }
        logger.debug("Suscriber with " + subscriberIndex + "have inventries" + subscriberInventoryMap.toString());
        return subscriberInventoryMap;
    }


    /**
     * Blocks the inventory associated with the provided InventoryRepository instance.
     *
     * @param repository The InventoryRepository instance whose inventory needs to be
     *            blocked.
     * @return The updated InventoryRepository instance with the inventory blocked.
     * @throws SystemException if there is a system-level error during the blocking
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the blocking process.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository blockInventory(InventoryRepository repository) throws SystemException, PortalException
    {
        repository.setStatus(BLOCKED_INVENTORY);
        return InventoryRepositoryLocalServiceUtil.updateInventoryRepository(repository);
    }


    /**
     * Unblocks the inventory associated with the provided InventoryRepository instance.
     *
     * @param repository The InventoryRepository instance whose inventory needs to be
     *            unblocked.
     * @return The updated InventoryRepository instance with the inventory unblocked.
     * @throws SystemException if there is a system-level error during the unblocking
     *             process.
     * @throws PortalException if there is an issue specific to the portal operations
     *             during the unblocking process.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository unblockInventory(InventoryRepository repository) throws SystemException, PortalException
    {
        if (repository.getUserIndex() != 0)
        {
            repository.setStatus(ALLOCATED_INVENTORY);
        }
        else
        {
            repository.setStatus(AVAVILABLE_INVENTORY);
        }
        return InventoryRepositoryLocalServiceUtil.updateInventoryRepository(repository);
    }


    /**
     * Retrieves an InventoryRepository instance directly from the database for the
     * specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item to retrieve from
     *            the database.
     * @return The InventoryRepository instance corresponding to the given inventory item
     *         from the database.
     * @throws SystemException if there is a system-level error during the database
     *             retrieval process.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryRepositoryDB(String inventoryItem) throws SystemException
    {
        try
        {
            DynamicQuery query = InventoryRepositoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("inventoryItem").eq(inventoryItem));
            List<Object> inventoryList = InventoryRepositoryLocalServiceUtil.dynamicQuery(query);
            if (inventoryList.size() == 0)
            {
                throw new NoSuchInventoryRepositoryException("No such inventory repository exception");
            }
            return (InventoryRepository) inventoryList.get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves an InventoryRepository instance for the specified inventory item.
     *
     * @param inventoryItem The name or identifier of the inventory item.
     * @return The InventoryRepository instance corresponding to the given inventory item.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException
    {
        return getInventoryRepositoryDB(inventoryItem);
    }


    /**
     * Updates the details of an existing InventoryRepository instance in the system.
     *
     * @param inventoryRepository The InventoryRepository instance to update.
     * @return The updated InventoryRepository instance.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     *
     * @AIGeneratedComment.
     */
    @Override
    public InventoryRepository updateInventoryRepository(InventoryRepository inventoryRepository) throws SystemException
    {
        InventoryRepository reposiotry = super.updateInventoryRepository(inventoryRepository);
        // depletion altert check is already handled in advice for affiliates and ALEPO
        // ISP is also an affiliate
        // checkForDepletionAlert(reposiotry);
        return reposiotry;
    }


    /**
     * Checks the inventory repository for low stock and triggers an alert if necessary.
     *
     * @param inventoryRepository The InventoryRepository to be checked for depletion.
     *
     * @AIGeneratedComment.
     */
    private void checkForDepletionAlert(InventoryRepository inventoryRepository)
    {
        Thread depletionThread = new Thread(
                new InventoryDepletionThread(inventoryRepository, ContextHelperUtil.getOpereationCode(), CompanyThreadLocal.getCompanyId()));
        logger.debug("Spawning depletionThread for operatoe level depletion alert!");
        depletionThread.start();
    }


    /**
     * Determines if a specific inventory item is available for allocation to a
     * subscriber.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @param subscriberIndex The unique index of the subscriber.
     * @return True if the inventory item is available, false otherwise.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws NoSuchInventoryRepositoryException If the inventory repository does not
     *             exist.
     *
     * @AIGeneratedComment.
     */
    public boolean isInventoryAvailable(String inventoryItem, Long subscriberIndex) throws SystemException, NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = getInventoryRepository(inventoryItem);
        if (inventoryRepository == null)
        {
            logger.error("Inventory : " + inventoryItem + "doesn't Exist");
            throw new NoSuchInventoryRepositoryException("No such inventory exists : " + inventoryItem);
        }
        logger.info("Check if this inventory is available");
        if ((inventoryRepository.getStatus() == AVAVILABLE_INVENTORY && inventoryRepository.getUserIndex() == 0l
                && getInventoryStatus(inventoryItem).equalsIgnoreCase("Available"))
                || (isCapacityAvailable(inventoryRepository) && inventoryRepository.getUserIndex() == subscriberIndex))
        {
            return true;
        }
        else
        {
            // SER-7311 and SER-7313
            logger.info("releaseInventoryAssociatedSubscriberIndex for subscriber" + releaseInventoryAssociatedSubscriberIndex);
            if (releaseInventoryAssociatedSubscriberIndex == subscriberIndex && inventoryRepository.getQuarantinePeriod() > 0)
            {
                logger.info("Re-allocating same inventory during updateSubscriberService identifier and skipping Quarantine period");
                return true;
            }
            return false;
        }
    }


    /**
     * Checks if there is available capacity in a given inventory repository.
     *
     * @param inventoryRepository The InventoryRepository to check for available capacity.
     * @return True if capacity is available, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isCapacityAvailable(InventoryRepository inventoryRepository)
    {
        return inventoryRepository.getTotalCapacity() >= ((inventoryRepository.getTotalCapacity() - inventoryRepository.getAvailableCapacity())
                + inventoryRepository.getReservedCapacity());
    }


    /**
     * Retrieves a list of inventories associated with a specific affiliate name.
     *
     * @param affiliateName The name of the affiliate.
     * @return A list of InventoryRepository instances associated with the given affiliate
     *         name.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getAffiliateInventories(String affiliateName) throws SystemException, AlepoRollBackException
    {
        List<InventoryRepository> inventoryWithAffiliate = this.inventoryRepositoryPersistence.findByAffiliateInventories(affiliateName,
                CompanyThreadLocal.getCompanyId());
        logger.debug("Affiliate " + affiliateName + " have the inventories:" + inventoryWithAffiliate);
        return inventoryWithAffiliate;
    }


    /**
     * Releases a single inventory item back to the available pool.
     *
     * @param inventoryItemToRelease The identifier of the inventory item to be released.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws PortalException If there is an issue within the portal framework.
     *
     * @AIGeneratedComment.
     */
    public void releaseInventory(String inventoryItemToRelease) throws SystemException, PortalException
    {
        InventoryRepository inventoryRepositoryToRelease = getInventoryRepository(inventoryItemToRelease);
        logger.info("Inventory Item " + inventoryItemToRelease + " is  for release");
        logger.info("inventory is available for release setiing dateOFUse=null,releaseDate=currentDAte, userIndex=0,status=\"Available\"");
        inventoryRepositoryToRelease.setDateOfUse(null);
        inventoryRepositoryToRelease.setReleaseDate(new Date());
        releaseInventoryAssociatedSubscriberIndex = inventoryRepositoryToRelease.getUserIndex();
        inventoryRepositoryToRelease.setUserIndex(0);
        inventoryRepositoryToRelease.setStatus(0);
        inventoryRepositoryToRelease.setAvailableCapacity(inventoryRepositoryToRelease.getAvailableCapacity() + 1);
        InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepositoryToRelease);
    }


    /**
     * Releases all inventories associated with a given subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber whose inventories should
     *            be released.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void releaseUserInventories(long subscriberIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        // allocated inventories
        List<InventoryRepository> listOfAllocatedInventories = getListOfAllocatedSubscriberInventories(subscriberIndex);
        for (InventoryRepository inventoryRepository : listOfAllocatedInventories)
        {
            logger.debug("inventory item to release " + inventoryRepository.getInventoryItem());
            releaseInventory(inventoryRepository.getInventoryItem());
        }
        // blocked inventories
        List<InventoryRepository> listOfBlockedInventories = getListOfBlockedSubscriberInventories(subscriberIndex);
        for (InventoryRepository inventoryRepository : listOfBlockedInventories)
        {
            logger.debug("inventory item to release " + inventoryRepository.getInventoryItem());
            releaseInventory(inventoryRepository.getInventoryItem());
        }
        // Releasing Reserved Inventories
        List<InventoryRepository> listOfReservedInventories = getListOfReservedInventories(subscriberIndex);
        for (InventoryRepository inventoryRepository : listOfReservedInventories)
        {
            logger.debug("inventory item to release " + inventoryRepository.getInventoryItem());
            releaseReservedInventory(subscriberIndex, inventoryRepository.getInventoryItem());
        }
    }


    /**
     * Determines the status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item.
     * @return The status of the inventory item as a String.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryStatus(String inventoryItem) throws SystemException
    {
        InventoryRepository inventoryRepository = getInventoryRepository(inventoryItem);
        InventoryType invType = null;
        try
        {
            invType = InventoryTypeLocalServiceUtil.getInventoryType((long) inventoryRepository.getInventoryTypeIndex());
        }
        catch (PortalException e)
        {
            logger.error("Error occurred in getting inventory status: " + e.getMessage());
        }
        int status = inventoryRepository.getStatus();
        Date releaseDate = inventoryRepository.getReleaseDate();
        if (releaseDate != null)
        {
            Calendar tempReleaseDate = Calendar.getInstance();
            tempReleaseDate.setTime(releaseDate);
            if (inventoryRepository.getQuarantinePeriod() > 0 && status == 0)
            {
                tempReleaseDate.add(Calendar.DAY_OF_MONTH, inventoryRepository.getQuarantinePeriod());
                logger.info("tempReleaseDate by adding inventory repository quarnatine period:: " + tempReleaseDate.getTime());
                if (!AjaxHelper.getCurrentDateTime().after(tempReleaseDate.getTime()))
                {
                    return "Held";
                }
            }
            else if (invType.getQuarantinePeriod() != null && invType.getQuarantinePeriod() > 0 && status == 0)
            {
                tempReleaseDate.add(Calendar.DAY_OF_MONTH, invType.getQuarantinePeriod());
                logger.info("tempReleaseDate by adding inventory type quarnatine period:: " + tempReleaseDate.getTime());
                if (!AjaxHelper.getCurrentDateTime().after(tempReleaseDate.getTime()))
                {
                    return "Held";
                }
            }
        }
        String statusName;
        switch (status)
        {
            case 0 :
                statusName = "Available";
                break;
            case 1 :
                statusName = "Allocated";
                break;
            case 2 :
                statusName = "Not working";
                break;
            case 3 :
                statusName = "Blocked";
                break;
            case 4 :
                statusName = "Held";
                break;
            case 5 :
                statusName = "In-Transit";
                break;
            case 6 :
                statusName = "Rejected";
                break;
            case 7 :
                statusName = "Paired";
                break;
            case 8 :
                statusName = "Sold";
                break;
            case 9 :
                statusName = "Returned";
                break;
            default :
                statusName = "No status define";
                break;
        }
        logger.debug(inventoryItem + " inventory item is in  state  " + statusName);
        return statusName;
    }


    /**
     * Fetches a list of subscriber's inventories filtered by inventory type.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param inventoryTypeIndex The index representing the type of inventory.
     * @return A list of InventoryRepository instances matching the specified type for the
     *         given subscriber.
     * @throws SystemException If there is an issue accessing the system's inventory data.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException
    {
        List<InventoryRepository> inventoryRepositories = this.inventoryRepositoryPersistence.findByUserInventoryByInventoryTypeIndex(
                (int) subscriberIndex, null, ALLOCATED_INVENTORY, inventoryTypeIndex, CompanyThreadLocal.getCompanyId());
        return inventoryRepositories;
    }


    /**
     * Retrieves a list of InventoryRepository instances that are allocated to a specific
     * subscriber.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of allocated InventoryRepository instances for the given subscriber
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfAllocatedSubscriberInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfAllocatedSubscriberInventories = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, ALLOCATED_INVENTORY,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no inventories allocated");
            logger.trace(e);
        }
        return listOfAllocatedSubscriberInventories;
    }


    /**
     * Retrieves a list of blocked inventory repositories for a given subscriber.
     *
     * @param subscriberIndex The index of the subscriber to retrieve blocked inventories
     *            for.
     * @return A list of InventoryRepository objects that are blocked for the specified
     *         subscriber.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfBlockedInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfBlockedInventories = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, BLOCKED_INVENTORY,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no inventories allocated");
            logger.trace(e);
        }
        return listOfBlockedInventories;
    }


    /**
     * Retrieves a list of inventory repositories by inventory type index. Throws a
     * SystemException if an error occurs during retrieval.
     *
     * @param inventoryTypeIndex The index of the inventory type to retrieve repositories
     *            for.
     * @return A list of InventoryRepository objects associated with the specified
     *         inventory type.
     * @throws SystemException If a system error occurs during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return this.inventoryRepositoryPersistence.findByInventoryType(inventoryTypeIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Deletes the specified inventory repository from the system.
     *
     * @param inventoryRepository The InventoryRepository to be deleted.
     * @return The InventoryRepository that was deleted.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository deleteInventoryRepository(InventoryRepository inventoryRepository)
            throws SystemException, PortalException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("inventoryRepository", inventoryRepository.getInventoryItem(), inventoryRepository);
        return super.deleteInventoryRepository(inventoryRepository);
    }


    /**
     * Allocates an inventory item to a subscriber without specifying an affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     *
     * @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem)
            throws SystemException, PortalException, AlepoRollBackException, NoSuchInventoryRepositoryException
    {
        if (isInventoryAvailable(inventoryItem, subscriberIndex))
        {
            allocateInventoryToSubscriber(subscriberIndex, inventoryItem);
        }
        else
        {
            logger.warn("Inventoryitem :" + inventoryItem + " is not available");
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inventoryItem);
        }
    }


    /**
     * Allocates an inventory item to a subscriber within a specific affiliate.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param affiliateIndex The index of the affiliate where the inventory is to be
     *            allocated.
     *
     * @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem, int affiliateIndex)
            throws SystemException, PortalException, AlepoRollBackException, NoSuchInventoryRepositoryException
    {
        if (isInventoryAvailable(inventoryItem, subscriberIndex))
        {
            if (isInventoryOfAffiliate(inventoryItem, affiliateIndex))
            {
                allocateInventoryToSubscriber(subscriberIndex, inventoryItem);
            }
            else
            {
                throw new AlepoRollBackException(InventoryErrorKeys.KEY_NOT_AFFILIATE_INVENTORY, inventoryItem);
            }
        }
        else
        {
            logger.warn("Inventoryitem :" + inventoryItem + " is not available");
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inventoryItem);
        }
    }


    /**
     * Checks whether an inventory item is associated with a specific affiliate.
     *
     * @param inventoryItem The inventory item to check.
     * @param affiliateIndex The index of the affiliate to check against.
     * @return True if the inventory item is associated with the given affiliate, false
     *         otherwise.
     * @throws PortalException If an error occurs within the portal during the check.
     * @throws SystemException If a system error occurs during the check.
     *
     * @AIGeneratedComment.
     */
    public boolean isInventoryOfAffiliate(String inventoryItem, int affiliateIndex) throws PortalException, SystemException
    {
        String affiliateName = AffiliatesLocalServiceUtil.getAffiliates((long) affiliateIndex).getAffiliateName();
        InventoryRepository inventoryRepository = getInventoryRepository(inventoryItem);
        String affiliateInventory = inventoryRepository.getLocation();
        if (affiliateInventory.equalsIgnoreCase(affiliateName))
        {
            return true;
        }
        return false;
    }


    /**
     * Allocates an inventory item to a subscriber and handles exceptions related to
     * system errors or rollback requirements.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @throws SystemException If a system error occurs during allocation.
     * @throws AlepoRollBackException If a rollback is required due to an allocation
     *             issue.
     *
     * @AIGeneratedComment.
     */
    private void allocateInventoryToSubscriber(long subscriberIndex, String inventoryItem) throws SystemException, AlepoRollBackException
    {
        InventoryRepository inventoryToallocate = getInventoryRepository(inventoryItem);
        logger.info("Allocating the Inventory :" + inventoryItem + " to subscriberIndex : " + subscriberIndex + " AvailableCapacity :"
                + inventoryToallocate.getAvailableCapacity());
        inventoryToallocate.setDateOfUse(new Date());
        inventoryToallocate.setUserIndex(subscriberIndex);
        inventoryToallocate.setStatus(ALLOCATED_INVENTORY);
        inventoryToallocate.setReleaseDate(null);
        inventoryToallocate.setAvailableCapacity(inventoryToallocate.getAvailableCapacity() - 1);
        if (inventoryToallocate.getReservedCapacity() > 0)
        {
            inventoryToallocate.setReservedCapacity(inventoryToallocate.getReservedCapacity() - 1);
        }
        InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryToallocate);
    }


    /**
     * Allocates an inventory item to a subscriber, with an option to bypass status
     * checks.
     *
     * @param subscriberIndex The index of the subscriber to allocate the inventory to.
     * @param inventoryItem The inventory item to be allocated.
     * @param withOutStatusCheck If true, allocation will ignore status checks; otherwise,
     *            status checks are performed.
     *
     * @AIGeneratedComment.
     */
    public void allocateInventory(long subscriberIndex, String inventoryItem, boolean withOutStatusCheck)
            throws SystemException, NoSuchInventoryRepositoryException, PortalException, AlepoRollBackException
    {
        if (withOutStatusCheck)
        {
            allocateInventoryToSubscriber(subscriberIndex, inventoryItem);
        }
        else
        {
            allocateInventory(subscriberIndex, inventoryItem);
        }
    }


    /**
     * Processes the bound inventory based on a default value and user index. Throws
     * exceptions if the inventory type is not found or a system error occurs.
     *
     * @param defaultValue The default value to use in processing.
     * @param userIndex The index of the user associated with the inventory.
     * @return A string result of the inventory processing.
     * @throws NoSuchInventoryTypeException If the inventory type does not exist.
     * @throws SystemException If a system error occurs during processing.
     *
     * @AIGeneratedComment.
     */
    public String procesBoundelInventory(String defaultValue, long userIndex) throws NoSuchInventoryTypeException, SystemException
    {
        String boundelInventory = StringPool.BLANK;
        defaultValue = defaultValue.replace("<", "");
        defaultValue = defaultValue.replace(">", "");
        String[] array = defaultValue.split(":");
        String bundledInventoryName = array[1];
        String columnName = array[2];
        InventoryType objInventoryType = InventoryTypeLocalServiceUtil.getInventoryType(bundledInventoryName);
        List<Object> inventoryList = InventoryRepositoryLocalServiceUtil.dynamicQuery(InventoryRepositoryLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("inventoryTypeIndex", (int) objInventoryType.getInventoryTypeIndex()))
                .add(RestrictionsFactoryUtil.eq("userIndex", userIndex)));
        if (inventoryList.size() != 0)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) inventoryList.get(0);
            boundelInventory = (String) UIHelper.getValue(inventoryRepository, columnName);
        }
        return boundelInventory;
    }


    /**
     * Retrieves the inventory repository for a specific subscriber and inventory type.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryRepository associated with the given subscriber and inventory
     *         type.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        return this.inventoryRepositoryPersistence.findBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Finds an inventory repository entry for a given inventory item identifier. This is
     * typically used to retrieve the details or status of a specific inventory item.
     *
     * @param inventoryItem The identifier of the inventory item to be found.
     * @return The InventoryRepository object associated with the given inventory item.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If the inventory item cannot be found in
     *             the repository.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository findByInventoryItem(String inventoryItem) throws SystemException, NoSuchInventoryRepositoryException
    {
        return this.inventoryRepositoryPersistence.findByInventoryItem(inventoryItem, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves an inventory item by its type, serial number, and location. This method
     * is used to find a specific inventory item for inventory tracking and management.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param serialNumber The unique serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The InventoryRepository object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getByInventoryTypeAndSerialNumber(int typeIndex, String serialNumber, String location)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        String serviceProviderName = "";
        try
        {
            serviceProviderName = PropsUtil.get("ServiceProviderName");
        }
        catch (Exception e)
        {
        }
        DynamicQuery dynamicQuery = InventoryRepositoryLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("inventoryTypeIndex").eq(typeIndex))
                .add(PropertyFactoryUtil.forName("serialNumber").eq(serialNumber))
                .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("status").eq(0), PropertyFactoryUtil.forName("status").eq(7)));
        if (StringUtils.isBlank(location))
        {
            dynamicQuery.add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("location").eq(""),
                    PropertyFactoryUtil.forName("location").eq(serviceProviderName)));
        }
        else
        {
            dynamicQuery.add(PropertyFactoryUtil.forName("location").eq(location));
        }
        List<Object> inventoryRepositoryList = InventoryRepositoryLocalServiceUtil.dynamicQuery(dynamicQuery);
        if (inventoryRepositoryList.size() <= 0)
        {
            throw new NoSuchInventoryRepositoryException("InventoryRepository with serial number " + serialNumber + " not available");
        }
        return (InventoryRepository) inventoryRepositoryList.get(0);
    }


    /**
     * Selects a random available inventory item based on type and location. This method
     * is used when the specific allocation of inventory is not required to be
     * deterministic.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return An InventoryRepository object representing the randomly selected available
     *         item.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If no inventory repository can be found.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location) throws SystemException, NoSuchInventoryRepositoryException
    {
        List<InventoryRepository> inventoryRepositoryList = getAvailableAndPairedInventoryList(typeIndex, location);
        if (inventoryRepositoryList.size() <= 0)
        {
            throw new NoSuchInventoryRepositoryException("InventoryRepository with location " + location + " not available");
        }
        return inventoryRepositoryList.get(0);
    }


    /**
     * Selects a random available inventory item based on type and location, considering a
     * specific sale order. This method can be used to allocate inventory in a
     * non-deterministic fashion.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @param saleOrderIndex The index of the sale order for inventory allocation.
     * @return An InventoryRepository object representing the randomly selected available
     *         item, or null if none are available.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        List<SalesOrderDetail> salesOrderDetailList = SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(saleOrderIndex);
        /**
         * Initializes a new ArrayList to store serial numbers of inventory items.
         *
         * @AIGeneratedComment.
         */
        List<String> serialNumbersList = new ArrayList<String>();
        for (SalesOrderDetail salesOrderDetail : salesOrderDetailList)
        {
            if (salesOrderDetail.getInventoryTypeIndex() == typeIndex)
            {
                serialNumbersList.add(salesOrderDetail.getSerialNumber());
            }
        }
        List<InventoryRepository> inventoryList = getAvailableAndPairedInventoryList(typeIndex, location);
        if (inventoryList.size() <= 0)
        {
            throw new NoSuchInventoryRepositoryException("InventoryRepository with location " + location + " not available");
        }
        List<InventoryRepository> filteredInventoryList = new ArrayList<InventoryRepository>();
        filteredInventoryList = inventoryList.stream().filter(inventory -> !serialNumbersList.contains(inventory.getSerialNumber()))
                .collect(Collectors.toList());
        return filteredInventoryList.isEmpty() ? null : filteredInventoryList.get(0);
    }


    /**
     * Counts the number of available inventory items of a specific type in a given
     * location. This method is useful for inventory management and planning purposes.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return The count of available inventory items.
     * @throws SystemException If there is a system error during the operation.
     * @throws NoSuchInventoryRepositoryException If no inventory repository can be found.
     *
     * @AIGeneratedComment.
     */
    public long getAvailableInventoryCount(int typeIndex, String location) throws SystemException, NoSuchInventoryRepositoryException
    {
        return getAvailableAndPairedInventoryList(typeIndex, location).size();
    }


    /**
     * Fetches a list of available and paired inventory items based on type and location.
     * This method is typically used to retrieve inventory items that are ready to be
     * allocated or sold.
     *
     * @param typeIndex The index representing the type of inventory.
     * @param location The location code where the inventory items are stored.
     * @return A list of InventoryRepository objects that are available and paired.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getAvailableAndPairedInventoryList(int typeIndex, String location)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        if (StringUtils.isBlank(location))
        {
            try
            {
                location = PropsUtil.get("ServiceProviderName");
            }
            catch (Exception e)
            {
            }
        }
        /**
         * Initializes a new HashMap to be used as a filter clause in inventory queries.
         *
         * @AIGeneratedComment.
         */
        Map<String, Object> filterClause = new HashMap<String, Object>();
        filterClause.put("inventorytype.inventorytypeindex", typeIndex);
        filterClause.put("inventoryRepository.location", location);
        String customQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY_SALE.LIST");
        customQuery = customQuery.replace("@APPLICATION_DATE@", AjaxHelper.getDbDateFormat(new Date()));
        logger.debug("customQuery : " + customQuery);
        Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
        classMap.put("inventoryRepository", InventoryRepositoryImpl.class);
        List<InventoryRepository> inventoryRepositoryList = (List) CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, classMap,
                filterClause, 0, 99999);
        return inventoryRepositoryList;
    }


    /**
     * Retrieves an available inventory item by its serial number and location. This
     * method is used to find a specific inventory item that is not currently on loan or
     * reserved.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The available inventory item or null if not found.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getAvailableInventoryBySerialNumberAndLocation(String serialNumber, String location)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = null;
        if (StringUtils.isBlank(location))
        {
            try
            {
                location = PropsUtil.get("ServiceProviderName");
            }
            catch (Exception e)
            {
            }
        }
        /**
         * Initializes a new HashMap to be used as a filter clause in inventory queries.
         *
         * @AIGeneratedComment.
         */
        Map<String, Object> filterClause = new HashMap<String, Object>();
        filterClause.put("inventoryRepository.serialNumber", serialNumber);
        filterClause.put("inventoryRepository.location", location);
        String customQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY_SALE.LIST");
        customQuery = customQuery.replace("@APPLICATION_DATE@", AjaxHelper.getDbDateFormat(new Date()));
        logger.debug("customQuery : " + customQuery);
        Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
        classMap.put("inventoryRepository", InventoryRepositoryImpl.class);
        List<InventoryRepository> inventoryRepositoryList = (List) CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, classMap,
                filterClause, 0, 99999);
        if (inventoryRepositoryList.isEmpty())
        {
            throw new NoSuchInventoryRepositoryException("Invevntory not available with serailnumber : " + serialNumber);
        }
        else
        {
            inventoryRepository = (InventoryRepository) inventoryRepositoryList.get(0);
        }
        return inventoryRepository;
    }


    /**
     * Updates the status of an inventory repository and accepts the corresponding stock
     * transfer notes. This method is typically involved in the stock transfer process,
     * updating the inventory status accordingly.
     *
     * @param stockTransferNotes The stock transfer notes associated with the inventory
     *            update.
     * @param status The new status to be set for the inventory.
     * @throws SystemException If a system-level error occurs during the update.
     * @throws PortalException If a portal-specific error occurs during the update.
     *
     * @AIGeneratedComment.
     */
    public void updateAndAcceptInventoryRepository(StockTransferNotes stockTransferNotes, int status) throws SystemException, PortalException
    {
        List<StockTransferItems> transferItem = StockTransferItemsLocalServiceUtil.getByTransferNoteIndex(stockTransferNotes.getNoteIndex());
        for (StockTransferItems item : transferItem)
        {
            InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(item.getItemIndex());
            if (inventoryRepository.getStatus() == 6)
            {
                inventoryRepository.setLocation(stockTransferNotes.getTransferFrom());
            }
            // In case inventory is associated mark it as paired
            if (inventoryRepository.getUserIndex() > 0)
            {
                inventoryRepository.setStatus(7);
            }
            else
            {
                inventoryRepository.setStatus(status);
            }
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
        }
    }


    /**
     * Retrieves an inventory item by its serial number and location without considering
     * the subscriber index. This is useful for inventory audits or location-based stock
     * checks.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @return The InventoryRepository object if found, or null otherwise.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndLocation(serialNumber, location, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves an inventory item by its serial number and status code. This method is
     * useful for filtering inventory items based on their current state.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param status The status code of the inventory item.
     * @return The InventoryRepository object if found, or null otherwise.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws PortalException If a portal-specific error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndStatus(serialNumber, status, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves an inventory item by its serial number from the repository. Exceptions
     * are thrown if the retrieval process encounters any issues.
     *
     * @param serialNumber The serial number of the inventory item to retrieve.
     * @return The InventoryRepository object if found, or null otherwise.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws PortalException If a portal-specific error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryBySerialNumber(String serialNumber) throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumber(serialNumber, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves an inventory item by its serial number and the subscriber index. This
     * method is typically used when the location of the inventory is not a concern.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param subscriberIndex The index of the subscriber associated with the inventory
     *            item.
     * @return The InventoryRepository object if found, or null otherwise.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Fetches an inventory item from the repository based on serial number, location, and
     * subscriber index. This can be used to validate if an inventory item is assigned to
     * a specific subscriber at a given location.
     *
     * @param serialNumber The serial number of the inventory item.
     * @param location The location where the inventory item is stored.
     * @param subscriberIndex The index of the subscriber.
     * @return The InventoryRepository object if found, or null otherwise.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getInventoryBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long subscriberIndex)
            throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, subscriberIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Public API to reserve an inventory item for a subscriber. This method may invoke
     * private methods to perform the actual reservation process.
     *
     * @param subscriberIndex The index of the subscriber for whom the inventory is to be
     *            reserved.
     * @param inventoryItem The inventory item to be reserved.
     *
     * @AIGeneratedComment.
     */
    public void reserveInventory(long subscriberIndex, String inventoryItem)
            throws SystemException, PortalException, AlepoRollBackException, NoSuchInventoryRepositoryException
    {
        reserveInventoryToSubscriber(subscriberIndex, inventoryItem);
        if (isInventoryAvailable(inventoryItem, subscriberIndex))
        {
            logger.info("inventory is available :" + inventoryItem);
        }
        else
        {
            logger.warn("Inventoryitem :" + inventoryItem + " is not available to reserve");
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inventoryItem);
        }
    }


    /**
     * Reserves an inventory item to a subscriber based on the provided index. This method
     * is private and is intended to be called internally within the service. Exceptions
     * are thrown if reservation is unsuccessful.
     *
     * @param subscriberIndex The index of the subscriber to reserve the inventory item
     *            for.
     * @param inventoryItem The inventory item to be reserved.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error.
     *
     * @AIGeneratedComment.
     */
    private void reserveInventoryToSubscriber(long subscriberIndex, String inventoryItem) throws SystemException, AlepoRollBackException
    {
        InventoryRepository inventoryToallocate = getInventoryRepository(inventoryItem);
        logger.info("Reserving the Inventory :" + inventoryItem + " to subscriberIndex : " + subscriberIndex + " AvailableCapacity :"
                + inventoryToallocate.getAvailableCapacity() + " Reserved Capacity : " + inventoryToallocate.getReservedCapacity());
        inventoryToallocate.setDateOfUse(new Date());
        inventoryToallocate.setUserIndex(subscriberIndex);
        inventoryToallocate.setReleaseDate(null);
        inventoryToallocate.setReservedCapacity(inventoryToallocate.getReservedCapacity() + 1);
        InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryToallocate);
    }


    /**
     * Releases a reserved inventory item for the specified subscriber index. If any
     * system or rollback exceptions occur, they are propagated to the caller.
     *
     * @param subscriberIndex The index of the subscriber whose inventory item is to be
     *            released.
     * @param inventoryItem The inventory item to release.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error.
     *
     * @AIGeneratedComment.
     */
    public void releaseReservedInventory(long subscriberIndex, String inventoryItem) throws SystemException, AlepoRollBackException
    {
        InventoryRepository inventoryToRelease = getInventoryRepository(inventoryItem);
        logger.info("Releasing reserved the Inventory :" + inventoryItem + " to subscriberIndex : " + subscriberIndex + " AvailableCapacity :"
                + inventoryToRelease.getAvailableCapacity() + " Reserved Capacity : " + inventoryToRelease.getReservedCapacity());
        if (inventoryToRelease.getUserIndex() != subscriberIndex && inventoryToRelease.getReservedCapacity() > 0)
        {
            throw new AlepoRollBackException("releaseReserveInventory", InventoryErrorKeys.KEY_INVENTORY_NOT_RESERVED_FOR_SUBSCRIBER);
        }
        if (inventoryToRelease.getReservedCapacity() <= 0)
        {
            throw new AlepoRollBackException("releaseReserveInventory", InventoryErrorKeys.KEY_INVENTORY_NOT_RESERVED);
        }
        else if (inventoryToRelease.getReservedCapacity() == 1 && inventoryToRelease.getStatus() == AVAVILABLE_INVENTORY)
        {
            inventoryToRelease.setUserIndex(0);
            inventoryToRelease.setReservedCapacity(0);
        }
        else
        {
            inventoryToRelease.setReservedCapacity(inventoryToRelease.getReservedCapacity() - 1);
        }
        InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryToRelease);
    }


    /**
     * Retrieves a list of InventoryRepository objects that are reserved for a given
     * subscriber index.
     *
     * @param subscriberIndex The index of the subscriber for whom the reserved
     *            inventories are to be retrieved.
     * @return A list of reserved InventoryRepository objects.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getListOfReservedInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfReservedInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfReservedInventories = this.inventoryRepositoryPersistence.findBySubscriberReservedInventories(subscriberIndex, 0,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no ReservedInventories");
            logger.trace(e);
        }
        return listOfReservedInventories;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<InventoryRepository> getInventoryRepositoryListByCustomQuery(String queryId, Map<String, Object> filterClause,
            Map<String, String> placeholderValues)
    {
        List<InventoryRepository> inventoryRepositoryList = new ArrayList<>();
        try
        {
            String customQuery = SqlQueriesUtil.getInstance().getQuery(queryId);
            customQuery = customQuery.replace("@APPLICATION_DATE@", AjaxHelper.getDbDateFormat(new Date()));
            customQuery = customQuery.replace(StringPoolExt.SELECT_CLAUSE, "inventoryRepository.*");
            customQuery = customQuery.replace(StringPoolExt.WHERE_CLAUSE, "1=1");
            if (placeholderValues != null)
            {
                for (Map.Entry<String, String> entry : placeholderValues.entrySet())
                {
                    customQuery = customQuery.replace(entry.getKey(), entry.getValue());
                }
            }
            logger.debug("CustomQuery: " + customQuery);
            Map<String, Class<?>> classMap = new HashMap<String, Class<?>>();
            classMap.put("inventoryRepository", UIHelper.returnEntityIMPL(InventoryRepository.class));
            inventoryRepositoryList = (List) CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, classMap, filterClause, 0, 99999);
        }
        catch (ClassNotFoundException e)
        {
            logger.error("Failed to get inventoryRepository list by custom query" + e.getMessage(), e);
        }
        return inventoryRepositoryList;
    }
}