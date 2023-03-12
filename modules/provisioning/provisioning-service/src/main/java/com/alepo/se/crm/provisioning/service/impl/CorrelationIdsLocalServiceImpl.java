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

package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.base.CorrelationIdsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the correlation IDs local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.provisioning.service.CorrelationIdsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CorrelationIdsLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.provisioning.model.CorrelationIds",
	service = AopService.class
)
public class CorrelationIdsLocalServiceImpl
	extends CorrelationIdsLocalServiceBaseImpl {

    @SuppressWarnings({"unchecked", "rawtypes"})
    public long getServiceTransactionIndex(long subscriptionIndex) throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CorrelationIdsLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("primaryKey.externalSystemName").eq("OCS"))
                .add(PropertyFactoryUtil.forName("externalSystemId").eq(String.valueOf(subscriptionIndex)));
        List<CorrelationIds> CorrelationIds = (List) CorrelationIdsLocalServiceUtil.dynamicQuery(query);
        if (CorrelationIds.isEmpty())
        {
            throw new AlepoRollBackException(ProvisioningErrorKeys.KEY_NO_SERVICE_TRANSACTION_FOUND);
        }
        else
        {
            return CorrelationIds.get(0).getServiceTransactionIndex();
        }
    }
}