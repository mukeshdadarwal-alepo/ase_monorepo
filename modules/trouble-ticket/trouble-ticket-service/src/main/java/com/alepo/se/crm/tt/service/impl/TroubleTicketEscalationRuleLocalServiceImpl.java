package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleImpl;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketEscalationRuleLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.SystemException;


/**
 * Provides a local service implementation for managing trouble ticket escalation rules.
 * This class handles the logic for retrieving and manipulating escalation rules based on
 * different categories and subcategories.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTicketEscalationRule", service = AopService.class)
public class TroubleTicketEscalationRuleLocalServiceImpl extends TroubleTicketEscalationRuleLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(TroubleTicketEscalationRuleImpl.class);


    /**
     * Finds TroubleTicketEscalationRule objects by category and subcategory indices.
     *
     * @param categoryIndex The category index to search for escalation rules.
     * @param subCategoryIndex The subcategory index to search for escalation rules within
     *            the given category.
     * @return A list of matching TroubleTicketEscalationRule objects.
     *
     * @AIGeneratedComment.
     */
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        return this.troubleTicketEscalationRulePersistence.findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex,
                CompanyThreadLocal.getCompanyId());
    }


    @SuppressWarnings({"rawtypes", "unchecked"})
    /**
     * Retrieves a list of TroubleTicketEscalationRule objects based on the specified
     * category and subcategory indices.
     *
     * @param categoryIndex The index of the category used to filter the escalation rules.
     * @param subCategoryIndex The index of the subcategory used to further filter the
     *            escalation rules.
     * @return A list of TroubleTicketEscalationRule objects for the specified category
     *         and subcategory.
     *
     * @AIGeneratedComment.
     */
    @Override
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = TroubleTicketEscalationRuleLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        return troubleTicketEscalationRuleList;
    }


    /**
     * Determines the appropriate escalation rules for a given trouble ticket based on its
     * category and subcategory indices.
     *
     * @param ticket The TroubleTickets object for which the escalation rules need to be
     *            determined.
     * @param categoryIndex The category index associated with the trouble ticket.
     * @param subCategoryIndex The subcategory index associated with the trouble ticket.
     * @return A list of TroubleTicketEscalationRule objects that are relevant to the
     *         ticket's category and subcategory.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getAppropriateEscalationRuleByCategoryAndSubCategory(TroubleTickets ticket, long categoryIndex,
            long subCategoryIndex)
    {
        boolean ttAssignedToAffiliate = ticket.getAssignedAffiliateIndex() > 0;
        logger.info("ticket Assigned To Affiliate : " + ttAssignedToAffiliate);
        List<TroubleTicketEscalationRule> listOfEscalationRule = null;
        try
        {
            if (ttAssignedToAffiliate)
            {
                listOfEscalationRule = getEscalationRuleByCategoryAndSubCategoryForAffiliate(categoryIndex, subCategoryIndex);
            }
            else
            {
                listOfEscalationRule = getEscalationRuleByCategoryAndSubCategoryForDepartment(categoryIndex, subCategoryIndex);
            }
        }
        catch (SystemException e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
        return listOfEscalationRule;
    }


    /**
     * Fetches a list of TroubleTicketEscalationRule objects for a specific department
     * based on the provided category and subcategory indices.
     *
     * @param categoryIndex The index representing the category of interest.
     * @param subCategoryIndex The index representing the subcategory within the specified
     *            category.
     * @return A list of TroubleTicketEscalationRule objects applicable to the department
     *         for the given category and subcategory.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForDepartment(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = TroubleTicketEscalationRuleLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)))
                .add(PropertyFactoryUtil.forName("assignedTo").eq(false));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        logger.info(" trouble Ticket Escalation Rule For Department : " + troubleTicketEscalationRuleList);
        return troubleTicketEscalationRuleList;
    }


    /**
     * Retrieves a list of TroubleTicketEscalationRule objects for a specific affiliate
     * based on the given category and subcategory indices.
     *
     * @param categoryIndex The index of the category to filter the escalation rules.
     * @param subCategoryIndex The index of the subcategory to further refine the rules.
     * @return A list of TroubleTicketEscalationRule objects matching the specified
     *         category and subcategory for an affiliate.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<TroubleTicketEscalationRule> getEscalationRuleByCategoryAndSubCategoryForAffiliate(long categoryIndex, long subCategoryIndex)
            throws SystemException
    {
        DynamicQuery dynamicQuery = TroubleTicketEscalationRuleLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("categoryIndex").eq(categoryIndex)).add(RestrictionsFactoryUtil
                        .or(RestrictionsFactoryUtil.eq("subCategoryIndex", subCategoryIndex), RestrictionsFactoryUtil.eq("subCategoryIndex", -1L)))
                .add(PropertyFactoryUtil.forName("assignedTo").eq(true));
        dynamicQuery.addOrder(OrderFactoryUtil.asc("escalationTime"));
        List<TroubleTicketEscalationRule> troubleTicketEscalationRuleList = (List) TroubleTicketEscalationRuleLocalServiceUtil
                .dynamicQuery(dynamicQuery);
        logger.info(" trouble Ticket Escalation Rule List for Affiliate : " + troubleTicketEscalationRuleList);
        return troubleTicketEscalationRuleList;
    }
}
