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
package com.alepo.se.crm.provisioning.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;


/**
 * @author Brian Wing Shun Chan
 */
public class ProvisioningTargetsImpl extends ProvisioningTargetsBaseImpl
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new provisioning target impl.
     */
    public ProvisioningTargetsImpl()
    {
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.model.ProvisioningTargets#setWebServiceEndPointPassword(java.
     * lang.String)
     */
    public void setWebServiceEndPointPassword(String password_)
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            String encryptedPassword = algo.encrypt(password_);
            if (encryptedPassword != null && !encryptedPassword.equals(algo.getAlgoConstantString()))
            {
                setEncryptedWebServiceEndPointPassword(encryptedPassword);
                setPasswordEncryptionMethod(Integer.parseInt(EncoderFactory.getEncryptionMethod(this.getClass().getName())));
            }
        }
        catch (Exception e)
        {
            // _log.info("Error while setting the encrypted password"+e.getMessage());
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.model.ProvisioningTargets#getWebServiceEndPointPassword()
     */
    public String getWebServiceEndPointPassword()
    {
        try
        {
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            return algo.decrypt(getEncryptedWebServiceEndPointPassword());
        }
        catch (Exception e)
        {
            return null;
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.model.impl.ProvisioningTargetsModelImpl#toString()
     */
    @Override
    public String toString()
    {
        return "{provisioningTargetIndex=" + this.getProvisioningTargetIndex() + ", provisioningTargetName=" + this.getProvisioningTargetName()
                + ", provisioningTargetLabel=" + this.getProvisioningTargetLabel() + ", targetDescription=" + this.getTargetDescription()
                + ", executionOrder=" + this.getExecutionOrder() + ", webServiceEndPoint=" + this.getWebServiceEndPoint() + ""
                + ", webServiceEndPointUser=" + this.getWebServiceEndPointUser() + ", active " + this.isActive() + ", async " + this.isAsync() + "}";
    }
}