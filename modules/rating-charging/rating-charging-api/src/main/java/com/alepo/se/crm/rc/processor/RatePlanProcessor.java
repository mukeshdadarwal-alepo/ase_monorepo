package com.alepo.se.crm.rc.processor;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;
import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_UNKNOWN_ERROR;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.RatePlanPeriodLocalServiceUtil;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The RatePlanProcessor class is responsible for processing rate plan entities. It
 * extends the GenericEntityProcessor to provide specific business logic for handling rate
 * plans, including creation, update, and validation of rate plan data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RatePlanProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a RatePlanProcessor with the specified configuration parameter. This
     * constructor initializes the processor with necessary configuration to handle rate
     * plan operations.
     *
     * @param configurationParam A configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If the processor cannot be properly initialized with
     *             the given configuration.
     *
     * @AIGeneratedComment.
     */
    public RatePlanProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Initiates the creation process of an entity using the provided delegate context.
     * This method is responsible for orchestrating the creation logic, including
     * validation and persistence.
     *
     * @param ctx The delegate context containing the data for the entity creation.
     * @param entity The class of the entity that is to be created.
     * @return A DelegateResponse signaling the result of the creation process.
     * @throws AlepoCustomException If an exception is encountered during entity creation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            RatePlan rateplanPeriodEntity = (RatePlan) entityImplObj;
            if (isGeneratePrimaryKey())
            {
                rateplanPeriodEntity.setPrimaryKey(CounterLocalServiceUtil.increment(entity.getName()));
            }
            RatePlanLocalServiceUtil.addRatePlan(rateplanPeriodEntity);
            RatePlan ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(ctx.getValue("name").toString());
            int ratingMethodIndex = ratePlanObj.getRatingMethod();
            logger_.info("Rating method is : " + ratingMethodIndex);
            if (ratingMethodIndex == 0 || ratingMethodIndex == 1)
            {
                response.setValue(StringPoolExt.ENTITY, ratePlanObj);
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            else
            {
                response = processRatePlanPeriod(ctx);
                if (response.isSucceeded())
                {
                    logger_.debug("Rate Plan period added : " + response);
                    response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
                }
                else
                {
                    logger_.info("Failed to add rate plan period.");
                    throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_RATEPLANPERIOD);
                }
            }
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae.getErrorMessage());
            response.setStatus(ae);
        }
        catch (AlepoRollBackException ae)
        {
            logger_.error(ae.getErrorMessage());
            throw new AlepoCustomException(ae);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    /**
     * Public method to process updates on an entity based on the provided delegate
     * context. This method delegates to specific update processors based on the entity
     * class.
     *
     * @param ctx The delegate context which includes all necessary data for the update
     *            process.
     * @param entityClass The class of the entity to be updated.
     * @return A DelegateResponse representing the outcome of the update operation.
     * @throws AlepoCustomException If an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            super.processUniqueCheck(ctx, entityClass);
            response = processUpdateRatePlan(ctx, entityClass);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae.getErrorMessage());
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            logger_.debug(e.getMessage());
            response.setStatus(new AlepoCustomException("9999"));
        }
        return response;
    }


    /**
     * Processes the update of a rate plan by applying changes from the delegate context
     * to the specified entity class. This method may throw exceptions if issues arise
     * during the update process.
     *
     * @param ctx The delegate context containing update information.
     * @param entityClass The class of the entity being updated.
     * @return A DelegateResponse indicating the success or failure of the update
     *         operation.
     * @throws AlepoCustomException If a custom processing error occurs.
     * @throws ClassNotFoundException If the entity class cannot be found.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processUpdateRatePlan(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException, ClassNotFoundException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entityClass));
            RatePlan ratePlanUIEntity = (RatePlan) entityImplObj;
            RatePlan actualDBEntity = (RatePlan) RatePlanLocalServiceUtil.getRatePlan(ratePlanUIEntity.getName()).clone();
            RatePlanLocalServiceUtil.updateRatePlan(ratePlanUIEntity);
            logger_.debug("Rate Plan update is success");
            response = processUpdateRatePlanPeriod(ctx, actualDBEntity, ratePlanUIEntity);
        }
        catch (AlepoRollBackException arbe)
        {
            throw new AlepoCustomException(arbe);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLAN);
        }
        return response;
    }


    /**
     * Handles the update of a rate plan period based on the delegate context and the
     * provided rate plan entities. This method compares the rate plan data from the
     * database with the user interface entity and applies updates.
     *
     * @param ctx The delegate context with the necessary data for processing.
     * @param actualDBEntity The RatePlan entity as it exists in the database.
     * @param ratePlanUIEntity The RatePlan entity with updates from the user interface.
     * @return A DelegateResponse reflecting the result of the update operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processUpdateRatePlanPeriod(DelegateContext ctx, RatePlan actualDBEntity, RatePlan ratePlanUIEntity)
    {
        DelegateResponse response = getNewResponseObject();
        long ratePlanIndex = ratePlanUIEntity.getRatePlanIndex();
        int oldRateingMethod = actualDBEntity.getRatingMethod();
        int newRateingMethod = ratePlanUIEntity.getRatingMethod();
        try
        {
            logger_.info("Old rating method : " + oldRateingMethod);
            logger_.info("New rating method : " + newRateingMethod);
            if (oldRateingMethod == 2 && oldRateingMethod == newRateingMethod)
            {
                Object entityImplObj;
                logger_.info("Old and new rating method is same, so we will update RatePlanPeriod ");
                entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(RatePlanPeriod.class));
                RatePlanPeriod rateplanPeriodEntity = (RatePlanPeriod) entityImplObj;
                RatePlanPeriod rateplanPeriodObject = getRatePlanPeriodObject(ratePlanIndex, rateplanPeriodEntity);
                logger_.trace(rateplanPeriodObject);
                RatePlanPeriodLocalServiceUtil.updateRatePlanPeriod(rateplanPeriodObject);
                logger_.debug("RatePlanPeriod updated successfully : " + rateplanPeriodObject);
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            else if ((oldRateingMethod == 1 && newRateingMethod != 1) || (oldRateingMethod == 2 && newRateingMethod == 0))
            {
                // case1 1: changing rating method from timebased to Nontime based or none
                // case1 2: changing rating method from Nontimebased to none
                // delete existing rate plan periods for this rate plan.
                logger_.debug("deleting existing rate plan periods as Rating method changed from Time Band Based to other(None or Nontimebased)");
                List<Object> ratePlanPeriodList = RatePlanPeriodLocalServiceUtil.dynamicQuery(RatePlanPeriodLocalServiceUtil.dynamicQuery()
                        .add(RestrictionsFactoryUtil.eq("primaryKey.ratePlanIndex", (int) ratePlanIndex)));
                if (ratePlanPeriodList.size() != 0)
                {
                    for (int index = 0; index < ratePlanPeriodList.size(); index++)
                    {
                        RatePlanPeriod ratePlanPeriodObj = (RatePlanPeriod) ratePlanPeriodList.get(index);
                        RatePlanPeriodPK ratePlanPeriodPK = new RatePlanPeriodPK();
                        ratePlanPeriodPK.setDaysInWeek(ratePlanPeriodObj.getDaysInWeek());
                        ratePlanPeriodPK.setHolidayPolicyIndex(ratePlanPeriodObj.getHolidayPolicyIndex());
                        ratePlanPeriodPK.setRatePlanIndex(ratePlanPeriodObj.getRatePlanIndex());
                        ratePlanPeriodPK.setStartTime(ratePlanPeriodObj.getStartTime());
                        RatePlanPeriodLocalServiceUtil.deleteRatePlanPeriod(ratePlanPeriodPK);
                        logger_.debug("Deleting record :- [ " + ratePlanPeriodObj + " ]");
                    }
                }
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            else if (newRateingMethod == 2 && oldRateingMethod != 2)
            {
                // If Rating method is changed from None or TimeBandBased to
                // NonTimeBandBased then,
                // We need to create a new RatePlanPeriod.
                logger_.info("We need to create a new RatePlanPeriod.");
                response = processRatePlanPeriod(ctx);
            }
            else if (newRateingMethod == 1 && oldRateingMethod == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            else if (oldRateingMethod == 1 && oldRateingMethod == newRateingMethod)
            {
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            response.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.trace(e);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        catch (ClassNotFoundException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        catch (SystemException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        catch (PortalException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        return response;
    }


    /**
     * Processes the rate plan period within the given delegate context. This method is
     * responsible for handling the business logic associated with rate plan periods, such
     * as validation and persistence.
     *
     * @param ctx The delegate context containing the necessary information to process the
     *            rate plan period.
     * @return A DelegateResponse indicating the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processRatePlanPeriod(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            RatePlan ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(ctx.getValue("name").toString());
            int ratingMethodIndex = ratePlanObj.getRatingMethod();
            logger_.info("Rating method is : " + ratingMethodIndex);
            if (ratingMethodIndex == 0 || ratingMethodIndex == 1)
            {
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
            else if (ratingMethodIndex == 2)
            {
                logger_.info("Rating method is 2, So we will create new Rate plan period.");
                Object entityImplObj = UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(RatePlanPeriod.class));
                RatePlanPeriod rateplanPeriodEntity = (RatePlanPeriod) entityImplObj;
                RatePlanPeriod rateplanPeriodObject = getRatePlanPeriodObject(ratePlanObj.getRatePlanIndex(), rateplanPeriodEntity);
                logger_.trace(rateplanPeriodObject);
                RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(rateplanPeriodObject);
                logger_.info("Rate plan period added successfully.");
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
        }
        catch (SystemException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_RATEPLANPERIOD);
        }
        catch (AlepoCustomException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_RATEPLANPERIOD);
        }
        catch (ClassNotFoundException e)
        {
            logger_.trace(e);
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_RATEPLANPERIOD);
        }
        return response;
    }


    /**
     * Retrieves a RatePlanPeriod object based on the given rate plan index. This method
     * is used internally to fetch or create a RatePlanPeriod instance that is then used
     * in rate plan processing logic.
     *
     * @param ratePlanIndex The index of the rate plan to retrieve.
     * @param rateplanPeriodEntity An instance of RatePlanPeriod to be populated with
     *            data.
     * @return The RatePlanPeriod object corresponding to the specified rate plan index.
     *
     * @AIGeneratedComment.
     */
    private RatePlanPeriod getRatePlanPeriodObject(long ratePlanIndex, RatePlanPeriod rateplanPeriodEntity)
    {
        RatePlanPeriod ratePlanPeriodObj = rateplanPeriodEntity;
        logger_.debug("Rate plan index is : " + ratePlanIndex);
        if (ratePlanIndex != 0)
        {
            ratePlanPeriodObj.setRatePlanIndex((int) ratePlanIndex);
        }
        if (rateplanPeriodEntity.getRate() != 0.0)
        {
            double rate = 0.0;
            if (rateplanPeriodEntity.getRate() != 0.0)
            {
                logger_.debug("Rate is : " + rateplanPeriodEntity.getRate());
                rate = rateplanPeriodEntity.getRate();
            }
            ratePlanPeriodObj.setRate(rate);
        }
        ratePlanPeriodObj.setDaysInWeek(127);
        ratePlanPeriodObj.setStartTime(0);
        ratePlanPeriodObj.setHolidayPolicyIndex(0);
        ratePlanPeriodObj.setEndTime(2400);
        return ratePlanPeriodObj;
    }
}