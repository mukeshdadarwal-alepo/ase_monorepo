package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The CheckAddAffiliateFlowProcessor class extends RequestProcessorAbstract to process
 * affiliate addition requests.
 *
 * This class is responsible for handling the business logic associated with the addition
 * of new affiliates. It may include validation of affiliate data, ensuring compliance
 * with business rules, and coordination with other systems or databases.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckAddAffiliateFlowProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CheckAddAffiliateFlowProcessor.class);


    /**
     * Constructor for CheckAddAffiliateFlowProcessor.
     *
     * Initializes a new instance of the CheckAddAffiliateFlowProcessor class. This
     * constructor may throw an exception if an initialization failure occurs.
     *
     * @throws Exception if there is a problem during initialization.
     *
     * @AIGeneratedComment.
     */
    public CheckAddAffiliateFlowProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the delegate request using the provided context.
     *
     * This method uses the DelegateContext to perform specific business logic and returns
     * a DelegateResponse that encapsulates the result of the request processing. The
     * actual processing details are determined by the implementation of this method.
     *
     * @param ctx The context of the delegate request, containing necessary information
     *            for processing.
     * @return The response resulting from the processing of the delegate request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        String associateAffiliateWithPlan = null;
        try
        {
            associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                    "associateAffiliateWithPlan");
        }
        catch (SystemException e)
        {
            logger.info("Error while fetching the system parameter value");
            logger.error("Error occurred: " + e.getMessage());
        }
        boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
        if (isAssociateAffiliateWithPlan)
        {
            logger.info("Adding Affiliate with Plan");
            ctx.setOperationCode("addAffiliateWithPlan");
        }
        else
        {
            logger.info("Adding Affiliate without Plan");
            ctx.setOperationCode("addAffiliateWithoutPlan");
        }
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        if (response.getStatusMessage().contains("Duplicate Record"))
        {
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATEID_NOT_AVAILABLE);
        }
        logger.debug("Response:" + response.getStatusCode() + " >> " + response.getStatusMessage());
        return response;
    }
}
