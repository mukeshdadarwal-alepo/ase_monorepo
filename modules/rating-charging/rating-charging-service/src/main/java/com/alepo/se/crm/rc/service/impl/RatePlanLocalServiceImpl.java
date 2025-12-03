package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.RatePlanLocalServiceBaseImpl;
import com.alepo.se.crm.rc.utils.RatingChargingUtils;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing rate plans. This class handles
 * the business logic for adding, updating, retrieving, and deleting rate plans. It
 * extends RatePlanLocalServiceBaseImpl to inherit common infrastructure operations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.RatePlan", service = AopService.class)
public class RatePlanLocalServiceImpl extends RatePlanLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.RatePlanLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil</code>.
     */

    /**
     * Adds a new rate plan to the system. Throws a SystemException if the addition
     * process fails.
     * 
     * @param ratePlan The new RatePlan object to be added to the system.
     * @return The RatePlan object that was added.
     * @throws SystemException If there is a system-level error during the addition
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public RatePlan addRatePlan(RatePlan ratePlan) throws SystemException
    {
        RatePlan ratePlanObj = convertQuataValues(ratePlan);
        processUniqueChecksOnTieredTariffPolicy("AddRatePlan", ratePlanObj.getName(), ratePlanObj.getServiceIdentifier(),
                ratePlanObj.getRatingGroupIdentifier());
        RatePlan ratePlanNewObj = super.addRatePlan(ratePlan);
        return getRatePlan(ratePlanNewObj.getName());
    }


    /**
     * Updates an existing rate plan with new information. Throws a SystemException if the
     * update process fails.
     * 
     * @param ratePlan The RatePlan object to be updated with new information.
     * @return The updated RatePlan object.
     * @throws SystemException If there is a system-level error during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public RatePlan updateRatePlan(RatePlan ratePlan) throws SystemException
    {
        RatePlan ratePlanObj = convertQuataValues(ratePlan);
        processUniqueChecksOnTieredTariffPolicy("UpdateRatePlan", ratePlanObj.getName(), ratePlanObj.getServiceIdentifier(),
                ratePlanObj.getRatingGroupIdentifier());
        return super.updateRatePlan(ratePlanObj);
    }


    /**
     * Retrieves a rate plan by its unique name. Throws a SystemException if there is an
     * issue accessing the data.
     * 
     * @param name The name of the rate plan to retrieve.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public RatePlan getRatePlan(String name) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        List<RatePlan> ratePlan = (List) RatePlanLocalServiceUtil.dynamicQuery(query);
        if (ratePlan.size() > 0)
        {
            return ratePlan.get(0);
        }
        else
        {
            return null;
        }
    }


    /**
     * Deletes a rate plan from the system. Throws a SystemException if the deletion
     * process fails.
     * 
     * @param ratePlan The RatePlan object to be deleted.
     * @return The RatePlan object that was deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public RatePlan deleteRatePlan(RatePlan ratePlan) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("ratePlan", ratePlan.getName(), ratePlan);
        RatingChargingUtils.validateServiceOptionDependencies(ratePlan.getName());
        return super.deleteRatePlan(ratePlan);
    }


    /**
     * Converts quota values within the given rate plan. This method is responsible for
     * converting data formats or units of quota-related fields in the RatePlan object.
     * 
     * @param ratePlan The RatePlan object to be converted.
     * @return The RatePlan object with converted quota values.
     *
     * @AIGeneratedComment.
     */
    private RatePlan convertQuataValues(RatePlan ratePlan)
    {
        double quota = 0;
        int quotaUnit;
        if (ratePlan.getQuota() != 0)
        {
            quotaUnit = ratePlan.getQuotaUnit();
            quota = ratePlan.getQuota();
            quota = RatingChargingUtils.convertQuota(quota, quotaUnit);
        }
        ratePlan.setQuota(quota);
        double quotaThreshold = 0;
        int quotaThresholdUnit;
        if (ratePlan.getQuotaThreshold() != 0)
        {
            quotaThresholdUnit = ratePlan.getQuotaThresholdUnit();
            quotaThreshold = ratePlan.getQuotaThreshold();
            quotaThreshold = RatingChargingUtils.convertQuota(quotaThreshold, quotaThresholdUnit);
        }
        ratePlan.setQuotaThreshold(quotaThreshold);
        return ratePlan;
    }


    /**
     * Retrieves a list of rate plans associated with a specific service identifier.
     * Throws a SystemException if there is an issue accessing the data.
     * 
     * @param serviceIdentifier The identifier for the service.
     * @return A list of RatePlan objects associated with the given service identifier.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<RatePlan> getRatePlanByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
        return (List) RatePlanLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Retrieves a list of rate plans associated with a specific rating group identifier.
     * Throws a SystemException if there is an issue accessing the data.
     * 
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @return A list of RatePlan objects associated with the given rating group
     *         identifier.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public List<RatePlan> getRatePlanByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = RatePlanLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("ratingGroupIdentifier").eq(ratingGroupIdentifier));
        return (List) RatePlanLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Retrieves a rate plan by its name and associated identifiers for the rating group
     * and service. Throws a SystemException if there is an issue accessing the data.
     * 
     * @param ratingGroupIdentifier The identifier for the rating group.
     * @param serviceIdentifier The identifier for the service.
     * @return The RatePlan object if found, otherwise null.
     * @throws SystemException If there is a system-level error.
     *
     * @AIGeneratedComment.
     */
    public RatePlan getRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier) throws SystemException
    {
        return this.ratePlanPersistence.fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Processes unique checks on a tiered tariff policy based on the operation name
     * provided. It ensures that the name of the tariff policy is unique within the
     * context of the given service and rating group identifiers.
     * 
     * @param operationName The name of the operation to be performed.
     * @param name The name of the tiered tariff policy.
     * @param serviceIdentifier The identifier for the service.
     * @param ratingGroupIdentifier The identifier for the rating group.
     *
     * @AIGeneratedComment.
     */
    private void processUniqueChecksOnTieredTariffPolicy(String operationName, String name, Integer serviceIdentifier, Integer ratingGroupIdentifier)
            throws AlepoRollBackException
    {
        TieredTariffPolicy tieredTariffPolicyObj = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(name);
        if (null != tieredTariffPolicyObj && name.equalsIgnoreCase(tieredTariffPolicyObj.getName()))
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_NAME_IN_TIEREDTARIFF_POLICY);
        }
        List<TieredTariffPolicy> tieredTariffPolicyList = null;
        try
        {
            if (null != serviceIdentifier)
            {
                tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_RATE_PLAN, nfe);
        }
        catch (SystemException se)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        tieredTariffPolicyList = null;
        try
        {
            if (null != ratingGroupIdentifier)
            {
                tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        catch (SystemException se)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
    }
}
