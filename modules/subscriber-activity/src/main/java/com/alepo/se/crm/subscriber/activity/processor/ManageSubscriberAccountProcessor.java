package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;
import com.alepo.se.crm.subscriber.service.SubscriberAccountLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;

import org.osgi.service.component.annotations.Component;


/**
 * The ManageSubscriberAccountProcessor class is responsible for processing subscriber
 * account management operations such as creation, update, and verification of account
 * details. It extends the GenericEntityProcessor to utilize common processing
 * functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageSubscriberAccountProcessor extends GenericEntityProcessor
{

    /**
     * Constructor for ManageSubscriberAccountProcessor that initializes the processor
     * with a given configuration parameter. If the parameter is invalid or causes an
     * issue, an AlepoCustomException is thrown.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If the configuration parameter is invalid or causes an
     *             issue.
     *
     * @AIGeneratedComment.
     */
    public ManageSubscriberAccountProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Handles the creation of a new entity within the system. This method takes a
     * delegate context containing the necessary data and the class of the entity to be
     * created. It throws an AlepoCustomException in case of any errors during the
     * creation process.
     *
     * @param ctx The delegate context with data needed for entity creation.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse representing the result of the creation operation.
     * @throws AlepoCustomException If an error occurs during the entity creation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        int PAYMENTTYPE = 1; // PaymentType 1 for DirectDdbit. PymentType 0 for manual.
        SubscriberAccount subscriberAccount = null;
        DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        DelegateResponse response = new DelegateResponse();
        String currentDate = dateFormat.format(new Date());
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
            if (ctx.containsKey("paymentType"))
            {
                PAYMENTTYPE = GetterUtil.getInteger(String.valueOf(ctx.getValue("paymentType")));
            }
            response = verifyAccountTypeAndBankName(ctx);
            if (response.getStatusCode() != 0)
            {
                return response;
            }
            ctx.setValue("createDate", currentDate);
            ctx.setValue("modifiedDate", currentDate);
            ctx.setValue("paymentType", PAYMENTTYPE);
            response = super.processCreate(ctx, entity);
            subscriberAccount = (SubscriberAccount) ctx.getValue("entity");
            // Update PaymentType in Users table
            if (response.getStatusCode() == 0)
            {
                logger_.debug("Pyment type before update : " + subscriber.getPaymentType());
                subscriber.setPaymentType(PAYMENTTYPE);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                logger_.debug("Payment type is updated successfully. Pyment type after update : " + subscriber.getPaymentType());
            }
            ctx.overRideOldObjectValue("oldObject", StringPool.BLANK);
            ctx.setValue("newObject", subscriberAccount);
            ctx.getValue("oldObject");
        }
        catch (SystemException | PortalException | AlepoRollBackException e)
        {
            logger_.error(e);
            logger_.debug("Fail to update Bank Account Details : " + e.getCause());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAIL_TO_SET_PAYMENTTYPE_FOR_SUBSCRIBERACCOUNT,
                    e.getMessage());
        }
        response.setValue("entity", subscriberAccount);
        return response;
    }


    /**
     * Processes the update operation for an entity. It takes the delegate context and the
     * class of the entity to perform the update. If the update encounters any issues, it
     * throws an AlepoCustomException.
     *
     * @param ctx The delegate context with information required for the update operation.
     * @param entityClass_ The class of the entity that is to be updated.
     * @return A DelegateResponse indicating the outcome of the update process.
     * @throws AlepoCustomException If there is an issue with the update operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass_) throws AlepoCustomException
    {
        long subscriberIndex = 0L;
        int PAYMENTTYPE = 1; // PaymentType 1 for DirectDdbit. PymentType 0 for manual.
        SubscriberAccount subscriberAccount = null;
        DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String currentDate = dateFormat.format(new Date());
        DelegateResponse response = new DelegateResponse();
        String accountHoldersNameCtxVal = "";
        String accountNumberCtxVal = "";
        String branchCodeCtxVal = "";
        String accountTypeCtxVal = "";
        String bankNameCtxVal = "";
        String directDebitDays = "";
        try
        {
            accountHoldersNameCtxVal = String.valueOf(ctx.getValue("accountHoldersName"));
            accountNumberCtxVal = String.valueOf(ctx.getValue("accountNumber"));
            branchCodeCtxVal = String.valueOf(ctx.getValue("branchCode"));
            accountTypeCtxVal = String.valueOf(ctx.getValue("accountType"));
            bankNameCtxVal = String.valueOf(ctx.getValue("bankName"));
            subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            directDebitDays = ctx.getStringValue("directDebitDays");
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(subscriberIndex);
            // Check is added to verify that if bank details are added through import and
            // payment type is manual than update operation fail
            if (!ctx.containsKey("paymentType") && subscriber.getPaymentType() == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_BANK_DETAILS_FOR_PAYMENT_TYPE_MANUAL);
                return response;
            }
            // If payment Type changed from Direct Debit to manual then Direct Debit
            // Status will changed to Approval Pending
            if (ctx.containsKey("paymentType"))
            {
                PAYMENTTYPE = GetterUtil.getInteger(String.valueOf(ctx.getValue("paymentType")));
                if (PAYMENTTYPE == 0)
                {
                    ctx.setValue("status", "0");
                }
            }
            // If any field is updated then Direct Debit Status will change to Approval
            // Pending
            if (!accountHoldersNameCtxVal.equalsIgnoreCase(subscriberAccount.getAccountHoldersName())
                    || !accountNumberCtxVal.equalsIgnoreCase(subscriberAccount.getAccountNumber())
                    || !branchCodeCtxVal.equalsIgnoreCase(subscriberAccount.getBranchCode())
                    || !accountTypeCtxVal.equalsIgnoreCase(subscriberAccount.getAccountType())
                    || !bankNameCtxVal.equalsIgnoreCase(subscriberAccount.getBankName())
                    || !directDebitDays.equalsIgnoreCase(String.valueOf(subscriberAccount.getDirectDebitDays())))
            {
                ctx.setValue("status", "0");
            }
            response = verifyAccountTypeAndBankName(ctx);
            if (response.getStatusCode() != 0)
            {
                return response;
            }
            // SubscriberAccount is added in context for import operation
            ctx.setValue("accountIndex", subscriberAccount.getAccountIndex());
            ctx.setValue("modifiedDate", currentDate);
            ctx.setValue(SubscriberAccount.class.getName(), subscriberAccount);
            Object oldObject = ctx.getValue(SubscriberAccount.class.getName());
            ctx.overRideOldObjectValue("oldObject", (SubscriberAccount) org.apache.commons.beanutils.BeanUtils.cloneBean(oldObject));
            response = super.processUpdate(ctx, entityClass_);
            // Update PaymentType in Users table
            if (response.getStatusCode() == 0)
            {
                logger_.debug("Pyment type before update : " + subscriber.getPaymentType());
                subscriber.setPaymentType(PAYMENTTYPE);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                logger_.debug("Payment type is updated successfully. Pyment type after update : " + subscriber.getPaymentType());
            }
            ctx.setValue("status", subscriberAccount.getStatus());
            ctx.setValue("newObject", subscriberAccount);
        }
        catch (SystemException | PortalException | AlepoRollBackException | IllegalAccessException | InstantiationException
                | InvocationTargetException | NoSuchMethodException e)
        {
            logger_.error(e);
            logger_.debug("Fail to update Bank Account Details : " + e.getCause());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAIL_TO_SET_PAYMENTTYPE_FOR_SUBSCRIBERACCOUNT,
                    e.getMessage());
        }
        response.setValue("entity", subscriberAccount);
        return response;
    }


    /**
     * Verifies the account type and bank name from the given delegate context. This
     * private method is used internally to ensure that the account details provided in
     * the context are valid and conform to the expected format or standards.
     *
     * @param ctx The delegate context containing account information to verify.
     * @return A DelegateResponse containing the result of the verification process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse verifyAccountTypeAndBankName(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            String[] accountTypeList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "AccountType")
                    .split(",");
            String[] bankNameList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "BankName").split(",");
            Map<String, String> accountTypeMap = new TreeMap<String, String>();
            Map<String, String> bankMap = new TreeMap<String, String>();
            for (int i = 0; i < accountTypeList.length; i++)
            {
                String[] accountTypeVal = accountTypeList[i].split("=");
                accountTypeMap.put(accountTypeVal[0], accountTypeVal[1]);
            }
            for (int i = 0; i < bankNameList.length; i++)
            {
                String[] bankNameVal = bankNameList[i].split("=");
                bankMap.put(bankNameVal[0], bankNameVal[1]);
            }
            // Check is added to verify that Account Type must be present in System
            // Configuration
            if (ctx.containsKey("accountType") && !accountTypeMap.containsValue(String.valueOf(ctx.getValue("accountType"))))
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_ACCOUNTTYPE_FOR_DIRECT_DEBIT);
                return response;
            }
            // Check is added to verify that Bank Name must be present in System
            // Configuration
            if (ctx.containsKey("bankName") && !bankMap.containsValue(String.valueOf(ctx.getValue("bankName"))))
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_BANKNAME_FOR_DIRECT_DEBIT);
                return response;
            }
        }
        catch (SystemException e)
        {
            logger_.error(e);
            logger_.debug("Fail to update Bank Account Details : " + e.getCause());
        }
        return response;
    }
}
