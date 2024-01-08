package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BillsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class GetInvoiceTotalProcessor extends RequestProcessor
{

    public GetInvoiceTotalProcessor() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("userIndex")));
            double paymentAmount = 0;
            List<Bills> billsList = BillsLocalServiceUtil.fetchBillsBySubscriberIndex((int) subscriberIndex);
            Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            if (!billsList.isEmpty() && billsList.get(0) != null && subscriberObj.getAccountStatus() == 7)
            {
                Bills bill = billsList.get(0);
                paymentAmount = bill.getTotal();
                ctx.setValue("paymentAmount", paymentAmount);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.debug("error in fetch invoice amount :" + e.getMessage());
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException e)
        {
            logger_.debug("error in fetch invoice amount :" + e.getMessage());
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
