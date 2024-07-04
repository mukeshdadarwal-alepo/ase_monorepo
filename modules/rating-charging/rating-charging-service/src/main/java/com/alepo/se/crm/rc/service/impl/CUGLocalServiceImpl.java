package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.CUG;
import com.alepo.se.crm.rc.service.base.CUGLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing CUG (Closed User Group) entities.
 * This service handles business logic related to creating, updating, and deleting CUGs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.CUG", service = AopService.class)
public class CUGLocalServiceImpl extends CUGLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.CUGLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.CUGLocalServiceUtil</code>.
     */

    /**
     * Retrieves an authentication token for the CUG (Closed User Group) identified by the
     * given ID.
     *
     * @param cugId The unique identifier of the CUG for which to retrieve the token.
     * @return A string representing the authentication token.
     * @throws PortalException if the CUG cannot be found or accessed.
     * @throws SystemException if a system-level error occurs during token retrieval.
     *
     * @AIGeneratedComment.
     */
    public String getToken(String cugId) throws PortalException, SystemException
    {
        return getCUG(cugId).getRatingIdentifier();
    }


    /**
     * Deletes the specified CUG (Closed User Group) from the system.
     *
     * @param cug The CUG object to delete.
     * @return The deleted CUG object.
     * @throws SystemException if a system-level error occurs during deletion.
     *
     * @AIGeneratedComment.
     */
    public CUG deleteCUG(CUG cug) throws SystemException
    {
        DependentCheckUtil.getInstance().validateDependencies("cug", cug.getCugId(), cug);
        return super.deleteCUG(cug);
    }
}
