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
package com.alepo.se.crm.tt.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the TroubleTickets service. Represents a row in the
 * &quot;troubletickets&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.tt.model.impl.TroubleTicketsImpl")
@ProviderType
public interface TroubleTickets extends PersistedModel, TroubleTicketsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.tt.model.impl.TroubleTicketsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<TroubleTickets, Long> TROUBLE_TICKET_INDEX_ACCESSOR = new Accessor<TroubleTickets, Long>()
    {

        @Override
        public Long get(TroubleTickets troubleTickets)
        {
            return troubleTickets.getTroubleTicketIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<TroubleTickets> getTypeClass()
        {
            return TroubleTickets.class;
        }
    };


    /**
     * Updates the previous status of the trouble ticket with the provided value.
     *
     * @param oldStatus The integer value representing the previous status to
     *            set. @AIGeneratedComment.
     */
    public void setOldStatus(int oldStatus);


    /**
     * Retrieves the numerical representation of the previous status of the trouble
     * ticket.
     *
     * @return The integer value representing the old status of the trouble
     *         ticket. @AIGeneratedComment.
     */
    public int getOldStatus();


    /**
     * Retrieves the name of the department associated with the trouble ticket.
     *
     * @return The department name string linked to the trouble
     *         ticket. @AIGeneratedComment.
     */
    public String getDepartmentName();


    /**
     * Retrieves the priority level of the trouble ticket.
     *
     * @return The priority string indicating the urgency of the trouble
     *         ticket. @AIGeneratedComment.
     */
    public String getTicketPriority();


    /**
     * Retrieves the current status of the trouble ticket.
     *
     * @return The current status string of the trouble ticket. @AIGeneratedComment.
     */
    public String getTicketStatus();


    /**
     * Retrieves the previous status of the trouble ticket.
     *
     * @return The old status string of the trouble ticket before the last
     *         update. @AIGeneratedComment.
     */
    public String getTicketOldStatus();


    /**
     * Retrieves the category of the trouble ticket.
     *
     * @return The category string of the current trouble ticket
     *         instance. @AIGeneratedComment.
     */
    public String getCategory();


    /**
     * Retrieves the subcategory of the trouble ticket.
     *
     * @return The subcategory string of the current trouble ticket
     *         instance. @AIGeneratedComment.
     */
    public String getSubCategory();
}