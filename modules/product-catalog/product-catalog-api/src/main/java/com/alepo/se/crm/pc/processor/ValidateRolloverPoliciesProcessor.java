package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.service.RolloverPoliciesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.springframework.util.CollectionUtils;


/**
 * The ValidateRolloverPoliciesProcessor class is responsible for validating rollover
 * policy requests.
 *
 * This class extends RequestProcessorAbstract and provides specific implementations for
 * handling validation logic related to add, update, and delete operations of rollover
 * policies within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateRolloverPoliciesProcessor extends RequestProcessorAbstract
{

    private static final String DELETE_ROLLOVER_POLICIES_CMD = "deleteRolloverPolicies";
    private static final String ADD_ROLLOVER_POLICY_CMD = "addRolloverPolicy";
    private static final String UPDATE_ROLLOVER_POLICY_CMD = "updateRolloverPolicy";
    private final String SERVICEALLOWANCES_LIST_QUERY_ID = "serviceallowances.list";
    private static Log logger = LogFactoryUtil.getLog(ValidateRolloverPoliciesProcessor.class);


    /**
     * Constructor for ValidateRolloverPoliciesProcessor which may throw an exception if
     * initialization fails.
     *
     * @throws Exception if initialization of the processor encounters an issue.
     *
     * @AIGeneratedComment.
     */
    public ValidateRolloverPoliciesProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request for rollover policy validation and returns a response
     * with the validation results.
     *
     * @param ctx The delegate context containing information needed to process the
     *            request.
     * @return A DelegateResponse object containing the results of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        if (ADD_ROLLOVER_POLICY_CMD.equals(ctx.getOperationCode()) || UPDATE_ROLLOVER_POLICY_CMD.equals(ctx.getOperationCode()))
        {
            validateAddRolloverPolicy(ctx, delegateResponse);
        }
        else if (DELETE_ROLLOVER_POLICIES_CMD.equals(ctx.getOperationCode()))
        {
            validateDeleteRolloverPolicies(ctx, delegateResponse);
        }
        return delegateResponse;
    }


    /**
     * Validates the addition of a new rollover policy using the provided context and
     * updates the delegate response.
     *
     * @param ctx The delegate context containing necessary information for validation.
     * @param delegateResponse The response object to record validation results and
     *            messages.
     * @return True if the addition of the rollover policy is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateAddRolloverPolicy(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        logger.info("Validating add rollover policy with name:" + ctx.getStringValue("rolloverpolicyname"));
        boolean isSuccess = true;
        if (StringUtils.isEmpty(ctx.getStringValue("rolloverpolicyname")))
        {
            logger.error("Rollover policy name missing");
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "Rollover Policy Name");
            isSuccess = false;
        }
        String name = ctx.getStringValue("rolloverpolicyname");
        RolloverPolicies rolloverpolicy = RolloverPoliciesLocalServiceUtil.findByRolloverPoliciesName(name);
        if (rolloverpolicy != null)
        {
            if (!ctx.containsKey("rolloverpolicyindex")
                    || rolloverpolicy.getRolloverPolicyIndex() != Long.parseLong(ctx.getStringValue("rolloverpolicyindex")))
            {
                delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_DUPLICATE_ROLLOVER_POLICY_NAME);
                isSuccess = false;
            }
        }
        if (ctx.getStringValue("rolloveramounttype").equals("1") && (StringUtils.isEmpty(ctx.getStringValue("rolloveramount"))
                || parseStringToInt(ctx.getStringValue("rolloveramount"), "Custom Rollover Amount", ctx, delegateResponse) <= 0))
        {
            logger.error("Rollover amount cannot be zero for custom rollover amount:" + ctx.getStringValue("rolloveramount"));
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("rolloveramount"),
                    "Custom Rollover Amount");
            isSuccess = false;
        }
        if (ctx.getValue("carryforwardrolloveramountinto").equals("1"))
        {
            if (StringUtils.isEmpty(ctx.getStringValue("rolloverbank"))
                    || parseStringToInt(ctx.getStringValue("rolloverbank"), "Rollover Bank", ctx, delegateResponse) == 0)
            {
                logger.error("Rollover bank cannot be emplty:" + ctx.getStringValue("rolloverbank"));
                delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "Rollover Bank");
                isSuccess = false;
            }
            if (StringUtils.isEmpty(ctx.getStringValue("validfor"))
                    || parseStringToInt(ctx.getStringValue("validfor"), "Valid For", ctx, delegateResponse) == 0)
            {
                logger.error("Valid for value is invalid:" + ctx.getStringValue("validfor"));
                delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue("validfor"), "Valid For");
                isSuccess = false;
            }
        }
        return isSuccess;
    }


    /**
     * Attempts to parse a string into an integer. If parsing fails, an error is recorded
     * in the delegate response.
     *
     * @param input The string to parse.
     * @param fieldName The name of the field, used for error messaging in the context of
     *            validation.
     * @param ctx The delegate context, possibly used for additional validation context.
     * @param delegateResponse The response object to record any parsing errors.
     * @return The parsed integer or null if parsing fails.
     *
     * @AIGeneratedComment.
     */
    private Integer parseStringToInt(String input, String fieldName, DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            return Integer.parseInt(input);
        }
        catch (NumberFormatException e)
        {
            logger.error("Error while converting " + fieldName + " to integer");
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_VALUE, input, fieldName);
        }
        return 0;
    }


    /**
     * Validates if the rollover policies can be deleted based on the provided context and
     * updates the response accordingly.
     *
     * @param ctx The delegate context containing necessary information for validation.
     * @param delegateResponse The response object to record validation results and
     *            messages.
     * @return True if the deletion of rollover policies is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean validateDeleteRolloverPolicies(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        logger.info("Validating delete of rollover policy with index:" + ctx.getValue("primaryKey"));
        boolean isSuccess = true;
        String query = SqlQueriesUtil.getInstance().getQuery(SERVICEALLOWANCES_LIST_QUERY_ID);
        query = query.replace("SELECT_CLAUSE", "COUNT(*)");
        String indexClause = "rolloverpoliciesindex=" + ctx.getStringValue("primaryKey");
        query = query.replace("WHERE_CLAUSE", indexClause);
        logger.info("Executing query:" + query);
        try
        {
            List<Object> serviceAllowanceCount = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 10);
            if (!CollectionUtils.isEmpty(serviceAllowanceCount))
            {
                String countString = String.valueOf(serviceAllowanceCount.get(0));
                logger.info("Count :" + countString);
                int count = Integer.parseInt(countString);
                if (count > 0)
                {
                    logger.error("Unable to delete record with id:" + ctx.getStringValue("primaryKey"));
                    delegateResponse.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_CANNOT_DELETE_ROLLOVERPOLICY, "Rollover Bank");
                    isSuccess = false;
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching service allowances count for rollover policies", e);
        }
        return isSuccess;
    }
}