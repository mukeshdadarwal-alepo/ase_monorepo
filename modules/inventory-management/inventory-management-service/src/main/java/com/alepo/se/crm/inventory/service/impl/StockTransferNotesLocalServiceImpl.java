/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.base.StockTransferNotesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the stock transfer notes local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.inventory.service.StockTransferNotesLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNotesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.StockTransferNotes", service = AopService.class)
public class StockTransferNotesLocalServiceImpl extends StockTransferNotesLocalServiceBaseImpl
{

    /**
     * Returns the list of stock-transfer note for affiliates.
     *
     * @param affiliateName the affiliate name
     * @return the affiliate stocks
     * @throws SystemException the system exception
     */
    public List<StockTransferNotes> getAffiliateStocks(String affiliateName) throws SystemException
    {
        return this.stockTransferNotesPersistence.findByAffiliateStock(affiliateName);
    }
}