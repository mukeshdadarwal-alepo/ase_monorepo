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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchWebhookParameterException;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.model.WebhookParameterTable;
import com.alepo.se.crm.provisioning.model.impl.WebhookParameterImpl;
import com.alepo.se.crm.provisioning.model.impl.WebhookParameterModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.WebhookParameterPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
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
 * The persistence implementation for the webhook parameter service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebhookParameterPersistence.class, BasePersistence.class})
public class WebhookParameterPersistenceImpl extends BasePersistenceImpl<WebhookParameter> implements WebhookParameterPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebhookParameterUtil</code> to access the webhook parameter persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebhookParameterImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the webhook parameters where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebhookParameter> orderByComparator,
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
        List<WebhookParameter> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookParameter>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookParameter webhookParameter : list)
                {
                    if (companyId != webhookParameter.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebhookParameter>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByCompanyId_First(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByCompanyId_First(companyId, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the first webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByCompanyId_First(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        List<WebhookParameter> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByCompanyId_Last(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the last webhook parameter in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByCompanyId_Last(long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookParameter> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where companyId = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter[] findByCompanyId_PrevAndNext(long webhookParameterId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = findByPrimaryKey(webhookParameterId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookParameter[] array = new WebhookParameterImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webhookParameter, companyId, orderByComparator, true);
            array[1] = webhookParameter;
            array[2] = getByCompanyId_PrevAndNext(session, webhookParameter, companyId, orderByComparator, false);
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


    protected WebhookParameter getByCompanyId_PrevAndNext(Session session, WebhookParameter webhookParameter, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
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
            sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookParameter))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookParameter> list = query.list();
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
     * Removes all the webhook parameters where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebhookParameter webhookParameter : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookParameter);
        }
    }


    /**
     * Returns the number of webhook parameters where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching webhook parameters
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
            sb.append(_SQL_COUNT_WEBHOOKPARAMETER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webhookParameter.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByWebhookConfigId;
    private FinderPath _finderPathWithoutPaginationFindByWebhookConfigId;
    private FinderPath _finderPathCountByWebhookConfigId;


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the webhook parameters where webhookConfigId = &#63; and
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return findByWebhookConfigId(webhookConfigId, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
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
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigId(long webhookConfigId, long companyId, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByWebhookConfigId;
                finderArgs = new Object[]{webhookConfigId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByWebhookConfigId;
            finderArgs = new Object[]{webhookConfigId, companyId, start, end, orderByComparator};
        }
        List<WebhookParameter> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookParameter>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookParameter webhookParameter : list)
                {
                    if ((webhookConfigId != webhookParameter.getWebhookConfigId()) || (companyId != webhookParameter.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
                queryPos.add(companyId);
                list = (List<WebhookParameter>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByWebhookConfigId_First(long webhookConfigId, long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByWebhookConfigId_First(webhookConfigId, companyId, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigId_First(long webhookConfigId, long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        List<WebhookParameter> list = findByWebhookConfigId(webhookConfigId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByWebhookConfigId_Last(long webhookConfigId, long companyId, OrderByComparator<WebhookParameter> orderByComparator)
            throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByWebhookConfigId_Last(webhookConfigId, companyId, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigId_Last(long webhookConfigId, long companyId, OrderByComparator<WebhookParameter> orderByComparator)
    {
        int count = countByWebhookConfigId(webhookConfigId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebhookParameter> list = findByWebhookConfigId(webhookConfigId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where webhookConfigId = &#63; and companyId = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter[] findByWebhookConfigId_PrevAndNext(long webhookParameterId, long webhookConfigId, long companyId,
            OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = findByPrimaryKey(webhookParameterId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookParameter[] array = new WebhookParameterImpl[3];
            array[0] = getByWebhookConfigId_PrevAndNext(session, webhookParameter, webhookConfigId, companyId, orderByComparator, true);
            array[1] = webhookParameter;
            array[2] = getByWebhookConfigId_PrevAndNext(session, webhookParameter, webhookConfigId, companyId, orderByComparator, false);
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


    protected WebhookParameter getByWebhookConfigId_PrevAndNext(Session session, WebhookParameter webhookParameter, long webhookConfigId,
            long companyId, OrderByComparator<WebhookParameter> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
        sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
        sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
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
            sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(webhookConfigId);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookParameter))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookParameter> list = query.list();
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
     * Removes all the webhook parameters where webhookConfigId = &#63; and companyId =
     * &#63; from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     */
    @Override
    public void removeByWebhookConfigId(long webhookConfigId, long companyId)
    {
        for (WebhookParameter webhookParameter : findByWebhookConfigId(webhookConfigId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookParameter);
        }
    }


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and
     * companyId = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param companyId the company ID
     * @return the number of matching webhook parameters
     */
    @Override
    public int countByWebhookConfigId(long webhookConfigId, long companyId)
    {
        FinderPath finderPath = _finderPathCountByWebhookConfigId;
        Object[] finderArgs = new Object[]{webhookConfigId, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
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

    private static final String _FINDER_COLUMN_WEBHOOKCONFIGID_WEBHOOKCONFIGID_2 = "webhookParameter.webhookConfigId = ? AND ";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGID_COMPANYID_2 = "webhookParameter.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByWebhookConfigIdAndType;
    private FinderPath _finderPathWithoutPaginationFindByWebhookConfigIdAndType;
    private FinderPath _finderPathCountByWebhookConfigIdAndType;


    /**
     * Returns all the webhook parameters where webhookConfigId = &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        return findByWebhookConfigIdAndType(webhookConfigId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the webhook parameters where webhookConfigId = &#63; and
     * type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end)
    {
        return findByWebhookConfigIdAndType(webhookConfigId, type, start, end, null);
    }


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        return findByWebhookConfigIdAndType(webhookConfigId, type, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the webhook parameters where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching webhook parameters
     */
    @Override
    public List<WebhookParameter> findByWebhookConfigIdAndType(long webhookConfigId, String type, int start, int end,
            OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
    {
        type = Objects.toString(type, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByWebhookConfigIdAndType;
                finderArgs = new Object[]{webhookConfigId, type};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByWebhookConfigIdAndType;
            finderArgs = new Object[]{webhookConfigId, type, start, end, orderByComparator};
        }
        List<WebhookParameter> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookParameter>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebhookParameter webhookParameter : list)
                {
                    if ((webhookConfigId != webhookParameter.getWebhookConfigId()) || !type.equals(webhookParameter.getType()))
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
            sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_WEBHOOKCONFIGID_2);
            boolean bindType = false;
            if (type.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_3);
            }
            else
            {
                bindType = true;
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
                if (bindType)
                {
                    queryPos.add(type);
                }
                list = (List<WebhookParameter>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByWebhookConfigIdAndType_First(webhookConfigId, type, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", type=");
        sb.append(type);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the first webhook parameter in the ordered set where webhookConfigId =
     * &#63; and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigIdAndType_First(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        List<WebhookParameter> list = findByWebhookConfigIdAndType(webhookConfigId, type, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByWebhookConfigIdAndType_Last(webhookConfigId, type, orderByComparator);
        if (webhookParameter != null)
        {
            return webhookParameter;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", type=");
        sb.append(type);
        sb.append("}");
        throw new NoSuchWebhookParameterException(sb.toString());
    }


    /**
     * Returns the last webhook parameter in the ordered set where webhookConfigId = &#63;
     * and type = &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching webhook parameter, or <code>null</code> if a matching
     *         webhook parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigIdAndType_Last(long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator)
    {
        int count = countByWebhookConfigIdAndType(webhookConfigId, type);
        if (count == 0)
        {
            return null;
        }
        List<WebhookParameter> list = findByWebhookConfigIdAndType(webhookConfigId, type, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the webhook parameters before and after the current webhook parameter in
     * the ordered set where webhookConfigId = &#63; and type = &#63;.
     *
     * @param webhookParameterId the primary key of the current webhook parameter
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter[] findByWebhookConfigIdAndType_PrevAndNext(long webhookParameterId, long webhookConfigId, String type,
            OrderByComparator<WebhookParameter> orderByComparator) throws NoSuchWebhookParameterException
    {
        type = Objects.toString(type, "");
        WebhookParameter webhookParameter = findByPrimaryKey(webhookParameterId);
        Session session = null;
        try
        {
            session = openSession();
            WebhookParameter[] array = new WebhookParameterImpl[3];
            array[0] = getByWebhookConfigIdAndType_PrevAndNext(session, webhookParameter, webhookConfigId, type, orderByComparator, true);
            array[1] = webhookParameter;
            array[2] = getByWebhookConfigIdAndType_PrevAndNext(session, webhookParameter, webhookConfigId, type, orderByComparator, false);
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


    protected WebhookParameter getByWebhookConfigIdAndType_PrevAndNext(Session session, WebhookParameter webhookParameter, long webhookConfigId,
            String type, OrderByComparator<WebhookParameter> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
        sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_WEBHOOKCONFIGID_2);
        boolean bindType = false;
        if (type.isEmpty())
        {
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_3);
        }
        else
        {
            bindType = true;
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_2);
        }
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
            sb.append(WebhookParameterModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(webhookConfigId);
        if (bindType)
        {
            queryPos.add(type);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webhookParameter))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebhookParameter> list = query.list();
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
     * Removes all the webhook parameters where webhookConfigId = &#63; and type = &#63;
     * from the database.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     */
    @Override
    public void removeByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        for (WebhookParameter webhookParameter : findByWebhookConfigIdAndType(webhookConfigId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webhookParameter);
        }
    }


    /**
     * Returns the number of webhook parameters where webhookConfigId = &#63; and type =
     * &#63;.
     *
     * @param webhookConfigId the webhook config ID
     * @param type the type
     * @return the number of matching webhook parameters
     */
    @Override
    public int countByWebhookConfigIdAndType(long webhookConfigId, String type)
    {
        type = Objects.toString(type, "");
        FinderPath finderPath = _finderPathCountByWebhookConfigIdAndType;
        Object[] finderArgs = new Object[]{webhookConfigId, type};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_WEBHOOKCONFIGID_2);
            boolean bindType = false;
            if (type.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_3);
            }
            else
            {
                bindType = true;
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(webhookConfigId);
                if (bindType)
                {
                    queryPos.add(type);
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

    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_WEBHOOKCONFIGID_2 = "webhookParameter.webhookConfigId = ? AND ";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_2 = "webhookParameter.type = ?";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDTYPE_TYPE_3 = "(webhookParameter.type IS NULL OR webhookParameter.type = '')";
    private FinderPath _finderPathFetchByWebhookConfigIdAndName;
    private FinderPath _finderPathCountByWebhookConfigIdAndName;


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or throws a <code>NoSuchWebhookParameterException</code> if it
     * could not be found.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the matching webhook parameter
     * @throws NoSuchWebhookParameterException if a matching webhook parameter could not
     *             be found
     */
    @Override
    public WebhookParameter findByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByWebhookConfigIdAndName(companyId, webhookConfigId, name);
        if (webhookParameter == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("companyId=");
            sb.append(companyId);
            sb.append(", webhookConfigId=");
            sb.append(webhookConfigId);
            sb.append(", name=");
            sb.append(name);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchWebhookParameterException(sb.toString());
        }
        return webhookParameter;
    }


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the matching webhook parameter, or <code>null</code> if a matching webhook
     *         parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
    {
        return fetchByWebhookConfigIdAndName(companyId, webhookConfigId, name, true);
    }


    /**
     * Returns the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @param useFinderCache whether to use the finder cache
     * @return the matching webhook parameter, or <code>null</code> if a matching webhook
     *         parameter could not be found
     */
    @Override
    public WebhookParameter fetchByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name, boolean useFinderCache)
    {
        name = Objects.toString(name, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{companyId, webhookConfigId, name};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByWebhookConfigIdAndName, finderArgs);
        }
        if (result instanceof WebhookParameter)
        {
            WebhookParameter webhookParameter = (WebhookParameter) result;
            if ((companyId != webhookParameter.getCompanyId()) || (webhookConfigId != webhookParameter.getWebhookConfigId())
                    || !Objects.equals(name, webhookParameter.getName()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_COMPANYID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_WEBHOOKCONFIGID_2);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                queryPos.add(webhookConfigId);
                if (bindName)
                {
                    queryPos.add(name);
                }
                List<WebhookParameter> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByWebhookConfigIdAndName, finderArgs, list);
                    }
                }
                else
                {
                    WebhookParameter webhookParameter = list.get(0);
                    result = webhookParameter;
                    cacheResult(webhookParameter);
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
            return (WebhookParameter) result;
        }
    }


    /**
     * Removes the webhook parameter where companyId = &#63; and webhookConfigId = &#63;
     * and name = &#63; from the database.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the webhook parameter that was removed
     */
    @Override
    public WebhookParameter removeByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = findByWebhookConfigIdAndName(companyId, webhookConfigId, name);
        return remove(webhookParameter);
    }


    /**
     * Returns the number of webhook parameters where companyId = &#63; and
     * webhookConfigId = &#63; and name = &#63;.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook config ID
     * @param name the name
     * @return the number of matching webhook parameters
     */
    @Override
    public int countByWebhookConfigIdAndName(long companyId, long webhookConfigId, String name)
    {
        name = Objects.toString(name, "");
        FinderPath finderPath = _finderPathCountByWebhookConfigIdAndName;
        Object[] finderArgs = new Object[]{companyId, webhookConfigId, name};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_WEBHOOKPARAMETER_WHERE);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_COMPANYID_2);
            sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_WEBHOOKCONFIGID_2);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                queryPos.add(webhookConfigId);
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

    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_COMPANYID_2 = "webhookParameter.companyId = ? AND ";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_WEBHOOKCONFIGID_2 = "webhookParameter.webhookConfigId = ? AND ";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_2 = "webhookParameter.name = ?";
    private static final String _FINDER_COLUMN_WEBHOOKCONFIGIDANDNAME_NAME_3 = "(webhookParameter.name IS NULL OR webhookParameter.name = '')";


    public WebhookParameterPersistenceImpl()
    {
        setModelClass(WebhookParameter.class);
        setModelImplClass(WebhookParameterImpl.class);
        setModelPKClass(long.class);
        setTable(WebhookParameterTable.INSTANCE);
    }


    /**
     * Caches the webhook parameter in the entity cache if it is enabled.
     *
     * @param webhookParameter the webhook parameter
     */
    @Override
    public void cacheResult(WebhookParameter webhookParameter)
    {
        entityCache.putResult(WebhookParameterImpl.class, webhookParameter.getPrimaryKey(), webhookParameter);
        finderCache.putResult(_finderPathFetchByWebhookConfigIdAndName,
                new Object[]{webhookParameter.getCompanyId(), webhookParameter.getWebhookConfigId(), webhookParameter.getName()}, webhookParameter);
    }


    /**
     * Caches the webhook parameters in the entity cache if it is enabled.
     *
     * @param webhookParameters the webhook parameters
     */
    @Override
    public void cacheResult(List<WebhookParameter> webhookParameters)
    {
        for (WebhookParameter webhookParameter : webhookParameters)
        {
            if (entityCache.getResult(WebhookParameterImpl.class, webhookParameter.getPrimaryKey()) == null)
            {
                cacheResult(webhookParameter);
            }
        }
    }


    /**
     * Clears the cache for all webhook parameters.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(WebhookParameterImpl.class);
        finderCache.clearCache(WebhookParameterImpl.class);
    }


    /**
     * Clears the cache for the webhook parameter.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebhookParameter webhookParameter)
    {
        entityCache.removeResult(WebhookParameterImpl.class, webhookParameter);
    }


    @Override
    public void clearCache(List<WebhookParameter> webhookParameters)
    {
        for (WebhookParameter webhookParameter : webhookParameters)
        {
            entityCache.removeResult(WebhookParameterImpl.class, webhookParameter);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(WebhookParameterImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(WebhookParameterImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(WebhookParameterModelImpl webhookParameterModelImpl)
    {
        Object[] args = new Object[]{webhookParameterModelImpl.getCompanyId(), webhookParameterModelImpl.getWebhookConfigId(),
                webhookParameterModelImpl.getName()};
        finderCache.putResult(_finderPathCountByWebhookConfigIdAndName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByWebhookConfigIdAndName, args, webhookParameterModelImpl);
    }


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    @Override
    public WebhookParameter create(long webhookParameterId)
    {
        WebhookParameter webhookParameter = new WebhookParameterImpl();
        webhookParameter.setNew(true);
        webhookParameter.setPrimaryKey(webhookParameterId);
        webhookParameter.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webhookParameter;
    }


    /**
     * Removes the webhook parameter with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter that was removed
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter remove(long webhookParameterId) throws NoSuchWebhookParameterException
    {
        return remove((Serializable) webhookParameterId);
    }


    /**
     * Removes the webhook parameter with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the webhook parameter
     * @return the webhook parameter that was removed
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter remove(Serializable primaryKey) throws NoSuchWebhookParameterException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebhookParameter webhookParameter = (WebhookParameter) session.get(WebhookParameterImpl.class, primaryKey);
            if (webhookParameter == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebhookParameterException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webhookParameter);
        }
        catch (NoSuchWebhookParameterException noSuchEntityException)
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
    protected WebhookParameter removeImpl(WebhookParameter webhookParameter)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webhookParameter))
            {
                webhookParameter = (WebhookParameter) session.get(WebhookParameterImpl.class, webhookParameter.getPrimaryKeyObj());
            }
            if (webhookParameter != null)
            {
                session.delete(webhookParameter);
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
        if (webhookParameter != null)
        {
            clearCache(webhookParameter);
        }
        return webhookParameter;
    }


    @Override
    public WebhookParameter updateImpl(WebhookParameter webhookParameter)
    {
        boolean isNew = webhookParameter.isNew();
        if (!(webhookParameter instanceof WebhookParameterModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webhookParameter.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webhookParameter);
                throw new IllegalArgumentException("Implement ModelWrapper in webhookParameter proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom WebhookParameter implementation " + webhookParameter.getClass());
        }
        WebhookParameterModelImpl webhookParameterModelImpl = (WebhookParameterModelImpl) webhookParameter;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Date now = new Date();
        if (isNew && (webhookParameter.getCreateDate() == null))
        {
            if (serviceContext == null)
            {
                webhookParameter.setCreateDate(now);
            }
            else
            {
                webhookParameter.setCreateDate(serviceContext.getCreateDate(now));
            }
        }
        if (!webhookParameterModelImpl.hasSetModifiedDate())
        {
            if (serviceContext == null)
            {
                webhookParameter.setModifiedDate(now);
            }
            else
            {
                webhookParameter.setModifiedDate(serviceContext.getModifiedDate(now));
            }
        }
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webhookParameter);
            }
            else
            {
                webhookParameter = (WebhookParameter) session.merge(webhookParameter);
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
        entityCache.putResult(WebhookParameterImpl.class, webhookParameterModelImpl, false, true);
        cacheUniqueFindersCache(webhookParameterModelImpl);
        if (isNew)
        {
            webhookParameter.setNew(false);
        }
        webhookParameter.resetOriginalValues();
        return webhookParameter;
    }


    /**
     * Returns the webhook parameter with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter findByPrimaryKey(Serializable primaryKey) throws NoSuchWebhookParameterException
    {
        WebhookParameter webhookParameter = fetchByPrimaryKey(primaryKey);
        if (webhookParameter == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebhookParameterException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webhookParameter;
    }


    /**
     * Returns the webhook parameter with the primary key or throws a
     * <code>NoSuchWebhookParameterException</code> if it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws NoSuchWebhookParameterException if a webhook parameter with the primary key
     *             could not be found
     */
    @Override
    public WebhookParameter findByPrimaryKey(long webhookParameterId) throws NoSuchWebhookParameterException
    {
        return findByPrimaryKey((Serializable) webhookParameterId);
    }


    /**
     * Returns the webhook parameter with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter, or <code>null</code> if a webhook parameter with the
     *         primary key could not be found
     */
    @Override
    public WebhookParameter fetchByPrimaryKey(long webhookParameterId)
    {
        return fetchByPrimaryKey((Serializable) webhookParameterId);
    }


    /**
     * Returns all the webhook parameters.
     *
     * @return the webhook parameters
     */
    @Override
    public List<WebhookParameter> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of webhook parameters
     */
    @Override
    public List<WebhookParameter> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of webhook parameters
     */
    @Override
    public List<WebhookParameter> findAll(int start, int end, OrderByComparator<WebhookParameter> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the webhook parameters.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of webhook parameters
     */
    @Override
    public List<WebhookParameter> findAll(int start, int end, OrderByComparator<WebhookParameter> orderByComparator, boolean useFinderCache)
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
        List<WebhookParameter> list = null;
        if (useFinderCache)
        {
            list = (List<WebhookParameter>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBHOOKPARAMETER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBHOOKPARAMETER;
                sql = sql.concat(WebhookParameterModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebhookParameter>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the webhook parameters from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebhookParameter webhookParameter : findAll())
        {
            remove(webhookParameter);
        }
    }


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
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
                Query query = session.createQuery(_SQL_COUNT_WEBHOOKPARAMETER);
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
        return "webhookParameterId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBHOOKPARAMETER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebhookParameterModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the webhook parameter persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new WebhookParameterModelArgumentsResolver(),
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
        _finderPathWithPaginationFindByWebhookConfigId = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByWebhookConfigId", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"webhookConfigId", "companyId"}, true);
        _finderPathWithoutPaginationFindByWebhookConfigId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByWebhookConfigId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"webhookConfigId", "companyId"}, true);
        _finderPathCountByWebhookConfigId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByWebhookConfigId",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"webhookConfigId", "companyId"}, false);
        _finderPathWithPaginationFindByWebhookConfigIdAndType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByWebhookConfigIdAndType", new String[]{Long.class.getName(), String.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"webhookConfigId", "type"}, true);
        _finderPathWithoutPaginationFindByWebhookConfigIdAndType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByWebhookConfigIdAndType", new String[]{Long.class.getName(), String.class.getName()}, new String[]{"webhookConfigId", "type"},
                true);
        _finderPathCountByWebhookConfigIdAndType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByWebhookConfigIdAndType",
                new String[]{Long.class.getName(), String.class.getName()}, new String[]{"webhookConfigId", "type"}, false);
        _finderPathFetchByWebhookConfigIdAndName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByWebhookConfigIdAndName",
                new String[]{Long.class.getName(), Long.class.getName(), String.class.getName()},
                new String[]{"companyId", "webhookConfigId", "name"}, true);
        _finderPathCountByWebhookConfigIdAndName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByWebhookConfigIdAndName",
                new String[]{Long.class.getName(), Long.class.getName(), String.class.getName()},
                new String[]{"companyId", "webhookConfigId", "name"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(WebhookParameterImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_WEBHOOKPARAMETER = "SELECT webhookParameter FROM WebhookParameter webhookParameter";
    private static final String _SQL_SELECT_WEBHOOKPARAMETER_WHERE = "SELECT webhookParameter FROM WebhookParameter webhookParameter WHERE ";
    private static final String _SQL_COUNT_WEBHOOKPARAMETER = "SELECT COUNT(webhookParameter) FROM WebhookParameter webhookParameter";
    private static final String _SQL_COUNT_WEBHOOKPARAMETER_WHERE = "SELECT COUNT(webhookParameter) FROM WebhookParameter webhookParameter WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webhookParameter.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebhookParameter exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebhookParameter exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebhookParameterPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebhookParameterModelArgumentsResolver implements ArgumentsResolver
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
            WebhookParameterModelImpl webhookParameterModelImpl = (WebhookParameterModelImpl) baseModel;
            long columnBitmask = webhookParameterModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webhookParameterModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webhookParameterModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webhookParameterModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebhookParameterImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebhookParameterTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebhookParameterModelImpl webhookParameterModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webhookParameterModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webhookParameterModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}