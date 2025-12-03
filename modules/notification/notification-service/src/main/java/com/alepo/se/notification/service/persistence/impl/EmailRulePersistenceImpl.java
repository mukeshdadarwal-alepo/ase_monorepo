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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchEmailRuleException;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.model.EmailRuleTable;
import com.alepo.se.notification.model.impl.EmailRuleImpl;
import com.alepo.se.notification.model.impl.EmailRuleModelImpl;
import com.alepo.se.notification.service.persistence.EmailRulePersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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
 * The persistence implementation for the email rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EmailRulePersistence.class, BasePersistence.class})
public class EmailRulePersistenceImpl extends BasePersistenceImpl<EmailRule> implements EmailRulePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EmailRuleUtil</code> to access the email rule persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EmailRuleImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rules
     */
    @Override
    public List<EmailRule> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of matching email rules
     */
    @Override
    public List<EmailRule> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rules
     */
    @Override
    public List<EmailRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rules
     */
    @Override
    public List<EmailRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRule> orderByComparator, boolean useFinderCache)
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
        List<EmailRule> list = null;
        if (useFinderCache)
        {
            list = (List<EmailRule>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (EmailRule emailRule : list)
                {
                    if (companyId != emailRule.getCompanyId())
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
            sb.append(_SQL_SELECT_EMAILRULE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(EmailRuleModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<EmailRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    @Override
    public EmailRule findByCompanyId_First(long companyId, OrderByComparator<EmailRule> orderByComparator) throws NoSuchEmailRuleException
    {
        EmailRule emailRule = fetchByCompanyId_First(companyId, orderByComparator);
        if (emailRule != null)
        {
            return emailRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEmailRuleException(sb.toString());
    }


    /**
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule, or <code>null</code> if a matching email
     *         rule could not be found
     */
    @Override
    public EmailRule fetchByCompanyId_First(long companyId, OrderByComparator<EmailRule> orderByComparator)
    {
        List<EmailRule> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    @Override
    public EmailRule findByCompanyId_Last(long companyId, OrderByComparator<EmailRule> orderByComparator) throws NoSuchEmailRuleException
    {
        EmailRule emailRule = fetchByCompanyId_Last(companyId, orderByComparator);
        if (emailRule != null)
        {
            return emailRule;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEmailRuleException(sb.toString());
    }


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule, or <code>null</code> if a matching email rule
     *         could not be found
     */
    @Override
    public EmailRule fetchByCompanyId_Last(long companyId, OrderByComparator<EmailRule> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<EmailRule> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the email rules before and after the current email rule in the ordered set
     * where companyId = &#63;.
     *
     * @param ruleIndex the primary key of the current email rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule[] findByCompanyId_PrevAndNext(long ruleIndex, long companyId, OrderByComparator<EmailRule> orderByComparator)
            throws NoSuchEmailRuleException
    {
        EmailRule emailRule = findByPrimaryKey(ruleIndex);
        Session session = null;
        try
        {
            session = openSession();
            EmailRule[] array = new EmailRuleImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, emailRule, companyId, orderByComparator, true);
            array[1] = emailRule;
            array[2] = getByCompanyId_PrevAndNext(session, emailRule, companyId, orderByComparator, false);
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


    protected EmailRule getByCompanyId_PrevAndNext(Session session, EmailRule emailRule, long companyId,
            OrderByComparator<EmailRule> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_EMAILRULE_WHERE);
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
            sb.append(EmailRuleModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(emailRule))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<EmailRule> list = query.list();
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
     * Removes all the email rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (EmailRule emailRule : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(emailRule);
        }
    }


    /**
     * Returns the number of email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rules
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
            sb.append(_SQL_COUNT_EMAILRULE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "emailRule.companyId = ?";


    public EmailRulePersistenceImpl()
    {
        setModelClass(EmailRule.class);
        setModelImplClass(EmailRuleImpl.class);
        setModelPKClass(long.class);
        setTable(EmailRuleTable.INSTANCE);
    }


    /**
     * Caches the email rule in the entity cache if it is enabled.
     *
     * @param emailRule the email rule
     */
    @Override
    public void cacheResult(EmailRule emailRule)
    {
        entityCache.putResult(EmailRuleImpl.class, emailRule.getPrimaryKey(), emailRule);
    }


    /**
     * Caches the email rules in the entity cache if it is enabled.
     *
     * @param emailRules the email rules
     */
    @Override
    public void cacheResult(List<EmailRule> emailRules)
    {
        for (EmailRule emailRule : emailRules)
        {
            if (entityCache.getResult(EmailRuleImpl.class, emailRule.getPrimaryKey()) == null)
            {
                cacheResult(emailRule);
            }
        }
    }


    /**
     * Clears the cache for all email rules.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(EmailRuleImpl.class);
        finderCache.clearCache(EmailRuleImpl.class);
    }


    /**
     * Clears the cache for the email rule.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EmailRule emailRule)
    {
        entityCache.removeResult(EmailRuleImpl.class, emailRule);
    }


    @Override
    public void clearCache(List<EmailRule> emailRules)
    {
        for (EmailRule emailRule : emailRules)
        {
            entityCache.removeResult(EmailRuleImpl.class, emailRule);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(EmailRuleImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(EmailRuleImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new email rule with the primary key. Does not add the email rule to the
     * database.
     *
     * @param ruleIndex the primary key for the new email rule
     * @return the new email rule
     */
    @Override
    public EmailRule create(long ruleIndex)
    {
        EmailRule emailRule = new EmailRuleImpl();
        emailRule.setNew(true);
        emailRule.setPrimaryKey(ruleIndex);
        emailRule.setCompanyId(CompanyThreadLocal.getCompanyId());
        return emailRule;
    }


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule remove(long ruleIndex) throws NoSuchEmailRuleException
    {
        return remove((Serializable) ruleIndex);
    }


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule remove(Serializable primaryKey) throws NoSuchEmailRuleException
    {
        Session session = null;
        try
        {
            session = openSession();
            EmailRule emailRule = (EmailRule) session.get(EmailRuleImpl.class, primaryKey);
            if (emailRule == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEmailRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(emailRule);
        }
        catch (NoSuchEmailRuleException noSuchEntityException)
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
    protected EmailRule removeImpl(EmailRule emailRule)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(emailRule))
            {
                emailRule = (EmailRule) session.get(EmailRuleImpl.class, emailRule.getPrimaryKeyObj());
            }
            if (emailRule != null)
            {
                session.delete(emailRule);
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
        if (emailRule != null)
        {
            clearCache(emailRule);
        }
        return emailRule;
    }


    @Override
    public EmailRule updateImpl(EmailRule emailRule)
    {
        boolean isNew = emailRule.isNew();
        if (!(emailRule instanceof EmailRuleModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(emailRule.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(emailRule);
                throw new IllegalArgumentException("Implement ModelWrapper in emailRule proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom EmailRule implementation " + emailRule.getClass());
        }
        EmailRuleModelImpl emailRuleModelImpl = (EmailRuleModelImpl) emailRule;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(emailRule);
            }
            else
            {
                emailRule = (EmailRule) session.merge(emailRule);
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
        entityCache.putResult(EmailRuleImpl.class, emailRuleModelImpl, false, true);
        if (isNew)
        {
            emailRule.setNew(false);
        }
        emailRule.resetOriginalValues();
        return emailRule;
    }


    /**
     * Returns the email rule with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule findByPrimaryKey(Serializable primaryKey) throws NoSuchEmailRuleException
    {
        EmailRule emailRule = fetchByPrimaryKey(primaryKey);
        if (emailRule == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEmailRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return emailRule;
    }


    /**
     * Returns the email rule with the primary key or throws a
     * <code>NoSuchEmailRuleException</code> if it could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule findByPrimaryKey(long ruleIndex) throws NoSuchEmailRuleException
    {
        return findByPrimaryKey((Serializable) ruleIndex);
    }


    /**
     * Returns the email rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule, or <code>null</code> if a email rule with the primary key
     *         could not be found
     */
    @Override
    public EmailRule fetchByPrimaryKey(long ruleIndex)
    {
        return fetchByPrimaryKey((Serializable) ruleIndex);
    }


    /**
     * Returns all the email rules.
     *
     * @return the email rules
     */
    @Override
    public List<EmailRule> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator, boolean useFinderCache)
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
        List<EmailRule> list = null;
        if (useFinderCache)
        {
            list = (List<EmailRule>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EMAILRULE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EMAILRULE;
                sql = sql.concat(EmailRuleModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EmailRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the email rules from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EmailRule emailRule : findAll())
        {
            remove(emailRule);
        }
    }


    /**
     * Returns the number of email rules.
     *
     * @return the number of email rules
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
                Query query = session.createQuery(_SQL_COUNT_EMAILRULE);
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
        return "ruleIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EMAILRULE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EmailRuleModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the email rule persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EmailRuleModelArgumentsResolver(),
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
        entityCache.removeCache(EmailRuleImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_EMAILRULE = "SELECT emailRule FROM EmailRule emailRule";
    private static final String _SQL_SELECT_EMAILRULE_WHERE = "SELECT emailRule FROM EmailRule emailRule WHERE ";
    private static final String _SQL_COUNT_EMAILRULE = "SELECT COUNT(emailRule) FROM EmailRule emailRule";
    private static final String _SQL_COUNT_EMAILRULE_WHERE = "SELECT COUNT(emailRule) FROM EmailRule emailRule WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "emailRule.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EmailRule exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No EmailRule exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(EmailRulePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EmailRuleModelArgumentsResolver implements ArgumentsResolver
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
            EmailRuleModelImpl emailRuleModelImpl = (EmailRuleModelImpl) baseModel;
            long columnBitmask = emailRuleModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(emailRuleModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= emailRuleModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(emailRuleModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EmailRuleImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EmailRuleTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EmailRuleModelImpl emailRuleModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = emailRuleModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = emailRuleModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}