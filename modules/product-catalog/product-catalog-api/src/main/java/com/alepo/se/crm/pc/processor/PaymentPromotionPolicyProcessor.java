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


/**
 * Processes payment promotion policies within the system.
 *
 * This class extends GenericEntityProcessor to provide specific implementations for
 * handling payment-related promotion policies, such as cashback and reward points. It is
 * responsible for managing the lifecycle of promotion policies and ensuring they are
 * applied correctly during payment transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PaymentPromotionPolicyProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new PaymentPromotionPolicyProcessor with the specified configuration
     * parameter. This constructor initializes the processor with the necessary
     * configuration to handle payment promotion policies.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException if there is an issue with the provided configuration
     *             parameter.
     *
     * @AIGeneratedComment.
     */
    public PaymentPromotionPolicyProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of a new entity of the specified class within the given
     * delegate context. This method encapsulates the business logic required to create
     * the entity and ensures that all data constraints and business rules are adhered to
     * during the creation process.
     *
     * @param ctx The delegate context in which the entity should be created.
     * @param entity The class of the entity to be created.
     * @throws AlepoCustomException if a custom exception is encountered during the
     *             creation process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds the details of a reward points promotion policy to an existing promotion based
     * on specified parameters. This method is used internally to manage the promotion
     * policies related to reward points within the system.
     *
     * @param promotionIndex The index or identifier of the promotion to which the reward
     *            points policy will be added.
     * @param amount The amount for which the reward points are applicable.
     * @param rewardPoint The number of reward points to be given.
     * @throws SystemException if there is an error in adding the promotion policy detail.
     *
     * @AIGeneratedComment.
     */
    private void addPromotionPolicyDetailForRewardPoints(long promotionIndex, String amount, String rewardPoint) throws SystemException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = PaymentPromotionPolicyDetailUtil
                .create(CounterLocalServiceUtil.increment(PaymentPromotionPolicyDetail.class.getName()));
        paymentPromotionPolicyDetail.setPromotionIndex(promotionIndex);
        paymentPromotionPolicyDetail.setMinAmount(GetterUtil.getDouble(amount));
        paymentPromotionPolicyDetail.setRewardPoints(GetterUtil.getInteger(rewardPoint));
        PaymentPromotionPolicyDetailLocalServiceUtil.addPaymentPromotionPolicyDetail(paymentPromotionPolicyDetail);
    }


    /**
     * Adds the details of a cashback promotion policy to an existing promotion based on
     * specified parameters. This method is used internally to manage the promotion
     * policies related to cashback within the system.
     *
     * @param promotionIndex The index or identifier of the promotion to which the
     *            cashback policy will be added.
     * @param minAmount The minimum amount for which the cashback is applicable.
     * @param maxAmount The maximum amount for which the cashback is applicable.
     * @param cashBackAmount The amount of cashback to be given.
     * @param cashBack The type of cashback (e.g., flat or percentage).
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines if the given cashback type represents a flat cashback. A flat cashback
     * is typically a fixed amount returned to the customer, as opposed to a percentage.
     *
     * @param cashbackType The type of cashback to evaluate.
     * @return True if the cashbackType indicates a flat cashback, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isFlatCashback(String cashbackType)
    {
        boolean isFlatCashback = false;
        if (cashbackType.equalsIgnoreCase("1"))
        {
            isFlatCashback = true;
        }
        return isFlatCashback;
    }


    /**
     * Processes the update of an entity of the specified class within the given delegate
     * context. This method encapsulates the business logic required to update the entity
     * and ensures that all data constraints and business rules are maintained.
     *
     * @param ctx The delegate context in which the entity update should occur.
     * @param entityClass The class of the entity to be updated.
     * @throws AlepoCustomException if a custom exception is encountered during the update
     *             process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the deletion of an entity of the specified class within the given
     * delegate context. It handles any custom logic required for the deletion operation
     * and ensures consistency across the system.
     *
     * @param ctx The delegate context in which the entity should be deleted.
     * @param entityClass The class of the entity to be deleted.
     * @throws AlepoCustomException if there is any custom exception encountered during
     *             the deletion process.
     *
     * @AIGeneratedComment.
     */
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
