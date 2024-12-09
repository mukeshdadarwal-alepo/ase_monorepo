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
package com.alepo.se.crm.pg.service.impl;

import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.service.base.WebPaymentResponseParamsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the web payment response params local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParamsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pg.model.WebPaymentResponseParams", service = AopService.class)
public class WebPaymentResponseParamsLocalServiceImpl extends WebPaymentResponseParamsLocalServiceBaseImpl
{

    public List<WebPaymentResponseParams> findByPaymentLogIndex(long paymentLogIndex)
    {
        try
        {
            return webPaymentResponseParamsPersistence.findByfetchByPaymentLogIndex(paymentLogIndex, CompanyThreadLocal.getCompanyId());
        }
        catch (Exception ex)
        {
            return new ArrayList<WebPaymentResponseParams>();
        }
    }
}