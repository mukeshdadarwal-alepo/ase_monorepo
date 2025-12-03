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
package com.alepo.se.batchjob.service.persistence;

import com.alepo.se.batchjob.exception.NoSuchExportTemplateException;
import com.alepo.se.batchjob.model.ExportTemplate;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the export template service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see ExportTemplateUtil
 * @generated
 */
@ProviderType
public interface ExportTemplatePersistence extends BasePersistence<ExportTemplate>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ExportTemplateUtil} to access the export template persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the export templates where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching export templates
     */
    public java.util.List<ExportTemplate> findByCompanyId(long companyId);


    /**
     * Returns a range of all the export templates where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @return the range of matching export templates
     */
    public java.util.List<ExportTemplate> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the export templates where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching export templates
     */
    public java.util.List<ExportTemplate> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator);


    /**
     * Returns an ordered range of all the export templates where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching export templates
     */
    public java.util.List<ExportTemplate> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching export template
     * @throws NoSuchExportTemplateException if a matching export template could not be
     *             found
     */
    public ExportTemplate findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator)
            throws NoSuchExportTemplateException;


    /**
     * Returns the first export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching export template, or <code>null</code> if a matching
     *         export template could not be found
     */
    public ExportTemplate fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator);


    /**
     * Returns the last export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching export template
     * @throws NoSuchExportTemplateException if a matching export template could not be
     *             found
     */
    public ExportTemplate findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator)
            throws NoSuchExportTemplateException;


    /**
     * Returns the last export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching export template, or <code>null</code> if a matching
     *         export template could not be found
     */
    public ExportTemplate fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator);


    /**
     * Returns the export templates before and after the current export template in the
     * ordered set where companyId = &#63;.
     *
     * @param templateIndex the primary key of the current export template
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next export template
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    public ExportTemplate[] findByCompanyId_PrevAndNext(long templateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator) throws NoSuchExportTemplateException;


    /**
     * Removes all the export templates where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of export templates where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching export templates
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the export template in the entity cache if it is enabled.
     *
     * @param exportTemplate the export template
     */
    public void cacheResult(ExportTemplate exportTemplate);


    /**
     * Caches the export templates in the entity cache if it is enabled.
     *
     * @param exportTemplates the export templates
     */
    public void cacheResult(java.util.List<ExportTemplate> exportTemplates);


    /**
     * Creates a new export template with the primary key. Does not add the export
     * template to the database.
     *
     * @param templateIndex the primary key for the new export template
     * @return the new export template
     */
    public ExportTemplate create(long templateIndex);


    /**
     * Removes the export template with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template that was removed
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    public ExportTemplate remove(long templateIndex) throws NoSuchExportTemplateException;


    public ExportTemplate updateImpl(ExportTemplate exportTemplate);


    /**
     * Returns the export template with the primary key or throws a
     * <code>NoSuchExportTemplateException</code> if it could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    public ExportTemplate findByPrimaryKey(long templateIndex) throws NoSuchExportTemplateException;


    /**
     * Returns the export template with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template, or <code>null</code> if a export template with the
     *         primary key could not be found
     */
    public ExportTemplate fetchByPrimaryKey(long templateIndex);


    /**
     * Returns all the export templates.
     *
     * @return the export templates
     */
    public java.util.List<ExportTemplate> findAll();


    /**
     * Returns a range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @return the range of export templates
     */
    public java.util.List<ExportTemplate> findAll(int start, int end);


    /**
     * Returns an ordered range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of export templates
     */
    public java.util.List<ExportTemplate> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator);


    /**
     * Returns an ordered range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of export templates
     */
    public java.util.List<ExportTemplate> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ExportTemplate> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the export templates from the database.
     */
    public void removeAll();


    /**
     * Returns the number of export templates.
     *
     * @return the number of export templates
     */
    public int countAll();
}