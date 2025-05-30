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
package com.alepo.se.crm.tt.service.persistence.impl;

import com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException;
import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.model.AppliedEscalationRuleTable;
import com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleImpl;
import com.alepo.se.crm.tt.model.impl.AppliedEscalationRuleModelImpl;
import com.alepo.se.crm.tt.service.persistence.AppliedEscalationRulePersistence;
import com.alepo.se.crm.tt.service.persistence.impl.constants.troubleticketsPersistenceConstants;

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
 * The persistence implementation for the applied escalation rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AppliedEscalationRulePersistence.class, BasePersistence.class})
public class AppliedEscalationRulePersistenceImpl extends BasePersistenceImpl<AppliedEscalationRule> implements AppliedEscalationRulePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AppliedEscalationRuleUtil</code> to access the applied escalation rule
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AppliedEscalationRuleImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByEscalationByTroubleTicket;
    private FinderPath _finderPathWithoutPaginationFindByEscalationByTroubleTicket;
    private FinderPath _finderPathCountByEscalationByTroubleTicket;


    /**
     * Returns all the applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return findByEscalationByTroubleTicket(troubleTicketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the applied escalation rules where troubleTicketIndex =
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
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end)
    {
        return findByEscalationByTroubleTicket(troubleTicketIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return findByEscalationByTroubleTicket(troubleTicketIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEscalationByTroubleTicket;
                finderArgs = new Object[]{troubleTicketIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEscalationByTroubleTicket;
            finderArgs = new Object[]{troubleTicketIndex, companyId, start, end, orderByComparator};
        }
        List<AppliedEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<AppliedEscalationRule>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AppliedEscalationRule appliedEscalationRule : list)
                {
                    if ((troubleTicketIndex != appliedEscalationRule.getTroubleTicketIndex()) || (companyId != appliedEscalationRule.getCompanyId()))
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
            sb.append(_SQL_SELECT_APPLIEDESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_TROUBLETICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AppliedEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(troubleTicketIndex);
                queryPos.add(companyId);
                list = (List<AppliedEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    @Override
    public AppliedEscalationRule findByEscalationByTroubleTicket_First(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = fetchByEscalationByTroubleTicket_First(troubleTicketIndex, companyId, orderByComparator);
        if (appliedEscalationRule != null)
        {
            return appliedEscalationRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("troubleTicketIndex=");
        sb.append(troubleTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAppliedEscalationRuleException(sb.toString());
    }


    /**
     * Returns the first applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    @Override
    public AppliedEscalationRule fetchByEscalationByTroubleTicket_First(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        List<AppliedEscalationRule> list = findByEscalationByTroubleTicket(troubleTicketIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    @Override
    public AppliedEscalationRule findByEscalationByTroubleTicket_Last(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = fetchByEscalationByTroubleTicket_Last(troubleTicketIndex, companyId, orderByComparator);
        if (appliedEscalationRule != null)
        {
            return appliedEscalationRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("troubleTicketIndex=");
        sb.append(troubleTicketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAppliedEscalationRuleException(sb.toString());
    }


    /**
     * Returns the last applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    @Override
    public AppliedEscalationRule fetchByEscalationByTroubleTicket_Last(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        int count = countByEscalationByTroubleTicket(troubleTicketIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AppliedEscalationRule> list = findByEscalationByTroubleTicket(troubleTicketIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the applied escalation rules before and after the current applied
     * escalation rule in the ordered set where troubleTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param appliedEscalationRuleIndex the primary key of the current applied escalation
     *            rule
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule[] findByEscalationByTroubleTicket_PrevAndNext(long appliedEscalationRuleIndex, long troubleTicketIndex,
            long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator) throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = findByPrimaryKey(appliedEscalationRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            AppliedEscalationRule[] array = new AppliedEscalationRuleImpl[3];
            array[0] = getByEscalationByTroubleTicket_PrevAndNext(session, appliedEscalationRule, troubleTicketIndex, companyId, orderByComparator,
                    true);
            array[1] = appliedEscalationRule;
            array[2] = getByEscalationByTroubleTicket_PrevAndNext(session, appliedEscalationRule, troubleTicketIndex, companyId, orderByComparator,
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


    protected AppliedEscalationRule getByEscalationByTroubleTicket_PrevAndNext(Session session, AppliedEscalationRule appliedEscalationRule,
            long troubleTicketIndex, long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_APPLIEDESCALATIONRULE_WHERE);
        sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_TROUBLETICKETINDEX_2);
        sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_COMPANYID_2);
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
            sb.append(AppliedEscalationRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(troubleTicketIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(appliedEscalationRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AppliedEscalationRule> list = query.list();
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
     * Removes all the applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     */
    @Override
    public void removeByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        for (AppliedEscalationRule appliedEscalationRule : findByEscalationByTroubleTicket(troubleTicketIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(appliedEscalationRule);
        }
    }


    /**
     * Returns the number of applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the number of matching applied escalation rules
     */
    @Override
    public int countByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByEscalationByTroubleTicket;
        Object[] finderArgs = new Object[]{troubleTicketIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_APPLIEDESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_TROUBLETICKETINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(troubleTicketIndex);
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

    private static final String _FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_TROUBLETICKETINDEX_2 = "appliedEscalationRule.troubleTicketIndex = ? AND ";
    private static final String _FINDER_COLUMN_ESCALATIONBYTROUBLETICKET_COMPANYID_2 = "appliedEscalationRule.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the applied escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the applied escalation rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where companyId =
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
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where companyId =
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
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator,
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
        List<AppliedEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<AppliedEscalationRule>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AppliedEscalationRule appliedEscalationRule : list)
                {
                    if (companyId != appliedEscalationRule.getCompanyId())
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
            sb.append(_SQL_SELECT_APPLIEDESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AppliedEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AppliedEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    @Override
    public AppliedEscalationRule findByCompanyId_First(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
            throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = fetchByCompanyId_First(companyId, orderByComparator);
        if (appliedEscalationRule != null)
        {
            return appliedEscalationRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAppliedEscalationRuleException(sb.toString());
    }


    /**
     * Returns the first applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    @Override
    public AppliedEscalationRule fetchByCompanyId_First(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        List<AppliedEscalationRule> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    @Override
    public AppliedEscalationRule findByCompanyId_Last(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
            throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = fetchByCompanyId_Last(companyId, orderByComparator);
        if (appliedEscalationRule != null)
        {
            return appliedEscalationRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAppliedEscalationRuleException(sb.toString());
    }


    /**
     * Returns the last applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    @Override
    public AppliedEscalationRule fetchByCompanyId_Last(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AppliedEscalationRule> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the applied escalation rules before and after the current applied
     * escalation rule in the ordered set where companyId = &#63;.
     *
     * @param appliedEscalationRuleIndex the primary key of the current applied escalation
     *            rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule[] findByCompanyId_PrevAndNext(long appliedEscalationRuleIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = findByPrimaryKey(appliedEscalationRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            AppliedEscalationRule[] array = new AppliedEscalationRuleImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, appliedEscalationRule, companyId, orderByComparator, true);
            array[1] = appliedEscalationRule;
            array[2] = getByCompanyId_PrevAndNext(session, appliedEscalationRule, companyId, orderByComparator, false);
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


    protected AppliedEscalationRule getByCompanyId_PrevAndNext(Session session, AppliedEscalationRule appliedEscalationRule, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_APPLIEDESCALATIONRULE_WHERE);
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
            sb.append(AppliedEscalationRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(appliedEscalationRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AppliedEscalationRule> list = query.list();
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
     * Removes all the applied escalation rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AppliedEscalationRule appliedEscalationRule : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(appliedEscalationRule);
        }
    }


    /**
     * Returns the number of applied escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching applied escalation rules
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
            sb.append(_SQL_COUNT_APPLIEDESCALATIONRULE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "appliedEscalationRule.companyId = ?";


    public AppliedEscalationRulePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("appliedEscalationRuleIndex", "AppliedEscalationRuleIndex");
        dbColumnNames.put("troubleTicketIndex", "TroubleTicketIndex");
        dbColumnNames.put("escalationRuleIndex", "EscalationRuleIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(AppliedEscalationRule.class);
        setModelImplClass(AppliedEscalationRuleImpl.class);
        setModelPKClass(long.class);
        setTable(AppliedEscalationRuleTable.INSTANCE);
    }


    /**
     * Caches the applied escalation rule in the entity cache if it is enabled.
     *
     * @param appliedEscalationRule the applied escalation rule
     */
    @Override
    public void cacheResult(AppliedEscalationRule appliedEscalationRule)
    {
        dummyEntityCache.putResult(AppliedEscalationRuleImpl.class, appliedEscalationRule.getPrimaryKey(), appliedEscalationRule);
    }


    /**
     * Caches the applied escalation rules in the entity cache if it is enabled.
     *
     * @param appliedEscalationRules the applied escalation rules
     */
    @Override
    public void cacheResult(List<AppliedEscalationRule> appliedEscalationRules)
    {
        for (AppliedEscalationRule appliedEscalationRule : appliedEscalationRules)
        {
            if (dummyEntityCache.getResult(AppliedEscalationRuleImpl.class, appliedEscalationRule.getPrimaryKey()) == null)
            {
                cacheResult(appliedEscalationRule);
            }
        }
    }


    /**
     * Clears the cache for all applied escalation rules.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(AppliedEscalationRuleImpl.class);
        dummyFinderCache.clearCache(AppliedEscalationRuleImpl.class);
    }


    /**
     * Clears the cache for the applied escalation rule.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AppliedEscalationRule appliedEscalationRule)
    {
        dummyEntityCache.removeResult(AppliedEscalationRuleImpl.class, appliedEscalationRule);
    }


    @Override
    public void clearCache(List<AppliedEscalationRule> appliedEscalationRules)
    {
        for (AppliedEscalationRule appliedEscalationRule : appliedEscalationRules)
        {
            dummyEntityCache.removeResult(AppliedEscalationRuleImpl.class, appliedEscalationRule);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(AppliedEscalationRuleImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(AppliedEscalationRuleImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new applied escalation rule with the primary key. Does not add the
     * applied escalation rule to the database.
     *
     * @param appliedEscalationRuleIndex the primary key for the new applied escalation
     *            rule
     * @return the new applied escalation rule
     */
    @Override
    public AppliedEscalationRule create(long appliedEscalationRuleIndex)
    {
        AppliedEscalationRule appliedEscalationRule = new AppliedEscalationRuleImpl();
        appliedEscalationRule.setNew(true);
        appliedEscalationRule.setPrimaryKey(appliedEscalationRuleIndex);
        appliedEscalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return appliedEscalationRule;
    }


    /**
     * Removes the applied escalation rule with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule that was removed
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule remove(long appliedEscalationRuleIndex) throws NoSuchAppliedEscalationRuleException
    {
        return remove((Serializable) appliedEscalationRuleIndex);
    }


    /**
     * Removes the applied escalation rule with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the applied escalation rule
     * @return the applied escalation rule that was removed
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule remove(Serializable primaryKey) throws NoSuchAppliedEscalationRuleException
    {
        Session session = null;
        try
        {
            session = openSession();
            AppliedEscalationRule appliedEscalationRule = (AppliedEscalationRule) session.get(AppliedEscalationRuleImpl.class, primaryKey);
            if (appliedEscalationRule == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAppliedEscalationRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(appliedEscalationRule);
        }
        catch (NoSuchAppliedEscalationRuleException noSuchEntityException)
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
    protected AppliedEscalationRule removeImpl(AppliedEscalationRule appliedEscalationRule)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(appliedEscalationRule))
            {
                appliedEscalationRule = (AppliedEscalationRule) session.get(AppliedEscalationRuleImpl.class,
                        appliedEscalationRule.getPrimaryKeyObj());
            }
            if (appliedEscalationRule != null)
            {
                session.delete(appliedEscalationRule);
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
        if (appliedEscalationRule != null)
        {
            clearCache(appliedEscalationRule);
        }
        return appliedEscalationRule;
    }


    @Override
    public AppliedEscalationRule updateImpl(AppliedEscalationRule appliedEscalationRule)
    {
        boolean isNew = appliedEscalationRule.isNew();
        if (!(appliedEscalationRule instanceof AppliedEscalationRuleModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(appliedEscalationRule.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(appliedEscalationRule);
                throw new IllegalArgumentException("Implement ModelWrapper in appliedEscalationRule proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom AppliedEscalationRule implementation " + appliedEscalationRule.getClass());
        }
        AppliedEscalationRuleModelImpl appliedEscalationRuleModelImpl = (AppliedEscalationRuleModelImpl) appliedEscalationRule;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(appliedEscalationRule);
            }
            else
            {
                appliedEscalationRule = (AppliedEscalationRule) session.merge(appliedEscalationRule);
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
        dummyEntityCache.putResult(AppliedEscalationRuleImpl.class, appliedEscalationRuleModelImpl, false, true);
        if (isNew)
        {
            appliedEscalationRule.setNew(false);
        }
        appliedEscalationRule.resetOriginalValues();
        return appliedEscalationRule;
    }


    /**
     * Returns the applied escalation rule with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the applied escalation rule
     * @return the applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule findByPrimaryKey(Serializable primaryKey) throws NoSuchAppliedEscalationRuleException
    {
        AppliedEscalationRule appliedEscalationRule = fetchByPrimaryKey(primaryKey);
        if (appliedEscalationRule == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAppliedEscalationRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return appliedEscalationRule;
    }


    /**
     * Returns the applied escalation rule with the primary key or throws a
     * <code>NoSuchAppliedEscalationRuleException</code> if it could not be found.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    @Override
    public AppliedEscalationRule findByPrimaryKey(long appliedEscalationRuleIndex) throws NoSuchAppliedEscalationRuleException
    {
        return findByPrimaryKey((Serializable) appliedEscalationRuleIndex);
    }


    /**
     * Returns the applied escalation rule with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule, or <code>null</code> if a applied escalation
     *         rule with the primary key could not be found
     */
    @Override
    public AppliedEscalationRule fetchByPrimaryKey(long appliedEscalationRuleIndex)
    {
        return fetchByPrimaryKey((Serializable) appliedEscalationRuleIndex);
    }


    /**
     * Returns all the applied escalation rules.
     *
     * @return the applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the applied escalation rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the applied escalation rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findAll(int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the applied escalation rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of applied escalation rules
     */
    @Override
    public List<AppliedEscalationRule> findAll(int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator, boolean useFinderCache)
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
        List<AppliedEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<AppliedEscalationRule>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_APPLIEDESCALATIONRULE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_APPLIEDESCALATIONRULE;
                sql = sql.concat(AppliedEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AppliedEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the applied escalation rules from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AppliedEscalationRule appliedEscalationRule : findAll())
        {
            remove(appliedEscalationRule);
        }
    }


    /**
     * Returns the number of applied escalation rules.
     *
     * @return the number of applied escalation rules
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
                Query query = session.createQuery(_SQL_COUNT_APPLIEDESCALATIONRULE);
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
        return "AppliedEscalationRuleIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_APPLIEDESCALATIONRULE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AppliedEscalationRuleModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the applied escalation rule persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AppliedEscalationRuleModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByEscalationByTroubleTicket = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEscalationByTroubleTicket", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"TroubleTicketIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByEscalationByTroubleTicket = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByEscalationByTroubleTicket", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"TroubleTicketIndex", "companyId"}, true);
        _finderPathCountByEscalationByTroubleTicket = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEscalationByTroubleTicket",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"TroubleTicketIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(AppliedEscalationRuleImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_APPLIEDESCALATIONRULE = "SELECT appliedEscalationRule FROM AppliedEscalationRule appliedEscalationRule";
    private static final String _SQL_SELECT_APPLIEDESCALATIONRULE_WHERE = "SELECT appliedEscalationRule FROM AppliedEscalationRule appliedEscalationRule WHERE ";
    private static final String _SQL_COUNT_APPLIEDESCALATIONRULE = "SELECT COUNT(appliedEscalationRule) FROM AppliedEscalationRule appliedEscalationRule";
    private static final String _SQL_COUNT_APPLIEDESCALATIONRULE_WHERE = "SELECT COUNT(appliedEscalationRule) FROM AppliedEscalationRule appliedEscalationRule WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "appliedEscalationRule.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AppliedEscalationRule exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AppliedEscalationRule exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AppliedEscalationRulePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"appliedEscalationRuleIndex", "troubleTicketIndex", "escalationRuleIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AppliedEscalationRuleModelArgumentsResolver implements ArgumentsResolver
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
            AppliedEscalationRuleModelImpl appliedEscalationRuleModelImpl = (AppliedEscalationRuleModelImpl) baseModel;
            long columnBitmask = appliedEscalationRuleModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(appliedEscalationRuleModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= appliedEscalationRuleModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(appliedEscalationRuleModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AppliedEscalationRuleImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AppliedEscalationRuleTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AppliedEscalationRuleModelImpl appliedEscalationRuleModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = appliedEscalationRuleModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = appliedEscalationRuleModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}