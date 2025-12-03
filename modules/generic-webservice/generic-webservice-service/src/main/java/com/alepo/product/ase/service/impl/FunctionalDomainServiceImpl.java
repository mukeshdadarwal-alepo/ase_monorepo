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
import com.alepo.product.ase.model.KeyParam;
import com.alepo.product.ase.service.base.FunctionalDomainServiceBaseImpl;
import com.alepo.product.ase.util.WSConverter;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.transaction.Transactional;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the functional domain remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.FunctionalDomainService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks
 * based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainServiceBaseImpl
 */
@Component(property = {"json.web.service.context.name=ase", "json.web.service.context.path=FunctionalDomain"}, service = AopService.class)
public class FunctionalDomainServiceImpl extends FunctionalDomainServiceBaseImpl
{

    /** The //_logger. */
    /** The _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(FunctionalDomainServiceImpl.class);


    /*
     * Processes the request.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#process(com.alepo.
     * product.ase.generic.Request, java.lang.String)
     */
    @Transactional(enabled = false)
    public Response process(Request request, String operation) throws AlepoRollBackException
    {
        StringBuffer buff = new StringBuffer("\n----- Input Parameters --------");
        buff.append("\nOperation=" + operation);
        buff.append("\n" + request);
        buff.append("\n--------------------------------");
        _logger.debug(buff.toString());
        Response response = new Response();
        response.setErrorCode("999999999");
        response.setErrorMessage("Unknown Error, Please contact Administrator");
        try
        {
            if (StringUtils.isEmpty(operation))
            {
                _logger.error("operation empty!!");
                response.setErrorCode("100000101");
                response.setErrorMessage("Missing Mandatory Parameter [ " + operation + "]");
            }
            else
            {
                response = WSConverter.process(request, operation);
            }
        }
        catch (Throwable th)
        {
            _logger.error(th.getMessage());
            th.printStackTrace();
            response.setErrorCode("99999");
            response.setErrorMessage("Unknown Error, Please contact Administrator");
        }
        buff = new StringBuffer("\n----- Response Parameters --------");
        buff.append("\nOperation=" + operation);
        buff.append("\nsessionId=" + request.getSessionId());
        buff.append("\n" + response);
        buff.append("\n--------------------------------");
        _logger.debug(buff.toString());
        return response;
    }


    /*
     * Returns the enum.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#getEnum(com.alepo.
     * product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response getEnum(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "getEnum");
    }


    /*
     * Terminates the session.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#terminateSession(com.
     * alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response terminateSession(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "terminateSession");
    }


    /*
     * Returns the failed logins.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#getFailedLogins(com.
     * alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response getFailedLogins(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "FailedLogin");
    }


    /*
     * Lists the account log.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#listAccountLog(com.
     * alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response listAccountLog(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "listAccountingLog");
    }


    /*
     * Returns the online sessions.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#getOnlineSessions(com.
     * alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response getOnlineSessions(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "listSession");
    }


    /*
     * Adds the user.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#addUserExt(com.alepo.
     * product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response addUserExt(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "addUser");
    }


    /*
     * Reads the user details.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#readUserDetailsExt(com.
     * alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response readUserDetailsExt(Request argVO) throws AlepoRollBackException
    {
        return process(argVO, "readUser");
    }


    /*
     * Updates the user details.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#updateUserDetailsExt(
     * com.alepo.product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response updateUserDetailsExt(Request argVO) throws AlepoRollBackException
    {
        String operationCode = null;
        KeyParam[] keyParams = argVO.getKeyParam();
        if (keyParams != null)
        {
            for (KeyParam keyParam : keyParams)
            {
                if (keyParam.getKey().equalsIgnoreCase("commandName"))
                {
                    operationCode = keyParam.getValue();
                }
            }
        }
        if (StringUtils.isEmpty(operationCode))
        {
            Response response = new Response();
            response.setErrorCode("100000101");
            response.setErrorMessage("Missing Mandatory Parameter [commandName]");
            return response;
        }
        return process(argVO, operationCode);
    }


    /*
     * Deletes the user.
     * 
     * @see com.alepo.product.ase.service.FunctionalDomainService#deleteUser(com.alepo.
     * product.ase.generic.Request)
     */
    @Transactional(enabled = false)
    public Response deleteUser(Request argVO) throws AlepoRollBackException, Exception
    {
        return process(argVO, "deleteAccount");
    }
}