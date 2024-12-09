package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.base.CashRegisterLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing CashRegister entities.
 *
 * This class handles business logic associated with CashRegister management, such as
 * creation, deletion, and retrieval of CashRegister records. It extends the base service
 * implementation to utilize common functionalities provided by the framework.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.CashRegister", service = AopService.class)
public class CashRegisterLocalServiceImpl extends CashRegisterLocalServiceBaseImpl
{

    /**
     * Retrieves the CashRegister assigned to the user with the given screen name.
     *
     * @param screenName The screen name of the user whose assigned CashRegister is to be
     *            retrieved.
     * @return The CashRegister assigned to the user, or null if no assignment is found.
     * @throws PortalException if the user cannot be found or if there's a portal-level
     *             issue.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public CashRegister getCashRegisterAsignee(String screenName) throws PortalException, SystemException
    {
        return this.cashRegisterPersistence.findByAssignedTo(screenName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Deletes the specified CashRegister from the system.
     *
     * @param cashRegister The CashRegister object to be deleted.
     * @return The deleted CashRegister object.
     * @throws SystemException if there is a system-level error during the deletion
     *             process.
     * @throws AlepoRollBackException if there is a rollback condition encountered during
     *             the deletion.
     *
     * @AIGeneratedComment.
     */
    @Override
    public CashRegister deleteCashRegister(CashRegister cashRegister) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("cashRegister", cashRegister.getCashRegisterId(), cashRegister);
        return super.deleteCashRegister(cashRegister);
    }
}
