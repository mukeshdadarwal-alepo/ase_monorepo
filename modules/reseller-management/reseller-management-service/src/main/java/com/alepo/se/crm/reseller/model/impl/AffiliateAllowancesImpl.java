package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The AffiliateAllowancesImpl class is an implementation of the AffiliateAllowances
 * interface. It provides functionality specific to affiliate allowances within the
 * system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class AffiliateAllowancesImpl extends AffiliateAllowancesBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.reseller.model.AffiliateAllowances} instead.
     */

    /**
     * Constructor for AffiliateAllowancesImpl. Initializes a new instance of the class.
     *
     * @AIGeneratedComment.
     */
    public AffiliateAllowancesImpl()
    {
    }


    /**
     * Checks if the current affiliate is associated with a wallet bank.
     *
     * @return True if the affiliate is a wallet bank, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isWalletBank() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.isWalletBank();
    }


    /**
     * Retrieves the name of the bank associated with the current affiliate.
     *
     * @return The name of the bank.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public String getBankName() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.getBankName();
    }
}
