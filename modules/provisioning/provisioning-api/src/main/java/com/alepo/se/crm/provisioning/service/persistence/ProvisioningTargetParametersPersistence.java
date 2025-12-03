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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning target parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParametersUtil
 * @generated
 */
@ProviderType
public interface ProvisioningTargetParametersPersistence extends BasePersistence<ProvisioningTargetParameters>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningTargetParametersUtil} to access the provisioning target parameters
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */

    /**
     * Returns all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    public java.util.List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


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
    public java.util.List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start,
            int end);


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
    public java.util.List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public java.util.List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache);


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
    public ProvisioningTargetParameters findByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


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
    public ProvisioningTargetParameters fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public ProvisioningTargetParameters findByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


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
    public ProvisioningTargetParameters fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public ProvisioningTargetParameters[] findByProvisioningTargetIndex_PrevAndNext(long targetParameterIndex, long provisioningTargetIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


    /**
     * Removes all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     */
    public void removeByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


    /**
     * Returns the number of provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
     */
    public int countByProvisioningTargetIndex(long provisioningTargetIndex, long companyId);


    /**
     * Returns all the provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    public java.util.List<ProvisioningTargetParameters> findByCompanyId(long companyId);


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
    public java.util.List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public java.util.List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache);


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
    public ProvisioningTargetParameters findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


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
    public ProvisioningTargetParameters fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public ProvisioningTargetParameters findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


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
    public ProvisioningTargetParameters fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public ProvisioningTargetParameters[] findByCompanyId_PrevAndNext(long targetParameterIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException;


    /**
     * Removes all the provisioning target parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning target parameters in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameters the provisioning target parameters
     */
    public void cacheResult(ProvisioningTargetParameters provisioningTargetParameters);


    /**
     * Caches the provisioning target parameterses in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameterses the provisioning target parameterses
     */
    public void cacheResult(java.util.List<ProvisioningTargetParameters> provisioningTargetParameterses);


    /**
     * Creates a new provisioning target parameters with the primary key. Does not add the
     * provisioning target parameters to the database.
     *
     * @param targetParameterIndex the primary key for the new provisioning target
     *            parameters
     * @return the new provisioning target parameters
     */
    public ProvisioningTargetParameters create(long targetParameterIndex);


    /**
     * Removes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public ProvisioningTargetParameters remove(long targetParameterIndex) throws NoSuchProvisioningTargetParametersException;


    public ProvisioningTargetParameters updateImpl(ProvisioningTargetParameters provisioningTargetParameters);


    /**
     * Returns the provisioning target parameters with the primary key or throws a
     * <code>NoSuchProvisioningTargetParametersException</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    public ProvisioningTargetParameters findByPrimaryKey(long targetParameterIndex) throws NoSuchProvisioningTargetParametersException;


    /**
     * Returns the provisioning target parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters, or <code>null</code> if a provisioning
     *         target parameters with the primary key could not be found
     */
    public ProvisioningTargetParameters fetchByPrimaryKey(long targetParameterIndex);


    /**
     * Returns all the provisioning target parameterses.
     *
     * @return the provisioning target parameterses
     */
    public java.util.List<ProvisioningTargetParameters> findAll();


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
    public java.util.List<ProvisioningTargetParameters> findAll(int start, int end);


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
    public java.util.List<ProvisioningTargetParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator);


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
    public java.util.List<ProvisioningTargetParameters> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning target parameterses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning target parameterses.
     *
     * @return the number of provisioning target parameterses
     */
    public int countAll();
}