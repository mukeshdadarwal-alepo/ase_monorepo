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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link FeesTypeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see FeesTypeLocalService
 * @generated
 */
public class FeesTypeLocalServiceWrapper implements FeesTypeLocalService, ServiceWrapper<FeesTypeLocalService>
{

    public FeesTypeLocalServiceWrapper(FeesTypeLocalService feesTypeLocalService)
    {
        _feesTypeLocalService = feesTypeLocalService;
    }


    /**
     * Adds the fees type to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FeesTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param feesType the fees type
     * @return the fees type that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType addFeesType(com.alepo.se.crm.pc.model.FeesType feesType)
    {
        return _feesTypeLocalService.addFeesType(feesType);
    }


    /**
     * Creates a new fees type with the primary key. Does not add the fees type to the
     * database.
     *
     * @param feeTypeIndex the primary key for the new fees type
     * @return the new fees type
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType createFeesType(long feeTypeIndex)
    {
        return _feesTypeLocalService.createFeesType(feeTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _feesTypeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the fees type from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FeesTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param feesType the fees type
     * @return the fees type that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType deleteFeesType(com.alepo.se.crm.pc.model.FeesType feesType)
    {
        return _feesTypeLocalService.deleteFeesType(feesType);
    }


    /**
     * Deletes the fees type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FeesTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type that was removed
     * @throws PortalException if a fees type with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType deleteFeesType(long feeTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _feesTypeLocalService.deleteFeesType(feeTypeIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _feesTypeLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _feesTypeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _feesTypeLocalService.dynamicQuery();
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
        return _feesTypeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.FeesTypeModelImpl</code>.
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
        return _feesTypeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.FeesTypeModelImpl</code>.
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
        return _feesTypeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _feesTypeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _feesTypeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.FeesType fetchFeesType(long feeTypeIndex)
    {
        return _feesTypeLocalService.fetchFeesType(feeTypeIndex);
    }


    /**
     * Retrieves a list of FeesType objects based on the fee category.
     *
     * @param category The category of fees to filter by.
     * @return A list of FeesType objects that belong to the specified
     *         category. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.FeesType> findByFeeCategory(int category)
    {
        return _feesTypeLocalService.findByFeeCategory(category);
    }


    /**
     * Finds a FeesType object by its General Ledger (GL) code.
     *
     * @param glCode The GL code associated with the FeesType.
     * @return The FeesType object with the corresponding GL code, or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType findByGLCode(int glCode)
    {
        return _feesTypeLocalService.findByGLCode(glCode);
    }


    /**
     * Searches for a FeesType by its name.
     *
     * @param name The name of the FeesType to find.
     * @return The FeesType object with the specified name.
     * @throws NoSuchFeesTypeException If no FeesType with the given name is found.
     * @throws SystemException If a system error occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType findByName(String name)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException, com.liferay.portal.kernel.exception.SystemException
    {
        return _feesTypeLocalService.findByName(name);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _feesTypeLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the fees type with the primary key.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type
     * @throws PortalException if a fees type with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType getFeesType(long feeTypeIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _feesTypeLocalService.getFeesType(feeTypeIndex);
    }


    /**
     * Returns a range of all the fees types.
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
     * <code>com.alepo.se.crm.pc.model.impl.FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of fees types
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.FeesType> getFeesTypes(int start, int end)
    {
        return _feesTypeLocalService.getFeesTypes(start, end);
    }


    /**
     * Returns the number of fees types.
     *
     * @return the number of fees types
     */
    @Override
    public int getFeesTypesCount()
    {
        return _feesTypeLocalService.getFeesTypesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _feesTypeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _feesTypeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _feesTypeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the fees type in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FeesTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param feesType the fees type
     * @return the fees type that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.FeesType updateFeesType(com.alepo.se.crm.pc.model.FeesType feesType)
    {
        return _feesTypeLocalService.updateFeesType(feesType);
    }


    @Override
    public FeesTypeLocalService getWrappedService()
    {
        return _feesTypeLocalService;
    }


    @Override
    public void setWrappedService(FeesTypeLocalService feesTypeLocalService)
    {
        _feesTypeLocalService = feesTypeLocalService;
    }

    private FeesTypeLocalService _feesTypeLocalService;
}