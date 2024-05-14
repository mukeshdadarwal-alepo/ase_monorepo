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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchFeesTypeException;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.FeesTypeTable;
import com.alepo.se.crm.pc.model.impl.FeesTypeImpl;
import com.alepo.se.crm.pc.model.impl.FeesTypeModelImpl;
import com.alepo.se.crm.pc.service.persistence.FeesTypePersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the fees type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FeesTypePersistence.class, BasePersistence.class})
public class FeesTypePersistenceImpl extends BasePersistenceImpl<FeesType> implements FeesTypePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>FeesTypeUtil</code>
     * to access the fees type persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FeesTypeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByName;
    private FinderPath _finderPathCountByName;


    /**
     * Returns the fees type where name = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param name the name
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    @Override
    public FeesType findByName(String name) throws NoSuchFeesTypeException
    {
        FeesType feesType = fetchByName(name);
        if (feesType == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("name=");
            sb.append(name);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchFeesTypeException(sb.toString());
        }
        return feesType;
    }


    /**
     * Returns the fees type where name = &#63; or returns <code>null</code> if it could
     * not be found. Uses the finder cache.
     *
     * @param name the name
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    @Override
    public FeesType fetchByName(String name)
    {
        return fetchByName(name, true);
    }


    /**
     * Returns the fees type where name = &#63; or returns <code>null</code> if it could
     * not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    @Override
    public FeesType fetchByName(String name, boolean useFinderCache)
    {
        name = Objects.toString(name, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{name};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByName, finderArgs);
        }
        if (result instanceof FeesType)
        {
            FeesType feesType = (FeesType) result;
            if (!Objects.equals(name, feesType.getName()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_FEESTYPE_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
                }
                List<FeesType> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByName, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{name};
                            }
                            _log.warn("FeesTypePersistenceImpl.fetchByName(String, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    FeesType feesType = list.get(0);
                    result = feesType;
                    cacheResult(feesType);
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
            return (FeesType) result;
        }
    }


    /**
     * Removes the fees type where name = &#63; from the database.
     *
     * @param name the name
     * @return the fees type that was removed
     */
    @Override
    public FeesType removeByName(String name) throws NoSuchFeesTypeException
    {
        FeesType feesType = findByName(name);
        return remove(feesType);
    }


    /**
     * Returns the number of fees types where name = &#63;.
     *
     * @param name the name
     * @return the number of matching fees types
     */
    @Override
    public int countByName(String name)
    {
        name = Objects.toString(name, "");
        FinderPath finderPath = _finderPathCountByName;
        Object[] finderArgs = new Object[]{name};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_FEESTYPE_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
                }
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

    private static final String _FINDER_COLUMN_NAME_NAME_2 = "feesType.name = ?";
    private static final String _FINDER_COLUMN_NAME_NAME_3 = "(feesType.name IS NULL OR feesType.name = '')";
    private FinderPath _finderPathFetchByGLCode;
    private FinderPath _finderPathCountByGLCode;


    /**
     * Returns the fees type where glCode = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param glCode the gl code
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    @Override
    public FeesType findByGLCode(int glCode) throws NoSuchFeesTypeException
    {
        FeesType feesType = fetchByGLCode(glCode);
        if (feesType == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("glCode=");
            sb.append(glCode);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchFeesTypeException(sb.toString());
        }
        return feesType;
    }


    /**
     * Returns the fees type where glCode = &#63; or returns <code>null</code> if it could
     * not be found. Uses the finder cache.
     *
     * @param glCode the gl code
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    @Override
    public FeesType fetchByGLCode(int glCode)
    {
        return fetchByGLCode(glCode, true);
    }


    /**
     * Returns the fees type where glCode = &#63; or returns <code>null</code> if it could
     * not be found, optionally using the finder cache.
     *
     * @param glCode the gl code
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    @Override
    public FeesType fetchByGLCode(int glCode, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{glCode};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByGLCode, finderArgs);
        }
        if (result instanceof FeesType)
        {
            FeesType feesType = (FeesType) result;
            if (glCode != feesType.getGlCode())
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_FEESTYPE_WHERE);
            sb.append(_FINDER_COLUMN_GLCODE_GLCODE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(glCode);
                List<FeesType> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByGLCode, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{glCode};
                            }
                            _log.warn("FeesTypePersistenceImpl.fetchByGLCode(int, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    FeesType feesType = list.get(0);
                    result = feesType;
                    cacheResult(feesType);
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
            return (FeesType) result;
        }
    }


    /**
     * Removes the fees type where glCode = &#63; from the database.
     *
     * @param glCode the gl code
     * @return the fees type that was removed
     */
    @Override
    public FeesType removeByGLCode(int glCode) throws NoSuchFeesTypeException
    {
        FeesType feesType = findByGLCode(glCode);
        return remove(feesType);
    }


    /**
     * Returns the number of fees types where glCode = &#63;.
     *
     * @param glCode the gl code
     * @return the number of matching fees types
     */
    @Override
    public int countByGLCode(int glCode)
    {
        FinderPath finderPath = _finderPathCountByGLCode;
        Object[] finderArgs = new Object[]{glCode};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_FEESTYPE_WHERE);
            sb.append(_FINDER_COLUMN_GLCODE_GLCODE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(glCode);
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

    private static final String _FINDER_COLUMN_GLCODE_GLCODE_2 = "feesType.glCode = ?";
    private FinderPath _finderPathWithPaginationFindByFeeCategory;
    private FinderPath _finderPathWithoutPaginationFindByFeeCategory;
    private FinderPath _finderPathCountByFeeCategory;


    /**
     * Returns all the fees types where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @return the matching fees types
     */
    @Override
    public List<FeesType> findByFeeCategory(int feeCategory)
    {
        return findByFeeCategory(feeCategory, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of matching fees types
     */
    @Override
    public List<FeesType> findByFeeCategory(int feeCategory, int start, int end)
    {
        return findByFeeCategory(feeCategory, start, end, null);
    }


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching fees types
     */
    @Override
    public List<FeesType> findByFeeCategory(int feeCategory, int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return findByFeeCategory(feeCategory, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching fees types
     */
    @Override
    public List<FeesType> findByFeeCategory(int feeCategory, int start, int end, OrderByComparator<FeesType> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByFeeCategory;
                finderArgs = new Object[]{feeCategory};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByFeeCategory;
            finderArgs = new Object[]{feeCategory, start, end, orderByComparator};
        }
        List<FeesType> list = null;
        if (useFinderCache)
        {
            list = (List<FeesType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FeesType feesType : list)
                {
                    if (feeCategory != feesType.getFeeCategory())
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
            sb.append(_SQL_SELECT_FEESTYPE_WHERE);
            sb.append(_FINDER_COLUMN_FEECATEGORY_FEECATEGORY_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FeesTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(feeCategory);
                list = (List<FeesType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    @Override
    public FeesType findByFeeCategory_First(int feeCategory, OrderByComparator<FeesType> orderByComparator) throws NoSuchFeesTypeException
    {
        FeesType feesType = fetchByFeeCategory_First(feeCategory, orderByComparator);
        if (feesType != null)
        {
            return feesType;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("feeCategory=");
        sb.append(feeCategory);
        sb.append("}");
        throw new NoSuchFeesTypeException(sb.toString());
    }


    /**
     * Returns the first fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    @Override
    public FeesType fetchByFeeCategory_First(int feeCategory, OrderByComparator<FeesType> orderByComparator)
    {
        List<FeesType> list = findByFeeCategory(feeCategory, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    @Override
    public FeesType findByFeeCategory_Last(int feeCategory, OrderByComparator<FeesType> orderByComparator) throws NoSuchFeesTypeException
    {
        FeesType feesType = fetchByFeeCategory_Last(feeCategory, orderByComparator);
        if (feesType != null)
        {
            return feesType;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("feeCategory=");
        sb.append(feeCategory);
        sb.append("}");
        throw new NoSuchFeesTypeException(sb.toString());
    }


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    @Override
    public FeesType fetchByFeeCategory_Last(int feeCategory, OrderByComparator<FeesType> orderByComparator)
    {
        int count = countByFeeCategory(feeCategory);
        if (count == 0)
        {
            return null;
        }
        List<FeesType> list = findByFeeCategory(feeCategory, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the fees types before and after the current fees type in the ordered set
     * where feeCategory = &#63;.
     *
     * @param feeTypeIndex the primary key of the current fees type
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    @Override
    public FeesType[] findByFeeCategory_PrevAndNext(long feeTypeIndex, int feeCategory, OrderByComparator<FeesType> orderByComparator)
            throws NoSuchFeesTypeException
    {
        FeesType feesType = findByPrimaryKey(feeTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            FeesType[] array = new FeesTypeImpl[3];
            array[0] = getByFeeCategory_PrevAndNext(session, feesType, feeCategory, orderByComparator, true);
            array[1] = feesType;
            array[2] = getByFeeCategory_PrevAndNext(session, feesType, feeCategory, orderByComparator, false);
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


    protected FeesType getByFeeCategory_PrevAndNext(Session session, FeesType feesType, int feeCategory,
            OrderByComparator<FeesType> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FEESTYPE_WHERE);
        sb.append(_FINDER_COLUMN_FEECATEGORY_FEECATEGORY_2);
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
            sb.append(FeesTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(feeCategory);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(feesType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FeesType> list = query.list();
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
     * Removes all the fees types where feeCategory = &#63; from the database.
     *
     * @param feeCategory the fee category
     */
    @Override
    public void removeByFeeCategory(int feeCategory)
    {
        for (FeesType feesType : findByFeeCategory(feeCategory, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(feesType);
        }
    }


    /**
     * Returns the number of fees types where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @return the number of matching fees types
     */
    @Override
    public int countByFeeCategory(int feeCategory)
    {
        FinderPath finderPath = _finderPathCountByFeeCategory;
        Object[] finderArgs = new Object[]{feeCategory};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_FEESTYPE_WHERE);
            sb.append(_FINDER_COLUMN_FEECATEGORY_FEECATEGORY_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(feeCategory);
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

    private static final String _FINDER_COLUMN_FEECATEGORY_FEECATEGORY_2 = "feesType.feeCategory = ?";


    public FeesTypePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("feeTypeIndex", "FeeTypeIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("glCode", "GLCode");
        dbColumnNames.put("feeCategory", "FeeCategory");
        setDBColumnNames(dbColumnNames);
        setModelClass(FeesType.class);
        setModelImplClass(FeesTypeImpl.class);
        setModelPKClass(long.class);
        setTable(FeesTypeTable.INSTANCE);
    }


    /**
     * Caches the fees type in the entity cache if it is enabled.
     *
     * @param feesType the fees type
     */
    @Override
    public void cacheResult(FeesType feesType)
    {
        entityCache.putResult(FeesTypeImpl.class, feesType.getPrimaryKey(), feesType);
        finderCache.putResult(_finderPathFetchByName, new Object[]{feesType.getName()}, feesType);
        finderCache.putResult(_finderPathFetchByGLCode, new Object[]{feesType.getGlCode()}, feesType);
    }


    /**
     * Caches the fees types in the entity cache if it is enabled.
     *
     * @param feesTypes the fees types
     */
    @Override
    public void cacheResult(List<FeesType> feesTypes)
    {
        for (FeesType feesType : feesTypes)
        {
            if (entityCache.getResult(FeesTypeImpl.class, feesType.getPrimaryKey()) == null)
            {
                cacheResult(feesType);
            }
        }
    }


    /**
     * Clears the cache for all fees types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(FeesTypeImpl.class);
        finderCache.clearCache(FeesTypeImpl.class);
    }


    /**
     * Clears the cache for the fees type.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FeesType feesType)
    {
        entityCache.removeResult(FeesTypeImpl.class, feesType);
    }


    @Override
    public void clearCache(List<FeesType> feesTypes)
    {
        for (FeesType feesType : feesTypes)
        {
            entityCache.removeResult(FeesTypeImpl.class, feesType);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(FeesTypeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(FeesTypeImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(FeesTypeModelImpl feesTypeModelImpl)
    {
        Object[] args = new Object[]{feesTypeModelImpl.getName()};
        finderCache.putResult(_finderPathCountByName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByName, args, feesTypeModelImpl);
        args = new Object[]{feesTypeModelImpl.getGlCode()};
        finderCache.putResult(_finderPathCountByGLCode, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByGLCode, args, feesTypeModelImpl);
    }


    /**
     * Creates a new fees type with the primary key. Does not add the fees type to the
     * database.
     *
     * @param feeTypeIndex the primary key for the new fees type
     * @return the new fees type
     */
    @Override
    public FeesType create(long feeTypeIndex)
    {
        FeesType feesType = new FeesTypeImpl();
        feesType.setNew(true);
        feesType.setPrimaryKey(feeTypeIndex);
        return feesType;
    }


    /**
     * Removes the fees type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type that was removed
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    @Override
    public FeesType remove(long feeTypeIndex) throws NoSuchFeesTypeException
    {
        return remove((Serializable) feeTypeIndex);
    }


    /**
     * Removes the fees type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the fees type
     * @return the fees type that was removed
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    @Override
    public FeesType remove(Serializable primaryKey) throws NoSuchFeesTypeException
    {
        Session session = null;
        try
        {
            session = openSession();
            FeesType feesType = (FeesType) session.get(FeesTypeImpl.class, primaryKey);
            if (feesType == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFeesTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(feesType);
        }
        catch (NoSuchFeesTypeException noSuchEntityException)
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
    protected FeesType removeImpl(FeesType feesType)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(feesType))
            {
                feesType = (FeesType) session.get(FeesTypeImpl.class, feesType.getPrimaryKeyObj());
            }
            if (feesType != null)
            {
                session.delete(feesType);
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
        if (feesType != null)
        {
            clearCache(feesType);
        }
        return feesType;
    }


    @Override
    public FeesType updateImpl(FeesType feesType)
    {
        boolean isNew = feesType.isNew();
        if (!(feesType instanceof FeesTypeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(feesType.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(feesType);
                throw new IllegalArgumentException("Implement ModelWrapper in feesType proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom FeesType implementation " + feesType.getClass());
        }
        FeesTypeModelImpl feesTypeModelImpl = (FeesTypeModelImpl) feesType;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(feesType);
            }
            else
            {
                feesType = (FeesType) session.merge(feesType);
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
        entityCache.putResult(FeesTypeImpl.class, feesTypeModelImpl, false, true);
        cacheUniqueFindersCache(feesTypeModelImpl);
        if (isNew)
        {
            feesType.setNew(false);
        }
        feesType.resetOriginalValues();
        return feesType;
    }


    /**
     * Returns the fees type with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the fees type
     * @return the fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    @Override
    public FeesType findByPrimaryKey(Serializable primaryKey) throws NoSuchFeesTypeException
    {
        FeesType feesType = fetchByPrimaryKey(primaryKey);
        if (feesType == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFeesTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return feesType;
    }


    /**
     * Returns the fees type with the primary key or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    @Override
    public FeesType findByPrimaryKey(long feeTypeIndex) throws NoSuchFeesTypeException
    {
        return findByPrimaryKey((Serializable) feeTypeIndex);
    }


    /**
     * Returns the fees type with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type, or <code>null</code> if a fees type with the primary key
     *         could not be found
     */
    @Override
    public FeesType fetchByPrimaryKey(long feeTypeIndex)
    {
        return fetchByPrimaryKey((Serializable) feeTypeIndex);
    }


    /**
     * Returns all the fees types.
     *
     * @return the fees types
     */
    @Override
    public List<FeesType> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of fees types
     */
    @Override
    public List<FeesType> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of fees types
     */
    @Override
    public List<FeesType> findAll(int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of fees types
     */
    @Override
    public List<FeesType> findAll(int start, int end, OrderByComparator<FeesType> orderByComparator, boolean useFinderCache)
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
        List<FeesType> list = null;
        if (useFinderCache)
        {
            list = (List<FeesType>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FEESTYPE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FEESTYPE;
                sql = sql.concat(FeesTypeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FeesType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the fees types from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FeesType feesType : findAll())
        {
            remove(feesType);
        }
    }


    /**
     * Returns the number of fees types.
     *
     * @return the number of fees types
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
                Query query = session.createQuery(_SQL_COUNT_FEESTYPE);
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
        return "FeeTypeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FEESTYPE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FeesTypeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the fees type persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new FeesTypeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByName", new String[]{String.class.getName()}, new String[]{"Name"},
                true);
        _finderPathCountByName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByName", new String[]{String.class.getName()},
                new String[]{"Name"}, false);
        _finderPathFetchByGLCode = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByGLCode", new String[]{Integer.class.getName()},
                new String[]{"GLCode"}, true);
        _finderPathCountByGLCode = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByGLCode", new String[]{Integer.class.getName()},
                new String[]{"GLCode"}, false);
        _finderPathWithPaginationFindByFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByFeeCategory",
                new String[]{Integer.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"FeeCategory"}, true);
        _finderPathWithoutPaginationFindByFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByFeeCategory",
                new String[]{Integer.class.getName()}, new String[]{"FeeCategory"}, true);
        _finderPathCountByFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByFeeCategory",
                new String[]{Integer.class.getName()}, new String[]{"FeeCategory"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(FeesTypeImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_FEESTYPE = "SELECT feesType FROM FeesType feesType";
    private static final String _SQL_SELECT_FEESTYPE_WHERE = "SELECT feesType FROM FeesType feesType WHERE ";
    private static final String _SQL_COUNT_FEESTYPE = "SELECT COUNT(feesType) FROM FeesType feesType";
    private static final String _SQL_COUNT_FEESTYPE_WHERE = "SELECT COUNT(feesType) FROM FeesType feesType WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "feesType.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FeesType exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No FeesType exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(FeesTypePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"feeTypeIndex", "name", "description", "glCode", "feeCategory"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FeesTypeModelArgumentsResolver implements ArgumentsResolver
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
            FeesTypeModelImpl feesTypeModelImpl = (FeesTypeModelImpl) baseModel;
            long columnBitmask = feesTypeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(feesTypeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= feesTypeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(feesTypeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FeesTypeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FeesTypeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FeesTypeModelImpl feesTypeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = feesTypeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = feesTypeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}