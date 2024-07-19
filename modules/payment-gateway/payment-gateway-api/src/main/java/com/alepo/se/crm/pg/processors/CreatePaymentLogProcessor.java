/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;

import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class CreatePaymentLogProcessor extends RequestProcessorAbstract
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
            logger_.debug("Adding operation comment to log operations history:: " + paymentLog.getPostAmountMessage());
            Map<String, Object> logData = UIHelper.getObjectPropertiesAsMap(paymentLog);
            for (Entry<String, Object> entry : logData.entrySet())
            {
                response.setValue(entry.getKey(), entry.getValue());
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex.getMessage());
        }
        return response;
    }
}