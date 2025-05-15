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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRuleTable;
import com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleImpl;
import com.alepo.se.crm.tt.model.impl.TroubleTicketEscalationRuleModelImpl;
import com.alepo.se.crm.tt.service.persistence.TroubleTicketEscalationRulePersistence;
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
 * The persistence implementation for the trouble ticket escalation rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TroubleTicketEscalationRulePersistence.class, BasePersistence.class})
public class TroubleTicketEscalationRulePersistenceImpl extends BasePersistenceImpl<TroubleTicketEscalationRule>
        implements
            TroubleTicketEscalationRulePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TroubleTicketEscalationRuleUtil</code> to access the trouble ticket
     * escalation rule persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TroubleTicketEscalationRuleImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByEscalationRuleByCategoryAndSubCategory;
    private FinderPath _finderPathWithoutPaginationFindByEscalationRuleByCategoryAndSubCategory;
    private FinderPath _finderPathCountByEscalationRuleByCategoryAndSubCategory;


    /**
     * Returns all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId)
    {
        return findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules where categoryIndex =
     * &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId,
            int start, int end)
    {
        return findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId,
            int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId,
            int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEscalationRuleByCategoryAndSubCategory;
                finderArgs = new Object[]{categoryIndex, subCategoryIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEscalationRuleByCategoryAndSubCategory;
            finderArgs = new Object[]{categoryIndex, subCategoryIndex, companyId, start, end, orderByComparator};
        }
        List<TroubleTicketEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketEscalationRule>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTicketEscalationRule troubleTicketEscalationRule : list)
                {
                    if ((categoryIndex != troubleTicketEscalationRule.getCategoryIndex())
                            || (subCategoryIndex != troubleTicketEscalationRule.getSubCategoryIndex())
                            || (companyId != troubleTicketEscalationRule.getCompanyId()))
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
            sb.append(_SQL_SELECT_TROUBLETICKETESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_CATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_SUBCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(categoryIndex);
                queryPos.add(subCategoryIndex);
                queryPos.add(companyId);
                list = (List<TroubleTicketEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator) throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = fetchByEscalationRuleByCategoryAndSubCategory_First(categoryIndex, subCategoryIndex,
                companyId, orderByComparator);
        if (troubleTicketEscalationRule != null)
        {
            return troubleTicketEscalationRule;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("categoryIndex=");
        sb.append(categoryIndex);
        sb.append(", subCategoryIndex=");
        sb.append(subCategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketEscalationRuleException(sb.toString());
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule, or <code>null</code> if
     *         a matching trouble ticket escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        List<TroubleTicketEscalationRule> list = findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator) throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = fetchByEscalationRuleByCategoryAndSubCategory_Last(categoryIndex, subCategoryIndex,
                companyId, orderByComparator);
        if (troubleTicketEscalationRule != null)
        {
            return troubleTicketEscalationRule;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("categoryIndex=");
        sb.append(categoryIndex);
        sb.append(", subCategoryIndex=");
        sb.append(subCategoryIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketEscalationRuleException(sb.toString());
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule, or <code>null</code> if a
     *         matching trouble ticket escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        int count = countByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTicketEscalationRule> list = findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble ticket escalation rules before and after the current trouble
     * ticket escalation rule in the ordered set where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the current trouble
     *            ticket escalation rule
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule[] findByEscalationRuleByCategoryAndSubCategory_PrevAndNext(long troubleTicketEscalationRuleIndex,
            long categoryIndex, long subCategoryIndex, long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = findByPrimaryKey(troubleTicketEscalationRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketEscalationRule[] array = new TroubleTicketEscalationRuleImpl[3];
            array[0] = getByEscalationRuleByCategoryAndSubCategory_PrevAndNext(session, troubleTicketEscalationRule, categoryIndex, subCategoryIndex,
                    companyId, orderByComparator, true);
            array[1] = troubleTicketEscalationRule;
            array[2] = getByEscalationRuleByCategoryAndSubCategory_PrevAndNext(session, troubleTicketEscalationRule, categoryIndex, subCategoryIndex,
                    companyId, orderByComparator, false);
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


    protected TroubleTicketEscalationRule getByEscalationRuleByCategoryAndSubCategory_PrevAndNext(Session session,
            TroubleTicketEscalationRule troubleTicketEscalationRule, long categoryIndex, long subCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETESCALATIONRULE_WHERE);
        sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_CATEGORYINDEX_2);
        sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_SUBCATEGORYINDEX_2);
        sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_COMPANYID_2);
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
            sb.append(TroubleTicketEscalationRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(categoryIndex);
        queryPos.add(subCategoryIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTicketEscalationRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTicketEscalationRule> list = query.list();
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
     * Removes all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63; from the database.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     */
    @Override
    public void removeByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId)
    {
        for (TroubleTicketEscalationRule troubleTicketEscalationRule : findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(troubleTicketEscalationRule);
        }
    }


    /**
     * Returns the number of trouble ticket escalation rules where categoryIndex = &#63;
     * and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
     */
    @Override
    public int countByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByEscalationRuleByCategoryAndSubCategory;
        Object[] finderArgs = new Object[]{categoryIndex, subCategoryIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_TROUBLETICKETESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_CATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_SUBCATEGORYINDEX_2);
            sb.append(_FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(categoryIndex);
                queryPos.add(subCategoryIndex);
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

    private static final String _FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_CATEGORYINDEX_2 = "troubleTicketEscalationRule.categoryIndex = ? AND ";
    private static final String _FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_SUBCATEGORYINDEX_2 = "troubleTicketEscalationRule.subCategoryIndex = ? AND ";
    private static final String _FINDER_COLUMN_ESCALATIONRULEBYCATEGORYANDSUBCATEGORY_COMPANYID_2 = "troubleTicketEscalationRule.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules where companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where companyId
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
     * include the default ORDER BY logic from
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where companyId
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
     * include the default ORDER BY logic from
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache)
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
        List<TroubleTicketEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketEscalationRule>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTicketEscalationRule troubleTicketEscalationRule : list)
                {
                    if (companyId != troubleTicketEscalationRule.getCompanyId())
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
            sb.append(_SQL_SELECT_TROUBLETICKETESCALATIONRULE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TroubleTicketEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = fetchByCompanyId_First(companyId, orderByComparator);
        if (troubleTicketEscalationRule != null)
        {
            return troubleTicketEscalationRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketEscalationRuleException(sb.toString());
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule, or <code>null</code> if
     *         a matching trouble ticket escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        List<TroubleTicketEscalationRule> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = fetchByCompanyId_Last(companyId, orderByComparator);
        if (troubleTicketEscalationRule != null)
        {
            return troubleTicketEscalationRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketEscalationRuleException(sb.toString());
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule, or <code>null</code> if a
     *         matching trouble ticket escalation rule could not be found
     */
    @Override
    public TroubleTicketEscalationRule fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTicketEscalationRule> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble ticket escalation rules before and after the current trouble
     * ticket escalation rule in the ordered set where companyId = &#63;.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the current trouble
     *            ticket escalation rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule[] findByCompanyId_PrevAndNext(long troubleTicketEscalationRuleIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator) throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = findByPrimaryKey(troubleTicketEscalationRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketEscalationRule[] array = new TroubleTicketEscalationRuleImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, troubleTicketEscalationRule, companyId, orderByComparator, true);
            array[1] = troubleTicketEscalationRule;
            array[2] = getByCompanyId_PrevAndNext(session, troubleTicketEscalationRule, companyId, orderByComparator, false);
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


    protected TroubleTicketEscalationRule getByCompanyId_PrevAndNext(Session session, TroubleTicketEscalationRule troubleTicketEscalationRule,
            long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETESCALATIONRULE_WHERE);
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
            sb.append(TroubleTicketEscalationRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTicketEscalationRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTicketEscalationRule> list = query.list();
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
     * Removes all the trouble ticket escalation rules where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TroubleTicketEscalationRule troubleTicketEscalationRule : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(troubleTicketEscalationRule);
        }
    }


    /**
     * Returns the number of trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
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
            sb.append(_SQL_COUNT_TROUBLETICKETESCALATIONRULE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "troubleTicketEscalationRule.companyId = ?";


    public TroubleTicketEscalationRulePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("troubleTicketEscalationRuleIndex", "TroubleTicketEscalationRuleIndex");
        dbColumnNames.put("categoryIndex", "CategoryIndex");
        dbColumnNames.put("subCategoryIndex", "SubCategoryIndex");
        dbColumnNames.put("escalationTime", "EscalationTime");
        dbColumnNames.put("autoAssignTo", "AutoAssignTo");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("active", "Active");
        dbColumnNames.put("userRoleNames", "UserRoleNames");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("assignedTo", "AssignedTo");
        setDBColumnNames(dbColumnNames);
        setModelClass(TroubleTicketEscalationRule.class);
        setModelImplClass(TroubleTicketEscalationRuleImpl.class);
        setModelPKClass(long.class);
        setTable(TroubleTicketEscalationRuleTable.INSTANCE);
    }


    /**
     * Caches the trouble ticket escalation rule in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     */
    @Override
    public void cacheResult(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        entityCache.putResult(TroubleTicketEscalationRuleImpl.class, troubleTicketEscalationRule.getPrimaryKey(), troubleTicketEscalationRule);
    }


    /**
     * Caches the trouble ticket escalation rules in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRules the trouble ticket escalation rules
     */
    @Override
    public void cacheResult(List<TroubleTicketEscalationRule> troubleTicketEscalationRules)
    {
        for (TroubleTicketEscalationRule troubleTicketEscalationRule : troubleTicketEscalationRules)
        {
            if (entityCache.getResult(TroubleTicketEscalationRuleImpl.class, troubleTicketEscalationRule.getPrimaryKey()) == null)
            {
                cacheResult(troubleTicketEscalationRule);
            }
        }
    }


    /**
     * Clears the cache for all trouble ticket escalation rules.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(TroubleTicketEscalationRuleImpl.class);
        finderCache.clearCache(TroubleTicketEscalationRuleImpl.class);
    }


    /**
     * Clears the cache for the trouble ticket escalation rule.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        entityCache.removeResult(TroubleTicketEscalationRuleImpl.class, troubleTicketEscalationRule);
    }


    @Override
    public void clearCache(List<TroubleTicketEscalationRule> troubleTicketEscalationRules)
    {
        for (TroubleTicketEscalationRule troubleTicketEscalationRule : troubleTicketEscalationRules)
        {
            entityCache.removeResult(TroubleTicketEscalationRuleImpl.class, troubleTicketEscalationRule);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(TroubleTicketEscalationRuleImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(TroubleTicketEscalationRuleImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new trouble ticket escalation rule with the primary key. Does not add the
     * trouble ticket escalation rule to the database.
     *
     * @param troubleTicketEscalationRuleIndex the primary key for the new trouble ticket
     *            escalation rule
     * @return the new trouble ticket escalation rule
     */
    @Override
    public TroubleTicketEscalationRule create(long troubleTicketEscalationRuleIndex)
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = new TroubleTicketEscalationRuleImpl();
        troubleTicketEscalationRule.setNew(true);
        troubleTicketEscalationRule.setPrimaryKey(troubleTicketEscalationRuleIndex);
        troubleTicketEscalationRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTicketEscalationRule;
    }


    /**
     * Removes the trouble ticket escalation rule with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule that was removed
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule remove(long troubleTicketEscalationRuleIndex) throws NoSuchTroubleTicketEscalationRuleException
    {
        return remove((Serializable) troubleTicketEscalationRuleIndex);
    }


    /**
     * Removes the trouble ticket escalation rule with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trouble ticket escalation rule
     * @return the trouble ticket escalation rule that was removed
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule remove(Serializable primaryKey) throws NoSuchTroubleTicketEscalationRuleException
    {
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketEscalationRule troubleTicketEscalationRule = (TroubleTicketEscalationRule) session.get(TroubleTicketEscalationRuleImpl.class,
                    primaryKey);
            if (troubleTicketEscalationRule == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTroubleTicketEscalationRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(troubleTicketEscalationRule);
        }
        catch (NoSuchTroubleTicketEscalationRuleException noSuchEntityException)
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
    protected TroubleTicketEscalationRule removeImpl(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(troubleTicketEscalationRule))
            {
                troubleTicketEscalationRule = (TroubleTicketEscalationRule) session.get(TroubleTicketEscalationRuleImpl.class,
                        troubleTicketEscalationRule.getPrimaryKeyObj());
            }
            if (troubleTicketEscalationRule != null)
            {
                session.delete(troubleTicketEscalationRule);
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
        if (troubleTicketEscalationRule != null)
        {
            clearCache(troubleTicketEscalationRule);
        }
        return troubleTicketEscalationRule;
    }


    @Override
    public TroubleTicketEscalationRule updateImpl(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        boolean isNew = troubleTicketEscalationRule.isNew();
        if (!(troubleTicketEscalationRule instanceof TroubleTicketEscalationRuleModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(troubleTicketEscalationRule.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(troubleTicketEscalationRule);
                throw new IllegalArgumentException("Implement ModelWrapper in troubleTicketEscalationRule proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom TroubleTicketEscalationRule implementation " + troubleTicketEscalationRule.getClass());
        }
        TroubleTicketEscalationRuleModelImpl troubleTicketEscalationRuleModelImpl = (TroubleTicketEscalationRuleModelImpl) troubleTicketEscalationRule;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(troubleTicketEscalationRule);
            }
            else
            {
                troubleTicketEscalationRule = (TroubleTicketEscalationRule) session.merge(troubleTicketEscalationRule);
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
        entityCache.putResult(TroubleTicketEscalationRuleImpl.class, troubleTicketEscalationRuleModelImpl, false, true);
        if (isNew)
        {
            troubleTicketEscalationRule.setNew(false);
        }
        troubleTicketEscalationRule.resetOriginalValues();
        return troubleTicketEscalationRule;
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trouble ticket escalation rule
     * @return the trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByPrimaryKey(Serializable primaryKey) throws NoSuchTroubleTicketEscalationRuleException
    {
        TroubleTicketEscalationRule troubleTicketEscalationRule = fetchByPrimaryKey(primaryKey);
        if (troubleTicketEscalationRule == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTroubleTicketEscalationRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return troubleTicketEscalationRule;
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key or throws a
     * <code>NoSuchTroubleTicketEscalationRuleException</code> if it could not be found.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule findByPrimaryKey(long troubleTicketEscalationRuleIndex) throws NoSuchTroubleTicketEscalationRuleException
    {
        return findByPrimaryKey((Serializable) troubleTicketEscalationRuleIndex);
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule, or <code>null</code> if a trouble
     *         ticket escalation rule with the primary key could not be found
     */
    @Override
    public TroubleTicketEscalationRule fetchByPrimaryKey(long troubleTicketEscalationRuleIndex)
    {
        return fetchByPrimaryKey((Serializable) troubleTicketEscalationRuleIndex);
    }


    /**
     * Returns all the trouble ticket escalation rules.
     *
     * @return the trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findAll(int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket escalation rules
     */
    @Override
    public List<TroubleTicketEscalationRule> findAll(int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator,
            boolean useFinderCache)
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
        List<TroubleTicketEscalationRule> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketEscalationRule>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TROUBLETICKETESCALATIONRULE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TROUBLETICKETESCALATIONRULE;
                sql = sql.concat(TroubleTicketEscalationRuleModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TroubleTicketEscalationRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trouble ticket escalation rules from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TroubleTicketEscalationRule troubleTicketEscalationRule : findAll())
        {
            remove(troubleTicketEscalationRule);
        }
    }


    /**
     * Returns the number of trouble ticket escalation rules.
     *
     * @return the number of trouble ticket escalation rules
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
                Query query = session.createQuery(_SQL_COUNT_TROUBLETICKETESCALATIONRULE);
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
        return "TroubleTicketEscalationRuleIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TROUBLETICKETESCALATIONRULE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TroubleTicketEscalationRuleModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trouble ticket escalation rule persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TroubleTicketEscalationRuleModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByEscalationRuleByCategoryAndSubCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByEscalationRuleByCategoryAndSubCategory", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"CategoryIndex", "SubCategoryIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByEscalationRuleByCategoryAndSubCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByEscalationRuleByCategoryAndSubCategory", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"CategoryIndex", "SubCategoryIndex", "companyId"}, true);
        _finderPathCountByEscalationRuleByCategoryAndSubCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByEscalationRuleByCategoryAndSubCategory", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"CategoryIndex", "SubCategoryIndex", "companyId"}, false);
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
        entityCache.removeCache(TroubleTicketEscalationRuleImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_TROUBLETICKETESCALATIONRULE = "SELECT troubleTicketEscalationRule FROM TroubleTicketEscalationRule troubleTicketEscalationRule";
    private static final String _SQL_SELECT_TROUBLETICKETESCALATIONRULE_WHERE = "SELECT troubleTicketEscalationRule FROM TroubleTicketEscalationRule troubleTicketEscalationRule WHERE ";
    private static final String _SQL_COUNT_TROUBLETICKETESCALATIONRULE = "SELECT COUNT(troubleTicketEscalationRule) FROM TroubleTicketEscalationRule troubleTicketEscalationRule";
    private static final String _SQL_COUNT_TROUBLETICKETESCALATIONRULE_WHERE = "SELECT COUNT(troubleTicketEscalationRule) FROM TroubleTicketEscalationRule troubleTicketEscalationRule WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "troubleTicketEscalationRule.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TroubleTicketEscalationRule exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TroubleTicketEscalationRule exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TroubleTicketEscalationRulePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"troubleTicketEscalationRuleIndex", "categoryIndex", "subCategoryIndex", "escalationTime", "autoAssignTo",
                    "createDate", "active", "userRoleNames", "customField1", "customField2", "customField3", "customField4", "customField5",
                    "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5", "assignedTo"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TroubleTicketEscalationRuleModelArgumentsResolver implements ArgumentsResolver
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
            TroubleTicketEscalationRuleModelImpl troubleTicketEscalationRuleModelImpl = (TroubleTicketEscalationRuleModelImpl) baseModel;
            long columnBitmask = troubleTicketEscalationRuleModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(troubleTicketEscalationRuleModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= troubleTicketEscalationRuleModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(troubleTicketEscalationRuleModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TroubleTicketEscalationRuleImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TroubleTicketEscalationRuleTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TroubleTicketEscalationRuleModelImpl troubleTicketEscalationRuleModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = troubleTicketEscalationRuleModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = troubleTicketEscalationRuleModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}