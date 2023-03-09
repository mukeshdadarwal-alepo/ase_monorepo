/*
 * Alepo Copyright
 */
package com.alepo.product.ase.paymentgateway.processors;

import java.util.Map;
import java.util.Map.Entry;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.model.WebPaymentLogs;
import com.alepo.product.ase.paymentgateway.util.PaymentGatewayUtil;
import com.alepo.utils.UIHelper;


public class CreatePaymentLogProcessor extends RequestProcessor
{

    public CreatePaymentLogProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        // create payment log...
        try
        {
            Map<String, String> processedKeyParams = PaymentGatewayUtil.getInstance().decryptMap(ctx.getKeyparamMap());
            WebPaymentLogs paymentLog = PaymentGatewayUtil.getInstance().createPaymentLog(processedKeyParams);
            ctx.setValue("operationComment", paymentLog.getPostAmountMessage());
            logger_.debug("Adding operation comment to log operations history:: "  + paymentLog.getPostAmountMessage());
            Map<String, Object> logData = UIHelper.getObjectPropertiesAsMap(paymentLog);
            for (Entry<String, Object> entry : logData.entrySet())
            {
                response.setValue(entry.getKey(), entry.getValue());
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.debug(ex);
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (Exception ex)
        {
            logger_.debug(ex);
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }
}
