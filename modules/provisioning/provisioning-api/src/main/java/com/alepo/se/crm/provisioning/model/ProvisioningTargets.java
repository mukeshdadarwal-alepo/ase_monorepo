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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ProvisioningTargets service. Represents a row in
 * the &quot;ProvisioningTargets&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsImpl")
@ProviderType
public interface ProvisioningTargets extends PersistedModel, ProvisioningTargetsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface.
     */
    public static final Accessor<ProvisioningTargets, Long> PROVISIONING_TARGET_INDEX_ACCESSOR = new Accessor<ProvisioningTargets, Long>()
    {

        @Override
        public Long get(ProvisioningTargets provisioningTargets)
        {
            return provisioningTargets.getProvisioningTargetIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ProvisioningTargets> getTypeClass()
        {
            return ProvisioningTargets.class;
        }
    };


    /**
     * Sets the password for the web service endpoint authentication. This password is
     * stored securely and used during communication with the web service.
     *
     * @param password_ The password String to set for the web service
     *            endpoint. @AIGeneratedComment.
     */
    public void setWebServiceEndPointPassword(String password_);


    /**
     * Retrieves the password used for authenticating with the web service endpoint. This
     * method is typically used when establishing a secure connection with the web
     * service.
     *
     * @return The password as a String used for the web service endpoint
     *         authentication. @AIGeneratedComment.
     */
    public String getWebServiceEndPointPassword();


    /**
     * Overrides the standard toString method to provide a string representation of the
     * ProvisioningTargetsImpl object. This may include important state information useful
     * for logging or debugging purposes.
     *
     * @return A string representation of the ProvisioningTargetsImpl
     *         instance. @AIGeneratedComment.
     */
    public String toString();
}