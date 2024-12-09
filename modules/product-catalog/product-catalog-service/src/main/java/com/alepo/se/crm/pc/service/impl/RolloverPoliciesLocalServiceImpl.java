package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.service.base.RolloverPoliciesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing rollover policies.
 *
 * This class implements the business logic for creating, updating, deleting, and
 * retrieving rollover policies within the system. It extends the base service
 * implementation to utilize common functionality and enforces any additional business
 * rules specific to rollover policies.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.RolloverPolicies", service = AopService.class)
public class RolloverPoliciesLocalServiceImpl extends RolloverPoliciesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.RolloverPoliciesLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.RolloverPoliciesLocalServiceUtil</code>.
     */

    /**
     * Retrieves a RolloverPolicies object based on the name provided.
     *
     * @param name The name of the rollover policy to retrieve.
     * @return The RolloverPolicies object corresponding to the provided name, or null if
     *         no such policy exists.
     *
     * @AIGeneratedComment.
     */
    public RolloverPolicies findByRolloverPoliciesName(String name)
    {
        try
        {
            return this.rolloverPoliciesPersistence.findByRolloverPoliciesName(name, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception e)
        {
            return null;
        }
    }
}
