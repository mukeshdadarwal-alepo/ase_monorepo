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
package com.alepo.se.crm.archive.service.persistence.impl;

import com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException;
import com.alepo.se.crm.archive.model.SubscriberDetailHistory;
import com.alepo.se.crm.archive.model.SubscriberDetailHistoryTable;
import com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryImpl;
import com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryModelImpl;
import com.alepo.se.crm.archive.service.persistence.SubscriberDetailHistoryPersistence;
import com.alepo.se.crm.archive.service.persistence.impl.constants.deletedhistoryPersistenceConstants;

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

import java.util.Arrays;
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
 * The persistence implementation for the subscriber detail history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberDetailHistoryPersistence.class, BasePersistence.class})
public class SubscriberDetailHistoryPersistenceImpl extends BasePersistenceImpl<SubscriberDetailHistory> implements SubscriberDetailHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberDetailHistoryUtil</code> to access the subscriber detail history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberDetailHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber detail histories where companyId = &#63;.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of matching subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories where companyId =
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberDetailHistory> orderByComparator, boolean useFinderCache)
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
        List<SubscriberDetailHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetailHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberDetailHistory subscriberDetailHistory : list)
                {
                    if (companyId != subscriberDetailHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERDETAILHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberDetailHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberDetailHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    @Override
    public SubscriberDetailHistory findByCompanyId_First(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws NoSuchSubscriberDetailHistoryException
    {
        SubscriberDetailHistory subscriberDetailHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberDetailHistory != null)
        {
            return subscriberDetailHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailHistoryException(sb.toString());
    }


    /**
     * Returns the first subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    @Override
    public SubscriberDetailHistory fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        List<SubscriberDetailHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a matching subscriber detail
     *             history could not be found
     */
    @Override
    public SubscriberDetailHistory findByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
            throws NoSuchSubscriberDetailHistoryException
    {
        SubscriberDetailHistory subscriberDetailHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberDetailHistory != null)
        {
            return subscriberDetailHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberDetailHistoryException(sb.toString());
    }


    /**
     * Returns the last subscriber detail history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail history, or <code>null</code> if a
     *         matching subscriber detail history could not be found
     */
    @Override
    public SubscriberDetailHistory fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberDetailHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber detail histories before and after the current subscriber
     * detail history in the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            OrderByComparator<SubscriberDetailHistory> orderByComparator) throws NoSuchSubscriberDetailHistoryException
    {
        SubscriberDetailHistory subscriberDetailHistory = findByPrimaryKey(userIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetailHistory[] array = new SubscriberDetailHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberDetailHistory, companyId, orderByComparator, true);
            array[1] = subscriberDetailHistory;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberDetailHistory, companyId, orderByComparator, false);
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


    protected SubscriberDetailHistory getByCompanyId_PrevAndNext(Session session, SubscriberDetailHistory subscriberDetailHistory, long companyId,
            OrderByComparator<SubscriberDetailHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERDETAILHISTORY_WHERE);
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
            sb.append(SubscriberDetailHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberDetailHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberDetailHistory> list = query.list();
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
     * Removes all the subscriber detail histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberDetailHistory subscriberDetailHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberDetailHistory);
        }
    }


    /**
     * Returns the number of subscriber detail histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber detail histories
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
            sb.append(_SQL_COUNT_SUBSCRIBERDETAILHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberDetailHistory.companyId = ?";


    public SubscriberDetailHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("historyDate", "HistoryDate");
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
        dbColumnNames.put("phoneHome", "PhoneHome");
        dbColumnNames.put("phoneWork", "PhoneWork");
        dbColumnNames.put("phoneFax", "PhoneFax");
        dbColumnNames.put("email", "Email");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("newUser", "NewUser");
        dbColumnNames.put("taxType", "TaxType");
        dbColumnNames.put("creditCardType", "CreditCardType");
        dbColumnNames.put("creditCardNumber", "CreditCardNumber");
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
        dbColumnNames.put("token", "Token");
        dbColumnNames.put("bankName", "BankName");
        dbColumnNames.put("bankAddress", "BankAddress");
        dbColumnNames.put("bankAccountName", "BankAccountName");
        dbColumnNames.put("bankAccountNumber", "BankAccountNumber");
        dbColumnNames.put("transferCurrencyType", "TransferCurrencyType");
        dbColumnNames.put("newPlanIndex", "NewPlanIndex");
        dbColumnNames.put("language", "Language");
        dbColumnNames.put("preferredCurrency", "PreferredCurrency");
        dbColumnNames.put("userCategory", "UserCategory");
        dbColumnNames.put("userSubCategory", "UserSubCategory");
        dbColumnNames.put("userIdentificationNo", "UserIdentificationNo");
        dbColumnNames.put("mobile", "Mobile");
        dbColumnNames.put("securityQuestion", "SecurityQuestion");
        dbColumnNames.put("securityAnswer", "SecurityAnswer");
        dbColumnNames.put("faxHome", "FaxHome");
        dbColumnNames.put("salutation", "Salutation");
        dbColumnNames.put("dateOfBirth", "DateOfBirth");
        dbColumnNames.put("gender", "Gender");
        dbColumnNames.put("userFieldsUpdateFor", "UserFieldsUpdateFor");
        dbColumnNames.put("lastRenewalDate", "LastRenewalDate");
        dbColumnNames.put("shippingaddress1", "ShippingAddress1");
        dbColumnNames.put("shippingaddress2", "ShippingAddress2");
        dbColumnNames.put("shippingcity", "ShippingCity");
        dbColumnNames.put("shippingstate", "ShippingState");
        dbColumnNames.put("shippingcountry", "ShippingCountry");
        dbColumnNames.put("shippingzip", "ShippingZip");
        dbColumnNames.put("taxExemptionCode", "TaxExemptionCode");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberDetailHistory.class);
        setModelImplClass(SubscriberDetailHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberDetailHistoryTable.INSTANCE);
    }


    /**
     * Caches the subscriber detail history in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistory the subscriber detail history
     */
    @Override
    public void cacheResult(SubscriberDetailHistory subscriberDetailHistory)
    {
        dummyEntityCache.putResult(SubscriberDetailHistoryImpl.class, subscriberDetailHistory.getPrimaryKey(), subscriberDetailHistory);
    }


    /**
     * Caches the subscriber detail histories in the entity cache if it is enabled.
     *
     * @param subscriberDetailHistories the subscriber detail histories
     */
    @Override
    public void cacheResult(List<SubscriberDetailHistory> subscriberDetailHistories)
    {
        for (SubscriberDetailHistory subscriberDetailHistory : subscriberDetailHistories)
        {
            if (dummyEntityCache.getResult(SubscriberDetailHistoryImpl.class, subscriberDetailHistory.getPrimaryKey()) == null)
            {
                cacheResult(subscriberDetailHistory);
            }
        }
    }


    /**
     * Clears the cache for all subscriber detail histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberDetailHistoryImpl.class);
        dummyFinderCache.clearCache(SubscriberDetailHistoryImpl.class);
    }


    /**
     * Clears the cache for the subscriber detail history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberDetailHistory subscriberDetailHistory)
    {
        dummyEntityCache.removeResult(SubscriberDetailHistoryImpl.class, subscriberDetailHistory);
    }


    @Override
    public void clearCache(List<SubscriberDetailHistory> subscriberDetailHistories)
    {
        for (SubscriberDetailHistory subscriberDetailHistory : subscriberDetailHistories)
        {
            dummyEntityCache.removeResult(SubscriberDetailHistoryImpl.class, subscriberDetailHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberDetailHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberDetailHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new subscriber detail history with the primary key. Does not add the
     * subscriber detail history to the database.
     *
     * @param userIndex the primary key for the new subscriber detail history
     * @return the new subscriber detail history
     */
    @Override
    public SubscriberDetailHistory create(long userIndex)
    {
        SubscriberDetailHistory subscriberDetailHistory = new SubscriberDetailHistoryImpl();
        subscriberDetailHistory.setNew(true);
        subscriberDetailHistory.setPrimaryKey(userIndex);
        subscriberDetailHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberDetailHistory;
    }


    /**
     * Removes the subscriber detail history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history that was removed
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory remove(long userIndex) throws NoSuchSubscriberDetailHistoryException
    {
        return remove((Serializable) userIndex);
    }


    /**
     * Removes the subscriber detail history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber detail history
     * @return the subscriber detail history that was removed
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory remove(Serializable primaryKey) throws NoSuchSubscriberDetailHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberDetailHistory subscriberDetailHistory = (SubscriberDetailHistory) session.get(SubscriberDetailHistoryImpl.class, primaryKey);
            if (subscriberDetailHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberDetailHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberDetailHistory);
        }
        catch (NoSuchSubscriberDetailHistoryException noSuchEntityException)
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
    protected SubscriberDetailHistory removeImpl(SubscriberDetailHistory subscriberDetailHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberDetailHistory))
            {
                subscriberDetailHistory = (SubscriberDetailHistory) session.get(SubscriberDetailHistoryImpl.class,
                        subscriberDetailHistory.getPrimaryKeyObj());
            }
            if (subscriberDetailHistory != null)
            {
                session.delete(subscriberDetailHistory);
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
        if (subscriberDetailHistory != null)
        {
            clearCache(subscriberDetailHistory);
        }
        return subscriberDetailHistory;
    }


    @Override
    public SubscriberDetailHistory updateImpl(SubscriberDetailHistory subscriberDetailHistory)
    {
        boolean isNew = subscriberDetailHistory.isNew();
        if (!(subscriberDetailHistory instanceof SubscriberDetailHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberDetailHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberDetailHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberDetailHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SubscriberDetailHistory implementation " + subscriberDetailHistory.getClass());
        }
        SubscriberDetailHistoryModelImpl subscriberDetailHistoryModelImpl = (SubscriberDetailHistoryModelImpl) subscriberDetailHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberDetailHistory);
            }
            else
            {
                subscriberDetailHistory = (SubscriberDetailHistory) session.merge(subscriberDetailHistory);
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
        dummyEntityCache.putResult(SubscriberDetailHistoryImpl.class, subscriberDetailHistoryModelImpl, false, true);
        if (isNew)
        {
            subscriberDetailHistory.setNew(false);
        }
        subscriberDetailHistory.resetOriginalValues();
        return subscriberDetailHistory;
    }


    /**
     * Returns the subscriber detail history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber detail history
     * @return the subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberDetailHistoryException
    {
        SubscriberDetailHistory subscriberDetailHistory = fetchByPrimaryKey(primaryKey);
        if (subscriberDetailHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberDetailHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberDetailHistory;
    }


    /**
     * Returns the subscriber detail history with the primary key or throws a
     * <code>NoSuchSubscriberDetailHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history
     * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with
     *             the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory findByPrimaryKey(long userIndex) throws NoSuchSubscriberDetailHistoryException
    {
        return findByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns the subscriber detail history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history, or <code>null</code> if a subscriber detail
     *         history with the primary key could not be found
     */
    @Override
    public SubscriberDetailHistory fetchByPrimaryKey(long userIndex)
    {
        return fetchByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns all the subscriber detail histories.
     *
     * @return the subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findAll(int start, int end, OrderByComparator<SubscriberDetailHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber detail histories.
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
     * <code>SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber detail histories
     */
    @Override
    public List<SubscriberDetailHistory> findAll(int start, int end, OrderByComparator<SubscriberDetailHistory> orderByComparator,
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
        List<SubscriberDetailHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberDetailHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERDETAILHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERDETAILHISTORY;
                sql = sql.concat(SubscriberDetailHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberDetailHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber detail histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberDetailHistory subscriberDetailHistory : findAll())
        {
            remove(subscriberDetailHistory);
        }
    }


    /**
     * Returns the number of subscriber detail histories.
     *
     * @return the number of subscriber detail histories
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERDETAILHISTORY);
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
        return _SQL_SELECT_SUBSCRIBERDETAILHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberDetailHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber detail history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SubscriberDetailHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(SubscriberDetailHistoryImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SUBSCRIBERDETAILHISTORY = "SELECT subscriberDetailHistory FROM SubscriberDetailHistory subscriberDetailHistory";
    private static final String _SQL_SELECT_SUBSCRIBERDETAILHISTORY_WHERE = "SELECT subscriberDetailHistory FROM SubscriberDetailHistory subscriberDetailHistory WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERDETAILHISTORY = "SELECT COUNT(subscriberDetailHistory) FROM SubscriberDetailHistory subscriberDetailHistory";
    private static final String _SQL_COUNT_SUBSCRIBERDETAILHISTORY_WHERE = "SELECT COUNT(subscriberDetailHistory) FROM SubscriberDetailHistory subscriberDetailHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberDetailHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberDetailHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberDetailHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberDetailHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"historyDate", "userIndex", "firstName", "middleName",
            "lastName", "company", "address1", "address2", "city", "state", "country", "zip", "phoneHome", "phoneWork", "phoneFax", "email",
            "createDate", "lastModify", "newUser", "taxType", "creditCardType", "creditCardNumber", "ccEncryptionMethod", "creditExpiration",
            "creditHolderName", "creditHolderAddress", "creditHolderCity", "creditHolderState", "creditHolderCountry", "creditHolderCityZip",
            "customInfo1", "customInfo2", "customInfo3", "customInfo4", "customInfo5", "customInfo6", "customInfo7", "customInfo8", "customInfo9",
            "customInfo10", "customInfo11", "customInfo12", "customInfo13", "customInfo14", "customInfo15", "customInfo16", "customInfo17",
            "customInfo18", "customInfo19", "customInfo20", "customInfo21", "customInfo22", "customInfo23", "customInfo24", "customInfo25",
            "customInfo26", "customInfo27", "customInfo28", "customInfo29", "customInfo30", "comments", "onExpireAction", "newUserBill",
            "mbrUserIndex", "isMbr", "affiliateIndex", "paymentMethod", "token", "bankName", "bankAddress", "bankAccountName", "bankAccountNumber",
            "transferCurrencyType", "newPlanIndex", "language", "preferredCurrency", "userCategory", "userSubCategory", "userIdentificationNo",
            "mobile", "securityQuestion", "securityAnswer", "faxHome", "salutation", "dateOfBirth", "gender", "userFieldsUpdateFor",
            "lastRenewalDate", "shippingaddress1", "shippingaddress2", "shippingcity", "shippingstate", "shippingcountry", "shippingzip",
            "taxExemptionCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberDetailHistoryModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberDetailHistoryModelImpl subscriberDetailHistoryModelImpl = (SubscriberDetailHistoryModelImpl) baseModel;
            Object[] values = _getValue(subscriberDetailHistoryModelImpl, columnNames, original);
            if (!checkColumn || !Arrays.equals(values, _getValue(subscriberDetailHistoryModelImpl, columnNames, !original)))
            {
                return values;
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberDetailHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberDetailHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberDetailHistoryModelImpl subscriberDetailHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberDetailHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberDetailHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}