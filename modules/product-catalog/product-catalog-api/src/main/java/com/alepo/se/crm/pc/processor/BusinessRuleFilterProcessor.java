package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.processor.BusinessRuleEvaluationProcessor;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Filters plan list based on business rules evaluation.
 * Replaces LocationPreProcessor - uses business rules instead of locationplanmappings.
 *
 * This processor:
 * 1. Receives plan list from FilterPlansBasedOnUserRoles (via "rowMap" context key)
 * 2. Extracts location/demographic parameters from context (city, state, zipCode, dateOfBirth, customFields)
 * 3. For each plan: Evaluates business rules if configured
 * 4. Returns only plans that pass business rule evaluation
 *
 * Pipeline Flow:
 * SqlTableConfigProcessor → FilterPlansBasedOnUserRoles → BusinessRuleFilterProcessor
 * All use "rowMap" as the context key (Map<String, String>[] format)
 *
 * Key Features:
 * - Works WITHOUT subscriber entity (API called before subscriber creation)
 * - Accepts parameters from context (city, state, etc. passed as request parameters)
 * - Backward compatible: Plans without rules are included by default
 * - Performance: Loads rules once per request, evaluates per plan
 * - Debug info: Returns information about filtered plans
 *
 * Input Context:
 * - rowMap (Map<String, String>[]) - Plan list from previous processor
 * - city (String) - Optional, for location-based rules
 * - state (String) - Optional, for location-based rules
 * - zipCode (String) - Optional, for location-based rules
 * - dateOfBirth (Date/String) - Optional, for age-based rules
 * - customField1-10 (String) - Optional, for custom rules
 *
 * Output Context:
 * - rowMap (Map<String, String>[]) - Filtered list of eligible plans
 * - originalPlanCount (int) - Number of plans before filtering
 * - filteredPlanCount (int) - Number of plans after filtering
 * - failedPlansDebugInfo (Map) - Debug information for filtered plans
 *
 * @author claude - SBN-1427
 */
@Component(service = RequestProcessorAbstract.class)
public class BusinessRuleFilterProcessor extends RequestProcessorAbstract
{

    private static final Log _log = LogFactoryUtil.getLog(BusinessRuleFilterProcessor.class);


    public BusinessRuleFilterProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String operation = ctx.getStringValue("operation");

