package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.crm.rc.model.RatePlanPeriod;
import com.alepo.se.crm.rc.service.base.RatePlanPeriodLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing rate plan periods. This class
 * handles business logic associated with rate plan period entities, such as adding,
 * removing, and retrieving rate plan periods from the data store.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.RatePlanPeriod", service = AopService.class)
public class RatePlanPeriodLocalServiceImpl extends RatePlanPeriodLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.RatePlanPeriodLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.RatePlanPeriodLocalServiceUtil</code>.
     */

    /**
     * Retrieves a list of RatePlanPeriod objects associated with the given rate plan
     * index. This method is used to obtain all the periods related to a specific rate
     * plan, such as billing cycles or promotional periods.
     *
     * @param ratePlanIndex The index of the rate plan for which periods are to be
     *            retrieved.
     * @return A list of RatePlanPeriod objects corresponding to the rate plan index.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<RatePlanPeriod> getRatePlanPeriodByRatePlanIndex(int ratePlanIndex) throws PortalException, SystemException
    {
        return (List<RatePlanPeriod>) this.ratePlanPeriodPersistence.findByRatePlanPeriodByRatePlanIndex(ratePlanIndex,
                CompanyThreadLocal.getCompanyId());
    }
}
