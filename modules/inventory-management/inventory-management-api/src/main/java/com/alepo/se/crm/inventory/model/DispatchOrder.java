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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the DispatchOrder service. Represents a row in the
 * &quot;DispatchOrder&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.inventory.model.impl.DispatchOrderImpl")
@ProviderType
public interface DispatchOrder extends DispatchOrderModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.inventory.model.impl.DispatchOrderImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<DispatchOrder, Long> DISPATCH_ORDER_INDEX_ACCESSOR = new Accessor<DispatchOrder, Long>()
    {

        @Override
        public Long get(DispatchOrder dispatchOrder)
        {
            return dispatchOrder.getDispatchOrderIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<DispatchOrder> getTypeClass()
        {
            return DispatchOrder.class;
        }
    };


    /**
     * Fetches a list of DispatchOrderDetail objects associated with the current dispatch
     * order. Each DispatchOrderDetail contains information about a specific part of the
     * dispatch, such as item details, quantities, and shipment information.
     *
     * @return A list of DispatchOrderDetail objects representing the details of the
     *         dispatch order. @AIGeneratedComment.
     */
    public java.util.List<DispatchOrderDetail> getDispatchOrderDetail();


    /**
     * Retrieves the name of the user or system process that has processed the order. This
     * method is useful for audit trails and tracking order processing.
     *
     * @return The name of the user or system process that processed the
     *         order. @AIGeneratedComment.
     */
    public String getOrderProcessedBy();
}