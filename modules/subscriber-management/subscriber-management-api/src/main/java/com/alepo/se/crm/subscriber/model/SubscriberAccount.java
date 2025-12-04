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
 * The extended model interface for the SubscriberAccount service. Represents a row in the
 * &quot;blogs&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccountModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl")
@ProviderType
public interface SubscriberAccount extends PersistedModel, SubscriberAccountModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<SubscriberAccount, Long> ACCOUNT_INDEX_ACCESSOR = new Accessor<SubscriberAccount, Long>()
    {

        @Override
        public Long get(SubscriberAccount subscriberAccount)
        {
            return subscriberAccount.getAccountIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SubscriberAccount> getTypeClass()
        {
            return SubscriberAccount.class;
        }
    };


    public void setAccountHoldersName(String accountHoldersName_);


    public String getAccountHoldersName();


    public void setAccountNumber(String accountNumber_);


    public String getAccountNumber();


    public void setBankName(String bankName_);


    public String getBankName();


    public void setBranchCode(String branchCode_);


    public String getBranchCode();


    public void setBranchAddress(String branchAddress_);


    public String getBranchAddress();


    public void setAccountType(String accountType_);


    public String getAccountType();


    public void setCustomField7(String customField7_);


    public String getCustomField7();


    public void setCustomField8(String customField8_);


    public String getCustomField8();


    public void setCustomField9(String customField9_);


    public String getCustomField9();


    public void setCustomField10(String customField10_);


    public String getCustomField10();
}