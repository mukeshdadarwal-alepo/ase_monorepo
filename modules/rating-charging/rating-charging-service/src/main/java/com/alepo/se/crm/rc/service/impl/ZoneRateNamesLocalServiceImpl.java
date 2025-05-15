package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException;
import com.alepo.se.crm.rc.model.ZoneRateNames;
import com.alepo.se.crm.rc.service.base.ZoneRateNamesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing ZoneRateNames entities. This
 * service is responsible for data operations related to ZoneRateNames without the need
 * for remote calls, such as retrieval and deletion.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.ZoneRateNames", service = AopService.class)
public class ZoneRateNamesLocalServiceImpl extends ZoneRateNamesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.ZoneRateNamesLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.ZoneRateNamesLocalServiceUtil</code>.
     */

    /**
     * Deletes the specified ZoneRateNames object from the system.
     *
     * @param zoneRateNames The ZoneRateNames object to delete.
     * @return The deleted ZoneRateNames object.
     * @throws PortalException if a portal-related error occurs during deletion.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ZoneRateNames deleteZoneRateNames(ZoneRateNames zoneRateNames) throws PortalException, SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("zoneRateNames", String.valueOf(zoneRateNames.getZoneRateID()), zoneRateNames);
        return super.deleteZoneRateNames(zoneRateNames);
    }


    /**
     * Retrieves a ZoneRateNames object based on the provided zone rate name.
     *
     * @param zoneRateName The name of the zone rate to retrieve.
     * @return The ZoneRateNames object associated with the given name.
     * @throws NoSuchZoneRateNamesException if no ZoneRateNames is found with the provided
     *             name.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public ZoneRateNames getByZoneRateName(String zoneRateName) throws NoSuchZoneRateNamesException, SystemException
    {
        return zoneRateNamesPersistence.findByZoneRateName(zoneRateName, CompanyThreadLocal.getCompanyId());
    }
}
