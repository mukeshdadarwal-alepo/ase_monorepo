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
 * The extended model interface for the SubscriberRewardPoint service. Represents a row in
 * the &quot;subscriberRewardPoints&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointImpl")
@ProviderType
public interface SubscriberRewardPoint extends PersistedModel, SubscriberRewardPointModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface.
     */
    public static final Accessor<SubscriberRewardPoint, Long> REWARD_POINT_INDEX_ACCESSOR = new Accessor<SubscriberRewardPoint, Long>()
    {

        @Override
        public Long get(SubscriberRewardPoint subscriberRewardPoint)
        {
            return subscriberRewardPoint.getRewardPointIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SubscriberRewardPoint> getTypeClass()
        {
            return SubscriberRewardPoint.class;
        }
    };


    /**
     * Retrieves the expiry date of the reward points as a formatted string. This method
     * formats the expiry date according to a predefined date format and returns it as a
     * string for display or logging purposes.
     *
     * @return A string representing the formatted expiry date of the reward
     *         points. @AIGeneratedComment.
     */
    public String getExpiryDateString();
}