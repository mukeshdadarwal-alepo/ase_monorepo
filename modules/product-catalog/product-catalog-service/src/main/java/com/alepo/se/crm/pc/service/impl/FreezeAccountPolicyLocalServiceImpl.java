package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.FreezeAccountPolicyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing freeze account policies.
 *
 * This class implements the business logic to handle freeze account policy operations,
 * such as retrieval and management of policies that determine when an account should be
 * frozen. It extends the base service implementation to utilize common functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.FreezeAccountPolicy", service = AopService.class)
public class FreezeAccountPolicyLocalServiceImpl extends FreezeAccountPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.FreezeAccountPolicyLocalServiceUtil</code>.
     */

    protected static final Log logger = LogFactoryUtil.getLog(FreezeAccountPolicyLocalServiceImpl.class);


    /**
     * Fetches the freeze account policy.
     *
     * This method retrieves the current freeze account policy from the database. If
     * multiple policies exist, it should define the logic to determine which policy is
     * applicable, typically the most recently added or updated.
     *
     * @return The FreezeAccountPolicy object, or null if no policy is found.
     *
     * @AIGeneratedComment.
     */
    public FreezeAccountPolicy getFreezeAccountPolicy()
    {
        FreezeAccountPolicy freezeAccountPolicy = null;
        List<FreezeAccountPolicy> freezeAccountPolicyList;
        try
        {
            freezeAccountPolicyList = (List) FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPolicies(0,
                    FreezeAccountPolicyLocalServiceUtil.getFreezeAccountPoliciesCount());
            if (freezeAccountPolicyList != null)
            {
                freezeAccountPolicy = freezeAccountPolicyList.get(0);
            }
        }
        catch (SystemException e)
        {
            freezeAccountPolicy = null;
        }
        return freezeAccountPolicy;
    }


    /**
     * Retrieves a list of all active freeze account policies.
     *
     * This method queries the database to find all FreezeAccountPolicy instances that are
     * currently active and returns them in a list.
     *
     * @return A list of FreezeAccountPolicy objects representing the active policies.
     *
     * @AIGeneratedComment.
     */
    public List<FreezeAccountPolicy> getActiveFreezePolicies()
    {
        List<FreezeAccountPolicy> activeFreezePolicies = null;
        try
        {
            logger.debug("fetch all Active Freeze Policies");
            activeFreezePolicies = freezeAccountPolicyPersistence.findByActiveFreezePolicies(true, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.debug(e.getMessage());
            logger.error(e);
        }
        return activeFreezePolicies;
    }
}
