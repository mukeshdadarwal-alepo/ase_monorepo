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

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.service.CreditTransferLimitsLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.CreditTransferLimitsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the credit transfer limits local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.CreditTransferLimitsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimitsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.CreditTransferLimits", service = AopService.class)
public class CreditTransferLimitsLocalServiceImpl extends CreditTransferLimitsLocalServiceBaseImpl
{

    public CreditTransferLimits addCreditTransferLimits(CreditTransferLimits creditTransferLimits) throws SystemException
    {
        DynamicQuery dynamicQuery = CreditTransferLimitsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("creditTransferPolicyIndex").eq(creditTransferLimits.getCreditTransferPolicyIndex()))
                .add(PropertyFactoryUtil.forName("limitType").eq(creditTransferLimits.getLimitType()))
                .add(PropertyFactoryUtil.forName("bankTypeIndex").eq(creditTransferLimits.getBankTypeIndex()));
        List<CreditTransferLimits> list = (List) CreditTransferLimitsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        if (list != null && list.size() > 0)
        {
            throw new SystemException();
        }
        return super.addCreditTransferLimits(creditTransferLimits);
    }


    /**
     * @param creditTransferPolicyIndex
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(long creditTransferPolicyIndex) throws PortalException, SystemException
    {
        return this.creditTransferLimitsPersistence.findByCreditTransferPolicyIndex(creditTransferPolicyIndex);
    }


    /**
     * @param creditTransferPolicyIndex
     * @param limitType
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public CreditTransferLimits findByPolicyLimitypeAndBank(long creditTransferPolicyIndex, int limitType, long bankTypeIndex)
    {
        try
        {
            return this.creditTransferLimitsPersistence.findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex);
        }
        catch (NoSuchCreditTransferLimitsException | SystemException e)
        {
            return null;
        }
    }
}