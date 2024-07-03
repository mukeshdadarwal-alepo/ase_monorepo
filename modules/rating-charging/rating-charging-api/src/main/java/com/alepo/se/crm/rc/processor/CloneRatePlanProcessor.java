package com.alepo.se.crm.rc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.RatePlanPeriodLocalServiceUtil;
import com.alepo.se.crm.rc.utils.RatingChargingUtils;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The CloneRatePlanProcessor class is responsible for handling the cloning of rate plans.
 *
 * This class extends the RequestProcessorAbstract and provides functionality to process
 * cloning requests, ensuring that rate plans can be duplicated with new identifiers while
 * preserving their configurations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CloneRatePlanProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new CloneRatePlanProcessor instance. This constructor initializes the
     * processor for handling rate plan cloning operations. It may throw a custom
     * exception if an error occurs during the initialization phase.
     *
     * @throws AlepoCustomException If an initialization error occurs.
     *
     * @AIGeneratedComment.
     */
    public CloneRatePlanProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the cloning request for a rate plan. This method acts as a delegate
     * response handler that processes the request context for cloning a rate plan, and
     * initiates the cloning operation.
     *
     * @param ctx The delegate context containing the rate plan cloning request
     *            information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, RatingErrorKeys.KEY_SUCCESS);
        int ratePlanIndexForClone = Integer.parseInt(ctx.getStringValue("ratePlanIndexForClone"));
        String newRatePlanName = ctx.getStringValue("name");
        Integer ratingGroupIdentifier = null;
        Integer serviceIdentifier = null;
        if (ctx.getStringValue("ratingGroupIdentifier") != null && !StringUtils.isEmpty(ctx.getStringValue("ratingGroupIdentifier")))
        {
            ratingGroupIdentifier = Integer.parseInt(ctx.getStringValue("ratingGroupIdentifier"));
        }
        if (ctx.getStringValue("ratingGrserviceIdentifieroupIdentifier") != null && !StringUtils.isEmpty(ctx.getStringValue("serviceIdentifier")))
        {
            serviceIdentifier = Integer.parseInt(ctx.getStringValue("serviceIdentifier"));
        }
        try
        {
            RatePlan oldRatePlanObj = RatePlanLocalServiceUtil.getRatePlan(ratePlanIndexForClone);
            checkForDuplicateRatePlanNameAndIdentifiers(newRatePlanName, ratingGroupIdentifier, serviceIdentifier);
            addClonedRatePlan(newRatePlanName, ratingGroupIdentifier, serviceIdentifier, oldRatePlanObj);
            RatePlan ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(newRatePlanName);
            response.setValue("entity", ratePlanObj);
            cloneRatePlanPeriod(ratePlanObj, ratePlanIndexForClone);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_CLONE_RATEPLAN, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), RatingErrorKeys.KEY_FAIL_TO_CLONE_RATEPLAN, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Adds a cloned rate plan with a new name and identifiers to the system. This method
     * creates a duplicate of an existing rate plan object with a new name and identifiers
     * for the rating group and service, then adds it to the system.
     *
     * @param newRatePlanName The name for the cloned rate plan.
     * @param ratingGroupIdentifier The rating group identifier for the cloned rate plan.
     * @param serviceIdentifier The service identifier for the cloned rate plan.
     * @param oldRatePlanObj The existing rate plan object to clone from.
     *
     * @AIGeneratedComment.
     */
    public void addClonedRatePlan(String newRatePlanName, Integer ratingGroupIdentifier, Integer serviceIdentifier, RatePlan oldRatePlanObj)
            throws SystemException, AlepoRollBackException
    {
        RatePlan cloneRatePlan = (RatePlan) oldRatePlanObj.clone();
        cloneRatePlan.setName(newRatePlanName);
        cloneRatePlan.setRatingGroupIdentifier(ratingGroupIdentifier);
        cloneRatePlan.setServiceIdentifier(serviceIdentifier);
        cloneRatePlan.setRatePlanIndex(CounterLocalServiceUtil.increment(RatePlan.class.getName()));
        cloneRatePlan.setQuota(RatingChargingUtils.convertQuotaSmallUnitToBigUnit(oldRatePlanObj.getQuota(), oldRatePlanObj.getQuotaUnit()));
        cloneRatePlan.setQuotaThreshold(
                RatingChargingUtils.convertQuotaSmallUnitToBigUnit(oldRatePlanObj.getQuotaThreshold(), oldRatePlanObj.getQuotaUnit()));
        RatePlanLocalServiceUtil.addRatePlan(cloneRatePlan);
    }


    /**
     * Checks for duplicate rate plan names and identifiers within the system. This method
     * ensures that the rate plan name, rating identifier, and service identifier are
     * unique before adding a new rate plan to prevent conflicts.
     *
     * @param ratePlanName The name of the rate plan to check for duplicates.
     * @param ratingIdentifier The rating identifier associated with the rate plan.
     * @param serviceIdentifier The service identifier associated with the rate plan.
     *
     * @AIGeneratedComment.
     */
    protected void checkForDuplicateRatePlanNameAndIdentifiers(String ratePlanName, Integer ratingIdentifier, Integer serviceIdentifier)
            throws SystemException, AlepoCustomException
    {
        if (ratingIdentifier != null && serviceIdentifier != null)
        {
            RatePlan ratePlan = RatePlanLocalServiceUtil.getRatePlanByNameAndIdentifiers(ratingIdentifier, serviceIdentifier);
            if (ratePlan != null)
            {
                throw new AlepoCustomException(operation, RatingErrorKeys.KEY_ALREADY_EXISTS);
            }
        }
        RatePlan ratePlanByName = RatePlanLocalServiceUtil.getRatePlan(ratePlanName);
        if (ratePlanByName != null)
        {
            throw new AlepoCustomException(operation, RatingErrorKeys.KEY_ALREADY_EXISTS);
        }
    }


    /**
     * Clones the rate plan period of an existing rate plan object for the specified
     * index. This method is used internally to create a duplicate of a rate plan's
     * period, preserving the original rate plan's configurations and applying them to the
     * new clone.
     *
     * @param ratePlanObj The original rate plan object to clone from.
     * @param ratePlanIndexForClone The index at which the clone should be created.
     * @throws SystemException If a system-level error occurs during the cloning process.
     * @throws PortalException If a portal-specific exception occurs.
     *
     * @AIGeneratedComment.
     */
    private void cloneRatePlanPeriod(RatePlan ratePlanObj, int ratePlanIndexForClone) throws SystemException, PortalException
    {
        List<RatePlanPeriod> ratePlanPeriodList = RatePlanPeriodLocalServiceUtil.getRatePlanPeriodByRatePlanIndex(ratePlanIndexForClone);
        for (RatePlanPeriod ratePlanPeriodObj : ratePlanPeriodList)
        {
            RatePlanPeriod cloneRatePlanPeriod = (RatePlanPeriod) ratePlanPeriodObj.clone();
            cloneRatePlanPeriod.setRatePlanIndex((int) ratePlanObj.getRatePlanIndex());
            RatePlanPeriodLocalServiceUtil.addRatePlanPeriod(cloneRatePlanPeriod);
            logger_.info("Rate plan period added successfully.");
        }
    }
}