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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.model.ProvisioningLogsTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningLogsPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.sql.Timestamp;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The persistence implementation for the provisioning logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningLogsPersistence.class, BasePersistence.class})
public class ProvisioningLogsPersistenceImpl extends BasePersistenceImpl<ProvisioningLogs> implements ProvisioningLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningLogsUtil</code> to access the provisioning logs persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByProvisioningTransactionIdAndUserIndex;
    private FinderPath _finderPathCountByProvisioningTransactionIdAndUserIndex;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
        if (provisioningLogs == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningTransactionId=");
            sb.append(provisioningTransactionId);
            sb.append(", userIndex=");
            sb.append(userIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningLogsException(sb.toString());
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
    {
        return fetchByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId, true);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId,
            boolean useFinderCache)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningTransactionId, userIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByProvisioningTransactionIdAndUserIndex, finderArgs);
        }
        if (result instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) result;
            if (!Objects.equals(provisioningTransactionId, provisioningLogs.getProvisioningTransactionId())
                    || (userIndex != provisioningLogs.getUserIndex()) || (companyId != provisioningLogs.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(userIndex);
                queryPos.add(companyId);
                List<ProvisioningLogs> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionIdAndUserIndex, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningLogs provisioningLogs = list.get(0);
                    result = provisioningLogs;
                    cacheResult(provisioningLogs);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (ProvisioningLogs) result;
        }
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    @Override
    public ProvisioningLogs removeByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
        return remove(provisioningLogs);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        FinderPath finderPath = _finderPathCountByProvisioningTransactionIdAndUserIndex;
        Object[] finderArgs = new Object[]{provisioningTransactionId, userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(userIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_2 = "provisioningLogs.provisioningTransactionId = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_PROVISIONINGTRANSACTIONID_3 = "(provisioningLogs.provisioningTransactionId IS NULL OR provisioningLogs.provisioningTransactionId = '') AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_USERINDEX_2 = "provisioningLogs.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEX_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate;
    private FinderPath _finderPathCountByProvisioningTransactionIdAndUserIndexAndDate;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex,
                dateOfProvisioning, companyId);
        if (provisioningLogs == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningTransactionId=");
            sb.append(provisioningTransactionId);
            sb.append(", userIndex=");
            sb.append(userIndex);
            sb.append(", dateOfProvisioning=");
            sb.append(dateOfProvisioning);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningLogsException(sb.toString());
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId)
    {
        return fetchByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning, companyId, true);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId, boolean useFinderCache)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningTransactionId, userIndex, _getTime(dateOfProvisioning), companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate, finderArgs);
        }
        if (result instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) result;
            if (!Objects.equals(provisioningTransactionId, provisioningLogs.getProvisioningTransactionId())
                    || (userIndex != provisioningLogs.getUserIndex()) || !Objects.equals(dateOfProvisioning, provisioningLogs.getDateOfProvisioning())
                    || (companyId != provisioningLogs.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_USERINDEX_2);
            boolean bindDateOfProvisioning = false;
            if (dateOfProvisioning == null)
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_1);
            }
            else
            {
                bindDateOfProvisioning = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(userIndex);
                if (bindDateOfProvisioning)
                {
                    queryPos.add(new Timestamp(dateOfProvisioning.getTime()));
                }
                queryPos.add(companyId);
                List<ProvisioningLogs> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningLogs provisioningLogs = list.get(0);
                    result = provisioningLogs;
                    cacheResult(provisioningLogs);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (ProvisioningLogs) result;
        }
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    @Override
    public ProvisioningLogs removeByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex,
                dateOfProvisioning, companyId);
        return remove(provisioningLogs);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex, Date dateOfProvisioning,
            long companyId)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        FinderPath finderPath = _finderPathCountByProvisioningTransactionIdAndUserIndexAndDate;
        Object[] finderArgs = new Object[]{provisioningTransactionId, userIndex, _getTime(dateOfProvisioning), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_USERINDEX_2);
            boolean bindDateOfProvisioning = false;
            if (dateOfProvisioning == null)
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_1);
            }
            else
            {
                bindDateOfProvisioning = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(userIndex);
                if (bindDateOfProvisioning)
                {
                    queryPos.add(new Timestamp(dateOfProvisioning.getTime()));
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_2 = "provisioningLogs.provisioningTransactionId = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_PROVISIONINGTRANSACTIONID_3 = "(provisioningLogs.provisioningTransactionId IS NULL OR provisioningLogs.provisioningTransactionId = '') AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_USERINDEX_2 = "provisioningLogs.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_1 = "provisioningLogs.dateOfProvisioning IS NULL AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_DATEOFPROVISIONING_2 = "provisioningLogs.dateOfProvisioning = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONIDANDUSERINDEXANDDATE_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathFetchByProvisioningTransactionId;
    private FinderPath _finderPathCountByProvisioningTransactionId;


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByProvisioningTransactionId(String provisioningTransactionId, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByProvisioningTransactionId(provisioningTransactionId, companyId);
        if (provisioningLogs == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningTransactionId=");
            sb.append(provisioningTransactionId);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningLogsException(sb.toString());
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId)
    {
        return fetchByProvisioningTransactionId(provisioningTransactionId, companyId, true);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId, boolean useFinderCache)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningTransactionId, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByProvisioningTransactionId, finderArgs);
        }
        if (result instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) result;
            if (!Objects.equals(provisioningTransactionId, provisioningLogs.getProvisioningTransactionId())
                    || (companyId != provisioningLogs.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(companyId);
                List<ProvisioningLogs> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionId, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningLogs provisioningLogs = list.get(0);
                    result = provisioningLogs;
                    cacheResult(provisioningLogs);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (ProvisioningLogs) result;
        }
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    @Override
    public ProvisioningLogs removeByProvisioningTransactionId(String provisioningTransactionId, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByProvisioningTransactionId(provisioningTransactionId, companyId);
        return remove(provisioningLogs);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByProvisioningTransactionId(String provisioningTransactionId, long companyId)
    {
        provisioningTransactionId = Objects.toString(provisioningTransactionId, "");
        FinderPath finderPath = _finderPathCountByProvisioningTransactionId;
        Object[] finderArgs = new Object[]{provisioningTransactionId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            boolean bindProvisioningTransactionId = false;
            if (provisioningTransactionId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_3);
            }
            else
            {
                bindProvisioningTransactionId = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGTRANSACTIONID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTransactionId)
                {
                    queryPos.add(provisioningTransactionId);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_2 = "provisioningLogs.provisioningTransactionId = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONID_PROVISIONINGTRANSACTIONID_3 = "(provisioningLogs.provisioningTransactionId IS NULL OR provisioningLogs.provisioningTransactionId = '') AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTRANSACTIONID_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUserIndexAndTransactionIndex;
    private FinderPath _finderPathWithoutPaginationFindByUserIndexAndTransactionIndex;
    private FinderPath _finderPathCountByUserIndexAndTransactionIndex;


    /**
     * Returns all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        return findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start, int end)
    {
        return findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserIndexAndTransactionIndex;
                finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserIndexAndTransactionIndex;
            finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator};
        }
        List<ProvisioningLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningLogs provisioningLogs : list)
                {
                    if ((userIndex != provisioningLogs.getUserIndex()) || (serviceTransactionIndex != provisioningLogs.getServiceTransactionIndex())
                            || (companyId != provisioningLogs.getCompanyId()))
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceTransactionIndex);
                queryPos.add(companyId);
                list = (List<ProvisioningLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByUserIndexAndTransactionIndex_First(userIndex, serviceTransactionIndex, companyId,
                orderByComparator);
        if (provisioningLogs != null)
        {
            return provisioningLogs;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningLogsException(sb.toString());
    }


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        List<ProvisioningLogs> list = findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByUserIndexAndTransactionIndex_Last(userIndex, serviceTransactionIndex, companyId,
                orderByComparator);
        if (provisioningLogs != null)
        {
            return provisioningLogs;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningLogsException(sb.toString());
    }


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        int count = countByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningLogs> list = findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where userIndex = &#63; and serviceTransactionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs[] findByUserIndexAndTransactionIndex_PrevAndNext(long provisioningLogIndex, long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByPrimaryKey(provisioningLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningLogs[] array = new ProvisioningLogsImpl[3];
            array[0] = getByUserIndexAndTransactionIndex_PrevAndNext(session, provisioningLogs, userIndex, serviceTransactionIndex, companyId,
                    orderByComparator, true);
            array[1] = provisioningLogs;
            array[2] = getByUserIndexAndTransactionIndex_PrevAndNext(session, provisioningLogs, userIndex, serviceTransactionIndex, companyId,
                    orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected ProvisioningLogs getByUserIndexAndTransactionIndex_PrevAndNext(Session session, ProvisioningLogs provisioningLogs, long userIndex,
            long serviceTransactionIndex, long companyId, OrderByComparator<ProvisioningLogs> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
        sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
        sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(ProvisioningLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(serviceTransactionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningLogs> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    @Override
    public void removeByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        for (ProvisioningLogs provisioningLogs : findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(provisioningLogs);
        }
    }


    /**
     * Returns the number of provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByUserIndexAndTransactionIndex;
        Object[] finderArgs = new Object[]{userIndex, serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceTransactionIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_USERINDEX_2 = "provisioningLogs.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2 = "provisioningLogs.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINDEXANDTRANSACTIONINDEX_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathFetchByProvisioningIndexAndDate;
    private FinderPath _finderPathCountByProvisioningIndexAndDate;


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
        if (provisioningLogs == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningLogIndex=");
            sb.append(provisioningLogIndex);
            sb.append(", dateOfProvisioning=");
            sb.append(dateOfProvisioning);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningLogsException(sb.toString());
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
    {
        return fetchByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId, true);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningLogIndex, _getTime(dateOfProvisioning), companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByProvisioningIndexAndDate, finderArgs);
        }
        if (result instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) result;
            if ((provisioningLogIndex != provisioningLogs.getProvisioningLogIndex())
                    || !Objects.equals(dateOfProvisioning, provisioningLogs.getDateOfProvisioning())
                    || (companyId != provisioningLogs.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_PROVISIONINGLOGINDEX_2);
            boolean bindDateOfProvisioning = false;
            if (dateOfProvisioning == null)
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_1);
            }
            else
            {
                bindDateOfProvisioning = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningLogIndex);
                if (bindDateOfProvisioning)
                {
                    queryPos.add(new Timestamp(dateOfProvisioning.getTime()));
                }
                queryPos.add(companyId);
                List<ProvisioningLogs> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndDate, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningLogs provisioningLogs = list.get(0);
                    result = provisioningLogs;
                    cacheResult(provisioningLogs);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (ProvisioningLogs) result;
        }
    }


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    @Override
    public ProvisioningLogs removeByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
        return remove(provisioningLogs);
    }


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
    {
        FinderPath finderPath = _finderPathCountByProvisioningIndexAndDate;
        Object[] finderArgs = new Object[]{provisioningLogIndex, _getTime(dateOfProvisioning), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_PROVISIONINGLOGINDEX_2);
            boolean bindDateOfProvisioning = false;
            if (dateOfProvisioning == null)
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_1);
            }
            else
            {
                bindDateOfProvisioning = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_2);
            }
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDDATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningLogIndex);
                if (bindDateOfProvisioning)
                {
                    queryPos.add(new Timestamp(dateOfProvisioning.getTime()));
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDDATE_PROVISIONINGLOGINDEX_2 = "provisioningLogs.provisioningLogIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_1 = "provisioningLogs.dateOfProvisioning IS NULL AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDDATE_DATEOFPROVISIONING_2 = "provisioningLogs.dateOfProvisioning = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDDATE_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathFetchByProvisioningIndexAndCompanyId;
    private FinderPath _finderPathCountByProvisioningIndexAndCompanyId;


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
        if (provisioningLogs == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningLogIndex=");
            sb.append(provisioningLogIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningLogsException(sb.toString());
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
    {
        return fetchByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId, true);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningLogIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByProvisioningIndexAndCompanyId, finderArgs);
        }
        if (result instanceof ProvisioningLogs)
        {
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) result;
            if ((provisioningLogIndex != provisioningLogs.getProvisioningLogIndex()) || (companyId != provisioningLogs.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_PROVISIONINGLOGINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningLogIndex);
                queryPos.add(companyId);
                List<ProvisioningLogs> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndCompanyId, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningLogs provisioningLogs = list.get(0);
                    result = provisioningLogs;
                    cacheResult(provisioningLogs);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (ProvisioningLogs) result;
        }
    }


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    @Override
    public ProvisioningLogs removeByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
        return remove(provisioningLogs);
    }


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByProvisioningIndexAndCompanyId;
        Object[] finderArgs = new Object[]{provisioningLogIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_PROVISIONINGLOGINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningLogIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_PROVISIONINGLOGINDEX_2 = "provisioningLogs.provisioningLogIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGINDEXANDCOMPANYID_COMPANYID_2 = "provisioningLogs.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCompanyId;
                finderArgs = new Object[]{companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCompanyId;
            finderArgs = new Object[]{companyId, start, end, orderByComparator};
        }
        List<ProvisioningLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningLogs provisioningLogs : list)
                {
                    if (companyId != provisioningLogs.getCompanyId())
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(3 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(3);
            }
            sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ProvisioningLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByCompanyId_First(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (provisioningLogs != null)
        {
            return provisioningLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningLogsException(sb.toString());
    }


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        List<ProvisioningLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    @Override
    public ProvisioningLogs findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
            throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (provisioningLogs != null)
        {
            return provisioningLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningLogsException(sb.toString());
    }


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    @Override
    public ProvisioningLogs fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs[] findByCompanyId_PrevAndNext(long provisioningLogIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = findByPrimaryKey(provisioningLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningLogs[] array = new ProvisioningLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, provisioningLogs, companyId, orderByComparator, true);
            array[1] = provisioningLogs;
            array[2] = getByCompanyId_PrevAndNext(session, provisioningLogs, companyId, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected ProvisioningLogs getByCompanyId_PrevAndNext(Session session, ProvisioningLogs provisioningLogs, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    4 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(3);
        }
        sb.append(_SQL_SELECT_PROVISIONINGLOGS_WHERE);
        sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(ProvisioningLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningLogs> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the provisioning logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ProvisioningLogs provisioningLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningLogs);
        }
    }


    /**
     * Returns the number of provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PROVISIONINGLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "provisioningLogs.companyId = ?";


    public ProvisioningLogsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(ProvisioningLogs.class);
        setModelImplClass(ProvisioningLogsImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningLogsTable.INSTANCE);
    }


    /**
     * Caches the provisioning logs in the entity cache if it is enabled.
     *
     * @param provisioningLogs the provisioning logs
     */
    @Override
    public void cacheResult(ProvisioningLogs provisioningLogs)
    {
        dummyEntityCache.putResult(ProvisioningLogsImpl.class, provisioningLogs.getPrimaryKey(), provisioningLogs);
        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionIdAndUserIndex,
                new Object[]{provisioningLogs.getProvisioningTransactionId(), provisioningLogs.getUserIndex(), provisioningLogs.getCompanyId()},
                provisioningLogs);
        dummyFinderCache.putResult(
                _finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate, new Object[]{provisioningLogs.getProvisioningTransactionId(),
                        provisioningLogs.getUserIndex(), provisioningLogs.getDateOfProvisioning(), provisioningLogs.getCompanyId()},
                provisioningLogs);
        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionId,
                new Object[]{provisioningLogs.getProvisioningTransactionId(), provisioningLogs.getCompanyId()}, provisioningLogs);
        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndDate,
                new Object[]{provisioningLogs.getProvisioningLogIndex(), provisioningLogs.getDateOfProvisioning(), provisioningLogs.getCompanyId()},
                provisioningLogs);
        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndCompanyId,
                new Object[]{provisioningLogs.getProvisioningLogIndex(), provisioningLogs.getCompanyId()}, provisioningLogs);
    }


    /**
     * Caches the provisioning logses in the entity cache if it is enabled.
     *
     * @param provisioningLogses the provisioning logses
     */
    @Override
    public void cacheResult(List<ProvisioningLogs> provisioningLogses)
    {
        for (ProvisioningLogs provisioningLogs : provisioningLogses)
        {
            if (dummyEntityCache.getResult(ProvisioningLogsImpl.class, provisioningLogs.getPrimaryKey()) == null)
            {
                cacheResult(provisioningLogs);
            }
        }
    }


    /**
     * Clears the cache for all provisioning logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ProvisioningLogsImpl.class);
        dummyFinderCache.clearCache(ProvisioningLogsImpl.class);
    }


    /**
     * Clears the cache for the provisioning logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningLogs provisioningLogs)
    {
        dummyEntityCache.removeResult(ProvisioningLogsImpl.class, provisioningLogs);
    }


    @Override
    public void clearCache(List<ProvisioningLogs> provisioningLogses)
    {
        for (ProvisioningLogs provisioningLogs : provisioningLogses)
        {
            dummyEntityCache.removeResult(ProvisioningLogsImpl.class, provisioningLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ProvisioningLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ProvisioningLogsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ProvisioningLogsModelImpl provisioningLogsModelImpl)
    {
        Object[] args = new Object[]{provisioningLogsModelImpl.getProvisioningTransactionId(), provisioningLogsModelImpl.getUserIndex(),
                provisioningLogsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByProvisioningTransactionIdAndUserIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionIdAndUserIndex, args, provisioningLogsModelImpl);
        args = new Object[]{provisioningLogsModelImpl.getProvisioningTransactionId(), provisioningLogsModelImpl.getUserIndex(),
                _getTime(provisioningLogsModelImpl.getDateOfProvisioning()), provisioningLogsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByProvisioningTransactionIdAndUserIndexAndDate, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate, args, provisioningLogsModelImpl);
        args = new Object[]{provisioningLogsModelImpl.getProvisioningTransactionId(), provisioningLogsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByProvisioningTransactionId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByProvisioningTransactionId, args, provisioningLogsModelImpl);
        args = new Object[]{provisioningLogsModelImpl.getProvisioningLogIndex(), _getTime(provisioningLogsModelImpl.getDateOfProvisioning()),
                provisioningLogsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByProvisioningIndexAndDate, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndDate, args, provisioningLogsModelImpl);
        args = new Object[]{provisioningLogsModelImpl.getProvisioningLogIndex(), provisioningLogsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByProvisioningIndexAndCompanyId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByProvisioningIndexAndCompanyId, args, provisioningLogsModelImpl);
    }


    /**
     * Creates a new provisioning logs with the primary key. Does not add the provisioning
     * logs to the database.
     *
     * @param provisioningLogIndex the primary key for the new provisioning logs
     * @return the new provisioning logs
     */
    @Override
    public ProvisioningLogs create(long provisioningLogIndex)
    {
        ProvisioningLogs provisioningLogs = new ProvisioningLogsImpl();
        provisioningLogs.setNew(true);
        provisioningLogs.setPrimaryKey(provisioningLogIndex);
        provisioningLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningLogs;
    }


    /**
     * Removes the provisioning logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs that was removed
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs remove(long provisioningLogIndex) throws NoSuchProvisioningLogsException
    {
        return remove((Serializable) provisioningLogIndex);
    }


    /**
     * Removes the provisioning logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning logs
     * @return the provisioning logs that was removed
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs remove(Serializable primaryKey) throws NoSuchProvisioningLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningLogs provisioningLogs = (ProvisioningLogs) session.get(ProvisioningLogsImpl.class, primaryKey);
            if (provisioningLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningLogs);
        }
        catch (NoSuchProvisioningLogsException noSuchEntityException)
        {
            throw noSuchEntityException;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    @Override
    protected ProvisioningLogs removeImpl(ProvisioningLogs provisioningLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningLogs))
            {
                provisioningLogs = (ProvisioningLogs) session.get(ProvisioningLogsImpl.class, provisioningLogs.getPrimaryKeyObj());
            }
            if (provisioningLogs != null)
            {
                session.delete(provisioningLogs);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        if (provisioningLogs != null)
        {
            clearCache(provisioningLogs);
        }
        return provisioningLogs;
    }


    @Override
    public ProvisioningLogs updateImpl(ProvisioningLogs provisioningLogs)
    {
        boolean isNew = provisioningLogs.isNew();
        if (!(provisioningLogs instanceof ProvisioningLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ProvisioningLogs implementation " + provisioningLogs.getClass());
        }
        ProvisioningLogsModelImpl provisioningLogsModelImpl = (ProvisioningLogsModelImpl) provisioningLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningLogs);
            }
            else
            {
                provisioningLogs = (ProvisioningLogs) session.merge(provisioningLogs);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        dummyEntityCache.putResult(ProvisioningLogsImpl.class, provisioningLogsModelImpl, false, true);
        cacheUniqueFindersCache(provisioningLogsModelImpl);
        if (isNew)
        {
            provisioningLogs.setNew(false);
        }
        provisioningLogs.resetOriginalValues();
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningLogsException
    {
        ProvisioningLogs provisioningLogs = fetchByPrimaryKey(primaryKey);
        if (provisioningLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningLogs;
    }


    /**
     * Returns the provisioning logs with the primary key or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    @Override
    public ProvisioningLogs findByPrimaryKey(long provisioningLogIndex) throws NoSuchProvisioningLogsException
    {
        return findByPrimaryKey((Serializable) provisioningLogIndex);
    }


    /**
     * Returns the provisioning logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs, or <code>null</code> if a provisioning logs with the
     *         primary key could not be found
     */
    @Override
    public ProvisioningLogs fetchByPrimaryKey(long provisioningLogIndex)
    {
        return fetchByPrimaryKey((Serializable) provisioningLogIndex);
    }


    /**
     * Returns all the provisioning logses.
     *
     * @return the provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findAll(int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning logses
     */
    @Override
    public List<ProvisioningLogs> findAll(int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindAll;
                finderArgs = FINDER_ARGS_EMPTY;
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindAll;
            finderArgs = new Object[]{start, end, orderByComparator};
        }
        List<ProvisioningLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGLOGS;
                sql = sql.concat(ProvisioningLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningLogs>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Removes all the provisioning logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningLogs provisioningLogs : findAll())
        {
            remove(provisioningLogs);
        }
    }


    /**
     * Returns the number of provisioning logses.
     *
     * @return the number of provisioning logses
     */
    @Override
    public int countAll()
    {
        Long count = (Long) dummyFinderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGLOGS);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }


    @Override
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "provisioningLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ProvisioningLogsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByProvisioningTransactionIdAndUserIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByProvisioningTransactionIdAndUserIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningTransactionId", "userIndex", "companyId"}, true);
        _finderPathCountByProvisioningTransactionIdAndUserIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByProvisioningTransactionIdAndUserIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningTransactionId", "userIndex", "companyId"}, false);
        _finderPathFetchByProvisioningTransactionIdAndUserIndexAndDate = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByProvisioningTransactionIdAndUserIndexAndDate",
                new String[]{String.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"provisioningTransactionId", "userIndex", "dateOfProvisioning", "companyId"}, true);
        _finderPathCountByProvisioningTransactionIdAndUserIndexAndDate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByProvisioningTransactionIdAndUserIndexAndDate",
                new String[]{String.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"provisioningTransactionId", "userIndex", "dateOfProvisioning", "companyId"}, false);
        _finderPathFetchByProvisioningTransactionId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByProvisioningTransactionId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"provisioningTransactionId", "companyId"}, true);
        _finderPathCountByProvisioningTransactionId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByProvisioningTransactionId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"provisioningTransactionId", "companyId"}, false);
        _finderPathWithPaginationFindByUserIndexAndTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByUserIndexAndTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "ServiceTransactionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByUserIndexAndTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByUserIndexAndTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceTransactionIndex", "companyId"}, true);
        _finderPathCountByUserIndexAndTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByUserIndexAndTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceTransactionIndex", "companyId"}, false);
        _finderPathFetchByProvisioningIndexAndDate = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByProvisioningIndexAndDate",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"provisioningLogIndex", "dateOfProvisioning", "companyId"}, true);
        _finderPathCountByProvisioningIndexAndDate = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByProvisioningIndexAndDate",
                new String[]{Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"provisioningLogIndex", "dateOfProvisioning", "companyId"}, false);
        _finderPathFetchByProvisioningIndexAndCompanyId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByProvisioningIndexAndCompanyId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"provisioningLogIndex", "companyId"}, true);
        _finderPathCountByProvisioningIndexAndCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByProvisioningIndexAndCompanyId", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningLogIndex", "companyId"}, false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ProvisioningLogsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;


    private static Long _getTime(Date date)
    {
        if (date == null)
        {
            return null;
        }
        return date.getTime();
    }

    private static final String _SQL_SELECT_PROVISIONINGLOGS = "SELECT provisioningLogs FROM ProvisioningLogs provisioningLogs";
    private static final String _SQL_SELECT_PROVISIONINGLOGS_WHERE = "SELECT provisioningLogs FROM ProvisioningLogs provisioningLogs WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGLOGS = "SELECT COUNT(provisioningLogs) FROM ProvisioningLogs provisioningLogs";
    private static final String _SQL_COUNT_PROVISIONINGLOGS_WHERE = "SELECT COUNT(provisioningLogs) FROM ProvisioningLogs provisioningLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningLogsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceTransactionIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningLogsModelArgumentsResolver implements ArgumentsResolver
    {

        @Override
        public Object[] getArguments(FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn, boolean original)
        {
            String[] columnNames = finderPath.getColumnNames();
            if ((columnNames == null) || (columnNames.length == 0))
            {
                if (baseModel.isNew())
                {
                    return FINDER_ARGS_EMPTY;
                }
                return null;
            }
            ProvisioningLogsModelImpl provisioningLogsModelImpl = (ProvisioningLogsModelImpl) baseModel;
            long columnBitmask = provisioningLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningLogsModelImpl provisioningLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}