package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.TieredTariffPolicyLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing TieredTariffPolicy entities.
 * This class implements the business logic for adding, updating, retrieving, and deleting
 * tiered tariff policies. It acts as a bridge between the application's data layer and
 * the service layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.TieredTariffPolicy", service = AopService.class)
public class TieredTariffPolicyLocalServiceImpl extends TieredTariffPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.TieredTariffPolicyLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil</code>.
     */

    /**
     * Adds a new TieredTariffPolicy entity to the system. This method creates a new
     * tariff policy and saves it to the database.
     *
     * @param tieredTariffPolicy The new TieredTariffPolicy entity to add.
     * @return The newly added TieredTariffPolicy entity.
     * @throws SystemException If a system-level error occurs during the add operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public TieredTariffPolicy addTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        processUniqueChecksOnRatePlan("addTieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy.getServiceIdentifier(),
                tieredTariffPolicy.getRatingGroupidentifier());
        TieredTariffPolicy tieredTariffPolicyNewObj = super.addTieredTariffPolicy(tieredTariffPolicy);
        return getTieredTariffPolicy(tieredTariffPolicyNewObj.getName());
    }


    /**
     * Updates an existing TieredTariffPolicy entity in the system. This method applies
     * changes to a tariff policy and persists those changes to the database.
     *
     * @param tieredTariffPolicy The TieredTariffPolicy entity with updated information.
     * @return The updated TieredTariffPolicy entity.
     * @throws SystemException If a system-level error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public TieredTariffPolicy updateTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        processUniqueChecksOnRatePlan("updateTieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy.getServiceIdentifier(),
                tieredTariffPolicy.getRatingGroupidentifier());
        return super.updateTieredTariffPolicy(tieredTariffPolicy);
    }


    /**
     * Deletes a TieredTariffPolicy entity from the system. This method removes the
     * specified tariff policy from the database.
     *
     * @param tieredTariffPolicy The TieredTariffPolicy entity to delete.
     * @return The deleted TieredTariffPolicy entity.
     * @throws SystemException If a system-level error occurs during the deletion process.
     *
     * @AIGeneratedComment.
     */
    public TieredTariffPolicy deleteTieredTariffPolicy(TieredTariffPolicy tieredTariffPolicy) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("tieredTariffPolicy", tieredTariffPolicy.getName(), tieredTariffPolicy);
        return super.deleteTieredTariffPolicy(tieredTariffPolicy);
    }


    /**
     * Retrieves a TieredTariffPolicy entity by its name. This method is used to fetch a
     * specific tariff policy given its unique name.
     *
     * @param name The name of the TieredTariffPolicy to retrieve.
     * @return The TieredTariffPolicy entity if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public TieredTariffPolicy getTieredTariffPolicy(String name)
    {
        TieredTariffPolicy tieredTariffPolicyObj = null;
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("name").eq(name));
        try
        {
            List<TieredTariffPolicy> list = (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
            if (list != null && !list.isEmpty())
                return (TieredTariffPolicy) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query).get(0);
        }
        catch (SystemException e)
        {
            tieredTariffPolicyObj = null;
        }
        return tieredTariffPolicyObj;
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated service
     * identifier. This method fetches all tariff policies that are linked to a specific
     * service.
     *
     * @param serviceIdentifier The unique identifier of the service.
     * @return A list of TieredTariffPolicy entities associated with the given service
     *         identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<TieredTariffPolicy> getTieredTariffPolicyByServiceIdentifier(int serviceIdentifier) throws SystemException
    {
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("serviceIdentifier").eq(serviceIdentifier));
        return (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Retrieves a list of TieredTariffPolicy entities by their associated rating group
     * identifier. This method fetches all tariff policies that are linked to a specific
     * rating group.
     *
     * @param ratingGroupIdentifier The unique identifier of the rating group.
     * @return A list of TieredTariffPolicy entities associated with the given rating
     *         group identifier.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<TieredTariffPolicy> getTieredTariffPolicyByRatingGroupIdentifier(int ratingGroupIdentifier) throws SystemException
    {
        DynamicQuery query = TieredTariffPolicyLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("ratingGroupidentifier").eq(ratingGroupIdentifier));
        return (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(query);
    }


    /**
     * Processes unique checks on a rate plan based on the operation performed. This
     * method ensures that the rate plan name is unique within the service identifier and
     * rating group. It is used internally to maintain the integrity of rate plan data.
     *
     * @param operationName The name of the operation being performed.
     * @param name The name of the rate plan to check for uniqueness.
     * @param serviceIdentifier The identifier of the service associated with the rate
     *            plan.
     * @param ratingGroupIdentifier The identifier of the rating group associated with the
     *            rate plan.
     *
     * @AIGeneratedComment.
     */
    private void processUniqueChecksOnRatePlan(String operationName, String name, Integer serviceIdentifier, Integer ratingGroupIdentifier)
            throws AlepoRollBackException, SystemException
    {
        RatePlan ratePlanObj = null;
        try
        {
            ratePlanObj = RatePlanLocalServiceUtil.getRatePlan(name);
        }
        catch (Exception se)
        {
            ratePlanObj = null;
        }
        if (null != ratePlanObj && name.equalsIgnoreCase(ratePlanObj.getName()))
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_NAME_IN_RATE_PLAN);
        }
        List<RatePlan> ratePlanList = null;
        List<TieredTariffPolicy> tieredTariffPolicyList = null;
        try
        {
            if (null != serviceIdentifier && serviceIdentifier != 0)
            {
                try
                {
                    ratePlanList = RatePlanLocalServiceUtil.getRatePlanByServiceIdentifier(serviceIdentifier);
                    tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByServiceIdentifier(serviceIdentifier);
                }
                catch (SystemException se)
                {
                    ratePlanList = null;
                }
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        if (ratePlanList != null && !ratePlanList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null)
        {
            if (operationName.equalsIgnoreCase("updateTieredTariffPolicy") && tieredTariffPolicyList.size() > 1)
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
            else if (operationName.equalsIgnoreCase("addTieredTariffPolicy") && !tieredTariffPolicyList.isEmpty())
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_SERVICEIDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
        }
        ratePlanList = null;
        tieredTariffPolicyList = null;
        try
        {
            if (null != ratingGroupIdentifier && ratingGroupIdentifier != 0)
            {
                try
                {
                    ratePlanList = RatePlanLocalServiceUtil.getRatePlanByRatingGroupIdentifier(ratingGroupIdentifier);
                    tieredTariffPolicyList = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicyByRatingGroupIdentifier(ratingGroupIdentifier);
                }
                catch (SystemException se)
                {
                    ratePlanList = null;
                }
            }
        }
        catch (NumberFormatException nfe)
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_INVALID_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
        }
        if (ratePlanList != null && !ratePlanList.isEmpty())
        {
            throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_RATE_PLAN);
        }
        if (tieredTariffPolicyList != null && !tieredTariffPolicyList.isEmpty())
        {
            if (operationName.equalsIgnoreCase("updateTieredTariffPolicy") && tieredTariffPolicyList.size() > 1)
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
            else if (operationName.equalsIgnoreCase("addTieredTariffPolicy") && !tieredTariffPolicyList.isEmpty())
            {
                throw new AlepoRollBackException(RatingErrorKeys.KEY_DUPLICATE_RATING_GROUP_IDENTIFIER_IN_TIEREDTARIFF_POLICY);
            }
        }
    }
}
