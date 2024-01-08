/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.helper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.ProvisioningTransaction;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.utils.AjaxHelper;
import com.alepo.utils.UIHelper;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class BatchBillingUtil handles all the transaction operations related to billing. 
 */
public class BatchBillingUtil
{

    /**
     * Invokes the provisioning transaction operation.
     * 
     * @param provisioningTransaction the provisioning transaction
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public static DelegateResponse invokeOperation(ProvisioningTransaction provisioningTransaction, String billingDate) throws AlepoCustomException
    {
        DelegateContext eachLoopContext = createContextAndPopulate(provisioningTransaction);
        eachLoopContext.setOperationCode(provisioningTransaction.getOperationName());
        // setting billing
        setBillingDate(billingDate, eachLoopContext);
        return DelegateHandler.getInstance().process(eachLoopContext);
    }


    private static void setBillingDate(String billingDate, DelegateContext eachLoopContext)
    {
        if (billingDate != null)
        {
            try
            {
                SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yy");
                Date newBillingDate = formatter.parse(billingDate);
                String formatedDate = AjaxHelper.formatDate(newBillingDate);
                eachLoopContext.setDateStamp(AjaxHelper.parseDate(formatedDate));
            }
            catch (ParseException e)
            {
                eachLoopContext.setDateStamp(ContextHelperUtil.getContextDate());
            }
        }
        else
        {
            eachLoopContext.setDateStamp(ContextHelperUtil.getContextDate());
        }
    }


    /**
     * Creates the context and populates.
     * 
     * @param provisioningTransaction the provisioning transaction
     * @return the delegate context
     * @throws AlepoCustomException the alepo custom exception
     */
    private static DelegateContext createContextAndPopulate(ProvisioningTransaction provisioningTransaction) throws AlepoCustomException
    {
        DelegateContext ctx = new DelegateContext();
        try
        {
            Map<String, Object> methods = UIHelper.getObjectPropertiesAsMap(provisioningTransaction);
            for (Map.Entry<String, Object> mapEntry : methods.entrySet())
            {
                ctx.setValue(mapEntry.getKey(), String.valueOf(mapEntry.getValue()));
            }
        }
        catch (Exception exception)
        {
            throw new AlepoCustomException(StringPool.BLANK, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, exception, exception.getMessage());
        }
        return ctx;
    }
}
