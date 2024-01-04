/*
 * Alepo Copyright
 */
package com.alepo.se.crm.billing.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The class CurrencyConverterProcessor extends a request processor to convert currency
 * into the desired currency.
 */
@Component(service = RequestProcessorAbstract.class)
public class CurrencyConverterProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new currency converter processor.
     *
     * @throws Exception the exception
     */
    public CurrencyConverterProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
            JSONObject object = null;
            long subscriberIndex = GetterUtil.getLong((String) ctx.getValue("subscriberIndex"));
            if (ctx.containsKey("amount"))
            {
                float amount = GetterUtil.getFloat((String) ctx.getValue("amount"));
                String foreignCurrency = GetterUtil.getString((String) ctx.getValue("exchangeCurrency"));
                object = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(amount, foreignCurrency);
            }
            else
            {
                long invoiceNumber = GetterUtil.getLong((String) ctx.getValue("invoiceNumber"));
                float invoiceAmount = BillsLocalServiceUtil.getBillAmount(invoiceNumber, subscriberIndex);
                String foreignCurrency = GetterUtil.getString((String) ctx.getValue("exchangeCurrency"));
                // object =
                // CurrencyExchangeRatesLocalServicseUtil.convertCurrency(invoiceAmount,
                // foreignCurrency);
                object = CurrencyExchangeRatesLocalServiceUtil.convertCurrencyForBill((int) subscriberIndex, invoiceNumber, foreignCurrency);
            }
            delegateResponse.setValue("totalAmountToPost", object.getString("totalAmountToPost"));
            delegateResponse.setValue("exchangeRate", object.getString("exchangeRate"));
            delegateResponse.setValue("defaultCurrency", object.getString("defaultCurrency"));
            delegateResponse.setValue("totalForeignCurrencyCharge", object.getString("totalForeignCurrencyCharge"));
            delegateResponse.setValue("appiledExchangeRateDate", object.getString("appiledExchangeRateDate"));
        }
        catch (AlepoRollBackException aex)
        {
            delegateResponse.setStatus(ctx.getOperationCode(), aex);
        }
        catch (PortalException e)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_PORTLET_ERROR, e.getMessage());
        }
        catch (SystemException e)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SYSTEM_ERROR, e.getMessage());
        }
        return delegateResponse;
    }
}
