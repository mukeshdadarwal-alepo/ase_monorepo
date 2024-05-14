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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the BankInstances service. Represents a row in the
 * &quot;bankinstances&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.BankInstancesImpl")
@ProviderType
public interface BankInstances extends BankInstancesModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<BankInstances, Long> BANK_INSTANCE_INDEX_ACCESSOR = new Accessor<BankInstances, Long>()
    {

        @Override
        public Long get(BankInstances bankInstances)
        {
            return bankInstances.getBankInstanceIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<BankInstances> getTypeClass()
        {
            return BankInstances.class;
        }
    };


    public boolean isWalletBank() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String getPercentUsage();


    public String getTotalWithUnit();


    public String getUsageWithUnit();


    public String getUsedBalancePercentage();


    public String getBankType();


    public String getActualUserBalanceWithUnit();


    public boolean getIsCreditLimitUsed();


    public String getCreditLimitString();


    public String getValidityDateStringified();


    public String getCreditLimitUsed();


    /**
     * Returns the credit line validity for a subscriber.
     */
    public String getCreditLineValidity();


    /**
     * Returns the bank instance state of a subscriber.
     *
     * @return subscriber state
     */
    public com.alepo.se.crm.subscriber.enums.BankInstanceState getState();
}