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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

/**
 * The extended model implementation for the AffiliateAllowances service. Represents a row
 * in the &quot;affiliateAllowances&quot; database table, with each column mapped to a
 * property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.reseller.model.AffiliateAllowances</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class AffiliateAllowancesImpl extends AffiliateAllowancesBaseImpl
{   
    public AffiliateAllowancesImpl() 
    {
    }   
    
    public boolean isWalletBank() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.isWalletBank();
    }
    
    public String getBankName() throws PortalException, SystemException
    {
        BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(getBankTypeIndex());
        return bankTypes.getBankName();
    }
}
