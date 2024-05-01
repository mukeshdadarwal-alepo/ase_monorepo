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

import com.alepo.se.crm.pc.exception.NoSuchFeesTypeException;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.service.base.FeesTypeLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the fees type local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.FeesTypeLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FeesTypeLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.FeesType", service = AopService.class)
public class FeesTypeLocalServiceImpl extends FeesTypeLocalServiceBaseImpl
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    public FeesType findByName(String name) throws NoSuchFeesTypeException, SystemException
    {
        return this.feesTypePersistence.findByName(name);
    }


    public FeesType findByGLCode(int glCode)
    {
        try
        {
            return this.feesTypePersistence.findByGLCode(glCode);
        }
        catch (NoSuchFeesTypeException | SystemException e)
        {
            logger.trace(e.getCause());
            return null;
        }
    }


    /**
     * Finds FeesType by the fee category.
     * 
     * @param category The category of the fee
     * @return A list of FeesType found for the given fee category, or null if not found
     *         or an error occurs
     */
    public List<FeesType> findByFeeCategory(int category)
    {
        try
        {
            return this.feesTypePersistence.findByFeeCategory(category);
        }
        catch (SystemException e)
        {
            logger.error("An error occurred while finding FeesType by fee category: " + e.getMessage());
            return null;
        }
    }
}