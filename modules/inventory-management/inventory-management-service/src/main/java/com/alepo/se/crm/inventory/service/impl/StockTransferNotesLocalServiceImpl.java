package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.base.StockTransferNotesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Implements the local service layer to manage stock transfer notes.
 *
 * This class provides functionality to add, retrieve, and manage stock transfer notes
 * within the system. It extends StockTransferNotesLocalServiceBaseImpl to inherit base
 * service implementations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferNotes", service = AopService.class)
public class StockTransferNotesLocalServiceImpl extends StockTransferNotesLocalServiceBaseImpl
{

    /**
     * Retrieves a list of stock transfer notes for a given affiliate.
     *
     * @param affiliateName The name of the affiliate whose stock transfer notes are to be
     *            retrieved.
     * @return A list of StockTransferNotes associated with the specified affiliate name.
     * @throws SystemException if there is an issue accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<StockTransferNotes> getAffiliateStocks(String affiliateName) throws SystemException
    {
        return this.stockTransferNotesPersistence.findByAffiliateStock(affiliateName, CompanyThreadLocal.getCompanyId());
    }
}