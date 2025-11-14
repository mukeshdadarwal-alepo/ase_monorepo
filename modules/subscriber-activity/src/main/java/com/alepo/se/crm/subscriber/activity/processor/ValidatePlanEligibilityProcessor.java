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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Generic processor to validate plan eligibility for a subscriber using business rules.
 * Replaces ValidatePlanLocationProcessor - uses business rules instead of locationplanmappings.
 *
 * This processor:
 * 1. Loads target plan from context (planIndex or productIndex)
 * 2. Checks if plan has business rules configured
 * 3. If no rules: Allows operation (backward compatibility)
 * 4. If rules exist: Evaluates them against subscriber's current data
 *
 * Backward Compatible: Plans without business rules work as before.
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidatePlanEligibilityProcessor extends RequestProcessorAbstract
{

    private static final Log _log = LogFactoryUtil.getLog(ValidatePlanEligibilityProcessor.class);


    public ValidatePlanEligibilityProcessor() throws AlepoCustomException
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

            // Get target plan index from context
            Long planIndex = getPlanIndexFromContext(ctx);
            if (planIndex == null || planIndex <= 0)
            {
                _log.error("Plan index not found in context");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_FOUND);
                return response;
            }

            // Load target plan
            Plan plan = PlanLocalServiceUtil.getPlan(planIndex);
            _log.debug("Validating eligibility for plan: " + plan.getPlanName() +
                      " (planIndex: " + planIndex + "), subscriber: " + subscriber.getSubscriberId());

            // Check if plan has business rules
            List<PlanBusinessRuleMapping> ruleMappings =
                PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(planIndex);

            if (ruleMappings == null || ruleMappings.isEmpty())
            {
                // No rules configured - allow plan eligibility (backward compatibility)
                _log.info("No business rules configured for plan " + plan.getPlanName() +
                         " (planIndex: " + planIndex + "), allowing plan eligibility");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
                return response;
            }

            _log.debug("Found " + ruleMappings.size() + " business rule mapping(s) for plan " + plan.getPlanName());

            // Create evaluation context with subscriber data
            DelegateContext evalContext = createEvaluationContext(subscriber, ctx);
            evalContext.setValue(Plan.class.getName(), plan);
            evalContext.setValue("planIndex", planIndex);
            evalContext.setValue("operation", operation);

            // Evaluate business rules
            BusinessRuleEvaluationProcessor ruleProcessor = new BusinessRuleEvaluationProcessor();
            DelegateResponse ruleResponse = ruleProcessor.processRequest(evalContext);

            // Check result
            Boolean ruleEvaluationResult = (Boolean) evalContext.getValue("ruleEvaluationResult");

            if (ruleEvaluationResult == null || !ruleEvaluationResult)
            {
                // Rules failed - cannot switch to plan
                String decisionReason = (String) evalContext.getValue("decisionReason");
                @SuppressWarnings("unchecked")
                List<String> failedRules = (List<String>) evalContext.getValue("failedRules");

                _log.error("Plan eligibility check failed. Plan: " + plan.getPlanName() +
                          " (planIndex: " + planIndex + "), Subscriber: " + subscriber.getSubscriberId() +
                          ", Reason: " + decisionReason);

                // Set error context for error processors
                ctx.setValue("errorCode", SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_LOCATION);
                ctx.setValue("failedRules", failedRules);
                ctx.setValue("decisionReason", decisionReason);
                ctx.setValue("targetPlanName", plan.getPlanName());

                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_NOT_AVAILABLE_FOR_LOCATION,
                    plan.getPlanName(), decisionReason != null ? decisionReason : "Business rules not satisfied");
                return response;
            }

            _log.info("Plan eligibility validation successful. Plan: " + plan.getPlanName() +
                     " (planIndex: " + planIndex + "), Subscriber: " + subscriber.getSubscriberId());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            _log.error("Error validating plan eligibility: " + e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }
        catch (Exception e)
        {
            _log.error("Unexpected error validating plan eligibility: " + e.getMessage(), e);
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
     * Get plan index from context - tries multiple keys (planIndex, productIndex)
     */
    private Long getPlanIndexFromContext(DelegateContext ctx)
    {
        Long planIndex = null;

        // Try productIndex first (used in SwitchProduct)
        if (ctx.containsKey("productIndex"))
        {
            planIndex = GetterUtil.getLong(ctx.getValue("productIndex"));
            if (planIndex > 0)
            {
                _log.debug("Using productIndex from context: " + planIndex);
                return planIndex;
            }
        }

        // Try planIndex
        if (ctx.containsKey("planIndex"))
        {
            planIndex = GetterUtil.getLong(ctx.getValue("planIndex"));
            if (planIndex > 0)
            {
                _log.debug("Using planIndex from context: " + planIndex);
                return planIndex;
            }
        }

        // Try to get from Plan object in context
        Plan plan = (Plan) ctx.getValue(Plan.class.getName());
        if (plan != null)
        {
            planIndex = plan.getPlanIndex();
            _log.debug("Using planIndex from Plan object: " + planIndex);
            return planIndex;
        }

        return planIndex;
    }


    /**
     * Creates evaluation context with subscriber data.
     * Includes location, demographic, and account status information.
     */
    private DelegateContext createEvaluationContext(Subscriber subscriber, DelegateContext sourceCtx)
        throws SystemException, PortalException
    {
        DelegateContext evalContext = new DelegateContext();

        // Get subscriber detail
        SubscriberDetail subscriberDetail =
            SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());

        // Set location data
        if (!Validator.isNull(subscriberDetail.getCity()))
        {
            evalContext.setValue("city", subscriberDetail.getCity());
        }
        if (!Validator.isNull(subscriberDetail.getState()))
        {
            evalContext.setValue("state", subscriberDetail.getState());
        }
        if (!Validator.isNull(subscriberDetail.getZip()))
        {
            evalContext.setValue("zipCode", subscriberDetail.getZip());
        }

        // Set demographic data
        if (subscriberDetail.getDateOfBirth() != null)
        {
            evalContext.setValue("dateOfBirth", subscriberDetail.getDateOfBirth());
        }

        // Set first and last name
        if (!Validator.isNull(subscriberDetail.getFirstName()))
        {
            evalContext.setValue("firstName", subscriberDetail.getFirstName());
        }
        if (!Validator.isNull(subscriberDetail.getLastName()))
        {
            evalContext.setValue("lastName", subscriberDetail.getLastName());
        }

        // Set email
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
                // Use reflection to get customField value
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

        // Copy barring status if available
        try
        {
            Object barringStatus = subscriber.getClass().getMethod("getBarringStatus").invoke(subscriber);
            if (barringStatus != null)
            {
                evalContext.setValue("barringStatus", barringStatus);
            }
        }
        catch (Exception e)
        {
            _log.debug("Could not get barringStatus: " + e.getMessage());
        }

        return evalContext;
    }
}
