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
 * Handles the processing of updating remarks for various transactions in the system.
 *
 * This class extends the RequestProcessorAbstract and is designed to manage the remark
 * update logic for different types of requests such as dispatch orders and airtime
 * reversals. It encapsulates the business rules and workflows required to update remarks
 * appropriately within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class UpdateRemarksProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for the UpdateRemarksProcessor class. Initializes a new instance of the
     * processor which is responsible for updating remarks. This may involve setting up
     * necessary resources or performing initial checks.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public UpdateRemarksProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request and returns a response based on the context provided.
     * This method serves as an entry point for handling various types of requests that
     * require delegate processing, such as updating remarks or handling dispatch orders.
     *
     * @param ctx The DelegateContext object containing all necessary information to
     *            process the request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return ctx.containsKey("AIRTIMEREVERSALINDEX") ? updateAirtimeReversalRemarks(ctx) : updateDispatchOrderRemarks(ctx);
    }


    /**
     * Updates the remarks for an airtime reversal transaction within the delegate
     * context. This method processes the context to modify the remarks based on the
     * reversal transaction details, ensuring that the updated remarks reflect the
     * reversal accurately.
     *
     * @param ctx The delegate context with details of the airtime reversal transaction.
     * @return A DelegateResponse with the outcome of the remarks update.
     *
     * @AIGeneratedComment.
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
     * Updates the remarks associated with a dispatch order within the delegate context.
     * This method takes the current delegate context and applies changes to the dispatch
     * order's remarks as per the business rules defined for order updates.
     *
     * @param ctx The delegate context that contains information about the current state
     *            and data required for processing.
     * @return A DelegateResponse containing the result of the update operation.
     *
     * @AIGeneratedComment.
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
     * Retrieves the full name of a customer based on the provided subscriber index. This
     * method queries the customer database using the subscriber index to find the
     * customer's full name.
     *
     * @param subscriberIndex The unique index of the subscriber whose full name is to be
     *            retrieved.
     * @return The full name of the customer as a String.
     * @throws PortalException if the subscriber index is not found or if there is a
     *             problem accessing the database.
     *
     * @AIGeneratedComment.
     */
    private String getCustomerFullName(Long subscriberIndex) throws PortalException
    {
        SubscriberDetail userDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        return Stream.of(userDetail.getFirstName(), userDetail.getMiddleName(), userDetail.getLastName()).filter(StringUtils::isNotBlank)
                .collect(Collectors.joining(" "));
    }
}
