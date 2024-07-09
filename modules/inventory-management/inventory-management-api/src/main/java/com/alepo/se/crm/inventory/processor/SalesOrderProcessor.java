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


/**
 * The SalesOrderProcessor class is responsible for processing all sales order related
 * requests. It extends the RequestProcessorAbstract class and provides specific
 * implementations for handling sales orders, such as adding orders to the cart, creating
 * order details, and processing requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SalesOrderProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SalesOrderProcessor which initializes the processor for handling
     * sales orders. It may throw an AlepoCustomException if the initialization fails due
     * to system configuration or other startup issues.
     *
     * @throws AlepoCustomException If initialization of the processor fails.
     *
     * @AIGeneratedComment.
     */
    public SalesOrderProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext. This method
     * acts as a central point for handling sales order requests and orchestrates various
     * steps such as adding orders to cart, creating order details, and finalizing the
     * sales order.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return addOrderToCart(ctx);
    }


    /**
     * Adds an order to the shopping cart based on the provided context. This method
     * handles the logic for taking an order from the initial state and adding it to the
     * cart, preparing it for checkout. It returns a DelegateResponse indicating the
     * success or failure of the operation.
     *
     * @param ctx The delegate context containing the order to be added to the cart.
     * @return A DelegateResponse object with the outcome of the add to cart operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds all sales order details to a given order based on the current context. This
     * method is responsible for iterating through items in the context and invoking the
     * creation of individual sales order details. It may throw an AlepoCustomException if
     * there is an issue with the context or order processing.
     *
     * @param ctx The delegate context containing the necessary information to process the
     *            order.
     * @param orderIndex The index of the sales order to which details are being added.
     * @throws AlepoCustomException If there is an error during the addition of sales
     *             order details.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Creates a detailed sales order entry for a specific item. This method populates the
     * sales order with information such as the serial number, inventory type, order
     * index, cost, quantity, and device type. This is typically called when an item is
     * being added to the sales order and all relevant details need to be recorded for
     * inventory and billing purposes.
     *
     * @param serialNumber The unique identifier for the item.
     * @param inventoryTypeIndex The index representing the type of inventory.
     * @param orderIndex The index of the sales order to which the item is being added.
     * @param cost The cost of the item.
     * @param quantity The quantity of the item being ordered.
     * @param deviceType The type of device if applicable.
     *
     * @AIGeneratedComment.
     */
    private void createSalesOrderDetail(String serialNumber, long inventoryTypeIndex, long orderIndex, double cost, long quantity, String deviceType)
            throws PortalException, SystemException, AlepoCustomException
    {
        SalesOrderDetail salesOrderDetail = null;
        double inventoryCost = cost;
        String serialNumberValue = serialNumber;
        if (StringUtils.isEmpty(serialNumberValue))
        {
            String affiliateName = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
            logger_.info("affiliateName" + affiliateName);
            InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getRandomAvailableInventory((int) inventoryTypeIndex,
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