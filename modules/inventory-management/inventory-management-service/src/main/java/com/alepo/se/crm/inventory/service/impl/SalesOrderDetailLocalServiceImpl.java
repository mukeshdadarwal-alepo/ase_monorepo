package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderDetailException;
import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.SalesOrderDetailLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the concrete implementation of local service methods for managing sales order
 * details. This class extends SalesOrderDetailLocalServiceBaseImpl to provide custom
 * business logic for accessing and manipulating sales order detail records.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.SalesOrderDetail", service = AopService.class)
public class SalesOrderDetailLocalServiceImpl extends SalesOrderDetailLocalServiceBaseImpl
{

    @Override
    public SalesOrderDetail addSalesOrderDetail(SalesOrderDetail salesOrderDetail)
    {
        salesOrderDetail.setDeviceType(
                Optional.ofNullable(salesOrderDetail.getDeviceType()).filter(deviceType -> !deviceType.isBlank()).orElse(StringPool.SPACE));
        return super.addSalesOrderDetail(salesOrderDetail);
    }


    /**
     * Retrieves a list of undispached SalesOrderDetail instances for a given affiliate
     * and system user. This method is useful for identifying orders that have been placed
     * but not yet sent out for delivery, allowing for further processing or follow-up.
     *
     * @param affiliateIndex The index of the affiliate under which the orders were
     *            placed.
     * @param systemUserIndex The index of the system user responsible for the orders.
     * @return A list of undispached SalesOrderDetail records for the specified affiliate
     *         and system user indices.
     *
     * @AIGeneratedComment.
     */
    public List<SalesOrderDetail> getUnDispatchedOrderDetailForSystemUser(Long affiliateIndex, Long systemUserIndex)
    {
        try
        {
            SalesOrder salesOrder = SalesOrderLocalServiceUtil.getUnDispatchedOrderByAffiliateAndSystemUser(affiliateIndex, systemUserIndex);
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrder.getSalesOrderIndex(), CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchSalesOrderException | SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    /**
     * Retrieves a list of SalesOrderDetail instances associated with a specific sales
     * order index. This method is used to obtain all details for a given sales order,
     * such as the items purchased, quantities, and prices.
     *
     * @param salesOrderIndex The index of the sales order for which details are to be
     *            retrieved.
     * @return A list of SalesOrderDetail records for the specified sales order index. If
     *         no details are found, an empty list is returned.
     *
     * @AIGeneratedComment.
     */
    public List<SalesOrderDetail> getSalesOrderDetailBySalesOrderIndex(Long salesOrderIndex)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndex(salesOrderIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return new ArrayList<SalesOrderDetail>();
        }
    }


    /**
     * Retrieves a specific SalesOrderDetail instance by matching both the sales order
     * index and the serial number. This method is typically used to fetch a single sales
     * order detail record when both the order index and the unique serial number of the
     * item are known.
     *
     * @param salesOrderIndex The index of the sales order.
     * @param serialNumber The serial number of the item within the sales order.
     * @return The SalesOrderDetail that matches the given sales order index and serial
     *         number, or null if no match is found.
     *
     * @AIGeneratedComment.
     */
    public SalesOrderDetail getSalesOrderDetailBySalesOrderIndexAndSerialNumber(Long salesOrderIndex, String serialNumber)
    {
        try
        {
            return salesOrderDetailPersistence.findBySalesOrderIndexAndSerialNumber(salesOrderIndex, serialNumber, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException | NoSuchSalesOrderDetailException e)
        {
            return null;
        }
    }
}