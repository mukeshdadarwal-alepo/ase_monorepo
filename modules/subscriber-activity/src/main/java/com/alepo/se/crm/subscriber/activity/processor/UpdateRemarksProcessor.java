package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.model.DispatchOrder;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.DispatchOrderLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
/**
 * Processor class for updating remarks associated with airtime reversals or dispatch
 * orders.
 */
public class UpdateRemarksProcessor extends RequestProcessorAbstract
{

    /**
     * Default constructor for UpdateRemarksProcessor.
     * 
     * @throws Alepo Custom Exception if there is an error in the construction process
     */
    public UpdateRemarksProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the given request and updates remarks accordingly.
     *
     * @param ctx DelegateContext containing request data
     * @return DelegateResponse indicating success or failure
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return ctx.containsKey("AIRTIMEREVERSALINDEX") ? updateAirtimeReversalRemarks(ctx) : updateDispatchOrderRemarks(ctx);
    }


    /**
     * Updates the remark for a specific AirtimeReversal entry based on request context.
     *
     * @param ctx DelegateContext containing request data for the airtime reversal
     * @return DelegateResponse indicating success or failure of the operation
     */
    private DelegateResponse updateAirtimeReversalRemarks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        String dispatchOrderIndex = ctx.getStringValue("dispatchOrderIndex");
        String reversalIndex = ctx.getStringValue("AIRTIMEREVERSALINDEX");
        try
        {
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(Long.valueOf(dispatchOrderIndex));
            AirtimeReversals airtimeReversals = AirtimeReversalsLocalServiceUtil.getAirtimeReversals(Long.valueOf(reversalIndex));
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(airtimeReversals.getDebitedFrom());
            String userName = getCustomerFullName(airtimeReversals.getDebitedFrom());
            airtimeReversals.setRemark(
                    "Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " credited back to " + affiliates.getUserIndex()
                            + " (" + affiliates.getAffiliateName() + ") from " + subscriber.getSubscriberId() + " (" + userName + ").");
            logger_.info("Remark set for Airtime Reversal Index " + airtimeReversals.getAirtimeReversalIndex() + ": " + airtimeReversals.getRemark());
            AirtimeReversalsLocalServiceUtil.updateAirtimeReversals(airtimeReversals);
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_AIRTIME_REVERSAL_REMARK, reversalIndex);
        }
        return delegateResponse;
    }


    /**
     * Updates the remark for a specific DispatchOrder entry based on request context.
     *
     * @param ctx DelegateContext containing request data for the dispatch order
     * @return DelegateResponse indicating success or failure of the operation
     */
    private DelegateResponse updateDispatchOrderRemarks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        Long userIndex = Long.valueOf(ctx.getValue("subscriberIndex").toString());
        String dispatchOrderIndex = ctx.getValue("dispatchOrderIndex").toString();
        try
        {
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(Long.valueOf(dispatchOrderIndex));
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            if (userIndex == 0 || userIndex == null)
            {
                dispatchOrder.setRemark("Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " transferred to "
                        + ctx.getStringValue("customerName") + " from " + affiliates.getUserIndex() + " (" + affiliates.getAffiliateName() + ").");
            }
            else
            {
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
                String userName = getCustomerFullName(userIndex);
                dispatchOrder.setRemark(
                        "Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " credited to " + subscriber.getSubscriberId()
                                + " (" + userName + ") from " + affiliates.getUserIndex() + " (" + affiliates.getAffiliateName() + ").");
            }
            logger_.info("Remark set for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + ": " + dispatchOrder.getRemark());
            DispatchOrderLocalServiceUtil.updateDispatchOrder(dispatchOrder);
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_DISPATCH_ORDER_REMARK, dispatchOrderIndex);
        }
        return delegateResponse;
    }


    /**
     * Constructs the full name of a subscriber from their details.
     *
     * @param subscriberIndex The ID of the subscriber
     * @return A string representing the full name of the subscriber
     * @throws PortalException when retrieving subscriber details fails
     */
    private String getCustomerFullName(Long subscriberIndex) throws PortalException
    {
        SubscriberDetail userDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        return Stream.of(userDetail.getFirstName(), userDetail.getMiddleName(), userDetail.getLastName()).filter(StringUtils::isNotBlank)
                .collect(Collectors.joining(" "));
    }
}
