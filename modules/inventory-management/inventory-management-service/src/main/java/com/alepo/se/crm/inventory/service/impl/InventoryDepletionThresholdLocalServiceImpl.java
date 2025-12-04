package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;
import com.alepo.se.crm.inventory.service.InventoryDepletionThresholdLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.InventoryDepletionThresholdLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing inventory depletion thresholds.
 * This class handles business logic associated with the inventory depletion thresholds
 * such as retrieval and updating of threshold values.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.InventoryDepletionThreshold", service = AopService.class)
public class InventoryDepletionThresholdLocalServiceImpl extends InventoryDepletionThresholdLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(InventoryDepletionThresholdLocalServiceImpl.class);


    /**
     * Retrieves a specific InventoryDepletionThreshold based on the affiliate index and
     * inventory type index.
     *
     * @param affiliateIndex The index of the affiliate.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The InventoryDepletionThreshold object corresponding to the given indexes,
     *         or null if not found.
     *
     * @AIGeneratedComment.
     */
    public InventoryDepletionThreshold getInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex)
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = InventoryDepletionThresholdLocalServiceUtil.createInventoryDepletionThreshold(0L);
        try
        {
            inventoryDepletionThreshold = inventoryDepletionThresholdPersistence.fetchByInventoryDepletionThreshold(affiliateIndex,
                    inventoryTypeIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("InventoryDepletionThreshold corresponding to affiliateIndex" + affiliateIndex + " and inventoryTypeIndex"
                    + inventoryTypeIndex + " not found");
        }
        return inventoryDepletionThreshold;
    }


    /**
     * Fetches a list of InventoryDepletionThreshold objects associated with a specific
     * affiliate index.
     *
     * @param affiliateIndex The index of the affiliate for which inventory depletion
     *            thresholds are to be fetched.
     * @return A list of InventoryDepletionThreshold objects for the given affiliate
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryDepletionThreshold> getByAffiliateIndex(long affiliateIndex)
    {
        List<InventoryDepletionThreshold> inventoryDepletionThreshold = new ArrayList<InventoryDepletionThreshold>();
        try
        {
            return inventoryDepletionThresholdPersistence.findByInventoryDepletionThresholds(affiliateIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn("InventoryDepletionThreshold corresponding to affiliateIndex" + affiliateIndex + " not found");
        }
        return inventoryDepletionThreshold;
    }


    /**
     * Retrieves a map of inventory type indexes to their corresponding depletion
     * threshold values for a given affiliate.
     *
     * @param affiliateIndex The index of the affiliate for which the depletion thresholds
     *            are to be retrieved.
     * @return A map where the keys are inventory type indexes and the values are the
     *         associated depletion threshold values.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes"})
    public Map<Long, Long> getDepletionThresholdList(long affiliateIndex)
    {
        Map<Long, Long> affliateInventoryTypeMap = new HashMap<Long, Long>();
        List<InventoryDepletionThreshold> inventoryDepletionThresholds = getByAffiliateIndex(affiliateIndex);
        for (Iterator iterator = inventoryDepletionThresholds.iterator(); iterator.hasNext();)
        {
            InventoryDepletionThreshold inventoryDepletionThreshold = (InventoryDepletionThreshold) iterator.next();
            affliateInventoryTypeMap.put(inventoryDepletionThreshold.getInventoryTypeIndex(),
                    inventoryDepletionThreshold.getDepletionAlertThreshold());
        }
        return affliateInventoryTypeMap;
    }
}