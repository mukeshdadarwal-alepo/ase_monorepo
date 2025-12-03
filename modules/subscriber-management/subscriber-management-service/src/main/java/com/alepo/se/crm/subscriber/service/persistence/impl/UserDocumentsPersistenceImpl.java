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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchUserDocumentsException;
import com.alepo.se.crm.subscriber.model.UserDocuments;
import com.alepo.se.crm.subscriber.model.UserDocumentsTable;
import com.alepo.se.crm.subscriber.model.impl.UserDocumentsImpl;
import com.alepo.se.crm.subscriber.model.impl.UserDocumentsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.UserDocumentsPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
 * The persistence implementation for the user documents service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {UserDocumentsPersistence.class, BasePersistence.class})
public class UserDocumentsPersistenceImpl extends BasePersistenceImpl<UserDocuments> implements UserDocumentsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>UserDocumentsUtil</code> to access the user documents persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = UserDocumentsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubscriberDocument;
    private FinderPath _finderPathCountBySubscriberDocument;


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or throws a <code>NoSuchUserDocumentsException</code> if it could
     * not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    @Override
    public UserDocuments findBySubscriberDocument(long subscriberIndex, String document, long companyId) throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = fetchBySubscriberDocument(subscriberIndex, document, companyId);
        if (userDocuments == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", document=");
            sb.append(document);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchUserDocumentsException(sb.toString());
        }
        return userDocuments;
    }


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    @Override
    public UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId)
    {
        return fetchBySubscriberDocument(subscriberIndex, document, companyId, true);
    }


    /**
     * Returns the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    @Override
    public UserDocuments fetchBySubscriberDocument(long subscriberIndex, String document, long companyId, boolean useFinderCache)
    {
        document = Objects.toString(document, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, document, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberDocument, finderArgs);
        }
        if (result instanceof UserDocuments)
        {
            UserDocuments userDocuments = (UserDocuments) result;
            if ((subscriberIndex != userDocuments.getSubscriberIndex()) || !Objects.equals(document, userDocuments.getDocument())
                    || (companyId != userDocuments.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_USERDOCUMENTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_SUBSCRIBERINDEX_2);
            boolean bindDocument = false;
            if (document.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_3);
            }
            else
            {
                bindDocument = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindDocument)
                {
                    queryPos.add(document);
                }
                queryPos.add(companyId);
                List<UserDocuments> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberDocument, finderArgs, list);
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
                                finderArgs = new Object[]{subscriberIndex, document, companyId};
                            }
                            _log.warn("UserDocumentsPersistenceImpl.fetchBySubscriberDocument(long, String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    UserDocuments userDocuments = list.get(0);
                    result = userDocuments;
                    cacheResult(userDocuments);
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
            return (UserDocuments) result;
        }
    }


    /**
     * Removes the user documents where subscriberIndex = &#63; and document = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the user documents that was removed
     */
    @Override
    public UserDocuments removeBySubscriberDocument(long subscriberIndex, String document, long companyId) throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = findBySubscriberDocument(subscriberIndex, document, companyId);
        return remove(userDocuments);
    }


    /**
     * Returns the number of user documentses where subscriberIndex = &#63; and document =
     * &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param document the document
     * @param companyId the company ID
     * @return the number of matching user documentses
     */
    @Override
    public int countBySubscriberDocument(long subscriberIndex, String document, long companyId)
    {
        document = Objects.toString(document, "");
        FinderPath finderPath = _finderPathCountBySubscriberDocument;
        Object[] finderArgs = new Object[]{subscriberIndex, document, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_USERDOCUMENTS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_SUBSCRIBERINDEX_2);
            boolean bindDocument = false;
            if (document.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_3);
            }
            else
            {
                bindDocument = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERDOCUMENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindDocument)
                {
                    queryPos.add(document);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERDOCUMENT_SUBSCRIBERINDEX_2 = "userDocuments.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_2 = "userDocuments.document = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERDOCUMENT_DOCUMENT_3 = "(userDocuments.document IS NULL OR userDocuments.document = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERDOCUMENT_COMPANYID_2 = "userDocuments.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user documentses
     */
    @Override
    public List<UserDocuments> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @return the range of matching user documentses
     */
    @Override
    public List<UserDocuments> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user documentses
     */
    @Override
    public List<UserDocuments> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserDocuments> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user documentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user documentses
     */
    @Override
    public List<UserDocuments> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserDocuments> orderByComparator,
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
        List<UserDocuments> list = null;
        if (useFinderCache)
        {
            list = (List<UserDocuments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (UserDocuments userDocuments : list)
                {
                    if (companyId != userDocuments.getCompanyId())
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
            sb.append(_SQL_SELECT_USERDOCUMENTS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(UserDocumentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<UserDocuments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    @Override
    public UserDocuments findByCompanyId_First(long companyId, OrderByComparator<UserDocuments> orderByComparator) throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = fetchByCompanyId_First(companyId, orderByComparator);
        if (userDocuments != null)
        {
            return userDocuments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserDocumentsException(sb.toString());
    }


    /**
     * Returns the first user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    @Override
    public UserDocuments fetchByCompanyId_First(long companyId, OrderByComparator<UserDocuments> orderByComparator)
    {
        List<UserDocuments> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user documents
     * @throws NoSuchUserDocumentsException if a matching user documents could not be
     *             found
     */
    @Override
    public UserDocuments findByCompanyId_Last(long companyId, OrderByComparator<UserDocuments> orderByComparator) throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = fetchByCompanyId_Last(companyId, orderByComparator);
        if (userDocuments != null)
        {
            return userDocuments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserDocumentsException(sb.toString());
    }


    /**
     * Returns the last user documents in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user documents, or <code>null</code> if a matching user
     *         documents could not be found
     */
    @Override
    public UserDocuments fetchByCompanyId_Last(long companyId, OrderByComparator<UserDocuments> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<UserDocuments> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the user documentses before and after the current user documents in the
     * ordered set where companyId = &#63;.
     *
     * @param documentIndex the primary key of the current user documents
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    @Override
    public UserDocuments[] findByCompanyId_PrevAndNext(long documentIndex, long companyId, OrderByComparator<UserDocuments> orderByComparator)
            throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = findByPrimaryKey(documentIndex);
        Session session = null;
        try
        {
            session = openSession();
            UserDocuments[] array = new UserDocumentsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, userDocuments, companyId, orderByComparator, true);
            array[1] = userDocuments;
            array[2] = getByCompanyId_PrevAndNext(session, userDocuments, companyId, orderByComparator, false);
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


    protected UserDocuments getByCompanyId_PrevAndNext(Session session, UserDocuments userDocuments, long companyId,
            OrderByComparator<UserDocuments> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_USERDOCUMENTS_WHERE);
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
            sb.append(UserDocumentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(userDocuments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<UserDocuments> list = query.list();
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
     * Removes all the user documentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (UserDocuments userDocuments : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(userDocuments);
        }
    }


    /**
     * Returns the number of user documentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user documentses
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
            sb.append(_SQL_COUNT_USERDOCUMENTS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "userDocuments.companyId = ?";


    public UserDocumentsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("documentIndex", "DocumentIndex");
        dbColumnNames.put("document", "Document");
        dbColumnNames.put("documentType", "DocumentType");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("verifiedBy", "VerifiedBy");
        dbColumnNames.put("filePath", "FilePath");
        dbColumnNames.put("contentType", "ContentType");
        dbColumnNames.put("contentLength", "ContentLength");
        dbColumnNames.put("verificationStatus", "VerificationStatus");
        dbColumnNames.put("filename", "FileName");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        dbColumnNames.put("createdDate", "CreatedDate");
        dbColumnNames.put("lastModifiedDate", "LastModifiedDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(UserDocuments.class);
        setModelImplClass(UserDocumentsImpl.class);
        setModelPKClass(long.class);
        setTable(UserDocumentsTable.INSTANCE);
    }


    /**
     * Caches the user documents in the entity cache if it is enabled.
     *
     * @param userDocuments the user documents
     */
    @Override
    public void cacheResult(UserDocuments userDocuments)
    {
        dummyEntityCache.putResult(UserDocumentsImpl.class, userDocuments.getPrimaryKey(), userDocuments);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberDocument,
                new Object[]{userDocuments.getSubscriberIndex(), userDocuments.getDocument(), userDocuments.getCompanyId()}, userDocuments);
    }


    /**
     * Caches the user documentses in the entity cache if it is enabled.
     *
     * @param userDocumentses the user documentses
     */
    @Override
    public void cacheResult(List<UserDocuments> userDocumentses)
    {
        for (UserDocuments userDocuments : userDocumentses)
        {
            if (dummyEntityCache.getResult(UserDocumentsImpl.class, userDocuments.getPrimaryKey()) == null)
            {
                cacheResult(userDocuments);
            }
        }
    }


    /**
     * Clears the cache for all user documentses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(UserDocumentsImpl.class);
        dummyFinderCache.clearCache(UserDocumentsImpl.class);
    }


    /**
     * Clears the cache for the user documents.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(UserDocuments userDocuments)
    {
        dummyEntityCache.removeResult(UserDocumentsImpl.class, userDocuments);
    }


    @Override
    public void clearCache(List<UserDocuments> userDocumentses)
    {
        for (UserDocuments userDocuments : userDocumentses)
        {
            dummyEntityCache.removeResult(UserDocumentsImpl.class, userDocuments);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(UserDocumentsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(UserDocumentsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(UserDocumentsModelImpl userDocumentsModelImpl)
    {
        Object[] args = new Object[]{userDocumentsModelImpl.getSubscriberIndex(), userDocumentsModelImpl.getDocument(),
                userDocumentsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberDocument, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberDocument, args, userDocumentsModelImpl);
    }


    /**
     * Creates a new user documents with the primary key. Does not add the user documents
     * to the database.
     *
     * @param documentIndex the primary key for the new user documents
     * @return the new user documents
     */
    @Override
    public UserDocuments create(long documentIndex)
    {
        UserDocuments userDocuments = new UserDocumentsImpl();
        userDocuments.setNew(true);
        userDocuments.setPrimaryKey(documentIndex);
        userDocuments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userDocuments;
    }


    /**
     * Removes the user documents with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents that was removed
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    @Override
    public UserDocuments remove(long documentIndex) throws NoSuchUserDocumentsException
    {
        return remove((Serializable) documentIndex);
    }


    /**
     * Removes the user documents with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the user documents
     * @return the user documents that was removed
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    @Override
    public UserDocuments remove(Serializable primaryKey) throws NoSuchUserDocumentsException
    {
        Session session = null;
        try
        {
            session = openSession();
            UserDocuments userDocuments = (UserDocuments) session.get(UserDocumentsImpl.class, primaryKey);
            if (userDocuments == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchUserDocumentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(userDocuments);
        }
        catch (NoSuchUserDocumentsException noSuchEntityException)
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
    protected UserDocuments removeImpl(UserDocuments userDocuments)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(userDocuments))
            {
                userDocuments = (UserDocuments) session.get(UserDocumentsImpl.class, userDocuments.getPrimaryKeyObj());
            }
            if (userDocuments != null)
            {
                session.delete(userDocuments);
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
        if (userDocuments != null)
        {
            clearCache(userDocuments);
        }
        return userDocuments;
    }


    @Override
    public UserDocuments updateImpl(UserDocuments userDocuments)
    {
        boolean isNew = userDocuments.isNew();
        if (!(userDocuments instanceof UserDocumentsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(userDocuments.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(userDocuments);
                throw new IllegalArgumentException("Implement ModelWrapper in userDocuments proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom UserDocuments implementation " + userDocuments.getClass());
        }
        UserDocumentsModelImpl userDocumentsModelImpl = (UserDocumentsModelImpl) userDocuments;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(userDocuments);
            }
            else
            {
                userDocuments = (UserDocuments) session.merge(userDocuments);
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
        dummyEntityCache.putResult(UserDocumentsImpl.class, userDocumentsModelImpl, false, true);
        cacheUniqueFindersCache(userDocumentsModelImpl);
        if (isNew)
        {
            userDocuments.setNew(false);
        }
        userDocuments.resetOriginalValues();
        return userDocuments;
    }


    /**
     * Returns the user documents with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the user documents
     * @return the user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    @Override
    public UserDocuments findByPrimaryKey(Serializable primaryKey) throws NoSuchUserDocumentsException
    {
        UserDocuments userDocuments = fetchByPrimaryKey(primaryKey);
        if (userDocuments == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchUserDocumentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return userDocuments;
    }


    /**
     * Returns the user documents with the primary key or throws a
     * <code>NoSuchUserDocumentsException</code> if it could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents
     * @throws NoSuchUserDocumentsException if a user documents with the primary key could
     *             not be found
     */
    @Override
    public UserDocuments findByPrimaryKey(long documentIndex) throws NoSuchUserDocumentsException
    {
        return findByPrimaryKey((Serializable) documentIndex);
    }


    /**
     * Returns the user documents with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param documentIndex the primary key of the user documents
     * @return the user documents, or <code>null</code> if a user documents with the
     *         primary key could not be found
     */
    @Override
    public UserDocuments fetchByPrimaryKey(long documentIndex)
    {
        return fetchByPrimaryKey((Serializable) documentIndex);
    }


    /**
     * Returns all the user documentses.
     *
     * @return the user documentses
     */
    @Override
    public List<UserDocuments> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @return the range of user documentses
     */
    @Override
    public List<UserDocuments> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user documentses
     */
    @Override
    public List<UserDocuments> findAll(int start, int end, OrderByComparator<UserDocuments> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user documentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserDocumentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user documentses
     * @param end the upper bound of the range of user documentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user documentses
     */
    @Override
    public List<UserDocuments> findAll(int start, int end, OrderByComparator<UserDocuments> orderByComparator, boolean useFinderCache)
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
        List<UserDocuments> list = null;
        if (useFinderCache)
        {
            list = (List<UserDocuments>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_USERDOCUMENTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_USERDOCUMENTS;
                sql = sql.concat(UserDocumentsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<UserDocuments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the user documentses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (UserDocuments userDocuments : findAll())
        {
            remove(userDocuments);
        }
    }


    /**
     * Returns the number of user documentses.
     *
     * @return the number of user documentses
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
                Query query = session.createQuery(_SQL_COUNT_USERDOCUMENTS);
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
        return "DocumentIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_USERDOCUMENTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return UserDocumentsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the user documents persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new UserDocumentsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubscriberDocument = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberDocument",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SubscriberIndex", "Document", "companyId"}, true);
        _finderPathCountBySubscriberDocument = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberDocument",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SubscriberIndex", "Document", "companyId"}, false);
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
        dummyEntityCache.removeCache(UserDocumentsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_USERDOCUMENTS = "SELECT userDocuments FROM UserDocuments userDocuments";
    private static final String _SQL_SELECT_USERDOCUMENTS_WHERE = "SELECT userDocuments FROM UserDocuments userDocuments WHERE ";
    private static final String _SQL_COUNT_USERDOCUMENTS = "SELECT COUNT(userDocuments) FROM UserDocuments userDocuments";
    private static final String _SQL_COUNT_USERDOCUMENTS_WHERE = "SELECT COUNT(userDocuments) FROM UserDocuments userDocuments WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "userDocuments.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No UserDocuments exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No UserDocuments exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(UserDocumentsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"documentIndex", "document", "documentType", "description", "verifiedBy", "filePath", "contentType",
                    "contentLength", "verificationStatus", "filename", "subscriberIndex", "createdDate", "lastModifiedDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class UserDocumentsModelArgumentsResolver implements ArgumentsResolver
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
            UserDocumentsModelImpl userDocumentsModelImpl = (UserDocumentsModelImpl) baseModel;
            long columnBitmask = userDocumentsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(userDocumentsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= userDocumentsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(userDocumentsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return UserDocumentsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return UserDocumentsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(UserDocumentsModelImpl userDocumentsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = userDocumentsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = userDocumentsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}