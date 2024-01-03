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

import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

/**
 * The extended model implementation for the Affiliates service. Represents a row in the
 * &quot;affiliates&quot; database table, with each column mapped to a property of this
 * class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods
 * are added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.reseller.model.Affiliates</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class AffiliatesImpl extends AffiliatesBaseImpl
{

    public AffiliatesImpl() 
    {
    }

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

    public List<AffiliateAllowances> affiliateAllBanks() throws PortalException, SystemException 
    {
        return AffiliateAllowancesLocalServiceUtil.findByAffiliateIndex(getAffiliateIndex());
    }
    
    public double balanceWithMaxDebt() throws PortalException, SystemException
    {
        return getCreditLimit() + getUserPaymentBalance();
    }

}
