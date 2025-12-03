package com.alepo.se.crm.subscriber.activity.billing.helper;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;


/**
 * Provides utility functions to support batch billing operations.
 *
 * This class includes static methods to handle the creation of context objects, setting
 * of billing dates, and invocation of batch billing operations. It is designed to
 * facilitate the batch processing of billing transactions in a system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BatchBillingUtil
{

    /**
     * Invokes the operation for a batch billing process using a ProvisioningTransaction
     * and billing date. This method orchestrates the creation of a context, sets the
     * billing date, and executes the operation, returning the response from the delegate
     * execution.
     *
     * @param provisioningTransaction The transaction details used for provisioning.
     * @param billingDate The date used for billing calculations.
     * @return DelegateResponse representing the outcome of the operation invocation.
     * @throws AlepoCustomException if the operation invocation fails.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse invokeOperation(ProvisioningTransaction provisioningTransaction, String billingDate) throws AlepoCustomException
    {
        DelegateContext eachLoopContext = createContextAndPopulate(provisioningTransaction);
        eachLoopContext.setOperationCode(provisioningTransaction.getOperationName());
        // setting billing
        setBillingDate(billingDate, eachLoopContext);
        return DelegateHandler.getInstance().process(eachLoopContext);
    }


    /**
     * Sets the billing date in the provided DelegateContext. This method updates the
     * context with the billing date value, which may be used later in the delegate
     * execution flow to process billing-related operations.
     *
     * @param billingDate The billing date to set in the context.
     * @param eachLoopContext The DelegateContext to update with the billing date.
     *
     * @AIGeneratedComment.
     */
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
     * Creates and populates a DelegateContext object using the provided
     * ProvisioningTransaction. This method initializes a new context and maps the
     * transaction details to it, which can later be used for processing within the
     * delegate execution flow.
     *
     * @param provisioningTransaction The transaction details to populate the context
     *            with.
     * @return A fully populated DelegateContext object.
     * @throws AlepoCustomException if the context creation or population fails.
     *
     * @AIGeneratedComment.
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
