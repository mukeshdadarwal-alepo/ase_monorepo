package com.alepo.se.crm.subscriber.activity.processor.businessrule;

import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Evaluates business rules for plan eligibility based on subscriber attributes.
 *
 * Input Context Parameters: - subscriberIndex (long) - Subscriber to evaluate - planIndex
 * (long) - Plan to check eligibility for - Subscriber (Subscriber) - Optional: Pre-loaded
 * subscriber object - Plan (Plan) - Optional: Pre-loaded plan object
 *
 * Output Context Parameters: - ruleEvaluationResult (boolean) - TRUE if plan is eligible,
 * FALSE if not - failedRules (List<String>) - List of rule IDs that failed -
 * decisionReason (String) - Human-readable reason for decision
 */
@Component(service = RequestProcessorAbstract.class)
public class BusinessRuleEvaluationProcessor extends RequestProcessorAbstract
{

    public BusinessRuleEvaluationProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operation = ctx.getOperationCode();
        try
        {
            // Extract input parameters
            Long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
            Long planIndex = Long.parseLong(ctx.getStringValue("planIndex"));
            // Load subscriber and plan if not already in context
            Subscriber subscriber = getOrLoadSubscriber(ctx, subscriberIndex);
            Plan plan = getOrLoadPlan(ctx, planIndex);
            if (subscriber == null || plan == null)
            {
                logger_.error("Subscriber or Plan not found");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
                ctx.setValue("ruleEvaluationResult", false);
                return response;
            }
            // Get all business rules for this plan
            List<PlanBusinessRuleMapping> ruleMappings = PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(planIndex);
            if (ruleMappings.isEmpty())
            {
                // No rules configured - allow by default
                logger_.info("No business rules configured for plan " + plan.getPlanName() + ". Allowing access.");
                ctx.setValue("ruleEvaluationResult", true);
                ctx.setValue("decisionReason", "No rules configured");
                response.setStatusKey(operation, "SUCCESS");
                return response;
            }
            // Determine rule combination logic
            String ruleCombinationLogic = ruleMappings.get(0).getRuleCombinationLogic();
            if (Validator.isNull(ruleCombinationLogic))
            {
                ruleCombinationLogic = "ALL_MUST_PASS"; // Default to AND logic
            }
            // Evaluate all rules
            boolean finalResult;
            List<String> failedRules = new ArrayList<>();
            StringBuilder decisionReason = new StringBuilder();
            if ("ALL_MUST_PASS".equals(ruleCombinationLogic))
            {
                finalResult = evaluateWithAndLogic(ruleMappings, subscriber, failedRules, decisionReason);
            }
            else
            {
                // ANY_CAN_PASS
                finalResult = evaluateWithOrLogic(ruleMappings, subscriber, failedRules, decisionReason);
            }
            // Set response
            ctx.setValue("ruleEvaluationResult", finalResult);
            ctx.setValue("failedRules", failedRules);
            ctx.setValue("decisionReason", decisionReason.toString());
            if (!finalResult)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_PLAN_FOR_CITY, plan.getPlanName(),
                        decisionReason.toString());
            }
            else
            {
                response.setStatusKey(operation, "SUCCESS");
            }
        }
        catch (Exception e)
        {
            logger_.error("Error in BusinessRuleEvaluationProcessor", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
            ctx.setValue("ruleEvaluationResult", false);
        }
        return response;
    }


    private Subscriber getOrLoadSubscriber(DelegateContext ctx, Long subscriberIndex) throws SystemException, PortalException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (subscriber == null && subscriberIndex != null)
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        }
        return subscriber;
    }


    private Plan getOrLoadPlan(DelegateContext ctx, Long planIndex) throws SystemException, PortalException
    {
        Plan plan = (Plan) ctx.getValue(Plan.class.getName());
        if (plan == null && planIndex != null)
        {
            plan = PlanLocalServiceUtil.getPlan(planIndex);
        }
        return plan;
    }


    /**
     * Evaluates rules with AND logic - all must pass
     * 
     * @throws PortalException
     */
    private boolean evaluateWithAndLogic(List<PlanBusinessRuleMapping> ruleMappings, Subscriber subscriber, List<String> failedRules,
            StringBuilder decisionReason) throws SystemException, PortalException
    {
        for (PlanBusinessRuleMapping mapping : ruleMappings)
        {
            BusinessRule rule = BusinessRuleLocalServiceUtil.getBusinessRule(mapping.getBusinessRuleIndex());
            // Skip inactive rules
            if (!"ACTIVE".equals(rule.getRuleStatus()))
            {
                continue;
            }
            boolean ruleResult = RuleEngine.evaluateRule(rule, subscriber);
            if (!ruleResult)
            {
                failedRules.add(rule.getRuleId());
                appendFailureReason(decisionReason, rule);
                // With AND logic, first failure means overall failure
                return false;
            }
        }
        // All rules passed
        return true;
    }


    /**
     * Evaluates rules with OR logic - at least one must pass
     * 
     * @throws PortalException
     */
    private boolean evaluateWithOrLogic(List<PlanBusinessRuleMapping> ruleMappings, Subscriber subscriber, List<String> failedRules,
            StringBuilder decisionReason) throws SystemException, PortalException
    {
        for (PlanBusinessRuleMapping mapping : ruleMappings)
        {
            BusinessRule rule = BusinessRuleLocalServiceUtil.getBusinessRule(mapping.getBusinessRuleIndex());
            // Skip inactive rules
            if (!"ACTIVE".equals(rule.getRuleStatus()))
            {
                continue;
            }
            boolean ruleResult = RuleEngine.evaluateRule(rule, subscriber);
            if (ruleResult)
            {
                // With OR logic, first success means overall success
                decisionReason.append("Rule ").append(rule.getRuleName()).append(" passed");
                return true;
            }
            else
            {
                failedRules.add(rule.getRuleId());
            }
        }
        // No rules passed
        decisionReason.append("None of the rules passed");
        return false;
    }


    /**
     * Builds human-readable failure reason
     */
    private void appendFailureReason(StringBuilder builder, BusinessRule rule)
    {
        if (builder.length() > 0)
        {
            builder.append("; ");
        }
        builder.append(rule.getRuleName()).append(": ").append(rule.getAttributeName()).append(" ").append(rule.getOperator()).append(" ")
                .append(rule.getValue()).append(" (failed)");
    }
}
