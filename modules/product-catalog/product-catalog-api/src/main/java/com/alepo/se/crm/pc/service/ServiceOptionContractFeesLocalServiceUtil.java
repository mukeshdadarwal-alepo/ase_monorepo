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

import com.alepo.se.crm.pc.model.ServiceOptionContractFees;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ServiceOptionContractFees. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionContractFeesLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionContractFeesLocalService
 * @generated
 */
public class ServiceOptionContractFeesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionContractFeesLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the service option contract fees to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was added
     */
    public static ServiceOptionContractFees addServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees)
    {
        return getService().addServiceOptionContractFees(serviceOptionContractFees);
    }


    /**
     * Clones the contract fees associated with an old service option to a new service
     * option. This method is used when creating a new service option that should inherit
     * the contract fees from an existing service option.
     *
     * @param oldServiceOptionIndex The index of the old service option whose contract
     *            fees are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the
     *            contract fees will be associated.
     * @throws SystemException If there is a system-level error during the cloning
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    public static void cloneServiceOptionContractFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws PortalException, SystemException
    {
        getService().cloneServiceOptionContractFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    public static ServiceOptionContractFees createServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        return getService().createServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    public static ServiceOptionContractFees deleteServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException
    {
        return getService().deleteServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Deletes the service option contract fees from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was removed
     */
    public static ServiceOptionContractFees deleteServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees)
    {
        return getService().deleteServiceOptionContractFees(serviceOptionContractFees);
    }


    /**
     * Deletes all contract fees associated with a specific service option. This method is
     * typically called when a service option is being removed and all related contract
     * fees need to be cleaned up to maintain data integrity.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be deleted.
     * @throws SystemException If there is a system-level error during the deletion
     *             process.
     * @throws PortalException If there are issues specific to the portal's business
     *             logic. @AIGeneratedComment.
     */
    public static void deleteServiceOptionContractFeesByServiceOption(long serviceOptionIndex) throws PortalException, SystemException
    {
        getService().deleteServiceOptionContractFeesByServiceOption(serviceOptionIndex);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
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


    public static ServiceOptionContractFees fetchServiceOptionContractFees(long serviceOptionContractFeeIndex)
    {
        return getService().fetchServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Retrieves a specific service option contract fee entry based on the service option
     * index, GL code, and contract index. This method is used to locate a particular
     * contract fee entry that matches the given criteria, typically for display or
     * further processing.
     *
     * @param serviceOptionIndex The index of the service option to search within.
     * @param glCode The GL code associated with the contract fee.
     * @param contractIndex The index of the contract to which the fee is associated.
     * @return The matching ServiceOptionContractFees entry, or null if no match is found.
     * @throws SystemException If there is a system-level error during the search
     *             process. @AIGeneratedComment.
     */
    public static ServiceOptionContractFees findByContractSpecificFee(long serviceOptionIndex, long glCode, long contractIndex) throws SystemException
    {
        return getService().findByContractSpecificFee(serviceOptionIndex, glCode, contractIndex);
    }


    /**
     * Finds all contract fee entries associated with a given service option. This method
     * is typically used to retrieve all fees for a particular service option, for
     * example, when displaying them to an administrator or processing them as part of a
     * billing routine.
     *
     * @param serviceOptionIndex The index of the service option whose contract fees are
     *            to be retrieved.
     * @return A list of ServiceOptionContractFees associated with the specified service
     *         option. @AIGeneratedComment.
     */
    public static List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex)
    {
        return getService().findByServiceOption(serviceOptionIndex);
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
     * Returns the service option contract fees with the primary key.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws PortalException if a service option contract fees with the primary key
     *             could not be found
     */
    public static ServiceOptionContractFees getServiceOptionContractFees(long serviceOptionContractFeeIndex) throws PortalException
    {
        return getService().getServiceOptionContractFees(serviceOptionContractFeeIndex);
    }


    /**
     * Returns a range of all the service option contract feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    public static List<ServiceOptionContractFees> getServiceOptionContractFeeses(int start, int end)
    {
        return getService().getServiceOptionContractFeeses(start, end);
    }


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
     */
    public static int getServiceOptionContractFeesesCount()
    {
        return getService().getServiceOptionContractFeesesCount();
    }


    /**
     * Updates the service option contract fees in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionContractFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionContractFees the service option contract fees
     * @return the service option contract fees that was updated
     */
    public static ServiceOptionContractFees updateServiceOptionContractFees(ServiceOptionContractFees serviceOptionContractFees)
    {
        return getService().updateServiceOptionContractFees(serviceOptionContractFees);
    }


    public static ServiceOptionContractFeesLocalService getService()
    {
        return _service;
    }

    private static volatile ServiceOptionContractFeesLocalService _service;
}