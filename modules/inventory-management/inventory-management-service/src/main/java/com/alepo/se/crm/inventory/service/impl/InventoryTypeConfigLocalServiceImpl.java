package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.InventoryTypeConfig;
import com.alepo.se.crm.inventory.service.base.InventoryTypeConfigLocalServiceBaseImpl;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The InventoryTypeConfigLocalServiceImpl class provides a concrete implementation of the
 * InventoryTypeConfig service. It extends the base service implementation to provide
 * service methods for managing inventory type configurations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryTypeConfig", service = AopService.class)
public class InventoryTypeConfigLocalServiceImpl extends InventoryTypeConfigLocalServiceBaseImpl
{

    /**
     * Retrieves the configuration settings for a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose configuration is
     *            being requested.
     * @return The InventoryTypeConfig object containing the configuration for the
     *         specified inventory type index.
     *
     * @AIGeneratedComment.
     */
    public InventoryTypeConfig getConfigByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            return inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Obtains the discount policy for a given inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type whose discount policy is
     *            to be retrieved.
     * @return The DiscountPolicies object related to the specified inventory type index,
     *         or null if no policy is found.
     *
     * @AIGeneratedComment.
     */
    public DiscountPolicies getDiscountPolicyByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex,
                    CompanyThreadLocal.getCompanyId());
            if (inventoryConfig == null)
            {
                return null;
            }
            DiscountPolicies discountPolicy = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(inventoryConfig.getDiscountPolicyIndex());
            if (discountPolicy.getType() == 0)
            {
                return discountPolicy;
            }
            return null;
        }
        catch (SystemException | PortalException e)
        {
            return null;
        }
    }


    /**
     * Fetches the tax types associated with a specific inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type for which tax types are
     *            to be retrieved.
     * @return The TaxTypes object associated with the specified inventory type index, or
     *         null if not found.
     *
     * @AIGeneratedComment.
     */
    public TaxTypes getTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex,
                    CompanyThreadLocal.getCompanyId());
            if (inventoryConfig == null)
            {
                return null;
            }
            TaxTypes taxTypes = TaxTypesLocalServiceUtil.getTaxTypes(inventoryConfig.getGlobalTaxPolicyIndex());
            return taxTypes;
        }
        catch (SystemException | PortalException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a list of state tax types based on the provided inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type used to filter state tax
     *            types.
     * @return A list of TaxTypes objects that correspond to the given inventory type
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<TaxTypes> getStateTaxTypesByInventoryTypeIndex(Long inventoryTypeIndex)
    {
        List<TaxTypes> taxTypesList = new ArrayList<TaxTypes>();
        try
        {
            InventoryTypeConfig inventoryConfig = inventoryTypeConfigPersistence.fetchByinventoryTypeIndex(inventoryTypeIndex,
                    CompanyThreadLocal.getCompanyId());
            if (inventoryConfig == null)
            {
                return taxTypesList;
            }
            String[] stateTaxes = inventoryConfig.getStateTaxPolicyIndex().split(",");
            for (String stateTaxIndex : stateTaxes)
            {
                if (!StringPool.BLANK.equals(stateTaxIndex))
                {
                    taxTypesList.add(TaxTypesLocalServiceUtil.getTaxTypes(Long.valueOf(stateTaxIndex)));
                }
            }
        }
        catch (SystemException | PortalException e)
        {
        }
        return taxTypesList;
    }
}