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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException;
import com.alepo.se.crm.billing.model.InstalmentCharge;
import com.alepo.se.crm.billing.model.InstalmentChargeTable;
import com.alepo.se.crm.billing.model.impl.InstalmentChargeImpl;
import com.alepo.se.crm.billing.model.impl.InstalmentChargeModelImpl;
import com.alepo.se.crm.billing.service.persistence.InstalmentChargePersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the instalment charge service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InstalmentChargePersistence.class, BasePersistence.class})
public class InstalmentChargePersistenceImpl extends BasePersistenceImpl<InstalmentCharge> implements InstalmentChargePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InstalmentChargeUtil</code> to access the instalment charge persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InstalmentChargeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByBalanceSetupFee;
    private FinderPath _finderPathWithoutPaginationFindByBalanceSetupFee;
    private FinderPath _finderPathCountByBalanceSetupFee;


    /**
     * Returns all the instalment charges where userIndex = &#63; and productIndex = &#63;
     * and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @return the matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId)
    {
        return findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            int start, int end)
    {
        return findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            int start, int end, OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBalanceSetupFee;
                finderArgs = new Object[]{userIndex, productIndex, serviceOptionIndex, chargeType, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBalanceSetupFee;
            finderArgs = new Object[]{userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end, orderByComparator};
        }
        List<InstalmentCharge> list = null;
        if (useFinderCache)
        {
            list = (List<InstalmentCharge>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InstalmentCharge instalmentCharge : list)
                {
                    if (!Objects.equals(userIndex, instalmentCharge.getUserIndex())
                            || !Objects.equals(productIndex, instalmentCharge.getProductIndex())
                            || !Objects.equals(serviceOptionIndex, instalmentCharge.getServiceOptionIndex())
                            || (chargeType != instalmentCharge.getChargeType()) || (companyId != instalmentCharge.getCompanyId()))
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
                sb = new StringBundler(7 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(7);
            }
            sb.append(_SQL_SELECT_INSTALMENTCHARGE_WHERE);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_PRODUCTINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_CHARGETYPE_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InstalmentChargeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex.longValue());
                queryPos.add(productIndex.longValue());
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(chargeType);
                queryPos.add(companyId);
                list = (List<InstalmentCharge>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    @Override
    public InstalmentCharge findByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = fetchByBalanceSetupFee_First(userIndex, productIndex, serviceOptionIndex, chargeType, companyId,
                orderByComparator);
        if (instalmentCharge != null)
        {
            return instalmentCharge;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", productIndex=");
        sb.append(productIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", chargeType=");
        sb.append(chargeType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInstalmentChargeException(sb.toString());
    }


    /**
     * Returns the first instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    @Override
    public InstalmentCharge fetchByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator)
    {
        List<InstalmentCharge> list = findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    @Override
    public InstalmentCharge findByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = fetchByBalanceSetupFee_Last(userIndex, productIndex, serviceOptionIndex, chargeType, companyId,
                orderByComparator);
        if (instalmentCharge != null)
        {
            return instalmentCharge;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", productIndex=");
        sb.append(productIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", chargeType=");
        sb.append(chargeType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInstalmentChargeException(sb.toString());
    }


    /**
     * Returns the last instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    @Override
    public InstalmentCharge fetchByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator)
    {
        int count = countByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InstalmentCharge> list = findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the instalment charges before and after the current instalment charge in
     * the ordered set where userIndex = &#63; and productIndex = &#63; and
     * serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param instalmentChargeIndex the primary key of the current instalment charge
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge[] findByBalanceSetupFee_PrevAndNext(long instalmentChargeIndex, Long userIndex, Long productIndex,
            Long serviceOptionIndex, int chargeType, long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = findByPrimaryKey(instalmentChargeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InstalmentCharge[] array = new InstalmentChargeImpl[3];
            array[0] = getByBalanceSetupFee_PrevAndNext(session, instalmentCharge, userIndex, productIndex, serviceOptionIndex, chargeType, companyId,
                    orderByComparator, true);
            array[1] = instalmentCharge;
            array[2] = getByBalanceSetupFee_PrevAndNext(session, instalmentCharge, userIndex, productIndex, serviceOptionIndex, chargeType, companyId,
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


    protected InstalmentCharge getByBalanceSetupFee_PrevAndNext(Session session, InstalmentCharge instalmentCharge, Long userIndex, Long productIndex,
            Long serviceOptionIndex, int chargeType, long companyId, OrderByComparator<InstalmentCharge> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    8 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(7);
        }
        sb.append(_SQL_SELECT_INSTALMENTCHARGE_WHERE);
        sb.append(_FINDER_COLUMN_BALANCESETUPFEE_USERINDEX_2);
        sb.append(_FINDER_COLUMN_BALANCESETUPFEE_PRODUCTINDEX_2);
        sb.append(_FINDER_COLUMN_BALANCESETUPFEE_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_BALANCESETUPFEE_CHARGETYPE_2);
        sb.append(_FINDER_COLUMN_BALANCESETUPFEE_COMPANYID_2);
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
            sb.append(InstalmentChargeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex.longValue());
        queryPos.add(productIndex.longValue());
        queryPos.add(serviceOptionIndex.longValue());
        queryPos.add(chargeType);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(instalmentCharge))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InstalmentCharge> list = query.list();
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
     * Removes all the instalment charges where userIndex = &#63; and productIndex = &#63;
     * and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63; from
     * the database.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     */
    @Override
    public void removeByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId)
    {
        for (InstalmentCharge instalmentCharge : findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(instalmentCharge);
        }
    }


    /**
     * Returns the number of instalment charges where userIndex = &#63; and productIndex =
     * &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @return the number of matching instalment charges
     */
    @Override
    public int countByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBalanceSetupFee;
        Object[] finderArgs = new Object[]{userIndex, productIndex, serviceOptionIndex, chargeType, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_COUNT_INSTALMENTCHARGE_WHERE);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_PRODUCTINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_CHARGETYPE_2);
            sb.append(_FINDER_COLUMN_BALANCESETUPFEE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex.longValue());
                queryPos.add(productIndex.longValue());
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(chargeType);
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

    private static final String _FINDER_COLUMN_BALANCESETUPFEE_USERINDEX_2 = "instalmentCharge.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_BALANCESETUPFEE_PRODUCTINDEX_2 = "instalmentCharge.productIndex = ? AND ";
    private static final String _FINDER_COLUMN_BALANCESETUPFEE_SERVICEOPTIONINDEX_2 = "instalmentCharge.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_BALANCESETUPFEE_CHARGETYPE_2 = "instalmentCharge.chargeType = ? AND ";
    private static final String _FINDER_COLUMN_BALANCESETUPFEE_COMPANYID_2 = "instalmentCharge.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByCompanyId(long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching instalment charges
     */
    @Override
    public List<InstalmentCharge> findByCompanyId(long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator,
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
        List<InstalmentCharge> list = null;
        if (useFinderCache)
        {
            list = (List<InstalmentCharge>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InstalmentCharge instalmentCharge : list)
                {
                    if (companyId != instalmentCharge.getCompanyId())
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
            sb.append(_SQL_SELECT_INSTALMENTCHARGE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InstalmentChargeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InstalmentCharge>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    @Override
    public InstalmentCharge findByCompanyId_First(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = fetchByCompanyId_First(companyId, orderByComparator);
        if (instalmentCharge != null)
        {
            return instalmentCharge;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInstalmentChargeException(sb.toString());
    }


    /**
     * Returns the first instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    @Override
    public InstalmentCharge fetchByCompanyId_First(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        List<InstalmentCharge> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    @Override
    public InstalmentCharge findByCompanyId_Last(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = fetchByCompanyId_Last(companyId, orderByComparator);
        if (instalmentCharge != null)
        {
            return instalmentCharge;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInstalmentChargeException(sb.toString());
    }


    /**
     * Returns the last instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    @Override
    public InstalmentCharge fetchByCompanyId_Last(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InstalmentCharge> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the instalment charges before and after the current instalment charge in
     * the ordered set where companyId = &#63;.
     *
     * @param instalmentChargeIndex the primary key of the current instalment charge
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge[] findByCompanyId_PrevAndNext(long instalmentChargeIndex, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = findByPrimaryKey(instalmentChargeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InstalmentCharge[] array = new InstalmentChargeImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, instalmentCharge, companyId, orderByComparator, true);
            array[1] = instalmentCharge;
            array[2] = getByCompanyId_PrevAndNext(session, instalmentCharge, companyId, orderByComparator, false);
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


    protected InstalmentCharge getByCompanyId_PrevAndNext(Session session, InstalmentCharge instalmentCharge, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INSTALMENTCHARGE_WHERE);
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
            sb.append(InstalmentChargeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(instalmentCharge))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InstalmentCharge> list = query.list();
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
     * Removes all the instalment charges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InstalmentCharge instalmentCharge : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(instalmentCharge);
        }
    }


    /**
     * Returns the number of instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching instalment charges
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
            sb.append(_SQL_COUNT_INSTALMENTCHARGE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "instalmentCharge.companyId = ?";


    public InstalmentChargePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("instalmentChargeIndex", "InstalmentChargeIndex");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("serviceIndex", "ServiceIndex");
        dbColumnNames.put("billed", "Billed");
        dbColumnNames.put("charge", "Charge");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("chargeDate", "ChargeDate");
        dbColumnNames.put("billDate", "BillDate");
        dbColumnNames.put("productIndex", "ProductIndex");
        dbColumnNames.put("chargeType", "ChargeType");
        setDBColumnNames(dbColumnNames);
        setModelClass(InstalmentCharge.class);
        setModelImplClass(InstalmentChargeImpl.class);
        setModelPKClass(long.class);
        setTable(InstalmentChargeTable.INSTANCE);
    }


    /**
     * Caches the instalment charge in the entity cache if it is enabled.
     *
     * @param instalmentCharge the instalment charge
     */
    @Override
    public void cacheResult(InstalmentCharge instalmentCharge)
    {
        dummyEntityCache.putResult(InstalmentChargeImpl.class, instalmentCharge.getPrimaryKey(), instalmentCharge);
    }


    /**
     * Caches the instalment charges in the entity cache if it is enabled.
     *
     * @param instalmentCharges the instalment charges
     */
    @Override
    public void cacheResult(List<InstalmentCharge> instalmentCharges)
    {
        for (InstalmentCharge instalmentCharge : instalmentCharges)
        {
            if (dummyEntityCache.getResult(InstalmentChargeImpl.class, instalmentCharge.getPrimaryKey()) == null)
            {
                cacheResult(instalmentCharge);
            }
        }
    }


    /**
     * Clears the cache for all instalment charges.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InstalmentChargeImpl.class);
        dummyFinderCache.clearCache(InstalmentChargeImpl.class);
    }


    /**
     * Clears the cache for the instalment charge.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InstalmentCharge instalmentCharge)
    {
        dummyEntityCache.removeResult(InstalmentChargeImpl.class, instalmentCharge);
    }


    @Override
    public void clearCache(List<InstalmentCharge> instalmentCharges)
    {
        for (InstalmentCharge instalmentCharge : instalmentCharges)
        {
            dummyEntityCache.removeResult(InstalmentChargeImpl.class, instalmentCharge);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InstalmentChargeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InstalmentChargeImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new instalment charge with the primary key. Does not add the instalment
     * charge to the database.
     *
     * @param instalmentChargeIndex the primary key for the new instalment charge
     * @return the new instalment charge
     */
    @Override
    public InstalmentCharge create(long instalmentChargeIndex)
    {
        InstalmentCharge instalmentCharge = new InstalmentChargeImpl();
        instalmentCharge.setNew(true);
        instalmentCharge.setPrimaryKey(instalmentChargeIndex);
        instalmentCharge.setCompanyId(CompanyThreadLocal.getCompanyId());
        return instalmentCharge;
    }


    /**
     * Removes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge remove(long instalmentChargeIndex) throws NoSuchInstalmentChargeException
    {
        return remove((Serializable) instalmentChargeIndex);
    }


    /**
     * Removes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge remove(Serializable primaryKey) throws NoSuchInstalmentChargeException
    {
        Session session = null;
        try
        {
            session = openSession();
            InstalmentCharge instalmentCharge = (InstalmentCharge) session.get(InstalmentChargeImpl.class, primaryKey);
            if (instalmentCharge == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInstalmentChargeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(instalmentCharge);
        }
        catch (NoSuchInstalmentChargeException noSuchEntityException)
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
    protected InstalmentCharge removeImpl(InstalmentCharge instalmentCharge)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(instalmentCharge))
            {
                instalmentCharge = (InstalmentCharge) session.get(InstalmentChargeImpl.class, instalmentCharge.getPrimaryKeyObj());
            }
            if (instalmentCharge != null)
            {
                session.delete(instalmentCharge);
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
        if (instalmentCharge != null)
        {
            clearCache(instalmentCharge);
        }
        return instalmentCharge;
    }


    @Override
    public InstalmentCharge updateImpl(InstalmentCharge instalmentCharge)
    {
        boolean isNew = instalmentCharge.isNew();
        if (!(instalmentCharge instanceof InstalmentChargeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(instalmentCharge.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(instalmentCharge);
                throw new IllegalArgumentException("Implement ModelWrapper in instalmentCharge proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom InstalmentCharge implementation " + instalmentCharge.getClass());
        }
        InstalmentChargeModelImpl instalmentChargeModelImpl = (InstalmentChargeModelImpl) instalmentCharge;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(instalmentCharge);
            }
            else
            {
                instalmentCharge = (InstalmentCharge) session.merge(instalmentCharge);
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
        dummyEntityCache.putResult(InstalmentChargeImpl.class, instalmentChargeModelImpl, false, true);
        if (isNew)
        {
            instalmentCharge.setNew(false);
        }
        instalmentCharge.resetOriginalValues();
        return instalmentCharge;
    }


    /**
     * Returns the instalment charge with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the instalment charge
     * @return the instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge findByPrimaryKey(Serializable primaryKey) throws NoSuchInstalmentChargeException
    {
        InstalmentCharge instalmentCharge = fetchByPrimaryKey(primaryKey);
        if (instalmentCharge == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInstalmentChargeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return instalmentCharge;
    }


    /**
     * Returns the instalment charge with the primary key or throws a
     * <code>NoSuchInstalmentChargeException</code> if it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    @Override
    public InstalmentCharge findByPrimaryKey(long instalmentChargeIndex) throws NoSuchInstalmentChargeException
    {
        return findByPrimaryKey((Serializable) instalmentChargeIndex);
    }


    /**
     * Returns the instalment charge with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge, or <code>null</code> if a instalment charge with the
     *         primary key could not be found
     */
    @Override
    public InstalmentCharge fetchByPrimaryKey(long instalmentChargeIndex)
    {
        return fetchByPrimaryKey((Serializable) instalmentChargeIndex);
    }


    /**
     * Returns all the instalment charges.
     *
     * @return the instalment charges
     */
    @Override
    public List<InstalmentCharge> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of instalment charges
     */
    @Override
    public List<InstalmentCharge> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of instalment charges
     */
    @Override
    public List<InstalmentCharge> findAll(int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of instalment charges
     */
    @Override
    public List<InstalmentCharge> findAll(int start, int end, OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache)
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
        List<InstalmentCharge> list = null;
        if (useFinderCache)
        {
            list = (List<InstalmentCharge>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INSTALMENTCHARGE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INSTALMENTCHARGE;
                sql = sql.concat(InstalmentChargeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InstalmentCharge>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the instalment charges from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InstalmentCharge instalmentCharge : findAll())
        {
            remove(instalmentCharge);
        }
    }


    /**
     * Returns the number of instalment charges.
     *
     * @return the number of instalment charges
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
                Query query = session.createQuery(_SQL_COUNT_INSTALMENTCHARGE);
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
        return "InstalmentChargeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INSTALMENTCHARGE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InstalmentChargeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the instalment charge persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new InstalmentChargeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByBalanceSetupFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBalanceSetupFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "ProductIndex", "ServiceOptionIndex", "ChargeType", "companyId"}, true);
        _finderPathWithoutPaginationFindByBalanceSetupFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByBalanceSetupFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "ProductIndex", "ServiceOptionIndex", "ChargeType", "companyId"}, true);
        _finderPathCountByBalanceSetupFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBalanceSetupFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "ProductIndex", "ServiceOptionIndex", "ChargeType", "companyId"}, false);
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
        dummyEntityCache.removeCache(InstalmentChargeImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_INSTALMENTCHARGE = "SELECT instalmentCharge FROM InstalmentCharge instalmentCharge";
    private static final String _SQL_SELECT_INSTALMENTCHARGE_WHERE = "SELECT instalmentCharge FROM InstalmentCharge instalmentCharge WHERE ";
    private static final String _SQL_COUNT_INSTALMENTCHARGE = "SELECT COUNT(instalmentCharge) FROM InstalmentCharge instalmentCharge";
    private static final String _SQL_COUNT_INSTALMENTCHARGE_WHERE = "SELECT COUNT(instalmentCharge) FROM InstalmentCharge instalmentCharge WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "instalmentCharge.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InstalmentCharge exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InstalmentCharge exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InstalmentChargePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"instalmentChargeIndex", "serviceOptionIndex", "serviceIndex",
            "billed", "charge", "userIndex", "chargeDate", "billDate", "productIndex", "chargeType"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InstalmentChargeModelArgumentsResolver implements ArgumentsResolver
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
            InstalmentChargeModelImpl instalmentChargeModelImpl = (InstalmentChargeModelImpl) baseModel;
            long columnBitmask = instalmentChargeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(instalmentChargeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= instalmentChargeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(instalmentChargeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InstalmentChargeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InstalmentChargeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InstalmentChargeModelImpl instalmentChargeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = instalmentChargeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = instalmentChargeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}