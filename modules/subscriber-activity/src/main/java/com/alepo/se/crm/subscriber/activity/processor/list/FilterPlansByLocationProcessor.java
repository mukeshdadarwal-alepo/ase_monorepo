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
            Long companyId = GetterUtil.getLong(ctx.getValue("companyId"), 0);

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
                    return 0;
                }

                // Get location name from city field
                locationName = subscriberDetail.getCity();
                logger_.debug("Using city from subscriber detail: " + locationName);
            }
            
            if (Validator.isNull(locationName))
            {
                return 0;
            }

            // Get location index from configuration
            Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
            if (allowedLocations != null && allowedLocations.containsKey(locationName))
            {
                return GetterUtil.getLong(allowedLocations.get(locationName), 0);
            }
            return 0;
        }
        catch (Exception e)
        {
            logger_.debug("Error getting subscriber location index: " + e.getMessage());
        }

        return 0;
    }

    /**
     * Check if a plan is available for a specific location
     */
    private boolean isPlanAvailableForLocation(long planIndex, long locationIndex, long companyId)
    {
        try
        {
            // Query to check if plan is mapped to the location or to location 0 (all locations)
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

                // If no mapping exists, allow the plan (backward compatibility)
                if (count == 0)
                {
                    // Check if ANY location mapping exists for this plan
                    String checkQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN");
                    checkQuery = checkQuery.replace("${PLAN_INDEX}", String.valueOf(planIndex));
                    List<?> checkResults = CustomQueryLocalServiceUtil.queryResultSet(checkQuery, null, null, null, 0, 1);

                    if (checkResults != null && !checkResults.isEmpty())
                    {
                        Object checkResult = checkResults.get(0);
                        int mappingCount = 0;

                        if (checkResult instanceof Object[])
                        {
                            Object[] row = (Object[]) checkResult;
                            if (row != null && row.length > 0)
                            {
                                mappingCount = GetterUtil.getInteger(row[0], 0);
                            }
                        }
                        else if (checkResult instanceof Number)
                        {
                            mappingCount = GetterUtil.getInteger(checkResult, 0);
                        }

                        // If no mappings exist at all, allow the plan
                        return mappingCount == 0;
                    }

                    return true; // No mappings, allow by default
                }

                return count > 0;
            }
        }
        catch (Exception e)
        {
            logger_.error("Error checking plan location mapping for plan: " + planIndex +
                    " and location: " + locationIndex, e);
        }

        // On error, allow the plan
        return true;
    }
}