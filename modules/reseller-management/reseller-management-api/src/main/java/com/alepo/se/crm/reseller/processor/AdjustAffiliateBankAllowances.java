package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


@Component(service = RequestProcessorAbstract.class)
public class AdjustAffiliateBankAllowances extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AdjustAffiliateBankAllowances.class);


    public AdjustAffiliateBankAllowances() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        String operation = ctx.getOperationCode();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        String affiliateName = ctx.getStringValue("subscriberId");
        String bankName = ctx.getStringValue("BankName");
        double transactionAmount = Double.parseDouble(ctx.getStringValue("TransactionValue"));
        try
        {
            Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
            long affiliateIndex = affiliate.getAffiliateIndex();
            ProvideAffiliateAllowances newObj = new ProvideAffiliateAllowances();
            String bankTypeIndex = newObj.bankTypeIndexFromBankName(bankName);
            if (bankTypeIndex.length() == 0)
            {
                logger.info("Error while fetching banktypeindex, please pass correct bank name in system configurations or bank not configured.");
                response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, bankName);
                return response;
            }
            AffiliateAllowances affiliateAllowances = AffiliateAllowancesLocalServiceUtil.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex,
                    Long.valueOf(bankTypeIndex));
            affiliateAllowances.setBalance(Double.sum(affiliateAllowances.getBalance(), transactionAmount));
            AffiliateAllowancesLocalServiceUtil.updateAffiliateAllowances(affiliateAllowances);
            ctx.overRideOldObjectValue("oldObject", "");
        }
        catch (SystemException e)
        {
            logger.info("Error while fetching the affiliate or updating affiliate allowances");
            response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_ADJUSTING_ALLOWANCES, bankName);
            logger.error("Error occurred: " + e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger.info("Error while fetching the bank type index");
            response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, bankName);
            logger.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
