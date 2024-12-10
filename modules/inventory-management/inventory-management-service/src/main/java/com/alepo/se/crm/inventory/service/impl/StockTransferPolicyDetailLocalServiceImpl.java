package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.StockTransferPolicyDetailLocalServiceBaseImpl;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing stock transfer policy details.
 * This class handles operations such as retrieving and deleting policy details, as well
 * as obtaining cost information by policy or affiliate.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferPolicyDetail", service = AopService.class)
public class StockTransferPolicyDetailLocalServiceImpl extends StockTransferPolicyDetailLocalServiceBaseImpl
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects for a
     * specific affiliate. This method is useful for analyzing the cost associated with
     * stock transfers for each inventory type within an affiliate.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve the cost
     *            details.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex)
    {
        Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap = new HashMap<>();
        List<StockTransferPolicy> policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyByAffiliate(affiliateIndex);
        StockTransferPolicy stockTransferPolicy = policy != null && !policy.isEmpty() ? policy.get(0) : null;
        if (stockTransferPolicy != null)
        {
            long policyIndex = stockTransferPolicy.getPolicyIndex();
            try
            {
                stockTransferPolicyDetailPersistence.findByPolicy(policyIndex, CompanyThreadLocal.getCompanyId())
                        .forEach(policyDetail -> inventoryTypeWiseCostMap.put(policyDetail.getInventoryTypeIndex(), policyDetail));
            }
            catch (SystemException e)
            {
                logger_.warn("Pricing policy not defined.");
            }
        }
        return inventoryTypeWiseCostMap;
    }


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects based on
     * a given policy index. This method is used to obtain cost details for different
     * inventory types under a specific policy.
     *
     * @param policyIndex The index of the policy for which to retrieve cost details.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyIndex(long policyIndex)
    {
        Map<Long, StockTransferPolicyDetail> inventoryTypeWiseCostMap = new HashMap<>();
        try
        {
            stockTransferPolicyDetailPersistence.findByPolicy(policyIndex, CompanyThreadLocal.getCompanyId())
                    .forEach(policyDetail -> inventoryTypeWiseCostMap.put(policyDetail.getInventoryTypeIndex(), policyDetail));
        }
        catch (SystemException e)
        {
            logger_.warn("Pricing policy not defined.");
        }
        return inventoryTypeWiseCostMap;
    }


    /**
     * Retrieves a list of StockTransferPolicyDetail objects associated with a given
     * policy index. This method is typically used to fetch all cost details related to a
     * particular stock transfer policy.
     *
     * @param policyIndex The index of the policy for which to retrieve the details.
     * @return A List of StockTransferPolicyDetail objects.
     *
     * @AIGeneratedComment.
     */
    public List<StockTransferPolicyDetail> getPolicyDetailsByPolicyIndex(long policyIndex)
    {
        try
        {
            return stockTransferPolicyDetailPersistence.findByPolicy(policyIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger_.info(e.getMessage());
        }
        return null;
    }


    /**
     * Deletes a stock transfer policy and its associated details from the system. This
     * method ensures that all relevant records are removed when a policy is no longer
     * needed.
     *
     * @param policyIndex The index of the policy to be deleted.
     * @return The deleted StockTransferPolicy object.
     * @throws SystemException If a system-level error occurs during deletion.
     * @throws PortalException If a portal-specific error occurs during deletion.
     *
     * @AIGeneratedComment.
     */
    public StockTransferPolicy deletePolicyAndDetails(long policyIndex) throws SystemException, PortalException
    {
        List<StockTransferPolicyDetail> policyDetailsList = getPolicyDetailsByPolicyIndex(policyIndex);
        if (policyDetailsList != null)
        {
            for (Iterator<StockTransferPolicyDetail> iterator = policyDetailsList.iterator(); iterator.hasNext();)
            {
                StockTransferPolicyDetail stockTransferPolicyDetail = (StockTransferPolicyDetail) iterator.next();
                StockTransferPolicyDetailLocalServiceUtil.deleteStockTransferPolicyDetail(stockTransferPolicyDetail);
            }
        }
        return StockTransferPolicyLocalServiceUtil.deleteStockTransferPolicy(policyIndex);
    }


    /**
     * Retrieves the StockTransferPolicyDetail for a specific policy and inventory type.
     * This method is used to get detailed cost information for stock transfers of a
     * particular inventory type under a given policy.
     *
     * @param policyIndex The index of the policy.
     * @param inventoryTypeIndex The index of the inventory type.
     * @return The StockTransferPolicyDetail object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public StockTransferPolicyDetail getStockTransferPolicyDetailByPolicyAndInventory(long policyIndex, long inventoryTypeIndex)
    {
        StockTransferPolicyDetail stockTransferPolicyDetail = null;
        try
        {
            stockTransferPolicyDetail = stockTransferPolicyDetailPersistence.fetchByPolicyAndInventory(policyIndex, inventoryTypeIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger_.warn("StockTransferPolicyDetail not found with policyIndex:" + policyIndex + " & inventoryTypeIndex:" + inventoryTypeIndex);
        }
        return stockTransferPolicyDetail;
    }


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects for a
     * specific affiliate and policy. This method is particularly useful for determining
     * the cost implications of stock transfers for an affiliate under a given policy.
     *
     * @param affiliateIndex The index of the affiliate for which to retrieve the cost
     *            details.
     * @param policyIndex The index of the policy applied to the affiliate.
     * @param inventoryrepositoryIndex An array of inventory repository indexes used for
     *            the lookup.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostForAffiliate(long affiliateIndex, long policyIndex,
            String inventoryrepositoryIndex[])
    {
        Map<Long, StockTransferPolicyDetail> newStockTransferDetailMap = new HashMap<>();
        Map<Long, StockTransferPolicyDetail> stockTransferDetailMap = getInventoryTypeWiseCostForAffiliate(affiliateIndex);
        if (stockTransferDetailMap.isEmpty())
        {
            stockTransferDetailMap = getInventoryTypeWiseCostByPolicyIndex(policyIndex);
        }
        if (!stockTransferDetailMap.isEmpty())
        {
            StockTransferPolicyDetail details = stockTransferDetailMap.values().iterator().next();
            policyIndex = details.getPolicyIndex();
        }
        for (String repositoryIndex : inventoryrepositoryIndex)
        {
            InventoryRepository iRepository = null;
            try
            {
                iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(Long.parseLong(repositoryIndex));
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
            }
            if (iRepository != null)
            {
                if (stockTransferDetailMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                {
                    newStockTransferDetailMap.put((long) iRepository.getInventoryTypeIndex(),
                            stockTransferDetailMap.get((long) iRepository.getInventoryTypeIndex()));
                }
                else
                {
                    // if stockTransferPolicy is not available then it will add in the
                    // policy details and will return.
                    StockTransferPolicyDetailPK primaryKey;
                    try
                    {
                        primaryKey = new StockTransferPolicyDetailPK(CounterLocalServiceUtil.increment(StockTransferPolicyDetail.class.getName()),
                                iRepository.getInventoryTypeIndex());
                        StockTransferPolicyDetail stockTransferPolicyDetail = StockTransferPolicyDetailLocalServiceUtil
                                .createStockTransferPolicyDetail(primaryKey);
                        stockTransferPolicyDetail.setPolicyIndex(policyIndex);
                        stockTransferPolicyDetail
                                .setCost(InventoryTypeLocalServiceUtil.getInventoryType((long) iRepository.getInventoryTypeIndex()).getCost());
                        stockTransferPolicyDetail.setDiscount(0);
                        stockTransferPolicyDetail.setDiscountType(0);
                        stockTransferPolicyDetail.setTaxTypeIndex(0);
                        StockTransferPolicyDetailLocalServiceUtil.addStockTransferPolicyDetail(stockTransferPolicyDetail);
                        newStockTransferDetailMap.put((long) iRepository.getInventoryTypeIndex(), stockTransferPolicyDetail);
                    }
                    catch (Exception e)
                    {
                        logger_.info(e.getMessage());
                    }
                }
            }
        }
        logger_.info("stockTransfer item details" + newStockTransferDetailMap);
        return newStockTransferDetailMap;
    }


    /**
     * Retrieves a map of inventory type IDs to StockTransferPolicyDetail objects based on
     * a given policy name. This method is used to obtain cost details for different
     * inventory types under a specified policy.
     *
     * @param policyName The name of the policy for which to retrieve cost details.
     * @param inventoryrepositoryIndex An array of inventory repository indexes used for
     *            the lookup.
     * @return A Map with keys being inventory type IDs and values being
     *         StockTransferPolicyDetail objects.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, StockTransferPolicyDetail> getInventoryTypeWiseCostByPolicyName(String policyName, String inventoryrepositoryIndex[])
    {
        Map<Long, StockTransferPolicyDetail> newStockTransferDetailMap = new HashMap<>();
        StockTransferPolicy policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicyName(policyName);
        if (policy != null)
        {
            return getInventoryTypeWiseCostForAffiliate(policy.getAffiliateIndex(), policy.getPolicyIndex(), inventoryrepositoryIndex);
        }
        return newStockTransferDetailMap;
    }
}