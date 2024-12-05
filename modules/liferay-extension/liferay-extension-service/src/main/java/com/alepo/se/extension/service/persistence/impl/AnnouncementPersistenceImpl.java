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
package com.alepo.se.extension.service.persistence.impl;

import com.alepo.se.extension.exception.NoSuchAnnouncementException;
import com.alepo.se.extension.model.Announcement;
import com.alepo.se.extension.model.AnnouncementTable;
import com.alepo.se.extension.model.impl.AnnouncementImpl;
import com.alepo.se.extension.model.impl.AnnouncementModelImpl;
import com.alepo.se.extension.service.persistence.AnnouncementPersistence;
import com.alepo.se.extension.service.persistence.impl.constants.liferayextensionPersistenceConstants;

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
 * The persistence implementation for the announcement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AnnouncementPersistence.class, BasePersistence.class})
public class AnnouncementPersistenceImpl extends BasePersistenceImpl<Announcement> implements AnnouncementPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AnnouncementUtil</code> to access the announcement persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AnnouncementImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching announcements
     */
    @Override
    public List<Announcement> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @return the range of matching announcements
     */
    @Override
    public List<Announcement> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching announcements
     */
    @Override
    public List<Announcement> findByCompanyId(long companyId, int start, int end, OrderByComparator<Announcement> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching announcements
     */
    @Override
    public List<Announcement> findByCompanyId(long companyId, int start, int end, OrderByComparator<Announcement> orderByComparator,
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
        List<Announcement> list = null;
        if (useFinderCache)
        {
            list = (List<Announcement>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Announcement announcement : list)
                {
                    if (companyId != announcement.getCompanyId())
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
            sb.append(_SQL_SELECT_ANNOUNCEMENT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AnnouncementModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Announcement>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    @Override
    public Announcement findByCompanyId_First(long companyId, OrderByComparator<Announcement> orderByComparator) throws NoSuchAnnouncementException
    {
        Announcement announcement = fetchByCompanyId_First(companyId, orderByComparator);
        if (announcement != null)
        {
            return announcement;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAnnouncementException(sb.toString());
    }


    /**
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    @Override
    public Announcement fetchByCompanyId_First(long companyId, OrderByComparator<Announcement> orderByComparator)
    {
        List<Announcement> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    @Override
    public Announcement findByCompanyId_Last(long companyId, OrderByComparator<Announcement> orderByComparator) throws NoSuchAnnouncementException
    {
        Announcement announcement = fetchByCompanyId_Last(companyId, orderByComparator);
        if (announcement != null)
        {
            return announcement;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAnnouncementException(sb.toString());
    }


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    @Override
    public Announcement fetchByCompanyId_Last(long companyId, OrderByComparator<Announcement> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Announcement> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the announcements before and after the current announcement in the ordered
     * set where companyId = &#63;.
     *
     * @param announcementId the primary key of the current announcement
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    @Override
    public Announcement[] findByCompanyId_PrevAndNext(long announcementId, long companyId, OrderByComparator<Announcement> orderByComparator)
            throws NoSuchAnnouncementException
    {
        Announcement announcement = findByPrimaryKey(announcementId);
        Session session = null;
        try
        {
            session = openSession();
            Announcement[] array = new AnnouncementImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, announcement, companyId, orderByComparator, true);
            array[1] = announcement;
            array[2] = getByCompanyId_PrevAndNext(session, announcement, companyId, orderByComparator, false);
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


    protected Announcement getByCompanyId_PrevAndNext(Session session, Announcement announcement, long companyId,
            OrderByComparator<Announcement> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ANNOUNCEMENT_WHERE);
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
            sb.append(AnnouncementModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(announcement))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Announcement> list = query.list();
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
     * Removes all the announcements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Announcement announcement : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(announcement);
        }
    }


    /**
     * Returns the number of announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching announcements
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_ANNOUNCEMENT_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "announcement.companyId = ?";


    public AnnouncementPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("announcementId", "AnnouncementId");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("modifyDate", "ModifyDate");
        dbColumnNames.put("displayStartDate", "DisplayStartDate");
        dbColumnNames.put("displayExpirationDate", "DisplayExpirationDate");
        dbColumnNames.put("liferayRoleId", "LiferayRoleId");
        dbColumnNames.put("creatorId", "CreatorId");
        dbColumnNames.put("content", "Content");
        dbColumnNames.put("category", "Category");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("isDeleted", "IsDeleted");
        setDBColumnNames(dbColumnNames);
        setModelClass(Announcement.class);
        setModelImplClass(AnnouncementImpl.class);
        setModelPKClass(long.class);
        setTable(AnnouncementTable.INSTANCE);
    }


    /**
     * Caches the announcement in the entity cache if it is enabled.
     *
     * @param announcement the announcement
     */
    @Override
    public void cacheResult(Announcement announcement)
    {
        entityCache.putResult(AnnouncementImpl.class, announcement.getPrimaryKey(), announcement);
    }


    /**
     * Caches the announcements in the entity cache if it is enabled.
     *
     * @param announcements the announcements
     */
    @Override
    public void cacheResult(List<Announcement> announcements)
    {
        for (Announcement announcement : announcements)
        {
            if (entityCache.getResult(AnnouncementImpl.class, announcement.getPrimaryKey()) == null)
            {
                cacheResult(announcement);
            }
        }
    }


    /**
     * Clears the cache for all announcements.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AnnouncementImpl.class);
        finderCache.clearCache(AnnouncementImpl.class);
    }


    /**
     * Clears the cache for the announcement.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Announcement announcement)
    {
        entityCache.removeResult(AnnouncementImpl.class, announcement);
    }


    @Override
    public void clearCache(List<Announcement> announcements)
    {
        for (Announcement announcement : announcements)
        {
            entityCache.removeResult(AnnouncementImpl.class, announcement);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AnnouncementImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AnnouncementImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new announcement with the primary key. Does not add the announcement to
     * the database.
     *
     * @param announcementId the primary key for the new announcement
     * @return the new announcement
     */
    @Override
    public Announcement create(long announcementId)
    {
        Announcement announcement = new AnnouncementImpl();
        announcement.setNew(true);
        announcement.setPrimaryKey(announcementId);
        announcement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return announcement;
    }


    /**
     * Removes the announcement with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement that was removed
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    @Override
    public Announcement remove(long announcementId) throws NoSuchAnnouncementException
    {
        return remove((Serializable) announcementId);
    }


    /**
     * Removes the announcement with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the announcement
     * @return the announcement that was removed
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    @Override
    public Announcement remove(Serializable primaryKey) throws NoSuchAnnouncementException
    {
        Session session = null;
        try
        {
            session = openSession();
            Announcement announcement = (Announcement) session.get(AnnouncementImpl.class, primaryKey);
            if (announcement == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAnnouncementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(announcement);
        }
        catch (NoSuchAnnouncementException noSuchEntityException)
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
    protected Announcement removeImpl(Announcement announcement)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(announcement))
            {
                announcement = (Announcement) session.get(AnnouncementImpl.class, announcement.getPrimaryKeyObj());
            }
            if (announcement != null)
            {
                session.delete(announcement);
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
        if (announcement != null)
        {
            clearCache(announcement);
        }
        return announcement;
    }


    @Override
    public Announcement updateImpl(Announcement announcement)
    {
        boolean isNew = announcement.isNew();
        if (!(announcement instanceof AnnouncementModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(announcement.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(announcement);
                throw new IllegalArgumentException("Implement ModelWrapper in announcement proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Announcement implementation " + announcement.getClass());
        }
        AnnouncementModelImpl announcementModelImpl = (AnnouncementModelImpl) announcement;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(announcement);
            }
            else
            {
                announcement = (Announcement) session.merge(announcement);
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
        entityCache.putResult(AnnouncementImpl.class, announcementModelImpl, false, true);
        if (isNew)
        {
            announcement.setNew(false);
        }
        announcement.resetOriginalValues();
        return announcement;
    }


    /**
     * Returns the announcement with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the announcement
     * @return the announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    @Override
    public Announcement findByPrimaryKey(Serializable primaryKey) throws NoSuchAnnouncementException
    {
        Announcement announcement = fetchByPrimaryKey(primaryKey);
        if (announcement == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAnnouncementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return announcement;
    }


    /**
     * Returns the announcement with the primary key or throws a
     * <code>NoSuchAnnouncementException</code> if it could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    @Override
    public Announcement findByPrimaryKey(long announcementId) throws NoSuchAnnouncementException
    {
        return findByPrimaryKey((Serializable) announcementId);
    }


    /**
     * Returns the announcement with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement, or <code>null</code> if a announcement with the primary
     *         key could not be found
     */
    @Override
    public Announcement fetchByPrimaryKey(long announcementId)
    {
        return fetchByPrimaryKey((Serializable) announcementId);
    }


    /**
     * Returns all the announcements.
     *
     * @return the announcements
     */
    @Override
    public List<Announcement> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @return the range of announcements
     */
    @Override
    public List<Announcement> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of announcements
     */
    @Override
    public List<Announcement> findAll(int start, int end, OrderByComparator<Announcement> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of announcements
     */
    @Override
    public List<Announcement> findAll(int start, int end, OrderByComparator<Announcement> orderByComparator, boolean useFinderCache)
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
        List<Announcement> list = null;
        if (useFinderCache)
        {
            list = (List<Announcement>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ANNOUNCEMENT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ANNOUNCEMENT;
                sql = sql.concat(AnnouncementModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Announcement>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the announcements from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Announcement announcement : findAll())
        {
            remove(announcement);
        }
    }


    /**
     * Returns the number of announcements.
     *
     * @return the number of announcements
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_ANNOUNCEMENT);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "AnnouncementId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ANNOUNCEMENT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AnnouncementModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the announcement persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new AnnouncementModelArgumentsResolver(),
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
        entityCache.removeCache(AnnouncementImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_ANNOUNCEMENT = "SELECT announcement FROM Announcement announcement";
    private static final String _SQL_SELECT_ANNOUNCEMENT_WHERE = "SELECT announcement FROM Announcement announcement WHERE ";
    private static final String _SQL_COUNT_ANNOUNCEMENT = "SELECT COUNT(announcement) FROM Announcement announcement";
    private static final String _SQL_COUNT_ANNOUNCEMENT_WHERE = "SELECT COUNT(announcement) FROM Announcement announcement WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "announcement.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Announcement exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Announcement exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AnnouncementPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"announcementId", "createDate", "modifyDate",
            "displayStartDate", "displayExpirationDate", "liferayRoleId", "creatorId", "content", "category", "priority", "isDeleted"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AnnouncementModelArgumentsResolver implements ArgumentsResolver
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
            AnnouncementModelImpl announcementModelImpl = (AnnouncementModelImpl) baseModel;
            long columnBitmask = announcementModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(announcementModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= announcementModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(announcementModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AnnouncementImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AnnouncementTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AnnouncementModelImpl announcementModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = announcementModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = announcementModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}