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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CreditLineStatementService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementService
 * @generated
 */
public class CreditLineStatementServiceWrapper implements CreditLineStatementService, ServiceWrapper<CreditLineStatementService>
{

    public CreditLineStatementServiceWrapper(CreditLineStatementService creditLineStatementService)
    {
        _creditLineStatementService = creditLineStatementService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditLineStatementService.getOSGiServiceIdentifier();
    }


    @Override
    public CreditLineStatementService getWrappedService()
    {
        return _creditLineStatementService;
    }


    @Override
    public void setWrappedService(CreditLineStatementService creditLineStatementService)
    {
        _creditLineStatementService = creditLineStatementService;
    }

    private CreditLineStatementService _creditLineStatementService;
}