package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;
import java.util.Map;


/**
 * The ProvideAffiliateAllowances class is responsible for processing affiliate allowance
 * requests.
 *
 * This class extends RequestProcessorAbstract to inherit common request processing
 * functionality and provide additional logic specific to affiliate allowances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ProvideAffiliateAllowances extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ProvideAffiliateAllowances.class);


    /**
     * Constructor for ProvideAffiliateAllowances that initializes the necessary
     * components. It may throw an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException If there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public ProvideAffiliateAllowances() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response based on the delegate context
     * provided.
     *
     * @param ctx The context of the delegate request containing necessary information for
     *            processing.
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
        String affiliateIndex = String.valueOf(ctx.getValue("affiliateIndex"));
        boolean isRoot = false;
        try
        {
            AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(Long.valueOf(affiliateIndex));
            isRoot = affiliateHierarchy.getIsRoot();
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger.info("Error while fetching the affiliate hierarchy");
            response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_HIERARCHY);
            logger.error("Error occurred: " + e.getMessage());
        }
        if (isRoot)
        {
            try
            {
                Map<String, String> banksToProvide = SystemConfigurationsLocalServiceUtil.getConfiguration("admin",
                        "AllowancesToRootAffiliateWithoutPlan");
                for (Map.Entry<String, String> entry : banksToProvide.entrySet())
                {
                    String bankTypeIndex = bankTypeIndexFromBankName(entry.getKey());
                    if (bankTypeIndex.length() == 0)
                    {
                        logger.info(
                                "Error while fetching banktypeindex, please pass correct bank name in system configurations or bank not configured.");
                        response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_FETCHING_BANKTYPEINDEX, entry.getKey());
                        return response;
                    }
                    String bankBalance = entry.getValue();
                    long counter = CounterLocalServiceUtil.increment(AffiliateAllowances.class.getName());
                    AffiliateAllowances affiliateAllowance = AffiliateAllowancesLocalServiceUtil.createAffiliateAllowances(counter);
                    affiliateAllowance.setAffiliateIndex(Long.valueOf(affiliateIndex));
                    affiliateAllowance.setBankTypeIndex(Long.valueOf(bankTypeIndex));
                    affiliateAllowance.setBalance(Double.valueOf(bankBalance));
                    affiliateAllowance.setStartDate(new Date());
                    AffiliateAllowancesLocalServiceUtil.addAffiliateAllowances(affiliateAllowance);
                }
            }
            catch (SystemException e)
            {
                logger.info("Error while providing the allowance");
                response.setStatusKey(operation, ResellerErrorCode.KEY_ERROR_WHILE_PROVIDING_ALLOWANCE);
                logger.error("Error occurred: " + e.getMessage());
            }
        }
        return response;
    }


    /**
     * Retrieves the index of the bank type based on the provided bank name.
     *
     * @param bankName The name of the bank for which the index is required.
     * @return The index representing the type of the bank, or null if the bank name is
     *         not recognized.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public String bankTypeIndexFromBankName(String bankName)
    {
        String bankTypeIndex = "";
        String bankTypeQuery = SqlQueriesUtil.getInstance().getQuery("RESELLER.BANK_TYPES.SELECT_INDEX_BY_NAME");
        bankTypeQuery = bankTypeQuery.replace("${BANK_NAME}", "'" + bankName + "'");
        logger.info("Executing Query : " + bankTypeQuery);
        try
        {
            List<Long> billIndexesList = (List) CustomQueryLocalServiceUtil.queryResultSet(bankTypeQuery,
                    BankTypesLocalServiceUtil.getBankTypesesCount());
            if (billIndexesList.size() > 0)
            {
                bankTypeIndex = String.valueOf(billIndexesList.get(0));
            }
            logger.info(bankTypeIndex);
        }
        catch (SystemException e)
        {
            logger.info("Error while fetching the bank type index");
            logger.error("Error occurred: " + e.getMessage());
        }
        return bankTypeIndex;
    }
}
