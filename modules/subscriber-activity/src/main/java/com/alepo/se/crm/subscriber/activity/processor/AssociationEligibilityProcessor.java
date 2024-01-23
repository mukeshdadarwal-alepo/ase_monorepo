package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberHierarchyLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


@Component(service = RequestProcessorAbstract.class)
public class AssociationEligibilityProcessor extends RequestProcessorAbstract
{

    private static final String FALSE = "false";
    private static final String TRUE = "true";
    private final static Log logger = LogFactoryUtil.getLog(AssociationEligibilityProcessor.class);


    public AssociationEligibilityProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            if (TRUE.equals(ctx.getValue("isAssociate")))
            {
                validateAssociation(ctx, delegateResponse);
            }
            else if (FALSE.equals(ctx.getValue("isAssociate")))
            {
                validateDissociation(ctx, delegateResponse);
            }
        }
        catch (NumberFormatException | SystemException | PortalException e)
        {
            logger.error("Some error occured while validating for eligibility" + e);
        }
        return delegateResponse;
    }


    private void validateDissociation(DelegateContext ctx, DelegateResponse delegateResponse) throws PortalException, SystemException
    {
        if (ctx.containsKey("subscriberIndex"))
        {
            long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
            List<SubscriberHierarchy> children = SubscriberHierarchyLocalServiceUtil.findByParentSubscriberIndex(subscriberIndex);
            logger.info("Total children:" + children.size());
            if (children.size() > 0)
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_DISSOCIATE);
            }
        }
        else
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex");
    }


    private void validateAssociation(DelegateContext ctx, DelegateResponse delegateResponse)
            throws NoSuchSubscriberException, PortalException, SystemException
    {
        String customerHierarchyControlValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                "CustomerHierarchyControl");
        if (ctx.containsKey("paymentResponsible") && ctx.containsKey("mbrUserIndex") && ctx.containsKey("isAssociate"))
        {
            String contextPaymentResponsibleValue = ctx.getStringValue("paymentResponsible");
            long mbrUserIndex = Long.parseLong(ctx.getStringValue("mbrUserIndex"));
            SubscriberDetail parentSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(mbrUserIndex);
            boolean parentPaymentResponsibleValue = parentSubscriberDetail.getPaymentResponsible();
            switch (customerHierarchyControlValue)
            {
                case "1" :
                    if (parentPaymentResponsibleValue == false && FALSE.equalsIgnoreCase(contextPaymentResponsibleValue))
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(),
                                SubscriberActivityErrorKeys.KEY_FAILED_TO_ASSOCIATE_FOR_CUSTOMERHIERARCHYVALUE_ONE);
                    }
                    break;
                case "2" :
                    if (parentPaymentResponsibleValue == false)
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(),
                                SubscriberActivityErrorKeys.KEY_FAILED_TO_ASSOCIATE_FOR_CUSTOMERHIERARCHYVALUE_TWO);
                    }
                    break;
                default :
                    if (ctx.containsKey("subscriberID"))
                    {
                        logger.error("Failed to validate for " + ctx.getStringValue("subscriberId")
                                + ", wrong payment responsible value selected for parent and child ");
                    }
                    else
                    {
                        logger.error("Failed to validate, wrong payment responsible value selected for parent and child ");
                    }
            }
        }
        else
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                    "[isAssociate/paymentResponsible/mbrUserIndex]");
    }
}