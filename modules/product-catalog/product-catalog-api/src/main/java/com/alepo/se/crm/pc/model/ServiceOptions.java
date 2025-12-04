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
 * The extended model interface for the ServiceOptions service. Represents a row in the
 * &quot;serviceoptions&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.pc.model.impl.ServiceOptionsImpl")
@ProviderType
public interface ServiceOptions extends PersistedModel, ServiceOptionsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<ServiceOptions, Long> SERVICE_OPTION_INDEX_ACCESSOR = new Accessor<ServiceOptions, Long>()
    {

        @Override
        public Long get(ServiceOptions serviceOptions)
        {
            return serviceOptions.getServiceOptionIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ServiceOptions> getTypeClass()
        {
            return ServiceOptions.class;
        }
    };


    /**
     * Checks whether a bank is associated with the service options. This method could
     * throw a SystemException if there is an error accessing the system resources.
     *
     * @return True if a bank is associated, false otherwise.
     * @throws SystemException if there is a system-level error during the
     *             check. @AIGeneratedComment.
     */
    public boolean hasBank() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches the service associated with the current service options. This method may
     * throw exceptions if there are issues accessing the service.
     *
     * @return The Services object corresponding to the service options, or null if not
     *         found.
     * @throws PortalException if there is an issue with the portal's internal logic.
     * @throws SystemException if there is a system-level error while fetching the
     *             service. @AIGeneratedComment.
     */
    public Services fetchService() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the type of service option associated with this instance. If the service
     * option type does not exist, a NoSuchServiceOptionsException is thrown.
     *
     * @return The ServiceOptionType enum value representing the type of service option.
     * @throws NoSuchServiceOptionsException if the service option type cannot be found.
     * @throws SystemException if there is a system-level error while performing the
     *             operation. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.constants.ServiceOptionType getServiceOptionType()
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the current state of the object.
     *
     * @throws AlepoRollBackException If validation fails and a rollback is
     *             required. @AIGeneratedComment.
     */
    public void validate() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Fetches the credit limit token from the system.
     *
     * @return The fetched credit limit token.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related
     *             exception. @AIGeneratedComment.
     */
    public String fetchCreditLimitToken()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the name of the service.
     *
     * @return The name of the service. @AIGeneratedComment.
     */
    public String getServiceName();


    /**
     * Calculates the rating tokens based on current service data.
     *
     * @return The calculated rating tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public String calculateRatingTokens() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates priority tokens based on the service end date.
     *
     * @param serviceEndDate The end date of the service for which the priority tokens are
     *            calculated.
     * @return The calculated priority tokens.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is a system-related exception.
     * @throws AlepoRollBackException If there is an exception that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public String calaculateProrityTokens(java.util.Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates the service tokens for Closed User Group (CUG) service based on the old
     * service token and CUG ID.
     *
     * @param oldServiceToken The previous service token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated service token for the CUG service. @AIGeneratedComment.
     */
    public String calculateServiceTokensForCUGService(String oldServiceToken, String cugId);


    /**
     * Calculates the rating tokens for Closed User Group (CUG) service based on the old
     * rating token and CUG ID.
     *
     * @param oldRatingToken The previous rating token before updating the CUG service.
     * @param cugId The identifier of the CUG service.
     * @return The new calculated rating token for the CUG service. @AIGeneratedComment.
     */
    public String calculateRatingTokensForCUGService(String oldRatingToken, String cugId)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    /**
     * Checks if the inventory parameter is set in the current context.
     *
     * @return True if the inventory parameter exists, false
     *         otherwise. @AIGeneratedComment.
     */
    public boolean hasInventoryParameter();
}