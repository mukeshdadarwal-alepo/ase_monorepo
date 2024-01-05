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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;
import com.alepo.se.crm.subscriber.service.base.BillTestTargetLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the bill test target local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.BillTestTargetLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTargetLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BillTestTarget", service = AopService.class)
public class BillTestTargetLocalServiceImpl extends BillTestTargetLocalServiceBaseImpl
{

    public BillTestTarget getByBillTestTargetName(String billTestTargetName) throws SystemException, NoSuchBillTestTargetException
    {
        return billTestTargetPersistence.findByBillTestTargetByTargetName(billTestTargetName);
    }


    /**
     * Purpose of this function is to check wither given bill target is associated with
     * Bill Test Users.
     * 
     * @throws AlepoRollBackException
     * 
     */
    public BillTestTarget deleteBillTestTarget(BillTestTarget billTestTarget) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("billTestTarget", billTestTarget.getBillTestTargetName(), billTestTarget);
        return super.deleteBillTestTarget(billTestTarget);
    }
}