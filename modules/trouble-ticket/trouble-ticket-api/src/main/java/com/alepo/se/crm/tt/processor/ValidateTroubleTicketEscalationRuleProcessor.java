package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ValidateTroubleTicketEscalationRuleProcessor class is responsible for validating
 * trouble ticket escalation rules.
 *
 * This class extends RequestProcessorAbstract to process requests related to trouble
 * ticket escalation rule validation. It ensures that the rules conform to the business
 * logic before they are added, updated, or deleted.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateTroubleTicketEscalationRuleProcessor extends RequestProcessorAbstract
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for ValidateTroubleTicketEscalationRuleProcessor. Initializes the
     * processor and potentially throws an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if the processor cannot be initialized properly.
     *
     * @AIGeneratedComment.
     */
    public ValidateTroubleTicketEscalationRuleProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and performs validation on
     * TroubleTicketEscalationRule operations. This is the entry point for handling
     * requests in the ValidateTroubleTicketEscalationRuleProcessor.
     *
     * @param ctx The DelegateContext containing the request to be processed.
     * @return The DelegateResponse containing the outcome of the processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        String opearationCode = ctx.getOperationCode();
        logger.info("Operation code is " + opearationCode);
        if ("deleteTroubleTicketEscalationRule".equals(opearationCode))
        {
            return validateDeleteTroubleTicketEscalationRule(ctx, response);
        }
        else
        {
            return validateAddUpdateTroubleTicketEscalationRule(ctx, response);
        }
    }


    /**
     * Validates the request to add or update a TroubleTicketEscalationRule within the
     * DelegateContext. This method ensures the rule data is complete and meets the
     * business constraints.
     *
     * @param ctx The context containing the rule data to be validated.
     * @param response The DelegateResponse to be updated based on the validation results.
     * @return The updated DelegateResponse after the rule data is validated.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateAddUpdateTroubleTicketEscalationRule(DelegateContext ctx, DelegateResponse response)
    {
        if (!StringUtils.isEmpty(ctx.getStringValue("assignedTo")))
        {
            String assignTo = "0".equals(ctx.getStringValue("assignedTo")) ? "Department" : "Affiliate";
            int escalationTime = Integer.parseInt(ctx.getStringValue("escalationTime"));
            logger.info(" escalationTime " + escalationTime + " hour(s)");
            if (escalationTime <= 0)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_DATA_RECEIVED, "escalationTime", escalationTime + "");
            }
            if ("Affiliate".equals(assignTo))
            {
                logger.info("Validating the Category And SubCategory");
                validateTicketCategoryAndSubCategory(ctx, response);
            }
            else
            {
                if (StringUtils.isEmpty(ctx.getStringValue("autoAssignTo")))
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "Auto Assign To");
                }
            }
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "Assigned To");
        }
        return response;
    }


    /**
     * Validates the request to delete a TroubleTicketEscalationRule within the
     * DelegateContext. This method checks for the rule's existence and any associated
     * constraints before deletion.
     *
     * @param ctx The context containing the rule deletion request to be validated.
     * @param response The DelegateResponse to be updated based on validation outcome.
     * @return The updated DelegateResponse after validation checks are performed.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private DelegateResponse validateDeleteTroubleTicketEscalationRule(DelegateContext ctx, DelegateResponse response)
    {
        logger.info(" primaryKey : " + ctx.getStringValue("primaryKey"));
        if (ctx.containsKey("primaryKey") && !StringUtils.isBlank(ctx.getStringValue("primaryKey")))
        {
            Long primaryKey = Long.parseLong(ctx.getStringValue("primaryKey"));
            try
            {
                if (primaryKey > 0)
                {
                    DynamicQuery query = EscalationJobLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("troubleTicketEscalationRuleIndex").eq(primaryKey));
                    List<EscalationJob> escalationJobList = EscalationJobLocalServiceUtil.dynamicQuery(query);
                    logger.info("escalationJobList size : " + escalationJobList.size());
                    for (EscalationJob escalationJob : escalationJobList)
                    {
                        if (escalationJob.getTroubleTicketIndex() > 0)
                        {
                            TroubleTickets ticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(escalationJob.getTroubleTicketIndex());
                            if (ticket != null && (2 != ticket.getStatus() || 99 != ticket.getStatus()))
                            {
                                response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAIL_TO_DELETE_ESCALATION_RULE);
                                break;
                            }
                        }
                    }
                }
            }
            catch (SystemException | PortalException e)
            {
                logger.error(e);
            }
        }
        return response;
    }


    /**
     * Validates the ticket category and subcategory present in the DelegateContext. This
     * method updates the response based on the validation results.
     *
     * @param ctx The context containing the ticket information to be validated.
     * @param response The DelegateResponse to be updated based on validation outcome.
     * @return The updated DelegateResponse after performing the validation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateTicketCategoryAndSubCategory(DelegateContext ctx, DelegateResponse response)
    {
        Long ttCategoryIndex = Long.parseLong(ctx.getStringValue("categoryIndex"));
        Long ttSubCategoryIndex = Long.parseLong(ctx.getStringValue("subCategoryIndex"));
        Long ttEscalationRuleIndex = ctx.containsKey("troubleTicketEscalationRuleIndex")
                ? Long.parseLong(ctx.getStringValue("troubleTicketEscalationRuleIndex"))
                : 0l;
        logger.info(" Escalation Rule Index to validate " + ttEscalationRuleIndex);
        List<TroubleTicketEscalationRule> ttEscalationRuleList = getEscalationRuleByCategoryAndSubCategoryForAffilate(ttCategoryIndex,
                ttSubCategoryIndex);
        if (null != ttEscalationRuleList)
        {
            if ((ttEscalationRuleList.size() > 0 && ttEscalationRuleIndex == 0) || (ttEscalationRuleList.size() > 1 && ttEscalationRuleIndex != 0))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_DUPLICATE_ENTRY);
            }
            else if (ttEscalationRuleList.size() == 1 && ttEscalationRuleIndex != 0)
            {
                if (ttEscalationRuleList.get(0).getTroubleTicketEscalationRuleIndex() != ttEscalationRuleIndex)
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_DUPLICATE_ENTRY);
                }
            }
        }
        return response;
    }


    /**
     * Retrieves a list of TroubleTicketEscalationRule objects based on the given category
     * and subcategory indices. This method is intended for use with affiliate-specific
     * rules.
     *
     * @param categoryIndex The index of the category to filter escalation rules.
     * @param subCategoryIndex The index of the subcategory to further filter escalation
     *            rules.
     * @return A list of matching TroubleTicketEscalationRule objects, or an empty list if
     *         no rules match.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForAffilate(Long categoryIndex, Long subCategoryIndex)
    {
        DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(TroubleTicketEscalationRule.class)
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)))
                .add(PropertyFactoryUtil.forName("assignedTo").eq(true));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = null;
        try
        {
            troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil.dynamicQuery(dynamicQuery);
            logger.info(" trouble Ticket Escalation Rule List : " + troubleTicketEscalationRuleList);
            return troubleTicketEscalationRuleList;
        }
        catch (SystemException e)
        {
            logger.info(" error occured : " + e.getMessage());
        }
        return troubleTicketEscalationRuleList;
    }
}
