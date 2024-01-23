/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.onetimecharge;

import com.alepo.se.crm.billing.model.ManualBilling;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchChargePolicyException;
import com.alepo.se.crm.pc.model.ChargePolicy;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.alepo.se.crm.pc.service.persistence.ChargePolicyUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class OneTimeChargeProcessor apply the One time charge on the subscriber
 */
@Component(service = RequestProcessorAbstract.class)
public class ApplyOneTimeChargeProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new OneTimeChargeProcessor.
     * 
     * @throws Exception the exception
     */
    public ApplyOneTimeChargeProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return applyOneTimeCharge(ctx);
    }


    /**
     * Accepts the delegate context and apply the One time charge on the subscriber.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse applyOneTimeCharge(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if (!(ctx.containsKey("Charge") || ctx.containsKey("ChargePolicyName")))
            {
                response.setStatusKey(ctx.getOperationCode(), "Mandatory Parameter Missing Charge or ChargePolicyName");
                return response;
            }
            Float totalcharge = (float) -1;
            if (ctx.containsKey("Charge"))
            {
                totalcharge = GetterUtil.getFloat((String) ctx.getValue("Charge"), 0);
                if (totalcharge < 0)
                {
                    throw new NumberFormatException();
                }
            }
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((String) ctx.getValue("subscriberId"));
            Long userId = subscriber.getSubscriberIndex();
            logger_.debug("userid:" + userId + "\ntotalCharge:" + totalcharge);
            if (!ctx.containsKey("ChargePolicyName"))
            {
                int GLCode = GetterUtil.getInteger((String) ctx.getValue("GLCode"), 0);
                addManualBilling(userId, GLCode, totalcharge, 0, 1, ctx, 4);
            }
            else
            {
                String chargeName = String.valueOf(ctx.getValue("ChargePolicyName"));
                ChargePolicy charge = ChargePolicyUtil.findByChargePolicyName(chargeName);
                if (totalcharge < 0)
                {
                    totalcharge = (float) charge.getCharge();
                }
                int ChargePolicyIndex = (int) charge.getChargePolicyIndex();
                TaxTypes taxtypes = TaxTypesLocalServiceUtil.getTaxTypes(Long.parseLong(String.valueOf(charge.getTaxPolicy())));
                // Main Charge
                ManualBilling manualBillingLog = addManualBilling(userId, charge.getGlcode(), totalcharge, ChargePolicyIndex, 1, ctx, 4);
                // Taxes
                Float taxOneCharge = (taxtypes.getTaxOneRate() * totalcharge) / 100;
                Float taxTwoCharge = (taxtypes.getTaxTwoRate() * totalcharge) / 100;
                Float taxThreeCharge = (taxtypes.getTaxThreeRate() * totalcharge) / 100;
                addManualBilling(userId, taxtypes.getTaxOneGlCode(), taxOneCharge, ChargePolicyIndex, -1, ctx, 4);
                addManualBilling(userId, taxtypes.getTaxTwoGlCode(), taxTwoCharge, ChargePolicyIndex, -1, ctx, 4);
                addManualBilling(userId, taxtypes.getTaxThreeGlCode(), taxThreeCharge, ChargePolicyIndex, -1, ctx, 4);
                if (ctx.containsKey("oldObject"))
                {
                    updateLogObject(manualBillingLog, ctx);
                }
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), "invalid charge");
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (NoSuchChargePolicyException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), "No such charge policy exist");
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), "No such tax policy exist");
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            logger_.debug(e);
        }
        return response;
    }


    private ManualBilling addManualBilling(Long userId, int Glcode, Float charge, int ChargePolicyIndex, int Status, DelegateContext ctx, int type)
    {
        try
        {
            if (charge > 0 && Status == -1 || Status == 1)
            {
                String Remark = "";
                if (ctx.containsKey("Remarks"))
                {
                    Remark = (String) ctx.getValue("Remarks");
                }
                ManualBilling manualbilling = ManualBillingLocalServiceUtil
                        .createManualBilling(CounterLocalServiceUtil.increment(ManualBilling.class.getName()));
                manualbilling.setUserIndex(userId);
                manualbilling.setChargeGlCode(Glcode);
                manualbilling.setCharge(charge);
                manualbilling.setRemark(Remark);
                manualbilling.setCreateDate(ctx.getDateStamp());
                if (ChargePolicyIndex > 0)
                {
                    manualbilling.setChargePolicyIndex(ChargePolicyIndex);
                }
                manualbilling.setStatus(Status);
                manualbilling.setType(type);
                return ManualBillingLocalServiceUtil.addManualBilling(manualbilling);
            }
        }
        catch (SystemException e)
        {
            logger_.warn(e.getMessage());
        }
        return null;
    }

    /**
     * updates oldObject and newObject present in the context which will gets inserted in operations history table.
     * 
     * @param ManualBilling the ManualBilling
     * @param DelegateContext the DelegateContext
     */
    private void updateLogObject(ManualBilling manualBillingLog, DelegateContext ctx)
    {
        if (ctx.containsKey("Remarks"))
        {
            ctx.setValue("operationComment", (String) ctx.getValue("Remarks"));
        }
        ctx.setValue("newObject", manualBillingLog);
        ctx.overRideOldObjectValue("oldObject", "");
    }
}