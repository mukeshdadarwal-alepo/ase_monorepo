package com.alepo.se.crm.subscriber.activity.porcessor.list;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.constants.FeesTypeGLCodeConstant;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchAccountsSwitchFeesException;
import com.alepo.product.ase.model.AccountsSwitchFees;
import com.alepo.product.ase.model.Plan;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServiceOptionsFees;
import com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.product.ase.service.BillingPolicyLocalServiceUtil;
import com.alepo.product.ase.service.PlanLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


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
