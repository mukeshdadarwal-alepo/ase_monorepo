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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchSMPPConfigurationException;
import com.alepo.se.notification.model.SMPPConfiguration;
import com.alepo.se.notification.model.SMPPConfigurationTable;
import com.alepo.se.notification.model.impl.SMPPConfigurationImpl;
import com.alepo.se.notification.model.impl.SMPPConfigurationModelImpl;
import com.alepo.se.notification.service.persistence.SMPPConfigurationPersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
 * The persistence implementation for the smpp configuration service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SMPPConfigurationPersistence.class, BasePersistence.class})
public class SMPPConfigurationPersistenceImpl extends BasePersistenceImpl<SMPPConfiguration> implements SMPPConfigurationPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SMPPConfigurationUtil</code> to access the smpp configuration persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SMPPConfigurationImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;

    /**
     * Returns all the smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of matching smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the smpp configurations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findByCompanyId(long companyId, int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator,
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
        List<SMPPConfiguration> list = null;
        if (useFinderCache)
        {
            list = (List<SMPPConfiguration>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SMPPConfiguration smppConfiguration : list)
                {
                    if (companyId != smppConfiguration.getCompanyId())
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
            sb.append(_SQL_SELECT_SMPPCONFIGURATION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SMPPConfigurationModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SMPPConfiguration>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    @Override
    public SMPPConfiguration findByCompanyId_First(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = fetchByCompanyId_First(companyId, orderByComparator);
        if (smppConfiguration != null)
        {
            return smppConfiguration;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSMPPConfigurationException(sb.toString());
    }


    /**
     * Returns the first smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    @Override
    public SMPPConfiguration fetchByCompanyId_First(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        List<SMPPConfiguration> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    @Override
    public SMPPConfiguration findByCompanyId_Last(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = fetchByCompanyId_Last(companyId, orderByComparator);
        if (smppConfiguration != null)
        {
            return smppConfiguration;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSMPPConfigurationException(sb.toString());
    }


    /**
     * Returns the last smpp configuration in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching smpp configuration, or <code>null</code> if a matching
     *         smpp configuration could not be found
     */
    @Override
    public SMPPConfiguration fetchByCompanyId_Last(long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SMPPConfiguration> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the smpp configurations before and after the current smpp configuration in
     * the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current smpp configuration
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    @Override
    public SMPPConfiguration[] findByCompanyId_PrevAndNext(int recId, long companyId, OrderByComparator<SMPPConfiguration> orderByComparator)
            throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            SMPPConfiguration[] array = new SMPPConfigurationImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, smppConfiguration, companyId, orderByComparator, true);
            array[1] = smppConfiguration;
            array[2] = getByCompanyId_PrevAndNext(session, smppConfiguration, companyId, orderByComparator, false);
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


    protected SMPPConfiguration getByCompanyId_PrevAndNext(Session session, SMPPConfiguration smppConfiguration, long companyId,
            OrderByComparator<SMPPConfiguration> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SMPPCONFIGURATION_WHERE);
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
            sb.append(SMPPConfigurationModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(smppConfiguration))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SMPPConfiguration> list = query.list();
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
     * Removes all the smpp configurations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SMPPConfiguration smppConfiguration : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(smppConfiguration);
        }
    }


    /**
     * Returns the number of smpp configurations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching smpp configurations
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
            sb.append(_SQL_COUNT_SMPPCONFIGURATION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "smppConfiguration.companyId = ?";
    private FinderPath _finderPathFetchByRecIdAndCompanyId;
    private FinderPath _finderPathCountByRecIdAndCompanyId;

    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration
     * @throws NoSuchSMPPConfigurationException if a matching smpp configuration could not
     *             be found
     */
    @Override
    public SMPPConfiguration findByRecIdAndCompanyId(int recId, long companyId) throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = fetchByRecIdAndCompanyId(recId, companyId);
        if (smppConfiguration == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("recId=");
            sb.append(recId);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSMPPConfigurationException(sb.toString());
        }
        return smppConfiguration;
    }


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    @Override
    public SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId)
    {
        return fetchByRecIdAndCompanyId(recId, companyId, true);
    }


    /**
     * Returns the smpp configuration where recId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching smpp configuration, or <code>null</code> if a matching smpp
     *         configuration could not be found
     */
    @Override
    public SMPPConfiguration fetchByRecIdAndCompanyId(int recId, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{recId, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByRecIdAndCompanyId, finderArgs);
        }
        if (result instanceof SMPPConfiguration)
        {
            SMPPConfiguration smppConfiguration = (SMPPConfiguration) result;
            if ((recId != smppConfiguration.getRecId()) || (companyId != smppConfiguration.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SMPPCONFIGURATION_WHERE);
            sb.append(_FINDER_COLUMN_RECIDANDCOMPANYID_RECID_2);
            sb.append(_FINDER_COLUMN_RECIDANDCOMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(recId);
                queryPos.add(companyId);
                List<SMPPConfiguration> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByRecIdAndCompanyId, finderArgs, list);
                    }
                }
                else
                {
                    SMPPConfiguration smppConfiguration = list.get(0);
                    result = smppConfiguration;
                    cacheResult(smppConfiguration);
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
            return (SMPPConfiguration) result;
        }
    }


    /**
     * Removes the smpp configuration where recId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the smpp configuration that was removed
     */
    @Override
    public SMPPConfiguration removeByRecIdAndCompanyId(int recId, long companyId) throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = findByRecIdAndCompanyId(recId, companyId);
        return remove(smppConfiguration);
    }


    /**
     * Returns the number of smpp configurations where recId = &#63; and companyId =
     * &#63;.
     *
     * @param recId the rec ID
     * @param companyId the company ID
     * @return the number of matching smpp configurations
     */
    @Override
    public int countByRecIdAndCompanyId(int recId, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRecIdAndCompanyId;
        Object[] finderArgs = new Object[]{recId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SMPPCONFIGURATION_WHERE);
            sb.append(_FINDER_COLUMN_RECIDANDCOMPANYID_RECID_2);
            sb.append(_FINDER_COLUMN_RECIDANDCOMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(recId);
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

    private static final String _FINDER_COLUMN_RECIDANDCOMPANYID_RECID_2 = "smppConfiguration.recId = ? AND ";
    private static final String _FINDER_COLUMN_RECIDANDCOMPANYID_COMPANYID_2 = "smppConfiguration.companyId = ?";

    public SMPPConfigurationPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        dbColumnNames.put("password", "password_");
        setDBColumnNames(dbColumnNames);
        setModelClass(SMPPConfiguration.class);
        setModelImplClass(SMPPConfigurationImpl.class);
        setModelPKClass(int.class);
        setTable(SMPPConfigurationTable.INSTANCE);
    }


    /**
     * Caches the smpp configuration in the entity cache if it is enabled.
     *
     * @param smppConfiguration the smpp configuration
     */
    @Override
    public void cacheResult(SMPPConfiguration smppConfiguration)
    {
        dummyEntityCache.putResult(SMPPConfigurationImpl.class, smppConfiguration.getPrimaryKey(), smppConfiguration);
        dummyFinderCache.putResult(_finderPathFetchByRecIdAndCompanyId, new Object[]{smppConfiguration.getRecId(), smppConfiguration.getCompanyId()},
                smppConfiguration);
    }


    /**
     * Caches the smpp configurations in the entity cache if it is enabled.
     *
     * @param smppConfigurations the smpp configurations
     */
    @Override
    public void cacheResult(List<SMPPConfiguration> smppConfigurations)
    {
        for (SMPPConfiguration smppConfiguration : smppConfigurations)
        {
            if (dummyEntityCache.getResult(SMPPConfigurationImpl.class, smppConfiguration.getPrimaryKey()) == null)
            {
                cacheResult(smppConfiguration);
            }
        }
    }


    /**
     * Clears the cache for all smpp configurations.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SMPPConfigurationImpl.class);
        dummyFinderCache.clearCache(SMPPConfigurationImpl.class);
    }


    /**
     * Clears the cache for the smpp configuration.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SMPPConfiguration smppConfiguration)
    {
        dummyEntityCache.removeResult(SMPPConfigurationImpl.class, smppConfiguration);
    }


    @Override
    public void clearCache(List<SMPPConfiguration> smppConfigurations)
    {
        for (SMPPConfiguration smppConfiguration : smppConfigurations)
        {
            dummyEntityCache.removeResult(SMPPConfigurationImpl.class, smppConfiguration);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SMPPConfigurationImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SMPPConfigurationImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SMPPConfigurationModelImpl smppConfigurationModelImpl)
    {
        Object[] args = new Object[]{smppConfigurationModelImpl.getRecId(), smppConfigurationModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByRecIdAndCompanyId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByRecIdAndCompanyId, args, smppConfigurationModelImpl);
    }


    /**
     * Creates a new smpp configuration with the primary key. Does not add the smpp
     * configuration to the database.
     *
     * @param recId the primary key for the new smpp configuration
     * @return the new smpp configuration
     */
    @Override
    public SMPPConfiguration create(int recId)
    {
        SMPPConfiguration smppConfiguration = new SMPPConfigurationImpl();
        smppConfiguration.setNew(true);
        smppConfiguration.setPrimaryKey(recId);
        smppConfiguration.setCompanyId(CompanyThreadLocal.getCompanyId());
        return smppConfiguration;
    }


    /**
     * Removes the smpp configuration with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration that was removed
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    @Override
    public SMPPConfiguration remove(int recId) throws NoSuchSMPPConfigurationException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the smpp configuration with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the smpp configuration
     * @return the smpp configuration that was removed
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    @Override
    public SMPPConfiguration remove(Serializable primaryKey) throws NoSuchSMPPConfigurationException
    {
        Session session = null;
        try
        {
            session = openSession();
            SMPPConfiguration smppConfiguration = (SMPPConfiguration) session.get(SMPPConfigurationImpl.class, primaryKey);
            if (smppConfiguration == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSMPPConfigurationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(smppConfiguration);
        }
        catch (NoSuchSMPPConfigurationException noSuchEntityException)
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
    protected SMPPConfiguration removeImpl(SMPPConfiguration smppConfiguration)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(smppConfiguration))
            {
                smppConfiguration = (SMPPConfiguration) session.get(SMPPConfigurationImpl.class, smppConfiguration.getPrimaryKeyObj());
            }
            if (smppConfiguration != null)
            {
                session.delete(smppConfiguration);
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
        if (smppConfiguration != null)
        {
            clearCache(smppConfiguration);
        }
        return smppConfiguration;
    }


    @Override
    public SMPPConfiguration updateImpl(SMPPConfiguration smppConfiguration)
    {
        boolean isNew = smppConfiguration.isNew();
        if (!(smppConfiguration instanceof SMPPConfigurationModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(smppConfiguration.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(smppConfiguration);
                throw new IllegalArgumentException("Implement ModelWrapper in smppConfiguration proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SMPPConfiguration implementation " + smppConfiguration.getClass());
        }
        SMPPConfigurationModelImpl smppConfigurationModelImpl = (SMPPConfigurationModelImpl) smppConfiguration;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(smppConfiguration);
            }
            else
            {
                smppConfiguration = (SMPPConfiguration) session.merge(smppConfiguration);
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
        dummyEntityCache.putResult(SMPPConfigurationImpl.class, smppConfigurationModelImpl, false, true);
        cacheUniqueFindersCache(smppConfigurationModelImpl);
        if (isNew)
        {
            smppConfiguration.setNew(false);
        }
        smppConfiguration.resetOriginalValues();
        return smppConfiguration;
    }


    /**
     * Returns the smpp configuration with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the smpp configuration
     * @return the smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    @Override
    public SMPPConfiguration findByPrimaryKey(Serializable primaryKey) throws NoSuchSMPPConfigurationException
    {
        SMPPConfiguration smppConfiguration = fetchByPrimaryKey(primaryKey);
        if (smppConfiguration == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSMPPConfigurationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return smppConfiguration;
    }


    /**
     * Returns the smpp configuration with the primary key or throws a
     * <code>NoSuchSMPPConfigurationException</code> if it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration
     * @throws NoSuchSMPPConfigurationException if a smpp configuration with the primary
     *             key could not be found
     */
    @Override
    public SMPPConfiguration findByPrimaryKey(int recId) throws NoSuchSMPPConfigurationException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the smpp configuration with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration, or <code>null</code> if a smpp configuration with
     *         the primary key could not be found
     */
    @Override
    public SMPPConfiguration fetchByPrimaryKey(int recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the smpp configurations.
     *
     * @return the smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findAll(int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the smpp configurations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of smpp configurations
     */
    @Override
    public List<SMPPConfiguration> findAll(int start, int end, OrderByComparator<SMPPConfiguration> orderByComparator, boolean useFinderCache)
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
        List<SMPPConfiguration> list = null;
        if (useFinderCache)
        {
            list = (List<SMPPConfiguration>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SMPPCONFIGURATION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SMPPCONFIGURATION;
                sql = sql.concat(SMPPConfigurationModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SMPPConfiguration>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the smpp configurations from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SMPPConfiguration smppConfiguration : findAll())
        {
            remove(smppConfiguration);
        }
    }


    /**
     * Returns the number of smpp configurations.
     *
     * @return the number of smpp configurations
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
                Query query = session.createQuery(_SQL_COUNT_SMPPCONFIGURATION);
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
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SMPPCONFIGURATION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SMPPConfigurationModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the smpp configuration persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SMPPConfigurationModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
        _finderPathFetchByRecIdAndCompanyId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByRecIdAndCompanyId",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"recid", "companyId"}, true);
        _finderPathCountByRecIdAndCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRecIdAndCompanyId",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"recid", "companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(SMPPConfigurationImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SMPPCONFIGURATION = "SELECT smppConfiguration FROM SMPPConfiguration smppConfiguration";
    private static final String _SQL_SELECT_SMPPCONFIGURATION_WHERE = "SELECT smppConfiguration FROM SMPPConfiguration smppConfiguration WHERE ";
    private static final String _SQL_COUNT_SMPPCONFIGURATION = "SELECT COUNT(smppConfiguration) FROM SMPPConfiguration smppConfiguration";
    private static final String _SQL_COUNT_SMPPCONFIGURATION_WHERE = "SELECT COUNT(smppConfiguration) FROM SMPPConfiguration smppConfiguration WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "smppConfiguration.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SMPPConfiguration exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SMPPConfiguration exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SMPPConfigurationPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId", "password"});

    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SMPPConfigurationModelArgumentsResolver implements ArgumentsResolver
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
            SMPPConfigurationModelImpl smppConfigurationModelImpl = (SMPPConfigurationModelImpl) baseModel;
            long columnBitmask = smppConfigurationModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(smppConfigurationModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= smppConfigurationModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(smppConfigurationModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SMPPConfigurationImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SMPPConfigurationTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SMPPConfigurationModelImpl smppConfigurationModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = smppConfigurationModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = smppConfigurationModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}