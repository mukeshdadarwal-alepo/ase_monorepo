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


@Component(service = RequestProcessorAbstract.class)
public class CheckAddAffiliateFlowProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CheckAddAffiliateFlowProcessor.class);


    public CheckAddAffiliateFlowProcessor() throws Exception
    {
        super(null, false);
    }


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
