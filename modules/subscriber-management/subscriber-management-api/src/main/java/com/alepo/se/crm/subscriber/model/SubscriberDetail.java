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


    /**
     * Retrieves the affiliate name of the current subscriber. This method gets the name
     * of the affiliate associated with the subscriber, if any.
     *
     * @return The affiliate name as a string, or null if no affiliate name is
     *         set. @AIGeneratedComment.
     */
    public String getAffiliateName();


    /**
     * Assigns the affiliate name to the current subscriber. This method updates the
     * subscriber's record with the provided affiliate name.
     *
     * @param affiliateName The name of the affiliate to be set for this
     *            subscriber. @AIGeneratedComment.
     */
    public void setAffiliateName(String affiliateName);


    /**
     * Retrieves the parent user ID associated with the current user. This method returns
     * the ID of the parent user if such a relationship has been established.
     *
     * @return The parent user's ID as a string, or null if no parent user is
     *         set. @AIGeneratedComment.
     */
    public String getParentUserID();


    /**
     * Sets the parent user ID for the current user. This method updates the user's record
     * with the ID of the parent user, establishing a hierarchical relationship.
     *
     * @param parentUserID The string representing the parent user's
     *            ID. @AIGeneratedComment.
     */
    public void setParentUserID(String parentUserID);


    /**
     * Fetches the category name of the user. This method accesses the user's profile data
     * to obtain the category name to which the user belongs.
     *
     * @return A string representing the user's category name.
     * @throws SystemException if a system-level error occurs while retrieving the
     *             category information. @AIGeneratedComment.
     */
    public String getUserCategoryName() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the gender name of the user. This method fetches the gender information
     * from the user's profile and translates it into a human-readable format.
     *
     * @return A string representing the user's gender name.
     * @throws SystemException if a system-level error occurs while retrieving the gender
     *             information. @AIGeneratedComment.
     */
    public String getUserGenderName() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if the current subscriber is an affiliate subscriber. This method checks
     * specific attributes or states within the system to ascertain affiliate status.
     *
     * @return true if the subscriber is an affiliate, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isAffiliateSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines the type of user account. This method is essential for distinguishing
     * between different levels of access or services provided to the user.
     *
     * @return The type of user account, typically a string representing the category or
     *         level of service. @AIGeneratedComment.
     */
    public String getUserAccountType();


    /**
     * Provides the creation date of the user's account as a string. This method is useful
     * for record-keeping and tracking the age of the account.
     *
     * @return The account creation date as a string, or an empty string if the creation
     *         date is not set. @AIGeneratedComment.
     */
    public String getCreateDateString();


    /**
     * Acquires the name of the user's home country. This information can be used for a
     * variety of purposes, such as localization, taxation, and shipping.
     *
     * @return The name of the user's home country, or an empty string if the country name
     *         is not recorded. @AIGeneratedComment.
     */
    public String getCountryName();


    /**
     * Gets the name of the user's home region. This method is often used for demographic
     * analysis or regional customization of services.
     *
     * @return The name of the user's home region, or an empty string if the region name
     *         is not available. @AIGeneratedComment.
     */
    public String getRegionName();


    /**
     * Retrieves the name of the country to which items are shipped for the user. This
     * information is important for international commerce and shipping calculations.
     *
     * @return The name of the shipping country, or an empty string if the country is not
     *         specified. @AIGeneratedComment.
     */
    public String getShippingCountryName();


    /**
     * Obtains the name of the shipping region for the user. This information is crucial
     * for determining shipping logistics and costs associated with the user's location.
     *
     * @return The name of the shipping region, or an empty string if the region is not
     *         defined. @AIGeneratedComment.
     */
    public String getShippingRegionName();


    /**
     * Retrieves the date of birth of the user as a formatted string. This method may be
     * used when the date needs to be displayed or processed in a specific string format.
     *
     * @return The date of birth as a formatted string, or null if the date of birth is
     *         not set. @AIGeneratedComment.
     */
    public String getDateOfBirthString();


    /**
     * Checks if the current date is the birthday of the user associated with this object.
     * This method can be used to trigger birthday specific promotions or messages.
     *
     * @return true if today is the user's birthday; false otherwise. @AIGeneratedComment.
     */
    public boolean getIsBirthDay();


    /**
     * Retrieves the identifier of the parent member subscriber associated with this
     * object. This identifier is used to link members in a hierarchy or subscription
     * model.
     *
     * @return The parent member subscriber identifier, or null if not
     *         applicable. @AIGeneratedComment.
     */
    public String getParentMbrSubscriberId();


    /**
     * Returns a string representation of the object which includes all the relevant
     * fields of the class. This method is typically used for logging and debugging
     * purposes, providing a comprehensive overview of the object's data.
     *
     * @return A string representation of the object. @AIGeneratedComment.
     */
    public String toString();
}