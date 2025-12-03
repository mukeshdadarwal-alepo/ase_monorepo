package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.service.base.AirtimeReversalsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing AirtimeReversals entities.
 *
 * This service handles the business logic for fetching, updating, and persisting
 * AirtimeReversals data to the local database. It extends the base service implementation
 * to leverage common functionality and ensure consistency across service layers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.AirtimeReversals", service = AopService.class)
public class AirtimeReversalsLocalServiceImpl extends AirtimeReversalsLocalServiceBaseImpl
{

    /**
     * Retrieves the AirtimeReversals entity associated with the specified dispatch order
     * detail index.
     *
     * @param index The index of the dispatch order detail to fetch the corresponding
     *            AirtimeReversals entity.
     * @return The AirtimeReversals entity if found, otherwise null.
     *
     * @AIGeneratedComment.
     */
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long index)
    {
        try
        {
            return airtimeReversalsPersistence.fetchBydispatchOrderDetailIndex(index, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            return null;
        }
    }
}