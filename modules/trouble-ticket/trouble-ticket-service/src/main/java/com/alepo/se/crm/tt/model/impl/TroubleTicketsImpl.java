package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.tt.service.TroubleTicketCategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;


/**
 * Implementation of the TroubleTickets class that extends TroubleTicketsBaseImpl. This
 * class provides specific functionalities to manage trouble tickets, including operations
 * like retrieving and updating ticket details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class TroubleTicketsImpl extends TroubleTicketsBaseImpl
{

    private int oldStatus;


    /**
     * Constructor for creating an instance of TroubleTicketsImpl. Initializes a new
     * trouble ticket with default values.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketsImpl()
    {
    }


    /**
     * Updates the previous status of the trouble ticket with the provided value.
     *
     * @param oldStatus The integer value representing the previous status to set.
     *
     * @AIGeneratedComment.
     */
    public void setOldStatus(int oldStatus)
    {
        this.oldStatus = oldStatus;
    }


    /**
     * Retrieves the numerical representation of the previous status of the trouble
     * ticket.
     *
     * @return The integer value representing the old status of the trouble ticket.
     *
     * @AIGeneratedComment.
     */
    public int getOldStatus()
    {
        return oldStatus;
    }


    /**
     * Retrieves the name of the department associated with the trouble ticket.
     *
     * @return The department name string linked to the trouble ticket.
     *
     * @AIGeneratedComment.
     */
    public String getDepartmentName()
    {
        try
        {
            return UserGroupLocalServiceUtil.getUserGroup(getUserGroupIndex()).getName();
        }
        catch (Exception e)
        {
            return "";
        }
    }


    /**
     * Retrieves the priority level of the trouble ticket.
     *
     * @return The priority string indicating the urgency of the trouble ticket.
     *
     * @AIGeneratedComment.
     */
    public String getTicketPriority()
    {
        return ConfUtil.getInstance().getKeyValue("[TTpriority]", String.valueOf(getPriority()), "");
    }


    /**
     * Retrieves the current status of the trouble ticket.
     *
     * @return The current status string of the trouble ticket.
     *
     * @AIGeneratedComment.
     */
    public String getTicketStatus()
    {
        return ConfUtil.getInstance().getKeyValue("[TTStatus]", String.valueOf(getStatus()), "");
    }


    /**
     * Retrieves the previous status of the trouble ticket.
     *
     * @return The old status string of the trouble ticket before the last update.
     *
     * @AIGeneratedComment.
     */
    public String getTicketOldStatus()
    {
        return ConfUtil.getInstance().getKeyValue("[TTStatus]", String.valueOf(getOldStatus()), "");
    }


    /**
     * Retrieves the category of the trouble ticket.
     *
     * @return The category string of the current trouble ticket instance.
     *
     * @AIGeneratedComment.
     */
    public String getCategory()
    {
        try
        {
            return TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategory(getTtCategoryIndex()).getTtCategoryName();
        }
        catch (Exception e)
        {
            return "";
        }
    }


    /**
     * Retrieves the subcategory of the trouble ticket.
     *
     * @return The subcategory string of the current trouble ticket instance.
     *
     * @AIGeneratedComment.
     */
    public String getSubCategory()
    {
        try
        {
            return TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(getTtSubCategoryIndex()).getTtSubcategoryName();
        }
        catch (Exception e)
        {
            return "";
        }
    }
}