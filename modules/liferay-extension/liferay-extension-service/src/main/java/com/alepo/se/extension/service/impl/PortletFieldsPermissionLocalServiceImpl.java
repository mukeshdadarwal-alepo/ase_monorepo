package com.alepo.se.extension.service.impl;

import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.service.base.PortletFieldsPermissionLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The PortletFieldsPermissionLocalServiceImpl class provides a concrete implementation of
 * the local service for managing portlet field permissions. It extends the base
 * implementation class to provide additional service methods for accessing and
 * manipulating portlet field permissions data. This class is typically used to interact
 * with the database and perform operations related to the PortletFieldsPermission entity.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.extension.model.PortletFieldsPermission", service = AopService.class)
public class PortletFieldsPermissionLocalServiceImpl extends PortletFieldsPermissionLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.extension.service.PortletFieldsPermissionLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceUtil</code>
     * .
     */

    /**
     * Retrieves a list of PortletFieldsPermission objects associated with a given portlet
     * name and role name. This method is used to determine the permissions that a certain
     * role has on the fields of a specific portlet. It queries the underlying storage for
     * the permissions and returns them.
     *
     * @param portletName The name of the portlet for which permissions are being queried.
     * @param roleName The name of the role for which permissions are being queried.
     * @return A list of PortletFieldsPermission objects representing the permissions
     *         found, or an empty list if no permissions are associated with the given
     *         parameters.
     * @throws SystemException If there is an issue accessing the data store.
     *
     * @AIGeneratedComment.
     */
    public List<PortletFieldsPermission> getByPortletNameAndRoleName(String portletName, String roleName) throws SystemException
    {
        return portletFieldsPermissionPersistence.findByPortletNameAndRoleName(portletName, roleName, CompanyThreadLocal.getCompanyId());
    }
}
