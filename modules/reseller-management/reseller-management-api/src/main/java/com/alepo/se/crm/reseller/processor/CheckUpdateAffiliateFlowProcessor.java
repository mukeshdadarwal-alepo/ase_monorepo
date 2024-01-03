package com.alepo.se.crm.reseller.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

public class CheckUpdateAffiliateFlowProcessor extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(CheckUpdateAffiliateFlowProcessor.class);
	
	public CheckUpdateAffiliateFlowProcessor() throws Exception {

		super(null, false);
	}
	
	@Override
	public DelegateResponse processRequest(DelegateContext ctx) 
	{
		String associateAffiliateWithPlan = null;
		try 
		{
			associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
		}
		catch (SystemException e) 
		{
			logger.info("Error while fetching the system parameter value");
			e.printStackTrace();
		}
		
        boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
        
        if(isAssociateAffiliateWithPlan)
        {
        	logger.info("Updating Affiliate with Plan");
        	ctx.setOperationCode("updateAffiliatesWithPlan");
        }
        else
        {
        	logger.info("Updating Affiliate without Plan");
        	ctx.setOperationCode("updateAffiliatesWithoutPlan");
        }
        
		DelegateResponse response = DelegateHandler.getInstance().process(ctx);
		logger.debug("Response:" + response.getStatusCode() + " >> " + response.getStatusMessage());

		return response;
	}
}


