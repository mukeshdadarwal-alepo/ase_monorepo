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
package com.alepo.product.ase.service.impl;

import com.alepo.product.ase.generic.Request;
import com.alepo.product.ase.generic.Response;
import com.alepo.product.ase.service.FunctionalDomainServiceUtil;
import com.alepo.product.ase.service.base.BusinessDomainServiceBaseImpl;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.transaction.Transactional;

import java.util.Date;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the business domain remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.BusinessDomainService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainServiceBaseImpl
 */
@Component(property = {"json.web.service.context.name=ase", "json.web.service.context.path=BusinessDomain"}, service = AopService.class)
public class BusinessDomainServiceImpl extends BusinessDomainServiceBaseImpl
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BusinessDomainService#ASE_BusinessService(com.
     * alepo.product.ase.generic.Request, java.lang.String)
     */
    @Transactional(enabled = false)
    public Response ASE_BusinessService(Request request, String operation) throws AlepoRollBackException
    {
        request.setSalt("ALEPOSOAPSALT");
        return FunctionalDomainServiceUtil.process(request, operation);
    }


    @Transactional(enabled = false)
    public Map<String, String> getConfigByGroup(String groupName)
    {
        Map<String, String> configuration = ConfUtil.getConfiguration("admin", "", groupName);
        configuration.put("serverDateTime", AjaxHelper.formatDate(new Date()));
        return configuration;
    }
}