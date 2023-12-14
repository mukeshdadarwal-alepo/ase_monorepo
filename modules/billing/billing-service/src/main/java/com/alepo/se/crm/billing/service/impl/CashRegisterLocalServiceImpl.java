/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.billing.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.CashRegister;
import com.alepo.se.crm.billing.service.base.CashRegisterLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the cash register local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.billing.service.CashRegisterLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.billing.model.CashRegister",
	service = AopService.class
)
public class CashRegisterLocalServiceImpl
	extends CashRegisterLocalServiceBaseImpl {

    public CashRegister getCashRegisterAsignee(String screenName) throws PortalException, SystemException
    {
        return this.cashRegisterPersistence.findByAssignedTo(screenName);
    }
	
   @Override 
   public CashRegister deleteCashRegister(CashRegister cashRegister) throws  SystemException,AlepoRollBackException  {
       DependentCheckUtil.getInstance().validateDependencies("cashRegister", cashRegister.getCashRegisterId(), cashRegister);
		return super.deleteCashRegister(cashRegister);	    
	}
	

}