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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link LanguageResourcesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LanguageResourcesLocalService
 * @generated
 */
public class LanguageResourcesLocalServiceWrapper implements LanguageResourcesLocalService, ServiceWrapper<LanguageResourcesLocalService>
{

    public LanguageResourcesLocalServiceWrapper(LanguageResourcesLocalService languageResourcesLocalService)
    {
        _languageResourcesLocalService = languageResourcesLocalService;
    }


    /**
     * Adds the language resources to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LanguageResourcesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param languageResources the language resources
     * @return the language resources that was added
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources addLanguageResources(
            com.alepo.se.administrator.model.LanguageResources languageResources)
    {
        return _languageResourcesLocalService.addLanguageResources(languageResources);
    }


    /**
     * Creates a new language resources with the primary key. Does not add the language
     * resources to the database.
     *
     * @param languageResourcesPK the primary key for the new language resources
     * @return the new language resources
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources createLanguageResources(
            com.alepo.se.administrator.service.persistence.LanguageResourcesPK languageResourcesPK)
    {
        return _languageResourcesLocalService.createLanguageResources(languageResourcesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _languageResourcesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the language resources from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LanguageResourcesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param languageResources the language resources
     * @return the language resources that was removed
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources deleteLanguageResources(
            com.alepo.se.administrator.model.LanguageResources languageResources)
    {
        return _languageResourcesLocalService.deleteLanguageResources(languageResources);
    }


    /**
     * Deletes the language resources with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LanguageResourcesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources that was removed
     * @throws PortalException if a language resources with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources deleteLanguageResources(
            com.alepo.se.administrator.service.persistence.LanguageResourcesPK languageResourcesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _languageResourcesLocalService.deleteLanguageResources(languageResourcesPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _languageResourcesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _languageResourcesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _languageResourcesLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _languageResourcesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _languageResourcesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _languageResourcesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _languageResourcesLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _languageResourcesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.LanguageResources fetchLanguageResources(
            com.alepo.se.administrator.service.persistence.LanguageResourcesPK languageResourcesPK)
    {
        return _languageResourcesLocalService.fetchLanguageResources(languageResourcesPK);
    }


    /**
     * Returns the language resources with the primary key.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources
     * @throws PortalException if a language resources with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources getLanguageResources(
            com.alepo.se.administrator.service.persistence.LanguageResourcesPK languageResourcesPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _languageResourcesLocalService.getLanguageResources(languageResourcesPK);
    }


    /**
     * Returns a range of all the language resourceses.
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
     * <code>com.alepo.se.administrator.model.impl.LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @return the range of language resourceses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.LanguageResources> getLanguageResourceses(int start, int end)
    {
        return _languageResourcesLocalService.getLanguageResourceses(start, end);
    }


    /**
     * Returns the number of language resourceses.
     *
     * @return the number of language resourceses
     */
    @Override
    public int getLanguageResourcesesCount()
    {
        return _languageResourcesLocalService.getLanguageResourcesesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _languageResourcesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _languageResourcesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the language resources in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LanguageResourcesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param languageResources the language resources
     * @return the language resources that was updated
     */
    @Override
    public com.alepo.se.administrator.model.LanguageResources updateLanguageResources(
            com.alepo.se.administrator.model.LanguageResources languageResources)
    {
        return _languageResourcesLocalService.updateLanguageResources(languageResources);
    }


    @Override
    public LanguageResourcesLocalService getWrappedService()
    {
        return _languageResourcesLocalService;
    }


    @Override
    public void setWrappedService(LanguageResourcesLocalService languageResourcesLocalService)
    {
        _languageResourcesLocalService = languageResourcesLocalService;
    }

    private LanguageResourcesLocalService _languageResourcesLocalService;
}