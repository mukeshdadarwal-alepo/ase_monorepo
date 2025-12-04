package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;


import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * Generic processor to validate if a plan is available for a subscriber's location.
 * This processor checks if the plan is mapped to the subscriber's location in the
 * locationplanmappings table or if the plan is available for all locations (locationIndex = 0).
 *
 * Configuration parameter format: planKey,subscriberKey,errorKey
 * - planKey: Context key containing the Plan object (default: "plan")
 * - subscriberKey: Context key containing the Subscriber object (default: "subscriber")
 * - errorKey: Error key to use when validation fails (default: "PLAN_NOT_AVAILABLE_FOR_LOCATION")
 *
 * Example usage in pipeline:
 * JavaProcessor@|@com.alepo.se.crm.subscriber.activity.processor.ValidatePlanLocationProcessor@|@plan,subscriber,INVALID_PLAN_LOCATION
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidatePlanLocationProcessor extends RequestProcessorAbstract {

    private static final Log _log = LogFactoryUtil.getLog(ValidatePlanLocationProcessor.class);

    private static final String DEFAULT_PLAN_KEY = "plan";
    private static final String DEFAULT_SUBSCRIBER_KEY = "subscriber";
    private static final String DEFAULT_ERROR_KEY = SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_LOCATION;

    private String planKey;
    private String subscriberKey;
    private String errorKey;

    public ValidatePlanLocationProcessor() throws AlepoCustomException
    {
        super(null, false);
        this.planKey = DEFAULT_PLAN_KEY;
        this.subscriberKey = DEFAULT_SUBSCRIBER_KEY;
        this.errorKey = DEFAULT_ERROR_KEY;
    }

    public ValidatePlanLocationProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);

        if (Validator.isNotNull(configurationParam)) {
            String[] params = StringUtil.split(configurationParam, ",");

            if (params.length > 0 && Validator.isNotNull(params[0])) {
                this.planKey = params[0].trim();
            } else {
                this.planKey = DEFAULT_PLAN_KEY;
            }

            if (params.length > 1 && Validator.isNotNull(params[1])) {
                this.subscriberKey = params[1].trim();
            } else {
                this.subscriberKey = DEFAULT_SUBSCRIBER_KEY;
            }

            if (params.length > 2 && Validator.isNotNull(params[2])) {
                this.errorKey = params[2].trim();
            } else {
                this.errorKey = DEFAULT_ERROR_KEY;
            }
        } else {
            this.planKey = DEFAULT_PLAN_KEY;
            this.subscriberKey = DEFAULT_SUBSCRIBER_KEY;
            this.errorKey = DEFAULT_ERROR_KEY;
        }

        _log.debug("ValidatePlanLocationProcessor configured with planKey: " + planKey +
                ", subscriberKey: " + subscriberKey + ", errorKey: " + errorKey);
    }

    @Override
    public DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = getNewResponseObject();
        String operation = ctx.getStringValue("operation");

        try {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            // Get the plan from context
            Plan plan = (Plan) ctx.getValue(planKey);
            if (plan == null) {
                // Try alternative keys if the default doesn't work
                plan = (Plan) ctx.getValue(Plan.class.getName());
                if (plan == null) {
                    plan = (Plan) ctx.getValue("nextPlan");
                }
            }

            // If plan is still not found, try to fetch it using productIndex
            if (plan == null) {
                Long productIndex = GetterUtil.getLong(ctx.getValue("productIndex"), 0);
                if (productIndex > 0) {
                    try {
                        plan = PlanLocalServiceUtil.getPlan(productIndex);
                        _log.debug("Fetched plan using productIndex: " + productIndex);
                    } catch (Exception e) {
                        _log.debug("Could not fetch plan using productIndex: " + productIndex + ", error: " + e.getMessage());
                    }
                }
            }

            if (plan == null) {
                _log.error("Plan not found in context with key: " + planKey + " or by productIndex");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_FOUND);
                return response;
            }

            // Get the subscriber from context
            Subscriber subscriber = (Subscriber) ctx.getValue(subscriberKey);
            if (subscriber == null) {
                subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            }

            if (subscriber == null) {
                _log.error("Subscriber not found in context with key: " + subscriberKey);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_FOUND);
                return response;
            }

            // Get subscriber's location
            long subscriberLocationIndex = getSubscriberLocationIndex(subscriber, ctx);

            // Check if plan is available for subscriber's location
            boolean isLocationValid = isPlanAvailableForLocation(plan, subscriberLocationIndex);

            if (isLocationValid) {
                _log.debug("Plan location validation successful. Plan: " + plan.getPlanName() +
                        " (index: " + plan.getPlanIndex() + "), Subscriber location: " + subscriberLocationIndex);
            } else {
                _log.warn("Plan location validation failed. Plan: " + plan.getPlanName() +
                        " (index: " + plan.getPlanIndex() + "), Subscriber location: " + subscriberLocationIndex);
                response.setStatusKey(operation, errorKey, plan.getPlanName());
            }

        } catch (Exception e) {
            _log.error("Error validating plan location", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }

        return response;
    }

    /**
     * Check if a plan is available for a specific location.
     *
     * @param plan The plan to check
     * @param locationIndex The location index to check
     * @return true if the plan is available for the location, false otherwise
     */
    private boolean isPlanAvailableForLocation(Plan plan, long locationIndex) {
        try {
            // Query to check if plan is mapped to the location or to location 0 (all locations)
            String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_ACTIVITY.LOCATION_PLAN_MAPPINGS.COUNT_BY_PLAN_AND_LOCATION");
            query = query.replace("${PLAN_INDEX}", String.valueOf(plan.getPlanIndex()))
                         .replace("${LOCATION_INDEX}", String.valueOf(locationIndex))
                         .replace("${COMPANY_ID}", String.valueOf(plan.getCompanyId()));

            List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1);

            if (results != null && !results.isEmpty()) {
                Object result = results.get(0);
                int count = 0;

                // Handle different return types from the query
                if (result instanceof Object[]) {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0) {
                        count = GetterUtil.getInteger(row[0], 0);
                    }
                } else if (result instanceof Number) {
                    // Direct numeric result (BigInteger, Long, Integer, etc.)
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
     * Get the location index for a subscriber based on their configured location.
     * This method first checks for NewCity in context, then falls back to retrieving 
     * the location from subscriber's city field and maps it to the location index from systemconfigurations.
     *
     * @param subscriber The subscriber object
     * @param ctx The delegate context
     * @return The location index, or 0 if not found
     */
    private long getSubscriberLocationIndex(Subscriber subscriber, DelegateContext ctx) {
        try {
            String locationName = null;
            
            // Check if NewCity is provided in context first
            String newCity = ctx.getStringValue("NewCity");
            if (Validator.isNotNull(newCity)) {
                locationName = newCity;
                _log.debug("Using NewCity from context: " + locationName);
            } else {
                // Get subscriber detail to retrieve location information
                SubscriberDetail subscriberDetail = null;

                // Try to get subscriber detail using the subscriberIndex
                try {
                    subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
                } catch (Exception e) {
                    _log.debug("Could not get SubscriberDetail using getSubscriberDetail, trying query approach");
                }

                if (subscriberDetail == null) {
                    _log.warn("SubscriberDetail not found for subscriber: " + subscriber.getSubscriberIndex());
                    return 0;
                }

                // Get the location name from subscriber detail
                locationName = subscriberDetail.getCity();
                _log.debug("Using city from subscriber detail: " + locationName);
            }

            if (Validator.isNull(locationName)) {
                _log.debug("No location configured for subscriber: " + subscriber.getSubscriberIndex());
                return 0;
            }

            // Get allowed locations from system configurations
            Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");

            if (allowedLocations != null && allowedLocations.containsKey(locationName)) {
                String locationIndexStr = allowedLocations.get(locationName);
                return GetterUtil.getLong(locationIndexStr, 0);
            } else {
                _log.debug("Location '" + locationName + "' not found in allowedplanlocations configuration");
                return 0; // Return 0 for "All" locations
                
            }

        } catch (Exception e) {
            _log.error("Error getting subscriber location index for subscriber: " + subscriber.getSubscriberIndex(), e);
        }

        return 0;
    }
}