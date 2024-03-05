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


@Component(service = RequestProcessorAbstract.class)
public class CloneRatePlanProcessor extends RequestProcessorAbstract
{

    public CloneRatePlanProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
            // TODO Auto-generated catch block
            logger_.error("Error occurred: "+e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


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