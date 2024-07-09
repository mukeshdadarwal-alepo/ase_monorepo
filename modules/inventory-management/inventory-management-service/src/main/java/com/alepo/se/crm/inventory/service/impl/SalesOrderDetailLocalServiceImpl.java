package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.SalesOrderDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The SalesOrderDetailLocalServiceImpl class provides a concrete implementation of the
 * SalesOrderDetailLocalService interface. This service implementation is used to interact
 * with the database and manage sales order detail records. It offers methods to retrieve,
 * update, and process sales order details.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.SalesOrderDetail", service = AopService.class)
public class SalesOrderDetailLocalServiceImpl extends SalesOrderDetailLocalServiceBaseImpl
{

    /**
     * Obtains a list of undispached SalesOrderDetail entities for a specific affiliate
     * and system user. This method is crucial for identifying orders that have been
     * placed but not yet sent out for delivery. It helps in managing the dispatch process
     * by providing the necessary order details to the system user. An empty list is
     * returned if there are no undispached order details for the given parameters.
     * 
     * @param affiliateIndex The index of the affiliate.
     * @param systemUserIndex The index of the system user responsible for dispatching
     *            orders.
     * @return A list of undispached SalesOrderDetail entities, or an empty list if none
     *         are found.
     *
     * @AIGeneratedComment.
     */
    public List<SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex, Long systemUserIndex)
    {
        try
        {
            SalesOrder salesOrder = SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(affiliateIndex, systemUserIndex);
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrder.getSalesOrderIndex());
        }
        catch (NoSuchSalesOrderException | SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    /**
     * Fetches a list of SalesOrderDetail entities for a given sales order index. This
     * method is used to retrieve all detail records associated with a specific sales
     * order. An empty list is returned if there are no details for the given sales order
     * index.
     * 
     * @param salesOrderIndex The index of the sales order to retrieve details for.
     * @return A list of SalesOrderDetail entities, or an empty list if no details are
     *         found.
     *
     * @AIGeneratedComment.
     */
    public List<SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrderIndex);
        }
        catch (SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    /**
     * Retrieves a SalesOrderDetail entity based on a given sales order index and a serial
     * number. This method is typically used to fetch a specific sales order detail record
     * to process or view more information. If the sales order detail with the specified
     * index and serial number does not exist, null is returned.
     * 
     * @param salesOrderIndex The index of the sales order.
     * @param serialNumber The serial number associated with the sales order detail.
     * @return The SalesOrderDetail entity or null if not found.
     *
     * @AIGeneratedComment.
     */
    public SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex, String serialNumber)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber);
        }
        catch (SystemException | NoSuchSalesOrderDetailException e)
        {
            return null;
        }
    }
}