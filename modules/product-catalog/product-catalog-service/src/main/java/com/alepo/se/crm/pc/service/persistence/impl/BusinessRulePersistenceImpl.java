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

import com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException;
import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.pc.model.BusinessRuleTable;
import com.alepo.se.crm.pc.model.impl.BusinessRuleImpl;
import com.alepo.se.crm.pc.model.impl.BusinessRuleModelImpl;
import com.alepo.se.crm.pc.service.persistence.BusinessRulePersistence;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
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
 * The persistence implementation for the business rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BusinessRulePersistence.class, BasePersistence.class})
public class BusinessRulePersistenceImpl extends BasePersistenceImpl<BusinessRule> implements BusinessRulePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BusinessRuleUtil</code> to access the business rule persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BusinessRuleImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByRuleId;
    private FinderPath _finderPathCountByRuleId;

    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByRuleId(String ruleId, long companyId) throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByRuleId(ruleId, companyId);
        if (businessRule == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("ruleId=");
            sb.append(ruleId);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBusinessRuleException(sb.toString());
        }
        return businessRule;
    }


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule, or <code>null</code> if a matching business
     *         rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleId(String ruleId, long companyId)
    {
        return fetchByRuleId(ruleId, companyId, true);
    }


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching business rule, or <code>null</code> if a matching business
     *         rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleId(String ruleId, long companyId, boolean useFinderCache)
    {
        ruleId = Objects.toString(ruleId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{ruleId, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByRuleId, finderArgs);
        }
        if (result instanceof BusinessRule)
        {
            BusinessRule businessRule = (BusinessRule) result;
            if (!Objects.equals(ruleId, businessRule.getRuleId()) || (companyId != businessRule.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
            boolean bindRuleId = false;
            if (ruleId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULEID_RULEID_3);
            }
            else
            {
                bindRuleId = true;
                sb.append(_FINDER_COLUMN_RULEID_RULEID_2);
            }
            sb.append(_FINDER_COLUMN_RULEID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleId)
                {
                    queryPos.add(ruleId);
                }
                queryPos.add(companyId);
                List<BusinessRule> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByRuleId, finderArgs, list);
                    }
                }
                else
                {
                    BusinessRule businessRule = list.get(0);
                    result = businessRule;
                    cacheResult(businessRule);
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
            return (BusinessRule) result;
        }
    }


    /**
     * Removes the business rule where ruleId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the business rule that was removed
     */
    @Override
    public BusinessRule removeByRuleId(String ruleId, long companyId) throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = findByRuleId(ruleId, companyId);
        return remove(businessRule);
    }


    /**
     * Returns the number of business rules where ruleId = &#63; and companyId = &#63;.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    @Override
    public int countByRuleId(String ruleId, long companyId)
    {
        ruleId = Objects.toString(ruleId, "");
        FinderPath finderPath = _finderPathCountByRuleId;
        Object[] finderArgs = new Object[]{ruleId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BUSINESSRULE_WHERE);
            boolean bindRuleId = false;
            if (ruleId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULEID_RULEID_3);
            }
            else
            {
                bindRuleId = true;
                sb.append(_FINDER_COLUMN_RULEID_RULEID_2);
            }
            sb.append(_FINDER_COLUMN_RULEID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleId)
                {
                    queryPos.add(ruleId);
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

    private static final String _FINDER_COLUMN_RULEID_RULEID_2 = "businessRule.ruleId = ? AND ";
    private static final String _FINDER_COLUMN_RULEID_RULEID_3 = "(businessRule.ruleId IS NULL OR businessRule.ruleId = '') AND ";
    private static final String _FINDER_COLUMN_RULEID_COMPANYID_2 = "businessRule.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRuleCategory;
    private FinderPath _finderPathWithoutPaginationFindByRuleCategory;
    private FinderPath _finderPathCountByRuleCategory;

    /**
     * Returns all the business rules where ruleCategory = &#63; and companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId)
    {
        return findByRuleCategory(ruleCategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the business rules where ruleCategory = &#63; and companyId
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end)
    {
        return findByRuleCategory(ruleCategory, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the business rules where ruleCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator)
    {
        return findByRuleCategory(ruleCategory, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the business rules where ruleCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
    {
        ruleCategory = Objects.toString(ruleCategory, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRuleCategory;
                finderArgs = new Object[]{ruleCategory, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRuleCategory;
            finderArgs = new Object[]{ruleCategory, companyId, start, end, orderByComparator};
        }
        List<BusinessRule> list = null;
        if (useFinderCache)
        {
            list = (List<BusinessRule>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BusinessRule businessRule : list)
                {
                    if (!ruleCategory.equals(businessRule.getRuleCategory()) || (companyId != businessRule.getCompanyId()))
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
            sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
            boolean bindRuleCategory = false;
            if (ruleCategory.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_3);
            }
            else
            {
                bindRuleCategory = true;
                sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_2);
            }
            sb.append(_FINDER_COLUMN_RULECATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleCategory)
                {
                    queryPos.add(ruleCategory);
                }
                queryPos.add(companyId);
                list = (List<BusinessRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByRuleCategory_First(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByRuleCategory_First(ruleCategory, companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ruleCategory=");
        sb.append(ruleCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the first business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleCategory_First(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        List<BusinessRule> list = findByRuleCategory(ruleCategory, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByRuleCategory_Last(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByRuleCategory_Last(ruleCategory, companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ruleCategory=");
        sb.append(ruleCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the last business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleCategory_Last(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        int count = countByRuleCategory(ruleCategory, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BusinessRule> list = findByRuleCategory(ruleCategory, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where ruleCategory = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule[] findByRuleCategory_PrevAndNext(long businessRuleIndex, String ruleCategory, long companyId,
            OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException
    {
        ruleCategory = Objects.toString(ruleCategory, "");
        BusinessRule businessRule = findByPrimaryKey(businessRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            BusinessRule[] array = new BusinessRuleImpl[3];
            array[0] = getByRuleCategory_PrevAndNext(session, businessRule, ruleCategory, companyId, orderByComparator, true);
            array[1] = businessRule;
            array[2] = getByRuleCategory_PrevAndNext(session, businessRule, ruleCategory, companyId, orderByComparator, false);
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


    protected BusinessRule getByRuleCategory_PrevAndNext(Session session, BusinessRule businessRule, String ruleCategory, long companyId,
            OrderByComparator<BusinessRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
        boolean bindRuleCategory = false;
        if (ruleCategory.isEmpty())
        {
            sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_3);
        }
        else
        {
            bindRuleCategory = true;
            sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_2);
        }
        sb.append(_FINDER_COLUMN_RULECATEGORY_COMPANYID_2);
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
            sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindRuleCategory)
        {
            queryPos.add(ruleCategory);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(businessRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BusinessRule> list = query.list();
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
     * Removes all the business rules where ruleCategory = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     */
    @Override
    public void removeByRuleCategory(String ruleCategory, long companyId)
    {
        for (BusinessRule businessRule : findByRuleCategory(ruleCategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(businessRule);
        }
    }


    /**
     * Returns the number of business rules where ruleCategory = &#63; and companyId =
     * &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    @Override
    public int countByRuleCategory(String ruleCategory, long companyId)
    {
        ruleCategory = Objects.toString(ruleCategory, "");
        FinderPath finderPath = _finderPathCountByRuleCategory;
        Object[] finderArgs = new Object[]{ruleCategory, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BUSINESSRULE_WHERE);
            boolean bindRuleCategory = false;
            if (ruleCategory.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_3);
            }
            else
            {
                bindRuleCategory = true;
                sb.append(_FINDER_COLUMN_RULECATEGORY_RULECATEGORY_2);
            }
            sb.append(_FINDER_COLUMN_RULECATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleCategory)
                {
                    queryPos.add(ruleCategory);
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

    private static final String _FINDER_COLUMN_RULECATEGORY_RULECATEGORY_2 = "businessRule.ruleCategory = ? AND ";
    private static final String _FINDER_COLUMN_RULECATEGORY_RULECATEGORY_3 = "(businessRule.ruleCategory IS NULL OR businessRule.ruleCategory = '') AND ";
    private static final String _FINDER_COLUMN_RULECATEGORY_COMPANYID_2 = "businessRule.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRuleStatus;
    private FinderPath _finderPathWithoutPaginationFindByRuleStatus;
    private FinderPath _finderPathCountByRuleStatus;

    /**
     * Returns all the business rules where ruleStatus = &#63; and companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId)
    {
        return findByRuleStatus(ruleStatus, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the business rules where ruleStatus = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end)
    {
        return findByRuleStatus(ruleStatus, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the business rules where ruleStatus = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator)
    {
        return findByRuleStatus(ruleStatus, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the business rules where ruleStatus = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
    {
        ruleStatus = Objects.toString(ruleStatus, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRuleStatus;
                finderArgs = new Object[]{ruleStatus, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRuleStatus;
            finderArgs = new Object[]{ruleStatus, companyId, start, end, orderByComparator};
        }
        List<BusinessRule> list = null;
        if (useFinderCache)
        {
            list = (List<BusinessRule>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BusinessRule businessRule : list)
                {
                    if (!ruleStatus.equals(businessRule.getRuleStatus()) || (companyId != businessRule.getCompanyId()))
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
            sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
            boolean bindRuleStatus = false;
            if (ruleStatus.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_3);
            }
            else
            {
                bindRuleStatus = true;
                sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_2);
            }
            sb.append(_FINDER_COLUMN_RULESTATUS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleStatus)
                {
                    queryPos.add(ruleStatus);
                }
                queryPos.add(companyId);
                list = (List<BusinessRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByRuleStatus_First(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByRuleStatus_First(ruleStatus, companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ruleStatus=");
        sb.append(ruleStatus);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the first business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleStatus_First(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        List<BusinessRule> list = findByRuleStatus(ruleStatus, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByRuleStatus_Last(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByRuleStatus_Last(ruleStatus, companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ruleStatus=");
        sb.append(ruleStatus);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the last business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByRuleStatus_Last(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        int count = countByRuleStatus(ruleStatus, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BusinessRule> list = findByRuleStatus(ruleStatus, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where ruleStatus = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule[] findByRuleStatus_PrevAndNext(long businessRuleIndex, String ruleStatus, long companyId,
            OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException
    {
        ruleStatus = Objects.toString(ruleStatus, "");
        BusinessRule businessRule = findByPrimaryKey(businessRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            BusinessRule[] array = new BusinessRuleImpl[3];
            array[0] = getByRuleStatus_PrevAndNext(session, businessRule, ruleStatus, companyId, orderByComparator, true);
            array[1] = businessRule;
            array[2] = getByRuleStatus_PrevAndNext(session, businessRule, ruleStatus, companyId, orderByComparator, false);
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


    protected BusinessRule getByRuleStatus_PrevAndNext(Session session, BusinessRule businessRule, String ruleStatus, long companyId,
            OrderByComparator<BusinessRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
        boolean bindRuleStatus = false;
        if (ruleStatus.isEmpty())
        {
            sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_3);
        }
        else
        {
            bindRuleStatus = true;
            sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_2);
        }
        sb.append(_FINDER_COLUMN_RULESTATUS_COMPANYID_2);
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
            sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindRuleStatus)
        {
            queryPos.add(ruleStatus);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(businessRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BusinessRule> list = query.list();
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
     * Removes all the business rules where ruleStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     */
    @Override
    public void removeByRuleStatus(String ruleStatus, long companyId)
    {
        for (BusinessRule businessRule : findByRuleStatus(ruleStatus, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(businessRule);
        }
    }


    /**
     * Returns the number of business rules where ruleStatus = &#63; and companyId =
     * &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    @Override
    public int countByRuleStatus(String ruleStatus, long companyId)
    {
        ruleStatus = Objects.toString(ruleStatus, "");
        FinderPath finderPath = _finderPathCountByRuleStatus;
        Object[] finderArgs = new Object[]{ruleStatus, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BUSINESSRULE_WHERE);
            boolean bindRuleStatus = false;
            if (ruleStatus.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_3);
            }
            else
            {
                bindRuleStatus = true;
                sb.append(_FINDER_COLUMN_RULESTATUS_RULESTATUS_2);
            }
            sb.append(_FINDER_COLUMN_RULESTATUS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRuleStatus)
                {
                    queryPos.add(ruleStatus);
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

    private static final String _FINDER_COLUMN_RULESTATUS_RULESTATUS_2 = "businessRule.ruleStatus = ? AND ";
    private static final String _FINDER_COLUMN_RULESTATUS_RULESTATUS_3 = "(businessRule.ruleStatus IS NULL OR businessRule.ruleStatus = '') AND ";
    private static final String _FINDER_COLUMN_RULESTATUS_COMPANYID_2 = "businessRule.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;

    /**
     * Returns all the business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching business rules
     */
    @Override
    public List<BusinessRule> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    @Override
    public List<BusinessRule> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<BusinessRule> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    @Override
    public List<BusinessRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<BusinessRule> orderByComparator,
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
        List<BusinessRule> list = null;
        if (useFinderCache)
        {
            list = (List<BusinessRule>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BusinessRule businessRule : list)
                {
                    if (companyId != businessRule.getCompanyId())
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
            sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BusinessRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByCompanyId_First(long companyId, OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByCompanyId_First(companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByCompanyId_First(long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        List<BusinessRule> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    @Override
    public BusinessRule findByCompanyId_Last(long companyId, OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByCompanyId_Last(companyId, orderByComparator);
        if (businessRule != null)
        {
            return businessRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBusinessRuleException(sb.toString());
    }


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    @Override
    public BusinessRule fetchByCompanyId_Last(long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BusinessRule> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule[] findByCompanyId_PrevAndNext(long businessRuleIndex, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = findByPrimaryKey(businessRuleIndex);
        Session session = null;
        try
        {
            session = openSession();
            BusinessRule[] array = new BusinessRuleImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, businessRule, companyId, orderByComparator, true);
            array[1] = businessRule;
            array[2] = getByCompanyId_PrevAndNext(session, businessRule, companyId, orderByComparator, false);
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


    protected BusinessRule getByCompanyId_PrevAndNext(Session session, BusinessRule businessRule, long companyId,
            OrderByComparator<BusinessRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BUSINESSRULE_WHERE);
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
            sb.append(BusinessRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(businessRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BusinessRule> list = query.list();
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
     * Removes all the business rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BusinessRule businessRule : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(businessRule);
        }
    }


    /**
     * Returns the number of business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching business rules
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
            sb.append(_SQL_COUNT_BUSINESSRULE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "businessRule.companyId = ?";

    public BusinessRulePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("businessRuleIndex", "BusinessRuleIndex");
        dbColumnNames.put("ruleId", "RuleId");
        dbColumnNames.put("ruleName", "RuleName");
        dbColumnNames.put("ruleDescription", "RuleDescription");
        dbColumnNames.put("ruleCategory", "RuleCategory");
        dbColumnNames.put("attributeName", "AttributeName");
        dbColumnNames.put("operator", "Operator");
        dbColumnNames.put("value", "Value");
        dbColumnNames.put("valueType", "ValueType");
        dbColumnNames.put("ruleStatus", "RuleStatus");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("modifiedDate", "ModifiedDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(BusinessRule.class);
        setModelImplClass(BusinessRuleImpl.class);
        setModelPKClass(long.class);
        setTable(BusinessRuleTable.INSTANCE);
    }


    /**
     * Caches the business rule in the entity cache if it is enabled.
     *
     * @param businessRule the business rule
     */
    @Override
    public void cacheResult(BusinessRule businessRule)
    {
        dummyEntityCache.putResult(BusinessRuleImpl.class, businessRule.getPrimaryKey(), businessRule);
        dummyFinderCache.putResult(_finderPathFetchByRuleId, new Object[]{businessRule.getRuleId(), businessRule.getCompanyId()}, businessRule);
    }


    /**
     * Caches the business rules in the entity cache if it is enabled.
     *
     * @param businessRules the business rules
     */
    @Override
    public void cacheResult(List<BusinessRule> businessRules)
    {
        for (BusinessRule businessRule : businessRules)
        {
            if (dummyEntityCache.getResult(BusinessRuleImpl.class, businessRule.getPrimaryKey()) == null)
            {
                cacheResult(businessRule);
            }
        }
    }


    /**
     * Clears the cache for all business rules.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BusinessRuleImpl.class);
        dummyFinderCache.clearCache(BusinessRuleImpl.class);
    }


    /**
     * Clears the cache for the business rule.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BusinessRule businessRule)
    {
        dummyEntityCache.removeResult(BusinessRuleImpl.class, businessRule);
    }


    @Override
    public void clearCache(List<BusinessRule> businessRules)
    {
        for (BusinessRule businessRule : businessRules)
        {
            dummyEntityCache.removeResult(BusinessRuleImpl.class, businessRule);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BusinessRuleImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BusinessRuleImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BusinessRuleModelImpl businessRuleModelImpl)
    {
        Object[] args = new Object[]{businessRuleModelImpl.getRuleId(), businessRuleModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByRuleId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByRuleId, args, businessRuleModelImpl);
    }


    /**
     * Creates a new business rule with the primary key. Does not add the business rule to
     * the database.
     *
     * @param businessRuleIndex the primary key for the new business rule
     * @return the new business rule
     */
    @Override
    public BusinessRule create(long businessRuleIndex)
    {
        BusinessRule businessRule = new BusinessRuleImpl();
        businessRule.setNew(true);
        businessRule.setPrimaryKey(businessRuleIndex);
        businessRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return businessRule;
    }


    /**
     * Removes the business rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule that was removed
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule remove(long businessRuleIndex) throws NoSuchBusinessRuleException
    {
        return remove((Serializable) businessRuleIndex);
    }


    /**
     * Removes the business rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the business rule
     * @return the business rule that was removed
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule remove(Serializable primaryKey) throws NoSuchBusinessRuleException
    {
        Session session = null;
        try
        {
            session = openSession();
            BusinessRule businessRule = (BusinessRule) session.get(BusinessRuleImpl.class, primaryKey);
            if (businessRule == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBusinessRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(businessRule);
        }
        catch (NoSuchBusinessRuleException noSuchEntityException)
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
    protected BusinessRule removeImpl(BusinessRule businessRule)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(businessRule))
            {
                businessRule = (BusinessRule) session.get(BusinessRuleImpl.class, businessRule.getPrimaryKeyObj());
            }
            if (businessRule != null)
            {
                session.delete(businessRule);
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
        if (businessRule != null)
        {
            clearCache(businessRule);
        }
        return businessRule;
    }


    @Override
    public BusinessRule updateImpl(BusinessRule businessRule)
    {
        boolean isNew = businessRule.isNew();
        if (!(businessRule instanceof BusinessRuleModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(businessRule.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(businessRule);
                throw new IllegalArgumentException("Implement ModelWrapper in businessRule proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BusinessRule implementation " + businessRule.getClass());
        }
        BusinessRuleModelImpl businessRuleModelImpl = (BusinessRuleModelImpl) businessRule;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Date now = new Date();
        if (isNew && (businessRule.getCreateDate() == null))
        {
            if (serviceContext == null)
            {
                businessRule.setCreateDate(now);
            }
            else
            {
                businessRule.setCreateDate(serviceContext.getCreateDate(now));
            }
        }
        if (!businessRuleModelImpl.hasSetModifiedDate())
        {
            if (serviceContext == null)
            {
                businessRule.setModifiedDate(now);
            }
            else
            {
                businessRule.setModifiedDate(serviceContext.getModifiedDate(now));
            }
        }
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(businessRule);
            }
            else
            {
                businessRule = (BusinessRule) session.merge(businessRule);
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
        dummyEntityCache.putResult(BusinessRuleImpl.class, businessRuleModelImpl, false, true);
        cacheUniqueFindersCache(businessRuleModelImpl);
        if (isNew)
        {
            businessRule.setNew(false);
        }
        businessRule.resetOriginalValues();
        return businessRule;
    }


    /**
     * Returns the business rule with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the business rule
     * @return the business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule findByPrimaryKey(Serializable primaryKey) throws NoSuchBusinessRuleException
    {
        BusinessRule businessRule = fetchByPrimaryKey(primaryKey);
        if (businessRule == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBusinessRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return businessRule;
    }


    /**
     * Returns the business rule with the primary key or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    @Override
    public BusinessRule findByPrimaryKey(long businessRuleIndex) throws NoSuchBusinessRuleException
    {
        return findByPrimaryKey((Serializable) businessRuleIndex);
    }


    /**
     * Returns the business rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule, or <code>null</code> if a business rule with the primary
     *         key could not be found
     */
    @Override
    public BusinessRule fetchByPrimaryKey(long businessRuleIndex)
    {
        return fetchByPrimaryKey((Serializable) businessRuleIndex);
    }


    /**
     * Returns all the business rules.
     *
     * @return the business rules
     */
    @Override
    public List<BusinessRule> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of business rules
     */
    @Override
    public List<BusinessRule> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of business rules
     */
    @Override
    public List<BusinessRule> findAll(int start, int end, OrderByComparator<BusinessRule> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of business rules
     */
    @Override
    public List<BusinessRule> findAll(int start, int end, OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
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
        List<BusinessRule> list = null;
        if (useFinderCache)
        {
            list = (List<BusinessRule>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BUSINESSRULE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BUSINESSRULE;
                sql = sql.concat(BusinessRuleModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BusinessRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the business rules from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BusinessRule businessRule : findAll())
        {
            remove(businessRule);
        }
    }


    /**
     * Returns the number of business rules.
     *
     * @return the number of business rules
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
                Query query = session.createQuery(_SQL_COUNT_BUSINESSRULE);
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
        return "BusinessRuleIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BUSINESSRULE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BusinessRuleModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the business rule persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BusinessRuleModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByRuleId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByRuleId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleId", "companyId"}, true);
        _finderPathCountByRuleId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRuleId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleId", "companyId"}, false);
        _finderPathWithPaginationFindByRuleCategory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRuleCategory", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"RuleCategory", "companyId"}, true);
        _finderPathWithoutPaginationFindByRuleCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRuleCategory",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleCategory", "companyId"}, true);
        _finderPathCountByRuleCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRuleCategory",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleCategory", "companyId"}, false);
        _finderPathWithPaginationFindByRuleStatus = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByRuleStatus", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"RuleStatus", "companyId"}, true);
        _finderPathWithoutPaginationFindByRuleStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRuleStatus",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleStatus", "companyId"}, true);
        _finderPathCountByRuleStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRuleStatus",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"RuleStatus", "companyId"}, false);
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
        dummyEntityCache.removeCache(BusinessRuleImpl.class.getName());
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
    private static final String _SQL_SELECT_BUSINESSRULE = "SELECT businessRule FROM BusinessRule businessRule";
    private static final String _SQL_SELECT_BUSINESSRULE_WHERE = "SELECT businessRule FROM BusinessRule businessRule WHERE ";
    private static final String _SQL_COUNT_BUSINESSRULE = "SELECT COUNT(businessRule) FROM BusinessRule businessRule";
    private static final String _SQL_COUNT_BUSINESSRULE_WHERE = "SELECT COUNT(businessRule) FROM BusinessRule businessRule WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "businessRule.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BusinessRule exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BusinessRule exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BusinessRulePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"businessRuleIndex", "ruleId", "ruleName", "ruleDescription",
            "ruleCategory", "attributeName", "operator", "value", "valueType", "ruleStatus", "createDate", "modifiedDate"});

    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BusinessRuleModelArgumentsResolver implements ArgumentsResolver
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
            BusinessRuleModelImpl businessRuleModelImpl = (BusinessRuleModelImpl) baseModel;
            long columnBitmask = businessRuleModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(businessRuleModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= businessRuleModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(businessRuleModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BusinessRuleImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BusinessRuleTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BusinessRuleModelImpl businessRuleModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = businessRuleModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = businessRuleModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}