package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.InstalmentCharge;
import com.alepo.se.crm.billing.service.base.InstalmentChargeLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The InstalmentChargeLocalServiceImpl class handles business logic related to instalment
 * charges within the system. It extends the InstalmentChargeLocalServiceBaseImpl to
 * provide concrete implementations of the methods defined in the base class.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.InstalmentCharge", service = AopService.class)
public class InstalmentChargeLocalServiceImpl extends InstalmentChargeLocalServiceBaseImpl
{

    /**
     * Retrieves a list of InstalmentCharge objects that represent the balance setup fee
     * for a given subscriber, product, and service option. This method filters the
     * charges based on the charge type provided.
     *
     * @param subscriberIndex The index of the subscriber for whom the charges are being
     *            retrieved.
     * @param productIndex The index of the product associated with the charges.
     * @param serviceOptionIndex The index of the service option associated with the
     *            charges.
     * @param chargeType The type of charge to be retrieved.
     * @return A list of InstalmentCharge objects corresponding to the balance setup fees.
     *
     * @AIGeneratedComment.
     */
    public List<InstalmentCharge> getBalanceSetupFee(long subscriberIndex, long productIndex, long serviceOptionIndex, int chargeType)
            throws PortalException, SystemException
    {
        return this.instalmentChargePersistence.findByBalanceSetupFee(subscriberIndex, productIndex, serviceOptionIndex, chargeType,
                CompanyThreadLocal.getCompanyId());
    }
}
