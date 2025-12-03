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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the provisioning target parameters service. This utility
 * wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ProvisioningTargetParametersPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParametersPersistence
 * @generated
 */
public class ProvisioningTargetParametersUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */

    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(ProvisioningTargetParameters provisioningTargetParameters)
    {
        getPersistence().clearCache(provisioningTargetParameters);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, ProvisioningTargetParameters> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningTargetParameters> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningTargetParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningTargetParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningTargetParameters update(ProvisioningTargetParameters provisioningTargetParameters)
    {
        return getPersistence().update(provisioningTargetParameters);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningTargetParameters update(ProvisioningTargetParameters provisioningTargetParameters, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningTargetParameters, serviceContext);
    }


    /**
     * Returns all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns a range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    public static ProvisioningTargetParameters findByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByProvisioningTargetIndex_First(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters, or <code>null</code> if
     *         a matching provisioning target parameters could not be found
     */
    public static ProvisioningTargetParameters fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetIndex_First(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    public static ProvisioningTargetParameters findByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByProvisioningTargetIndex_Last(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters, or <code>null</code> if a
     *         matching provisioning target parameters could not be found
     */
    public static ProvisioningTargetParameters fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetIndex_Last(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the provisioning target parameterses before and after the current
     * provisioning target parameters in the ordered set where provisioningTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param targetParameterIndex the primary key of the current provisioning target
     *            parameters
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public static ProvisioningTargetParameters[] findByProvisioningTargetIndex_PrevAndNext(long targetParameterIndex, long provisioningTargetIndex,
            long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByProvisioningTargetIndex_PrevAndNext(targetParameterIndex, provisioningTargetIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     */
    public static void removeByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        getPersistence().removeByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns the number of provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
     */
    public static int countByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        return getPersistence().countByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns all the provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning target parameterses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    public static ProvisioningTargetParameters findByCompanyId_First(long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters, or <code>null</code> if
     *         a matching provisioning target parameters could not be found
     */
    public static ProvisioningTargetParameters fetchByCompanyId_First(long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    public static ProvisioningTargetParameters findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters, or <code>null</code> if a
     *         matching provisioning target parameters could not be found
     */
    public static ProvisioningTargetParameters fetchByCompanyId_Last(long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning target parameterses before and after the current
     * provisioning target parameters in the ordered set where companyId = &#63;.
     *
     * @param targetParameterIndex the primary key of the current provisioning target
     *            parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public static ProvisioningTargetParameters[] findByCompanyId_PrevAndNext(long targetParameterIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByCompanyId_PrevAndNext(targetParameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning target parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning target parameters in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameters the provisioning target parameters
     */
    public static void cacheResult(ProvisioningTargetParameters provisioningTargetParameters)
    {
        getPersistence().cacheResult(provisioningTargetParameters);
    }


    /**
     * Caches the provisioning target parameterses in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameterses the provisioning target parameterses
     */
    public static void cacheResult(List<ProvisioningTargetParameters> provisioningTargetParameterses)
    {
        getPersistence().cacheResult(provisioningTargetParameterses);
    }


    /**
     * Creates a new provisioning target parameters with the primary key. Does not add the
     * provisioning target parameters to the database.
     *
     * @param targetParameterIndex the primary key for the new provisioning target
     *            parameters
     * @return the new provisioning target parameters
     */
    public static ProvisioningTargetParameters create(long targetParameterIndex)
    {
        return getPersistence().create(targetParameterIndex);
    }


    /**
     * Removes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public static ProvisioningTargetParameters remove(long targetParameterIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().remove(targetParameterIndex);
    }


    public static ProvisioningTargetParameters updateImpl(ProvisioningTargetParameters provisioningTargetParameters)
    {
        return getPersistence().updateImpl(provisioningTargetParameters);
    }


    /**
     * Returns the provisioning target parameters with the primary key or throws a
     * <code>NoSuchProvisioningTargetParametersException</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public static ProvisioningTargetParameters findByPrimaryKey(long targetParameterIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException
    {
        return getPersistence().findByPrimaryKey(targetParameterIndex);
    }


    /**
     * Returns the provisioning target parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters, or <code>null</code> if a provisioning
     *         target parameters with the primary key could not be found
     */
    public static ProvisioningTargetParameters fetchByPrimaryKey(long targetParameterIndex)
    {
        return getPersistence().fetchByPrimaryKey(targetParameterIndex);
    }


    /**
     * Returns all the provisioning target parameterses.
     *
     * @return the provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning target parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findAll(int start, int end, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning target parameterses
     */
    public static List<ProvisioningTargetParameters> findAll(int start, int end, OrderByComparator<ProvisioningTargetParameters> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning target parameterses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning target parameterses.
     *
     * @return the number of provisioning target parameterses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningTargetParametersPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningTargetParametersPersistence, ProvisioningTargetParametersPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningTargetParametersPersistence.class);
        ServiceTracker<ProvisioningTargetParametersPersistence, ProvisioningTargetParametersPersistence> serviceTracker = new ServiceTracker<ProvisioningTargetParametersPersistence, ProvisioningTargetParametersPersistence>(
                bundle.getBundleContext(), ProvisioningTargetParametersPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}