/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.utils;

import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.stateful.context.StateFullContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;


/**
 * @author alepo
 *
 */
public final class PostAmountHelper
{

    private static final Log logger = LogFactoryUtil.getLog(PostAmountHelper.class);
    private static PostAmountHelper postAmountHelper = null;


    private PostAmountHelper()
    {
    }


    public static PostAmountHelper getInstance()
    {
        if (postAmountHelper == null)
        {
            postAmountHelper = new PostAmountHelper();
        }
        return postAmountHelper;
    }


    public void addBankAdjustmentToContext(StateFullContext ctx, double amount, double oldUserPaymentBalance, double newUserPaymentBalance)
    {
        if (amount > (newUserPaymentBalance - oldUserPaymentBalance))
        {
            ctx.setValue("walletBankAdjustment", String.valueOf(amount - (newUserPaymentBalance - oldUserPaymentBalance)));
        }
    }


    public Map<String, Double> getAllocatedInvoiceAmountList(double amountToPost, Subscriber subscriber)
    {
        Map<String, Double> invoicesAmountMap = null;
        List<Bills> unPaidBillsList;
        try
        {
            unPaidBillsList = BillsLocalServiceUtil.getUnPaidBills(subscriber.getSubscriberIndex());
            if (unPaidBillsList != null && !unPaidBillsList.isEmpty())
            {
                logger.info("Unpaid invoice list found");
                invoicesAmountMap = new HashMap<String, Double>();
                Double amount = amountToPost;
                logger.debug("Total amount to allocate : " + amount);
                for (Bills bill : unPaidBillsList)
                {
                    double unpaidAmount = bill.getUnpaidAmount();
                    if (amount >= unpaidAmount)
                    {
                        invoicesAmountMap.put(String.valueOf(bill.getBillIndex()), unpaidAmount);
                        logger.debug(
                                "Payment fully allocated for invoice number " + bill.getBillIndex() + " with an amount of " + unpaidAmount + ".");
                        amount = amount - unpaidAmount;
                    }
                    else
                    {
                        if (amount > 0)
                        {
                            logger.debug("Payment allocated for invoice no " + bill.getBillIndex() + ". Allocated amount " + amount + " out of the "
                                    + unpaidAmount + " remaining.");
                            invoicesAmountMap.put(String.valueOf(bill.getBillIndex()), amount);
                            amount = amount - amount;
                        }
                        else
                        {
                            break;
                        }
                    }
                }
                if (amount > 0)
                {
                    logger.debug("Un Allocated Amount : " + amount);
                    invoicesAmountMap.put("unAllocatedAmount", amount);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e);
            logger.debug(e.getCause());
        }
        return invoicesAmountMap;
    }
}
