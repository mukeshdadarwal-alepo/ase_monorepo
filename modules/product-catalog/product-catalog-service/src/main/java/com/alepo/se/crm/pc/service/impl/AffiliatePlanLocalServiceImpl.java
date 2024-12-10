package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.AffiliatePlan;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.AffiliatePlanLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing affiliate plan mappings. This
 * class handles the business logic for creating, retrieving, and deleting the mappings
 * between affiliates and plans within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.AffiliatePlan", service = AopService.class)
public class AffiliatePlanLocalServiceImpl extends AffiliatePlanLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.AffiliatePlanLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil</code>.
     */

    /**
     * Creates a new mapping between an affiliate and a plan using the provided indices.
     * This method is exposed publicly to allow the creation of new associations.
     *
     * @param planIndex The index of the plan to which the affiliate will be mapped.
     * @param affiliateIndex The index of the affiliate to be mapped to the plan.
     * @throws SystemException if there is an error during the mapping creation.
     *
     * @AIGeneratedComment.
     */
    public void createAffiliatePlanMaping(long planIndex, String affiliateIndex) throws SystemException
    {
        if (StringUtils.isNotBlank(affiliateIndex))
        {
            String[] affiliateIndexices = affiliateIndex.split(",");
            for (String affiliateId : affiliateIndexices)
            {
                if ("ALL".equalsIgnoreCase(affiliateId))
                {
                    createMapping("0", planIndex);
                    break;
                }
                else
                {
                    createMapping(affiliateId, planIndex);
                }
            }
        }
    }


    /**
     * Creates a mapping between an affiliate and a plan using the affiliate ID and plan
     * index. This is a private method used internally to manage the associations.
     *
     * @param affiliateId The ID of the affiliate to be mapped.
     * @param planIndex The index of the plan to which the affiliate is to be mapped.
     * @throws SystemException if there is an error creating the mapping in the data
     *             store.
     *
     * @AIGeneratedComment.
     */
    private void createMapping(String affiliateId, long planIndex) throws SystemException
    {
        AffiliatePlan affiliatePlan = AffiliatePlanLocalServiceUtil.createAffiliatePlan(0L);
        affiliatePlan.setAffiliatePlanIndex(CounterLocalServiceUtil.increment(AffiliatePlan.class.getName()));
        affiliatePlan.setPlanIndex(planIndex);
        affiliatePlan.setAffiliateIndex(Long.parseLong(affiliateId));
        super.addAffiliatePlan(affiliatePlan);
    }


    /**
     * Removes the mapping between an affiliate and a plan using the plan's index. This
     * method deletes the association from the persistent store.
     *
     * @param planIndex The index of the plan for which the affiliate plan mapping should
     *            be removed.
     * @throws SystemException if there is an error performing the removal operation.
     *
     * @AIGeneratedComment.
     */
    public void removeAffiliatePlanMapping(long planIndex) throws SystemException
    {
        List<AffiliatePlan> affiliatePlans = getAffiliatePlans(planIndex);
        if (!affiliatePlans.isEmpty())
        {
            for (AffiliatePlan affilaitePlan : affiliatePlans)
            {
                super.deleteAffiliatePlan(affilaitePlan);
            }
        }
    }


    /**
     * Retrieves a list of AffiliatePlan objects associated with the specified plan index.
     *
     * @param planIndex The index of the plan for which to retrieve the affiliate plans.
     * @return A list of AffiliatePlan objects associated with the given plan index.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<AffiliatePlan> getAffiliatePlans(long planIndex) throws SystemException
    {
        return this.affiliatePlanPersistence.findByAffiliatePlans(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of affiliate IDs associated with the given plan index.
     *
     * @param planIndex The index of the plan for which to retrieve associated affiliates.
     * @return A list of affiliate IDs associated with the plan index.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<Long> getAffiliates(long planIndex) throws SystemException
    {
        List<Long> affiliateList = new ArrayList<Long>();
        List<AffiliatePlan> affiliatePlans = getAffiliatePlans(planIndex);
        for (AffiliatePlan affilaitePlan : affiliatePlans)
        {
            affiliateList.add(affilaitePlan.getAffiliateIndex());
        }
        return affiliateList;
    }
}
