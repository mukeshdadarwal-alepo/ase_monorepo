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

package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * The extended model implementation for the ServiceParameters service. Represents a row in the &quot;ServiceParameters&quot; database table, with each column mapped to a property of this class.
 *
 * <p>
 * Helper methods and all application logic should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.pc.model.ServiceParameters</code> interface.
 * </p>
 *
 * @author Brian Wing Shun Chan
 */
public class ServiceParametersImpl extends ServiceParametersBaseImpl {
    
    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;

    /**
     * Instantiates a new service parameters impl.
     */
    public ServiceParametersImpl()
    {
    }

    /* Returns the default value.
     * @see com.alepo.product.ase.model.ServiceParameters#getDefaultValue()
     */
    public String getDefaultValue()
    {
        try
        {
            if(this.getValueInputControl()==9||this.getValueInputControl()==10){
                
                EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
                return algo.decrypt(this.getValue());
            }
            return this.getValue();
        }
        catch (Exception e)
        {
            // _log.debug("Decryption Error"+e);
            return null;
        }
    }

    /* Sets the default value.
     * @see com.alepo.product.ase.model.ServiceParameters#setDefaultValue(java.lang.String)
     */
    public void setDefaultValue(String value_)
    {
        try
        {
            if(this.getValueInputControl()==9||this.getValueInputControl()==10){
                EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
                String encryptedValue = algo.encrypt(value_);
                if (encryptedValue != null && !encryptedValue.equals(algo.getAlgoConstantString()))
                {
                    this.setValue(encryptedValue);
                }
            }else{
                this.setValue(value_);
            }
            
        }
        catch (Exception e)
        {
            // _log.info("Error while setting the encrypted password"+e.getMessage());
        }
        
    }


    public boolean isIdentifierForAddon()
    {
        boolean isIdentifierForAddon = false;
        try
        {
            Services service = ServicesLocalServiceUtil.getServices((long) this.getServiceIndex());
            List<Services> servicesList = ServicesLocalServiceUtil.getServicesBySubscriptionType(service.getSubscriptionType());
            Set<String> identifierParameterSet = new LinkedHashSet<>();
            for (Services service1 : servicesList)
            {
                identifierParameterSet
                        .addAll(ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameterNameSet((int)service1.getServiceIndex()));
            }
            isIdentifierForAddon = (identifierParameterSet.contains(this.getParameterName().toLowerCase()) && !this.isServiceIdentifier());
        }
        catch (PortalException | SystemException e)
        {
        }
        return isIdentifierForAddon;
    }
}