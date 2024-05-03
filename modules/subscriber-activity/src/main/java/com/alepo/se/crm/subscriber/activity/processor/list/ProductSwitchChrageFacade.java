package com.alepo.se.crm.subscriber.activity.processor.list;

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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;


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
        try
        {
            long srcProductIndex = GetterUtil.getLong(ctx.getValue("sourcePlanIndex").toString());
            long destProductIndex = GetterUtil.getLong(ctx.getValue("destinationPlanIndex").toString());
            Plan destPlan = PlanLocalServiceUtil.getPlan(destProductIndex);
            String isPrepaid = Boolean.toString(BillingPolicyLocalServiceUtil.getBillingPolicy(destPlan.getBillingPolicyIndex()).getIsPrepaid());
            destPlanName = destPlan.getPlanName();
            _logger.debug("Destination plan name during product switching is : " + destPlanName);
            AccountsSwitchFees accountSwitchingFee = AccountsSwitchFeesLocalServiceUtil.getAccountSwithingFee(ctx.getKeyparamMap(),
                    (int) srcProductIndex, (int) destProductIndex, ctx.getOperationCode());
            if (accountSwitchingFee == null)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SWITCHING_POLICY_NOT_DEFINED);
                return response;
            }
            _logger.info("Applicable account product switching fee is : " + accountSwitchingFee);
            response.setValue("switchingCost", accountSwitchingFee.getCharge());
            response.setValue("chargeSetupFee", accountSwitchingFee.getServicesSetupFee());
            double[] fees = calculateServiceOptionFees(destProductIndex);
            // Structure of fees would be {setupFee, depositFee, perPeriodFee}
            response.setValue("setupFee", accountSwitchingFee.getServicesSetupFee() ? fees[0] : 0);
            response.setValue("depositFee", fees[1]);
            response.setValue("recurringFee", fees[2]);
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


    private double[] calculateServiceOptionFees(long destProductIndex) throws AlepoRollBackException, SystemException
    {
        double setupFee = 0;
        double depositFee = 0;
        double perPeriodFee = 0;
        List<Object> serviceOptionsList = ServiceOptionsLocalServiceUtil.getServiceOptionsAssociatedWithPlan(destProductIndex);
        for (Object serviceOptionObject : serviceOptionsList)
        {
            ServiceOptions serviceOption = (ServiceOptions) serviceOptionObject;
            ServiceOptionsFees serviceOptionSetupFee = ServiceOptionsFeesLocalServiceUtil
                    .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.SERVICE_SETUP_FEE);
            ServiceOptionsFees serviceOptionDepositFee = ServiceOptionsFeesLocalServiceUtil
                    .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.DEPOSIT_FEE);
            ServiceOptionsFees serviceOptionPerPeriodFee = ServiceOptionsFeesLocalServiceUtil
                    .findByServiceOptionAndFeeTypeGLCode(serviceOption.getServiceOptionIndex(), FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE);
            setupFee += serviceOptionSetupFee != null ? serviceOptionSetupFee.getFeeAmount() : 0;
            depositFee += serviceOptionDepositFee != null ? serviceOptionDepositFee.getFeeAmount() : 0;
            perPeriodFee += serviceOptionPerPeriodFee != null ? serviceOptionPerPeriodFee.getFeeAmount() : 0;
            _logger.debug("Added the fees for the service option name " + serviceOption.getServiceOptionName());
        }
        double[] serviceOptionFees = new double[]{setupFee, depositFee, perPeriodFee};
        return serviceOptionFees;
    }
}
