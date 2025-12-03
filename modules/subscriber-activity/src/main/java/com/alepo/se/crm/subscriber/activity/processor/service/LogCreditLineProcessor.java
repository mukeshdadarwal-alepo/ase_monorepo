package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.SortedMap;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * The LogCreditLineProcessor class extends the GenericEntityProcessor to provide specific
 * processing logic for credit line entities.
 *
 * It is designed to handle the business logic associated with credit line transactions
 * such as logging, validation, and applying business rules. This class may be used in
 * financial systems where credit line management is required.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class LogCreditLineProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new LogCreditLineProcessor with the specified configuration parameter.
     * This constructor initializes the processor with a configuration parameter that
     * dictates its behavior or setup. It may throw an AlepoCustomException if the
     * initialization fails due to an invalid configuration or other issues.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If the initialization fails due to an invalid
     *             configuration or other issues.
     *
     * @AIGeneratedComment.
     */
    public LogCreditLineProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of a new entity within a given delegate context. This method
     * is responsible for handling the business logic associated with the creation of a
     * new entity. It takes in the delegate context and the class of the entity to be
     * created, and it returns a response object encapsulating the result.
     *
     * @param ctx The delegate context in which the entity creation is processed.
     * @param entity The class of the entity to be created.
     * @return A response object containing the outcome of the entity creation process.
     * @throws AlepoCustomException If any exception occurs during the processing of the
     *             entity creation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        boolean isPrepaid = false;
        boolean isAllowUpfrontRecoveryFlag = false;
        boolean isMainWalletBalance = false;
        double balance = 0;
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            isPrepaid = subscriber.isPrepaid();
        }
        catch (Exception e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e, e.getMessage());
        }
        if (ctx.containsKey("bankName"))
        {
            String bankName = GetterUtil.getString(String.valueOf(ctx.getValue("bankName")));
            try
            {
                BankInstances bankInstance = BankInstancesLocalServiceUtil.getBankInstancesByBankTypeName(bankName, subscriber.getSubscriberIndex());
                ctx.setValue("bankInstanceIndex", bankInstance.getBankInstanceIndex());
                isAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(
                        SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine", "AllowUpfrontRecovery"),
                        false);
                BankTypes banktype = BankTypesLocalServiceUtil.getBankTypes(bankInstance.getBankTypeIndex());
                final String CREDIT_LIMIT_TOKEN_LABEL = "UBP";
                if (bankInstance.getValidityDate().after(ContextHelperUtil.getContextDate())
                        || (banktype.isWalletBank() && banktype.getCreditLimitTokenLabel().equalsIgnoreCase(CREDIT_LIMIT_TOKEN_LABEL)))
                {
                    isMainWalletBalance = true;
                    balance = bankInstance.getBalance();
                }
            }
            catch (SystemException | AlepoRollBackException e)
            {
                throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS, bankName);
            }
            catch (PortalException exception)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, exception, exception.getMessage());
            }
        }
        int isRecovery = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("RecoverCreditLine", "Recovery", "Message.properties"), 0);
        if (isRecovery == 0)
        {
            ctx.setValue("reset", true);
        }
        if (!isAllowUpfrontRecoveryFlag)
        {
            logger_.info("fee recovery will happen in next recharge");
            ctx.setValue("feeRecovered", false);
            ctx.setValue("chargeToRecover", ctx.getValue("charge"));
        }
        else
        {
            logger_.info("fee is already recovered from subscriber");
            ctx.setValue("feeRecovered", true);
            ctx.setValue("chargeToRecover", 0);
        }
        int seconds = GetterUtil.getInteger(ctx.getValue("validity", "0").toString(), 0);
        int diffDays = seconds / (24 * 3600);
        ctx.setValue("validity", diffDays + " Day(s)");
        if (isMainWalletBalance && ctx.containsKey("oldMainWalletBalance") && ctx.getValue("oldMainWalletBalance") != null)
        {
            SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
            originalAttributes.put("MAINWALLETBALANCE", ctx.getValue("oldMainWalletBalance"));
            ctx.setValue("originalAttributes", originalAttributes);
            ctx.setValue("MAINWALLETBALANCE", balance);
        }
        ctx.setValue("transactionId", MDCHelper.get("RequestId"));
        return super.processCreate(ctx, entity);
    }
}