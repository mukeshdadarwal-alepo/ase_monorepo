package com.alepo.se.crm.inventory.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.jsonwebservice.JSONWebService;
import com.liferay.portal.kernel.security.access.control.AccessControlled;
import com.liferay.portal.kernel.service.BaseService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;

import org.osgi.annotation.versioning.ProviderType;

@AccessControlled
@JSONWebService
@ProviderType
@Transactional(
    isolation = Isolation.PORTAL,
    rollbackFor = {
        PortalException.class, SystemException.class,
        AlepoRollBackException.class
    }
)
public interface CustomInventoryQueryService extends BaseService {

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to <code>com.alepo.se.crm.inventory.service.impl.AirtimeTransactionServiceImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface. Consume the airtime transaction remote service via injection or a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link AirtimeTransactionServiceUtil} if injection and service tracking are not available.
     */

    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();

}
