package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


/**
 * The ValidateAirtimeReversalPolicyProcessor class is responsible for processing airtime
 * reversal policies. It extends RequestProcessorAbstract to inherit the processing
 * framework and implements specific business logic for validating airtime reversal
 * requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateAirtimeReversalPolicyProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ValidateAirtimeReversalPolicyProcessor.class);
    private final String associated_Affiliate = "AssociatedAffiliate";


    /**
     * Constructor for ValidateAirtimeReversalPolicyProcessor. Throws an exception if
     * initialization fails.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateAirtimeReversalPolicyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request using the provided context.
     *
     * @param ctx The context containing information and parameters for request
     *            processing.
     * @return A DelegateResponse containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        String primaryKey = ctx.getStringValue("primaryKey");
        delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery(associated_Affiliate);
            query = query.replace("SELECT_CLAUSE", "AFFILIATEINDEX");
            query = query.replace("WHERE_CLAUSE", "airtimereversalpolicyindex=" + primaryKey);
            logger.info("Executing query:" + query);
            List<Object> affiliateCount = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
            if (affiliateCount.size() >= 1)
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.AFFILIATE_LINKED);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error occured while deleting Airtime Reversal Policy" + e.getMessage());
        }
        return delegateResponse;
    }
}
