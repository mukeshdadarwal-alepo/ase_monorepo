package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * Processor to validate if subscriber's current plan is available for the new location during address update.
 * This processor checks if the plan is mapped to the new location in the locationplanmappings table.
 *
 * If the plan is not available for the new location, it sets a flag in the context and fetches
 * available plans for the new location.
 *
 * Configuration parameter format: skipValidationIfNoMapping
 * - skipValidationIfNoMapping: If true, skip validation when no location mapping exists (default: true)
 *
 * Example usage in pipeline:
 * JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ValidatePlanLocationForAddressUpdateProcessor@|@true
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidatePlanLocationForAddressUpdateProcessor extends RequestProcessorAbstract {

    private static final Log _log = LogFactoryUtil.getLog(ValidatePlanLocationForAddressUpdateProcessor.class);

    private boolean skipValidationIfNoMapping = true;

    public ValidatePlanLocationForAddressUpdateProcessor() throws AlepoCustomException {
        super(null, false);
    }

    public ValidatePlanLocationForAddressUpdateProcessor(String configurationParam) throws AlepoCustomException {
        super(configurationParam, false);

        if (Validator.isNotNull(configurationParam)) {
            this.skipValidationIfNoMapping = GetterUtil.getBoolean(configurationParam.trim(), true);
        }

        _log.debug("ValidatePlanLocationForAddressUpdateProcessor configured with skipValidationIfNoMapping: " + skipValidationIfNoMapping);
    }

    @Override
    public DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = getNewResponseObject();
        String operation = ctx.getStringValue("operation");

        try {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);

            // Get the new city from the context (from form submission)
            String newCity = ctx.getStringValue("city");
            if (Validator.isNull(newCity)) {
                _log.debug("No city provided in address update, skipping plan validation");
                return response;
            }

            // Get the subscriber from context
            Subscriber subscriber = (Subscriber) ctx.getValue("subscriber");
            if (subscriber == null) {
                subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            }

            if (subscriber == null) {
                _log.error("Subscriber not found in context");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_FOUND);
                return response;
            }

            // Get allowed locations from system configurations (fetch once to avoid duplication)
            Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
            
            // Get subscriber's current plan first
            long currentPlanIndex = subscriber.getProductIndex();
            if (currentPlanIndex <= 0) {
                _log.debug("Subscriber has no current plan, skipping validation");
                return response;
            }

            Plan currentPlan = PlanLocalServiceUtil.getPlan(currentPlanIndex);

            // Check if the city exists in allowedplanlocations configuration
            boolean cityExistsInConfig = isCityInAllowedLocations(newCity, allowedLocations);
            
            long newLocationIndex;
            
            // If city is not in allowedplanlocations, check if current plan is available for All locations (0)
            if (!cityExistsInConfig) {
                _log.debug("City '" + newCity + "' not found in allowedplanlocations configuration, checking if current plan is available for All locations");
                newLocationIndex = 0; // All locations
                
                // Check if current plan is available for All locations (locationIndex = 0)
                boolean isPlanValidForAllLocations = isPlanAvailableForLocation(currentPlan, 0);
                
                if (isPlanValidForAllLocations) {
                    _log.debug("Current plan is available for All locations, allowing address update");
                    ctx.setValue("planLocationValidationFailed", false);
                    return response;
                } else {
                    _log.warn("City '" + newCity + "' not found in configuration and current plan '" + currentPlan.getPlanName() + "' is not available for All locations");
                    
                    // Set flag indicating plan validation failed
                    ctx.setValue("planLocationValidationFailed", true);
                    ctx.setValue("invalidPlanName", currentPlan.getPlanName());
                    ctx.setValue("newCity", newCity);
                    ctx.setValue("newLocationIndex", 0);

                    // Fetch available plans for All locations
                    List<Plan> availablePlans = getAvailablePlansForLocation(0, subscriber.getCompanyId());
                    ctx.setValue("availablePlansForNewLocation", availablePlans);

                    // Also set the response values for client-side access
                    response.setValue("planLocationValidationFailed", true);
                    response.setValue("invalidPlanName", currentPlan.getPlanName());
                    response.setValue("newCity", newCity);
                    response.setValue("availablePlansForNewLocation", availablePlans);

                    // Set error response
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION, currentPlan.getPlanName(), newCity);
                    return response;
                }
            }

            // Get the new location index based on the new city (city exists in configuration)
            newLocationIndex = getLocationIndexByCity(newCity, allowedLocations);

            // Check if current plan is available for the new location
            boolean isPlanValidForNewLocation = isPlanAvailableForLocation(currentPlan, newLocationIndex);

            if (!isPlanValidForNewLocation) {
                _log.warn("Current plan '" + currentPlan.getPlanName() + "' is not available for new location: " + newCity);

                // Set flag indicating plan validation failed
                ctx.setValue("planLocationValidationFailed", true);
                ctx.setValue("invalidPlanName", currentPlan.getPlanName());
                ctx.setValue("newCity", newCity);
                ctx.setValue("newLocationIndex", newLocationIndex);

                // Fetch available plans for the new location
                List<Plan> availablePlans = getAvailablePlansForLocation(newLocationIndex, subscriber.getCompanyId());
                ctx.setValue("availablePlansForNewLocation", availablePlans);

                // Also set the response values for client-side access
                response.setValue("planLocationValidationFailed", true);
                response.setValue("invalidPlanName", currentPlan.getPlanName());
                response.setValue("newCity", newCity);
                response.setValue("availablePlansForNewLocation", availablePlans);

                // Set error response
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION, currentPlan.getPlanName(), newCity);
            } else {
                _log.debug("Current plan is valid for new location: " + newCity);
                ctx.setValue("planLocationValidationFailed", false);
            }

        } catch (Exception e) {
            _log.error("Error validating plan location for address update", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }

        return response;
    }

    /**
     * Check if a city exists in the allowedplanlocations configuration
     */
    private boolean isCityInAllowedLocations(String city, Map<String, String> allowedLocations) {
        try {
            if (Validator.isNull(city)) {
                return false;
            }

            return allowedLocations != null && allowedLocations.containsKey(city);
        } catch (Exception e) {
            _log.error("Error checking if city exists in allowedplanlocations: " + city, e);
            return false;
        }
    }

    /**
     * Get location index by city name
     */
    private long getLocationIndexByCity(String city, Map<String, String> allowedLocations) {
        try {
            if (Validator.isNull(city)) {
                return 0;
            }

            if (allowedLocations != null && allowedLocations.containsKey(city)) {
                String locationIndexStr = allowedLocations.get(city);
                return GetterUtil.getLong(locationIndexStr, 0);
            } else {
                _log.debug("City '" + city + "' not found in allowedplanlocations configuration");
                return 0;
            }
        } catch (Exception e) {
            _log.error("Error getting location index for city: " + city, e);
        }

        return 0;
    }

    /**
     * Check if a plan is available for a specific location
     */
    private boolean isPlanAvailableForLocation(Plan plan, long locationIndex) {
        try {
            // First check if any location mappings exist for this plan
            String checkQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN");
            checkQuery = checkQuery.replace("${PLAN_INDEX}", String.valueOf(plan.getPlanIndex()));
            checkQuery = checkQuery.replace("${COMPANY_ID}", String.valueOf(plan.getCompanyId()));
            List<?> checkResults = CustomQueryLocalServiceUtil.queryResultSet(checkQuery, null, null, null, 0, 1);

            int totalMappings = 0;
            if (checkResults != null && !checkResults.isEmpty()) {
                Object result = checkResults.get(0);
                if (result instanceof Object[]) {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0) {
                        totalMappings = GetterUtil.getInteger(row[0], 0);
                    }
                } else if (result instanceof Number) {
                    totalMappings = GetterUtil.getInteger(result, 0);
                }
            }

            // If no mappings exist at all and skipValidationIfNoMapping is true, allow the plan
            if (totalMappings == 0 && skipValidationIfNoMapping) {
                _log.debug("No location mappings exist for plan " + plan.getPlanIndex() + ", skipping validation");
                return true;
            }

            // Check if plan is mapped to the specific location or to location 0 (all locations)
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN_AND_LOCATION");
            query = query.replace("${PLAN_INDEX}", String.valueOf(plan.getPlanIndex()));
            query = query.replace("${LOCATION_INDEX}", String.valueOf(locationIndex));
            query = query.replace("${COMPANY_ID}", String.valueOf(plan.getCompanyId()));

            List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1);

            if (results != null && !results.isEmpty()) {
                Object result = results.get(0);
                int count = 0;

                if (result instanceof Object[]) {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0) {
                        count = GetterUtil.getInteger(row[0], 0);
                    }
                } else if (result instanceof Number) {
                    count = GetterUtil.getInteger(result, 0);
                }

                return count > 0;
            }

        } catch (Exception e) {
            _log.error("Error checking plan location mapping for plan: " + plan.getPlanIndex() +
                    " and location: " + locationIndex, e);
        }

        return false;
    }

    /**
     * Get available plans for a specific location
     */
    private List<Plan> getAvailablePlansForLocation(long locationIndex, long companyId) {
        List<Plan> availablePlans = new ArrayList<>();

        try {
            // Query to get all plan indices available for the location
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.SELECT_DISTINCT_PLANS_BY_LOCATION");
            query = query.replace("${LOCATION_INDEX}", String.valueOf(locationIndex));
            query = query.replace("${COMPANY_ID}", String.valueOf(companyId));

            List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1000);

            if (results != null) {
                for (Object result : results) {
                    long planIndex = 0;

                    if (result instanceof Object[]) {
                        Object[] row = (Object[]) result;
                        if (row != null && row.length > 0) {
                            planIndex = GetterUtil.getLong(row[0], 0);
                        }
                    } else if (result instanceof Number) {
                        planIndex = GetterUtil.getLong(result, 0);
                    }

                    if (planIndex > 0) {
                        try {
                            Plan plan = PlanLocalServiceUtil.getPlan(planIndex);
                            if (plan != null && plan.isActive()) {
                                availablePlans.add(plan);
                            }
                        } catch (Exception e) {
                            _log.debug("Could not load plan with index: " + planIndex);
                        }
                    }
                }
            }

        } catch (Exception e) {
            _log.error("Error getting available plans for location: " + locationIndex, e);
        }

        return availablePlans;
    }
}