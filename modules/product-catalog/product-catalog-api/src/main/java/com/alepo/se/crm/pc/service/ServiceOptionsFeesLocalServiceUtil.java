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

import com.alepo.se.crm.pc.model.ServiceOptionsFees;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ServiceOptionsFees. This utility wraps
 * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionsFeesLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFeesLocalService
 * @generated
 */
public class ServiceOptionsFeesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.ServiceOptionsFeesLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the service options fees to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was added
     */
    public static ServiceOptionsFees addServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        return getService().addServiceOptionsFees(serviceOptionsFees);
    }


    /**
     * Clones the service option fees from an existing service option to a new service
     * option. This method is used to duplicate all fees associated with one service
     * option to another, effectively copying the fee structure.
     *
     * @param oldServiceOptionIndex The index of the existing service option whose fees
     *            are to be cloned.
     * @param newServiceOptionIndex The index of the new service option to which the fees
     *            will be cloned.
     * @throws SystemException If cloning the service option fees fails due to a
     *             system-level error. @AIGeneratedComment.
     */
    public static void cloneServiceOptionFees(long oldServiceOptionIndex, long newServiceOptionIndex) throws SystemException
    {
        getService().cloneServiceOptionFees(oldServiceOptionIndex, newServiceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new service options fees with the primary key. Does not add the service
     * options fees to the database.
     *
     * @param serviceOptionFeeIndex the primary key for the new service options fees
     * @return the new service options fees
     */
    public static ServiceOptionsFees createServiceOptionsFees(long serviceOptionFeeIndex)
    {
        return getService().createServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws PortalException if a service options fees with the primary key could not be
     *             found
     */
    public static ServiceOptionsFees deleteServiceOptionsFees(long serviceOptionFeeIndex) throws PortalException
    {
        return getService().deleteServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * Deletes the service options fees from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was removed
     */
    public static ServiceOptionsFees deleteServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        return getService().deleteServiceOptionsFees(serviceOptionsFees);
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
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


    public static ServiceOptionsFees fetchServiceOptionsFees(long serviceOptionFeeIndex)
    {
        return getService().fetchServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * Retrieves a list of service option fees for a given service option index. This
     * method is used to fetch all fees associated with a specific service option.
     *
     * @param serviceOptionIndex The index of the service option whose fees are to be
     *            retrieved.
     * @return A list of ServiceOptionsFees objects associated with the given service
     *         option index. @AIGeneratedComment.
     */
    public static List<ServiceOptionsFees> findByServiceOption(long serviceOptionIndex)
    {
        return getService().findByServiceOption(serviceOptionIndex);
    }


    /**
     * Retrieves a list of service option fees for a specific service option index and fee
     * category. This method filters the fees by the given service option and the
     * specified fee category.
     *
     * @param serviceOptionIndex The index of the service option whose fees are to be
     *            retrieved.
     * @param feeCategory The category to filter the fees by.
     * @return A list of ServiceOptionsFees objects that match the service option index
     *         and fee category. @AIGeneratedComment.
     */
    public static List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(long serviceOptionIndex, int feeCategory)
    {
        return getService().findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory);
    }


    /**
     * Finds a service option fee by its service option index and fee type index. This
     * method is used to retrieve a specific fee associated with a service option and a
     * particular fee type.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being retrieved.
     * @param feeTypeIndex The index of the fee type to match.
     * @return The ServiceOptionsFees object matching the service option and fee type
     *         indices, or null if not found.
     * @throws SystemException If retrieving the service option fee fails due to a
     *             system-level error. @AIGeneratedComment.
     */
    public static ServiceOptionsFees findByServiceOptionAndFeeType(long serviceOptionIndex, long feeTypeIndex) throws SystemException
    {
        return getService().findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex);
    }


    /**
     * Retrieves a service option fee by matching the service option index and the fee
     * type's general ledger (GL) code. This method is used to find a specific fee
     * associated with a service option that corresponds to a given GL code.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being retrieved.
     * @param glCode The general ledger code of the fee type to match.
     * @return The ServiceOptionsFees object matching the service option index and GL
     *         code, or null if not found.
     * @throws SystemException If retrieving the service option fee fails due to a
     *             system-level error. @AIGeneratedComment.
     */
    public static ServiceOptionsFees findByServiceOptionAndFeeTypeGLCode(long serviceOptionIndex, int glCode) throws SystemException
    {
        return getService().findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex, glCode);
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
     * Retrieves a list of reference columns from a specified reference table. This method
     * is typically used to obtain metadata about the columns of a table for dynamic
     * processing or validation purposes.
     *
     * @param referenceTable The name of the reference table from which to retrieve the
     *            column information.
     * @return A list of Objects representing the reference columns of the specified
     *         table.
     * @throws SystemException If retrieving the reference columns fails due to a
     *             system-level error. @AIGeneratedComment.
     */
    public static List<Object> getReferenceColumns(String referenceTable) throws SystemException
    {
        return getService().getReferenceColumns(referenceTable);
    }


    /**
     * Returns the service options fees with the primary key.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees
     * @throws PortalException if a service options fees with the primary key could not be
     *             found
     */
    public static ServiceOptionsFees getServiceOptionsFees(long serviceOptionFeeIndex) throws PortalException
    {
        return getService().getServiceOptionsFees(serviceOptionFeeIndex);
    }


    /**
     * Returns a range of all the service options feeses.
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
     * <code>com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of service options feeses
     */
    public static List<ServiceOptionsFees> getServiceOptionsFeeses(int start, int end)
    {
        return getService().getServiceOptionsFeeses(start, end);
    }


    /**
     * Returns the number of service options feeses.
     *
     * @return the number of service options feeses
     */
    public static int getServiceOptionsFeesesCount()
    {
        return getService().getServiceOptionsFeesesCount();
    }


    /**
     * Updates the details of a specific service option fee. This method allows for
     * modifying the fee amount, the pricing column, the multiplier, the formulation flag,
     * and the fee category for a given service option and fee type.
     *
     * @param serviceOptionIndex The index of the service option for which the fee is
     *            being updated.
     * @param feeTypeIndex The index of the fee type being updated.
     * @param feeAmount The new fee amount to be set.
     * @param optionFeePriceColumn The column name where the fee price is to be updated.
     * @param feeMultiplier The multiplier to be applied to the fee amount.
     * @param formulateFeeFlag A flag indicating whether the fee should be formulated.
     * @param feeCategory The category of the fee being updated.
     * @return The updated ServiceOptionsFees object reflecting the changes made.
     * @throws SystemException If updating the service option fees fails due to a
     *             system-level error. @AIGeneratedComment.
     */
    public static ServiceOptionsFees updateServiceOptionsFees(long serviceOptionIndex, long feeTypeIndex, double feeAmount,
            String optionFeePriceColumn, double feeMultiplier, boolean formulateFeeFlag, int feeCategory) throws SystemException
    {
        return getService().updateServiceOptionsFees(serviceOptionIndex, feeTypeIndex, feeAmount, optionFeePriceColumn, feeMultiplier,
                formulateFeeFlag, feeCategory);
    }


    /**
     * Updates the service options fees in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServiceOptionsFeesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceOptionsFees the service options fees
     * @return the service options fees that was updated
     */
    public static ServiceOptionsFees updateServiceOptionsFees(ServiceOptionsFees serviceOptionsFees)
    {
        return getService().updateServiceOptionsFees(serviceOptionsFees);
    }


    public static ServiceOptionsFeesLocalService getService()
    {
        return _service;
    }

    private static volatile ServiceOptionsFeesLocalService _service;
}