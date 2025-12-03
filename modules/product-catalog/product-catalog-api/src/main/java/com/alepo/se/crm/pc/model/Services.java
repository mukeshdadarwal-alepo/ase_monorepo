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
 * The extended model interface for the Services service. Represents a row in the
 * &quot;services&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.pc.model.impl.ServicesImpl")
@ProviderType
public interface Services extends PersistedModel, ServicesModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.pc.model.impl.ServicesImpl</code> and rerun ServiceBuilder
     * to automatically copy the method declarations to this interface.
     */
    public static final Accessor<Services, Long> SERVICE_INDEX_ACCESSOR = new Accessor<Services, Long>()
    {

        @Override
        public Long get(Services services)
        {
            return services.getServiceIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Services> getTypeClass()
        {
            return Services.class;
        }
    };


    /**
     * Retrieves the add command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to add or activate a service. It is an essential part of the
     * service provisioning process, enabling the integration with external systems.
     *
     * @param targetSystem The target system where the service is to be added.
     * @return The add command string for the specified target
     *         system. @AIGeneratedComment.
     */
    public String getAddCommmandByTarget(String targetSystem);


    /**
     * Retrieves the update command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to update a service. It supports service lifecycle management by
     * enabling updates to services in external systems.
     *
     * @param targetSystem The target system where the service is to be updated.
     * @return The update command string for the specified target
     *         system. @AIGeneratedComment.
     */
    public String getUpdateCommmandByTarget(String targetSystem);


    /**
     * Retrieves the remove command for a given target system.
     *
     * This method is used to obtain the specific command that should be sent to an
     * external system to remove or deactivate a service. It is part of the service
     * lifecycle management where services may need to be removed from external systems.
     *
     * @param targetSystem The target system from which the service is to be removed.
     * @return The remove command string for the specified target
     *         system. @AIGeneratedComment.
     */
    public String getRemoveCommmandByTarget(String targetSystem);


    /**
     * Fetches the service type value as a JSON object.
     *
     * This method retrieves service type information from the system, which is typically
     * used for processing service-related operations. The result is formatted as a JSON
     * object for easy manipulation and integration with other components.
     *
     * @return A JSONObject containing the service type value.
     * @throws SystemException if there is a system-related exception.
     * @throws AlepoRollBackException if there is an exception that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public com.liferay.portal.kernel.json.JSONObject fetchServiceTypeValue()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if an external activation is required for the service.
     *
     * This method checks specific business rules or conditions to decide if an external
     * system needs to be notified about an activation event.
     *
     * @return True if external activation is required, false otherwise.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-related
     *             exception. @AIGeneratedComment.
     */
    public boolean isExternalActivationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if an external cancellation is required for the service.
     *
     * This method checks specific business rules or conditions to decide if an external
     * system needs to be notified about a cancellation event.
     *
     * @return True if external cancellation is required, false otherwise.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-related
     *             exception. @AIGeneratedComment.
     */
    public boolean isExternalCancellationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;
}