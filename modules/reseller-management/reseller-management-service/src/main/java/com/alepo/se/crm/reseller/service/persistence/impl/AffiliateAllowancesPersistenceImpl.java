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

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;
import com.alepo.se.crm.reseller.model.AffiliateAllowancesTable;
import com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesImpl;
import com.alepo.se.crm.reseller.model.impl.AffiliateAllowancesModelImpl;
import com.alepo.se.crm.reseller.service.persistence.AffiliateAllowancesPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the affiliate allowances service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AffiliateAllowancesPersistence.class, BasePersistence.class})
public class AffiliateAllowancesPersistenceImpl extends BasePersistenceImpl<AffiliateAllowances> implements AffiliateAllowancesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AffiliateAllowancesUtil</code> to access the affiliate allowances
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AffiliateAllowancesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByAffiliateIndexAndBankTypeIndex;
    private FinderPath _finderPathCountByAffiliateIndexAndBankTypeIndex;


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    @Override
    public AffiliateAllowances findByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
        if (affiliateAllowances == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("affiliateIndex=");
            sb.append(affiliateIndex);
            sb.append(", bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchAffiliateAllowancesException(sb.toString());
        }
        return affiliateAllowances;
    }


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
    {
        return fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId, true);
    }


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{affiliateIndex, bankTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByAffiliateIndexAndBankTypeIndex, finderArgs);
        }
        if (result instanceof AffiliateAllowances)
        {
            AffiliateAllowances affiliateAllowances = (AffiliateAllowances) result;
            if (!Objects.equals(affiliateIndex, affiliateAllowances.getAffiliateIndex())
                    || !Objects.equals(bankTypeIndex, affiliateAllowances.getBankTypeIndex()) || (companyId != affiliateAllowances.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_AFFILIATEALLOWANCES_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex.longValue());
                queryPos.add(bankTypeIndex.longValue());
                queryPos.add(companyId);
                List<AffiliateAllowances> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexAndBankTypeIndex, finderArgs, list);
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
                                finderArgs = new Object[]{affiliateIndex, bankTypeIndex, companyId};
                            }
                            _log.warn(
                                    "AffiliateAllowancesPersistenceImpl.fetchByAffiliateIndexAndBankTypeIndex(Long, Long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    AffiliateAllowances affiliateAllowances = list.get(0);
                    result = affiliateAllowances;
                    cacheResult(affiliateAllowances);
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
            return (AffiliateAllowances) result;
        }
    }


    /**
     * Removes the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the affiliate allowances that was removed
     */
    @Override
    public AffiliateAllowances removeByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = findByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
        return remove(affiliateAllowances);
    }


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    @Override
    public int countByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliateIndexAndBankTypeIndex;
        Object[] finderArgs = new Object[]{affiliateIndex, bankTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_AFFILIATEALLOWANCES_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex.longValue());
                queryPos.add(bankTypeIndex.longValue());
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

    private static final String _FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_AFFILIATEINDEX_2 = "affiliateAllowances.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_BANKTYPEINDEX_2 = "affiliateAllowances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEXANDBANKTYPEINDEX_COMPANYID_2 = "affiliateAllowances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByAffiliateIndex;
    private FinderPath _finderPathWithoutPaginationFindByAffiliateIndex;
    private FinderPath _finderPathCountByAffiliateIndex;


    /**
     * Returns all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate allowanceses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache)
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
        List<AffiliateAllowances> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateAllowances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateAllowances affiliateAllowances : list)
                {
                    if (!Objects.equals(affiliateIndex, affiliateAllowances.getAffiliateIndex()) || (companyId != affiliateAllowances.getCompanyId()))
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
            sb.append(_SQL_SELECT_AFFILIATEALLOWANCES_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateAllowancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex.longValue());
                queryPos.add(companyId);
                list = (List<AffiliateAllowances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    @Override
    public AffiliateAllowances findByAffiliateIndex_First(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
        if (affiliateAllowances != null)
        {
            return affiliateAllowances;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateAllowancesException(sb.toString());
    }


    /**
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByAffiliateIndex_First(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        List<AffiliateAllowances> list = findByAffiliateIndex(affiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    @Override
    public AffiliateAllowances findByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
        if (affiliateAllowances != null)
        {
            return affiliateAllowances;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateAllowancesException(sb.toString());
    }


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        int count = countByAffiliateIndex(affiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateAllowances> list = findByAffiliateIndex(affiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances[] findByAffiliateIndex_PrevAndNext(long bankInstanceIndex, Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateAllowances[] array = new AffiliateAllowancesImpl[3];
            array[0] = getByAffiliateIndex_PrevAndNext(session, affiliateAllowances, affiliateIndex, companyId, orderByComparator, true);
            array[1] = affiliateAllowances;
            array[2] = getByAffiliateIndex_PrevAndNext(session, affiliateAllowances, affiliateIndex, companyId, orderByComparator, false);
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


    protected AffiliateAllowances getByAffiliateIndex_PrevAndNext(Session session, AffiliateAllowances affiliateAllowances, Long affiliateIndex,
            long companyId, OrderByComparator<AffiliateAllowances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEALLOWANCES_WHERE);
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
            sb.append(AffiliateAllowancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(affiliateIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateAllowances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateAllowances> list = query.list();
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
     * Removes all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        for (AffiliateAllowances affiliateAllowances : findByAffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateAllowances);
        }
    }


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    @Override
    public int countByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAffiliateIndex;
        Object[] finderArgs = new Object[]{affiliateIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AFFILIATEALLOWANCES_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex.longValue());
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

    private static final String _FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2 = "affiliateAllowances.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2 = "affiliateAllowances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator,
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
        List<AffiliateAllowances> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateAllowances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateAllowances affiliateAllowances : list)
                {
                    if (companyId != affiliateAllowances.getCompanyId())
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
            sb.append(_SQL_SELECT_AFFILIATEALLOWANCES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateAllowancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AffiliateAllowances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    @Override
    public AffiliateAllowances findByCompanyId_First(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
            throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByCompanyId_First(companyId, orderByComparator);
        if (affiliateAllowances != null)
        {
            return affiliateAllowances;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateAllowancesException(sb.toString());
    }


    /**
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        List<AffiliateAllowances> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    @Override
    public AffiliateAllowances findByCompanyId_Last(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
            throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByCompanyId_Last(companyId, orderByComparator);
        if (affiliateAllowances != null)
        {
            return affiliateAllowances;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateAllowancesException(sb.toString());
    }


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    @Override
    public AffiliateAllowances fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateAllowances> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateAllowances[] array = new AffiliateAllowancesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, affiliateAllowances, companyId, orderByComparator, true);
            array[1] = affiliateAllowances;
            array[2] = getByCompanyId_PrevAndNext(session, affiliateAllowances, companyId, orderByComparator, false);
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


    protected AffiliateAllowances getByCompanyId_PrevAndNext(Session session, AffiliateAllowances affiliateAllowances, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATEALLOWANCES_WHERE);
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
            sb.append(AffiliateAllowancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateAllowances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateAllowances> list = query.list();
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
     * Removes all the affiliate allowanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AffiliateAllowances affiliateAllowances : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateAllowances);
        }
    }


    /**
     * Returns the number of affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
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
            sb.append(_SQL_COUNT_AFFILIATEALLOWANCES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "affiliateAllowances.companyId = ?";


    public AffiliateAllowancesPersistenceImpl()
    {
        setModelClass(AffiliateAllowances.class);
        setModelImplClass(AffiliateAllowancesImpl.class);
        setModelPKClass(long.class);
        setTable(AffiliateAllowancesTable.INSTANCE);
    }


    /**
     * Caches the affiliate allowances in the entity cache if it is enabled.
     *
     * @param affiliateAllowances the affiliate allowances
     */
    @Override
    public void cacheResult(AffiliateAllowances affiliateAllowances)
    {
        dummyEntityCache.putResult(AffiliateAllowancesImpl.class, affiliateAllowances.getPrimaryKey(), affiliateAllowances);
        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexAndBankTypeIndex,
                new Object[]{affiliateAllowances.getAffiliateIndex(), affiliateAllowances.getBankTypeIndex(), affiliateAllowances.getCompanyId()},
                affiliateAllowances);
    }


    /**
     * Caches the affiliate allowanceses in the entity cache if it is enabled.
     *
     * @param affiliateAllowanceses the affiliate allowanceses
     */
    @Override
    public void cacheResult(List<AffiliateAllowances> affiliateAllowanceses)
    {
        for (AffiliateAllowances affiliateAllowances : affiliateAllowanceses)
        {
            if (dummyEntityCache.getResult(AffiliateAllowancesImpl.class, affiliateAllowances.getPrimaryKey()) == null)
            {
                cacheResult(affiliateAllowances);
            }
        }
    }


    /**
     * Clears the cache for all affiliate allowanceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(AffiliateAllowancesImpl.class);
        dummyFinderCache.clearCache(AffiliateAllowancesImpl.class);
    }


    /**
     * Clears the cache for the affiliate allowances.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AffiliateAllowances affiliateAllowances)
    {
        dummyEntityCache.removeResult(AffiliateAllowancesImpl.class, affiliateAllowances);
    }


    @Override
    public void clearCache(List<AffiliateAllowances> affiliateAllowanceses)
    {
        for (AffiliateAllowances affiliateAllowances : affiliateAllowanceses)
        {
            dummyEntityCache.removeResult(AffiliateAllowancesImpl.class, affiliateAllowances);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(AffiliateAllowancesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(AffiliateAllowancesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(AffiliateAllowancesModelImpl affiliateAllowancesModelImpl)
    {
        Object[] args = new Object[]{affiliateAllowancesModelImpl.getAffiliateIndex(), affiliateAllowancesModelImpl.getBankTypeIndex(),
                affiliateAllowancesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByAffiliateIndexAndBankTypeIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByAffiliateIndexAndBankTypeIndex, args, affiliateAllowancesModelImpl);
    }


    /**
     * Creates a new affiliate allowances with the primary key. Does not add the affiliate
     * allowances to the database.
     *
     * @param bankInstanceIndex the primary key for the new affiliate allowances
     * @return the new affiliate allowances
     */
    @Override
    public AffiliateAllowances create(long bankInstanceIndex)
    {
        AffiliateAllowances affiliateAllowances = new AffiliateAllowancesImpl();
        affiliateAllowances.setNew(true);
        affiliateAllowances.setPrimaryKey(bankInstanceIndex);
        affiliateAllowances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateAllowances;
    }


    /**
     * Removes the affiliate allowances with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances that was removed
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances remove(long bankInstanceIndex) throws NoSuchAffiliateAllowancesException
    {
        return remove((Serializable) bankInstanceIndex);
    }


    /**
     * Removes the affiliate allowances with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the affiliate allowances
     * @return the affiliate allowances that was removed
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances remove(Serializable primaryKey) throws NoSuchAffiliateAllowancesException
    {
        Session session = null;
        try
        {
            session = openSession();
            AffiliateAllowances affiliateAllowances = (AffiliateAllowances) session.get(AffiliateAllowancesImpl.class, primaryKey);
            if (affiliateAllowances == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAffiliateAllowancesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(affiliateAllowances);
        }
        catch (NoSuchAffiliateAllowancesException noSuchEntityException)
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
    protected AffiliateAllowances removeImpl(AffiliateAllowances affiliateAllowances)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(affiliateAllowances))
            {
                affiliateAllowances = (AffiliateAllowances) session.get(AffiliateAllowancesImpl.class, affiliateAllowances.getPrimaryKeyObj());
            }
            if (affiliateAllowances != null)
            {
                session.delete(affiliateAllowances);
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
        if (affiliateAllowances != null)
        {
            clearCache(affiliateAllowances);
        }
        return affiliateAllowances;
    }


    @Override
    public AffiliateAllowances updateImpl(AffiliateAllowances affiliateAllowances)
    {
        boolean isNew = affiliateAllowances.isNew();
        if (!(affiliateAllowances instanceof AffiliateAllowancesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(affiliateAllowances.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(affiliateAllowances);
                throw new IllegalArgumentException("Implement ModelWrapper in affiliateAllowances proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom AffiliateAllowances implementation " + affiliateAllowances.getClass());
        }
        AffiliateAllowancesModelImpl affiliateAllowancesModelImpl = (AffiliateAllowancesModelImpl) affiliateAllowances;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(affiliateAllowances);
            }
            else
            {
                affiliateAllowances = (AffiliateAllowances) session.merge(affiliateAllowances);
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
        dummyEntityCache.putResult(AffiliateAllowancesImpl.class, affiliateAllowancesModelImpl, false, true);
        cacheUniqueFindersCache(affiliateAllowancesModelImpl);
        if (isNew)
        {
            affiliateAllowances.setNew(false);
        }
        affiliateAllowances.resetOriginalValues();
        return affiliateAllowances;
    }


    /**
     * Returns the affiliate allowances with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the affiliate allowances
     * @return the affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances findByPrimaryKey(Serializable primaryKey) throws NoSuchAffiliateAllowancesException
    {
        AffiliateAllowances affiliateAllowances = fetchByPrimaryKey(primaryKey);
        if (affiliateAllowances == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAffiliateAllowancesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return affiliateAllowances;
    }


    /**
     * Returns the affiliate allowances with the primary key or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    @Override
    public AffiliateAllowances findByPrimaryKey(long bankInstanceIndex) throws NoSuchAffiliateAllowancesException
    {
        return findByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns the affiliate allowances with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances, or <code>null</code> if a affiliate allowances
     *         with the primary key could not be found
     */
    @Override
    public AffiliateAllowances fetchByPrimaryKey(long bankInstanceIndex)
    {
        return fetchByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns all the affiliate allowanceses.
     *
     * @return the affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findAll(int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate allowanceses
     */
    @Override
    public List<AffiliateAllowances> findAll(int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache)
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
        List<AffiliateAllowances> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateAllowances>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AFFILIATEALLOWANCES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AFFILIATEALLOWANCES;
                sql = sql.concat(AffiliateAllowancesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AffiliateAllowances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the affiliate allowanceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AffiliateAllowances affiliateAllowances : findAll())
        {
            remove(affiliateAllowances);
        }
    }


    /**
     * Returns the number of affiliate allowanceses.
     *
     * @return the number of affiliate allowanceses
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
                Query query = session.createQuery(_SQL_COUNT_AFFILIATEALLOWANCES);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "bankInstanceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AFFILIATEALLOWANCES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AffiliateAllowancesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the affiliate allowances persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AffiliateAllowancesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByAffiliateIndexAndBankTypeIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByAffiliateIndexAndBankTypeIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "bankTypeIndex", "companyId"}, true);
        _finderPathCountByAffiliateIndexAndBankTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByAffiliateIndexAndBankTypeIndex", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "bankTypeIndex", "companyId"}, false);
        _finderPathWithPaginationFindByAffiliateIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliateIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByAffiliateIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathCountByAffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliateIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"affiliateIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(AffiliateAllowancesImpl.class.getName());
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
    private static final String _SQL_SELECT_AFFILIATEALLOWANCES = "SELECT affiliateAllowances FROM AffiliateAllowances affiliateAllowances";
    private static final String _SQL_SELECT_AFFILIATEALLOWANCES_WHERE = "SELECT affiliateAllowances FROM AffiliateAllowances affiliateAllowances WHERE ";
    private static final String _SQL_COUNT_AFFILIATEALLOWANCES = "SELECT COUNT(affiliateAllowances) FROM AffiliateAllowances affiliateAllowances";
    private static final String _SQL_COUNT_AFFILIATEALLOWANCES_WHERE = "SELECT COUNT(affiliateAllowances) FROM AffiliateAllowances affiliateAllowances WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "affiliateAllowances.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AffiliateAllowances exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AffiliateAllowances exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AffiliateAllowancesPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AffiliateAllowancesModelArgumentsResolver implements ArgumentsResolver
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
            AffiliateAllowancesModelImpl affiliateAllowancesModelImpl = (AffiliateAllowancesModelImpl) baseModel;
            long columnBitmask = affiliateAllowancesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(affiliateAllowancesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= affiliateAllowancesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(affiliateAllowancesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AffiliateAllowancesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AffiliateAllowancesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AffiliateAllowancesModelImpl affiliateAllowancesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = affiliateAllowancesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = affiliateAllowancesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}