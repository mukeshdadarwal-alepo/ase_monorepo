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

import com.alepo.se.crm.tt.exception.NoSuchTicketAttachmentsException;
import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.model.TicketAttachmentsTable;
import com.alepo.se.crm.tt.model.impl.TicketAttachmentsImpl;
import com.alepo.se.crm.tt.model.impl.TicketAttachmentsModelImpl;
import com.alepo.se.crm.tt.service.persistence.TicketAttachmentsPersistence;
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
 * The persistence implementation for the ticket attachments service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TicketAttachmentsPersistence.class, BasePersistence.class})
public class TicketAttachmentsPersistenceImpl extends BasePersistenceImpl<TicketAttachments> implements TicketAttachmentsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TicketAttachmentsUtil</code> to access the ticket attachments persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TicketAttachmentsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByTicketAttachmentsByTicketIndex;
    private FinderPath _finderPathWithoutPaginationFindByTicketAttachmentsByTicketIndex;
    private FinderPath _finderPathCountByTicketAttachmentsByTicketIndex;


    /**
     * Returns all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        return findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket attachmentses where ticketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end)
    {
        return findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        return findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId, int start, int end,
            OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByTicketAttachmentsByTicketIndex;
                finderArgs = new Object[]{ticketIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByTicketAttachmentsByTicketIndex;
            finderArgs = new Object[]{ticketIndex, companyId, start, end, orderByComparator};
        }
        List<TicketAttachments> list = null;
        if (useFinderCache)
        {
            list = (List<TicketAttachments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TicketAttachments ticketAttachments : list)
                {
                    if ((ticketIndex != ticketAttachments.getTicketIndex()) || (companyId != ticketAttachments.getCompanyId()))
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
            sb.append(_SQL_SELECT_TICKETATTACHMENTS_WHERE);
            sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_TICKETINDEX_2);
            sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TicketAttachmentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ticketIndex);
                queryPos.add(companyId);
                list = (List<TicketAttachments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    @Override
    public TicketAttachments findByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = fetchByTicketAttachmentsByTicketIndex_First(ticketIndex, companyId, orderByComparator);
        if (ticketAttachments != null)
        {
            return ticketAttachments;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ticketIndex=");
        sb.append(ticketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketAttachmentsException(sb.toString());
    }


    /**
     * Returns the first ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    @Override
    public TicketAttachments fetchByTicketAttachmentsByTicketIndex_First(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        List<TicketAttachments> list = findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    @Override
    public TicketAttachments findByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = fetchByTicketAttachmentsByTicketIndex_Last(ticketIndex, companyId, orderByComparator);
        if (ticketAttachments != null)
        {
            return ticketAttachments;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("ticketIndex=");
        sb.append(ticketIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketAttachmentsException(sb.toString());
    }


    /**
     * Returns the last ticket attachments in the ordered set where ticketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    @Override
    public TicketAttachments fetchByTicketAttachmentsByTicketIndex_Last(long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator)
    {
        int count = countByTicketAttachmentsByTicketIndex(ticketIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TicketAttachments> list = findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the ticket attachmentses before and after the current ticket attachments in
     * the ordered set where ticketIndex = &#63; and companyId = &#63;.
     *
     * @param attachmentIndex the primary key of the current ticket attachments
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments[] findByTicketAttachmentsByTicketIndex_PrevAndNext(long attachmentIndex, long ticketIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = findByPrimaryKey(attachmentIndex);
        Session session = null;
        try
        {
            session = openSession();
            TicketAttachments[] array = new TicketAttachmentsImpl[3];
            array[0] = getByTicketAttachmentsByTicketIndex_PrevAndNext(session, ticketAttachments, ticketIndex, companyId, orderByComparator, true);
            array[1] = ticketAttachments;
            array[2] = getByTicketAttachmentsByTicketIndex_PrevAndNext(session, ticketAttachments, ticketIndex, companyId, orderByComparator, false);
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


    protected TicketAttachments getByTicketAttachmentsByTicketIndex_PrevAndNext(Session session, TicketAttachments ticketAttachments,
            long ticketIndex, long companyId, OrderByComparator<TicketAttachments> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TICKETATTACHMENTS_WHERE);
        sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_TICKETINDEX_2);
        sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_COMPANYID_2);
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
            sb.append(TicketAttachmentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(ticketIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ticketAttachments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TicketAttachments> list = query.list();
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
     * Removes all the ticket attachmentses where ticketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     */
    @Override
    public void removeByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        for (TicketAttachments ticketAttachments : findByTicketAttachmentsByTicketIndex(ticketIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(ticketAttachments);
        }
    }


    /**
     * Returns the number of ticket attachmentses where ticketIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ticketIndex the ticket index
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
     */
    @Override
    public int countByTicketAttachmentsByTicketIndex(long ticketIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByTicketAttachmentsByTicketIndex;
        Object[] finderArgs = new Object[]{ticketIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TICKETATTACHMENTS_WHERE);
            sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_TICKETINDEX_2);
            sb.append(_FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(ticketIndex);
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

    private static final String _FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_TICKETINDEX_2 = "ticketAttachments.ticketIndex = ? AND ";
    private static final String _FINDER_COLUMN_TICKETATTACHMENTSBYTICKETINDEX_COMPANYID_2 = "ticketAttachments.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketAttachments> orderByComparator,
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
        List<TicketAttachments> list = null;
        if (useFinderCache)
        {
            list = (List<TicketAttachments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TicketAttachments ticketAttachments : list)
                {
                    if (companyId != ticketAttachments.getCompanyId())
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
            sb.append(_SQL_SELECT_TICKETATTACHMENTS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TicketAttachmentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TicketAttachments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    @Override
    public TicketAttachments findByCompanyId_First(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
            throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = fetchByCompanyId_First(companyId, orderByComparator);
        if (ticketAttachments != null)
        {
            return ticketAttachments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketAttachmentsException(sb.toString());
    }


    /**
     * Returns the first ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    @Override
    public TicketAttachments fetchByCompanyId_First(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
    {
        List<TicketAttachments> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments
     * @throws NoSuchTicketAttachmentsException if a matching ticket attachments could not
     *             be found
     */
    @Override
    public TicketAttachments findByCompanyId_Last(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
            throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = fetchByCompanyId_Last(companyId, orderByComparator);
        if (ticketAttachments != null)
        {
            return ticketAttachments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTicketAttachmentsException(sb.toString());
    }


    /**
     * Returns the last ticket attachments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket attachments, or <code>null</code> if a matching
     *         ticket attachments could not be found
     */
    @Override
    public TicketAttachments fetchByCompanyId_Last(long companyId, OrderByComparator<TicketAttachments> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TicketAttachments> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the ticket attachmentses before and after the current ticket attachments in
     * the ordered set where companyId = &#63;.
     *
     * @param attachmentIndex the primary key of the current ticket attachments
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments[] findByCompanyId_PrevAndNext(long attachmentIndex, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator) throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = findByPrimaryKey(attachmentIndex);
        Session session = null;
        try
        {
            session = openSession();
            TicketAttachments[] array = new TicketAttachmentsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, ticketAttachments, companyId, orderByComparator, true);
            array[1] = ticketAttachments;
            array[2] = getByCompanyId_PrevAndNext(session, ticketAttachments, companyId, orderByComparator, false);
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


    protected TicketAttachments getByCompanyId_PrevAndNext(Session session, TicketAttachments ticketAttachments, long companyId,
            OrderByComparator<TicketAttachments> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TICKETATTACHMENTS_WHERE);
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
            sb.append(TicketAttachmentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(ticketAttachments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TicketAttachments> list = query.list();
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
     * Removes all the ticket attachmentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TicketAttachments ticketAttachments : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(ticketAttachments);
        }
    }


    /**
     * Returns the number of ticket attachmentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket attachmentses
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
            sb.append(_SQL_COUNT_TICKETATTACHMENTS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "ticketAttachments.companyId = ?";


    public TicketAttachmentsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("contents", "Contents");
        dbColumnNames.put("contentType", "ContentType");
        dbColumnNames.put("contentLength", "ContentLength");
        dbColumnNames.put("filename", "FileName");
        dbColumnNames.put("createdDate", "CreatedDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(TicketAttachments.class);
        setModelImplClass(TicketAttachmentsImpl.class);
        setModelPKClass(long.class);
        setTable(TicketAttachmentsTable.INSTANCE);
    }


    /**
     * Caches the ticket attachments in the entity cache if it is enabled.
     *
     * @param ticketAttachments the ticket attachments
     */
    @Override
    public void cacheResult(TicketAttachments ticketAttachments)
    {
        dummyEntityCache.putResult(TicketAttachmentsImpl.class, ticketAttachments.getPrimaryKey(), ticketAttachments);
    }


    /**
     * Caches the ticket attachmentses in the entity cache if it is enabled.
     *
     * @param ticketAttachmentses the ticket attachmentses
     */
    @Override
    public void cacheResult(List<TicketAttachments> ticketAttachmentses)
    {
        for (TicketAttachments ticketAttachments : ticketAttachmentses)
        {
            if (dummyEntityCache.getResult(TicketAttachmentsImpl.class, ticketAttachments.getPrimaryKey()) == null)
            {
                cacheResult(ticketAttachments);
            }
        }
    }


    /**
     * Clears the cache for all ticket attachmentses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TicketAttachmentsImpl.class);
        dummyFinderCache.clearCache(TicketAttachmentsImpl.class);
    }


    /**
     * Clears the cache for the ticket attachments.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TicketAttachments ticketAttachments)
    {
        dummyEntityCache.removeResult(TicketAttachmentsImpl.class, ticketAttachments);
    }


    @Override
    public void clearCache(List<TicketAttachments> ticketAttachmentses)
    {
        for (TicketAttachments ticketAttachments : ticketAttachmentses)
        {
            dummyEntityCache.removeResult(TicketAttachmentsImpl.class, ticketAttachments);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TicketAttachmentsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TicketAttachmentsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new ticket attachments with the primary key. Does not add the ticket
     * attachments to the database.
     *
     * @param attachmentIndex the primary key for the new ticket attachments
     * @return the new ticket attachments
     */
    @Override
    public TicketAttachments create(long attachmentIndex)
    {
        TicketAttachments ticketAttachments = new TicketAttachmentsImpl();
        ticketAttachments.setNew(true);
        ticketAttachments.setPrimaryKey(attachmentIndex);
        ticketAttachments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return ticketAttachments;
    }


    /**
     * Removes the ticket attachments with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments that was removed
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments remove(long attachmentIndex) throws NoSuchTicketAttachmentsException
    {
        return remove((Serializable) attachmentIndex);
    }


    /**
     * Removes the ticket attachments with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the ticket attachments
     * @return the ticket attachments that was removed
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments remove(Serializable primaryKey) throws NoSuchTicketAttachmentsException
    {
        Session session = null;
        try
        {
            session = openSession();
            TicketAttachments ticketAttachments = (TicketAttachments) session.get(TicketAttachmentsImpl.class, primaryKey);
            if (ticketAttachments == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTicketAttachmentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(ticketAttachments);
        }
        catch (NoSuchTicketAttachmentsException noSuchEntityException)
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
    protected TicketAttachments removeImpl(TicketAttachments ticketAttachments)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(ticketAttachments))
            {
                ticketAttachments = (TicketAttachments) session.get(TicketAttachmentsImpl.class, ticketAttachments.getPrimaryKeyObj());
            }
            if (ticketAttachments != null)
            {
                session.delete(ticketAttachments);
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
        if (ticketAttachments != null)
        {
            clearCache(ticketAttachments);
        }
        return ticketAttachments;
    }


    @Override
    public TicketAttachments updateImpl(TicketAttachments ticketAttachments)
    {
        boolean isNew = ticketAttachments.isNew();
        if (!(ticketAttachments instanceof TicketAttachmentsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(ticketAttachments.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(ticketAttachments);
                throw new IllegalArgumentException("Implement ModelWrapper in ticketAttachments proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TicketAttachments implementation " + ticketAttachments.getClass());
        }
        TicketAttachmentsModelImpl ticketAttachmentsModelImpl = (TicketAttachmentsModelImpl) ticketAttachments;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(ticketAttachments);
            }
            else
            {
                ticketAttachments = (TicketAttachments) session.merge(ticketAttachments);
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
        dummyEntityCache.putResult(TicketAttachmentsImpl.class, ticketAttachmentsModelImpl, false, true);
        if (isNew)
        {
            ticketAttachments.setNew(false);
        }
        ticketAttachments.resetOriginalValues();
        return ticketAttachments;
    }


    /**
     * Returns the ticket attachments with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments findByPrimaryKey(Serializable primaryKey) throws NoSuchTicketAttachmentsException
    {
        TicketAttachments ticketAttachments = fetchByPrimaryKey(primaryKey);
        if (ticketAttachments == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTicketAttachmentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return ticketAttachments;
    }


    /**
     * Returns the ticket attachments with the primary key or throws a
     * <code>NoSuchTicketAttachmentsException</code> if it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments
     * @throws NoSuchTicketAttachmentsException if a ticket attachments with the primary
     *             key could not be found
     */
    @Override
    public TicketAttachments findByPrimaryKey(long attachmentIndex) throws NoSuchTicketAttachmentsException
    {
        return findByPrimaryKey((Serializable) attachmentIndex);
    }


    /**
     * Returns the ticket attachments with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param attachmentIndex the primary key of the ticket attachments
     * @return the ticket attachments, or <code>null</code> if a ticket attachments with
     *         the primary key could not be found
     */
    @Override
    public TicketAttachments fetchByPrimaryKey(long attachmentIndex)
    {
        return fetchByPrimaryKey((Serializable) attachmentIndex);
    }


    /**
     * Returns all the ticket attachmentses.
     *
     * @return the ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @return the range of ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findAll(int start, int end, OrderByComparator<TicketAttachments> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the ticket attachmentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketAttachmentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket attachmentses
     * @param end the upper bound of the range of ticket attachmentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of ticket attachmentses
     */
    @Override
    public List<TicketAttachments> findAll(int start, int end, OrderByComparator<TicketAttachments> orderByComparator, boolean useFinderCache)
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
        List<TicketAttachments> list = null;
        if (useFinderCache)
        {
            list = (List<TicketAttachments>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TICKETATTACHMENTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TICKETATTACHMENTS;
                sql = sql.concat(TicketAttachmentsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TicketAttachments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the ticket attachmentses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TicketAttachments ticketAttachments : findAll())
        {
            remove(ticketAttachments);
        }
    }


    /**
     * Returns the number of ticket attachmentses.
     *
     * @return the number of ticket attachmentses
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
                Query query = session.createQuery(_SQL_COUNT_TICKETATTACHMENTS);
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
        return "attachmentIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TICKETATTACHMENTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TicketAttachmentsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the ticket attachments persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TicketAttachmentsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByTicketAttachmentsByTicketIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByTicketAttachmentsByTicketIndex", new String[]{Long.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ticketIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByTicketAttachmentsByTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByTicketAttachmentsByTicketIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"ticketIndex", "companyId"}, true);
        _finderPathCountByTicketAttachmentsByTicketIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByTicketAttachmentsByTicketIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"ticketIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(TicketAttachmentsImpl.class.getName());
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
    private static final String _SQL_SELECT_TICKETATTACHMENTS = "SELECT ticketAttachments FROM TicketAttachments ticketAttachments";
    private static final String _SQL_SELECT_TICKETATTACHMENTS_WHERE = "SELECT ticketAttachments FROM TicketAttachments ticketAttachments WHERE ";
    private static final String _SQL_COUNT_TICKETATTACHMENTS = "SELECT COUNT(ticketAttachments) FROM TicketAttachments ticketAttachments";
    private static final String _SQL_COUNT_TICKETATTACHMENTS_WHERE = "SELECT COUNT(ticketAttachments) FROM TicketAttachments ticketAttachments WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "ticketAttachments.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TicketAttachments exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TicketAttachments exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TicketAttachmentsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"description", "contents", "contentType", "contentLength", "filename", "createdDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TicketAttachmentsModelArgumentsResolver implements ArgumentsResolver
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
            TicketAttachmentsModelImpl ticketAttachmentsModelImpl = (TicketAttachmentsModelImpl) baseModel;
            long columnBitmask = ticketAttachmentsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(ticketAttachmentsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= ticketAttachmentsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(ticketAttachmentsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TicketAttachmentsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TicketAttachmentsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TicketAttachmentsModelImpl ticketAttachmentsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = ticketAttachmentsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = ticketAttachmentsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}