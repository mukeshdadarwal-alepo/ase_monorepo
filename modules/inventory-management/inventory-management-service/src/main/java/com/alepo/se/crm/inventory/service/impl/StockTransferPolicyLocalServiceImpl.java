package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.StockTransferPolicyLocalServiceBaseImpl;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing stock transfer policies. This
 * class handles business logic associated with stock transfer policy entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferPolicy", service = AopService.class)
public class StockTransferPolicyLocalServiceImpl extends StockTransferPolicyLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves a list of stock transfer policies associated with a specific affiliate.
     *
     * @param affiliateIndex The index of the affiliate to get the stock transfer policies
     *            for.
     * @return A list of StockTransferPolicy objects associated with the given affiliate
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<StockTransferPolicy> getStockTransferPolicyByAffiliate(Long affiliateIndex)
    {
        try
        {
            return stockTransferPolicyPersistence.findByAffiliate(affiliateIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }


    /**
     * Obtains the stock transfer policy by its index.
     *
     * @param policyIndex The index of the stock transfer policy to be retrieved.
     * @return The StockTransferPolicy object for the given index, or null if not found.
     *
     * @AIGeneratedComment.
     */
    @Override
    public StockTransferPolicy getStockTransferPolicy(long policyIndex)
    {
        StockTransferPolicy policy = null;
        try
        {
            policy = super.getStockTransferPolicy(policyIndex);
        }
        catch (PortalException | SystemException e)
        {
        }
        return policy;
    }


    /**
     * Fetches the stock transfer policy by its name.
     *
     * @param policyName The name of the stock transfer policy to retrieve.
     * @return The StockTransferPolicy object with the specified name, or null if it does
     *         not exist.
     *
     * @AIGeneratedComment.
     */
    public StockTransferPolicy getStockTransferPolicyName(String policyName)
    {
        StockTransferPolicy policy = null;
        try
        {
            policy = stockTransferPolicyPersistence.fetchBystockTransferPolicyName(policyName, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
        }
        return policy;
    }


    /**
     * Retrieves the stock transfer policy associated with the given affiliate index.
     *
     * @param affiliateIndex The index of the affiliate whose stock transfer policy is to
     *            be retrieved.
     * @return The StockTransferPolicy object for the specified affiliate index, or null
     *         if not found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unused")
    public StockTransferPolicy getStockTransferPolicyWithAffiliateIndex(long affiliateIndex)
    {
        Affiliates affiliate = null;
        StockTransferPolicy policy = null;
        try
        {
            affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
            if (affiliate != null)
            {
                List<StockTransferPolicy> StockTransferPolicy = getStockTransferPolicyByAffiliate(affiliateIndex);
                if (StockTransferPolicy != null && !StockTransferPolicy.isEmpty())
                {
                    policy = StockTransferPolicy.get(0);
                }
                else
                {
                    policy = StockTransferPolicyLocalServiceUtil.getStockTransferPolicy(affiliate.getPolicyIndex());
                }
            }
        }
        catch (Exception e)
        {
            logger.info(e.getMessage());
        }
        logger.info("policy" + policy);
        return policy;
    }


    /**
     * Verifies whether transfers outside the affiliate's hierarchy are allowed.
     *
     * @param affiliateIndex The index of the affiliate to verify the policy for.
     * @return True if transfers outside the hierarchy are permitted, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAllowedOutsideHierarchcy(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowOutsideHierarchy() : false;
    }


    /**
     * Checks if external to internal transfers are permitted for the specified affiliate
     * index.
     *
     * @param affiliateIndex The index of the affiliate to check the transfer policy for.
     * @return True if external to internal transfers are allowed, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAllowExternalToInternalTransfers(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowExternalToInternalTransfers() : false;
    }


    /**
     * Determines if transfers upwards in the hierarchy are allowed for the given
     * affiliate.
     *
     * @param affiliateIndex The index of the affiliate to check the policy for.
     * @return True if transfers upwards in the hierarchy are permitted, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAllowTransfersUpwardsInHierarchy(long affiliateIndex)
    {
        StockTransferPolicy policy = getStockTransferPolicyWithAffiliateIndex(affiliateIndex);
        return policy != null ? policy.isAllowTransfersUpwardsInHierarchy() : false;
    }
}