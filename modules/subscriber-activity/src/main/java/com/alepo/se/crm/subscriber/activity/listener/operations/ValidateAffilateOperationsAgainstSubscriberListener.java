package com.alepo.se.crm.subscriber.activity.listener.operations;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.processor.AffiliateHierarchyCollaborator;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = DelegatePreOperationListener.class)
public class ValidateAffilateOperationsAgainstSubscriberListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(ValidateAffilateOperationsAgainstSubscriberListener.class);
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("ValidateAffilateOperationsAgainstSubscriberListener.activate()");
        _delegateHandlerService.registerPreListener(this);
    }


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
                if (checkAffiliateType.getPartnerType() == 1)
                {
                    logger.info("For internal affiliates, all operations are allowed.");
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
            logger.error("Error occurred: " + e.getMessage());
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
