package com.alepo.se.crm.inventory.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.SalesOrderDetail;
import com.alepo.product.ase.service.SalesOrderDetailLocalServiceUtil;
import com.alepo.product.ase.service.SalesOrderLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.RequestProcessorAbstract;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class SalesOrderDeleteProcessor extends RequestProcessorAbstract
{

    public SalesOrderDeleteProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return deleteItemFromCart(ctx);
    }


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
