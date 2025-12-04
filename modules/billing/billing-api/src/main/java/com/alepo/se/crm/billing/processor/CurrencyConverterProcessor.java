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
 * The CurrencyConverterProcessor class handles currency conversion requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for processing currency
 * conversion requests by performing the necessary calculations and applying exchange
 * rates. It may interact with external services or databases to retrieve current exchange
 * rate information.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CurrencyConverterProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for CurrencyConverterProcessor which initializes the processor. This
     * may involve setting up connections, resources, or configurations that are required
     * for the processor to function properly.
     *
     * @throws Exception if initialization fails due to configuration errors or resource
     *             unavailability.
     *
     * @AIGeneratedComment.
     */
    public CurrencyConverterProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method takes a
     * DelegateContext object containing request data and uses it to perform business
     * logic, then constructs and returns a DelegateResponse.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object containing the result of the request processing.
     *
     * @AIGeneratedComment.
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
