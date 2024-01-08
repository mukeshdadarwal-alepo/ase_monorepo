package com.alepo.se.crm.subscriber.activity.listener.operations;

import java.util.Arrays;
import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.listener.DelegatePreOperationListener;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.processor.AffiliateHierarchyCollaborator;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


public class ValidateAffilateOperationsAgainstSubscriberListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(ValidateAffilateOperationsAgainstSubscriberListener.class);

    @Override
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (ctx.containsKey("isMposRequest") && ctx.containsKey("affiliateIndex")
                    && (ctx.containsKey("subscriberIndex") || ctx.containsKey("subscriberId")))
            {
                long subscriberAffiliateIndex = 0l;
                SubscriberDetail subscriberDetail = null;
                if (ctx.containsKey("subscriberIndex"))
                {
                    subscriberDetail = SubscriberDetailLocalServiceUtil
                            .getSubscriberDetail(GetterUtil.getLong(ctx.getStringValue("subscriberIndex")));
                    subscriberAffiliateIndex = subscriberDetail.getAffiliateIndex();
                }
                else if (ctx.containsKey("subscriberId"))
                {
                    subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetails(ctx.getStringValue("subscriberId"));
                    subscriberAffiliateIndex = subscriberDetail.getAffiliateIndex();
                    ctx.setValue("subscriberIndex", subscriberDetail.getUserIndex());
                }
                if (subscriberAffiliateIndex == GetterUtil.getLong(ctx.getStringValue("affiliateIndex")))
                {
                    return;
                }
                
                Affiliates checkAffiliateType = AffiliatesLocalServiceUtil.getAffiliates(Long.valueOf(ctx.getStringValue("affiliateIndex")));
				boolean checkOperation = (ctx.getOperationCode().equals("fetchSubscriber"));
				if (checkOperation && checkAffiliateType.getPartnerType() == 1) 
				{
					return;		
				}
                
                String affiliateIndexes = AffiliateHierarchyCollaborator.extractChilds(ctx.getStringValue("affiliateIndex"));
                logger.info("Affiliates hierarchy contains " + affiliateIndexes);
                affiliateIndexes = affiliateIndexes.replaceFirst("\\(", "");
                affiliateIndexes = affiliateIndexes.replaceFirst("\\)", "");
                String[] affiliateIndex = affiliateIndexes.split(",");
                List<String> affIndexlist = Arrays.asList(affiliateIndex);
                if (affIndexlist.contains(String.valueOf(subscriberAffiliateIndex)))
                {
                    return;
                }
                else
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OPERATION);
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            e.printStackTrace();
        }
    }


    /**
     * Registers the listeners.
     */
    public void registerListeners()
    {
        logger.debug("ValidateAffilateOperationsAgainstSubscriberListener called");
        DelegateHandler.getInstance().registerPreListener(this);
    }
}
