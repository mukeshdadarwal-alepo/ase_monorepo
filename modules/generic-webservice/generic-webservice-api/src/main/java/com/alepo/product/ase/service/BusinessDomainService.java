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
package com.alepo.product.ase.service;

import com.alepo.product.ase.exception.*;
import com.alepo.product.ase.generic.Request;
import com.alepo.product.ase.generic.Response;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.jsonwebservice.JSONWebService;
import com.liferay.portal.kernel.security.access.control.AccessControlled;
import com.liferay.portal.kernel.service.BaseService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;

import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the remote service interface for BusinessDomain. Methods of this service are
 * expected to have security checks based on the propagated JAAS credentials because this
 * service can be accessed remotely.
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainServiceUtil
 * @generated
 */
@AccessControlled
@JSONWebService
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface BusinessDomainService extends BaseService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.product.ase.service.impl.BusinessDomainServiceImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     * Consume the business domain remote service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * BusinessDomainServiceUtil} if injection and service tracking are not available.
     */
    @Transactional(enabled = false)
    public Response ASE_BusinessService(Request request, String operation) throws AlepoRollBackException;


    @Transactional(enabled = false)
    public Map<String, String> getConfigByGroup(String groupName);


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();
}