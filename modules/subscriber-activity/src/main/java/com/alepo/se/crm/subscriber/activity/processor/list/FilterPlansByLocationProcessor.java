package com.alepo.se.crm.subscriber.activity.processor.list;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

/**
 * Filters the plan list based on subscriber's location.
 * This processor should be used after retrieving the initial plan list to filter
 * plans based on location availability.
 *
 * It expects:
 * - subscriberIndex: The subscriber's index
 * - rowMap: The array of plans to filter (from previous processor)
 *
 * @author alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class FilterPlansByLocationProcessor extends RequestProcessorAbstract
{

    public FilterPlansByLocationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }

    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();

        try
        {
            // Get subscriber index
            String subscriberIndexStr = ctx.getStringValue("subscriberIndex");
            if (StringUtils.isEmpty(subscriberIndexStr))
            {
                // No subscriber index, return unfiltered results
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            long subscriberIndex = GetterUtil.getLong(subscriberIndexStr, 0);
            if (subscriberIndex == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            // Get the plan list from previous processor
            Map<String, String>[] rowMap = (Map<String, String>[]) ctx.getValue("rowMap");
            if (rowMap == null || rowMap.length == 0)
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            // Get subscriber's location
            long subscriberLocationIndex = getSubscriberLocationIndex(subscriberIndex, ctx);
            logger_.debug("Subscriber location index: " + subscriberLocationIndex);

            // Get company ID
            Long companyId = CompanyThreadLocal.getCompanyId();

            // Filter plans based on location
            List<Map<String, String>> filteredPlans = new ArrayList<>();

            for (Map<String, String> plan : rowMap)
            {
                String planIndexStr = plan.get("planIndex");
                if (StringUtils.isNotEmpty(planIndexStr))
                {
                    long planIndex = GetterUtil.getLong(planIndexStr, 0);
                    if (planIndex > 0 && isPlanAvailableForLocation(planIndex, subscriberLocationIndex, companyId))
                    {
                        filteredPlans.add(plan);
                    }
                }
            }

            // Convert back to array and set in context
            Map<String, String>[] filteredArray = filteredPlans.toArray(new Map[filteredPlans.size()]);
            ctx.setValue("rowMap", filteredArray);

            logger_.debug("Filtered plan count: " + filteredArray.length + " from original: " + rowMap.length);

            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error("Error filtering plans by location", e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR);
        }

        return response;
    }

    /**
     * Get the location index for a subscriber
     */
    private long getSubscriberLocationIndex(long subscriberIndex, DelegateContext ctx)
    {
        try
        {
            String locationName = null;

            // Check if NewCity is provided in context first
            String newCity = ctx.getStringValue("NewCity");
            if (StringUtils.isNotEmpty(newCity))
            {
                locationName = newCity;
                logger_.debug("Using NewCity from context: " + locationName);
            }
            else
            {
                // Get subscriber detail
                SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
                if (subscriberDetail == null)
                {
                    return -1; // Return -1 to indicate no location
                }

                // Get location name from city field
                locationName = subscriberDetail.getCity();
                logger_.debug("Using city from subscriber detail: " + locationName);
            }

            if (Validator.isNull(locationName))
            {
                return -1; // Return -1 to indicate no location
            }

            // Get location index from configuration
            Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
            if (allowedLocations != null && allowedLocations.containsKey(locationName))
            {
                return GetterUtil.getLong(allowedLocations.get(locationName), 0);
            }

            // City not configured in allowedplanlocations
            logger_.debug("City '" + locationName + "' not found in allowedplanlocations configuration");
            return -1; // Return -1 to indicate unconfigured location
        }
        catch (Exception e)
        {
            logger_.debug("Error getting subscriber location index: " + e.getMessage());
        }

        return -1; // Return -1 to indicate error/no location
    }

    /**
     * Check if a plan is available for a specific location
     */
    private boolean isPlanAvailableForLocation(long planIndex, long locationIndex, long companyId)
    {
        try
        {
            // If locationIndex is -1 (unconfigured city), only check for All locations (0)
            if (locationIndex == -1)
            {
                // Use the query to check for location 0 only
                String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN_AND_LOCATION");
                query = query.replace("${PLAN_INDEX}", String.valueOf(planIndex));
                query = query.replace("${LOCATION_INDEX}", "0"); // Only check for All locations
                query = query.replace("${COMPANY_ID}", String.valueOf(companyId));

                List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1);

                if (results != null && !results.isEmpty())
                {
                    Object result = results.get(0);
                    int count = 0;

                    if (result instanceof Object[])
                    {
                        Object[] row = (Object[]) result;
                        if (row != null && row.length > 0)
                        {
                            count = GetterUtil.getInteger(row[0], 0);
                        }
                    }
                    else if (result instanceof Number)
                    {
                        count = GetterUtil.getInteger(result, 0);
                    }

                    if (count > 0)
                    {
                        if (logger_.isDebugEnabled())
                        {
                            logger_.debug("Plan " + planIndex + " is available for all locations (location = 0) - subscriber has unconfigured city");
                        }
                        return true;
                    }
                }

                if (logger_.isDebugEnabled())
                {
                    logger_.debug("Plan " + planIndex + " is NOT available - subscriber has unconfigured city and plan is not for all locations");
                }
                return false;
            }

            // For configured locations, use the query that checks for both specific location and location 0
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN_AND_LOCATION");
            query = query.replace("${PLAN_INDEX}", String.valueOf(planIndex));
            query = query.replace("${LOCATION_INDEX}", String.valueOf(locationIndex));
            query = query.replace("${COMPANY_ID}", String.valueOf(companyId));

            List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1);

            if (results != null && !results.isEmpty())
            {
                Object result = results.get(0);
                int count = 0;

                if (result instanceof Object[])
                {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0)
                    {
                        count = GetterUtil.getInteger(row[0], 0);
                    }
                }
                else if (result instanceof Number)
                {
                    count = GetterUtil.getInteger(result, 0);
                }

                boolean allowed = count > 0;
                if (logger_.isDebugEnabled())
                {
                    logger_.debug("Plan " + planIndex + " for location " + locationIndex +
                            " - Mapping count: " + count + ", Allowed: " + allowed);
                }
                return allowed;
            }
        }
        catch (Exception e)
        {
            logger_.error("Error checking plan location mapping for plan: " + planIndex +
                    " and location: " + locationIndex, e);
        }

        // Plan is not available for this location
        return false;
    }
}