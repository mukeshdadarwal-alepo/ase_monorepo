/*
 * Alepo Copyright
 */
package com.alepo.product.ase.processor;

import com.alepo.delegate.processor.base.RatingErrorKeys;
import com.alepo.product.ase.model.TieredTariff;
import com.alepo.product.ase.service.TieredTariffLocalServiceUtil;
import com.alepo.product.ase.utils.RatingChargingUtils;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class TieredTariffProcessor overrides add and update method to set conversion of data into lowest unit.
 * 
 */
public class TieredTariffProcessor extends GenericEntityProcessor
{

    /**
     * Instantiates a new tiered tariff processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public TieredTariffProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /*
     * Converts the data into lowest unit and then add tier (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.GenericEntityRequest#processCreate(com.alepo.
     * delegate.handler.DelegateContext, java.lang.Class)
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


    /*
     * Converts the data into lowest unit and then update tier (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.GenericEntityRequest#processUpdate(com.alepo.
     * delegate.handler.DelegateContext, java.lang.Class)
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
