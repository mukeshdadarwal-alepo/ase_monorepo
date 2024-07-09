package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * Implements the functionality specific to a dispatch order within the system. This class
 * extends DispatchOrderBaseImpl, providing concrete implementations for dispatch order
 * management, such as retrieving order details, processing status, and user interactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DispatchOrderImpl extends DispatchOrderBaseImpl
{

    private static final long serialVersionUID = 1L;
    private static final Log logger = LogFactoryUtil.getLog(DispatchOrderImpl.class);


    /**
     * Constructor for DispatchOrderImpl that initializes a new instance of a dispatch
     * order. This constructor is typically used for creating a dispatch order object
     * before setting its properties and persisting it to the database.
     *
     * @AIGeneratedComment.
     */
    public DispatchOrderImpl()
    {
    }


    /**
     * Fetches a list of DispatchOrderDetail objects associated with the current dispatch
     * order. Each DispatchOrderDetail contains information about a specific part of the
     * dispatch, such as item details, quantities, and shipment information.
     *
     * @return A list of DispatchOrderDetail objects representing the details of the
     *         dispatch order.
     *
     * @AIGeneratedComment.
     */
    public List<DispatchOrderDetail> getDispatchOrderDetail()
    {
        List<DispatchOrderDetail> dispatchList = new ArrayList<DispatchOrderDetail>();
        try
        {
            dispatchList = DispatchOrderDetailLocalServiceUtil.getDispatchOrderDetails(this.getDispatchOrderIndex());
        }
        catch (SystemException e)
        {
            logger.warn("DispatchOrderDetail with dispatchOrderIndex = " + this.getDispatchOrderIndex() + " doesn't exist.");
        }
        return dispatchList;
    }


    /**
     * Retrieves the name of the user or system process that has processed the order. This
     * method is useful for audit trails and tracking order processing.
     *
     * @return The name of the user or system process that processed the order.
     *
     * @AIGeneratedComment.
     */
    public String getOrderProcessedBy()
    {
        String screenName = "";
        try
        {
            screenName = UserLocalServiceUtil.getUser(this.getSystemUserIndex()).getScreenName();
        }
        catch (PortalException | SystemException e)
        {
            logger.warn("DispatchOrderDetail with dispatchOrderIndex = " + this.getDispatchOrderIndex() + " doesn't exist.");
        }
        return screenName;
    }
}
