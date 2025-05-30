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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the AffiliateAllowances service. Represents a row in
 * the &quot;affiliateAllowances&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowancesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesImpl")
@ProviderType
public interface AffiliateAllowances extends AffiliateAllowancesModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<AffiliateAllowances, Long> BANK_INSTANCE_INDEX_ACCESSOR = new Accessor<AffiliateAllowances, Long>()
    {

        @Override
        public Long get(AffiliateAllowances affiliateAllowances)
        {
            return affiliateAllowances.getBankInstanceIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<AffiliateAllowances> getTypeClass()
        {
            return AffiliateAllowances.class;
        }
    };


    /**
     * Checks if the current affiliate is associated with a wallet bank.
     *
     * @return True if the affiliate is a wallet bank, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isWalletBank() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the name of the bank associated with the current affiliate.
     *
     * @return The name of the bank.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}