package com.alepo.se.crm.inventory.processor;

import org.apache.axis.utils.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.InventoryRepository;
import com.alepo.product.ase.model.InventoryType;
import com.alepo.product.ase.model.SalesOrder;
import com.alepo.product.ase.model.SalesOrderDetail;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.product.ase.service.InventoryTypeLocalServiceUtil;
import com.alepo.product.ase.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.product.ase.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.RequestProcessorAbstract;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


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
