package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.constants.BankCategory;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * Implements the behavior of various bank types within a financial application. This
 * class extends BankTypesBaseImpl to provide concrete implementations for bank type
 * operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BankTypesImpl extends BankTypesBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link com.alepo.se.crm.rc.model.BankTypes}
     * instead.
     */

    private static final long serialVersionUID = 1L;


    /**
     * Identifies if the current bank type is a bonus bank. Bonus banks are often used for
     * promotional credits or rewards.
     *
     * @return True if it is a bonus bank, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isBonusBank()
    {
        return getBankCategory() == BankCategory.BONUS_BANK;
    }


    /**
     * Checks if the current bank type represents a wallet bank. A wallet bank is
     * typically used for managing virtual currency or points within a system.
     *
     * @return True if it is a wallet bank, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isWalletBank()
    {
        return (getBankCategory() == BankCategory.WALLET_BANK);
    }


    /**
     * Determines if the current bank type is the main wallet. This method might throw
     * exceptions if issues occur while accessing portal or system resources.
     *
     * @return True if it is the main wallet, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isMainWallet() throws PortalException, SystemException
    {
        if (this.isWalletBank())
        {
            if (StringUtils.isNotBlank(this.getCreditLimitTokenLabel()) && this.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
            {
                return true;
            }
        }
        return false;
    }
}
