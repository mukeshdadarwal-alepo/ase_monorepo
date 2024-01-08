package com.alepo.se.crm.subscriber.activity.processor;

import org.apache.commons.lang.StringUtils;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.AirtimeReversals;
import com.alepo.product.ase.model.DispatchOrder;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.AirtimeReversalsLocalServiceUtil;
import com.alepo.product.ase.service.DispatchOrderLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


/**
 * The class UpdateRemarksProcessor updates the remarks section
 */
public class UpdateRemarksProcessor extends RequestProcessor
{

    public UpdateRemarksProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        if (ctx.containsKey("AIRTIMEREVERSALINDEX"))
        {
            return updateAirtimeReversalRemarks(ctx);
        }
        else
        {
            return updateDispatchOrdeRemarks(ctx);
        }
    }


    private DelegateResponse updateAirtimeReversalRemarks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        String dispatchOrderIndex = ctx.getStringValue("dispatchOrderIndex");
        String reversalIndex = ctx.getStringValue("AIRTIMEREVERSALINDEX");
        try
        {
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(Long.valueOf(dispatchOrderIndex));
            AirtimeReversals airtimereversals = AirtimeReversalsLocalServiceUtil.getAirtimeReversals(Long.valueOf(reversalIndex));
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            Subscriber customerid = SubscriberLocalServiceUtil.getSubscriber(airtimereversals.getDebitedFrom());
            SubscriberDetail customer = SubscriberDetailLocalServiceUtil.getSubscriberDetail(airtimereversals.getDebitedFrom());
            String customername = customer.getFirstName();
            if (!StringUtils.isBlank(customer.getMiddleName()))
            {
                customername += " " + customer.getMiddleName();
            }
            if (!StringUtils.isBlank(customer.getLastName()))
            {
                customername += " " + customer.getLastName();
            }
            airtimereversals.setRemark(
                    "Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " credited back to " + affiliates.getUserIndex()
                            + " (" + affiliates.getAffiliateName() + ") from " + customerid.getSubscriberId() + " (" + customername + ").");
            logger_.info("Remark set for Airtime Reversal Index " + airtimereversals.getAirtimeReversalIndex() + ": " + airtimereversals.getRemark());
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_AIRTIME_REVERSAL_REMARK, reversalIndex);
        }
        return delegateResponse;
    }


    private DelegateResponse updateDispatchOrdeRemarks(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        String userIndex = ctx.getStringValue("subscriberIndex");
        String dispatchOrderIndex = ctx.getStringValue("dispatchOrderIndex");
        try
        {
            DispatchOrder dispatchOrder = DispatchOrderLocalServiceUtil.getDispatchOrder(Long.valueOf(dispatchOrderIndex));
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(dispatchOrder.getAffiliateIndex());
            Long uIndex = Long.valueOf(userIndex);
            if (uIndex == 0 || uIndex == null)
            {
                dispatchOrder.setRemark("Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " transferred to "
                        + ctx.getStringValue("customerName") + " from " + affiliates.getUserIndex() + " (" + affiliates.getAffiliateName() + ").");
            }
            else
            {
                Subscriber userid = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(userIndex));
                SubscriberDetail user = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.valueOf(userIndex));
                String username = user.getFirstName();
                if (!(StringUtils.isBlank(user.getMiddleName())))
                {
                    username += " " + user.getMiddleName();
                }
                if (!(StringUtils.isBlank(user.getLastName())))
                {
                    username += " " + user.getLastName();
                }
                dispatchOrder.setRemark(
                        "Inventory for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + " credited to " + userid.getSubscriberId() + " ("
                                + username + ") from " + affiliates.getUserIndex() + " (" + affiliates.getAffiliateName() + ").");
            }
            logger_.info("Remark set for Dispatch Order Index " + dispatchOrder.getDispatchOrderIndex() + ": " + dispatchOrder.getRemark());
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_UPDATE_DISPATCH_ORDER_REMARK, dispatchOrderIndex);
        }
        return delegateResponse;
    }
}
