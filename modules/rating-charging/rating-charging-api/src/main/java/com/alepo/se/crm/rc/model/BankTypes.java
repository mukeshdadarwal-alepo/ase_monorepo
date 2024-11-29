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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the BankTypes service. Represents a row in the
 * &quot;banktypes&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.rc.model.impl.BankTypesImpl")
@ProviderType
public interface BankTypes extends BankTypesModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.rc.model.impl.BankTypesImpl</code> and rerun ServiceBuilder
     * to automatically copy the method declarations to this interface.
     */
    public static final Accessor<BankTypes, Long> BANK_TYPE_INDEX_ACCESSOR = new Accessor<BankTypes, Long>()
    {

        @Override
        public Long get(BankTypes bankTypes)
        {
            return bankTypes.getBankTypeIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<BankTypes> getTypeClass()
        {
            return BankTypes.class;
        }
    };


    /**
     * Identifies if the current bank type is a bonus bank. Bonus banks are often used for
     * promotional credits or rewards.
     *
     * @return True if it is a bonus bank, false otherwise. @AIGeneratedComment.
     */
    public boolean isBonusBank();


    /**
     * Checks if the current bank type represents a wallet bank. A wallet bank is
     * typically used for managing virtual currency or points within a system.
     *
     * @return True if it is a wallet bank, false otherwise. @AIGeneratedComment.
     */
    public boolean isWalletBank();


    /**
     * Determines if the current bank type is the main wallet. This method might throw
     * exceptions if issues occur while accessing portal or system resources.
     *
     * @return True if it is the main wallet, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}