package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.exception.NoSuchSalesReturnDetailException;
import com.alepo.se.crm.inventory.model.SalesReturnDetail;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.base.SalesReturnDetailLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing sales return details.
 *
 * This class implements the business logic for the local service, which is typically used
 * for database interactions that do not require remote service calls. It extends the base
 * implementation, adding any service-specific methods or logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.SalesReturnDetail", service = AopService.class)
public class SalesReturnDetailLocalServiceImpl extends SalesReturnDetailLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(SalesReturnDetailLocalServiceImpl.class);


    /**
     * Retrieves the SalesReturnDetail object associated with the given dispatch order
     * item index.
     *
     * @param dispatchOrderItemIndex The index of the dispatch order item for which the
     *            details are to be retrieved.
     * @return The SalesReturnDetail object corresponding to the dispatch order item
     *         index, or null if not found.
     *
     * @AIGeneratedComment.
     */
    public SalesReturnDetail getByDispatchOrderItemIndex(long dispatchOrderItemIndex)
    {
        SalesReturnDetail salesReturnDetail = SalesReturnDetailLocalServiceUtil.createSalesReturnDetail(0L);
        try
        {
            salesReturnDetail = salesReturnDetailPersistence.findByDispatchOrderItemIndex(dispatchOrderItemIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException | NoSuchSalesReturnDetailException e)
        {
            logger.warn("SalesReturnDetail corresponding to dispatchOrderItemIndex" + dispatchOrderItemIndex + " not found");
        }
        return salesReturnDetail;
    }
}