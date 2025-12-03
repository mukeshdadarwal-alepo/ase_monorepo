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
package com.alepo.se.crm.tt.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link TTReplyDeptService}.
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDeptService
 * @generated
 */
public class TTReplyDeptServiceWrapper implements ServiceWrapper<TTReplyDeptService>, TTReplyDeptService
{

    public TTReplyDeptServiceWrapper(TTReplyDeptService ttReplyDeptService)
    {
        _ttReplyDeptService = ttReplyDeptService;
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _ttReplyDeptService.getOSGiServiceIdentifier();
    }


    @Override
    public TTReplyDeptService getWrappedService()
    {
        return _ttReplyDeptService;
    }


    @Override
    public void setWrappedService(TTReplyDeptService ttReplyDeptService)
    {
        _ttReplyDeptService = ttReplyDeptService;
    }

    private TTReplyDeptService _ttReplyDeptService;
}