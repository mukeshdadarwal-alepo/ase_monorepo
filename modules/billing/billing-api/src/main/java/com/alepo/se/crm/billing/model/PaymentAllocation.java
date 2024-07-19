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
 * The extended model interface for the PaymentAllocation service. Represents a row in the
 * &quot;paymentallocation&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentAllocationModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.billing.model.impl.PaymentAllocationImpl")
@ProviderType
public interface PaymentAllocation extends PaymentAllocationModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.billing.model.impl.PaymentAllocationImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<PaymentAllocation, Long> PAYMENT_ALLOCATION_INDEX_ACCESSOR = new Accessor<PaymentAllocation, Long>()
    {

        @Override
        public Long get(PaymentAllocation paymentAllocation)
        {
            return paymentAllocation.getPaymentAllocationIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<PaymentAllocation> getTypeClass()
        {
            return PaymentAllocation.class;
        }
    };
}