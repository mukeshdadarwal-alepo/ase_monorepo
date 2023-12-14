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

import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.AccountsSwitchFeesLocalServiceBaseImpl;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the accounts switch fees local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.AccountsSwitchFees", service = AopService.class)
public class AccountsSwitchFeesLocalServiceImpl extends AccountsSwitchFeesLocalServiceBaseImpl
{

    /*
     * Returns the account switch fees.
     * 
     * @see
     * com.alepo.product.ase.service.AccountsSwitchFeesLocalService#getAccountsSwitchFeess
     * (java.util.Map, int, int, java.lang.String)
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<AccountsSwitchFees> getAccountsSwitchFeess(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String operationCode)
            throws SystemException
    {
        DynamicQuery dynamicQuery = AccountsSwitchFeesLocalServiceUtil.dynamicQuery();
        if (ctxMap.containsKey("adminImmediate"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("switchProductEOP"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminPeriodEnd", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct") && StringPoolExt.SOURCE_WSRC.equalsIgnoreCase(ContextHelperUtil.getSubsystem()))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (operationCode.equalsIgnoreCase("SwitchProduct"))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("adminImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "now".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userImmediate", true));
        }
        else if (ctxMap.containsKey("switchType") && "eop".equalsIgnoreCase(String.valueOf(ctxMap.get("switchType"))))
        {
            dynamicQuery = dynamicQuery.add(RestrictionsFactoryUtil.eq("userPeriodEnd", true));
        }
        DynamicQuery query = dynamicQuery.add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("origAccountIndex").eq(0),
                PropertyFactoryUtil.forName("origAccountIndex").eq(productIndex)));
        query.add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("destAccountIndex").eq(0),
                PropertyFactoryUtil.forName("destAccountIndex").eq(destProductIndex)));
        List<AccountsSwitchFees> listAccountsSwitchFees = (List) AccountsSwitchFeesLocalServiceUtil.dynamicQuery(query);
        return listAccountsSwitchFees;
    }


    /*
     * Returns the account switch fees.
     * 
     * @see
     * com.alepo.product.ase.service.AccountsSwitchFeesLocalService#getAccountSwithingFee
     * (java.util.Map, int, int, java.lang.String)
     */
    public AccountsSwitchFees getAccountSwithingFee(Map<String, Object> ctxMap, int productIndex, int destProductIndex, String OperationCode)
            throws PortalException, SystemException
    {
        List<AccountsSwitchFees> listAccountsSwitchFees = getAccountsSwitchFeess(ctxMap, productIndex, destProductIndex, OperationCode);
        AccountsSwitchFees accountsSwitchFee = null;
        if (listAccountsSwitchFees.size() == 1)
        {
            accountsSwitchFee = (AccountsSwitchFees) listAccountsSwitchFees.get(0);
        }
        else
        {
            for (AccountsSwitchFees accountsSwitchingFee : listAccountsSwitchFees)
            {
                if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() != 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() != 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
                else if (accountsSwitchingFee.getOrigAccountIndex() == 0 && accountsSwitchingFee.getDestAccountIndex() == 0)
                {
                    accountsSwitchFee = accountsSwitchingFee;
                    break;
                }
            }
        }
        return accountsSwitchFee;
    }
}