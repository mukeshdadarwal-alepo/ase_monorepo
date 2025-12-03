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


/**
 * The AdjustAffiliateBankAllowances class handles the processing of affiliate bank
 * allowance adjustments.
 *
 * This class extends RequestProcessorAbstract to inherit common request processing
 * behaviors. It provides specific implementations for adjusting bank allowances for
 * affiliates in the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AdjustAffiliateBankAllowances extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AdjustAffiliateBankAllowances.class);


    /**
     * Constructor for AdjustAffiliateBankAllowances that initializes the necessary
     * components. It may throw an AlepoCustomException if an error occurs during the
     * initialization.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public AdjustAffiliateBankAllowances() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response based on the delegate context
     * provided. This method is responsible for handling the business logic associated
     * with the request and delegating tasks to appropriate services or components.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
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
