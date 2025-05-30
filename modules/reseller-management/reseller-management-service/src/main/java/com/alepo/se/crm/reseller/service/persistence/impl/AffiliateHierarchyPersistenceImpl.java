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
package com.alepo.se.crm.reseller.service.persistence.impl;

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.AffiliateHierarchyTable;
import com.alepo.se.crm.reseller.model.impl.AffiliateHierarchyImpl;
import com.alepo.se.crm.reseller.model.impl.AffiliateHierarchyModelImpl;
import com.alepo.se.crm.reseller.service.persistence.AffiliateHierarchyPersistence;
import com.alepo.se.crm.reseller.service.persistence.impl.constants.resellermanagementPersistenceConstants;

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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the affiliate hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AffiliateHierarchyPersistence.class, BasePersistence.class})
public class AffiliateHierarchyPersistenceImpl extends BasePersistenceImpl<AffiliateHierarchy> implements AffiliateHierarchyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AffiliateHierarchyUtil</code> to access the affiliate hierarchy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AffiliateHierarchyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByParentAffiliateIndex;
    private FinderPath _finderPathWithoutPaginationFindByParentAffiliateIndex;
    private FinderPath _finderPathCountByParentAffiliateIndex;


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        return findByParentAffiliateIndex(parentAffiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end)
    {
        return findByParentAffiliateIndex(parentAffiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByParentAffiliateIndex(parentAffiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByParentAffiliateIndex;
                finderArgs = new Object[]{parentAffiliateIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByParentAffiliateIndex;
            finderArgs = new Object[]{parentAffiliateIndex, companyId, start, end, orderByComparator};
        }
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (!Objects.equals(parentAffiliateIndex, affiliateHierarchy.getParentAffiliateIndex())
                            || (companyId != affiliateHierarchy.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_PARENTAFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentAffiliateIndex.longValue());
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByParentAffiliateIndex_First(parentAffiliateIndex, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentAffiliateIndex=");
        sb.append(parentAffiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByParentAffiliateIndex(parentAffiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByParentAffiliateIndex_Last(parentAffiliateIndex, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentAffiliateIndex=");
        sb.append(parentAffiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByParentAffiliateIndex(parentAffiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByParentAffiliateIndex(parentAffiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByParentAffiliateIndex_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByParentAffiliateIndex_PrevAndNext(session, affiliateHierarchy, parentAffiliateIndex, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByParentAffiliateIndex_PrevAndNext(session, affiliateHierarchy, parentAffiliateIndex, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByParentAffiliateIndex_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy,
            Long parentAffiliateIndex, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_PARENTAFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(parentAffiliateIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByParentAffiliateIndex(parentAffiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByParentAffiliateIndex;
        Object[] finderArgs = new Object[]{parentAffiliateIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_PARENTAFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTAFFILIATEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentAffiliateIndex.longValue());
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

    private static final String _FINDER_COLUMN_PARENTAFFILIATEINDEX_PARENTAFFILIATEINDEX_2 = "affiliateHierarchy.parentAffiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_PARENTAFFILIATEINDEX_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByIsRoot;
    private FinderPath _finderPathWithoutPaginationFindByIsRoot;
    private FinderPath _finderPathCountByIsRoot;


    /**
     * Returns all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId)
    {
        return findByIsRoot(isRoot, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where isRoot = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end)
    {
        return findByIsRoot(isRoot, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByIsRoot(isRoot, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByIsRoot;
                finderArgs = new Object[]{isRoot, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByIsRoot;
            finderArgs = new Object[]{isRoot, companyId, start, end, orderByComparator};
        }
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (!Objects.equals(isRoot, affiliateHierarchy.getIsRoot()) || (companyId != affiliateHierarchy.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ISROOT_ISROOT_2);
            sb.append(_FINDER_COLUMN_ISROOT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isRoot.booleanValue());
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByIsRoot_First(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByIsRoot_First(isRoot, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isRoot=");
        sb.append(isRoot);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByIsRoot_First(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByIsRoot(isRoot, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByIsRoot_Last(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByIsRoot_Last(isRoot, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isRoot=");
        sb.append(isRoot);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByIsRoot_Last(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByIsRoot(isRoot, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByIsRoot(isRoot, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where isRoot = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByIsRoot_PrevAndNext(long affiliateIndex, Boolean isRoot, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByIsRoot_PrevAndNext(session, affiliateHierarchy, isRoot, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByIsRoot_PrevAndNext(session, affiliateHierarchy, isRoot, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByIsRoot_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy, Boolean isRoot, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_ISROOT_ISROOT_2);
        sb.append(_FINDER_COLUMN_ISROOT_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(isRoot.booleanValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;
     * from the database.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     */
    @Override
    public void removeByIsRoot(Boolean isRoot, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByIsRoot(isRoot, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where isRoot = &#63; and companyId =
     * &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByIsRoot(Boolean isRoot, long companyId)
    {
        FinderPath finderPath = _finderPathCountByIsRoot;
        Object[] finderArgs = new Object[]{isRoot, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ISROOT_ISROOT_2);
            sb.append(_FINDER_COLUMN_ISROOT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isRoot.booleanValue());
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

    private static final String _FINDER_COLUMN_ISROOT_ISROOT_2 = "affiliateHierarchy.isRoot = ? AND ";
    private static final String _FINDER_COLUMN_ISROOT_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRootParentAndLevel;
    private FinderPath _finderPathWithoutPaginationFindByRootParentAndLevel;
    private FinderPath _finderPathCountByRootParentAndLevel;


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        return findByRootParentAndLevel(rootParent, level, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and level
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end)
    {
        return findByRootParentAndLevel(rootParent, level, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByRootParentAndLevel(rootParent, level, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRootParentAndLevel;
                finderArgs = new Object[]{rootParent, level, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRootParentAndLevel;
            finderArgs = new Object[]{rootParent, level, companyId, start, end, orderByComparator};
        }
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (!Objects.equals(rootParent, affiliateHierarchy.getRootParent()) || (level != affiliateHierarchy.getLevel())
                            || (companyId != affiliateHierarchy.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_ROOTPARENT_2);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_LEVEL_2);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootParent.longValue());
                queryPos.add(level);
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByRootParentAndLevel_First(rootParent, level, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootParent=");
        sb.append(rootParent);
        sb.append(", level=");
        sb.append(level);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByRootParentAndLevel(rootParent, level, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByRootParentAndLevel_Last(rootParent, level, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootParent=");
        sb.append(rootParent);
        sb.append(", level=");
        sb.append(level);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByRootParentAndLevel(rootParent, level, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByRootParentAndLevel(rootParent, level, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and level = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByRootParentAndLevel_PrevAndNext(long affiliateIndex, Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByRootParentAndLevel_PrevAndNext(session, affiliateHierarchy, rootParent, level, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByRootParentAndLevel_PrevAndNext(session, affiliateHierarchy, rootParent, level, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByRootParentAndLevel_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy, Long rootParent,
            int level, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_ROOTPARENT_2);
        sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_LEVEL_2);
        sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(rootParent.longValue());
        queryPos.add(level);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63; from the database.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     */
    @Override
    public void removeByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByRootParentAndLevel(rootParent, level, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and level =
     * &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRootParentAndLevel;
        Object[] finderArgs = new Object[]{rootParent, level, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_ROOTPARENT_2);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_LEVEL_2);
            sb.append(_FINDER_COLUMN_ROOTPARENTANDLEVEL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootParent.longValue());
                queryPos.add(level);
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

    private static final String _FINDER_COLUMN_ROOTPARENTANDLEVEL_ROOTPARENT_2 = "affiliateHierarchy.rootParent = ? AND ";
    private static final String _FINDER_COLUMN_ROOTPARENTANDLEVEL_LEVEL_2 = "affiliateHierarchy.level = ? AND ";
    private static final String _FINDER_COLUMN_ROOTPARENTANDLEVEL_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRootParent;
    private FinderPath _finderPathWithoutPaginationFindByRootParent;
    private FinderPath _finderPathCountByRootParent;


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId)
    {
        return findByRootParent(rootParent, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end)
    {
        return findByRootParent(rootParent, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByRootParent(rootParent, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRootParent;
                finderArgs = new Object[]{rootParent, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRootParent;
            finderArgs = new Object[]{rootParent, companyId, start, end, orderByComparator};
        }
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (!Objects.equals(rootParent, affiliateHierarchy.getRootParent()) || (companyId != affiliateHierarchy.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTPARENT_ROOTPARENT_2);
            sb.append(_FINDER_COLUMN_ROOTPARENT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootParent.longValue());
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByRootParent_First(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByRootParent_First(rootParent, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootParent=");
        sb.append(rootParent);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByRootParent_First(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByRootParent(rootParent, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByRootParent_Last(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByRootParent_Last(rootParent, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("rootParent=");
        sb.append(rootParent);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByRootParent_Last(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByRootParent(rootParent, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByRootParent(rootParent, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByRootParent_PrevAndNext(long affiliateIndex, Long rootParent, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByRootParent_PrevAndNext(session, affiliateHierarchy, rootParent, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByRootParent_PrevAndNext(session, affiliateHierarchy, rootParent, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByRootParent_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy, Long rootParent, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_ROOTPARENT_ROOTPARENT_2);
        sb.append(_FINDER_COLUMN_ROOTPARENT_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(rootParent.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     */
    @Override
    public void removeByRootParent(Long rootParent, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByRootParent(rootParent, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and companyId
     * = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByRootParent(Long rootParent, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRootParent;
        Object[] finderArgs = new Object[]{rootParent, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_ROOTPARENT_ROOTPARENT_2);
            sb.append(_FINDER_COLUMN_ROOTPARENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(rootParent.longValue());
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

    private static final String _FINDER_COLUMN_ROOTPARENT_ROOTPARENT_2 = "affiliateHierarchy.rootParent = ? AND ";
    private static final String _FINDER_COLUMN_ROOTPARENT_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByNoOfChildAllowed;
    private FinderPath _finderPathWithPaginationCountByNoOfChildAllowed;


    /**
     * Returns all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        return findByNoOfChildAllowed(noOfChildAllowed, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where noOfChildAllowed &gt; &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end)
    {
        return findByNoOfChildAllowed(noOfChildAllowed, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByNoOfChildAllowed(noOfChildAllowed, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByNoOfChildAllowed;
        finderArgs = new Object[]{noOfChildAllowed, companyId, start, end, orderByComparator};
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if ((noOfChildAllowed >= affiliateHierarchy.getNoOfChildAllowed()) || (companyId != affiliateHierarchy.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_NOOFCHILDALLOWED_2);
            sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noOfChildAllowed);
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByNoOfChildAllowed_First(noOfChildAllowed, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("noOfChildAllowed>");
        sb.append(noOfChildAllowed);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByNoOfChildAllowed(noOfChildAllowed, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByNoOfChildAllowed_Last(noOfChildAllowed, companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("noOfChildAllowed>");
        sb.append(noOfChildAllowed);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByNoOfChildAllowed(noOfChildAllowed, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByNoOfChildAllowed(noOfChildAllowed, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByNoOfChildAllowed_PrevAndNext(long affiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByNoOfChildAllowed_PrevAndNext(session, affiliateHierarchy, noOfChildAllowed, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByNoOfChildAllowed_PrevAndNext(session, affiliateHierarchy, noOfChildAllowed, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByNoOfChildAllowed_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy, int noOfChildAllowed,
            long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_NOOFCHILDALLOWED_2);
        sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(noOfChildAllowed);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63; from the database.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    @Override
    public void removeByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByNoOfChildAllowed(noOfChildAllowed, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByNoOfChildAllowed;
        Object[] finderArgs = new Object[]{noOfChildAllowed, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_NOOFCHILDALLOWED_2);
            sb.append(_FINDER_COLUMN_NOOFCHILDALLOWED_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noOfChildAllowed);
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

    private static final String _FINDER_COLUMN_NOOFCHILDALLOWED_NOOFCHILDALLOWED_2 = "affiliateHierarchy.noOfChildAllowed > ? AND ";
    private static final String _FINDER_COLUMN_NOOFCHILDALLOWED_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByParentAndChildAllowed;
    private FinderPath _finderPathWithPaginationCountByParentAndChildAllowed;


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        return findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start, int end)
    {
        return findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByParentAndChildAllowed;
        finderArgs = new Object[]{parentAffiliateIndex, noOfChildAllowed, companyId, start, end, orderByComparator};
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (!Objects.equals(parentAffiliateIndex, affiliateHierarchy.getParentAffiliateIndex())
                            || (noOfChildAllowed >= affiliateHierarchy.getNoOfChildAllowed()) || (companyId != affiliateHierarchy.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_PARENTAFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_NOOFCHILDALLOWED_2);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentAffiliateIndex.longValue());
                queryPos.add(noOfChildAllowed);
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByParentAndChildAllowed_First(parentAffiliateIndex, noOfChildAllowed, companyId,
                orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentAffiliateIndex=");
        sb.append(parentAffiliateIndex);
        sb.append(", noOfChildAllowed>");
        sb.append(noOfChildAllowed);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByParentAndChildAllowed_Last(parentAffiliateIndex, noOfChildAllowed, companyId,
                orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentAffiliateIndex=");
        sb.append(parentAffiliateIndex);
        sb.append(", noOfChildAllowed>");
        sb.append(noOfChildAllowed);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByParentAndChildAllowed_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, int noOfChildAllowed,
            long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByParentAndChildAllowed_PrevAndNext(session, affiliateHierarchy, parentAffiliateIndex, noOfChildAllowed, companyId,
                    orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByParentAndChildAllowed_PrevAndNext(session, affiliateHierarchy, parentAffiliateIndex, noOfChildAllowed, companyId,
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


    protected AffiliateHierarchy getByParentAndChildAllowed_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy,
            Long parentAffiliateIndex, int noOfChildAllowed, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_PARENTAFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_NOOFCHILDALLOWED_2);
        sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_COMPANYID_2);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(parentAffiliateIndex.longValue());
        queryPos.add(noOfChildAllowed);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    @Override
    public void removeByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    @Override
    public int countByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByParentAndChildAllowed;
        Object[] finderArgs = new Object[]{parentAffiliateIndex, noOfChildAllowed, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_PARENTAFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_NOOFCHILDALLOWED_2);
            sb.append(_FINDER_COLUMN_PARENTANDCHILDALLOWED_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentAffiliateIndex.longValue());
                queryPos.add(noOfChildAllowed);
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

    private static final String _FINDER_COLUMN_PARENTANDCHILDALLOWED_PARENTAFFILIATEINDEX_2 = "affiliateHierarchy.parentAffiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_PARENTANDCHILDALLOWED_NOOFCHILDALLOWED_2 = "affiliateHierarchy.noOfChildAllowed > ? AND ";
    private static final String _FINDER_COLUMN_PARENTANDCHILDALLOWED_COMPANYID_2 = "affiliateHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator,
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
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateHierarchy affiliateHierarchy : list)
                {
                    if (companyId != affiliateHierarchy.getCompanyId())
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
            sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByCompanyId_First(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByCompanyId_First(companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        List<AffiliateHierarchy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    @Override
    public AffiliateHierarchy findByCompanyId_Last(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (affiliateHierarchy != null)
        {
            return affiliateHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateHierarchyException(sb.toString());
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    @Override
    public AffiliateHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateHierarchy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy[] array = new AffiliateHierarchyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, affiliateHierarchy, companyId, orderByComparator, true);
            array[1] = affiliateHierarchy;
            array[2] = getByCompanyId_PrevAndNext(session, affiliateHierarchy, companyId, orderByComparator, false);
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


    protected AffiliateHierarchy getByCompanyId_PrevAndNext(Session session, AffiliateHierarchy affiliateHierarchy, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEHIERARCHY_WHERE);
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
            sb.append(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateHierarchy> list = query.list();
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
     * Removes all the affiliate hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AffiliateHierarchy affiliateHierarchy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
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
            sb.append(_SQL_COUNT_AFFILIATEHIERARCHY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "affiliateHierarchy.companyId = ?";


    public AffiliateHierarchyPersistenceImpl()
    {
        setModelClass(AffiliateHierarchy.class);
        setModelImplClass(AffiliateHierarchyImpl.class);
        setModelPKClass(long.class);
        setTable(AffiliateHierarchyTable.INSTANCE);
    }


    /**
     * Caches the affiliate hierarchy in the entity cache if it is enabled.
     *
     * @param affiliateHierarchy the affiliate hierarchy
     */
    @Override
    public void cacheResult(AffiliateHierarchy affiliateHierarchy)
    {
        entityCache.putResult(AffiliateHierarchyImpl.class, affiliateHierarchy.getPrimaryKey(), affiliateHierarchy);
    }


    /**
     * Caches the affiliate hierarchies in the entity cache if it is enabled.
     *
     * @param affiliateHierarchies the affiliate hierarchies
     */
    @Override
    public void cacheResult(List<AffiliateHierarchy> affiliateHierarchies)
    {
        for (AffiliateHierarchy affiliateHierarchy : affiliateHierarchies)
        {
            if (entityCache.getResult(AffiliateHierarchyImpl.class, affiliateHierarchy.getPrimaryKey()) == null)
            {
                cacheResult(affiliateHierarchy);
            }
        }
    }


    /**
     * Clears the cache for all affiliate hierarchies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AffiliateHierarchyImpl.class);
        finderCache.clearCache(AffiliateHierarchyImpl.class);
    }


    /**
     * Clears the cache for the affiliate hierarchy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AffiliateHierarchy affiliateHierarchy)
    {
        entityCache.removeResult(AffiliateHierarchyImpl.class, affiliateHierarchy);
    }


    @Override
    public void clearCache(List<AffiliateHierarchy> affiliateHierarchies)
    {
        for (AffiliateHierarchy affiliateHierarchy : affiliateHierarchies)
        {
            entityCache.removeResult(AffiliateHierarchyImpl.class, affiliateHierarchy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AffiliateHierarchyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AffiliateHierarchyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new affiliate hierarchy with the primary key. Does not add the affiliate
     * hierarchy to the database.
     *
     * @param affiliateIndex the primary key for the new affiliate hierarchy
     * @return the new affiliate hierarchy
     */
    @Override
    public AffiliateHierarchy create(long affiliateIndex)
    {
        AffiliateHierarchy affiliateHierarchy = new AffiliateHierarchyImpl();
        affiliateHierarchy.setNew(true);
        affiliateHierarchy.setPrimaryKey(affiliateIndex);
        affiliateHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateHierarchy;
    }


    /**
     * Removes the affiliate hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy remove(long affiliateIndex) throws NoSuchAffiliateHierarchyException
    {
        return remove((Serializable) affiliateIndex);
    }


    /**
     * Removes the affiliate hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy remove(Serializable primaryKey) throws NoSuchAffiliateHierarchyException
    {
        Session session = null;
        try
        {
            session = openSession();
            AffiliateHierarchy affiliateHierarchy = (AffiliateHierarchy) session.get(AffiliateHierarchyImpl.class, primaryKey);
            if (affiliateHierarchy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAffiliateHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(affiliateHierarchy);
        }
        catch (NoSuchAffiliateHierarchyException noSuchEntityException)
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
    protected AffiliateHierarchy removeImpl(AffiliateHierarchy affiliateHierarchy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(affiliateHierarchy))
            {
                affiliateHierarchy = (AffiliateHierarchy) session.get(AffiliateHierarchyImpl.class, affiliateHierarchy.getPrimaryKeyObj());
            }
            if (affiliateHierarchy != null)
            {
                session.delete(affiliateHierarchy);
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
        if (affiliateHierarchy != null)
        {
            clearCache(affiliateHierarchy);
        }
        return affiliateHierarchy;
    }


    @Override
    public AffiliateHierarchy updateImpl(AffiliateHierarchy affiliateHierarchy)
    {
        boolean isNew = affiliateHierarchy.isNew();
        if (!(affiliateHierarchy instanceof AffiliateHierarchyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(affiliateHierarchy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(affiliateHierarchy);
                throw new IllegalArgumentException("Implement ModelWrapper in affiliateHierarchy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom AffiliateHierarchy implementation " + affiliateHierarchy.getClass());
        }
        AffiliateHierarchyModelImpl affiliateHierarchyModelImpl = (AffiliateHierarchyModelImpl) affiliateHierarchy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(affiliateHierarchy);
            }
            else
            {
                affiliateHierarchy = (AffiliateHierarchy) session.merge(affiliateHierarchy);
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
        entityCache.putResult(AffiliateHierarchyImpl.class, affiliateHierarchyModelImpl, false, true);
        if (isNew)
        {
            affiliateHierarchy.setNew(false);
        }
        affiliateHierarchy.resetOriginalValues();
        return affiliateHierarchy;
    }


    /**
     * Returns the affiliate hierarchy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy findByPrimaryKey(Serializable primaryKey) throws NoSuchAffiliateHierarchyException
    {
        AffiliateHierarchy affiliateHierarchy = fetchByPrimaryKey(primaryKey);
        if (affiliateHierarchy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAffiliateHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return affiliateHierarchy;
    }


    /**
     * Returns the affiliate hierarchy with the primary key or throws a
     * <code>NoSuchAffiliateHierarchyException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    @Override
    public AffiliateHierarchy findByPrimaryKey(long affiliateIndex) throws NoSuchAffiliateHierarchyException
    {
        return findByPrimaryKey((Serializable) affiliateIndex);
    }


    /**
     * Returns the affiliate hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy, or <code>null</code> if a affiliate hierarchy with
     *         the primary key could not be found
     */
    @Override
    public AffiliateHierarchy fetchByPrimaryKey(long affiliateIndex)
    {
        return fetchByPrimaryKey((Serializable) affiliateIndex);
    }


    /**
     * Returns all the affiliate hierarchies.
     *
     * @return the affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findAll(int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate hierarchies
     */
    @Override
    public List<AffiliateHierarchy> findAll(int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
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
        List<AffiliateHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateHierarchy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AFFILIATEHIERARCHY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AFFILIATEHIERARCHY;
                sql = sql.concat(AffiliateHierarchyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AffiliateHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the affiliate hierarchies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AffiliateHierarchy affiliateHierarchy : findAll())
        {
            remove(affiliateHierarchy);
        }
    }


    /**
     * Returns the number of affiliate hierarchies.
     *
     * @return the number of affiliate hierarchies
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
                Query query = session.createQuery(_SQL_COUNT_AFFILIATEHIERARCHY);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "affiliateIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AFFILIATEHIERARCHY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AffiliateHierarchyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the affiliate hierarchy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AffiliateHierarchyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByParentAffiliateIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByParentAffiliateIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"parentAffiliateIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByParentAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByParentAffiliateIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"parentAffiliateIndex", "companyId"}, true);
        _finderPathCountByParentAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByParentAffiliateIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"parentAffiliateIndex", "companyId"}, false);
        _finderPathWithPaginationFindByIsRoot = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByIsRoot", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"isRoot", "companyId"}, true);
        _finderPathWithoutPaginationFindByIsRoot = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByIsRoot",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isRoot", "companyId"}, true);
        _finderPathCountByIsRoot = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIsRoot",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isRoot", "companyId"}, false);
        _finderPathWithPaginationFindByRootParentAndLevel = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRootParentAndLevel", new String[]{Long.class.getName(), Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"rootParent", "level", "companyId"}, true);
        _finderPathWithoutPaginationFindByRootParentAndLevel = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRootParentAndLevel",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()}, new String[]{"rootParent", "level", "companyId"},
                true);
        _finderPathCountByRootParentAndLevel = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRootParentAndLevel",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()}, new String[]{"rootParent", "level", "companyId"},
                false);
        _finderPathWithPaginationFindByRootParent = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRootParent", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"rootParent", "companyId"}, true);
        _finderPathWithoutPaginationFindByRootParent = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRootParent",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"rootParent", "companyId"}, true);
        _finderPathCountByRootParent = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRootParent",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"rootParent", "companyId"}, false);
        _finderPathWithPaginationFindByNoOfChildAllowed = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByNoOfChildAllowed", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"noOfChildAllowed", "companyId"}, true);
        _finderPathWithPaginationCountByNoOfChildAllowed = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByNoOfChildAllowed",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"noOfChildAllowed", "companyId"}, false);
        _finderPathWithPaginationFindByParentAndChildAllowed = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByParentAndChildAllowed", new String[]{Long.class.getName(), Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"parentAffiliateIndex", "noOfChildAllowed", "companyId"}, true);
        _finderPathWithPaginationCountByParentAndChildAllowed = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByParentAndChildAllowed",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"parentAffiliateIndex", "noOfChildAllowed", "companyId"}, false);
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
        entityCache.removeCache(AffiliateHierarchyImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_AFFILIATEHIERARCHY = "SELECT affiliateHierarchy FROM AffiliateHierarchy affiliateHierarchy";
    private static final String _SQL_SELECT_AFFILIATEHIERARCHY_WHERE = "SELECT affiliateHierarchy FROM AffiliateHierarchy affiliateHierarchy WHERE ";
    private static final String _SQL_COUNT_AFFILIATEHIERARCHY = "SELECT COUNT(affiliateHierarchy) FROM AffiliateHierarchy affiliateHierarchy";
    private static final String _SQL_COUNT_AFFILIATEHIERARCHY_WHERE = "SELECT COUNT(affiliateHierarchy) FROM AffiliateHierarchy affiliateHierarchy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "affiliateHierarchy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AffiliateHierarchy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AffiliateHierarchy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AffiliateHierarchyPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AffiliateHierarchyModelArgumentsResolver implements ArgumentsResolver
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
            AffiliateHierarchyModelImpl affiliateHierarchyModelImpl = (AffiliateHierarchyModelImpl) baseModel;
            long columnBitmask = affiliateHierarchyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(affiliateHierarchyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= affiliateHierarchyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(affiliateHierarchyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AffiliateHierarchyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AffiliateHierarchyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AffiliateHierarchyModelImpl affiliateHierarchyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = affiliateHierarchyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = affiliateHierarchyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}