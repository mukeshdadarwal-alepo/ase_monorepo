package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.pc.processor.BusinessRuleEvaluationProcessor;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Validates that subscriber's current plan is eligible for the new address using business rules.
 * Replaces ValidatePlanLocationForAddressUpdateProcessor - uses business rules instead of locationplanmappings.
 *
 * This processor:
 * 1. Gets subscriber's current plan
 * 2. Checks if address actually changed (compares old vs new)
 * 3. If changed: Evaluates business rules against NEW address
 * 4. If no rules: Allows update (backward compatibility)
 * 5. If rules fail: Sets error and prevents address update
 *
 * Error Code: PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION (kept same as before for compatibility)
 *
 * Backward Compatible: Plans without business rules allow address updates as before.
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidatePlanEligibilityForAddressUpdateProcessor extends RequestProcessorAbstract
{

    private static final Log _log = LogFactoryUtil.getLog(ValidatePlanEligibilityForAddressUpdateProcessor.class);


    public ValidatePlanEligibilityForAddressUpdateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operation = ctx.getStringValue("operation");

        try
        {
            // Get subscriber from context
            Subscriber subscriber = getSubscriberFromContext(ctx);
            if (subscriber == null)
            {
                _log.error("Subscriber not found in context");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_NOT_FOUND);
                return response;
            }

            // Get new address from context
            String newCity = ctx.getStringValue("city");
            String newState = ctx.getStringValue("state");
            String newZipCode = ctx.getStringValue("zipCode");

            // If no address values provided, skip validation
            if (Validator.isNull(newCity) && Validator.isNull(newState) && Validator.isNull(newZipCode))
            {
                _log.debug("No address fields provided in update request, skipping validation");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            // Get subscriber detail to compare old vs new address
            SubscriberDetail subscriberDetail =
                SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());

            // Check if address actually changed
            boolean cityChanged = isFieldChanged(subscriberDetail.getCity(), newCity);
            boolean stateChanged = isFieldChanged(subscriberDetail.getState(), newState);
            boolean zipChanged = isFieldChanged(subscriberDetail.getZip(), newZipCode);

            if (!cityChanged && !stateChanged && !zipChanged)
            {
                _log.debug("No address change detected for subscriber " + subscriber.getSubscriberId() +
                          ", skipping plan eligibility validation");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            _log.debug("Address change detected for subscriber " + subscriber.getSubscriberId() +
                      ": city=" + cityChanged + ", state=" + stateChanged + ", zip=" + zipChanged);

            // Get subscriber's current plan
            long currentPlanIndex = subscriber.getPIndex();
            if (currentPlanIndex <= 0)
            {
                _log.debug("Subscriber has no current plan, skipping validation");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            Plan currentPlan = PlanLocalServiceUtil.getPlan(currentPlanIndex);
            _log.debug("Validating plan eligibility for address update. Plan: " + currentPlan.getPlanName() +
                      " (planIndex: " + currentPlanIndex + "), New location: city=" + newCity +
                      ", state=" + newState + ", zip=" + newZipCode);

            // Check if plan has business rules
            List<PlanBusinessRuleMapping> ruleMappings =
                PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(currentPlanIndex);

            if (ruleMappings == null || ruleMappings.isEmpty())
            {
                // No rules configured - allow address update (backward compatibility)
                _log.info("No business rules configured for plan " + currentPlan.getPlanName() +
                         " (planIndex: " + currentPlanIndex + "), allowing address update");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            _log.debug("Found " + ruleMappings.size() + " business rule mapping(s) for plan " +
                      currentPlan.getPlanName());

            // Create temporary context with NEW address + existing subscriber data
            DelegateContext evalContext = createEvaluationContext(subscriber, subscriberDetail,
                                                                  newCity, newState, newZipCode, ctx);
            evalContext.setValue(Plan.class.getName(), currentPlan);
            evalContext.setValue("planIndex", currentPlanIndex);
            evalContext.setValue("operation", operation);

            // Evaluate business rules against new address
            BusinessRuleEvaluationProcessor ruleProcessor = new BusinessRuleEvaluationProcessor();
            DelegateResponse ruleResponse = ruleProcessor.processRequest(evalContext);

            // Check result
            Boolean ruleEvaluationResult = (Boolean) evalContext.getValue("ruleEvaluationResult");

            if (ruleEvaluationResult == null || !ruleEvaluationResult)
            {
                // Rules failed - cannot update address
                String decisionReason = (String) evalContext.getValue("decisionReason");
                @SuppressWarnings("unchecked")
                List<String> failedRules = (List<String>) evalContext.getValue("failedRules");

                _log.error("Plan eligibility check failed for address update. Plan: " + currentPlan.getPlanName() +
                          " (planIndex: " + currentPlanIndex + "), Subscriber: " + subscriber.getSubscriberId() +
                          ", New location: " + newCity + ", " + newState + ", " + newZipCode +
                          ", Reason: " + decisionReason);

                // Set error context for error processors (keep same keys as before for compatibility)
                ctx.setValue("errorCode", "PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION");
                ctx.setValue("failedRules", failedRules);
                ctx.setValue("decisionReason", decisionReason);
                ctx.setValue("currentPlanName", currentPlan.getPlanName());
                ctx.setValue("invalidPlanName", currentPlan.getPlanName()); // Alias for backward compatibility
                ctx.setValue("newCity", newCity);
                ctx.setValue("newState", newState);
                ctx.setValue("planLocationValidationFailed", true); // For backward compatibility

                // Set response values
                response.setValue("planLocationValidationFailed", true);
                response.setValue("invalidPlanName", currentPlan.getPlanName());
                response.setValue("newCity", newCity);
                response.setValue("failedRules", failedRules);
                response.setValue("decisionReason", decisionReason);

                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_NEW_LOCATION,
                    currentPlan.getPlanName(), newCity != null ? newCity : (newState != null ? newState : "new location"));
                return response;
            }

            _log.info("Plan eligibility validation successful for address update. Plan: " + currentPlan.getPlanName() +
                     " (planIndex: " + currentPlanIndex + "), Subscriber: " + subscriber.getSubscriberId());
            ctx.setValue("planLocationValidationFailed", false);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            _log.error("Error validating plan eligibility for address update: " + e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }
        catch (Exception e)
        {
            _log.error("Unexpected error validating plan eligibility for address update: " + e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }

        return response;
    }


    /**
     * Get subscriber from context - tries multiple keys
     */
    private Subscriber getSubscriberFromContext(DelegateContext ctx)
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (subscriber == null)
        {
            subscriber = (Subscriber) ctx.getValue("subscriber");
        }
        return subscriber;
    }


    /**
     * Check if a field value has changed
     */
    private boolean isFieldChanged(String oldValue, String newValue)
    {
        // If new value not provided, consider it unchanged
        if (newValue == null)
        {
            return false;
        }

        // Compare old and new values
        return !Validator.equals(oldValue, newValue);
    }


    /**
     * Creates evaluation context with NEW address + existing subscriber data.
     * This allows business rules to evaluate against the new location while maintaining
     * other subscriber attributes (age, custom fields, etc.)
     */
    private DelegateContext createEvaluationContext(Subscriber subscriber,
                                                    SubscriberDetail subscriberDetail,
                                                    String newCity,
                                                    String newState,
                                                    String newZipCode,
                                                    DelegateContext sourceCtx)
        throws SystemException, PortalException
    {
        DelegateContext evalContext = new DelegateContext();

        // Set NEW address values (these override existing values)
        if (!Validator.isNull(newCity))
        {
            evalContext.setValue("city", newCity);
        }
        else if (!Validator.isNull(subscriberDetail.getCity()))
        {
            // Keep existing if not changing
            evalContext.setValue("city", subscriberDetail.getCity());
        }

        if (!Validator.isNull(newState))
        {
            evalContext.setValue("state", newState);
        }
        else if (!Validator.isNull(subscriberDetail.getState()))
        {
            evalContext.setValue("state", subscriberDetail.getState());
        }

        if (!Validator.isNull(newZipCode))
        {
            evalContext.setValue("zipCode", newZipCode);
        }
        else if (!Validator.isNull(subscriberDetail.getZip()))
        {
            evalContext.setValue("zipCode", subscriberDetail.getZip());
        }

        // Set existing subscriber data (for other rules like age, customFields, etc.)
        if (subscriberDetail.getDateOfBirth() != null)
        {
            evalContext.setValue("dateOfBirth", subscriberDetail.getDateOfBirth());
        }

        if (!Validator.isNull(subscriberDetail.getFirstName()))
        {
            evalContext.setValue("firstName", subscriberDetail.getFirstName());
        }
        if (!Validator.isNull(subscriberDetail.getLastName()))
        {
            evalContext.setValue("lastName", subscriberDetail.getLastName());
        }
        if (!Validator.isNull(subscriberDetail.getEmail()))
        {
            evalContext.setValue("email", subscriberDetail.getEmail());
        }

        // Copy custom fields from subscriber
        for (int i = 1; i <= 10; i++)
        {
            try
            {
                String fieldName = "customField" + i;
                String methodName = "getCustomField" + i;
                Object fieldValue = subscriber.getClass().getMethod(methodName).invoke(subscriber);
                if (fieldValue != null && !Validator.isNull(fieldValue.toString()))
                {
                    evalContext.setValue(fieldName, fieldValue);
                }
            }
            catch (Exception e)
            {
                _log.debug("Could not get customField" + i + ": " + e.getMessage());
            }
        }

        // Copy custom numeric fields
        for (int i = 1; i <= 5; i++)
        {
            try
            {
                String fieldName = "customNumField" + i;
                String methodName = "getCustomNumField" + i;
                Object fieldValue = subscriber.getClass().getMethod(methodName).invoke(subscriber);
                if (fieldValue != null)
                {
                    evalContext.setValue(fieldName, fieldValue);
                }
            }
            catch (Exception e)
            {
                _log.debug("Could not get customNumField" + i + ": " + e.getMessage());
            }
        }

        // Copy account status
        evalContext.setValue("lockout", subscriber.getLockout());
        evalContext.setValue("userActive", subscriber.getUserActive());

        return evalContext;
    }
}
