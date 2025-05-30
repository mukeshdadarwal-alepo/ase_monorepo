package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.exception.NoSuchSalesOrderException;
import com.alepo.se.crm.inventory.model.SalesOrder;
import com.alepo.se.crm.inventory.service.base.SalesOrderLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for handling sales orders.
 *
 * This class implements the business logic associated with sales orders, extending the
 * base service implementation. It is typically used for actions that affect the sales
 * orders data that is stored locally within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.SalesOrder", service = AopService.class)
public class SalesOrderLocalServiceImpl extends SalesOrderLocalServiceBaseImpl
{

    /**
     * Retrieves the first undispached sales order for a given affiliate and system user.
     *
     * This method searches for orders that have not yet been dispatched, associated with
     * a specific affiliate and system user. If no such order exists, it returns null.
     *
     * @param affiliateIndex The index of the affiliate to match the order with.
     * @param systemUserIndex The index of the system user to match the order with.
     * @return The SalesOrder object if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public SalesOrder getUnDispatchedOrderByAffiliateAndSystemUser(Long affiliateIndex, Long systemUserIndex)
            throws NoSuchSalesOrderException, SystemException
    {
        return salesOrderPersistence.findByAffiliateIndexSystemUserIndex(affiliateIndex, systemUserIndex, false, CompanyThreadLocal.getCompanyId());
    }
}