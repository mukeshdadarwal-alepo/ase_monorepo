package com.alepo.se.crm.subscriber.activity.porcessor.list;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.FeesTypeGLCodeConstant;
import com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public class ProductSwitchChrageFacade
{

    private static Log _logger = LogFactoryUtil.getLog(GetProductSwitchingChargeProcessor.class.getName());
    final private String operation;

    public ProductSwitchChrageFacade(String operationCode)
    {
        this.operation = operationCode;
    }


    public DelegateResponse getProductSwitchingCharge(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        String destPlanName = "";
        String isPrepaid = "";
        try
        {
            long productIndex = PlanLocalServiceUtil.getPlan(GetterUtil.getLong(ctx.getValue("sourcePlanIndex").toString())).getPlanIndex();
            long destProductIndex = PlanLocalServiceUtil.getPlan(GetterUtil.getLong(ctx.getValue("destinationPlanIndex").toString())).getPlanIndex();
            Plan destPlan = PlanLocalServiceUtil.getPlan((long) destProductIndex);
            destPlanName = destPlan.getPlanName();
            isPrepaid = Boolean.toString(BillingPolicyLocalServiceUtil.getBillingPolicy(destPlan.getBillingPolicyIndex()).getIsPrepaid());
            _logger.debug("Destination plan is :" + destPlanName);
            AccountsSwitchFees accountSwithingFee = AccountsSwitchFeesLocalServiceUtil.getAccountSwithingFee(ctx.getKeyparamMap(), (int) productIndex,
                    (int) destProductIndex, ctx.getOperationCode());
            response.setValue("switchingCost", accountSwithingFee.getCharge());
            response.setValue("chargeSetupFee", accountSwithingFee.getServicesSetupFee());
            _logger.debug("AccountsSwitch Policy is : " + accountSwithingFee);
            /**
             * 
             */
            double setupFee = 0;
            double depositFee = 0;
            double perPeriodFee = 0;
            List<Object> serviceOptionsList = ServiceOptionsLocalServiceUtil.getServiceOptionsAssociatedWithPlan(destProductIndex);
            for (Object serviceOptionOject : serviceOptionsList)
            {
                ServiceOptions serviceOption = (ServiceOptions) serviceOptionOject;
                _logger.debug("serviceOption is : " + serviceOption);
                // If the flag is enabled in accountSwithing policy then SetupFee will be
                // applied
                ServiceOptionsFees serviceOptionSetupFee = ServiceOptionsFeesLocalServiceUtil
                        .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.SERVICE_SETUP_FEE);
                ServiceOptionsFees serviceOptionDepositFee = ServiceOptionsFeesLocalServiceUtil
                        .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.DEPOSIT_FEE);
                ServiceOptionsFees serviceOptionPerPeriodFee = ServiceOptionsFeesLocalServiceUtil
                        .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE);
                setupFee += serviceOptionSetupFee.getFeeAmount();
                depositFee += serviceOptionDepositFee.getFeeAmount();
                perPeriodFee += serviceOptionPerPeriodFee.getFeeAmount();
            }
            if (accountSwithingFee.getServicesSetupFee())
            {
                response.setValue("setupFee", setupFee);
            }
            else
            {
                response.setValue("setupFee", 0);
            }
            response.setValue("depositFee", depositFee);
            response.setValue("recurringFee", perPeriodFee);
            response.setValue("isPrepaid", isPrepaid);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (NoSuchAccountsSwitchFeesException e)
        {
            _logger.trace("No Accounts SwitchFees found " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SWITCHING_POLICY_NOT_DEFINED);
        }
        catch (PortalException e)
        {
            _logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_SWITCHING_CHARGE, destPlanName);
        }
        catch (SystemException e)
        {
            _logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_SWITCHING_CHARGE, destPlanName);
        }
        catch (AlepoRollBackException e)
        {
            _logger.error(e);
            response.setStatus(new AlepoCustomException(e));
        }
        return response;
    }
}
