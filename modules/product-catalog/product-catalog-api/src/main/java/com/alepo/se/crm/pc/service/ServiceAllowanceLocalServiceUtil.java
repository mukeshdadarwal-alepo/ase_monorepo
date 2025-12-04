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
package com.alepo.se.crm.pc.service;

import com.alepo.se.crm.pc.model.ServiceAllowance;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ServiceAllowance. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ServiceAllowanceLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowanceLocalService
 * @generated
 */
public class ServiceAllowanceLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceAllowanceLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the service allowance to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was added
     * @throws SystemException
     */
    public static ServiceAllowance addServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        return getService().addServiceAllowance(serviceAllowance);
    }


    /**
     * Clears the cache of service allowances. This method should be called when the
     * cached data is no longer valid or needs to be refreshed.
     *
     * @AIGeneratedComment.
     */
    public static void clearCache()
    {
        getService().clearCache();
    }


    /**
     * Clones the service allowance from one service option to another. This method copies
     * the allowance configurations from an existing service option to a new one.
     *
     * @param oldServiceOptionIndex The index of the service option from which to clone
     *            allowances.
     * @param newServiceOptionIndex The index of the service option to which the
     *            allowances will be cloned.
     * @throws SystemException if there is an error during the cloning
     *             process. @AIGeneratedComment.
     */
    public static void cloneServiceAllowance(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        getService().cloneServiceAllowance(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service allowance with the primary key. Does not add the service
     * allowance to the database.
     *
     * @param ServiceAllowanceIndex the primary key for the new service allowance
     * @return the new service allowance
     */
    public static ServiceAllowance createServiceAllowance(long ServiceAllowanceIndex)
    {
        return getService().createServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws PortalException if a service allowance with the primary key could not be
     *             found
     */
    public static ServiceAllowance deleteServiceAllowance(long ServiceAllowanceIndex) throws PortalException
    {
        return getService().deleteServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * Deletes the service allowance from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was removed
     * @throws SystemException
     */
    public static ServiceAllowance deleteServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        return getService().deleteServiceAllowance(serviceAllowance);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static ServiceAllowance fetchServiceAllowance(long ServiceAllowanceIndex)
    {
        return getService().fetchServiceAllowance(ServiceAllowanceIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the service allowance with the primary key.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance
     * @throws PortalException if a service allowance with the primary key could not be
     *             found
     */
    public static ServiceAllowance getServiceAllowance(long ServiceAllowanceIndex) throws PortalException
    {
        return getService().getServiceAllowance(ServiceAllowanceIndex);
    }


    /**
     * Returns a range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of service allowances
     */
    public static List<ServiceAllowance> getServiceAllowances(int start, int end)
    {
        return getService().getServiceAllowances(start, end);
    }


    /**
     * Returns the number of service allowances.
     *
     * @return the number of service allowances
     */
    public static int getServiceAllowancesCount()
    {
        return getService().getServiceAllowancesCount();
    }


    /**
     * Retrieves a specific service bank based on the bank type and service option
     * indices. This method fetches a single service allowance bank from the system using
     * its identifying indices.
     *
     * @param bankTyeIndex The index of the bank type.
     * @param serviceOptionIndex The index of the service option.
     * @return The retrieved service allowance bank object, or null if not found.
     * @throws SystemException if there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static ServiceAllowance getServiceBank(Long bankTyeIndex, Long serviceOptionIndex) throws SystemException
    {
        return getService().getServiceBank(bankTyeIndex, serviceOptionIndex);
    }


    /**
     * Retrieves all service banks associated with a given service option. This method
     * fetches a list of all service allowance banks linked to a specific service option.
     *
     * @param serviceOptionIndex The index of the service option for which to retrieve the
     *            banks.
     * @return A list of service allowance banks associated with the specified service
     *         option.
     * @throws SystemException if there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public static List<ServiceAllowance> getServiceOptionBanks(long serviceOptionIndex) throws SystemException
    {
        return getService().getServiceOptionBanks(serviceOptionIndex);
    }


    /**
     * Adds a new service bank with the specified value to a service option. This method
     * creates a new service allowance bank and associates it with the given service
     * option.
     *
     * @param bankValue The value to assign to the new service bank.
     * @param serviceOptionIndex The index of the service option to which the new bank
     *            will be added.
     * @return The newly created service allowance bank object.
     * @throws SystemException if there is an error during the creation process.
     * @throws AlepoRollBackException if a rollback occurs during the process.
     * @throws PortalException if a portal-specific exception occurs. @AIGeneratedComment.
     */
    public static ServiceAllowance serviceBankAdd(String bankValue, Long serviceOptionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().serviceBankAdd(bankValue, serviceOptionIndex);
    }


    /**
     * Deletes all service banks associated with the specified service option. This method
     * removes all service allowance banks linked to a service option from persistent
     * storage.
     *
     * @param serviceOptionIndex The index of the service option whose banks are to be
     *            deleted.
     * @throws SystemException if there is an error during the deletion
     *             process. @AIGeneratedComment.
     */
    public static void serviceBanksDelete(Long serviceOptionIndex) throws SystemException
    {
        getService().serviceBanksDelete(serviceOptionIndex);
    }


    /**
     * Updates the service allowance in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceAllowanceLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceAllowance the service allowance
     * @return the service allowance that was updated
     * @throws SystemException
     */
    public static ServiceAllowance updateServiceAllowance(ServiceAllowance serviceAllowance) throws SystemException
    {
        return getService().updateServiceAllowance(serviceAllowance);
    }


    public static ServiceAllowanceLocalService getService()
    {
        return _service;
    }

    private static volatile ServiceAllowanceLocalService _service;
}