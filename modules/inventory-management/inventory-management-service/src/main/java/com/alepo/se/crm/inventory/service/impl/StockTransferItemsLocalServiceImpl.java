package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.service.base.StockTransferItemsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing stock transfer items.
 *
 * This service handles the business logic associated with stock transfer items, such as
 * adding, updating, and retrieving stock transfer items within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferItems", service = AopService.class)
public class StockTransferItemsLocalServiceImpl extends StockTransferItemsLocalServiceBaseImpl
{

    /**
     * Retrieves a list of StockTransferItems associated with a given transfer note index.
     *
     * @param noteIndex The index of the transfer note to search for related stock
     *            transfer items.
     * @return A list of StockTransferItems corresponding to the specified note index.
     * @throws SystemException if there is an error accessing the data source.
     *
     * @AIGeneratedComment.
     */
    public List<StockTransferItems> getByTransferNoteIndex(long noteIndex) throws SystemException
    {
        return this.stockTransferItemsPersistence.findByNoteIndex(noteIndex, CompanyThreadLocal.getCompanyId());
    }
}