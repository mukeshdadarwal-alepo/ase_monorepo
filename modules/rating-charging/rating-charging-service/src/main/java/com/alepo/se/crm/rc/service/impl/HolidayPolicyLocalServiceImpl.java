package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.crm.rc.model.HolidayPolicy;
import com.alepo.se.crm.rc.service.base.HolidayPolicyLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing holiday policies.
 *
 * This class handles business logic related to holiday policy operations such as
 * creation, modification, and deletion. It extends the base service implementation to
 * provide these services locally without remote method calls.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.HolidayPolicy", service = AopService.class)
public class HolidayPolicyLocalServiceImpl extends HolidayPolicyLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.HolidayPolicyLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.HolidayPolicyLocalServiceUtil</code>.
     */

    /**
     * Deletes the given holiday policy from the system.
     *
     * @param holidayPolicy The holiday policy to delete.
     * @return The deleted holiday policy object.
     * @throws SystemException if there is an error during the deletion process.
     *
     * @AIGeneratedComment.
     */
    public HolidayPolicy deleteHolidayPolicy(HolidayPolicy holidayPolicy) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("holidayPolicy", holidayPolicy.getHolidayPolicyName(), holidayPolicy);
        return super.deleteHolidayPolicy(holidayPolicy);
    }
}
