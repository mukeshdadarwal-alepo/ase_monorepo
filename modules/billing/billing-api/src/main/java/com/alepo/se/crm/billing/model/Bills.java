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
 * The extended model interface for the Bills service. Represents a row in the
 * &quot;bills&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see BillsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.billing.model.impl.BillsImpl")
@ProviderType
public interface Bills extends BillsModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.billing.model.impl.BillsImpl</code> and rerun ServiceBuilder
     * to automatically copy the method declarations to this interface.
     */
    public static final Accessor<Bills, Long> BILL_INDEX_ACCESSOR = new Accessor<Bills, Long>()
    {

        @Override
        public Long get(Bills bills)
        {
            return bills.getBillIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Bills> getTypeClass()
        {
            return Bills.class;
        }
    };


    /**
     * Retrieves a string representation of the bill's creation date. The format for the
     * date string is determined by the system's locale-specific date format settings.
     *
     * @return A formatted string representing the creation date of the
     *         bill. @AIGeneratedComment.
     */
    public String getCreateDateString();


    /**
     * Retrieves a string representation of the total bill amount. The total amount is
     * formatted according to the currency format specified in the system's constants map.
     *
     * @return A formatted string representing the total bill amount. @AIGeneratedComment.
     */
    public String getTotalString();
}