package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.InventoryTypeLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.ListUtil;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a concrete implementation of the local service for managing inventory types.
 *
 * This service implements the business logic to interact with the underlying data store,
 * providing access to inventory type records. It extends the base implementation to offer
 * additional service methods specific to inventory types.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryType", service = AopService.class)
public class InventoryTypeLocalServiceImpl extends InventoryTypeLocalServiceBaseImpl
{

    /**
     * Retrieves an InventoryType object based on the given inventory type name.
     *
     * @param inventoryTypeName The name of the inventory type to retrieve.
     * @return The InventoryType object associated with the given name.
     * @throws NoSuchInventoryTypeException if the inventory type name does not correspond
     *             to an existing inventory type.
     * @throws SystemException if there is a system-level error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public InventoryType getInventoryType(String inventoryTypeName) throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            DynamicQuery query = InventoryTypeLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("inventoryTypeName").eq(inventoryTypeName));
            return (InventoryType) InventoryTypeLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Adds a new InventoryType to the inventory system.
     *
     * @param inventoryType The InventoryType object to add.
     * @return The added InventoryType object.
     * @throws SystemException if there is a system error during the addition process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public InventoryType addInventoryType(InventoryType inventoryType) throws SystemException
    {
        inventoryType.setSaleableTag(
                Optional.ofNullable(inventoryType.getSaleableTag()).filter(saleableTag -> !saleableTag.isBlank()).orElse(StringPool.SPACE));
        InventoryType addInventoryType = super.addInventoryType(inventoryType);
        try
        {
            return getInventoryType(addInventoryType.getInventoryTypeName());
        }
        catch (NoSuchInventoryTypeException nex)
        {
            throw new SystemException(nex);
        }
    }


    /**
     * Deletes the specified InventoryType from the inventory system.
     *
     * @param inventoryType The InventoryType object to delete.
     * @return The deleted InventoryType object.
     * @throws SystemException if there is a system error during the deletion process.
     * @throws AlepoRollBackException if a rollback occurs due to a transaction failure.
     *
     * @AIGeneratedComment.
     */
    public InventoryType deleteInventoryType(InventoryType inventoryType) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("inventoryType", inventoryType.getInventoryTypeName(), inventoryType);
        return inventoryTypePersistence.remove(inventoryType);
    }


    /**
     * Retrieves a list of saleable devices from the inventory.
     *
     * @return A list of InventoryType objects representing saleable devices.
     * @throws NoSuchInventoryTypeException if no saleable device InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the devices.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryType> getSaleableDevices() throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(7, 3, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves a list of saleable vouchers from the inventory.
     *
     * @return A list of InventoryType objects representing saleable vouchers.
     * @throws NoSuchInventoryTypeException if no saleable voucher InventoryType is found.
     * @throws SystemException if there is a system error while retrieving the vouchers.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryType> getSaleableVouchers() throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(7, 4, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves a list of all InventoryType objects that are marked as saleable.
     *
     * @return A list of all saleable InventoryType objects.
     * @throws SystemException if there is a system error while retrieving the inventory.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryType> getAllSaleableInventory() throws SystemException
    {
        try
        {
            List<InventoryType> saleableInventoryTypeList = inventoryTypePersistence.findByIsSaleable(true, CompanyThreadLocal.getCompanyId());
            List<InventoryType> sortedList = ListUtil.sort(saleableInventoryTypeList, new Comparator<InventoryType>()
            {

                /**
                 * Compares two InventoryType objects for order. Returns a negative
                 * integer, zero, or a positive integer as the first argument is less
                 * than, equal to, or greater than the second.
                 *
                 * @param inventoryType1 The first InventoryType to be compared.
                 * @param inventoryType2 The second InventoryType to be compared.
                 * @return A negative integer, zero, or a positive integer as the first
                 *         InventoryType is less than, equal to, or greater than the
                 *         second InventoryType.
                 *
                 * @AIGeneratedComment.
                 */
                public int compare(InventoryType inventoryType1, InventoryType inventoryType2)
                {
                    return inventoryType1.compareTo(inventoryType2);
                };
            });
            return sortedList;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves a list of all InventoryType objects that are marked with the specified
     * saleable tag.
     *
     * @param tagName The tag name to filter the InventoryType objects by.
     * @return A list of InventoryType objects that have the specified saleable tag.
     * @throws SystemException if there is a system error while retrieving the inventory
     *             types.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryType> getAllInventoryBySalableTag(String tagName) throws SystemException
    {
        try
        {
            return inventoryTypePersistence.findBySaleableTag(tagName, true, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves all unique tags associated with saleable inventory items.
     *
     * @return A set of unique tags from saleable inventory items.
     * @throws SystemException if there is a system error while retrieving the tags.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getAllSaleableTags() throws SystemException
    {
        try
        // Initializes an empty HashSet to store unique tag strings.
        // @AIGeneratedComment.
        {
            Set<String> tagList = new HashSet<String>();
            List<InventoryType> getAllSellableList = getAllSaleableInventory();
            for (Iterator<InventoryType> iterator = getAllSellableList.iterator(); iterator.hasNext();)
            {
                InventoryType inventoryType = (InventoryType) iterator.next();
                tagList.add(inventoryType.getSaleableTag().toUpperCase());
            }
            return tagList;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Retrieves a list of InventoryType objects filtered by category and subcategory.
     *
     * @param category The category ID to filter by.
     * @param subCategory The subcategory ID to filter by.
     * @return A list of InventoryType objects that match the given category and
     *         subcategory.
     * @throws NoSuchInventoryTypeException if no InventoryType is found for the provided
     *             category and subcategory.
     * @throws SystemException if there is a system error while retrieving the data.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryType> getByCategoryAndSubcategory(int category, int subCategory) throws NoSuchInventoryTypeException, SystemException
    {
        try
        {
            return inventoryTypePersistence.findByCategoryAndSubcategory(category, subCategory, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }
}