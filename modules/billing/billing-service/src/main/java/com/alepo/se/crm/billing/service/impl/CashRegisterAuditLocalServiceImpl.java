package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.crm.billing.model.CashRegisterAudit;
import com.alepo.se.crm.billing.service.base.CashRegisterAuditLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * The CashRegisterAuditLocalServiceImpl class provides a concrete implementation for
 * handling operations related to CashRegisterAudit entities. This service is responsible
 * for business logic associated with cash register audits, such as creating, retrieving,
 * updating, and deleting audit records.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.billing.model.CashRegisterAudit", service = AopService.class)
public class CashRegisterAuditLocalServiceImpl extends CashRegisterAuditLocalServiceBaseImpl
{

    /**
     * Retrieves a CashRegisterAudit object by its cash register ID and status. This
     * method is used to find a specific audit entry in the system based on the unique
     * identifier of the cash register and its processing status.
     *
     * @param cashRegisterId The unique identifier of the cash register.
     * @param status The processing status of the cash register audit.
     * @return The CashRegisterAudit object if found, otherwise null.
     * @throws SystemException if there is a problem accessing the system resources.
     *
     * @AIGeneratedComment.
     */
    public CashRegisterAudit getByCashRegisterIdAndStatus(String cashRegisterId, int status) throws SystemException
    {
        return this.cashRegisterAuditPersistence.fetchByCashRegisterAudit(cashRegisterId, status, CompanyThreadLocal.getCompanyId());
    }
}
