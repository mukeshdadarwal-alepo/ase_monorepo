package com.alepo.se.crm.rc.processor;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.RatePlanPeriodLocalServiceUtil;
import com.alepo.se.crm.rc.service.persistence.RatePlanPeriodPK;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The RatePlanPeriodProcessor class is responsible for processing rate plan period
 * entities. It extends the GenericEntityProcessor and provides specialized methods for
 * creating, updating, and deleting rate plan periods. This class encapsulates the
 * business logic related to rate plan period management within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RatePlanPeriodProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new RatePlanPeriodProcessor with the specified configuration
     * parameter. This constructor initializes the processor with necessary configuration
     * to handle rate plan period processing.
     *
     * @param configurationParam A string parameter used to configure the processor.
     * @throws AlepoCustomException If the configuration parameter is invalid or an error
     *             occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public RatePlanPeriodProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of an entity within the delegate context. This method
     * handles the business logic for creating an entity, ensuring compliance with system
     * rules and data integrity.
     *
     * @param ctx The delegate context that provides environmental data and operational
     *            context.
     * @param entity The class of the entity to be created.
     * @return A response object encapsulating the result of the create operation.
     * @throws AlepoCustomException If an error occurs during the creation process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        int holidayPolicyIndex = 0;
        int start = 0, end = 0;
        String ratePlanIndex = "";
        RatePlanPeriodPK objRatePlanPeriodPK = new RatePlanPeriodPK();
        boolean periodOverlapFlag = false;
        DynamicQuery ratePlanPeriodQuery = RatePlanPeriodLocalServiceUtil.dynamicQuery();
        Double daysOfWeek = new Double(0.0);
        try
        {
            RatePlanPeriod entityImpl = (RatePlanPeriod) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
            if (StringUtils.isNotBlank(ctx.getStringValue("ratePlanIndex")))
            {
                ratePlanIndex = ctx.getStringValue("ratePlanIndex");
                logger_.debug("Rateplan index : " + ratePlanIndex);
                objRatePlanPeriodPK.setRatePlanIndex(Integer.parseInt(ratePlanIndex));
            }
            if (StringUtils.isNotBlank(ctx.getStringValue("holidayPolicyIndex")))
            {
                holidayPolicyIndex = Integer.parseInt(ctx.getStringValue("holidayPolicyIndex"));
                logger_.debug("holiday Policy Index : " + holidayPolicyIndex);
                if (holidayPolicyIndex != 0)
                {
                    daysOfWeek = 127.00;
                    logger_.info("Days Of Week : " + daysOfWeek);
                }
                objRatePlanPeriodPK.setHolidayPolicyIndex(holidayPolicyIndex);
                ratePlanPeriodQuery = ratePlanPeriodQuery.add(RestrictionsFactoryUtil.eq("primaryKey.holidayPolicyIndex", holidayPolicyIndex));
            }
            if (StringUtils.isNotBlank(ctx.getStringValue("startTime")))
            {
                String startTime = ctx.getStringValue("startTime");
                if (startTime != null && !startTime.equalsIgnoreCase(""))
                {
                    start = Integer.parseInt(startTime);
                    logger_.debug("Start Time is : " + start);
                }
                objRatePlanPeriodPK.setStartTime(start);
                ratePlanPeriodQuery = ratePlanPeriodQuery.add(RestrictionsFactoryUtil.eq("primaryKey.startTime", start));
            }
            daysOfWeek = calculateDaysOfWeek(ctx, daysOfWeek);
            objRatePlanPeriodPK.setDaysInWeek(daysOfWeek.intValue());
            ratePlanPeriodQuery = ratePlanPeriodQuery.add(RestrictionsFactoryUtil.eq("primaryKey.daysInWeek", daysOfWeek.intValue()));
            if (StringUtils.isNotBlank(ctx.getStringValue("endTime")))
            {
                String endTime = ctx.getStringValue("endTime");
                end = Integer.parseInt(endTime);
                logger_.debug("End Time is : " + end);
                entityImpl.setEndTime(end);
            }
            if (start > end)
            {
                logger_.debug("Invalid time : Start time is greated than End time.");
                throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_START_TIME_CANNOT_BE_HIGHER_THAN_THE_END_TIME);
            }
            if (holidayPolicyIndex == 0)
            { // No need to check for overlapping in case of adding Holiday
              // Policy.
                logger_.debug("holidayPolicyIndex is : " + holidayPolicyIndex);
                periodOverlapFlag = isTimePeriodOverLap(ratePlanIndex, daysOfWeek.intValue(), start, end, null);
                if (periodOverlapFlag)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_THIS_PERIOD_OVERLAPS_AN_EXISTING_RATEPLANPERIOD);
                }
            }
            validateConfiguration(ctx, entityImpl);
            entityImpl.setPrimaryKey(objRatePlanPeriodPK);
            RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(entityImpl);
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (SystemException | ClassNotFoundException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_ADD_RATEPLANPERIOD);
        }
        return response;
    }


    /**
     * Processes the update of an entity's class within the delegate context. This method
     * manages the update operation, ensuring that all business rules and validations are
     * applied.
     *
     * @param ctx The delegate context that provides environmental data and operational
     *            context.
     * @param entityClass The class of the entity to be updated.
     * @return A response object encapsulating the result of the update operation.
     * @throws AlepoCustomException If an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        String ratePlanIndex = "";
        int start = 0, end = 0;
        int holidayPolicyIndex = 0;
        RatePlanPeriodPK objRatePlanPeriodPK = new RatePlanPeriodPK();
        try
        {
            String primaryKey = ctx.getStringValue("ratePlanPeriodPrimaryKey");
            String[] ratePlanPKeys = primaryKey.split("@@");
            objRatePlanPeriodPK.setRatePlanIndex(Integer.parseInt(ratePlanPKeys[0]));
            objRatePlanPeriodPK.setDaysInWeek(Integer.parseInt(ratePlanPKeys[1]));
            objRatePlanPeriodPK.setStartTime(Integer.parseInt(ratePlanPKeys[2]));
            objRatePlanPeriodPK.setHolidayPolicyIndex(Integer.parseInt(ratePlanPKeys[3]));
            RatePlanPeriod entityImpl;
            entityImpl = RatePlanPeriodLocalServiceUtil.getRatePlanPeriod(objRatePlanPeriodPK);
            boolean periodOverlapFlag = false;
            RatePlanPeriodPK objNewRatePlanPeriodPK = new RatePlanPeriodPK();
            if (StringUtils.isNotBlank(ctx.getStringValue("ratePlanIndex")))
            {
                ratePlanIndex = ctx.getStringValue("ratePlanIndex");
            }
            objNewRatePlanPeriodPK.setRatePlanIndex(Integer.parseInt(ratePlanIndex));
            Double daysOfWeek = new Double(0);
            daysOfWeek = calculateDaysOfWeek(ctx, daysOfWeek);
            if (StringUtils.isNotBlank(ctx.getStringValue("holidayPolicyIndex")))
            {
                holidayPolicyIndex = Integer.parseInt(ctx.getStringValue("holidayPolicyIndex"));
                if (holidayPolicyIndex != 0)
                {
                    daysOfWeek = 127.00;
                }
                objNewRatePlanPeriodPK.setHolidayPolicyIndex(holidayPolicyIndex);
            }
            objNewRatePlanPeriodPK.setDaysInWeek(daysOfWeek.intValue());
            if (StringUtils.isNotBlank(ctx.getStringValue("startTime")))
            {
                String startTime = ctx.getStringValue("startTime");
                start = Integer.parseInt(startTime);
                entityImpl.setStartTime(start);
                objNewRatePlanPeriodPK.setStartTime(entityImpl.getStartTime());
            }
            if (StringUtils.isNotBlank(ctx.getStringValue("endTime")))
            {
                String endTime = ctx.getStringValue("endTime");
                end = Integer.parseInt(endTime);
                entityImpl.setEndTime(end);
            }
            if (start > end)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_START_TIME_CANNOT_BE_HIGHER_THAN_THE_END_TIME);
            }
            validateConfiguration(ctx, entityImpl);
            if (objNewRatePlanPeriodPK.equals(objRatePlanPeriodPK))
            {
                // Check Overlapping of Rate Group Periods
                if (holidayPolicyIndex == 0)
                {
                    // No need to check for overlapping in case of adding Holiday Policy.
                    periodOverlapFlag = isTimePeriodOverLap(ratePlanIndex, daysOfWeek.intValue(), start, end, objRatePlanPeriodPK);
                    if (periodOverlapFlag)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_THIS_PERIOD_OVERLAPS_AN_EXISTING_RATEPLANPERIOD);
                    }
                }
                entityImpl.setPrimaryKey(objRatePlanPeriodPK);
                RatePlanPeriodLocalServiceUtil.updateRatePlanPeriod(entityImpl);
            }
            else
            {
                RatePlanPeriod entityImplForRollBack = RatePlanPeriodLocalServiceUtil.getRatePlanPeriod(objRatePlanPeriodPK);
                RatePlanPeriodLocalServiceUtil.deleteRatePlanPeriod(objRatePlanPeriodPK);
                if (holidayPolicyIndex == 0)
                {
                    // No need to check for overlapping in case of adding Holiday Policy.
                    periodOverlapFlag = isTimePeriodOverLap(ratePlanIndex, daysOfWeek.intValue(), start, end, null);
                }
                if (periodOverlapFlag)
                {
                    entityImplForRollBack.setPrimaryKey(objRatePlanPeriodPK);
                    RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(entityImplForRollBack);
                    throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_THIS_PERIOD_OVERLAPS_AN_EXISTING_RATEPLANPERIOD);
                }
                else
                {
                    entityImpl.setPrimaryKey(objNewRatePlanPeriodPK);
                    RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(entityImpl);
                }
            }
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_UPDATE_RATEPLANPERIOD);
        }
        return response;
    }


    /**
     * Processes the deletion of an entity within the delegate context. This method
     * handles the business logic associated with deleting an entity and ensures all
     * necessary checks and balances are performed.
     *
     * @param ctx The delegate context that provides environmental data and operational
     *            context.
     * @param entity The class of the entity to be deleted.
     * @return A response object encapsulating the result of the delete operation.
     * @throws AlepoCustomException If an error occurs during the delete process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Map<String, String[]> httpParameterMap = ctx.getHTTPParameterMap();
            String[] ratePlanPKeys = httpParameterMap.get("deleteItem");
            if ((ratePlanPKeys != null) && (ratePlanPKeys.length != 0))
            {
                for (int index = 0; index < ratePlanPKeys.length; index++)
                {
                    String[] ratePlanPKey = ratePlanPKeys[index].split(":");
                    RatePlanPeriodPK ratePlanPeriodPK = new RatePlanPeriodPK();
                    if (ratePlanPKey != null && ratePlanPKey.length > 0)
                    {
                        ratePlanPeriodPK.setRatePlanIndex(Integer.parseInt(ratePlanPKey[0]));
                        ratePlanPeriodPK.setDaysInWeek(Integer.parseInt(ratePlanPKey[1]));
                        ratePlanPeriodPK.setStartTime(Integer.parseInt(ratePlanPKey[2]));
                        ratePlanPeriodPK.setHolidayPolicyIndex(Integer.parseInt(ratePlanPKey[3]));
                    }
                    logger_.debug("Deleting record with primaryKey:-[" + ratePlanPeriodPK + "]");
                    RatePlanPeriodLocalServiceUtil.deleteRatePlanPeriod(ratePlanPeriodPK);
                }
                response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
            }
        }
        catch (PortalException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_DELETE_RATEPLANPERIOD);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_DELETE_RATEPLANPERIOD);
        }
        return response;
    }


    /**
     * Validates the configuration of a rate plan period within the provided delegate
     * context. This method ensures that the configuration of the rate plan period adheres
     * to defined constraints and business rules.
     *
     * @param ctx The delegate context that provides environmental data and operational
     *            context.
     * @param entityImpl The rate plan period entity implementation to validate.
     * @throws AlepoCustomException If validation fails due to configuration issues.
     *
     * @AIGeneratedComment.
     */
    private void validateConfiguration(DelegateContext ctx, RatePlanPeriod entityImpl)
    {
        String banksToDeduct = "";
        if (StringUtils.isNotBlank(ctx.getStringValue("banksToDeduct")))
        {
            Map<String, String[]> httpParameterMap = ctx.getHTTPParameterMap();
            String[] tempArray = httpParameterMap.get("banksToDeduct");
            for (String str : tempArray)
            {
                if (StringUtils.isEmpty(banksToDeduct))
                {
                    banksToDeduct = str;
                }
                else
                {
                    banksToDeduct = banksToDeduct + "," + str;
                }
            }
            logger_.info("banksToDeduct is -- " + banksToDeduct);
        }
        entityImpl.setBanksToDeduct(banksToDeduct);
        int ratespecifiedas = 0;
        if (StringUtils.isNotBlank(ctx.getStringValue("ratespecifiedas")))
        {
            ratespecifiedas = Integer.parseInt(ctx.getStringValue("ratespecifiedas"));
            logger_.debug("ratespecifiedas is --" + ratespecifiedas);
        }
        entityImpl.setRatespecifiedas(ratespecifiedas);
        if (ratespecifiedas == 1)
        {
            int rateDisplayUnit = 0;
            if (StringUtils.isNotBlank(ctx.getStringValue("rateDisplayUnit")))
            {
                rateDisplayUnit = Integer.parseInt(ctx.getStringValue("rateDisplayUnit"));
                logger_.debug("rateDisplayUnit is --" + rateDisplayUnit);
            }
            entityImpl.setRateDisplayUnit(rateDisplayUnit);
            double rate = 0;
            if (StringUtils.isNotBlank(ctx.getStringValue("rate")))
            {
                logger_.debug(ctx.getStringValue("rate"));
                rate = Double.parseDouble(ctx.getStringValue("rate"));
                logger_.debug("rate is --" + rate);
            }
            entityImpl.setRate(rate);
        }
        else if (ratespecifiedas == 2)
        {
            int zoneRateID = 0;
            if (StringUtils.isNotBlank(ctx.getStringValue("zoneRateID")))
            {
                zoneRateID = Integer.parseInt(ctx.getStringValue("zoneRateID"));
                logger_.debug("zoneRateID is --" + zoneRateID);
            }
            entityImpl.setZoneRateID(zoneRateID);
        }
        String rateQuery = "";
        if (StringUtils.isNotBlank(ctx.getStringValue("rateQuery")))
        {
            rateQuery = ctx.getStringValue("rateQuery");
            logger_.debug("rateQuery is --" + rateQuery);
        }
        entityImpl.setRateQuery(rateQuery);
        if (StringUtils.isNotBlank(ctx.getStringValue("usageSectionCode")))
        {
            String usageSectionCode = ctx.getStringValue("usageSectionCode");
            entityImpl.setUsageSectionCode(Integer.parseInt(usageSectionCode));
        }
        if (StringUtils.isNotBlank(ctx.getStringValue("policyIndex")))
        {
            String policyIndex = ctx.getStringValue("policyIndex");
            entityImpl.setPolicyIndex(Long.parseLong(policyIndex));
        }
        if (StringUtils.isNotBlank(ctx.getStringValue("enablePulseRating")))
        {
            String enablePulseRating = ctx.getStringValue("enablePulseRating");
            logger_.info("enablePulseRating : " + enablePulseRating);
            try
            {
                entityImpl.setEnablePulseRating(Integer.parseInt(enablePulseRating));
            }
            catch (NumberFormatException nex)
            {
                logger_.error(nex);
            }
        }
        if (StringUtils.isNotBlank(ctx.getStringValue("pulseUnit")) && ctx.getStringValue("pulseUnit") != null)
        {
            String pulseUnit = ctx.getStringValue("pulseUnit");
            entityImpl.setPulseUnit(Integer.parseInt(pulseUnit));
        }
    }


    /**
     * Determines if the time period specified for a rate plan overlaps with any existing
     * rate plan periods.
     *
     * @param ratePlanIndex The index identifying the rate plan.
     * @param newDaysInWeek The new days in the week for the rate plan period.
     * @param newStartTime The start time for the new rate plan period.
     * @param newEndTime The end time for the new rate plan period.
     * @param objRatePlanPeriodPK The primary key object of the existing rate plan period.
     * @return True if there is an overlap with the existing time periods, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isTimePeriodOverLap(String ratePlanIndex, int newDaysInWeek, int newStartTime, int newEndTime,
            RatePlanPeriodPK objRatePlanPeriodPK)
    {
        int updatedNewDaysInWeek = newDaysInWeek;
        logger_.info("entering CheckGroupsTimePeriodOverLap Method");
        List<Object> objRatePlanPeriodList = null;
        int oldStartTime = 0;
        int oldEndTime = 0;
        int oldDaysInWeek = 0;
        int holidayPolicyIndex = 0;
        RatePlanPeriodPK currentRatePlanPeriodPK = null;
        // This flag is used to validate current period with All periods in DB
        boolean calledFromCreateOrUpdateDel = false;
        boolean isPeriodOverlap = false;
        try
        {
            objRatePlanPeriodList = RatePlanPeriodLocalServiceUtil.dynamicQuery(RatePlanPeriodLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("primaryKey.ratePlanIndex").eq(Integer.parseInt(ratePlanIndex))));
            if (objRatePlanPeriodList != null && !objRatePlanPeriodList.isEmpty())
            {
                // Setting selected Days based on DaysInWeek Value - current Record to be
                // added.
                int newSaturday = updatedNewDaysInWeek / 64;
                updatedNewDaysInWeek %= 64;
                int newFriday = updatedNewDaysInWeek / 32;
                updatedNewDaysInWeek %= 32;
                int newThursday = updatedNewDaysInWeek / 16;
                updatedNewDaysInWeek %= 16;
                int newWednesday = updatedNewDaysInWeek / 8;
                updatedNewDaysInWeek %= 8;
                int newTuesday = updatedNewDaysInWeek / 4;
                updatedNewDaysInWeek %= 4;
                int newMonday = updatedNewDaysInWeek / 2;
                updatedNewDaysInWeek %= 2;
                int newSunday = updatedNewDaysInWeek;
                logger_.info(" New Start Time is : " + newStartTime);
                logger_.info(" New End Time is   : " + newEndTime);
                logger_.info(" NewDaysInWeek is  : " + updatedNewDaysInWeek);
                if (objRatePlanPeriodPK == null)
                {
                    calledFromCreateOrUpdateDel = true;
                }
                for (int index = 0; index < objRatePlanPeriodList.size(); index++)
                {
                    RatePlanPeriod ratePlanPeriod = (RatePlanPeriod) objRatePlanPeriodList.get(index);
                    oldStartTime = ratePlanPeriod.getStartTime();
                    oldEndTime = ratePlanPeriod.getEndTime();
                    oldDaysInWeek = ratePlanPeriod.getDaysInWeek();
                    holidayPolicyIndex = ratePlanPeriod.getHolidayPolicyIndex();
                    if (!calledFromCreateOrUpdateDel)
                    {
                        currentRatePlanPeriodPK = new RatePlanPeriodPK();
                        currentRatePlanPeriodPK.setDaysInWeek(oldDaysInWeek);
                        currentRatePlanPeriodPK.setHolidayPolicyIndex(holidayPolicyIndex);
                        currentRatePlanPeriodPK.setStartTime(oldStartTime);
                        currentRatePlanPeriodPK.setRatePlanIndex(Integer.parseInt(ratePlanIndex));
                        logger_.info(" Old Start Time is       : " + oldStartTime);
                        logger_.info(" Old End Time is         : " + oldEndTime);
                        logger_.info(" Old Days In Week is     : " + oldDaysInWeek);
                        logger_.info(" Holiday Policy Index is : " + holidayPolicyIndex);
                        if (currentRatePlanPeriodPK.equals(objRatePlanPeriodPK) || holidayPolicyIndex > 0)
                        {
                            logger_.debug("Current and old rate plan period is same and holidayPolicyIndex : " + holidayPolicyIndex);
                            continue;
                        }
                    }
                    if (calledFromCreateOrUpdateDel && holidayPolicyIndex > 0)
                    {
                        // In case of Create need to skip validation if current DB record
                        // is Holiday Policy.
                        logger_.debug("calledFromCreateOrUpdateDel is true and holidayPolicyIndex : " + holidayPolicyIndex);
                        continue;
                    }
                    // Setting selected Days based on DaysInWeek Value - Existing Record
                    int oldSaturday = oldDaysInWeek / 64;
                    oldDaysInWeek %= 64;
                    int oldFriday = oldDaysInWeek / 32;
                    oldDaysInWeek %= 32;
                    int oldThursday = oldDaysInWeek / 16;
                    oldDaysInWeek %= 16;
                    int oldWednesday = oldDaysInWeek / 8;
                    oldDaysInWeek %= 8;
                    int oldTuesday = oldDaysInWeek / 4;
                    oldDaysInWeek %= 4;
                    int oldMonday = oldDaysInWeek / 2;
                    oldDaysInWeek %= 2;
                    int oldSunday = oldDaysInWeek;
                    if (oldSaturday == 1 && newSaturday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldFriday == 1 && newFriday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldThursday == 1 && newThursday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldWednesday == 1 && newWednesday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldTuesday == 1 && newTuesday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldMonday == 1 && newMonday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    else if (oldSunday == 1 && newSunday == 1)
                    {
                        isPeriodOverlap = isOverlapedRatePlanPeriod(oldStartTime, oldEndTime, newStartTime, newEndTime);
                    }
                    if (isPeriodOverlap)
                    {
                        return true;
                    }
                }
            }
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
        }
        return false;
    }


    /**
     * Checks if the new rate plan period overlaps with an existing rate plan period.
     *
     * @param oldStartTime The start time of the existing rate plan period.
     * @param oldEndTime The end time of the existing rate plan period.
     * @param newStartTime The start time of the new rate plan period.
     * @param newEndTime The end time of the new rate plan period.
     * @return True if there is an overlap, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isOverlapedRatePlanPeriod(int oldStartTime, int oldEndTime, int newStartTime, int newEndTime)
    {
        logger_.info("entering isOverlapedTimeOfDay Method");
        if ((newStartTime <= oldStartTime && oldStartTime < newEndTime) || (newStartTime < oldEndTime && oldEndTime <= newEndTime)
                || (oldStartTime <= newStartTime && newStartTime < oldEndTime) || (oldStartTime < newEndTime && newEndTime <= oldEndTime))
        {
            return true;
        }
        logger_.info("leaving isOverlapedTimeOfDay Method");
        return false;
    }


    /**
     * Calculates the number of days in a week based on the provided context and given
     * daysOfWeek. This method may adjust the daysOfWeek value based on specific rules or
     * context conditions.
     *
     * @param ctx The delegate context that provides environmental data.
     * @param daysOfWeek The initial number of days in a week to be calculated.
     * @return The calculated number of days in the week after applying business logic.
     *
     * @AIGeneratedComment.
     */
    private Double calculateDaysOfWeek(DelegateContext ctx, Double daysOfWeek)
    {
        Double updatedDaysOfWeek = daysOfWeek;
        String[] weekArray = {"sunday", "monday", "tuesday", "wednesday", "thursday", "friday", "saturday"};
        for (int index = 0; index < weekArray.length; index++)
        {
            if (StringUtils.isNotBlank(ctx.getStringValue(weekArray[index])))
            {
                String dayValue = ctx.getStringValue(weekArray[index]);
                updatedDaysOfWeek += Math.pow(2, Double.valueOf(dayValue));
            }
        }
        logger_.debug("Calculated Days Of Week is : " + updatedDaysOfWeek);
        return updatedDaysOfWeek;
    }
}