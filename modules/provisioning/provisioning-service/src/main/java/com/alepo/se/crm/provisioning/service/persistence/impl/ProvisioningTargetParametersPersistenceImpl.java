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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetParametersException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParameters;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetParametersTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetParametersModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningTargetParametersPersistence;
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
 * The persistence implementation for the provisioning target parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningTargetParametersPersistence.class, BasePersistence.class})
public class ProvisioningTargetParametersPersistenceImpl extends BasePersistenceImpl<ProvisioningTargetParameters>
        implements
            ProvisioningTargetParametersPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningTargetParametersUtil</code> to access the provisioning target
     * parameters persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningTargetParametersImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByProvisioningTargetIndex;
    private FinderPath _finderPathWithoutPaginationFindByProvisioningTargetIndex;
    private FinderPath _finderPathCountByProvisioningTargetIndex;


    /**
     * Returns all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByProvisioningTargetIndex;
                finderArgs = new Object[]{provisioningTargetIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByProvisioningTargetIndex;
            finderArgs = new Object[]{provisioningTargetIndex, companyId, start, end, orderByComparator};
        }
        List<ProvisioningTargetParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargetParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTargetParameters provisioningTargetParameters : list)
                {
                    if ((provisioningTargetIndex != provisioningTargetParameters.getProvisioningTargetIndex())
                            || (companyId != provisioningTargetParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_PROVISIONINGTARGETPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTargetParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
                queryPos.add(companyId);
                list = (List<ProvisioningTargetParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters findByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator) throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = fetchByProvisioningTargetIndex_First(provisioningTargetIndex, companyId,
                orderByComparator);
        if (provisioningTargetParameters != null)
        {
            return provisioningTargetParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTargetParametersException(sb.toString());
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters, or <code>null</code> if
     *         a matching provisioning target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        List<ProvisioningTargetParameters> list = findByProvisioningTargetIndex(provisioningTargetIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters findByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator) throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = fetchByProvisioningTargetIndex_Last(provisioningTargetIndex, companyId,
                orderByComparator);
        if (provisioningTargetParameters != null)
        {
            return provisioningTargetParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTargetParametersException(sb.toString());
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters, or <code>null</code> if a
     *         matching provisioning target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        int count = countByProvisioningTargetIndex(provisioningTargetIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTargetParameters> list = findByProvisioningTargetIndex(provisioningTargetIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning target parameterses before and after the current
     * provisioning target parameters in the ordered set where provisioningTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param targetParameterIndex the primary key of the current provisioning target
     *            parameters
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters[] findByProvisioningTargetIndex_PrevAndNext(long targetParameterIndex, long provisioningTargetIndex,
            long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator) throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = findByPrimaryKey(targetParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargetParameters[] array = new ProvisioningTargetParametersImpl[3];
            array[0] = getByProvisioningTargetIndex_PrevAndNext(session, provisioningTargetParameters, provisioningTargetIndex, companyId,
                    orderByComparator, true);
            array[1] = provisioningTargetParameters;
            array[2] = getByProvisioningTargetIndex_PrevAndNext(session, provisioningTargetParameters, provisioningTargetIndex, companyId,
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


    protected ProvisioningTargetParameters getByProvisioningTargetIndex_PrevAndNext(Session session,
            ProvisioningTargetParameters provisioningTargetParameters, long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTARGETPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
        sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_COMPANYID_2);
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
            sb.append(ProvisioningTargetParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(provisioningTargetIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTargetParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTargetParameters> list = query.list();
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
     * Removes all the provisioning target parameterses where provisioningTargetIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     */
    @Override
    public void removeByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        for (ProvisioningTargetParameters provisioningTargetParameters : findByProvisioningTargetIndex(provisioningTargetIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTargetParameters);
        }
    }


    /**
     * Returns the number of provisioning target parameterses where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
     */
    @Override
    public int countByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByProvisioningTargetIndex;
        Object[] finderArgs = new Object[]{provisioningTargetIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PROVISIONINGTARGETPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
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

    private static final String _FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2 = "provisioningTargetParameters.provisioningTargetIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTARGETINDEX_COMPANYID_2 = "provisioningTargetParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning target parameterses where companyId =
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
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
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses where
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
     * include the default ORDER BY logic from
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean useFinderCache)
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
        List<ProvisioningTargetParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargetParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTargetParameters provisioningTargetParameters : list)
                {
                    if (companyId != provisioningTargetParameters.getCompanyId())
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
            sb.append(_SQL_SELECT_PROVISIONINGTARGETPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTargetParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ProvisioningTargetParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters findByCompanyId_First(long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = fetchByCompanyId_First(companyId, orderByComparator);
        if (provisioningTargetParameters != null)
        {
            return provisioningTargetParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTargetParametersException(sb.toString());
    }


    /**
     * Returns the first provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning target parameters, or <code>null</code> if
     *         a matching provisioning target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        List<ProvisioningTargetParameters> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a matching provisioning
     *             target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
            throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = fetchByCompanyId_Last(companyId, orderByComparator);
        if (provisioningTargetParameters != null)
        {
            return provisioningTargetParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTargetParametersException(sb.toString());
    }


    /**
     * Returns the last provisioning target parameters in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning target parameters, or <code>null</code> if a
     *         matching provisioning target parameters could not be found
     */
    @Override
    public ProvisioningTargetParameters fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTargetParameters> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning target parameterses before and after the current
     * provisioning target parameters in the ordered set where companyId = &#63;.
     *
     * @param targetParameterIndex the primary key of the current provisioning target
     *            parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters[] findByCompanyId_PrevAndNext(long targetParameterIndex, long companyId,
            OrderByComparator<ProvisioningTargetParameters> orderByComparator) throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = findByPrimaryKey(targetParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargetParameters[] array = new ProvisioningTargetParametersImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, provisioningTargetParameters, companyId, orderByComparator, true);
            array[1] = provisioningTargetParameters;
            array[2] = getByCompanyId_PrevAndNext(session, provisioningTargetParameters, companyId, orderByComparator, false);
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


    protected ProvisioningTargetParameters getByCompanyId_PrevAndNext(Session session, ProvisioningTargetParameters provisioningTargetParameters,
            long companyId, OrderByComparator<ProvisioningTargetParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTARGETPARAMETERS_WHERE);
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
            sb.append(ProvisioningTargetParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTargetParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTargetParameters> list = query.list();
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
     * Removes all the provisioning target parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ProvisioningTargetParameters provisioningTargetParameters : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTargetParameters);
        }
    }


    /**
     * Returns the number of provisioning target parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning target parameterses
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
            sb.append(_SQL_COUNT_PROVISIONINGTARGETPARAMETERS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "provisioningTargetParameters.companyId = ?";


    public ProvisioningTargetParametersPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("parameterDescription", "description");
        setDBColumnNames(dbColumnNames);
        setModelClass(ProvisioningTargetParameters.class);
        setModelImplClass(ProvisioningTargetParametersImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningTargetParametersTable.INSTANCE);
    }


    /**
     * Caches the provisioning target parameters in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameters the provisioning target parameters
     */
    @Override
    public void cacheResult(ProvisioningTargetParameters provisioningTargetParameters)
    {
        entityCache.putResult(ProvisioningTargetParametersImpl.class, provisioningTargetParameters.getPrimaryKey(), provisioningTargetParameters);
    }


    /**
     * Caches the provisioning target parameterses in the entity cache if it is enabled.
     *
     * @param provisioningTargetParameterses the provisioning target parameterses
     */
    @Override
    public void cacheResult(List<ProvisioningTargetParameters> provisioningTargetParameterses)
    {
        for (ProvisioningTargetParameters provisioningTargetParameters : provisioningTargetParameterses)
        {
            if (entityCache.getResult(ProvisioningTargetParametersImpl.class, provisioningTargetParameters.getPrimaryKey()) == null)
            {
                cacheResult(provisioningTargetParameters);
            }
        }
    }


    /**
     * Clears the cache for all provisioning target parameterses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ProvisioningTargetParametersImpl.class);
        finderCache.clearCache(ProvisioningTargetParametersImpl.class);
    }


    /**
     * Clears the cache for the provisioning target parameters.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningTargetParameters provisioningTargetParameters)
    {
        entityCache.removeResult(ProvisioningTargetParametersImpl.class, provisioningTargetParameters);
    }


    @Override
    public void clearCache(List<ProvisioningTargetParameters> provisioningTargetParameterses)
    {
        for (ProvisioningTargetParameters provisioningTargetParameters : provisioningTargetParameterses)
        {
            entityCache.removeResult(ProvisioningTargetParametersImpl.class, provisioningTargetParameters);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ProvisioningTargetParametersImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ProvisioningTargetParametersImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new provisioning target parameters with the primary key. Does not add the
     * provisioning target parameters to the database.
     *
     * @param targetParameterIndex the primary key for the new provisioning target
     *            parameters
     * @return the new provisioning target parameters
     */
    @Override
    public ProvisioningTargetParameters create(long targetParameterIndex)
    {
        ProvisioningTargetParameters provisioningTargetParameters = new ProvisioningTargetParametersImpl();
        provisioningTargetParameters.setNew(true);
        provisioningTargetParameters.setPrimaryKey(targetParameterIndex);
        provisioningTargetParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningTargetParameters;
    }


    /**
     * Removes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters remove(long targetParameterIndex) throws NoSuchProvisioningTargetParametersException
    {
        return remove((Serializable) targetParameterIndex);
    }


    /**
     * Removes the provisioning target parameters with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning target parameters
     * @return the provisioning target parameters that was removed
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters remove(Serializable primaryKey) throws NoSuchProvisioningTargetParametersException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargetParameters provisioningTargetParameters = (ProvisioningTargetParameters) session
                    .get(ProvisioningTargetParametersImpl.class, primaryKey);
            if (provisioningTargetParameters == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningTargetParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningTargetParameters);
        }
        catch (NoSuchProvisioningTargetParametersException noSuchEntityException)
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
    protected ProvisioningTargetParameters removeImpl(ProvisioningTargetParameters provisioningTargetParameters)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningTargetParameters))
            {
                provisioningTargetParameters = (ProvisioningTargetParameters) session.get(ProvisioningTargetParametersImpl.class,
                        provisioningTargetParameters.getPrimaryKeyObj());
            }
            if (provisioningTargetParameters != null)
            {
                session.delete(provisioningTargetParameters);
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
        if (provisioningTargetParameters != null)
        {
            clearCache(provisioningTargetParameters);
        }
        return provisioningTargetParameters;
    }


    @Override
    public ProvisioningTargetParameters updateImpl(ProvisioningTargetParameters provisioningTargetParameters)
    {
        boolean isNew = provisioningTargetParameters.isNew();
        if (!(provisioningTargetParameters instanceof ProvisioningTargetParametersModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningTargetParameters.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningTargetParameters);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningTargetParameters proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ProvisioningTargetParameters implementation " + provisioningTargetParameters.getClass());
        }
        ProvisioningTargetParametersModelImpl provisioningTargetParametersModelImpl = (ProvisioningTargetParametersModelImpl) provisioningTargetParameters;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningTargetParameters);
            }
            else
            {
                provisioningTargetParameters = (ProvisioningTargetParameters) session.merge(provisioningTargetParameters);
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
        entityCache.putResult(ProvisioningTargetParametersImpl.class, provisioningTargetParametersModelImpl, false, true);
        if (isNew)
        {
            provisioningTargetParameters.setNew(false);
        }
        provisioningTargetParameters.resetOriginalValues();
        return provisioningTargetParameters;
    }


    /**
     * Returns the provisioning target parameters with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningTargetParametersException
    {
        ProvisioningTargetParameters provisioningTargetParameters = fetchByPrimaryKey(primaryKey);
        if (provisioningTargetParameters == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningTargetParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningTargetParameters;
    }


    /**
     * Returns the provisioning target parameters with the primary key or throws a
     * <code>NoSuchProvisioningTargetParametersException</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters
     * @throws NoSuchProvisioningTargetParametersException if a provisioning target
     *             parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters findByPrimaryKey(long targetParameterIndex) throws NoSuchProvisioningTargetParametersException
    {
        return findByPrimaryKey((Serializable) targetParameterIndex);
    }


    /**
     * Returns the provisioning target parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param targetParameterIndex the primary key of the provisioning target parameters
     * @return the provisioning target parameters, or <code>null</code> if a provisioning
     *         target parameters with the primary key could not be found
     */
    @Override
    public ProvisioningTargetParameters fetchByPrimaryKey(long targetParameterIndex)
    {
        return fetchByPrimaryKey((Serializable) targetParameterIndex);
    }


    /**
     * Returns all the provisioning target parameterses.
     *
     * @return the provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning target parameterses.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @return the range of provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findAll(int start, int end, OrderByComparator<ProvisioningTargetParameters> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning target parameterses.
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
     * <code>ProvisioningTargetParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning target parameterses
     * @param end the upper bound of the range of provisioning target parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning target parameterses
     */
    @Override
    public List<ProvisioningTargetParameters> findAll(int start, int end, OrderByComparator<ProvisioningTargetParameters> orderByComparator,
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
        List<ProvisioningTargetParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargetParameters>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGTARGETPARAMETERS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGTARGETPARAMETERS;
                sql = sql.concat(ProvisioningTargetParametersModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningTargetParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the provisioning target parameterses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningTargetParameters provisioningTargetParameters : findAll())
        {
            remove(provisioningTargetParameters);
        }
    }


    /**
     * Returns the number of provisioning target parameterses.
     *
     * @return the number of provisioning target parameterses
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
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGTARGETPARAMETERS);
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
        return "targetParameterIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGTARGETPARAMETERS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningTargetParametersModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning target parameters persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ProvisioningTargetParametersModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByProvisioningTargetIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByProvisioningTargetIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"provisioningTargetIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByProvisioningTargetIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByProvisioningTargetIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningTargetIndex", "companyId"}, true);
        _finderPathCountByProvisioningTargetIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByProvisioningTargetIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"provisioningTargetIndex", "companyId"}, false);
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
        entityCache.removeCache(ProvisioningTargetParametersImpl.class.getName());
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
    private static final String _SQL_SELECT_PROVISIONINGTARGETPARAMETERS = "SELECT provisioningTargetParameters FROM ProvisioningTargetParameters provisioningTargetParameters";
    private static final String _SQL_SELECT_PROVISIONINGTARGETPARAMETERS_WHERE = "SELECT provisioningTargetParameters FROM ProvisioningTargetParameters provisioningTargetParameters WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGTARGETPARAMETERS = "SELECT COUNT(provisioningTargetParameters) FROM ProvisioningTargetParameters provisioningTargetParameters";
    private static final String _SQL_COUNT_PROVISIONINGTARGETPARAMETERS_WHERE = "SELECT COUNT(provisioningTargetParameters) FROM ProvisioningTargetParameters provisioningTargetParameters WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningTargetParameters.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningTargetParameters exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningTargetParameters exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningTargetParametersPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"parameterDescription"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningTargetParametersModelArgumentsResolver implements ArgumentsResolver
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
            ProvisioningTargetParametersModelImpl provisioningTargetParametersModelImpl = (ProvisioningTargetParametersModelImpl) baseModel;
            long columnBitmask = provisioningTargetParametersModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningTargetParametersModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningTargetParametersModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningTargetParametersModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningTargetParametersImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningTargetParametersTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningTargetParametersModelImpl provisioningTargetParametersModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningTargetParametersModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningTargetParametersModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}