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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.service.base.ProvisioningLogsLocalServiceBaseImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningLogsPK;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the provisioning logs local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are
 * added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security
 * checks based on the propagated JAAS credentials because this service can only
 * be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.ProvisioningLogs", service = AopService.class)
public class ProvisioningLogsLocalServiceImpl extends ProvisioningLogsLocalServiceBaseImpl {

	public ProvisioningLogs getByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex)
			throws NoSuchProvisioningLogsException, SystemException {
		return provisioningLogsPersistence.findByProvisioningTransactionIdAndUserIndex(provisioningTransactionId,
				userIndex);
	}

	public ProvisioningLogs getByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId,
			long userIndex, long dateOfProvisioning) throws NoSuchProvisioningLogsException, SystemException {
		return provisioningLogsPersistence.findByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId,
				userIndex, dateOfProvisioning);
	}

	public ProvisioningLogs getByProvisioningTransactionId(String provisioningTransactionId)
			throws NoSuchProvisioningLogsException, SystemException {
		return provisioningLogsPersistence.findByProvisioningTransactionId(provisioningTransactionId);
	}

	public List<ProvisioningLogs> getByUserIndexAndTransactionIndex(long userindex, long serviceTransactionIndex)
			throws NoSuchProvisioningLogsException, SystemException {
		return provisioningLogsPersistence.findByUserIndexAndTransactionIndex(userindex, serviceTransactionIndex);
	}

	public ProvisioningLogs getProvisioningLogs(long provisioningLogIndex, long dateOfProvisioning)
			throws NoSuchProvisioningLogsException, SystemException, PortalException {
		return provisioningLogsLocalService
				.getProvisioningLogs(new ProvisioningLogsPK(provisioningLogIndex, dateOfProvisioning));
	}

	public void deleteProvisioningLogs(long provisioningLogIndex, long dateOfProvisioning)
			throws SystemException, PortalException {
		ProvisioningLogsPK primaryKey = new ProvisioningLogsPK(provisioningLogIndex, dateOfProvisioning);
		provisioningLogsLocalService.deleteProvisioningLogs(primaryKey);
	}
}