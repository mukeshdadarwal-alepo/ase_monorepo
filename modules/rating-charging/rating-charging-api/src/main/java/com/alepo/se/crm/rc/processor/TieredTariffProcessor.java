package com.alepo.se.crm.rc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.TieredTariff;
import com.alepo.se.crm.rc.service.TieredTariffLocalServiceUtil;
import com.alepo.se.crm.rc.utils.RatingChargingUtils;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The TieredTariffProcessor class is responsible for processing tiered tariffs. It
 * extends the GenericEntityProcessor to provide specific implementations for handling
 * tariff-related operations, such as creating and updating tariff structures based on
 * defined tiers and rates.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class TieredTariffProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new TieredTariffProcessor with the given configuration parameter. This
     * constructor initializes the processor with the necessary settings that will dictate
     * its behavior during tariff processing operations.
     *
     * @param configurationParam A string containing configuration data used to initialize
     *            the processor.
     * @throws AlepoCustomException if an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public TieredTariffProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the create operation for an entity within a given delegate context. This
     * method is responsible for implementing the logic required to create a new instance
     * of the specified entity type within the system, ensuring it adheres to the business
     * rules and constraints defined in the delegate context.
     *
     * @param ctx The delegate context in which the entity creation operation is
     *            performed.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse object containing the result of the creation operation.
     * @throws AlepoCustomException if an error occurs during the creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            TieredTariff tieredTariff = (TieredTariff) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            tieredTariff.setTieredTariffIndex(CounterLocalServiceUtil.increment(TieredTariff.class.getName()));
            double quota = RatingChargingUtils.convertQuota(tieredTariff.getTier(), tieredTariff.getTierUnit());
            tieredTariff.setTier(quota);
            ctx.setValue("tier", quota);
            super.processUniqueCheck(ctx, entity);
            TieredTariffLocalServiceUtil.addTieredTariff(tieredTariff);
            response.setValue("entity", tieredTariff);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException exception)
        {
            logger_.trace(exception);
            logger_.error(exception.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_TIEREDTARIFF, exception);
        }
        catch (ClassNotFoundException exception)
        {
            logger_.trace(exception);
            logger_.error(exception.getMessage());
            logger_.debug("Class Not Found : " + exception.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_TIEREDTARIFF, exception);
        }
        catch (AlepoCustomException exception)
        {
            throw exception;
        }
        catch (Exception exception)
        {
            logger_.trace(exception);
            logger_.error(exception.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_TIEREDTARIFF, exception);
        }
        return response;
    }


    /**
     * Processes the update operation for an entity within a given delegate context. This
     * method handles the business logic associated with updating the specified entity. It
     * ensures that the entity is updated in accordance with the rules and data integrity
     * defined in the delegate context.
     *
     * @param ctx The delegate context in which the entity update operation is performed.
     * @param entity The class of the entity that is being updated.
     * @return A DelegateResponse object containing the result of the update operation.
     * @throws AlepoCustomException if an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            TieredTariff tieredTariff = (TieredTariff) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            double quota = RatingChargingUtils.convertQuota(tieredTariff.getTier(), tieredTariff.getTierUnit());
            tieredTariff.setTier(quota);
            TieredTariffLocalServiceUtil.updateTieredTariff(tieredTariff);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException exception)
        {
            logger_.trace(exception);
            logger_.error(exception.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_TIEREDTARIFF, exception);
        }
        catch (ClassNotFoundException exception)
        {
            logger_.trace(exception);
            logger_.error(exception.getMessage());
            logger_.debug("Class Not Found : " + exception.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_TIEREDTARIFF, exception);
        }
        return response;
    }
}