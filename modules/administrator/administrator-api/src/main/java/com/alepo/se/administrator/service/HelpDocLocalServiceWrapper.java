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

package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link HelpDocLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocLocalService
 * @generated
 */
public class HelpDocLocalServiceWrapper
	implements HelpDocLocalService, ServiceWrapper<HelpDocLocalService> {

	public HelpDocLocalServiceWrapper(HelpDocLocalService helpDocLocalService) {
		_helpDocLocalService = helpDocLocalService;
	}

	/**
	 * Adds the help doc to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDoc the help doc
	 * @return the help doc that was added
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc addHelpDoc(
		com.alepo.se.administrator.model.HelpDoc helpDoc) {

		return _helpDocLocalService.addHelpDoc(helpDoc);
	}

	/**
	 * Creates a new help doc with the primary key. Does not add the help doc to the database.
	 *
	 * @param helpDocId the primary key for the new help doc
	 * @return the new help doc
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc createHelpDoc(
		long helpDocId) {

		return _helpDocLocalService.createHelpDoc(helpDocId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the help doc from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDoc the help doc
	 * @return the help doc that was removed
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc deleteHelpDoc(
		com.alepo.se.administrator.model.HelpDoc helpDoc) {

		return _helpDocLocalService.deleteHelpDoc(helpDoc);
	}

	/**
	 * Deletes the help doc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc that was removed
	 * @throws PortalException if a help doc with the primary key could not be found
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc deleteHelpDoc(
			long helpDocId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocLocalService.deleteHelpDoc(helpDocId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _helpDocLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _helpDocLocalService.dynamicQuery();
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

		return _helpDocLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocModelImpl</code>.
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

		return _helpDocLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocModelImpl</code>.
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

		return _helpDocLocalService.dynamicQuery(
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

		return _helpDocLocalService.dynamicQueryCount(dynamicQuery);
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

		return _helpDocLocalService.dynamicQueryCount(dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.administrator.model.HelpDoc fetchHelpDoc(
		long helpDocId) {

		return _helpDocLocalService.fetchHelpDoc(helpDocId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _helpDocLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the help doc with the primary key.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc
	 * @throws PortalException if a help doc with the primary key could not be found
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc getHelpDoc(long helpDocId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocLocalService.getHelpDoc(helpDocId);
	}

	/**
	 * Returns a range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.administrator.model.impl.HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @return the range of help docs
	 */
	@Override
	public java.util.List<com.alepo.se.administrator.model.HelpDoc> getHelpDocs(
		int start, int end) {

		return _helpDocLocalService.getHelpDocs(start, end);
	}

	/**
	 * Returns the number of help docs.
	 *
	 * @return the number of help docs
	 */
	@Override
	public int getHelpDocsCount() {
		return _helpDocLocalService.getHelpDocsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _helpDocLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _helpDocLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _helpDocLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the help doc in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect HelpDocLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param helpDoc the help doc
	 * @return the help doc that was updated
	 */
	@Override
	public com.alepo.se.administrator.model.HelpDoc updateHelpDoc(
		com.alepo.se.administrator.model.HelpDoc helpDoc) {

		return _helpDocLocalService.updateHelpDoc(helpDoc);
	}

	@Override
	public HelpDocLocalService getWrappedService() {
		return _helpDocLocalService;
	}

	@Override
	public void setWrappedService(HelpDocLocalService helpDocLocalService) {
		_helpDocLocalService = helpDocLocalService;
	}

	private HelpDocLocalService _helpDocLocalService;

}