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

import com.alepo.se.crm.rc.exception.NoSuchCUGMembersException;
import com.alepo.se.crm.rc.model.CUGMembers;
import com.alepo.se.crm.rc.model.CUGMembersTable;
import com.alepo.se.crm.rc.model.impl.CUGMembersImpl;
import com.alepo.se.crm.rc.model.impl.CUGMembersModelImpl;
import com.alepo.se.crm.rc.service.persistence.CUGMembersPK;
import com.alepo.se.crm.rc.service.persistence.CUGMembersPersistence;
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
 * The persistence implementation for the cug members service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CUGMembersPersistence.class, BasePersistence.class})
public class CUGMembersPersistenceImpl extends BasePersistenceImpl<CUGMembers> implements CUGMembersPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CUGMembersUtil</code> to access the cug members persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CUGMembersImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cug memberses
     */
    @Override
    public List<CUGMembers> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of matching cug memberses
     */
    @Override
    public List<CUGMembers> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cug memberses
     */
    @Override
    public List<CUGMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<CUGMembers> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cug memberses
     */
    @Override
    public List<CUGMembers> findByCompanyId(long companyId, int start, int end, OrderByComparator<CUGMembers> orderByComparator,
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
        List<CUGMembers> list = null;
        if (useFinderCache)
        {
            list = (List<CUGMembers>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CUGMembers cugMembers : list)
                {
                    if (companyId != cugMembers.getCompanyId())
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
            sb.append(_SQL_SELECT_CUGMEMBERS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CUGMembersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CUGMembers>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    @Override
    public CUGMembers findByCompanyId_First(long companyId, OrderByComparator<CUGMembers> orderByComparator) throws NoSuchCUGMembersException
    {
        CUGMembers cugMembers = fetchByCompanyId_First(companyId, orderByComparator);
        if (cugMembers != null)
        {
            return cugMembers;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCUGMembersException(sb.toString());
    }


    /**
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    @Override
    public CUGMembers fetchByCompanyId_First(long companyId, OrderByComparator<CUGMembers> orderByComparator)
    {
        List<CUGMembers> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    @Override
    public CUGMembers findByCompanyId_Last(long companyId, OrderByComparator<CUGMembers> orderByComparator) throws NoSuchCUGMembersException
    {
        CUGMembers cugMembers = fetchByCompanyId_Last(companyId, orderByComparator);
        if (cugMembers != null)
        {
            return cugMembers;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCUGMembersException(sb.toString());
    }


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    @Override
    public CUGMembers fetchByCompanyId_Last(long companyId, OrderByComparator<CUGMembers> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CUGMembers> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the cug memberses before and after the current cug members in the ordered
     * set where companyId = &#63;.
     *
     * @param cugMembersPK the primary key of the current cug members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    @Override
    public CUGMembers[] findByCompanyId_PrevAndNext(CUGMembersPK cugMembersPK, long companyId, OrderByComparator<CUGMembers> orderByComparator)
            throws NoSuchCUGMembersException
    {
        CUGMembers cugMembers = findByPrimaryKey(cugMembersPK);
        Session session = null;
        try
        {
            session = openSession();
            CUGMembers[] array = new CUGMembersImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, cugMembers, companyId, orderByComparator, true);
            array[1] = cugMembers;
            array[2] = getByCompanyId_PrevAndNext(session, cugMembers, companyId, orderByComparator, false);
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


    protected CUGMembers getByCompanyId_PrevAndNext(Session session, CUGMembers cugMembers, long companyId,
            OrderByComparator<CUGMembers> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CUGMEMBERS_WHERE);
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
            sb.append(CUGMembersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(cugMembers))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CUGMembers> list = query.list();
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
     * Removes all the cug memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CUGMembers cugMembers : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(cugMembers);
        }
    }


    /**
     * Returns the number of cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cug memberses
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
            sb.append(_SQL_COUNT_CUGMEMBERS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "cugMembers.companyId = ?";


    public CUGMembersPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("cugId", "CugId");
        dbColumnNames.put("msisdnNumber", "MsisdnNumber");
        setDBColumnNames(dbColumnNames);
        setModelClass(CUGMembers.class);
        setModelImplClass(CUGMembersImpl.class);
        setModelPKClass(CUGMembersPK.class);
        setTable(CUGMembersTable.INSTANCE);
    }


    /**
     * Caches the cug members in the entity cache if it is enabled.
     *
     * @param cugMembers the cug members
     */
    @Override
    public void cacheResult(CUGMembers cugMembers)
    {
        dummyEntityCache.putResult(CUGMembersImpl.class, cugMembers.getPrimaryKey(), cugMembers);
    }


    /**
     * Caches the cug memberses in the entity cache if it is enabled.
     *
     * @param cugMemberses the cug memberses
     */
    @Override
    public void cacheResult(List<CUGMembers> cugMemberses)
    {
        for (CUGMembers cugMembers : cugMemberses)
        {
            if (dummyEntityCache.getResult(CUGMembersImpl.class, cugMembers.getPrimaryKey()) == null)
            {
                cacheResult(cugMembers);
            }
        }
    }


    /**
     * Clears the cache for all cug memberses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CUGMembersImpl.class);
        dummyFinderCache.clearCache(CUGMembersImpl.class);
    }


    /**
     * Clears the cache for the cug members.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CUGMembers cugMembers)
    {
        dummyEntityCache.removeResult(CUGMembersImpl.class, cugMembers);
    }


    @Override
    public void clearCache(List<CUGMembers> cugMemberses)
    {
        for (CUGMembers cugMembers : cugMemberses)
        {
            dummyEntityCache.removeResult(CUGMembersImpl.class, cugMembers);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CUGMembersImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CUGMembersImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new cug members with the primary key. Does not add the cug members to the
     * database.
     *
     * @param cugMembersPK the primary key for the new cug members
     * @return the new cug members
     */
    @Override
    public CUGMembers create(CUGMembersPK cugMembersPK)
    {
        CUGMembers cugMembers = new CUGMembersImpl();
        cugMembers.setNew(true);
        cugMembers.setPrimaryKey(cugMembersPK);
        cugMembers.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cugMembers;
    }


    /**
     * Removes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members that was removed
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    @Override
    public CUGMembers remove(CUGMembersPK cugMembersPK) throws NoSuchCUGMembersException
    {
        return remove((Serializable) cugMembersPK);
    }


    /**
     * Removes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the cug members
     * @return the cug members that was removed
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    @Override
    public CUGMembers remove(Serializable primaryKey) throws NoSuchCUGMembersException
    {
        Session session = null;
        try
        {
            session = openSession();
            CUGMembers cugMembers = (CUGMembers) session.get(CUGMembersImpl.class, primaryKey);
            if (cugMembers == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCUGMembersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(cugMembers);
        }
        catch (NoSuchCUGMembersException noSuchEntityException)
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
    protected CUGMembers removeImpl(CUGMembers cugMembers)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(cugMembers))
            {
                cugMembers = (CUGMembers) session.get(CUGMembersImpl.class, cugMembers.getPrimaryKeyObj());
            }
            if (cugMembers != null)
            {
                session.delete(cugMembers);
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
        if (cugMembers != null)
        {
            clearCache(cugMembers);
        }
        return cugMembers;
    }


    @Override
    public CUGMembers updateImpl(CUGMembers cugMembers)
    {
        boolean isNew = cugMembers.isNew();
        if (!(cugMembers instanceof CUGMembersModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(cugMembers.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(cugMembers);
                throw new IllegalArgumentException("Implement ModelWrapper in cugMembers proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom CUGMembers implementation " + cugMembers.getClass());
        }
        CUGMembersModelImpl cugMembersModelImpl = (CUGMembersModelImpl) cugMembers;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(cugMembers);
            }
            else
            {
                cugMembers = (CUGMembers) session.merge(cugMembers);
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
        dummyEntityCache.putResult(CUGMembersImpl.class, cugMembersModelImpl, false, true);
        if (isNew)
        {
            cugMembers.setNew(false);
        }
        cugMembers.resetOriginalValues();
        return cugMembers;
    }


    /**
     * Returns the cug members with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the cug members
     * @return the cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    @Override
    public CUGMembers findByPrimaryKey(Serializable primaryKey) throws NoSuchCUGMembersException
    {
        CUGMembers cugMembers = fetchByPrimaryKey(primaryKey);
        if (cugMembers == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCUGMembersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return cugMembers;
    }


    /**
     * Returns the cug members with the primary key or throws a
     * <code>NoSuchCUGMembersException</code> if it could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    @Override
    public CUGMembers findByPrimaryKey(CUGMembersPK cugMembersPK) throws NoSuchCUGMembersException
    {
        return findByPrimaryKey((Serializable) cugMembersPK);
    }


    /**
     * Returns the cug members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members, or <code>null</code> if a cug members with the primary key
     *         could not be found
     */
    @Override
    public CUGMembers fetchByPrimaryKey(CUGMembersPK cugMembersPK)
    {
        return fetchByPrimaryKey((Serializable) cugMembersPK);
    }


    /**
     * Returns all the cug memberses.
     *
     * @return the cug memberses
     */
    @Override
    public List<CUGMembers> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of cug memberses
     */
    @Override
    public List<CUGMembers> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cug memberses
     */
    @Override
    public List<CUGMembers> findAll(int start, int end, OrderByComparator<CUGMembers> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cug memberses
     */
    @Override
    public List<CUGMembers> findAll(int start, int end, OrderByComparator<CUGMembers> orderByComparator, boolean useFinderCache)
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
        List<CUGMembers> list = null;
        if (useFinderCache)
        {
            list = (List<CUGMembers>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CUGMEMBERS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CUGMEMBERS;
                sql = sql.concat(CUGMembersModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CUGMembers>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the cug memberses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CUGMembers cugMembers : findAll())
        {
            remove(cugMembers);
        }
    }


    /**
     * Returns the number of cug memberses.
     *
     * @return the number of cug memberses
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
                Query query = session.createQuery(_SQL_COUNT_CUGMEMBERS);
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
        return "cugMembersPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CUGMEMBERS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CUGMembersModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the cug members persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new CUGMembersModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(CUGMembersImpl.class.getName());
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
    private static final String _SQL_SELECT_CUGMEMBERS = "SELECT cugMembers FROM CUGMembers cugMembers";
    private static final String _SQL_SELECT_CUGMEMBERS_WHERE = "SELECT cugMembers FROM CUGMembers cugMembers WHERE ";
    private static final String _SQL_COUNT_CUGMEMBERS = "SELECT COUNT(cugMembers) FROM CUGMembers cugMembers";
    private static final String _SQL_COUNT_CUGMEMBERS_WHERE = "SELECT COUNT(cugMembers) FROM CUGMembers cugMembers WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "cugMembers.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CUGMembers exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CUGMembers exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CUGMembersPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"cugId", "msisdnNumber"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"cugId", "msisdnNumber"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CUGMembersModelArgumentsResolver implements ArgumentsResolver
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
            CUGMembersModelImpl cugMembersModelImpl = (CUGMembersModelImpl) baseModel;
            long columnBitmask = cugMembersModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(cugMembersModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= cugMembersModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(cugMembersModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CUGMembersImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CUGMembersTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CUGMembersModelImpl cugMembersModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = cugMembersModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = cugMembersModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}