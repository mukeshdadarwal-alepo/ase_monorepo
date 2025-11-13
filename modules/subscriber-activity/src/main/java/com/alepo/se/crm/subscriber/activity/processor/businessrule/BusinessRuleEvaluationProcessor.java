package com.alepo.se.crm.subscriber.activity.processor.businessrule;

import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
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
 * Evaluates business rules for plan eligibility based on subscriber form data from
 * DelegateContext.
 *
 * This processor is decoupled from the Subscriber entity and works with form data
 * directly, making it suitable for both new subscriber creation (addSubscriber) and
 * existing subscriber updates.
 *
 * Input Context Parameters: - planIndex (String/long) - Plan to check eligibility for -
 * Plan (Plan) - Optional: Pre-loaded plan object - Form data fields: city, state,
 * zipCode, dateOfBirth, customField1-10, etc. (Column names from Subscriber and
 * SubscriberDetail entities in service.xml)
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
        Plan plan = null;
        try
        {
            // Load plan if not already in context
            plan = getPlanFromContext(ctx);
            if (plan == null)
            {
                logger_.error("Plan not found");
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
                ctx.setValue("ruleEvaluationResult", false);
                return response;
            }
            // Get all business rules for this plan
            List<PlanBusinessRuleMapping> ruleMappings = PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(plan.getPlanIndex());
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
            // Evaluate all rules against form data in context
            boolean finalResult;
            List<String> failedRules = new ArrayList<>();
            StringBuilder decisionReason = new StringBuilder();
            if ("ALL_MUST_PASS".equals(ruleCombinationLogic))
            {
                finalResult = evaluateWithAndLogic(ruleMappings, ctx, failedRules, decisionReason);
            }
            else
            {
                // ANY_CAN_PASS
                finalResult = evaluateWithOrLogic(ruleMappings, ctx, failedRules, decisionReason);
            }
            // Set response
            ctx.setValue("ruleEvaluationResult", finalResult);
            ctx.setValue("failedRules", failedRules);
            ctx.setValue("decisionReason", decisionReason.toString());
            if (!finalResult)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_RULE_EVALUATION_FAILED, plan.getPlanName(),
                        decisionReason.toString());
            }
            else
            {
                response.setStatusKey(operation, "SUCCESS");
            }
        }
        catch (RuntimeException | PortalException e)
        {
            logger_.error("Error in BusinessRuleEvaluationProcessor", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PLAN_RULE_EVALUATION_FAILED, plan.getPlanName(), e.getMessage());
            ctx.setValue("ruleEvaluationResult", false);
        }
        return response;
    }


    private Plan getPlanFromContext(DelegateContext ctx) throws SystemException, PortalException
    {
        Plan plan = (Plan) ctx.getValue(Plan.class.getName());
        if (ctx.containsKey("planIndex"))
        {
            Long planIndex = Long.parseLong(ctx.getStringValue("planIndex"));
            plan = PlanLocalServiceUtil.getPlan(planIndex);
        }
        else if (ctx.containsKey("productName"))
        {
            plan = PlanLocalServiceUtil.getPlan(ctx.getStringValue("productName"));
        }
        return plan;
    }


    /**
     * Evaluates rules with AND logic - all must pass. Rules are evaluated against form
     * data in DelegateContext.
     */
    private boolean evaluateWithAndLogic(List<PlanBusinessRuleMapping> ruleMappings, DelegateContext ctx, List<String> failedRules,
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
            boolean ruleResult = RuleEngine.evaluateRule(rule, ctx);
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
     * Evaluates rules with OR logic - at least one must pass. Rules are evaluated against
     * form data in DelegateContext.
     */
    private boolean evaluateWithOrLogic(List<PlanBusinessRuleMapping> ruleMappings, DelegateContext ctx, List<String> failedRules,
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
            boolean ruleResult = RuleEngine.evaluateRule(rule, ctx);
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
