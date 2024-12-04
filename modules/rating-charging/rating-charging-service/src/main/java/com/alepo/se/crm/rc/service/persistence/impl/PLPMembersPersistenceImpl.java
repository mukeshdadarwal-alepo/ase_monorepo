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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchPLPMembersException;
import com.alepo.se.crm.rc.model.PLPMembers;
import com.alepo.se.crm.rc.model.PLPMembersTable;
import com.alepo.se.crm.rc.model.impl.PLPMembersImpl;
import com.alepo.se.crm.rc.model.impl.PLPMembersModelImpl;
import com.alepo.se.crm.rc.service.persistence.PLPMembersPK;
import com.alepo.se.crm.rc.service.persistence.PLPMembersPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the plp members service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PLPMembersPersistence.class, BasePersistence.class})
public class PLPMembersPersistenceImpl extends BasePersistenceImpl<PLPMembers> implements PLPMembersPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PLPMembersUtil</code> to access the plp members persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PLPMembersImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plp memberses
     */
    @Override
    public List<PLPMembers> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of matching plp memberses
     */
    @Override
    public List<PLPMembers> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plp memberses
     */
    @Override
    public List<PLPMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<PLPMembers> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plp memberses
     */
    @Override
    public List<PLPMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<PLPMembers> orderByComparator,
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
        List<PLPMembers> list = null;
        if (useFinderCache)
        {
            list = (List<PLPMembers>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PLPMembers plpMembers : list)
                {
                    if (companyId != plpMembers.getCompanyId())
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
            sb.append(_SQL_SELECT_PLPMEMBERS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PLPMembersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PLPMembers>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    @Override
    public PLPMembers findByCompanyId_First(long companyId, OrderByComparator<PLPMembers> orderByComparator) throws NoSuchPLPMembersException
    {
        PLPMembers plpMembers = fetchByCompanyId_First(companyId, orderByComparator);
        if (plpMembers != null)
        {
            return plpMembers;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPLPMembersException(sb.toString());
    }


    /**
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    @Override
    public PLPMembers fetchByCompanyId_First(long companyId, OrderByComparator<PLPMembers> orderByComparator)
    {
        List<PLPMembers> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    @Override
    public PLPMembers findByCompanyId_Last(long companyId, OrderByComparator<PLPMembers> orderByComparator) throws NoSuchPLPMembersException
    {
        PLPMembers plpMembers = fetchByCompanyId_Last(companyId, orderByComparator);
        if (plpMembers != null)
        {
            return plpMembers;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPLPMembersException(sb.toString());
    }


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    @Override
    public PLPMembers fetchByCompanyId_Last(long companyId, OrderByComparator<PLPMembers> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PLPMembers> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the plp memberses before and after the current plp members in the ordered
     * set where companyId = &#63;.
     *
     * @param plpMembersPK the primary key of the current plp members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    @Override
    public PLPMembers[] findByCompanyId_PrevAndNext(PLPMembersPK plpMembersPK, long companyId, OrderByComparator<PLPMembers> orderByComparator)
            throws NoSuchPLPMembersException
    {
        PLPMembers plpMembers = findByPrimaryKey(plpMembersPK);
        Session session = null;
        try
        {
            session = openSession();
            PLPMembers[] array = new PLPMembersImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, plpMembers, companyId, orderByComparator, true);
            array[1] = plpMembers;
            array[2] = getByCompanyId_PrevAndNext(session, plpMembers, companyId, orderByComparator, false);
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


    protected PLPMembers getByCompanyId_PrevAndNext(Session session, PLPMembers plpMembers, long companyId,
            OrderByComparator<PLPMembers> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PLPMEMBERS_WHERE);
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
            sb.append(PLPMembersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(plpMembers))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PLPMembers> list = query.list();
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
     * Removes all the plp memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PLPMembers plpMembers : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(plpMembers);
        }
    }


    /**
     * Returns the number of plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plp memberses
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
            sb.append(_SQL_COUNT_PLPMEMBERS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "plpMembers.companyId = ?";


    public PLPMembersPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriptionIndex", "SubscriptionIndex");
        dbColumnNames.put("plpMemberExpiry", "ExpiryDate");
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(PLPMembers.class);
        setModelImplClass(PLPMembersImpl.class);
        setModelPKClass(PLPMembersPK.class);
        setTable(PLPMembersTable.INSTANCE);
    }


    /**
     * Caches the plp members in the entity cache if it is enabled.
     *
     * @param plpMembers the plp members
     */
    @Override
    public void cacheResult(PLPMembers plpMembers)
    {
        dummyEntityCache.putResult(PLPMembersImpl.class, plpMembers.getPrimaryKey(), plpMembers);
    }


    /**
     * Caches the plp memberses in the entity cache if it is enabled.
     *
     * @param plpMemberses the plp memberses
     */
    @Override
    public void cacheResult(List<PLPMembers> plpMemberses)
    {
        for (PLPMembers plpMembers : plpMemberses)
        {
            if (dummyEntityCache.getResult(PLPMembersImpl.class, plpMembers.getPrimaryKey()) == null)
            {
                cacheResult(plpMembers);
            }
        }
    }


    /**
     * Clears the cache for all plp memberses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PLPMembersImpl.class);
        dummyFinderCache.clearCache(PLPMembersImpl.class);
    }


    /**
     * Clears the cache for the plp members.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PLPMembers plpMembers)
    {
        dummyEntityCache.removeResult(PLPMembersImpl.class, plpMembers);
    }


    @Override
    public void clearCache(List<PLPMembers> plpMemberses)
    {
        for (PLPMembers plpMembers : plpMemberses)
        {
            dummyEntityCache.removeResult(PLPMembersImpl.class, plpMembers);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PLPMembersImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PLPMembersImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new plp members with the primary key. Does not add the plp members to the
     * database.
     *
     * @param plpMembersPK the primary key for the new plp members
     * @return the new plp members
     */
    @Override
    public PLPMembers create(PLPMembersPK plpMembersPK)
    {
        PLPMembers plpMembers = new PLPMembersImpl();
        plpMembers.setNew(true);
        plpMembers.setPrimaryKey(plpMembersPK);
        plpMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return plpMembers;
    }


    /**
     * Removes the plp members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members that was removed
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    @Override
    public PLPMembers remove(PLPMembersPK plpMembersPK) throws NoSuchPLPMembersException
    {
        return remove((Serializable) plpMembersPK);
    }


    /**
     * Removes the plp members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the plp members
     * @return the plp members that was removed
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    @Override
    public PLPMembers remove(Serializable primaryKey) throws NoSuchPLPMembersException
    {
        Session session = null;
        try
        {
            session = openSession();
            PLPMembers plpMembers = (PLPMembers) session.get(PLPMembersImpl.class, primaryKey);
            if (plpMembers == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPLPMembersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(plpMembers);
        }
        catch (NoSuchPLPMembersException noSuchEntityException)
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
    protected PLPMembers removeImpl(PLPMembers plpMembers)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(plpMembers))
            {
                plpMembers = (PLPMembers) session.get(PLPMembersImpl.class, plpMembers.getPrimaryKeyObj());
            }
            if (plpMembers != null)
            {
                session.delete(plpMembers);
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
        if (plpMembers != null)
        {
            clearCache(plpMembers);
        }
        return plpMembers;
    }


    @Override
    public PLPMembers updateImpl(PLPMembers plpMembers)
    {
        boolean isNew = plpMembers.isNew();
        if (!(plpMembers instanceof PLPMembersModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(plpMembers.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(plpMembers);
                throw new IllegalArgumentException("Implement ModelWrapper in plpMembers proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PLPMembers implementation " + plpMembers.getClass());
        }
        PLPMembersModelImpl plpMembersModelImpl = (PLPMembersModelImpl) plpMembers;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(plpMembers);
            }
            else
            {
                plpMembers = (PLPMembers) session.merge(plpMembers);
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
        dummyEntityCache.putResult(PLPMembersImpl.class, plpMembersModelImpl, false, true);
        if (isNew)
        {
            plpMembers.setNew(false);
        }
        plpMembers.resetOriginalValues();
        return plpMembers;
    }


    /**
     * Returns the plp members with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the plp members
     * @return the plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    @Override
    public PLPMembers findByPrimaryKey(Serializable primaryKey) throws NoSuchPLPMembersException
    {
        PLPMembers plpMembers = fetchByPrimaryKey(primaryKey);
        if (plpMembers == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPLPMembersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return plpMembers;
    }


    /**
     * Returns the plp members with the primary key or throws a
     * <code>NoSuchPLPMembersException</code> if it could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    @Override
    public PLPMembers findByPrimaryKey(PLPMembersPK plpMembersPK) throws NoSuchPLPMembersException
    {
        return findByPrimaryKey((Serializable) plpMembersPK);
    }


    /**
     * Returns the plp members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members, or <code>null</code> if a plp members with the primary key
     *         could not be found
     */
    @Override
    public PLPMembers fetchByPrimaryKey(PLPMembersPK plpMembersPK)
    {
        return fetchByPrimaryKey((Serializable) plpMembersPK);
    }


    /**
     * Returns all the plp memberses.
     *
     * @return the plp memberses
     */
    @Override
    public List<PLPMembers> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of plp memberses
     */
    @Override
    public List<PLPMembers> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plp memberses
     */
    @Override
    public List<PLPMembers> findAll(int start, int end, OrderByComparator<PLPMembers> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plp memberses
     */
    @Override
    public List<PLPMembers> findAll(int start, int end, OrderByComparator<PLPMembers> orderByComparator, boolean useFinderCache)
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
        List<PLPMembers> list = null;
        if (useFinderCache)
        {
            list = (List<PLPMembers>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PLPMEMBERS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PLPMEMBERS;
                sql = sql.concat(PLPMembersModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PLPMembers>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the plp memberses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PLPMembers plpMembers : findAll())
        {
            remove(plpMembers);
        }
    }


    /**
     * Returns the number of plp memberses.
     *
     * @return the number of plp memberses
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
                Query query = session.createQuery(_SQL_COUNT_PLPMEMBERS);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "plpMembersPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PLPMEMBERS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PLPMembersModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the plp members persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PLPMembersModelArgumentsResolver(),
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
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(PLPMembersImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_PLPMEMBERS = "SELECT plpMembers FROM PLPMembers plpMembers";
    private static final String _SQL_SELECT_PLPMEMBERS_WHERE = "SELECT plpMembers FROM PLPMembers plpMembers WHERE ";
    private static final String _SQL_COUNT_PLPMEMBERS = "SELECT COUNT(plpMembers) FROM PLPMembers plpMembers";
    private static final String _SQL_COUNT_PLPMEMBERS_WHERE = "SELECT COUNT(plpMembers) FROM PLPMembers plpMembers WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "plpMembers.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PLPMembers exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PLPMembers exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PLPMembersPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"subscriptionIndex", "plpMemberExpiry", "serviceTransactionIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"subscriptionIndex", "serviceTransactionIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PLPMembersModelArgumentsResolver implements ArgumentsResolver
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
            PLPMembersModelImpl plpMembersModelImpl = (PLPMembersModelImpl) baseModel;
            long columnBitmask = plpMembersModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(plpMembersModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= plpMembersModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(plpMembersModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PLPMembersImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PLPMembersTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PLPMembersModelImpl plpMembersModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = plpMembersModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = plpMembersModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}