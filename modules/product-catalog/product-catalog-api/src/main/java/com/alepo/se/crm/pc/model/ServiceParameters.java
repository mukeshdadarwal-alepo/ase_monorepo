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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ServiceParameters service. Represents a row in the
 * &quot;ServiceParameters&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.pc.model.impl.ServiceParametersImpl")
@ProviderType
public interface ServiceParameters extends PersistedModel, ServiceParametersModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.pc.model.impl.ServiceParametersImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<ServiceParameters, Long> SERVICE_PARAMETER_INDEX_ACCESSOR = new Accessor<ServiceParameters, Long>()
    {

        @Override
        public Long get(ServiceParameters serviceParameters)
        {
            return serviceParameters.getServiceParameterIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ServiceParameters> getTypeClass()
        {
            return ServiceParameters.class;
        }
    };


    /**
     * Retrieves the default value of a service parameter.
     *
     * @return The default value of the service parameter. @AIGeneratedComment.
     */
    public String getDefaultValue();


    /**
     * Sets the default value for a service parameter.
     *
     * @param value_ The default value to set for the service
     *            parameter. @AIGeneratedComment.
     */
    public void setDefaultValue(String value_);


    /**
     * Checks if the current service parameters are set as identifiers for an addon.
     *
     * @return True if the current service parameters are identifiers for an addon, false
     *         otherwise. @AIGeneratedComment.
     */
    public boolean isIdentifierForAddon();


    /**
     * Determines if the service option at the specified index is an identifier for an
     * addon.
     *
     * @param serviceOptionIndex The index of the service option to check.
     * @return True if the service option at the given index is an identifier for an
     *         addon, false otherwise. @AIGeneratedComment.
     */
    public boolean isIdentifierForAddon(int serviceOptionIndex);
}