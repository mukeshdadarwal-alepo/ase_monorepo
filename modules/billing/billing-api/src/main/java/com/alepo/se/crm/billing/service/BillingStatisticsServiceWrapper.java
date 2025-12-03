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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BillingStatisticsService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatisticsService
 * @generated
 */
public class BillingStatisticsServiceWrapper implements BillingStatisticsService, ServiceWrapper<BillingStatisticsService>
{

    public BillingStatisticsServiceWrapper(BillingStatisticsService billingStatisticsService)
    {
        _billingStatisticsService = billingStatisticsService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _billingStatisticsService.getOSGiServiceIdentifier();
    }


    @Override
    public BillingStatisticsService getWrappedService()
    {
        return _billingStatisticsService;
    }


    @Override
    public void setWrappedService(BillingStatisticsService billingStatisticsService)
    {
        _billingStatisticsService = billingStatisticsService;
    }

    private BillingStatisticsService _billingStatisticsService;
}