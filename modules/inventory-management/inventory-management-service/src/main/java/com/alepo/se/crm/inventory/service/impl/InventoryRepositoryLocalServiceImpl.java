/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
 * The implementation of the inventory repository local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.InventoryRepositoryLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryRepositoryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryRepository", service = AopService.class)
public class InventoryRepositoryLocalServiceImpl extends InventoryRepositoryLocalServiceBaseImpl
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(InventoryRepository.class);
    /** The Constant AVAVILABLE_INVENTORY. */
    private static final int AVAVILABLE_INVENTORY = 0;
    /** The Constant HELD_INVENTORY. */
    private static final int HELD_INVENTORY = 0;
    /** The Constant ALLOCATED_INVENTORY. */
    private static final int ALLOCATED_INVENTORY = 1;
    /** The Constant NOTWORKING_INVENTORY. */
    private static final int NOTWORKING_INVENTORY = 2;
    /** The Constant BLOCKED_INVENTORY. */
    private static final int BLOCKED_INVENTORY = 3;
    private long releaseInventoryAssociatedSubscriberIndex = 0;


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.InventoryRepositoryLocalServiceBaseImpl#
     * addInventoryRepository(com.alepo.product.ase.model. InventoryRepository)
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
     * Returns the map of inventories allocated to subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @return Map of All subscriber inventory with there inventory type as key
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public HashMap<String, String> getAllSubscriberInvetories(Long subscriberIndex) throws SystemException, PortalException
    {
        logger.info("Fetching the  inventoryitems for the subscriber: " + subscriberIndex);
        HashMap<String, String> subscriberInventoryMap = new HashMap<String, String>();
        List<InventoryRepository> inventoryList = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, ALLOCATED_INVENTORY);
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.InventoryRepositoryLocalService#blockInventory(com
     * .alepo.product.ase.model.InventoryRepository)
     */
    public InventoryRepository blockInventory(InventoryRepository repository) throws SystemException, PortalException
    {
        repository.setStatus(BLOCKED_INVENTORY);
        return InventoryRepositoryLocalServiceUtil.updateInventoryRepository(repository);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.InventoryRepositoryLocalService#unblockInventory(
     * com.alepo.product.ase.model.InventoryRepository)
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
     * Returns the inventory repository based on inventory repository name.
     * 
     * @param inventoryItem the inventory item
     * @return InventoryRepository
     * @throws SystemException the system exception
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


    public InventoryRepository getInventoryRepository(String inventoryItem) throws SystemException
    {
        return getInventoryRepositoryDB(inventoryItem);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.base.InventoryRepositoryLocalServiceBaseImpl#
     * updateInventoryRepository(com.alepo.product.ase.model. InventoryRepository)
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
     * Checks the inventory repository for depletion alert.
     * 
     * @param inventoryRepository the inventory repository
     */
    private void checkForDepletionAlert(InventoryRepository inventoryRepository)
    {
        Thread depletionThread = new Thread(new InventoryDepletionThread(inventoryRepository, ContextHelperUtil.getOpereationCode()));
        logger.debug("Spawning depletionThread for operatoe level depletion alert!");
        depletionThread.start();
    }


    /**
     * Determines whether the inventory repository is available for use.
     * 
     * @param inventoryItem the inventory item
     * @return true or false
     * @throws SystemException the system exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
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


    private boolean isCapacityAvailable(InventoryRepository inventoryRepository)
    {
        return inventoryRepository.getTotalCapacity() >= ((inventoryRepository.getTotalCapacity() - inventoryRepository.getAvailableCapacity())
                + inventoryRepository.getReservedCapacity());
    }


    /**
     * Returns the list of inventory and assigns it to the affiliate.
     * 
     * @param affiliateName the affiliate name
     * @return List of inventory assign to affiliate
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public List<InventoryRepository> getAffiliateInventories(String affiliateName) throws SystemException, AlepoRollBackException
    {
        List<InventoryRepository> inventoryWithAffiliate = this.inventoryRepositoryPersistence.findByAffiliateInventories(affiliateName);
        logger.debug("Affiliate " + affiliateName + " have the inventories:" + inventoryWithAffiliate);
        return inventoryWithAffiliate;
    }


    /**
     * Releases the allocated inventory associated with a subscriber.
     * 
     * @param inventoryItemToRelease the inventory item to release
     * @throws SystemException the system exception
     * @throws PortalException
     * @throws AlepoRollBackException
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
     * Releases the multiple inventories that are associated with the user.
     * 
     * @param subscriberIndex the subscriber index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the status of inventory, or "No status defined" if the value is null.
     * 
     * @param inventoryItem the inventory item
     * @return inventory status (Available,Held,Allocated,Not working,Blocked)
     * @throws SystemException the system exception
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
                if (!new Date().after(tempReleaseDate.getTime()))
                {
                    return "Held";
                }
            }
            else if (invType.getQuarantinePeriod() != null && invType.getQuarantinePeriod() > 0 && status == 0)
            {
                tempReleaseDate.add(Calendar.DAY_OF_MONTH, invType.getQuarantinePeriod());
                logger.info("tempReleaseDate by adding inventory type quarnatine period:: " + tempReleaseDate.getTime());
                if (!new Date().after(tempReleaseDate.getTime()))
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
     * Returns the list of subscriber inventory based on inventory type.
     * 
     * @param subscriberIndex the subscriber index
     * @param inventoryTypeIndex the inventory type index
     * @return the subscriber inventory by type
     * @throws SystemException the system exception
     */
    public List<InventoryRepository> getSubscriberInventoryByType(long subscriberIndex, int inventoryTypeIndex) throws SystemException
    {
        List<InventoryRepository> inventoryRepositories = this.inventoryRepositoryPersistence
                .findByUserInventoryByInventoryTypeIndex((int) subscriberIndex, null, ALLOCATED_INVENTORY, inventoryTypeIndex);
        return inventoryRepositories;
    }


    /**
     * Returns the list of allocated subscriber inventory repository.
     * 
     * @param subscriberIndex the subscriber index
     * @return the list of allocated subscriber inventories
     */
    public List<InventoryRepository> getListOfAllocatedSubscriberInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfAllocatedSubscriberInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfAllocatedSubscriberInventories = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, ALLOCATED_INVENTORY);
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no inventories allocated");
            logger.trace(e);
        }
        return listOfAllocatedSubscriberInventories;
    }


    /**
     * Returns the list of blocked subscriber inventory repository.
     * 
     * @param subscriberIndex the subscriber index
     * @return the list of blocked subscriber inventories
     */
    public List<InventoryRepository> getListOfBlockedSubscriberInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfBlockedInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfBlockedInventories = this.inventoryRepositoryPersistence.findByUserInventory(subscriberIndex, BLOCKED_INVENTORY);
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no inventories allocated");
            logger.trace(e);
        }
        return listOfBlockedInventories;
    }


    /**
     * Returns the list of inventory repository based on inventory type.
     * 
     * @param inventoryTypeIndex the inventory type index
     * @return list of inventory repository
     * @throws SystemException the system exception
     */
    public List<InventoryRepository> getInventoryRepositoryByInventoryType(int inventoryTypeIndex) throws SystemException
    {
        return this.inventoryRepositoryPersistence.findByInventoryType(inventoryTypeIndex);
    }


    /**
     * Deletes the inventory repository if inventory status is "not working" and their is
     * no affiliate associated with it.
     * 
     * @param inventoryRepository the inventory repository
     * @throws SystemException ,PortalException,AlepoRollBackException
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public InventoryRepository deleteInventoryRepository(InventoryRepository inventoryRepository)
            throws SystemException, PortalException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("inventoryRepository", inventoryRepository.getInventoryItem(), inventoryRepository);
        return super.deleteInventoryRepository(inventoryRepository);
    }


    /**
     * Allocates the inventory repository to a subscriber based on the availability of
     * inventory item.
     * 
     * @param subscriberIndex the subscriber index
     * @param inventoryItem the inventory item
     * @return true or false
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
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
     * Allocates the inventory repository to a subscriber based on subscriber index,
     * inventory item and affiliate index.
     * 
     * @param subscriberIndex the subscriber index
     * @param inventoryItem the inventory item
     * @param affiliateIndex the affiliate Index
     * @return true or false
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NoSuchInventoryRepositoryException the no such inventory repository
     *             exception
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
     * Determines whether the inventory is an affiliate inventory.
     * 
     * @param inventoryItem
     * @param affiliateIndex
     * @return boolean
     * @throws PortalException
     * @throws SystemException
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
     * Determines the inventory status and allocates an inventory to the subscriber.
     * 
     * @param subscriberIndex
     * @param inventoryItem
     * @param checkStatus
     * @throws SystemException
     * @throws NoSuchInventoryRepositoryException
     * @throws PortalException
     * @throws AlepoRollBackException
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


    public InventoryRepository getInventoryRepositoryBySubscriberAndInventory(long subscriberIndex, int inventoryTypeIndex)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        return this.inventoryRepositoryPersistence.findBySubscriberAndInventory(subscriberIndex, inventoryTypeIndex);
    }


    public InventoryRepository findByInventoryItem(String inventoryItem) throws SystemException, NoSuchInventoryRepositoryException
    {
        return this.inventoryRepositoryPersistence.findByInventoryItem(inventoryItem);
    }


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


    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location) throws SystemException, NoSuchInventoryRepositoryException
    {
        List<InventoryRepository> inventoryRepositoryList = getAvailableAndPairedInventoryList(typeIndex, location);
        if (inventoryRepositoryList.size() <= 0)
        {
            throw new NoSuchInventoryRepositoryException("InventoryRepository with location " + location + " not available");
        }
        return inventoryRepositoryList.get(0);
    }


    public InventoryRepository getRandomAvailableInventory(int typeIndex, String location, long saleOrderIndex)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        List<SalesOrderDetail> salesOrderDetailList = SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(saleOrderIndex);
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


    public long getAvailableInventoryCount(int typeIndex, String location) throws SystemException, NoSuchInventoryRepositoryException
    {
        return getAvailableAndPairedInventoryList(typeIndex, location).size();
    }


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


    public InventoryRepository getBySerialNumberAndLocation(String serialNumber, String location)
            throws SystemException, NoSuchInventoryRepositoryException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndLocation(serialNumber, location);
    }


    public InventoryRepository getInventoryBySerialNumberAndStatus(String serialNumber, int status) throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndStatus(serialNumber, status);
    }


    public InventoryRepository getInventoryBySerialNumber(String serialNumber) throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumber(serialNumber);
    }


    public InventoryRepository getInventoryBySerialNumberAndSubscriberIndex(String serialNumber, long subscriberIndex)
            throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberAndSubscriberIndex(serialNumber, subscriberIndex);
    }


    public InventoryRepository getInventoryBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long subscriberIndex)
            throws SystemException, PortalException
    {
        return inventoryRepositoryPersistence.fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, subscriberIndex);
    }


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


    public List<InventoryRepository> getListOfReservedInventories(long subscriberIndex)
    {
        List<InventoryRepository> listOfReservedInventories = new ArrayList<InventoryRepository>();
        try
        {
            listOfReservedInventories = this.inventoryRepositoryPersistence.findBySubscriberReservedInventories(subscriberIndex, 0);
        }
        catch (SystemException e)
        {
            logger.warn("Subscriber seems to have no ReservedInventories");
            logger.trace(e);
        }
        return listOfReservedInventories;
    }
}