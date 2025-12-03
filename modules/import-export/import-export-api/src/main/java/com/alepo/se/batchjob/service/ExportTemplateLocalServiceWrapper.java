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
package com.alepo.se.batchjob.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ExportTemplateLocalService}.
 *
 * @author Jitendra Jaware
 * @see ExportTemplateLocalService
 * @generated
 */
public class ExportTemplateLocalServiceWrapper implements ExportTemplateLocalService, ServiceWrapper<ExportTemplateLocalService>
{

    public ExportTemplateLocalServiceWrapper(ExportTemplateLocalService exportTemplateLocalService)
    {
        _exportTemplateLocalService = exportTemplateLocalService;
    }


    /**
     * Adds the export template to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExportTemplateLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param exportTemplate the export template
     * @return the export template that was added
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate addExportTemplate(com.alepo.se.batchjob.model.ExportTemplate exportTemplate)
    {
        return _exportTemplateLocalService.addExportTemplate(exportTemplate);
    }


    /**
     * Creates a new export template with the primary key. Does not add the export
     * template to the database.
     *
     * @param templateIndex the primary key for the new export template
     * @return the new export template
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate createExportTemplate(long templateIndex)
    {
        return _exportTemplateLocalService.createExportTemplate(templateIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _exportTemplateLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the export template from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExportTemplateLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param exportTemplate the export template
     * @return the export template that was removed
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate deleteExportTemplate(com.alepo.se.batchjob.model.ExportTemplate exportTemplate)
    {
        return _exportTemplateLocalService.deleteExportTemplate(exportTemplate);
    }


    /**
     * Deletes the export template with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExportTemplateLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param templateIndex the primary key of the export template
     * @return the export template that was removed
     * @throws PortalException if a export template with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate deleteExportTemplate(long templateIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _exportTemplateLocalService.deleteExportTemplate(templateIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _exportTemplateLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _exportTemplateLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _exportTemplateLocalService.dynamicQuery();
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
        return _exportTemplateLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.batchjob.model.impl.ExportTemplateModelImpl</code>.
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
        return _exportTemplateLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.batchjob.model.impl.ExportTemplateModelImpl</code>.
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
        return _exportTemplateLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _exportTemplateLocalService.dynamicQueryCount(dynamicQuery);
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
        return _exportTemplateLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.batchjob.model.ExportTemplate fetchExportTemplate(long templateIndex)
    {
        return _exportTemplateLocalService.fetchExportTemplate(templateIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _exportTemplateLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the export template with the primary key.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template
     * @throws PortalException if a export template with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate getExportTemplate(long templateIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _exportTemplateLocalService.getExportTemplate(templateIndex);
    }


    /**
     * Returns a range of all the export templates.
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
     * <code>com.alepo.se.batchjob.model.impl.ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @return the range of export templates
     */
    @Override
    public java.util.List<com.alepo.se.batchjob.model.ExportTemplate> getExportTemplates(int start, int end)
    {
        return _exportTemplateLocalService.getExportTemplates(start, end);
    }


    /**
     * Returns the number of export templates.
     *
     * @return the number of export templates
     */
    @Override
    public int getExportTemplatesCount()
    {
        return _exportTemplateLocalService.getExportTemplatesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _exportTemplateLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _exportTemplateLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _exportTemplateLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the export template in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ExportTemplateLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param exportTemplate the export template
     * @return the export template that was updated
     */
    @Override
    public com.alepo.se.batchjob.model.ExportTemplate updateExportTemplate(com.alepo.se.batchjob.model.ExportTemplate exportTemplate)
    {
        return _exportTemplateLocalService.updateExportTemplate(exportTemplate);
    }


    @Override
    public ExportTemplateLocalService getWrappedService()
    {
        return _exportTemplateLocalService;
    }


    @Override
    public void setWrappedService(ExportTemplateLocalService exportTemplateLocalService)
    {
        _exportTemplateLocalService = exportTemplateLocalService;
    }

    private ExportTemplateLocalService _exportTemplateLocalService;
}