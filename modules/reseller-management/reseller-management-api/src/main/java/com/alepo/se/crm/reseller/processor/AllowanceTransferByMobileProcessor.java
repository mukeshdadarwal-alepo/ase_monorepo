package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The AllowanceTransferByMobileProcessor class extends the RequestProcessorAbstract to
 * provide functionality for processing allowance transfers based on mobile numbers.
 *
 * This class specifically handles the business logic associated with the transfer of
 * allowances between users identified by their mobile numbers. It includes methods to
 * process requests, fetch identifiers, and handle responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AllowanceTransferByMobileProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(AllowanceTransferByMobileProcessor.class);


    /**
     * Constructor for AllowanceTransferByMobileProcessor. Initializes a new instance of
     * the processor for handling allowance transfers by mobile number. It may throw a
     * custom exception if initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an issue with processor initialization.
     *
     * @AIGeneratedComment.
     */
    public AllowanceTransferByMobileProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for transferring allowance by mobile number. It
     * orchestrates the validation, execution, and response preparation for the allowance
     * transfer.
     *
     * @param ctx The context of the delegate request, including all necessary information
     *            to process the transfer.
     * @return The response indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        fetchIdFromMobile(ctx, response);
        return response;
    }


    /**
     * Retrieves the unique identifier associated with a mobile number from the context
     * and sets it in the response. This method is used internally to abstract the logic
     * of fetching and handling mobile-related identifiers.
     *
     * @param ctx The context containing the mobile number and other relevant data.
     * @param response The response object where the fetched identifier will be stored.
     *
     * @AIGeneratedComment.
     */
    private void fetchIdFromMobile(DelegateContext ctx, DelegateResponse response)
    {
        boolean src_id = ctx.containsKey("transferFrom");
        boolean dest_id = ctx.containsKey("transferTo");
        boolean src_mobile = ctx.containsKey("sourceMobileNumber");
        boolean dest_mobile = ctx.containsKey("destinationMobileNumber");
        logger.info("Values in Context: " + ctx.getKeyparamMap());
        if (!((src_id && dest_id) || (src_mobile && dest_mobile)))
        {
            logger.error("Mandatory Parameter transferFrom/transferTo OR sourceMobileNumber/destinationMobileNumber missing");
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_MANDATORY_PARAMETER_MISSING,
                    "transferFrom/transferTo OR sourceMobileNumber/destinationMobileNumber");
        }
        else if ((src_id && dest_mobile) || (src_mobile && dest_id) || (src_id && src_mobile) || (dest_id && dest_mobile))
        {
            logger.error(
                    "Invalid Combination passed, Please pass either (transferFrom and transferTo) OR (sourceMobileNumber and destinationMobileNumber)");
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_INVALID_COMBINATION,
                    "Please pass either (transferFrom and transferTo) OR (sourceMobileNumber and destinationMobileNumber)");
        }
        else if (!(src_id && dest_id) && (src_mobile && dest_mobile))
        {
            if (StringUtils.isEmpty(ctx.getStringValue("sourceMobileNumber")))
            {
                logger.error("Pass the key 'sourceMobileNumber' with correct value.");
                response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED_TO_FETCH_AFFILIATE,
                        "Pass the key 'sourceMobileNumber' with correct value.");
            }
            else if (StringUtils.isEmpty(ctx.getStringValue("destinationMobileNumber")))
            {
                logger.error("Pass the key 'destinationMobileNumber' with correct value.");
                response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_FAILED_TO_FETCH_AFFILIATE,
                        "Pass the key 'destinationMobileNumber' with correct value.");
            }
            else
            {
                Affiliates srcAff = AffiliatesLocalServiceUtil.fetchByMobileNumber(ctx.getStringValue("sourceMobileNumber"));
                Affiliates destAff = AffiliatesLocalServiceUtil.fetchByMobileNumber(ctx.getStringValue("destinationMobileNumber"));
                ctx.setValue("transferFrom", srcAff.getAffiliateName());
                ctx.setValue("transferTo", destAff.getAffiliateName());
            }
        }
        logger.info("Values in Context: " + ctx.getKeyparamMap());
    }
}