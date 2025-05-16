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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberDetailTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberDetailPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Arrays;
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
 * The persistence implementation for the subscriber detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberDetailPersistence.class, BasePersistence.class})
public class SubscriberDetailPersistenceImpl extends BasePersistenceImpl<SubscriberDetail> implements SubscriberDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberDetailUtil</code> to access the subscriber detail persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByMobile;
    private FinderPath _finderPathCountByMobile;


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByMobile(String mobile, long companyId) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByMobile(mobile, companyId);
        if (subscriberDetail == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("mobile=");
            sb.append(mobile);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberDetailException(sb.toString());
        }
        return subscriberDetail;
    }


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByMobile(String mobile, long companyId)
    {
        return fetchByMobile(mobile, companyId, true);
    }


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByMobile(String mobile, long companyId, boolean useFinderCache)
    {
        mobile = Objects.toString(mobile, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{mobile, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByMobile, finderArgs);
        }
        if (result instanceof SubscriberDetail)
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) result;
            if (!Objects.equals(mobile, subscriberDetail.getMobile()) || (companyId != subscriberDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
            boolean bindMobile = false;
            if (mobile.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MOBILE_MOBILE_3);
            }
            else
            {
                bindMobile = true;
                sb.append(_FINDER_COLUMN_MOBILE_MOBILE_2);
            }
            sb.append(_FINDER_COLUMN_MOBILE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindMobile)
                {
                    queryPos.add(mobile);
                }
                queryPos.add(companyId);
                List<SubscriberDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByMobile, finderArgs, list);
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
                                finderArgs = new Object[]{mobile, companyId};
                            }
                            _log.warn("SubscriberDetailPersistenceImpl.fetchByMobile(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberDetail subscriberDetail = list.get(0);
                    result = subscriberDetail;
                    cacheResult(subscriberDetail);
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
            return (SubscriberDetail) result;
        }
    }


    /**
     * Removes the subscriber detail where mobile = &#63; and companyId = &#63; from the
     * database.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    @Override
    public SubscriberDetail removeByMobile(String mobile, long companyId) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = findByMobile(mobile, companyId);
        return remove(subscriberDetail);
    }


    /**
     * Returns the number of subscriber details where mobile = &#63; and companyId =
     * &#63;.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    @Override
    public int countByMobile(String mobile, long companyId)
    {
        mobile = Objects.toString(mobile, "");
        FinderPath finderPath = _finderPathCountByMobile;
        Object[] finderArgs = new Object[]{mobile, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERDETAIL_WHERE);
            boolean bindMobile = false;
            if (mobile.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MOBILE_MOBILE_3);
            }
            else
            {
                bindMobile = true;
                sb.append(_FINDER_COLUMN_MOBILE_MOBILE_2);
            }
            sb.append(_FINDER_COLUMN_MOBILE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindMobile)
                {
                    queryPos.add(mobile);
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

    private static final String _FINDER_COLUMN_MOBILE_MOBILE_2 = "subscriberDetail.mobile = ? AND ";
    private static final String _FINDER_COLUMN_MOBILE_MOBILE_3 = "(subscriberDetail.mobile IS NULL OR subscriberDetail.mobile = '') AND ";
    private static final String _FINDER_COLUMN_MOBILE_COMPANYID_2 = "subscriberDetail.companyId = ?";
    private FinderPath _finderPathFetchByEmail;
    private FinderPath _finderPathCountByEmail;


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByEmail(String email, long companyId) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByEmail(email, companyId);
        if (subscriberDetail == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("email=");
            sb.append(email);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberDetailException(sb.toString());
        }
        return subscriberDetail;
    }


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByEmail(String email, long companyId)
    {
        return fetchByEmail(email, companyId, true);
    }


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByEmail(String email, long companyId, boolean useFinderCache)
    {
        email = Objects.toString(email, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{email, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByEmail, finderArgs);
        }
        if (result instanceof SubscriberDetail)
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) result;
            if (!Objects.equals(email, subscriberDetail.getEmail()) || (companyId != subscriberDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
            boolean bindEmail = false;
            if (email.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EMAIL_EMAIL_3);
            }
            else
            {
                bindEmail = true;
                sb.append(_FINDER_COLUMN_EMAIL_EMAIL_2);
            }
            sb.append(_FINDER_COLUMN_EMAIL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEmail)
                {
                    queryPos.add(email);
                }
                queryPos.add(companyId);
                List<SubscriberDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByEmail, finderArgs, list);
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
                                finderArgs = new Object[]{email, companyId};
                            }
                            _log.warn("SubscriberDetailPersistenceImpl.fetchByEmail(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberDetail subscriberDetail = list.get(0);
                    result = subscriberDetail;
                    cacheResult(subscriberDetail);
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
            return (SubscriberDetail) result;
        }
    }


    /**
     * Removes the subscriber detail where email = &#63; and companyId = &#63; from the
     * database.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    @Override
    public SubscriberDetail removeByEmail(String email, long companyId) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = findByEmail(email, companyId);
        return remove(subscriberDetail);
    }


    /**
     * Returns the number of subscriber details where email = &#63; and companyId = &#63;.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    @Override
    public int countByEmail(String email, long companyId)
    {
        email = Objects.toString(email, "");
        FinderPath finderPath = _finderPathCountByEmail;
        Object[] finderArgs = new Object[]{email, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERDETAIL_WHERE);
            boolean bindEmail = false;
            if (email.isEmpty())
            {
                sb.append(_FINDER_COLUMN_EMAIL_EMAIL_3);
            }
            else
            {
                bindEmail = true;
                sb.append(_FINDER_COLUMN_EMAIL_EMAIL_2);
            }
            sb.append(_FINDER_COLUMN_EMAIL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEmail)
                {
                    queryPos.add(email);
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

    private static final String _FINDER_COLUMN_EMAIL_EMAIL_2 = "subscriberDetail.email = ? AND ";
    private static final String _FINDER_COLUMN_EMAIL_EMAIL_3 = "(subscriberDetail.email IS NULL OR subscriberDetail.email = '') AND ";
    private static final String _FINDER_COLUMN_EMAIL_COMPANYID_2 = "subscriberDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByAffiliateIndex;
    private FinderPath _finderPathWithoutPaginationFindByAffiliateIndex;
    private FinderPath _finderPathCountByAffiliateIndex;


    /**
     * Returns all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber details where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAffiliateIndex;
                finderArgs = new Object[]{affiliateIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAffiliateIndex;
            finderArgs = new Object[]{affiliateIndex, companyId, start, end, orderByComparator};
        }
        List<SubscriberDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberDetail subscriberDetail : list)
                {
                    if ((affiliateIndex != subscriberDetail.getAffiliateIndex()) || (companyId != subscriberDetail.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(companyId);
                list = (List<SubscriberDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByAffiliateIndex_First(int affiliateIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByAffiliateIndex_First(int affiliateIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        List<SubscriberDetail> list = findByAffiliateIndex(affiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByAffiliateIndex_Last(int affiliateIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByAffiliateIndex_Last(int affiliateIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        int count = countByAffiliateIndex(affiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberDetail> list = findByAffiliateIndex(affiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail[] findByAffiliateIndex_PrevAndNext(long userIndex, int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = findByPrimaryKey(userIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetail[] array = new SubscriberDetailImpl[3];
            array[0] = getByAffiliateIndex_PrevAndNext(session, subscriberDetail, affiliateIndex, companyId, orderByComparator, true);
            array[1] = subscriberDetail;
            array[2] = getByAffiliateIndex_PrevAndNext(session, subscriberDetail, affiliateIndex, companyId, orderByComparator, false);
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


    protected SubscriberDetail getByAffiliateIndex_PrevAndNext(Session session, SubscriberDetail subscriberDetail, int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
        sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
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
            sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(affiliateIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberDetail> list = query.list();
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
     * Removes all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByAffiliateIndex(int affiliateIndex, long companyId)
    {
        for (SubscriberDetail subscriberDetail : findByAffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberDetail);
        }
    }


    /**
     * Returns the number of subscriber details where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    @Override
    public int countByAffiliateIndex(int affiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliateIndex;
        Object[] finderArgs = new Object[]{affiliateIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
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

    private static final String _FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2 = "subscriberDetail.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2 = "subscriberDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByChlidSubscribers;
    private FinderPath _finderPathWithoutPaginationFindByChlidSubscribers;
    private FinderPath _finderPathCountByChlidSubscribers;


    /**
     * Returns all the subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        return findByChlidSubscribers(mbrUserIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber details where mbrUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end)
    {
        return findByChlidSubscribers(mbrUserIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return findByChlidSubscribers(mbrUserIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByChlidSubscribers;
                finderArgs = new Object[]{mbrUserIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByChlidSubscribers;
            finderArgs = new Object[]{mbrUserIndex, companyId, start, end, orderByComparator};
        }
        List<SubscriberDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberDetail subscriberDetail : list)
                {
                    if ((mbrUserIndex != subscriberDetail.getMbrUserIndex()) || (companyId != subscriberDetail.getCompanyId()))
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
            sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_MBRUSERINDEX_2);
            sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(mbrUserIndex);
                queryPos.add(companyId);
                list = (List<SubscriberDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByChlidSubscribers_First(int mbrUserIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByChlidSubscribers_First(mbrUserIndex, companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("mbrUserIndex=");
        sb.append(mbrUserIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByChlidSubscribers_First(int mbrUserIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        List<SubscriberDetail> list = findByChlidSubscribers(mbrUserIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByChlidSubscribers_Last(int mbrUserIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByChlidSubscribers_Last(mbrUserIndex, companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("mbrUserIndex=");
        sb.append(mbrUserIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByChlidSubscribers_Last(int mbrUserIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        int count = countByChlidSubscribers(mbrUserIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberDetail> list = findByChlidSubscribers(mbrUserIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where mbrUserIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail[] findByChlidSubscribers_PrevAndNext(long userIndex, int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = findByPrimaryKey(userIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetail[] array = new SubscriberDetailImpl[3];
            array[0] = getByChlidSubscribers_PrevAndNext(session, subscriberDetail, mbrUserIndex, companyId, orderByComparator, true);
            array[1] = subscriberDetail;
            array[2] = getByChlidSubscribers_PrevAndNext(session, subscriberDetail, mbrUserIndex, companyId, orderByComparator, false);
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


    protected SubscriberDetail getByChlidSubscribers_PrevAndNext(Session session, SubscriberDetail subscriberDetail, int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
        sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_MBRUSERINDEX_2);
        sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_COMPANYID_2);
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
            sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(mbrUserIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberDetail> list = query.list();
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
     * Removes all the subscriber details where mbrUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     */
    @Override
    public void removeByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        for (SubscriberDetail subscriberDetail : findByChlidSubscribers(mbrUserIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberDetail);
        }
    }


    /**
     * Returns the number of subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    @Override
    public int countByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByChlidSubscribers;
        Object[] finderArgs = new Object[]{mbrUserIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_MBRUSERINDEX_2);
            sb.append(_FINDER_COLUMN_CHLIDSUBSCRIBERS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(mbrUserIndex);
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

    private static final String _FINDER_COLUMN_CHLIDSUBSCRIBERS_MBRUSERINDEX_2 = "subscriberDetail.mbrUserIndex = ? AND ";
    private static final String _FINDER_COLUMN_CHLIDSUBSCRIBERS_COMPANYID_2 = "subscriberDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    @Override
    public List<SubscriberDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberDetail> orderByComparator,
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
        List<SubscriberDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberDetail subscriberDetail : list)
                {
                    if (companyId != subscriberDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByCompanyId_First(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        List<SubscriberDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    @Override
    public SubscriberDetail findByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberDetail != null)
        {
            return subscriberDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailException(sb.toString());
    }


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    @Override
    public SubscriberDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail[] findByCompanyId_PrevAndNext(long userIndex, long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = findByPrimaryKey(userIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetail[] array = new SubscriberDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberDetail, companyId, orderByComparator, true);
            array[1] = subscriberDetail;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberDetail, companyId, orderByComparator, false);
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


    protected SubscriberDetail getByCompanyId_PrevAndNext(Session session, SubscriberDetail subscriberDetail, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERDETAIL_WHERE);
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
            sb.append(SubscriberDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberDetail> list = query.list();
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
     * Removes all the subscriber details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberDetail subscriberDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberDetail);
        }
    }


    /**
     * Returns the number of subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber details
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
            sb.append(_SQL_COUNT_SUBSCRIBERDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberDetail.companyId = ?";


    public SubscriberDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("firstName", "Firstname");
        dbColumnNames.put("middleName", "MiddleName");
        dbColumnNames.put("lastName", "LastName");
        dbColumnNames.put("company", "Company");
        dbColumnNames.put("address1", "Address1");
        dbColumnNames.put("address2", "Address2");
        dbColumnNames.put("city", "City");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("country", "Country");
        dbColumnNames.put("zip", "Zip");
        dbColumnNames.put("shippingaddress1", "ShippingAddress1");
        dbColumnNames.put("shippingaddress2", "ShippingAddress2");
        dbColumnNames.put("shippingcity", "ShippingCity");
        dbColumnNames.put("shippingstate", "ShippingState");
        dbColumnNames.put("shippingcountry", "ShippingCountry");
        dbColumnNames.put("shippingzip", "ShippingZip");
        dbColumnNames.put("phoneHome", "PhoneHome");
        dbColumnNames.put("phoneWork", "PhoneWork");
        dbColumnNames.put("phoneFax", "PhoneFax");
        dbColumnNames.put("email", "Email");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("newUser", "NewUser");
        dbColumnNames.put("taxType", "TaxType");
        dbColumnNames.put("creditCardType", "CreditCardType");
        dbColumnNames.put("encryptedCreditCardNumber", "CreditCardNumber");
        dbColumnNames.put("ccEncryptionMethod", "CCEncryptionMethod");
        dbColumnNames.put("creditExpiration", "CreditExpiration");
        dbColumnNames.put("creditHolderName", "CreditHolderName");
        dbColumnNames.put("creditHolderAddress", "CreditHolderAddress");
        dbColumnNames.put("creditHolderCity", "CreditHolderCity");
        dbColumnNames.put("creditHolderState", "CreditHolderState");
        dbColumnNames.put("creditHolderCountry", "CreditHolderCountry");
        dbColumnNames.put("creditHolderCityZip", "CreditHolderCityZip");
        dbColumnNames.put("customInfo1", "CustomInfo1");
        dbColumnNames.put("customInfo2", "CustomInfo2");
        dbColumnNames.put("customInfo3", "CustomInfo3");
        dbColumnNames.put("customInfo4", "CustomInfo4");
        dbColumnNames.put("customInfo5", "CustomInfo5");
        dbColumnNames.put("customInfo6", "CustomInfo6");
        dbColumnNames.put("customInfo7", "CustomInfo7");
        dbColumnNames.put("customInfo8", "CustomInfo8");
        dbColumnNames.put("customInfo9", "CustomInfo9");
        dbColumnNames.put("customInfo10", "CustomInfo10");
        dbColumnNames.put("customInfo11", "CustomInfo11");
        dbColumnNames.put("customInfo12", "CustomInfo12");
        dbColumnNames.put("customInfo13", "CustomInfo13");
        dbColumnNames.put("customInfo14", "CustomInfo14");
        dbColumnNames.put("customInfo15", "CustomInfo15");
        dbColumnNames.put("customInfo16", "CustomInfo16");
        dbColumnNames.put("customInfo17", "CustomInfo17");
        dbColumnNames.put("customInfo18", "CustomInfo18");
        dbColumnNames.put("customInfo19", "CustomInfo19");
        dbColumnNames.put("customInfo20", "CustomInfo20");
        dbColumnNames.put("customInfo21", "CustomInfo21");
        dbColumnNames.put("customInfo22", "CustomInfo22");
        dbColumnNames.put("customInfo23", "CustomInfo23");
        dbColumnNames.put("customInfo24", "CustomInfo24");
        dbColumnNames.put("customInfo25", "CustomInfo25");
        dbColumnNames.put("customInfo26", "CustomInfo26");
        dbColumnNames.put("customInfo27", "CustomInfo27");
        dbColumnNames.put("customInfo28", "CustomInfo28");
        dbColumnNames.put("customInfo29", "CustomInfo29");
        dbColumnNames.put("customInfo30", "CustomInfo30");
        dbColumnNames.put("comments", "Comments");
        dbColumnNames.put("onExpireAction", "OnExpireAction");
        dbColumnNames.put("newUserBill", "NewUserBill");
        dbColumnNames.put("mbrUserIndex", "MbrUserindex");
        dbColumnNames.put("isMbr", "IsMbr");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("paymentMethod", "PaymentMethod");
        dbColumnNames.put("bankName", "BankName");
        dbColumnNames.put("bankAddress", "BankAddress");
        dbColumnNames.put("bankAccountName", "BankAccountName");
        dbColumnNames.put("bankAccountNumber", "BankAccountNumber");
        dbColumnNames.put("transferCurrencyType", "TransferCurrencyType");
        dbColumnNames.put("newPlanIndex", "NewPlanIndex");
        dbColumnNames.put("language", "Language");
        dbColumnNames.put("preferredCurrency", "PreferredCurrency");
        dbColumnNames.put("userCategory", "UserCategory");
        dbColumnNames.put("userIdentificationNo", "UserIdentificationNo");
        dbColumnNames.put("mobile", "Mobile");
        dbColumnNames.put("securityQuestion", "SecurityQuestion");
        dbColumnNames.put("securityAnswer", "SecurityAnswer");
        dbColumnNames.put("faxHome", "FaxHome");
        dbColumnNames.put("salutation", "Salutation");
        dbColumnNames.put("dateOfBirth", "DateOfBirth");
        dbColumnNames.put("gender", "Gender");
        dbColumnNames.put("invoicePreference", "InvoicePreference");
        dbColumnNames.put("userSubCategory", "UserSubCategory");
        dbColumnNames.put("taxExemptionCode", "TaxExemptionCode");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberDetail.class);
        setModelImplClass(SubscriberDetailImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberDetailTable.INSTANCE);
    }


    /**
     * Caches the subscriber detail in the entity cache if it is enabled.
     *
     * @param subscriberDetail the subscriber detail
     */
    @Override
    public void cacheResult(SubscriberDetail subscriberDetail)
    {
        dummyEntityCache.putResult(SubscriberDetailImpl.class, subscriberDetail.getPrimaryKey(), subscriberDetail);
        dummyFinderCache.putResult(_finderPathFetchByMobile, new Object[]{subscriberDetail.getMobile(), subscriberDetail.getCompanyId()},
                subscriberDetail);
        dummyFinderCache.putResult(_finderPathFetchByEmail, new Object[]{subscriberDetail.getEmail(), subscriberDetail.getCompanyId()},
                subscriberDetail);
    }


    /**
     * Caches the subscriber details in the entity cache if it is enabled.
     *
     * @param subscriberDetails the subscriber details
     */
    @Override
    public void cacheResult(List<SubscriberDetail> subscriberDetails)
    {
        for (SubscriberDetail subscriberDetail : subscriberDetails)
        {
            if (dummyEntityCache.getResult(SubscriberDetailImpl.class, subscriberDetail.getPrimaryKey()) == null)
            {
                cacheResult(subscriberDetail);
            }
        }
    }


    /**
     * Clears the cache for all subscriber details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberDetailImpl.class);
        dummyFinderCache.clearCache(SubscriberDetailImpl.class);
    }


    /**
     * Clears the cache for the subscriber detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberDetail subscriberDetail)
    {
        dummyEntityCache.removeResult(SubscriberDetailImpl.class, subscriberDetail);
    }


    @Override
    public void clearCache(List<SubscriberDetail> subscriberDetails)
    {
        for (SubscriberDetail subscriberDetail : subscriberDetails)
        {
            dummyEntityCache.removeResult(SubscriberDetailImpl.class, subscriberDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberDetailImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberDetailModelImpl subscriberDetailModelImpl)
    {
        Object[] args = new Object[]{subscriberDetailModelImpl.getMobile(), subscriberDetailModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByMobile, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByMobile, args, subscriberDetailModelImpl);
        args = new Object[]{subscriberDetailModelImpl.getEmail(), subscriberDetailModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByEmail, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByEmail, args, subscriberDetailModelImpl);
    }


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    @Override
    public SubscriberDetail create(long userIndex)
    {
        SubscriberDetail subscriberDetail = new SubscriberDetailImpl();
        subscriberDetail.setNew(true);
        subscriberDetail.setPrimaryKey(userIndex);
        subscriberDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberDetail;
    }


    /**
     * Removes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail remove(long userIndex) throws NoSuchSubscriberDetailException
    {
        return remove((Serializable) userIndex);
    }


    /**
     * Removes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail remove(Serializable primaryKey) throws NoSuchSubscriberDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetail subscriberDetail = (SubscriberDetail) session.get(SubscriberDetailImpl.class, primaryKey);
            if (subscriberDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberDetail);
        }
        catch (NoSuchSubscriberDetailException noSuchEntityException)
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
    protected SubscriberDetail removeImpl(SubscriberDetail subscriberDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberDetail))
            {
                subscriberDetail = (SubscriberDetail) session.get(SubscriberDetailImpl.class, subscriberDetail.getPrimaryKeyObj());
            }
            if (subscriberDetail != null)
            {
                session.delete(subscriberDetail);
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
        if (subscriberDetail != null)
        {
            clearCache(subscriberDetail);
        }
        return subscriberDetail;
    }


    @Override
    public SubscriberDetail updateImpl(SubscriberDetail subscriberDetail)
    {
        boolean isNew = subscriberDetail.isNew();
        if (!(subscriberDetail instanceof SubscriberDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubscriberDetail implementation " + subscriberDetail.getClass());
        }
        SubscriberDetailModelImpl subscriberDetailModelImpl = (SubscriberDetailModelImpl) subscriberDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberDetail);
            }
            else
            {
                subscriberDetail = (SubscriberDetail) session.merge(subscriberDetail);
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
        dummyEntityCache.putResult(SubscriberDetailImpl.class, subscriberDetailModelImpl, false, true);
        cacheUniqueFindersCache(subscriberDetailModelImpl);
        if (isNew)
        {
            subscriberDetail.setNew(false);
        }
        subscriberDetail.resetOriginalValues();
        return subscriberDetail;
    }


    /**
     * Returns the subscriber detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberDetailException
    {
        SubscriberDetail subscriberDetail = fetchByPrimaryKey(primaryKey);
        if (subscriberDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberDetail;
    }


    /**
     * Returns the subscriber detail with the primary key or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    @Override
    public SubscriberDetail findByPrimaryKey(long userIndex) throws NoSuchSubscriberDetailException
    {
        return findByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns the subscriber detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail, or <code>null</code> if a subscriber detail with the
     *         primary key could not be found
     */
    @Override
    public SubscriberDetail fetchByPrimaryKey(long userIndex)
    {
        return fetchByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns all the subscriber details.
     *
     * @return the subscriber details
     */
    @Override
    public List<SubscriberDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of subscriber details
     */
    @Override
    public List<SubscriberDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber details
     */
    @Override
    public List<SubscriberDetail> findAll(int start, int end, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber details
     */
    @Override
    public List<SubscriberDetail> findAll(int start, int end, OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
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
        List<SubscriberDetail> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetail>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERDETAIL;
                sql = sql.concat(SubscriberDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberDetail subscriberDetail : findAll())
        {
            remove(subscriberDetail);
        }
    }


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERDETAIL);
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
        return "UserIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubscriberDetailModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByMobile = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByMobile",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"Mobile", "companyId"}, true);
        _finderPathCountByMobile = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByMobile",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"Mobile", "companyId"}, false);
        _finderPathFetchByEmail = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByEmail", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"Email", "companyId"}, true);
        _finderPathCountByEmail = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEmail",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"Email", "companyId"}, false);
        _finderPathWithPaginationFindByAffiliateIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliateIndex", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"AffiliateIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAffiliateIndex",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"AffiliateIndex", "companyId"}, true);
        _finderPathCountByAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliateIndex",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"AffiliateIndex", "companyId"}, false);
        _finderPathWithPaginationFindByChlidSubscribers = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByChlidSubscribers", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"MbrUserindex", "companyId"}, true);
        _finderPathWithoutPaginationFindByChlidSubscribers = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByChlidSubscribers",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"MbrUserindex", "companyId"}, true);
        _finderPathCountByChlidSubscribers = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByChlidSubscribers",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"MbrUserindex", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberDetailImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SUBSCRIBERDETAIL = "SELECT subscriberDetail FROM SubscriberDetail subscriberDetail";
    private static final String _SQL_SELECT_SUBSCRIBERDETAIL_WHERE = "SELECT subscriberDetail FROM SubscriberDetail subscriberDetail WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERDETAIL = "SELECT COUNT(subscriberDetail) FROM SubscriberDetail subscriberDetail";
    private static final String _SQL_COUNT_SUBSCRIBERDETAIL_WHERE = "SELECT COUNT(subscriberDetail) FROM SubscriberDetail subscriberDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"userIndex", "firstName", "middleName", "lastName", "company",
            "address1", "address2", "city", "state", "country", "zip", "shippingaddress1", "shippingaddress2", "shippingcity", "shippingstate",
            "shippingcountry", "shippingzip", "phoneHome", "phoneWork", "phoneFax", "email", "createDate", "lastModify", "newUser", "taxType",
            "creditCardType", "encryptedCreditCardNumber", "ccEncryptionMethod", "creditExpiration", "creditHolderName", "creditHolderAddress",
            "creditHolderCity", "creditHolderState", "creditHolderCountry", "creditHolderCityZip", "customInfo1", "customInfo2", "customInfo3",
            "customInfo4", "customInfo5", "customInfo6", "customInfo7", "customInfo8", "customInfo9", "customInfo10", "customInfo11", "customInfo12",
            "customInfo13", "customInfo14", "customInfo15", "customInfo16", "customInfo17", "customInfo18", "customInfo19", "customInfo20",
            "customInfo21", "customInfo22", "customInfo23", "customInfo24", "customInfo25", "customInfo26", "customInfo27", "customInfo28",
            "customInfo29", "customInfo30", "comments", "onExpireAction", "newUserBill", "mbrUserIndex", "isMbr", "affiliateIndex", "paymentMethod",
            "bankName", "bankAddress", "bankAccountName", "bankAccountNumber", "transferCurrencyType", "newPlanIndex", "language",
            "preferredCurrency", "userCategory", "userIdentificationNo", "mobile", "securityQuestion", "securityAnswer", "faxHome", "salutation",
            "dateOfBirth", "gender", "invoicePreference", "userSubCategory", "taxExemptionCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberDetailModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberDetailModelImpl subscriberDetailModelImpl = (SubscriberDetailModelImpl) baseModel;
            Object[] values = _getValue(subscriberDetailModelImpl, columnNames, original);
            if (!checkColumn || !Arrays.equals(values, _getValue(subscriberDetailModelImpl, columnNames, !original)))
            {
                return values;
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberDetailModelImpl subscriberDetailModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}