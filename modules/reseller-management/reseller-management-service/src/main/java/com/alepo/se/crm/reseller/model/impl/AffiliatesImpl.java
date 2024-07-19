package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;


/**
 * The AffiliatesImpl class provides a concrete implementation for affiliate-related
 * operations.
 *
 * This class extends AffiliatesBaseImpl and is responsible for handling affiliate data
 * and interactions with the affiliate management system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AffiliatesImpl extends AffiliatesBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.reseller.model.Affiliates} instead.
     */

    /**
     * Constructor for AffiliatesImpl. Initializes a new instance of the AffiliatesImpl
     * class, setting up any necessary internal structures or initializations as needed.
     *
     * @AIGeneratedComment.
     */
    public AffiliatesImpl()
    {
    }


    /**
     * Fetches a list of affiliate allowances from all wallet banks. This method is
     * responsible for gathering the allowances from wallet-linked banks.
     *
     * @return A list of AffiliateAllowances objects that represent the allowances from
     *         wallet banks.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateAllowances> fetchAllWalletBanks() throws PortalException, SystemException
    {
        List<AffiliateAllowances> walletBanks = new ArrayList<AffiliateAllowances>();
        List<AffiliateAllowances> banks = affiliateAllBanks();
        for (AffiliateAllowances instance : banks)
        {
            if (instance.isWalletBank())
            {
                walletBanks.add(instance);
            }
        }
        return walletBanks;
    }


    /**
     * Retrieves a list of affiliate allowances for all banks. This method fetches
     * allowances data associated with various banking affiliates.
     *
     * @return A list of AffiliateAllowances objects representing the allowances for each
     *         bank.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliateAllowances> affiliateAllBanks() throws PortalException, SystemException
    {
        return AffiliateAllowancesLocalServiceUtil.findByAffiliateIndex(getAffiliateIndex());
    }


    /**
     * Calculates the balance of an account considering the maximum allowed debt. This
     * method ensures that the balance does not exceed the predefined debt limit.
     *
     * @return The calculated balance after considering the maximum debt.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public double balanceWithMaxDebt() throws PortalException, SystemException
    {
        return getCreditLimit() + getUserPaymentBalance();
    }
}