        try
        {
            if (ctx.containsKey("rowMap"))
            {
                // Get plan list from context (set by FilterPlansBasedOnUserRoles as "rowMap")
                @SuppressWarnings("unchecked")
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");

                int originalPlanCount = maps.length;
                _log.debug("BusinessRuleFilterProcessor: Filtering " + originalPlanCount + " plans based on business rules");

                // Create evaluation context with location/demographic data from request
                DelegateContext evalContext = createEvaluationContext(ctx);

                // Check if any filtering parameters provided
                boolean hasFilteringParams = hasFilteringParameters(evalContext);
                if (!hasFilteringParams)
                {
                    _log.debug("No filtering parameters provided (city, state, zipCode, etc.), skipping business rule filtering");
                    response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
                    return response;
                }

                // Filter plans based on business rules
                List<Map<String, String>> eligiblePlans = new ArrayList<>();
                Map<Long, String> failedPlansDebug = new HashMap<>();

                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    Long planIndex = GetterUtil.getLong(tempMap.get("planIndex"));

                    try
                    {
                        // Load plan
                        Plan plan = PlanLocalServiceUtil.getPlan(planIndex);

                        // Check if plan has business rules
                        List<PlanBusinessRuleMapping> ruleMappings =
                            PlanBusinessRuleMappingLocalServiceUtil.getPlanRuleMappings(planIndex);

                        if (ruleMappings == null || ruleMappings.isEmpty())
                        {
                            // No rules configured - include plan (backward compatibility)
                            _log.debug("No business rules for plan " + plan.getPlanName() + " (planIndex: " + planIndex + "), including in list");
                            eligiblePlans.add(tempMap);
                            continue;
                        }

                        _log.debug("Evaluating " + ruleMappings.size() + " business rule(s) for plan " + plan.getPlanName() + " (planIndex: " + planIndex + ")");

                        // Evaluate business rules
                        boolean eligible = evaluatePlanRules(plan, evalContext, ruleMappings, failedPlansDebug);

                        if (eligible)
                        {
                            _log.debug("Plan " + plan.getPlanName() + " (planIndex: " + planIndex + ") passed business rules - including in list");
                            eligiblePlans.add(tempMap);
                        }
                        else
                        {
                            _log.debug("Plan " + plan.getPlanName() + " (planIndex: " + planIndex + ") failed business rules - excluding from list");
                        }
                    }
                    catch (Exception e)
                    {
                        _log.error("Error evaluating plan " + planIndex + ": " + e.getMessage() + ", excluding from list", e);
                        failedPlansDebug.put(planIndex, "Error: " + e.getMessage());
                    }
                }

                int filteredOutCount = originalPlanCount - eligiblePlans.size();
                _log.info("BusinessRuleFilterProcessor: Filtered " + filteredOutCount + " plan(s) out of " +
                         originalPlanCount + " based on business rules. Eligible plans: " + eligiblePlans.size());

                // Set filtered plans back to rowMap (following FilterPlansBasedOnUserRoles pattern)
                response.setValue("rowMap", eligiblePlans.toArray(new Map[eligiblePlans.size()]));
                response.setValue("originalPlanCount", originalPlanCount);
                response.setValue("filteredPlanCount", eligiblePlans.size());
                response.setValue("failedPlansDebugInfo", failedPlansDebug);
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            _log.error("Error in BusinessRuleFilterProcessor: " + e.getMessage(), e);
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED, e.getMessage());
        }

        return response;
    }


    /**
     * Creates evaluation context with location/demographic parameters from request.
     * Since this is called BEFORE subscriber creation, we get parameters from request context.
     */
    private DelegateContext createEvaluationContext(DelegateContext sourceCtx)
    {
        DelegateContext evalContext = new DelegateContext();

        // Copy location parameters
        if (sourceCtx.containsKey("city") && !Validator.isNull(sourceCtx.getValue("city")))
        {
            evalContext.setValue("city", sourceCtx.getValue("city"));
            _log.debug("Using city from context: " + sourceCtx.getValue("city"));
        }
        if (sourceCtx.containsKey("state") && !Validator.isNull(sourceCtx.getValue("state")))
        {
            evalContext.setValue("state", sourceCtx.getValue("state"));
            _log.debug("Using state from context: " + sourceCtx.getValue("state"));
        }
        if (sourceCtx.containsKey("zipCode") && !Validator.isNull(sourceCtx.getValue("zipCode")))
        {
            evalContext.setValue("zipCode", sourceCtx.getValue("zipCode"));
            _log.debug("Using zipCode from context: " + sourceCtx.getValue("zipCode"));
        }

        // Copy demographic parameters
        if (sourceCtx.containsKey("dateOfBirth") && !Validator.isNull(sourceCtx.getValue("dateOfBirth")))
        {
            evalContext.setValue("dateOfBirth", sourceCtx.getValue("dateOfBirth"));
            _log.debug("Using dateOfBirth from context");
        }

        // Copy custom fields
        for (int i = 1; i <= 10; i++)
        {
            String key = "customField" + i;
            if (sourceCtx.containsKey(key) && !Validator.isNull(sourceCtx.getValue(key)))
            {
                evalContext.setValue(key, sourceCtx.getValue(key));
                _log.debug("Using " + key + " from context");
            }
        }

        // Copy custom numeric fields
        for (int i = 1; i <= 5; i++)
        {
            String key = "customNumField" + i;
            if (sourceCtx.containsKey(key) && sourceCtx.getValue(key) != null)
            {
                evalContext.setValue(key, sourceCtx.getValue(key));
                _log.debug("Using " + key + " from context");
            }
        }

        return evalContext;
    }


    /**
     * Check if any filtering parameters are present in context
     */
    private boolean hasFilteringParameters(DelegateContext evalContext)
    {
        // Check for common filtering parameters
        return evalContext.containsKey("city") ||
               evalContext.containsKey("state") ||
               evalContext.containsKey("zipCode") ||
               evalContext.containsKey("dateOfBirth") ||
               hasCustomFields(evalContext);
    }


    /**
     * Check if any custom fields are present
     */
    private boolean hasCustomFields(DelegateContext evalContext)
    {
        for (int i = 1; i <= 10; i++)
        {
            if (evalContext.containsKey("customField" + i))
            {
                return true;
            }
        }
        for (int i = 1; i <= 5; i++)
        {
            if (evalContext.containsKey("customNumField" + i))
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Evaluates business rules for a plan against the evaluation context.
     *
     * @param plan The plan to evaluate
     * @param evalContext Context containing evaluation parameters
     * @param ruleMappings Business rule mappings for the plan
     * @param failedPlansDebug Map to store debug information for failed plans
     * @return true if plan passes all rules, false otherwise
     */
    private boolean evaluatePlanRules(Plan plan, DelegateContext evalContext,
                                     List<PlanBusinessRuleMapping> ruleMappings,
                                     Map<Long, String> failedPlansDebug)
    {
        try
        {
            // Create a copy of evalContext for this plan evaluation
            DelegateContext planEvalContext = copyContext(evalContext);

            // Set plan in context
            planEvalContext.setValue(Plan.class.getName(), plan);
            planEvalContext.setValue("planIndex", plan.getPlanIndex());

            // Call business rule evaluation processor
            BusinessRuleEvaluationProcessor ruleProcessor = new BusinessRuleEvaluationProcessor();
            DelegateResponse ruleResponse = ruleProcessor.processRequest(planEvalContext);

            // Get evaluation result
            Boolean result = (Boolean) planEvalContext.getValue("ruleEvaluationResult");

            if (result == null || !result)
            {
                // Rules failed - capture reason for debugging
                String decisionReason = (String) planEvalContext.getValue("decisionReason");
                @SuppressWarnings("unchecked")
                List<String> failedRules = (List<String>) planEvalContext.getValue("failedRules");

                String debugInfo = plan.getPlanName() + " (planIndex: " + plan.getPlanIndex() + ") - " +
                                 (decisionReason != null ? decisionReason : "Unknown reason");
                if (failedRules != null && !failedRules.isEmpty())
                {
                    debugInfo += " [Failed rules: " + String.join(", ", failedRules) + "]";
                }

                failedPlansDebug.put(plan.getPlanIndex(), debugInfo);
                _log.debug("Plan filtered out: " + debugInfo);
                return false;
            }

            return true;
        }
        catch (Exception e)
        {
            _log.error("Error evaluating business rules for plan " + plan.getPlanIndex() + ": " + e.getMessage(), e);
            failedPlansDebug.put(plan.getPlanIndex(), "Error evaluating rules: " + e.getMessage());
            return false;
        }
    }


    /**
     * Creates a copy of the context to avoid cross-contamination between plan evaluations
     */
    private DelegateContext copyContext(DelegateContext source)
    {
        DelegateContext copy = new DelegateContext();

        // Copy all relevant values
        if (source.containsKey("city"))
            copy.setValue("city", source.getValue("city"));
        if (source.containsKey("state"))
            copy.setValue("state", source.getValue("state"));
        if (source.containsKey("zipCode"))
            copy.setValue("zipCode", source.getValue("zipCode"));
        if (source.containsKey("dateOfBirth"))
            copy.setValue("dateOfBirth", source.getValue("dateOfBirth"));

        // Copy custom fields
        for (int i = 1; i <= 10; i++)
        {
            String key = "customField" + i;
            if (source.containsKey(key))
                copy.setValue(key, source.getValue(key));
        }

        // Copy custom numeric fields
        for (int i = 1; i <= 5; i++)
        {
            String key = "customNumField" + i;
            if (source.containsKey(key))
                copy.setValue(key, source.getValue(key));
        }

        return copy;
    }
}
