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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.constants.BankCategory;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * The extended model implementation for the BankTypes service. Represents a row in the
 * &quot;banktypes&quot; database table, with each column mapped to a property of this
 * class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.rc.model.BankTypes</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class BankTypesImpl extends BankTypesBaseImpl
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Checks whether the bank category is bonus bank or not.
     * 
     * @return true, if is bonus bank
     */
    public boolean isBonusBank()
    {
        return getBankCategory() == BankCategory.BONUS_BANK;
    }


    /**
     * Checks whether the bank category is wallet bank or not.
     * 
     * @return true, if is wallet bank
     */
    public boolean isWalletBank()
    {
        return (getBankCategory() == BankCategory.WALLET_BANK);
    }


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
