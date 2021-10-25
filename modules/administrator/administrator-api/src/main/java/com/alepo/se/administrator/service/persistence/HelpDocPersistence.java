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

package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchHelpDocException;
import com.alepo.se.administrator.model.HelpDoc;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the help doc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HelpDocUtil
 * @generated
 */
@ProviderType
public interface HelpDocPersistence extends BasePersistence<HelpDoc> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link HelpDocUtil} to access the help doc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns the help doc where pointer = &#63; or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc
	 * @throws NoSuchHelpDocException if a matching help doc could not be found
	 */
	public HelpDoc findBypointer(String pointer) throws NoSuchHelpDocException;

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	public HelpDoc fetchBypointer(String pointer);

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pointer the pointer
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	public HelpDoc fetchBypointer(String pointer, boolean useFinderCache);

	/**
	 * Removes the help doc where pointer = &#63; from the database.
	 *
	 * @param pointer the pointer
	 * @return the help doc that was removed
	 */
	public HelpDoc removeBypointer(String pointer)
		throws NoSuchHelpDocException;

	/**
	 * Returns the number of help docs where pointer = &#63;.
	 *
	 * @param pointer the pointer
	 * @return the number of matching help docs
	 */
	public int countBypointer(String pointer);

	/**
	 * Caches the help doc in the entity cache if it is enabled.
	 *
	 * @param helpDoc the help doc
	 */
	public void cacheResult(HelpDoc helpDoc);

	/**
	 * Caches the help docs in the entity cache if it is enabled.
	 *
	 * @param helpDocs the help docs
	 */
	public void cacheResult(java.util.List<HelpDoc> helpDocs);

	/**
	 * Creates a new help doc with the primary key. Does not add the help doc to the database.
	 *
	 * @param helpDocId the primary key for the new help doc
	 * @return the new help doc
	 */
	public HelpDoc create(long helpDocId);

	/**
	 * Removes the help doc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc that was removed
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	public HelpDoc remove(long helpDocId) throws NoSuchHelpDocException;

	public HelpDoc updateImpl(HelpDoc helpDoc);

	/**
	 * Returns the help doc with the primary key or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	public HelpDoc findByPrimaryKey(long helpDocId)
		throws NoSuchHelpDocException;

	/**
	 * Returns the help doc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc, or <code>null</code> if a help doc with the primary key could not be found
	 */
	public HelpDoc fetchByPrimaryKey(long helpDocId);

	/**
	 * Returns all the help docs.
	 *
	 * @return the help docs
	 */
	public java.util.List<HelpDoc> findAll();

	/**
	 * Returns a range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @return the range of help docs
	 */
	public java.util.List<HelpDoc> findAll(int start, int end);

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of help docs
	 */
	public java.util.List<HelpDoc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HelpDoc>
			orderByComparator);

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of help docs
	 */
	public java.util.List<HelpDoc> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<HelpDoc>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the help docs from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of help docs.
	 *
	 * @return the number of help docs
	 */
	public int countAll();

}