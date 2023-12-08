/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link BillingPolicyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BillingPolicyLocalService
 * @generated
 */
public class BillingPolicyLocalServiceWrapper
	implements BillingPolicyLocalService,
			   ServiceWrapper<BillingPolicyLocalService> {

	public BillingPolicyLocalServiceWrapper(
		BillingPolicyLocalService billingPolicyLocalService) {

		_billingPolicyLocalService = billingPolicyLocalService;
	}

	/**
	 * Adds the billing policy to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param billingPolicy the billing policy
	 * @return the billing policy that was added
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy addBillingPolicy(
		com.alepo.se.crm.pc.model.BillingPolicy billingPolicy) {

		return _billingPolicyLocalService.addBillingPolicy(billingPolicy);
	}

	/**
	 * Creates a new billing policy with the primary key. Does not add the billing policy to the database.
	 *
	 * @param billingPolicyIndex the primary key for the new billing policy
	 * @return the new billing policy
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy createBillingPolicy(
		long billingPolicyIndex) {

		return _billingPolicyLocalService.createBillingPolicy(
			billingPolicyIndex);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _billingPolicyLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the billing policy from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param billingPolicy the billing policy
	 * @return the billing policy that was removed
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy deleteBillingPolicy(
		com.alepo.se.crm.pc.model.BillingPolicy billingPolicy) {

		return _billingPolicyLocalService.deleteBillingPolicy(billingPolicy);
	}

	/**
	 * Deletes the billing policy with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param billingPolicyIndex the primary key of the billing policy
	 * @return the billing policy that was removed
	 * @throws PortalException if a billing policy with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy deleteBillingPolicy(
			long billingPolicyIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _billingPolicyLocalService.deleteBillingPolicy(
			billingPolicyIndex);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _billingPolicyLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _billingPolicyLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _billingPolicyLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _billingPolicyLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _billingPolicyLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _billingPolicyLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _billingPolicyLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _billingPolicyLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy(
		long billingPolicyIndex) {

		return _billingPolicyLocalService.fetchBillingPolicy(
			billingPolicyIndex);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _billingPolicyLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns a range of all the billing policies.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of billing policies
	 * @param end the upper bound of the range of billing policies (not inclusive)
	 * @return the range of billing policies
	 */
	@Override
	public java.util.List<com.alepo.se.crm.pc.model.BillingPolicy>
		getBillingPolicies(int start, int end) {

		return _billingPolicyLocalService.getBillingPolicies(start, end);
	}

	/**
	 * Returns the number of billing policies.
	 *
	 * @return the number of billing policies
	 */
	@Override
	public int getBillingPoliciesCount() {
		return _billingPolicyLocalService.getBillingPoliciesCount();
	}

	/**
	 * Returns the billing policy with the primary key.
	 *
	 * @param billingPolicyIndex the primary key of the billing policy
	 * @return the billing policy
	 * @throws PortalException if a billing policy with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy getBillingPolicy(
			long billingPolicyIndex)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _billingPolicyLocalService.getBillingPolicy(billingPolicyIndex);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _billingPolicyLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _billingPolicyLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _billingPolicyLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the billing policy in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect BillingPolicyLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param billingPolicy the billing policy
	 * @return the billing policy that was updated
	 */
	@Override
	public com.alepo.se.crm.pc.model.BillingPolicy updateBillingPolicy(
		com.alepo.se.crm.pc.model.BillingPolicy billingPolicy) {

		return _billingPolicyLocalService.updateBillingPolicy(billingPolicy);
	}

	@Override
	public BillingPolicyLocalService getWrappedService() {
		return _billingPolicyLocalService;
	}

	@Override
	public void setWrappedService(
		BillingPolicyLocalService billingPolicyLocalService) {

		_billingPolicyLocalService = billingPolicyLocalService;
	}

	private BillingPolicyLocalService _billingPolicyLocalService;

}