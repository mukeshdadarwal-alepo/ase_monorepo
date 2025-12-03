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
package com.alepo.se.crm.pg.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the PaymentGatewayParameters service. Represents a row
 * in the &quot;PaymentGatewayParameters&quot; database table, with each column mapped to
 * a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see PaymentGatewayParametersModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersImpl")
@ProviderType
public interface PaymentGatewayParameters extends PaymentGatewayParametersModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<PaymentGatewayParameters, Long> PARAMETER_INDEX_ACCESSOR = new Accessor<PaymentGatewayParameters, Long>()
    {

        @Override
        public Long get(PaymentGatewayParameters paymentGatewayParameters)
        {
            return paymentGatewayParameters.getParameterIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<PaymentGatewayParameters> getTypeClass()
        {
            return PaymentGatewayParameters.class;
        }
    };
}