package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * The class AffiliateAllowanceTransferProcessor is used to transfer the Airtime wallet
 * from Affiliate to Affiliate
 */
@Component(service = RequestProcessorAbstract.class)
public class AffiliateAllowanceTransferProcessor extends RequestProcessorAbstract
{

    public AffiliateAllowanceTransferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        String sourceAffiliateId = ctx.getStringValue("transferFrom");
        String destinationAffiliateId = ctx.getStringValue("transferTo");
        String sourceBankName = ctx.getStringValue("sourceBankName");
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
            List<AffiliateAllowances> sourceAffiliateBankList = AffiliateAllowancesLocalServiceUtil
                    .findByAffiliateIndex(sourceAffiliate.getAffiliateIndex());
            List<AffiliateAllowances> destinationAffiliateBankList = AffiliateAllowancesLocalServiceUtil
                    .findByAffiliateIndex(destAffiliate.getAffiliateIndex());
            AffiliateAllowances sourceWalletBank = null;
            AffiliateAllowances destinationWalletBank = null;
            if (sourceAffiliateBankList != null)
            {
                List<AffiliateAllowances> sourceFilteredBankList = sourceAffiliateBankList.stream().filter(affiliateBank -> {
                    try
                    {
                        if (affiliateBank.getBankName().equals(sourceBankName) && affiliateBank.isWalletBank())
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
            List<AffiliateAllowances> destinationFilteredBankList = null;
            if (destinationAffiliateBankList != null)
            {
                destinationFilteredBankList = destinationAffiliateBankList.stream().filter(affiliateBank -> {
                    try
                    {
                        if (affiliateBank.getBankName().equals(sourceBankName) && affiliateBank.isWalletBank())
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
                destinationWalletBank = destinationFilteredBankList != null && !destinationFilteredBankList.isEmpty()
                        ? destinationFilteredBankList.get(0)
                        : null;
            }
            if (destinationFilteredBankList.isEmpty() || destinationFilteredBankList == null)
            {
                BankTypes bankType = BankTypesLocalServiceUtil.getBankType(sourceBankName);
                long counter = CounterLocalServiceUtil.increment(AffiliateAllowances.class.getName());
                AffiliateAllowances affiliateAllowance = AffiliateAllowancesLocalServiceUtil.createAffiliateAllowances(counter);
                affiliateAllowance.setAffiliateIndex(destAffiliate.getAffiliateIndex());
                affiliateAllowance.setBankTypeIndex(bankType.getBankTypeIndex());
                affiliateAllowance.setStartDate(new Date());
                AffiliateAllowancesLocalServiceUtil.addAffiliateAllowances(affiliateAllowance);
                destinationWalletBank = affiliateAllowance;
            }
            if (sourceWalletBank == null || destinationWalletBank == null || validateBanks(sourceWalletBank, destinationWalletBank))
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_AIRTIME_BANK_NOT_FOUND,
                        destinationAffiliateId + " or " + sourceAffiliateId, sourceBankName);
                return response;
            }
            if (sourceWalletBank.getIsUnlimitedBank())
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_AIRTIME_BANKS_CANNOT_BE_USED, sourceBankName, sourceAffiliateId);
                return response;
            }
            if (destinationWalletBank.getIsUnlimitedBank())
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_AIRTIME_BANKS_CANNOT_BE_USED, sourceBankName,
                        destinationAffiliateId);
                return response;
            }
            if (sourceWalletBank.getBalance() < transactionValue)
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_CREDIT_SHARING_INSUFFICIENT_BALANCE,
                        String.valueOf(sourceWalletBank.getBalance()));
                return response;
            }
            if (transactionValue <= 0)
            {
                response.setStatusKey(operation, ResellerErrorCode.KEY_AFFILIATE_INVALID_AMOUNT, String.valueOf(transactionValue));
                return response;
            }
            ctx.setValue("sourceWalletBank", sourceWalletBank);
            ctx.setValue("destinationWalletBank", destinationWalletBank);
            adjustAllowance(sourceWalletBank, "Debit", transactionValue);
            adjustAllowance(destinationWalletBank, "Credit", transactionValue);
        }
        catch (SystemException | PortalException e)
        {
            logger_.info(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    public void adjustAllowance(AffiliateAllowances affiliateBank, String transactionType, double _transactionValue) throws SystemException
    {
        double transactionValue = _transactionValue;
        if (transactionValue != 0f)
        {
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                transactionValue = transactionValue * (-1);
            }
            double updatedBalance = (new BigDecimal(affiliateBank.getBalance()).add(new BigDecimal(transactionValue))).doubleValue();
            affiliateBank.setBalance(updatedBalance);
            AffiliateAllowancesLocalServiceUtil.updateAffiliateAllowances(affiliateBank);
        }
    }


    private boolean validateBanks(AffiliateAllowances sourceWalletBank, AffiliateAllowances destinationWalletBank)
    {
        try
        {
            if (sourceWalletBank.isWalletBank() && sourceWalletBank.getBankName() == destinationWalletBank.getBankName())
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
