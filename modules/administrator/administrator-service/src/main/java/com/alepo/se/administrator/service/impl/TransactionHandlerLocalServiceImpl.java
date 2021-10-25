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

package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.base.TransactionHandlerLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the transaction handler local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are
 * added, rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.TransactionHandlerLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security
 * checks based on the propagated JAAS credentials because this service can only
 * be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TransactionHandlerLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.TransactionHandler", service = AopService.class)
public class TransactionHandlerLocalServiceImpl extends TransactionHandlerLocalServiceBaseImpl {

	/** The _logger. */
	private static final Log _logger = LogFactoryUtil.getLog(TransactionHandlerLocalServiceImpl.class);

	/**
	 * Processes the request.
	 * 
	 * @param handlerObject the handler object
	 * @throws AlepoRollBackException      the alepo roll back exception
	 * @throws TransactionCommitExeception the transaction commit exeception
	 * @throws ErrorCodeProcessorException the error code processor exception
	 */
	public void process(TransactionCommitHandlerVO handlerObject)
			throws AlepoRollBackException, TransactionCommitExeception, ErrorCodeProcessorException {
	}
}