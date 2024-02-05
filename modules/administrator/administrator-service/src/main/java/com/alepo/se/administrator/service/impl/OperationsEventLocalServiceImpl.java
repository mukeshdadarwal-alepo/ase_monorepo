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
package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.base.OperationsEventLocalServiceBaseImpl;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the operations event local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.OperationsEventLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsEventLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationsEvent", service = AopService.class)
public class OperationsEventLocalServiceImpl extends OperationsEventLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(OperationsEventLocalServiceImpl.class);


    /**
     * Returns the operation event object based on the command name (operation name).
     *
     * @param commandName the command name
     * @return the operations event
     * @throws NoSuchOperationsEventException the no such operations event exception
     * @throws SystemException the system exception
     */
    public OperationsEvent getOperationsEvent(String commandName) throws NoSuchOperationsEventException, SystemException
    {
        return this.operationsEventPersistence.findByCommandName(commandName);
    }


    /**
     * Fetches the fields to update according to the operation name.
     *
     * @param operationCode the operation code
     * @return String
     * @throws NoSuchOperationsEventException the no such operations event exception
     * @throws SystemException the system exception
     */
    public String getFieldsToUpdate(String operationCode) throws NoSuchOperationsEventException, SystemException
    {
        OperationsEvent operationEvent = getOperationsEvent(operationCode);
        return operationEvent.getFieldsUpdated();
    }


    /**
     * Returns the entity classes.
     *
     * @param operationCode the operation code
     * @return the entity classes
     * @throws NoSuchOperationsEventException the no such operations event exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public String getEntityClasses(String operationCode) throws NoSuchOperationsEventException, SystemException, AlepoRollBackException
    {
        OperationsEvent operationEvent = getOperationsEvent(operationCode);
        String enityClass = operationEvent.getEntityClass();
        if (StringUtils.isBlank(enityClass))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_OPERATION_EVENT_NOT_CONFIGURED);
        }
        return enityClass;
    }


    @Override
    public OperationsEvent updateOperationsEvent(OperationsEvent operationsEvent) throws SystemException
    {
        OperationsEvent operationsEventObj = super.updateOperationsEvent(operationsEvent);
        return operationsEventObj;
    }
}