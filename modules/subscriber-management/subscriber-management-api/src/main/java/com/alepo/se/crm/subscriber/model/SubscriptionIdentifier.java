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
 * The extended model interface for the SubscriptionIdentifier service. Represents a row
 * in the &quot;subscriptionIdentifier&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierImpl")
@ProviderType
public interface SubscriptionIdentifier extends PersistedModel, SubscriptionIdentifierModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface.
     */
    public static final Accessor<SubscriptionIdentifier, Long> SUBSCRIPTION_IDENTIFIER_INDEX_ACCESSOR = new Accessor<SubscriptionIdentifier, Long>()
    {

        @Override
        public Long get(SubscriptionIdentifier subscriptionIdentifier)
        {
            return subscriptionIdentifier.getSubscriptionIdentifierIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SubscriptionIdentifier> getTypeClass()
        {
            return SubscriptionIdentifier.class;
        }
    };


    /**
     * Determines if an external activation process is required for the subscription. This
     * method checks the subscription's current state and related business rules to decide
     * whether external systems need to be notified about the activation.
     *
     * @return true if external activation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public boolean isExternalActivationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if an external cancellation process is required for the subscription.
     * This method checks the subscription's current state and related business rules to
     * decide whether external systems need to be notified about the cancellation.
     *
     * @return true if external cancellation is required, false otherwise.
     * @throws PortalException if there is an issue with the portal's current state or
     *             configurations.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    public boolean isExternalCancellationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}