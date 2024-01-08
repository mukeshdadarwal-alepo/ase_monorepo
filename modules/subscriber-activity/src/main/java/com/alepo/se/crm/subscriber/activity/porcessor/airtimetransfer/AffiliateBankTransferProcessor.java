package com.alepo.se.crm.subscriber.activity.porcessor.airtimetransfer;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.ResellerErrorCode;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class AffiliateBankTransferProcessor is used to transfer the Airtime wallet.
 */
public class AffiliateBankTransferProcessor extends RequestProcessor
{

    /**
     * Instantiates a new offer refill account processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public AffiliateBankTransferProcessor() throws AlepoCustomException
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
