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
package com.alepo.se.crm.reseller.service.impl;

import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.service.base.AffiliateAllowancesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Collections;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the affiliate allowances local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.reseller.service.AffiliateAllowancesLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowancesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.reseller.model.AffiliateAllowances", service = AopService.class)
public class AffiliateAllowancesLocalServiceImpl extends AffiliateAllowancesLocalServiceBaseImpl
{

    protected static final Log logger = LogFactoryUtil.getLog(AffiliateAllowancesLocalServiceImpl.class);


    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(long affiliateIndex, long bankTypeIndex)
    {
        try
        {
            return affiliateAllowancesPersistence.fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex);
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided affiliateIndex:" + affiliateIndex + " and bankTypeIndex:" + bankTypeIndex);
            return null;
        }
    }


    public List<AffiliateAllowances> findByAffiliateIndex(long affiliateIndex)
    {
        try
        {
            return affiliateAllowancesPersistence.findByAffiliateIndex(affiliateIndex);
        }
        catch (SystemException e)
        {
            logger.info("Couldn't find the record for the provided affiliateIndex:" + affiliateIndex);
        }
        return Collections.emptyList();
    }
}