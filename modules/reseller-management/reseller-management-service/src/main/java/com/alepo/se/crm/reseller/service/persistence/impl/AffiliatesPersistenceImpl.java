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

import com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.model.AffiliatesTable;
import com.alepo.se.crm.reseller.model.impl.AffiliatesImpl;
import com.alepo.se.crm.reseller.model.impl.AffiliatesModelImpl;
import com.alepo.se.crm.reseller.service.persistence.AffiliatesPersistence;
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
 * The persistence implementation for the affiliates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AffiliatesPersistence.class, BasePersistence.class})
public class AffiliatesPersistenceImpl extends BasePersistenceImpl<Affiliates> implements AffiliatesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AffiliatesUtil</code> to access the affiliates persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AffiliatesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByAffiliateName;
    private FinderPath _finderPathCountByAffiliateName;


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or throws
     * a <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByAffiliateName(String affiliateName, long companyId) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByAffiliateName(affiliateName, companyId);
        if (affiliates == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("affiliateName=");
            sb.append(affiliateName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchAffiliatesException(sb.toString());
        }
        return affiliates;
    }


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByAffiliateName(String affiliateName, long companyId)
    {
        return fetchByAffiliateName(affiliateName, companyId, true);
    }


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByAffiliateName(String affiliateName, long companyId, boolean useFinderCache)
    {
        affiliateName = Objects.toString(affiliateName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{affiliateName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByAffiliateName, finderArgs);
        }
        if (result instanceof Affiliates)
        {
            Affiliates affiliates = (Affiliates) result;
            if (!Objects.equals(affiliateName, affiliates.getAffiliateName()) || (companyId != affiliates.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_AFFILIATES_WHERE);
            boolean bindAffiliateName = false;
            if (affiliateName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_3);
            }
            else
            {
                bindAffiliateName = true;
                sb.append(_FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_2);
            }
            sb.append(_FINDER_COLUMN_AFFILIATENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindAffiliateName)
                {
                    queryPos.add(affiliateName);
                }
                queryPos.add(companyId);
                List<Affiliates> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByAffiliateName, finderArgs, list);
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
                                finderArgs = new Object[]{affiliateName, companyId};
                            }
                            _log.warn("AffiliatesPersistenceImpl.fetchByAffiliateName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Affiliates affiliates = list.get(0);
                    result = affiliates;
                    cacheResult(affiliates);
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
            return (Affiliates) result;
        }
    }


    /**
     * Removes the affiliates where affiliateName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    @Override
    public Affiliates removeByAffiliateName(String affiliateName, long companyId) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = findByAffiliateName(affiliateName, companyId);
        return remove(affiliates);
    }


    /**
     * Returns the number of affiliateses where affiliateName = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    @Override
    public int countByAffiliateName(String affiliateName, long companyId)
    {
        affiliateName = Objects.toString(affiliateName, "");
        FinderPath finderPath = _finderPathCountByAffiliateName;
        Object[] finderArgs = new Object[]{affiliateName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATES_WHERE);
            boolean bindAffiliateName = false;
            if (affiliateName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_3);
            }
            else
            {
                bindAffiliateName = true;
                sb.append(_FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_2);
            }
            sb.append(_FINDER_COLUMN_AFFILIATENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindAffiliateName)
                {
                    queryPos.add(affiliateName);
                }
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

    private static final String _FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_2 = "affiliates.affiliateName = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATENAME_AFFILIATENAME_3 = "(affiliates.affiliateName IS NULL OR affiliates.affiliateName = '') AND ";
    private static final String _FINDER_COLUMN_AFFILIATENAME_COMPANYID_2 = "affiliates.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByAccountStatus;
    private FinderPath _finderPathWithoutPaginationFindByAccountStatus;
    private FinderPath _finderPathCountByAccountStatus;


    /**
     * Returns all the affiliateses where accountStatus = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatus(int accountStatus, long companyId)
    {
        return findByAccountStatus(accountStatus, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end)
    {
        return findByAccountStatus(accountStatus, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return findByAccountStatus(accountStatus, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAccountStatus;
                finderArgs = new Object[]{accountStatus, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAccountStatus;
            finderArgs = new Object[]{accountStatus, companyId, start, end, orderByComparator};
        }
        List<Affiliates> list = null;
        if (useFinderCache)
        {
            list = (List<Affiliates>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Affiliates affiliates : list)
                {
                    if ((accountStatus != affiliates.getAccountStatus()) || (companyId != affiliates.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATES_WHERE);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_ACCOUNTSTATUS_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(accountStatus);
                queryPos.add(companyId);
                list = (List<Affiliates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByAccountStatus_First(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByAccountStatus_First(accountStatus, companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("accountStatus=");
        sb.append(accountStatus);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    @Override
    public Affiliates fetchByAccountStatus_First(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        List<Affiliates> list = findByAccountStatus(accountStatus, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByAccountStatus_Last(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByAccountStatus_Last(accountStatus, companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("accountStatus=");
        sb.append(accountStatus);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByAccountStatus_Last(int accountStatus, long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        int count = countByAccountStatus(accountStatus, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Affiliates> list = findByAccountStatus(accountStatus, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates[] findByAccountStatus_PrevAndNext(long affiliateIndex, int accountStatus, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            Affiliates[] array = new AffiliatesImpl[3];
            array[0] = getByAccountStatus_PrevAndNext(session, affiliates, accountStatus, companyId, orderByComparator, true);
            array[1] = affiliates;
            array[2] = getByAccountStatus_PrevAndNext(session, affiliates, accountStatus, companyId, orderByComparator, false);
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


    protected Affiliates getByAccountStatus_PrevAndNext(Session session, Affiliates affiliates, int accountStatus, long companyId,
            OrderByComparator<Affiliates> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATES_WHERE);
        sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_ACCOUNTSTATUS_2);
        sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_COMPANYID_2);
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
            sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(accountStatus);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliates))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Affiliates> list = query.list();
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
     * Removes all the affiliateses where accountStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     */
    @Override
    public void removeByAccountStatus(int accountStatus, long companyId)
    {
        for (Affiliates affiliates : findByAccountStatus(accountStatus, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliates);
        }
    }


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and companyId =
     * &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    @Override
    public int countByAccountStatus(int accountStatus, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAccountStatus;
        Object[] finderArgs = new Object[]{accountStatus, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATES_WHERE);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_ACCOUNTSTATUS_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(accountStatus);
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

    private static final String _FINDER_COLUMN_ACCOUNTSTATUS_ACCOUNTSTATUS_2 = "affiliates.accountStatus = ? AND ";
    private static final String _FINDER_COLUMN_ACCOUNTSTATUS_COMPANYID_2 = "affiliates.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByAccountStatusAndPartnerType;
    private FinderPath _finderPathWithoutPaginationFindByAccountStatusAndPartnerType;
    private FinderPath _finderPathCountByAccountStatusAndPartnerType;


    /**
     * Returns all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        return findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and partnerType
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end)
    {
        return findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator)
    {
        return findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAccountStatusAndPartnerType;
                finderArgs = new Object[]{accountStatus, partnerType, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAccountStatusAndPartnerType;
            finderArgs = new Object[]{accountStatus, partnerType, companyId, start, end, orderByComparator};
        }
        List<Affiliates> list = null;
        if (useFinderCache)
        {
            list = (List<Affiliates>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Affiliates affiliates : list)
                {
                    if ((accountStatus != affiliates.getAccountStatus()) || (partnerType != affiliates.getPartnerType())
                            || (companyId != affiliates.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATES_WHERE);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_ACCOUNTSTATUS_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_PARTNERTYPE_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(accountStatus);
                queryPos.add(partnerType);
                queryPos.add(companyId);
                list = (List<Affiliates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByAccountStatusAndPartnerType_First(accountStatus, partnerType, companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("accountStatus=");
        sb.append(accountStatus);
        sb.append(", partnerType=");
        sb.append(partnerType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    @Override
    public Affiliates fetchByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator)
    {
        List<Affiliates> list = findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByAccountStatusAndPartnerType_Last(accountStatus, partnerType, companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("accountStatus=");
        sb.append(accountStatus);
        sb.append(", partnerType=");
        sb.append(partnerType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator)
    {
        int count = countByAccountStatusAndPartnerType(accountStatus, partnerType, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Affiliates> list = findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and partnerType = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates[] findByAccountStatusAndPartnerType_PrevAndNext(long affiliateIndex, int accountStatus, int partnerType, long companyId,
            OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            Affiliates[] array = new AffiliatesImpl[3];
            array[0] = getByAccountStatusAndPartnerType_PrevAndNext(session, affiliates, accountStatus, partnerType, companyId, orderByComparator,
                    true);
            array[1] = affiliates;
            array[2] = getByAccountStatusAndPartnerType_PrevAndNext(session, affiliates, accountStatus, partnerType, companyId, orderByComparator,
                    false);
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


    protected Affiliates getByAccountStatusAndPartnerType_PrevAndNext(Session session, Affiliates affiliates, int accountStatus, int partnerType,
            long companyId, OrderByComparator<Affiliates> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATES_WHERE);
        sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_ACCOUNTSTATUS_2);
        sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_PARTNERTYPE_2);
        sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_COMPANYID_2);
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
            sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(accountStatus);
        queryPos.add(partnerType);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliates))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Affiliates> list = query.list();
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
     * Removes all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63; from the database.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     */
    @Override
    public void removeByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        for (Affiliates affiliates : findByAccountStatusAndPartnerType(accountStatus, partnerType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(affiliates);
        }
    }


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and partnerType =
     * &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    @Override
    public int countByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAccountStatusAndPartnerType;
        Object[] finderArgs = new Object[]{accountStatus, partnerType, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_AFFILIATES_WHERE);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_ACCOUNTSTATUS_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_PARTNERTYPE_2);
            sb.append(_FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(accountStatus);
                queryPos.add(partnerType);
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

    private static final String _FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_ACCOUNTSTATUS_2 = "affiliates.accountStatus = ? AND ";
    private static final String _FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_PARTNERTYPE_2 = "affiliates.partnerType = ? AND ";
    private static final String _FINDER_COLUMN_ACCOUNTSTATUSANDPARTNERTYPE_COMPANYID_2 = "affiliates.companyId = ?";
    private FinderPath _finderPathFetchByMobileNumber;
    private FinderPath _finderPathCountByMobileNumber;


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByMobileNumber(String phone, long companyId) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByMobileNumber(phone, companyId);
        if (affiliates == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("phone=");
            sb.append(phone);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchAffiliatesException(sb.toString());
        }
        return affiliates;
    }


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByMobileNumber(String phone, long companyId)
    {
        return fetchByMobileNumber(phone, companyId, true);
    }


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByMobileNumber(String phone, long companyId, boolean useFinderCache)
    {
        phone = Objects.toString(phone, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{phone, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByMobileNumber, finderArgs);
        }
        if (result instanceof Affiliates)
        {
            Affiliates affiliates = (Affiliates) result;
            if (!Objects.equals(phone, affiliates.getPhone()) || (companyId != affiliates.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_AFFILIATES_WHERE);
            boolean bindPhone = false;
            if (phone.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MOBILENUMBER_PHONE_3);
            }
            else
            {
                bindPhone = true;
                sb.append(_FINDER_COLUMN_MOBILENUMBER_PHONE_2);
            }
            sb.append(_FINDER_COLUMN_MOBILENUMBER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPhone)
                {
                    queryPos.add(phone);
                }
                queryPos.add(companyId);
                List<Affiliates> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByMobileNumber, finderArgs, list);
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
                                finderArgs = new Object[]{phone, companyId};
                            }
                            _log.warn("AffiliatesPersistenceImpl.fetchByMobileNumber(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Affiliates affiliates = list.get(0);
                    result = affiliates;
                    cacheResult(affiliates);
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
            return (Affiliates) result;
        }
    }


    /**
     * Removes the affiliates where phone = &#63; and companyId = &#63; from the database.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    @Override
    public Affiliates removeByMobileNumber(String phone, long companyId) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = findByMobileNumber(phone, companyId);
        return remove(affiliates);
    }


    /**
     * Returns the number of affiliateses where phone = &#63; and companyId = &#63;.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    @Override
    public int countByMobileNumber(String phone, long companyId)
    {
        phone = Objects.toString(phone, "");
        FinderPath finderPath = _finderPathCountByMobileNumber;
        Object[] finderArgs = new Object[]{phone, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATES_WHERE);
            boolean bindPhone = false;
            if (phone.isEmpty())
            {
                sb.append(_FINDER_COLUMN_MOBILENUMBER_PHONE_3);
            }
            else
            {
                bindPhone = true;
                sb.append(_FINDER_COLUMN_MOBILENUMBER_PHONE_2);
            }
            sb.append(_FINDER_COLUMN_MOBILENUMBER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindPhone)
                {
                    queryPos.add(phone);
                }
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

    private static final String _FINDER_COLUMN_MOBILENUMBER_PHONE_2 = "affiliates.phone = ? AND ";
    private static final String _FINDER_COLUMN_MOBILENUMBER_PHONE_3 = "(affiliates.phone IS NULL OR affiliates.phone = '') AND ";
    private static final String _FINDER_COLUMN_MOBILENUMBER_COMPANYID_2 = "affiliates.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    @Override
    public List<Affiliates> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByCompanyId(long companyId, int start, int end, OrderByComparator<Affiliates> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    @Override
    public List<Affiliates> findByCompanyId(long companyId, int start, int end, OrderByComparator<Affiliates> orderByComparator,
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
        List<Affiliates> list = null;
        if (useFinderCache)
        {
            list = (List<Affiliates>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Affiliates affiliates : list)
                {
                    if (companyId != affiliates.getCompanyId())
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
            sb.append(_SQL_SELECT_AFFILIATES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Affiliates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByCompanyId_First(long companyId, OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByCompanyId_First(companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    @Override
    public Affiliates fetchByCompanyId_First(long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        List<Affiliates> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    @Override
    public Affiliates findByCompanyId_Last(long companyId, OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByCompanyId_Last(companyId, orderByComparator);
        if (affiliates != null)
        {
            return affiliates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliatesException(sb.toString());
    }


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    @Override
    public Affiliates fetchByCompanyId_Last(long companyId, OrderByComparator<Affiliates> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Affiliates> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId, OrderByComparator<Affiliates> orderByComparator)
            throws NoSuchAffiliatesException
    {
        Affiliates affiliates = findByPrimaryKey(affiliateIndex);
        Session session = null;
        try
        {
            session = openSession();
            Affiliates[] array = new AffiliatesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, affiliates, companyId, orderByComparator, true);
            array[1] = affiliates;
            array[2] = getByCompanyId_PrevAndNext(session, affiliates, companyId, orderByComparator, false);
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


    protected Affiliates getByCompanyId_PrevAndNext(Session session, Affiliates affiliates, long companyId,
            OrderByComparator<Affiliates> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATES_WHERE);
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
            sb.append(AffiliatesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliates))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Affiliates> list = query.list();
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
     * Removes all the affiliateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Affiliates affiliates : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliates);
        }
    }


    /**
     * Returns the number of affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliateses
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
            sb.append(_SQL_COUNT_AFFILIATES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "affiliates.companyId = ?";


    public AffiliatesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("partnerType", "PartnerType");
        dbColumnNames.put("partnerSubType", "PartnerSubType");
        dbColumnNames.put("zip", "Zip");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("country", "Country");
        dbColumnNames.put("email", "Email");
        dbColumnNames.put("serviceIdentifier", "ServiceIdentifier");
        dbColumnNames.put("airtimeReversalPolicyIndex", "airtimereversalpolicyindex");
        dbColumnNames.put("userPaymentBalance", "UserPaymentBalance");
        dbColumnNames.put("creditLimit", "CreditLimit");
        dbColumnNames.put("creationDate", "CreationDate");
        dbColumnNames.put("lastUpdateDate", "LastUpdateDate");
        dbColumnNames.put("assignTicketOnEscalationTo", "AssignTicketOnEscalationTo");
        setDBColumnNames(dbColumnNames);
        setModelClass(Affiliates.class);
        setModelImplClass(AffiliatesImpl.class);
        setModelPKClass(long.class);
        setTable(AffiliatesTable.INSTANCE);
    }


    /**
     * Caches the affiliates in the entity cache if it is enabled.
     *
     * @param affiliates the affiliates
     */
    @Override
    public void cacheResult(Affiliates affiliates)
    {
        entityCache.putResult(AffiliatesImpl.class, affiliates.getPrimaryKey(), affiliates);
        finderCache.putResult(_finderPathFetchByAffiliateName, new Object[]{affiliates.getAffiliateName(), affiliates.getCompanyId()}, affiliates);
        finderCache.putResult(_finderPathFetchByMobileNumber, new Object[]{affiliates.getPhone(), affiliates.getCompanyId()}, affiliates);
    }


    /**
     * Caches the affiliateses in the entity cache if it is enabled.
     *
     * @param affiliateses the affiliateses
     */
    @Override
    public void cacheResult(List<Affiliates> affiliateses)
    {
        for (Affiliates affiliates : affiliateses)
        {
            if (entityCache.getResult(AffiliatesImpl.class, affiliates.getPrimaryKey()) == null)
            {
                cacheResult(affiliates);
            }
        }
    }


    /**
     * Clears the cache for all affiliateses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AffiliatesImpl.class);
        finderCache.clearCache(AffiliatesImpl.class);
    }


    /**
     * Clears the cache for the affiliates.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Affiliates affiliates)
    {
        entityCache.removeResult(AffiliatesImpl.class, affiliates);
    }


    @Override
    public void clearCache(List<Affiliates> affiliateses)
    {
        for (Affiliates affiliates : affiliateses)
        {
            entityCache.removeResult(AffiliatesImpl.class, affiliates);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AffiliatesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AffiliatesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(AffiliatesModelImpl affiliatesModelImpl)
    {
        Object[] args = new Object[]{affiliatesModelImpl.getAffiliateName(), affiliatesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByAffiliateName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByAffiliateName, args, affiliatesModelImpl);
        args = new Object[]{affiliatesModelImpl.getPhone(), affiliatesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByMobileNumber, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByMobileNumber, args, affiliatesModelImpl);
    }


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    @Override
    public Affiliates create(long affiliateIndex)
    {
        Affiliates affiliates = new AffiliatesImpl();
        affiliates.setNew(true);
        affiliates.setPrimaryKey(affiliateIndex);
        affiliates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliates;
    }


    /**
     * Removes the affiliates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates that was removed
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates remove(long affiliateIndex) throws NoSuchAffiliatesException
    {
        return remove((Serializable) affiliateIndex);
    }


    /**
     * Removes the affiliates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the affiliates
     * @return the affiliates that was removed
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates remove(Serializable primaryKey) throws NoSuchAffiliatesException
    {
        Session session = null;
        try
        {
            session = openSession();
            Affiliates affiliates = (Affiliates) session.get(AffiliatesImpl.class, primaryKey);
            if (affiliates == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAffiliatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(affiliates);
        }
        catch (NoSuchAffiliatesException noSuchEntityException)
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
    protected Affiliates removeImpl(Affiliates affiliates)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(affiliates))
            {
                affiliates = (Affiliates) session.get(AffiliatesImpl.class, affiliates.getPrimaryKeyObj());
            }
            if (affiliates != null)
            {
                session.delete(affiliates);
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
        if (affiliates != null)
        {
            clearCache(affiliates);
        }
        return affiliates;
    }


    @Override
    public Affiliates updateImpl(Affiliates affiliates)
    {
        boolean isNew = affiliates.isNew();
        if (!(affiliates instanceof AffiliatesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(affiliates.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(affiliates);
                throw new IllegalArgumentException("Implement ModelWrapper in affiliates proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Affiliates implementation " + affiliates.getClass());
        }
        AffiliatesModelImpl affiliatesModelImpl = (AffiliatesModelImpl) affiliates;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(affiliates);
            }
            else
            {
                affiliates = (Affiliates) session.merge(affiliates);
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
        entityCache.putResult(AffiliatesImpl.class, affiliatesModelImpl, false, true);
        cacheUniqueFindersCache(affiliatesModelImpl);
        if (isNew)
        {
            affiliates.setNew(false);
        }
        affiliates.resetOriginalValues();
        return affiliates;
    }


    /**
     * Returns the affiliates with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the affiliates
     * @return the affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates findByPrimaryKey(Serializable primaryKey) throws NoSuchAffiliatesException
    {
        Affiliates affiliates = fetchByPrimaryKey(primaryKey);
        if (affiliates == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAffiliatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return affiliates;
    }


    /**
     * Returns the affiliates with the primary key or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    @Override
    public Affiliates findByPrimaryKey(long affiliateIndex) throws NoSuchAffiliatesException
    {
        return findByPrimaryKey((Serializable) affiliateIndex);
    }


    /**
     * Returns the affiliates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates, or <code>null</code> if a affiliates with the primary key
     *         could not be found
     */
    @Override
    public Affiliates fetchByPrimaryKey(long affiliateIndex)
    {
        return fetchByPrimaryKey((Serializable) affiliateIndex);
    }


    /**
     * Returns all the affiliateses.
     *
     * @return the affiliateses
     */
    @Override
    public List<Affiliates> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of affiliateses
     */
    @Override
    public List<Affiliates> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliateses
     */
    @Override
    public List<Affiliates> findAll(int start, int end, OrderByComparator<Affiliates> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliateses
     */
    @Override
    public List<Affiliates> findAll(int start, int end, OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache)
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
        List<Affiliates> list = null;
        if (useFinderCache)
        {
            list = (List<Affiliates>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AFFILIATES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AFFILIATES;
                sql = sql.concat(AffiliatesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Affiliates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the affiliateses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Affiliates affiliates : findAll())
        {
            remove(affiliates);
        }
    }


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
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
                Query query = session.createQuery(_SQL_COUNT_AFFILIATES);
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
        return "affiliateIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AFFILIATES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AffiliatesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the affiliates persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new AffiliatesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByAffiliateName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByAffiliateName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"affiliateName", "companyId"}, true);
        _finderPathCountByAffiliateName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliateName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"affiliateName", "companyId"}, false);
        _finderPathWithPaginationFindByAccountStatus = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAccountStatus", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"accountStatus", "companyId"}, true);
        _finderPathWithoutPaginationFindByAccountStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAccountStatus",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"accountStatus", "companyId"}, true);
        _finderPathCountByAccountStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAccountStatus",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"accountStatus", "companyId"}, false);
        _finderPathWithPaginationFindByAccountStatusAndPartnerType = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByAccountStatusAndPartnerType", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"accountStatus", "PartnerType", "companyId"}, true);
        _finderPathWithoutPaginationFindByAccountStatusAndPartnerType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByAccountStatusAndPartnerType", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"accountStatus", "PartnerType", "companyId"}, true);
        _finderPathCountByAccountStatusAndPartnerType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByAccountStatusAndPartnerType", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"accountStatus", "PartnerType", "companyId"}, false);
        _finderPathFetchByMobileNumber = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByMobileNumber",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"phone", "companyId"}, true);
        _finderPathCountByMobileNumber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByMobileNumber",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"phone", "companyId"}, false);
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
        entityCache.removeCache(AffiliatesImpl.class.getName());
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
    private static final String _SQL_SELECT_AFFILIATES = "SELECT affiliates FROM Affiliates affiliates";
    private static final String _SQL_SELECT_AFFILIATES_WHERE = "SELECT affiliates FROM Affiliates affiliates WHERE ";
    private static final String _SQL_COUNT_AFFILIATES = "SELECT COUNT(affiliates) FROM Affiliates affiliates";
    private static final String _SQL_COUNT_AFFILIATES_WHERE = "SELECT COUNT(affiliates) FROM Affiliates affiliates WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "affiliates.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Affiliates exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Affiliates exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AffiliatesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"partnerType", "partnerSubType", "zip", "state", "country", "email", "serviceIdentifier", "airtimeReversalPolicyIndex",
                    "userPaymentBalance", "creditLimit", "creationDate", "lastUpdateDate", "assignTicketOnEscalationTo"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AffiliatesModelArgumentsResolver implements ArgumentsResolver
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
            AffiliatesModelImpl affiliatesModelImpl = (AffiliatesModelImpl) baseModel;
            long columnBitmask = affiliatesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(affiliatesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= affiliatesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(affiliatesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AffiliatesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AffiliatesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AffiliatesModelImpl affiliatesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = affiliatesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = affiliatesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}