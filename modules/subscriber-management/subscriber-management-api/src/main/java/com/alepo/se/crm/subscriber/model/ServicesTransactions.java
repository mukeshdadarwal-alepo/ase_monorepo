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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the ServicesTransactions service. Represents a row in
 * the &quot;servicestransactions&quot; database table, with each column mapped to a
 * property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsImpl")
@ProviderType
public interface ServicesTransactions extends PersistedModel, ServicesTransactionsModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsImpl</code> and
     * rerun ServiceBuilder to automatically copy the method declarations to this
     * interface.
     */
    public static final Accessor<ServicesTransactions, Long> SERVICE_TRANSACTION_INDEX_ACCESSOR = new Accessor<ServicesTransactions, Long>()
    {

        @Override
        public Long get(ServicesTransactions servicesTransactions)
        {
            return servicesTransactions.getServiceTransactionIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<ServicesTransactions> getTypeClass()
        {
            return ServicesTransactions.class;
        }
    };


    /**
     * Retrieves the subscriber associated with the service transaction. This method
     * attempts to fetch the subscriber entity related to the current service transaction.
     * It may throw exceptions if there are issues retrieving the subscriber.
     *
     * @return The Subscriber object associated with the transaction.
     * @throws PortalException if a portal-specific error occurs during the operation.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public Subscriber fetchSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the type of service transaction from the system. This method fetches the
     * service option type that is associated with the current transaction, and may throw
     * an exception if the service option does not exist.
     *
     * @return The ServiceOptionType associated with the transaction.
     * @throws NoSuchServiceOptionsException if the service option type cannot be found.
     * @throws SystemException if a system-level error occurs during the operation.
     * @throws PortalException if a portal-specific error occurs. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.constants.ServiceOptionType fetchServiceTransactionType()
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    /**
     * Checks if the service transaction is currently active. This method determines the
     * active status by checking relevant flags and conditions in the system.
     *
     * @return true if the service transaction is active, false otherwise.
     * @throws SystemException if a system-level error occurs during the operation.
     * @throws PortalException if a portal-specific error occurs. @AIGeneratedComment.
     */
    public boolean isActive() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Checks if the current service transaction includes inventory parameters. This
     * method determines whether there are parameters related to inventory management that
     * need to be considered during processing of the service transaction.
     *
     * @return true if inventory parameters are present; false otherwise.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public boolean hasInventoryParameter()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Creates a deep copy of the current ServicesTransactions instance. This method is
     * used to duplicate the current instance with all its properties, ensuring that
     * changes to the clone do not affect the original instance. This is particularly
     * useful in scenarios where an immutable snapshot of the current state is needed.
     *
     * @return A new ServicesTransactions instance that is a deep clone of the current
     *         one. @AIGeneratedComment.
     */
    public ServicesTransactions deepClone();


    /**
     * Fetches the current service options for a particular service. Service options may
     * include various settings and preferences that affect how the service is delivered
     * and billed. This method is used to retrieve those settings for further processing
     * or display.
     *
     * @return An instance of ServiceOptions containing the current settings for the
     *         service.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOption()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the service details associated with the current context. This method
     * accesses the underlying service management system to obtain all relevant details
     * about the service, such as service type, configuration, and status.
     *
     * @return An instance of Services containing the service details.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.model.Services fetchService()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Updates the tokens associated with a service based on the given service options.
     * This method is responsible for recalculating and persisting token values that may
     * affect user billing or service access, triggered by changes in service options.
     *
     * @param serviceOption The new service options to be considered for token updates.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public void updateTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    /**
     * Resets the tokens associated with the current context to their default state. This
     * method is typically called to clear any cached or stored tokens during a session or
     * after certain transactions, ensuring that subsequent operations use fresh tokens.
     *
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    public void reSetTokens() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches the current state of the service transaction. This method is used to
     * determine the status of a transaction associated with a service, which could be in
     * various states such as 'active', 'suspended', or 'terminated'.
     *
     * @return An enum of type ServiceState representing the current state of the service
     *         transaction. @AIGeneratedComment.
     */
    public com.alepo.se.crm.subscriber.enums.ServiceState fetchServiceTransactionState();


    /**
     * Obtains the unique identifier for the current subscription. The
     * SubscriptionIdentifier object encapsulates the necessary details to uniquely
     * identify a subscription within the system.
     *
     * @return An instance of SubscriptionIdentifier representing the unique ID of the
     *         subscription. @AIGeneratedComment.
     */
    public SubscriptionIdentifier fetchSubscriptionIdentifier();


    /**
     * Retrieves the type of subscription associated with the current context. This method
     * queries the underlying data store to determine the subscription type, which may
     * include values like 'prepaid' or 'postpaid'.
     *
     * @return The subscription type as a String. @AIGeneratedComment.
     */
    public String fetchSubscriptionType();


    public boolean isEsimService();


    public String getServiceParameterValue(String serviceParameterName);
}