package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.RecurringGiftTransferLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of recurring gift transfer requests.
 *
 * This class extends RequestProcessorAbstract to provide an implementation specific to
 * the processing of recurring gift transfer operations. It defines the necessary business
 * logic to validate and execute such requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RecurringGiftTransferProcessor extends RequestProcessorAbstract
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    public String[] accTypes = {"Individual User", "Child"};


    /**
     * Constructor for RecurringGiftTransferProcessor which initializes the processor.
     *
     * This constructor might throw an AlepoCustomException if an error occurs during the
     * initialization phase of the processor.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public RecurringGiftTransferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response.
     *
     * This method takes a DelegateContext object, which contains the request details, and
     * processes it according to the business logic defined within the method. It returns
     * a DelegateResponse object representing the outcome of the request processing.
     *
     * @param ctx The context of the delegate request to be processed.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            if (ctx.containsKey("response"))
                response = (DelegateResponse) ctx.getValue("response");
            String gifteeId = ctx.getStringValue("gifteeSubscriptionIdentifier");
            SubscriptionIdentifier gifteeIdentifier = SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifierByIdentifierValue(gifteeId);
            long gifteeSubscriberIndex = gifteeIdentifier.getSubscriberIndex();
            String gifterId = ctx.getStringValue("gifterSubscriptionIdentifier");
            SubscriptionIdentifier gifterIdentifier = SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifierByIdentifierValue(gifterId);
            long gifterSubscriberIndex = gifterIdentifier.getSubscriberIndex();
            Date transactionDate = SubscriberLocalServiceUtil.getSubscriber(gifterSubscriberIndex).getExpiryDate();
            String bankTypeToCredit = ctx.getStringValue("bankTypeToCredit");
            String[] dataPassList = bankTypeToCredit.split(",");
            for (String dataPass : dataPassList)
            {
                String[] dataPassParameters = dataPass.split(";;");
                if (dataPassParameters != null && dataPassParameters.length > 0 && StringUtils.isNotBlank(dataPassParameters[0]))
                {
                    BankTypes bankTypes;
                    bankTypes = BankTypesLocalServiceUtil.getBankType(dataPassParameters[0]);
                    if (bankTypes != null)
                    {
                        RecurringGiftTransfer recurringGiftTransfer = RecurringGiftTransferLocalServiceUtil
                                .createRecurringGiftTransfer(CounterLocalServiceUtil.increment(RecurringGiftTransfer.class.getName()));
                        recurringGiftTransfer.setGifteeSubscriptionIdentifier(gifteeId);
                        recurringGiftTransfer.setGifteeSubscriberIndex(gifteeSubscriberIndex);
                        recurringGiftTransfer.setGifterSubscriptionIdentifier(gifterId);
                        recurringGiftTransfer.setGifterSubscriberIndex(gifterSubscriberIndex);
                        recurringGiftTransfer.setBankTypeIndex(bankTypes.getBankTypeIndex());
                        recurringGiftTransfer.setAmountToTransfer(GetterUtil.getLong(dataPassParameters[1]));
                        recurringGiftTransfer.setUnit(dataPassParameters[2]);
                        recurringGiftTransfer.setTransactionDate(transactionDate);
                        if (ctx.getStringValue("comments") != null)
                            recurringGiftTransfer.setComments(ctx.getStringValue("comments"));
                        int accType = GetterUtil.getInteger(ctx.getStringValue("isParent"));
                        recurringGiftTransfer.setAccType(accTypes[accType]);
                        if (ctx.getOperationCode().equalsIgnoreCase("addRecurringGiftTransfer"))
                        {
                            ctx.setValue("subscriberIndex", String.valueOf(gifterSubscriberIndex));
                            ctx.setValue("subscriberId", SubscriberLocalServiceUtil.getSubscriber(gifterSubscriberIndex).getSubscriberId());
                            ctx.setValue("unit", dataPassParameters[2]);
                            ctx.setValue("bankTypeIndex", String.valueOf(bankTypes.getBankTypeIndex()));
                            ctx.setValue("amountToTransfer", dataPassParameters[1]);
                            ctx.setValue("transactionDate", transactionDate.toString());
                            ctx.setValue("accType", accTypes[accType]);
                            ctx.setValue("recurringGiftTransferIndex", String.valueOf(recurringGiftTransfer.getRecurringGiftTransferIndex()));
                        }
                        RecurringGiftTransferLocalServiceUtil.addRecurringGiftTransfer(recurringGiftTransfer);
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                    }
                }
            }
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
