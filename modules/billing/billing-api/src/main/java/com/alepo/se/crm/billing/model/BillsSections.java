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
 * The extended model interface for the BillsSections service. Represents a row in the
 * &quot;billssections&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see BillsSectionsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.billing.model.impl.BillsSectionsImpl")
@ProviderType
public interface BillsSections extends BillsSectionsModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.billing.model.impl.BillsSectionsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<BillsSections, Long> BILL_SECTION_INDEX_ACCESSOR = new Accessor<BillsSections, Long>()
    {

        @Override
        public Long get(BillsSections billsSections)
        {
            return billsSections.getBillSectionIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<BillsSections> getTypeClass()
        {
            return BillsSections.class;
        }
    };
    public static final Accessor<BillsSections, Integer> BILL_INDEX_ACCESSOR = new Accessor<BillsSections, Integer>()
    {

        @Override
        public Integer get(BillsSections billsSections)
        {
            return billsSections.getBillIndex();
        }


        @Override
        public Class<Integer> getAttributeClass()
        {
            return Integer.class;
        }


        @Override
        public Class<BillsSections> getTypeClass()
        {
            return BillsSections.class;
        }
    };
}