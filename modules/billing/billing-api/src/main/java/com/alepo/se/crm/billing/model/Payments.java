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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the Payments service. Represents a row in the
 * &quot;payments&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.billing.model.impl.PaymentsImpl")
@ProviderType
public interface Payments extends PaymentsModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.billing.model.impl.PaymentsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<Payments, Long> PAYMENT_NUMBER_ACCESSOR = new Accessor<Payments, Long>()
    {

        @Override
        public Long get(Payments payments)
        {
            return payments.getPaymentNumber();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Payments> getTypeClass()
        {
            return Payments.class;
        }
    };


    /**
     * Retrieves the creation date of the payment as a formatted string. The formatting
     * details are encapsulated within the method and depend on the implementation.
     *
     * @return The creation date of the payment in a String format. @AIGeneratedComment.
     */
    public String getCreateDateString();


    /**
     * Retrieves a string representation of the payment amount formatted according to the
     * currency format. The actual number formatting is performed by the DecimalFormat
     * instance 'df' which is initialized with a currency format pattern.
     *
     * @return The formatted amount string. @AIGeneratedComment.
     */
    public String getAmountString();
}