package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.pc.service.persistence.PaymentPromotionPolicyDetailUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class PaymentPromotionPolicyProcessor extends GenericEntityProcessor
{

    public PaymentPromotionPolicyProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = addEntityData(ctx, entity, true);
            PaymentPromotionPolicy promotionPolicyObj = (PaymentPromotionPolicy) ctx.getValue("entity");
            int promotionType = promotionPolicyObj.getPromotionType();
            if (promotionType == 1)
            {
                String[] minAmountArray = String.valueOf(ctx.getValue("minAmount")).split(",");
                String[] maxAmountArray = String.valueOf(ctx.getValue("maxAmount")).split(",");
                String[] cashBackAmountArray = String.valueOf(ctx.getValue("cashBackAmount")).split(",");
                String[] cashBackTypeArray = String.valueOf(ctx.getValue("cashbackType")).split(",");
                // Iterating over array of multiple
                for (int i = 0; i < minAmountArray.length; i++)
                {
                    addPromotionPolicyDetailForCashBack(promotionPolicyObj.getPromotionIndex(), minAmountArray[i], maxAmountArray[i],
                            cashBackAmountArray[i], cashBackTypeArray[i]);
                }
            }
            else if (promotionType == 2)
            {
                String amount = String.valueOf(ctx.getValue("amountForReawardPoint"));
                String rewardPoint = String.valueOf(ctx.getValue("rewardPoint"));
                addPromotionPolicyDetailForRewardPoints(promotionPolicyObj.getPromotionIndex(), amount, rewardPoint);
            }
            return delegateResponse;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, systemException,
                    systemException.getMessage());
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }


    private void addPromotionPolicyDetailForRewardPoints(long promotionIndex, String amount, String rewardPoint) throws SystemException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = PaymentPromotionPolicyDetailUtil
                .create(CounterLocalServiceUtil.increment(PaymentPromotionPolicyDetail.class.getName()));
        paymentPromotionPolicyDetail.setPromotionIndex(promotionIndex);
        paymentPromotionPolicyDetail.setMinAmount(GetterUtil.getDouble(amount));
        paymentPromotionPolicyDetail.setRewardPoints(GetterUtil.getInteger(rewardPoint));
        PaymentPromotionPolicyDetailLocalServiceUtil.addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    private void addPromotionPolicyDetailForCashBack(long promotionIndex, String minAmount, String maxAmount, String cashBackAmount, String cashBack)
            throws SystemException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = PaymentPromotionPolicyDetailUtil
                .create(CounterLocalServiceUtil.increment(PaymentPromotionPolicyDetail.class.getName()));
        paymentPromotionPolicyDetail.setPromotionIndex(promotionIndex);
        paymentPromotionPolicyDetail.setMinAmount(GetterUtil.getDouble(minAmount));
        paymentPromotionPolicyDetail.setMaxAmount(GetterUtil.getDouble(maxAmount));
        boolean isFlatCashback = isFlatCashback(cashBack);
        if (isFlatCashback)
        {
            paymentPromotionPolicyDetail.setCashback(GetterUtil.getDouble(cashBackAmount));
            paymentPromotionPolicyDetail.setCashbackType(GetterUtil.getInteger(cashBack));
        }
        else
        {
            paymentPromotionPolicyDetail.setCashback(GetterUtil.getDouble(cashBackAmount));
            paymentPromotionPolicyDetail.setCashbackType(GetterUtil.getInteger(cashBack));
        }
        PaymentPromotionPolicyDetailLocalServiceUtil.addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    private boolean isFlatCashback(String cashbackType)
    {
        boolean isFlatCashback = false;
        if (cashbackType.equalsIgnoreCase("1"))
        {
            isFlatCashback = true;
        }
        return isFlatCashback;
    }


    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = updateData(ctx, entityClass);
            PaymentPromotionPolicy promotionPolicyObj = (PaymentPromotionPolicy) ctx.getValue("entity");
            int promotionType = promotionPolicyObj.getPromotionType();
            PaymentPromotionPolicyDetailLocalServiceUtil.deletePaymentPromotionPolicyDetailByPromotionIndex(promotionPolicyObj.getPromotionIndex());
            if (promotionType == 1)
            {
                String[] minAmountArray = String.valueOf(ctx.getValue("minAmount")).split(",");
                String[] maxAmountArray = String.valueOf(ctx.getValue("maxAmount")).split(",");
                String[] cashBackAmountArray = String.valueOf(ctx.getValue("cashBackAmount")).split(",");
                String[] cashBackTypeArray = String.valueOf(ctx.getValue("cashbackType")).split(",");
                // Iterating over array of multiple
                for (int i = 0; i < minAmountArray.length; i++)
                {
                    addPromotionPolicyDetailForCashBack(promotionPolicyObj.getPromotionIndex(), minAmountArray[i], maxAmountArray[i],
                            cashBackAmountArray[i], cashBackTypeArray[i]);
                }
            }
            else if (promotionType == 2)
            {
                String amount = String.valueOf(ctx.getValue("amountForReawardPoint"));
                String rewardPoint = String.valueOf(ctx.getValue("rewardPoint"));
                addPromotionPolicyDetailForRewardPoints(promotionPolicyObj.getPromotionIndex(), amount, rewardPoint);
            }
            return delegateResponse;
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }


    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = new DelegateResponse();
            delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
            deleteData(ctx, entityClass);
            PaymentPromotionPolicyDetailLocalServiceUtil
                    .deletePaymentPromotionPolicyDetailByPromotionIndex(GetterUtil.getInteger(String.valueOf(ctx.getValue("primaryKey"))));
            return delegateResponse;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, systemException,
                    systemException.getMessage());
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }
}
