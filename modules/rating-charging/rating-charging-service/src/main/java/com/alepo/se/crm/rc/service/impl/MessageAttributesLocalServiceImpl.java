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
package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.crm.rc.service.MessageAttributesLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.MessageAttributesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the message attributes local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.rc.service.MessageAttributesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see MessageAttributesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.MessageAttributes", service = AopService.class)
public class MessageAttributesLocalServiceImpl extends MessageAttributesLocalServiceBaseImpl
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.MessageAttributesLocalService#getDistinctVendorList()
     */
    public List<Object> getDistinctVendorList() throws SystemException
    {
        DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery()
                .setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")));
        return (List) MessageAttributesLocalServiceUtil.dynamicQuery(query);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.MessageAttributesLocalService#
     * getDistinctVendorListByFormId(int)
     */
    public List<Object> getDistinctVendorListByFormId(int formId) throws SystemException
    {
        DynamicQuery query = MessageAttributesLocalServiceUtil.dynamicQuery()
                .setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("vendorId")))
                .add(RestrictionsFactoryUtil.eq("formId", formId));
        return (List) MessageAttributesLocalServiceUtil.dynamicQuery(query);
    }
}
