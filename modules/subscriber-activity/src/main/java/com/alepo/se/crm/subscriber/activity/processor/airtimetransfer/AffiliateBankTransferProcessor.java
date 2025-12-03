package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * The AffiliateBankTransferProcessor class handles the processing of bank transfer
 * requests between affiliate banks.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic required to process bank transfer requests. It ensures that all transfers adhere
 * to the defined business rules and validations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateBankTransferProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for AffiliateBankTransferProcessor.
     *
     * Initializes a new instance of the AffiliateBankTransferProcessor which is
     * responsible for handling bank transfer requests. It may throw an exception if the
     * initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public AffiliateBankTransferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming bank transfer request.
     *
     * This method handles the business logic for processing a bank transfer request using
     * the provided context. It is responsible for validating the request and initiating
     * the transfer if the validation succeeds.
     *
     * @param ctx The context containing information about the bank transfer request.
     * @return A DelegateResponse object containing the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        String sourceAffiliateId = ctx.getStringValue("transferFrom");
        String destinationAffiliateId = ctx.getStringValue("transferTo");
        double transactionValue = GetterUtil.getDouble(ctx.getStringValue("transactionValue"));
        Affiliates sourceAffiliate;
        try
        {
            sourceAffiliate = AffiliatesLocalServiceUtil.getAffiliates(sourceAffiliateId);
            Affiliates destAffiliate = AffiliatesLocalServiceUtil.getAffiliates(destinationAffiliateId);
            if (StringUtils.isEmpty(sourceAffiliateId) || sourceAffiliate == null)
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, sourceAffiliateId);
                return response;
            }
            if (StringUtils.isEmpty(destinationAffiliateId) || destAffiliate == null)
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, destinationAffiliateId);
                return response;
            }
            List<BankInstances> sourceAffiliateBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(sourceAffiliate.getUserIndex());
            List<BankInstances> distinationAffiliateBankList = BankInstancesLocalServiceUtil.getAllBanksOfSubscriber(destAffiliate.getUserIndex());
            BankInstances sourceWalletBank = null;
            if (ctx.containsKey("sourceBankName") && sourceAffiliateBankList != null)
            {
                List<BankInstances> sourceFilteredBankList = sourceAffiliateBankList.stream().filter(subscriberBank -> {
                    try
                    {
                        if (subscriberBank.getBankName().equals(ctx.getValue("sourceBankName")) && subscriberBank.isWalletBank())
                        {
                            return true;
                        }
                        return false;
                    }
                    catch (Exception e)
                    {
                        return false;
                    }
                }).collect(Collectors.toList());
                sourceWalletBank = sourceFilteredBankList != null && !sourceFilteredBankList.isEmpty() ? sourceFilteredBankList.get(0) : null;
            }
            else
            {
                sourceWalletBank = sourceAffiliateBankList != null && !sourceAffiliateBankList.isEmpty() ? sourceAffiliateBankList.get(0) : null;
            }
            BankInstances destinationWalletBank = distinationAffiliateBankList != null && !distinationAffiliateBankList.isEmpty()
                    ? distinationAffiliateBankList.get(0)
                    : null;
            if (sourceWalletBank == null || destinationWalletBank == null || validateBanks(sourceWalletBank, destinationWalletBank))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANK_NOT_FOUND,
                        destinationAffiliateId + ":" + sourceAffiliateId, "Wallet Bank");
                return response;
            }
            if (sourceWalletBank.getIsUnlimitedBank() == 1)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANKS_CANNOT_BE_USED, sourceAffiliateId);
                return response;
            }
            if (destinationWalletBank.getIsUnlimitedBank() == 1)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_AIRTIME_BANKS_CANNOT_BE_USED, destinationAffiliateId);
                return response;
            }
            if (sourceWalletBank.getBalance() < transactionValue)
            {
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE,
                        String.valueOf(sourceWalletBank.getBalance()));
                return response;
            }
            if (transactionValue <= 0)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_AMOUNT, String.valueOf(transactionValue));
                return response;
            }
            ctx.setValue("sourceWalletBank", sourceWalletBank);
            ctx.setValue("destinationWalletBank", destinationWalletBank);
            BankInstancesLocalServiceUtil.adjustBank(sourceWalletBank, sourceAffiliate.getUserIndex(), "Debit", transactionValue);
            BankInstancesLocalServiceUtil.adjustBank(destinationWalletBank, destAffiliate.getUserIndex(), "Credit", transactionValue);
        }
        catch (SystemException | PortalException e)
        {
            logger_.info(e.getMessage());
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e, e.getMessage()));
        }
        catch (AlepoRollBackException e)
        {
            logger_.info(e.getMessage());
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Validates if the source and destination bank instances are eligible for transfer.
     *
     * @param sourceWalletBank The bank instance associated with the source wallet.
     * @param destinationWalletBank The bank instance associated with the destination
     *            wallet.
     * @return True if both bank instances are eligible for transfer, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateBanks(BankInstances sourceWalletBank, BankInstances destinationWalletBank)
    {
        try
        {
            if (sourceWalletBank.isWalletBank() && sourceWalletBank.getBankType() == destinationWalletBank.getBankType())
            {
                return false;
            }
        }
        catch (SystemException | PortalException e)
        {
            logger_.info(e.getMessage());
        }
        return true;
    }
}
