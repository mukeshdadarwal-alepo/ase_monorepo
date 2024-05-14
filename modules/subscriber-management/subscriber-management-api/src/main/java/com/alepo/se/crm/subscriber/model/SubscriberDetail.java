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
 * The extended model interface for the SubscriberDetail service. Represents a row in the
 * &quot;userdetails&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl")
@ProviderType
public interface SubscriberDetail extends PersistedModel, SubscriberDetailModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<SubscriberDetail, Long> USER_INDEX_ACCESSOR = new Accessor<SubscriberDetail, Long>()
    {

        @Override
        public Long get(SubscriberDetail subscriberDetail)
        {
            return subscriberDetail.getUserIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SubscriberDetail> getTypeClass()
        {
            return SubscriberDetail.class;
        }
    };


    public String getAffiliateName();


    public void setAffiliateName(String affiliateName);


    public String getParentUserID();


    public void setParentUserID(String parentUserID);


    public String getUserCategoryName() throws com.liferay.portal.kernel.exception.SystemException;


    public String getUserGenderName() throws com.liferay.portal.kernel.exception.SystemException;


    public boolean isAffiliateSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String getUserAccountType();


    public String getCreateDateString();


    public String getCountryName();


    public String getRegionName();


    public String getShippingCountryName();


    public String getShippingRegionName();


    public String getDateOfBirthString();


    public boolean getIsBirthDay();


    public String getParentMbrSubscriberId();


    public String toString();
}