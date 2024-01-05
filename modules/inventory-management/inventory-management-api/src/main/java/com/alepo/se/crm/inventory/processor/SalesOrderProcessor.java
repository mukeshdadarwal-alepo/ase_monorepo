package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


import org.osgi.service.component.annotations.Component;

@Component(service = RequestProcessorAbstract.class)
public class SalesOrderProcessor extends RequestProcessorAbstract
{

    public SalesOrderProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return addOrderToCart(ctx);
    }


    private DelegateResponse addOrderToCart(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        Long orderIndex = GetterUtil.getLong(ctx.getValue("orderIndex").toString());
        //
        SalesOrder salesOrder = null;
        try
        {
            // Managing sales order
            if (orderIndex == 0)
            {
                salesOrder = SalesOrderLocalServiceUtil.createSalesOrder(CounterLocalServiceUtil.increment(SalesOrder.class.getName()));
                salesOrder.setAffiliateIndex(LiferayExtensionHelper.getLoggedInAffiliateIndex());
                salesOrder.setSystemUserIndex(LiferayExtensionHelper.getLoggedInUserId());
                salesOrder.setSalesOrderDate(ContextHelperUtil.getContextDate());
                SalesOrderLocalServiceUtil.addSalesOrder(salesOrder);
                orderIndex = salesOrder.getSalesOrderIndex();
            }
            /*
             * else { salesOrder = SalesOrderLocalServiceUtil.getSalesOrder(orderIndex); }
             */
            // Managing sales order details
            addSalesOrderDetails(ctx, orderIndex);
            delegateResponse.setValue("orderIndex", orderIndex);
            // delegateResponse.setValue("orderDetailIndex",
            // salesOrderDetails.getSalesOrderDetailIndex());
        }
        catch (SystemException e)
        {
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_ADD_ITEM_TO_CART, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            delegateResponse.setStatusKey(operation, e.getErrorKey(), e.getArgs());
        }
        return delegateResponse;
    }


    private void addSalesOrderDetails(DelegateContext ctx, Long orderIndex) throws AlepoCustomException
    {
        Long inventoryTypeIndex = GetterUtil.getLong(ctx.getValue("inventoryTypeIndex").toString());
        Long quantity = GetterUtil.getLong(ctx.getValue("quantity").toString());
        Double cost = GetterUtil.getDouble(ctx.getValue("cost").toString());
        // String name = GetterUtil.getString(ctx.getValue("name").toString());
        String serialNumber = GetterUtil.getString(ctx.getValue("serailNumber").toString());
        String deviceType = GetterUtil.getString(ctx.getValue("deviceType").toString());
        SalesOrderDetail salesOrderDetail = null;
        try
        {
            if (!StringUtils.isEmpty(serialNumber))
            {
                salesOrderDetail = SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndexAndSerialNumber(orderIndex, serialNumber);
                if (salesOrderDetail != null)
                {
                    throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_ITEM_WITH_SERIAL_NUMBER_ALREADY_EXIST, serialNumber);
                }
            }
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeIndex);
            if (inventoryType.getSubcategory() == 5)
            {
                createSalesOrderDetail(serialNumber, inventoryTypeIndex, orderIndex, cost, quantity, deviceType);
            }
            else
            {
                for (long index = 0; index < quantity; index++)
                {
                    createSalesOrderDetail(serialNumber, inventoryTypeIndex, orderIndex, cost, 1, deviceType);
                }
            }
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_ADD_ITEM_TO_CART, e.getMessage());
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_ADD_ITEM_TO_CART, e.getMessage());
        }
    }


    private void createSalesOrderDetail(String serialNumber, Long inventoryTypeIndex, long orderIndex, double cost, long quantity, String deviceType)
            throws PortalException, SystemException, AlepoCustomException
    {
        SalesOrderDetail salesOrderDetail = null;
        double inventoryCost  = cost;
        String serialNumberValue = serialNumber;
        if (StringUtils.isEmpty(serialNumberValue))
        {
            String affiliateName = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
            logger_.info("affiliateName" + affiliateName);
            InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getRandomAvailableInventory(inventoryTypeIndex.intValue(),
                    affiliateName, orderIndex);
            logger_.info("inventoryRepository" + inventoryRepository);
            if (inventoryRepository == null)
            {
                throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE);
            }
            inventoryCost = inventoryRepository.getCost();
            serialNumberValue = inventoryRepository.getSerialNumber();
        }
        salesOrderDetail = SalesOrderDetailLocalServiceUtil
                .createSalesOrderDetail(CounterLocalServiceUtil.increment(SalesOrderDetail.class.getName()));
        salesOrderDetail.setSalesOrderIndex(orderIndex);
        salesOrderDetail.setTaxPercent(InventorySalesHelper.getTaxPercent(inventoryTypeIndex));
        salesOrderDetail.setTaxTypeIndex(InventorySalesHelper.getTaxType(inventoryTypeIndex));
        // InventorySalesHelper.calculateTaxExcusiveTotal();
        salesOrderDetail.setQuantity(quantity);
        double totalExclusiveAmount = InventorySalesHelper.calculateTaxExcusiveTotal(salesOrderDetail.getTaxPercent(), inventoryCost, quantity,
                inventoryTypeIndex);
        salesOrderDetail.setCost(quantity * inventoryCost);
        salesOrderDetail.setDiscountPercent(InventorySalesHelper.getDiscountPercent(inventoryTypeIndex, totalExclusiveAmount));
        salesOrderDetail.setDiscountFlat(InventorySalesHelper.getFlatDiscount(inventoryTypeIndex, totalExclusiveAmount));
        salesOrderDetail.setInventoryTypeIndex(inventoryTypeIndex);
        salesOrderDetail.setDeviceType(deviceType);
        salesOrderDetail.setSerialNumber(serialNumberValue);
        salesOrderDetail.setTaxExclusiveAmount(totalExclusiveAmount);
        SalesOrderDetailLocalServiceUtil.addSalesOrderDetail(salesOrderDetail);
    }
}