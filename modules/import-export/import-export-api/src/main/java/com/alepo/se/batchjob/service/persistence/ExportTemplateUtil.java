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

import com.alepo.se.batchjob.model.ExportTemplate;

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
 * The persistence utility for the export template service. This utility wraps
 * <code>com.alepo.se.batchjob.service.persistence.impl.ExportTemplatePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @see ExportTemplatePersistence
 * @generated
 */
public class ExportTemplateUtil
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
    public static void clearCache(ExportTemplate exportTemplate)
    {
        getPersistence().clearCache(exportTemplate);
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
    public static Map<Serializable, ExportTemplate> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ExportTemplate> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ExportTemplate> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ExportTemplate> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ExportTemplate> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ExportTemplate update(ExportTemplate exportTemplate)
    {
        return getPersistence().update(exportTemplate);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ExportTemplate update(ExportTemplate exportTemplate, ServiceContext serviceContext)
    {
        return getPersistence().update(exportTemplate, serviceContext);
    }


    /**
     * Returns all the export templates where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching export templates
     */
    public static List<ExportTemplate> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<ExportTemplate> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<ExportTemplate> findByCompanyId(long companyId, int start, int end, OrderByComparator<ExportTemplate> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<ExportTemplate> findByCompanyId(long companyId, int start, int end, OrderByComparator<ExportTemplate> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static ExportTemplate findByCompanyId_First(long companyId, OrderByComparator<ExportTemplate> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchExportTemplateException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching export template, or <code>null</code> if a matching
     *         export template could not be found
     */
    public static ExportTemplate fetchByCompanyId_First(long companyId, OrderByComparator<ExportTemplate> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static ExportTemplate findByCompanyId_Last(long companyId, OrderByComparator<ExportTemplate> orderByComparator)
            throws com.alepo.se.batchjob.exception.NoSuchExportTemplateException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last export template in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching export template, or <code>null</code> if a matching
     *         export template could not be found
     */
    public static ExportTemplate fetchByCompanyId_Last(long companyId, OrderByComparator<ExportTemplate> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static ExportTemplate[] findByCompanyId_PrevAndNext(long templateIndex, long companyId,
            OrderByComparator<ExportTemplate> orderByComparator) throws com.alepo.se.batchjob.exception.NoSuchExportTemplateException
    {
        return getPersistence().findByCompanyId_PrevAndNext(templateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the export templates where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of export templates where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching export templates
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the export template in the entity cache if it is enabled.
     *
     * @param exportTemplate the export template
     */
    public static void cacheResult(ExportTemplate exportTemplate)
    {
        getPersistence().cacheResult(exportTemplate);
    }


    /**
     * Caches the export templates in the entity cache if it is enabled.
     *
     * @param exportTemplates the export templates
     */
    public static void cacheResult(List<ExportTemplate> exportTemplates)
    {
        getPersistence().cacheResult(exportTemplates);
    }


    /**
     * Creates a new export template with the primary key. Does not add the export
     * template to the database.
     *
     * @param templateIndex the primary key for the new export template
     * @return the new export template
     */
    public static ExportTemplate create(long templateIndex)
    {
        return getPersistence().create(templateIndex);
    }


    /**
     * Removes the export template with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template that was removed
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    public static ExportTemplate remove(long templateIndex) throws com.alepo.se.batchjob.exception.NoSuchExportTemplateException
    {
        return getPersistence().remove(templateIndex);
    }


    public static ExportTemplate updateImpl(ExportTemplate exportTemplate)
    {
        return getPersistence().updateImpl(exportTemplate);
    }


    /**
     * Returns the export template with the primary key or throws a
     * <code>NoSuchExportTemplateException</code> if it could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    public static ExportTemplate findByPrimaryKey(long templateIndex) throws com.alepo.se.batchjob.exception.NoSuchExportTemplateException
    {
        return getPersistence().findByPrimaryKey(templateIndex);
    }


    /**
     * Returns the export template with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template, or <code>null</code> if a export template with the
     *         primary key could not be found
     */
    public static ExportTemplate fetchByPrimaryKey(long templateIndex)
    {
        return getPersistence().fetchByPrimaryKey(templateIndex);
    }


    /**
     * Returns all the export templates.
     *
     * @return the export templates
     */
    public static List<ExportTemplate> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<ExportTemplate> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<ExportTemplate> findAll(int start, int end, OrderByComparator<ExportTemplate> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<ExportTemplate> findAll(int start, int end, OrderByComparator<ExportTemplate> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the export templates from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of export templates.
     *
     * @return the number of export templates
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ExportTemplatePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ExportTemplatePersistence, ExportTemplatePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ExportTemplatePersistence.class);
        ServiceTracker<ExportTemplatePersistence, ExportTemplatePersistence> serviceTracker = new ServiceTracker<ExportTemplatePersistence, ExportTemplatePersistence>(
                bundle.getBundleContext(), ExportTemplatePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}