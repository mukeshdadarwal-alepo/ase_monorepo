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
     * Fetches the subscriber object for whom this service belongs.
     *
     * @return the subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public Subscriber fetchSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public com.alepo.se.crm.pc.constants.ServiceOptionType fetchServiceTransactionType()
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    public boolean isActive() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean hasInventoryParameter()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public ServicesTransactions deepClone();


    /**
     * Fetches the service option object.
     *
     * @return the service options
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOption()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public com.alepo.se.crm.pc.model.Services fetchService()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void updateTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    public void reSetTokens() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches the current service transaction state.
     *
     * @return the service transaction state
     */
    public com.alepo.se.crm.subscriber.enums.ServiceState fetchServiceTransactionState();


    public SubscriptionIdentifier fetchSubscriptionIdentifier();


    public String fetchSubscriptionType();


    public boolean isEsimService();


    public boolean isAllowEsimServiceCancellation(boolean forceCancellationOfEsimService, String iccidValue);


    public String getICCID();
}