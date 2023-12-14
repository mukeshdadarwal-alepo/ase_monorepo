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
package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException;
import com.alepo.se.crm.pc.model.TaxTypesExtended;
import com.alepo.se.crm.pc.service.base.TaxTypesExtendedLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the tax types extended local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.TaxTypesExtendedLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesExtendedLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.TaxTypesExtended", service = AopService.class)
public class TaxTypesExtendedLocalServiceImpl extends TaxTypesExtendedLocalServiceBaseImpl
{

    public TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex)
    {
        try
        {
            return taxTypesExtendedPersistence.findByTaxTypeIndex(taxTypeIndex);
        }
        catch (NoSuchTaxTypesExtendedException | SystemException e)
        {
            return null;
        }
    }
}