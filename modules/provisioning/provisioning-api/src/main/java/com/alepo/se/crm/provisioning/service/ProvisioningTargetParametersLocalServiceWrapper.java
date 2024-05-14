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
package com.alepo.se.crm.provisioning.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ProvisioningTargetParametersLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParametersLocalService
 * @generated
 */
public class ProvisioningTargetParametersLocalServiceWrapper
        implements
            ProvisioningTargetParametersLocalService,
            ServiceWrapper<ProvisioningTargetParametersLocalService>
{

    public ProvisioningTargetParametersLocalServiceWrapper(ProvisioningTargetParametersLocalService provisioningTargetParametersLocalService)
    {
        _provisioningTargetParametersLocalService = provisioningTargetParametersLocalService;
    }


    /**
     * Adds the provisioning target parameters to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters addProvisioningTargetParameters(
            com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters provisioningTargetParameters)
    {
        return _provisioningTargetParametersLocalService.addProvisioningTargetParameters(provisioningTargetParameters);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetParametersLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning target parameters with the primary key. Does not add the
     * provisioning target parameters to the database.
     *
     * @param targetParameterIndex the primary key for the new provisioning target
     *            parameters
     * @return the new provisioning target parameters
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters createProvisioningTargetParameters(long targetParameterIndex)
    {
        return _provisioningTargetParametersLocalService.createProvisioningTargetParameters(targetParameterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetParametersLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws PortalException if a provisioning target parameters with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters deleteProvisioningTargetParameters(long targetParameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetParametersLocalService.deleteProvisioningTargetParameters(targetParameterIndex);
    }


    /**
     * Deletes the provisioning target parameters from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters deleteProvisioningTargetParameters(
            com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters provisioningTargetParameters)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetParametersLocalService.deleteProvisioningTargetParameters(provisioningTargetParameters);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningTargetParametersLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningTargetParametersLocalService.dynamicQuery();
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
        return _provisioningTargetParametersLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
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
        return _provisioningTargetParametersLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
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
        return _provisioningTargetParametersLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningTargetParametersLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningTargetParametersLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters fetchProvisioningTargetParameters(long targetParameterIndex)
    {
        return _provisioningTargetParametersLocalService.fetchProvisioningTargetParameters(targetParameterIndex);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex,
            long serviceParameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetParametersLocalService.findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters> findByProvisioningTargetIndex(
            long provisioningTargetIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetParametersLocalService.findByProvisioningTargetIndex(provisioningTargetIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningTargetParametersLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the target parameters based on the provisioning target index.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @return the all parameters by provisioning target
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters> getAllParametersByProvisioningTarget(
            Long provisioningTargetIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetParametersLocalService.getAllParametersByProvisioningTarget(provisioningTargetIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningTargetParametersLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public Long getMaxTargetParameterIndex()
    {
        return _provisioningTargetParametersLocalService.getMaxTargetParameterIndex();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningTargetParametersLocalService.getOSGiServiceIdentifier();
    }


    @Override
    public com.liferay.portal.kernel.json.JSONObject getParameterMappingByProvisioningTargetAndServiceParameter(String provisioningTargetName,
            long serviceOptionIndex)
    {
        return _provisioningTargetParametersLocalService.getParameterMappingByProvisioningTargetAndServiceParameter(provisioningTargetName,
                serviceOptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetParametersLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning target parameters with the primary key.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws PortalException if a provisioning target parameters with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters getProvisioningTargetParameters(long targetParameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetParametersLocalService.getProvisioningTargetParameters(targetParameterIndex);
    }


    /**
     * Returns a range of all the provisioning target parameterses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of provisioning target parameterses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters> getProvisioningTargetParameterses(int start, int end)
    {
        return _provisioningTargetParametersLocalService.getProvisioningTargetParameterses(start, end);
    }


    /**
     * Returns the number of provisioning target parameterses.
     *
     * @return the number of provisioning target parameterses
     */
    @Override
    public int getProvisioningTargetParametersesCount()
    {
        return _provisioningTargetParametersLocalService.getProvisioningTargetParametersesCount();
    }


    /**
     * Updates the provisioning target parameters in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetParametersLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param provisioningTargetParameters the provisioning target parameters
     * @return the provisioning target parameters that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters updateProvisioningTargetParameters(
            com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters provisioningTargetParameters)
    {
        return _provisioningTargetParametersLocalService.updateProvisioningTargetParameters(provisioningTargetParameters);
    }


    @Override
    public ProvisioningTargetParametersLocalService getWrappedService()
    {
        return _provisioningTargetParametersLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningTargetParametersLocalService provisioningTargetParametersLocalService)
    {
        _provisioningTargetParametersLocalService = provisioningTargetParametersLocalService;
    }

    private ProvisioningTargetParametersLocalService _provisioningTargetParametersLocalService;
}