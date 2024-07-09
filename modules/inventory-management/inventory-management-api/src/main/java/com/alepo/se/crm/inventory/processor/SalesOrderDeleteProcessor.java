package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesOrderLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the deletion of sales orders by extending the RequestProcessorAbstract class.
 * The SalesOrderDeleteProcessor class is responsible for managing the deletion process of
 * sales orders, including validation, authorization, and communication with other system
 * components.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SalesOrderDeleteProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SalesOrderDeleteProcessor. Initializes the processor to handle
     * deletion of sales orders. It sets up any necessary state or dependencies required
     * to process deletions. If there is an issue during initialization, an
     * AlepoCustomException is thrown.
     *
     * @throws AlepoCustomException If initialization fails due to configuration or system
     *             state issues.
     *
     * @AIGeneratedComment.
     */
    public SalesOrderDeleteProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to delete a sales order. It orchestrates the
     * workflow by calling deleteItemFromCart and handling any exceptions that may occur
     * during the process. This method serves as an entry point for the delete operation
     * within the sales order lifecycle.
     *
     * @param ctx The delegate context which encapsulates the request details and state.
     * @return A DelegateResponse object representing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return deleteItemFromCart(ctx);
    }


    /**
     * Executes the business logic to remove an item from the shopping cart within the
     * current delegate context. This method is typically called as part of a larger
     * transaction where a sales order is being processed. It ensures that the item is
     * removed and the cart is updated accordingly.
     *
     * @param ctx The delegate context which provides the necessary information about the
     *            current transaction.
     * @return A DelegateResponse object containing the result of the deletion operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse deleteItemFromCart(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        Long salesOrderIndex = GetterUtil.getLong(ctx.getValue("salesOrderIndex").toString());
        boolean deleteOrder = GetterUtil.getBoolean(ctx.getValue("deleteOrder").toString());
        // Delete orderdetails
        if (deleteOrder)
        {
            try
            {
                SalesOrderLocalServiceUtil.deleteSalesOrder(salesOrderIndex);
                List<SalesOrderDetail> salesOrderDetailList = SalesOrderDetailLocalServiceUtil.getSalesOrderDetailBySalesOrderIndex(salesOrderIndex);
                for (SalesOrderDetail salesOrderDetail : salesOrderDetailList)
                {
                    SalesOrderDetailLocalServiceUtil.deleteSalesOrderDetail(salesOrderDetail.getSalesOrderDetailIndex());
                }
            }
            catch (PortalException | SystemException e)
            {
                delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_DELETE_CART, e.getMessage());
            }
        }
        else
        {
            try
            {
                Long salesOrderDetailIndex = GetterUtil.getLong(ctx.getValue("salesOrderDetailIndex").toString());
                SalesOrderDetailLocalServiceUtil.deleteSalesOrderDetail(salesOrderDetailIndex);
            }
            catch (SystemException | PortalException e)
            {
                delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_DELETE_ITEM_FROM_CART, e.getMessage());
            }
        }
        // Delete order
        return delegateResponse;
    }
}