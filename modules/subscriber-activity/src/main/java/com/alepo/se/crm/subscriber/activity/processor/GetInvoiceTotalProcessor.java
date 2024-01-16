package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;


@Component(service = RequestProcessorAbstract.class)
public class GetInvoiceTotalProcessor extends RequestProcessorAbstract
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
