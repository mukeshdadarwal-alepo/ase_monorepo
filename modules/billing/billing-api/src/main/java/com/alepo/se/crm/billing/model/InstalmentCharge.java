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
 * The extended model interface for the InstalmentCharge service. Represents a row in the
 * &quot;instalmentcharge&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentChargeModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.billing.model.impl.InstalmentChargeImpl")
@ProviderType
public interface InstalmentCharge extends InstalmentChargeModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.billing.model.impl.InstalmentChargeImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<InstalmentCharge, Long> INSTALMENT_CHARGE_INDEX_ACCESSOR = new Accessor<InstalmentCharge, Long>()
    {

        @Override
        public Long get(InstalmentCharge instalmentCharge)
        {
            return instalmentCharge.getInstalmentChargeIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<InstalmentCharge> getTypeClass()
        {
            return InstalmentCharge.class;
        }
    };
}