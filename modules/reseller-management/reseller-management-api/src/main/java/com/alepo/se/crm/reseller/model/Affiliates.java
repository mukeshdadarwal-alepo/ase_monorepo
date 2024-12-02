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
 * The extended model interface for the Affiliates service. Represents a row in the
 * &quot;affiliates&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.reseller.model.impl.AffiliatesImpl")
@ProviderType
public interface Affiliates extends AffiliatesModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.reseller.model.impl.AffiliatesImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<Affiliates, Long> AFFILIATE_INDEX_ACCESSOR = new Accessor<Affiliates, Long>()
    {

        @Override
        public Long get(Affiliates affiliates)
        {
            return affiliates.getAffiliateIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Affiliates> getTypeClass()
        {
            return Affiliates.class;
        }
    };


    /**
     * Fetches a list of affiliate allowances from all wallet banks. This method is
     * responsible for gathering the allowances from wallet-linked banks.
     *
     * @return A list of AffiliateAllowances objects that represent the allowances from
     *         wallet banks.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public java.util.List<AffiliateAllowances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves a list of affiliate allowances for all banks. This method fetches
     * allowances data associated with various banking affiliates.
     *
     * @return A list of AffiliateAllowances objects representing the allowances for each
     *         bank.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public java.util.List<AffiliateAllowances> affiliateAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates the balance of an account considering the maximum allowed debt. This
     * method ensures that the balance does not exceed the predefined debt limit.
     *
     * @return The calculated balance after considering the maximum debt.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public double balanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}