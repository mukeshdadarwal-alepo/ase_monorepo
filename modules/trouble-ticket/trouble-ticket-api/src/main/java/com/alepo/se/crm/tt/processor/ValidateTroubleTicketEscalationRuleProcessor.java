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


@Component(service = RequestProcessorAbstract.class)
public class ValidateTroubleTicketEscalationRuleProcessor extends RequestProcessorAbstract
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());


    public ValidateTroubleTicketEscalationRuleProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
     * @param ctx
     * @param response
     * @return DelegateResponse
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
     * @param ctx
     * @param response
     * @return DelegateResponse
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
     * @param categoryIndex
     * @param subCategoryIndex
     * @return troubleTicketEscalationRuleList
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
