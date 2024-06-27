package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.util.List;


/**
 * The AllocatePaymentProcessor class extends the RequestProcessorAbstract to handle
 * payment allocation.
 *
 * This class is tasked with the allocation of financial payments to the correct billing
 * accounts, ensuring that payments are properly applied as per the business rules. It may
 * interact with billing systems and financial ledgers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AllocatePaymentProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for AllocatePaymentProcessor.
     *
     * Initializes a new instance of the payment processor which is responsible for
     * allocating payments to the appropriate accounts and services. It may throw an
     * AlepoCustomException if the initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             payment processor.
     *
     * @AIGeneratedComment.
     */
    public AllocatePaymentProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request within a given context.
     *
     * This method encapsulates the logic to process a delegate request, which may include
     * authorization checks, request validation, and invocation of further processing
     * steps. The result is encapsulated in a DelegateResponse object.
     *
     * @param ctx The context in which the delegate request is processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            boolean isAgingFeatureEnabled = GetterUtil
                    .getBoolean(ConfUtil.getInstance().getKeyValue("Constants", "isAgingFeatureEnabled", StringPool.BLANK), false);
            if (ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SWITCHPRODUCT) && ctx.containsKey("resetBankInstanceBalance"))
            {
                logger_.info("Switch Product Operation is called.");
                BankInstances bankInstance = BankInstancesLocalServiceUtil
                        .getBankInstances(Long.valueOf(ctx.getStringValue("resetBankInstanceBalance")));
                if (bankInstance.isMainWallet())
                {
                    boolean needToUpdate = false;
                    if (bankInstance.getBalance() < 0)
                    {
                        logger_.info("The Main Wallet Balance is negative after billing, so resetting it to zero.");
                        bankInstance.setBalance(0d);
                        needToUpdate = true;
                    }
                    if (bankInstance.getAccumulatedUsage() > 0)
                    {
                        logger_.info("The Accumulated Usage is positive after billing, so resetting it to zero.");
                        bankInstance.setAccumulatedUsage(0d);
                        needToUpdate = true;
                    }
                    if (needToUpdate)
                    {
                        BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
                    }
                }
            }
            if (subscriber != null && !subscriber.isPrepaid() && isAgingFeatureEnabled && ctx.containsKey("billIndex"))
            {
                long billIndex = GetterUtil.getLong((String) ctx.getValue("billIndex"), 0);
                Bills bill = BillsLocalServiceUtil.getBills(billIndex, subscriber.getSubscriberIndex());
                Double unpaidAmount = bill.getUnpaidAmount();
                // Get payments records with UNALLOCATEDAMOUNT > 0
                if (unpaidAmount > 0)
                {
                    settleBill(bill, subscriber);
                }
                else if (unpaidAmount < 0)
                {
                    // if unpaid amount is in -ve then will update it to 0.
                    String remark = LanguageUtil.get(LocaleUtil.getDefault(), SubscriberActivityErrorKeys.KEY_REFUND_MESSAGE);
                    logger_.debug(unpaidAmount + " negative invoice amount resetting to zero. And " + remark);
                    bill.setUnpaidAmount(0);
                    BillsLocalServiceUtil.updateBills(bill);
                    unpaidAmount = unpaidAmount * -1;
                    // payment Method 25 - Refund
                    PaymentsLocalServiceUtil.addPayments(unpaidAmount, subscriber.getSubscriberIndex(), ctx.getUser().getScreenName(), remark,
                            "Credit", 25, 0f, unpaidAmount);
                }
                List<Bills> unPaidBills = BillsLocalServiceUtil.getUnPaidBills(subscriber.getSubscriberIndex());
                for (Bills bills : unPaidBills)
                {
                    if (settleBill(bills, subscriber) == -1)
                    {
                        break;
                    }
                }
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.warn(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        return response;
    }


    /**
     * Processes the settlement of a bill for a given subscriber.
     *
     * This method handles the business logic for paying off a bill associated with a
     * subscriber. It may involve updating account balances, transaction logging, and
     * notification dispatch. If the settlement cannot be processed, a SystemException is
     * thrown.
     *
     * @param bill The bill to be settled.
     * @param subscriber The subscriber associated with the bill.
     * @return The status code of the operation.
     * @throws SystemException if there is an error during the bill settlement process.
     *
     * @AIGeneratedComment.
     */
    public int settleBill(Bills bill, Subscriber subscriber) throws SystemException
    {
        logger_.debug("bills to settle:" + bill);
        double unpaidAmount = bill.getUnpaidAmount();
        List<Payments> unAllocatedPayments = PaymentsLocalServiceUtil.getUnallocatedPayments(subscriber.getSubscriberIndex());
        if (!unAllocatedPayments.isEmpty() && bill.getTotal() > 0 && unpaidAmount > 0)
        {
            // iterate through payments
            for (Payments payments : unAllocatedPayments)
            {
                logger_.debug("unpaidAmount:" + unpaidAmount);
                if (payments.getUnAllocatedAmount() >= unpaidAmount)
                {
                    bill.setUnpaidAmount(0);
                    bill.setPaymentNumber((int) payments.getPaymentNumber());
                    logger_.debug("payments unAllocatedAmout:" + payments.getUnAllocatedAmount());
                    // update UNALLOCATEDAMOUNT to
                    payments.setUnAllocatedAmount(payments.getUnAllocatedAmount() - unpaidAmount);
                    // create paymentAllocation record
                    PaymentAllocationLocalServiceUtil.addAgingPaymentAllocation(payments, bill, unpaidAmount);
                    // update payments
                    PaymentsLocalServiceUtil.updatePayments(payments);
                    break;
                }
                else
                {
                    unpaidAmount = unpaidAmount - payments.getUnAllocatedAmount();
                    bill.setUnpaidAmount(unpaidAmount);
                    bill.setPaymentNumber((int) payments.getPaymentNumber());
                    logger_.debug("payments unAllocatedAmout:" + payments.getUnAllocatedAmount());
                    // create paymentAllocation record
                    PaymentAllocationLocalServiceUtil.addAgingPaymentAllocation(payments, bill, payments.getUnAllocatedAmount());
                    // update UNALLOCATEDAMOUNT to
                    payments.setUnAllocatedAmount(0);
                    // update payments
                    PaymentsLocalServiceUtil.updatePayments(payments);
                }
            }
            BillsLocalServiceUtil.updateBills(bill);
        }
        else
        {
            logger_.debug("unallocated payment amount not available to settle " + bill.getBillIndex());
            return -1;
        }
        return 0;
    }
}
