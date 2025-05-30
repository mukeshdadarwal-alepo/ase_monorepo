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

import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.model.TagsAndTokensTable;
import com.alepo.se.crm.pc.model.impl.TagsAndTokensImpl;
import com.alepo.se.crm.pc.model.impl.TagsAndTokensModelImpl;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPK;
import com.alepo.se.crm.pc.service.persistence.TagsAndTokensPersistence;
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
 * The persistence implementation for the tags and tokens service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TagsAndTokensPersistence.class, BasePersistence.class})
public class TagsAndTokensPersistenceImpl extends BasePersistenceImpl<TagsAndTokens> implements TagsAndTokensPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TagsAndTokensUtil</code> to access the tags and tokens persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TagsAndTokensImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByTagsAndTokensByPlan;
    private FinderPath _finderPathWithoutPaginationFindByTagsAndTokensByPlan;
    private FinderPath _finderPathCountByTagsAndTokensByPlan;


    /**
     * Returns all the tags and tokenses where entityIndex = &#63; and companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        return findByTagsAndTokensByPlan(entityIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tags and tokenses where entityIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end)
    {
        return findByTagsAndTokensByPlan(entityIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where entityIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return findByTagsAndTokensByPlan(entityIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where entityIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByTagsAndTokensByPlan(long entityIndex, long companyId, int start, int end,
            OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByTagsAndTokensByPlan;
                finderArgs = new Object[]{entityIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByTagsAndTokensByPlan;
            finderArgs = new Object[]{entityIndex, companyId, start, end, orderByComparator};
        }
        List<TagsAndTokens> list = null;
        if (useFinderCache)
        {
            list = (List<TagsAndTokens>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TagsAndTokens tagsAndTokens : list)
                {
                    if ((entityIndex != tagsAndTokens.getEntityIndex()) || (companyId != tagsAndTokens.getCompanyId()))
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
            sb.append(_SQL_SELECT_TAGSANDTOKENS_WHERE);
            sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_ENTITYINDEX_2);
            sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TagsAndTokensModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(entityIndex);
                queryPos.add(companyId);
                list = (List<TagsAndTokens>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    @Override
    public TagsAndTokens findByTagsAndTokensByPlan_First(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByTagsAndTokensByPlan_First(entityIndex, companyId, orderByComparator);
        if (tagsAndTokens != null)
        {
            return tagsAndTokens;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("entityIndex=");
        sb.append(entityIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTagsAndTokensException(sb.toString());
    }


    /**
     * Returns the first tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByTagsAndTokensByPlan_First(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        List<TagsAndTokens> list = findByTagsAndTokensByPlan(entityIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    @Override
    public TagsAndTokens findByTagsAndTokensByPlan_Last(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
            throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByTagsAndTokensByPlan_Last(entityIndex, companyId, orderByComparator);
        if (tagsAndTokens != null)
        {
            return tagsAndTokens;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("entityIndex=");
        sb.append(entityIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTagsAndTokensException(sb.toString());
    }


    /**
     * Returns the last tags and tokens in the ordered set where entityIndex = &#63; and
     * companyId = &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByTagsAndTokensByPlan_Last(long entityIndex, long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        int count = countByTagsAndTokensByPlan(entityIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<TagsAndTokens> list = findByTagsAndTokensByPlan(entityIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tags and tokenses before and after the current tags and tokens in the
     * ordered set where entityIndex = &#63; and companyId = &#63;.
     *
     * @param tagsAndTokensPK the primary key of the current tags and tokens
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens[] findByTagsAndTokensByPlan_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long entityIndex, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = findByPrimaryKey(tagsAndTokensPK);
        Session session = null;
        try
        {
            session = openSession();
            TagsAndTokens[] array = new TagsAndTokensImpl[3];
            array[0] = getByTagsAndTokensByPlan_PrevAndNext(session, tagsAndTokens, entityIndex, companyId, orderByComparator, true);
            array[1] = tagsAndTokens;
            array[2] = getByTagsAndTokensByPlan_PrevAndNext(session, tagsAndTokens, entityIndex, companyId, orderByComparator, false);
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


    protected TagsAndTokens getByTagsAndTokensByPlan_PrevAndNext(Session session, TagsAndTokens tagsAndTokens, long entityIndex, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TAGSANDTOKENS_WHERE);
        sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_ENTITYINDEX_2);
        sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_COMPANYID_2);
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
            sb.append(TagsAndTokensModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(entityIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(tagsAndTokens))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TagsAndTokens> list = query.list();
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
     * Removes all the tags and tokenses where entityIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     */
    @Override
    public void removeByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        for (TagsAndTokens tagsAndTokens : findByTagsAndTokensByPlan(entityIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(tagsAndTokens);
        }
    }


    /**
     * Returns the number of tags and tokenses where entityIndex = &#63; and companyId =
     * &#63;.
     *
     * @param entityIndex the entity index
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    @Override
    public int countByTagsAndTokensByPlan(long entityIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByTagsAndTokensByPlan;
        Object[] finderArgs = new Object[]{entityIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TAGSANDTOKENS_WHERE);
            sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_ENTITYINDEX_2);
            sb.append(_FINDER_COLUMN_TAGSANDTOKENSBYPLAN_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(entityIndex);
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

    private static final String _FINDER_COLUMN_TAGSANDTOKENSBYPLAN_ENTITYINDEX_2 = "tagsAndTokens.id.entityIndex = ? AND ";
    private static final String _FINDER_COLUMN_TAGSANDTOKENSBYPLAN_COMPANYID_2 = "tagsAndTokens.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByCompanyId(long companyId, int start, int end, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tags and tokenses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findByCompanyId(long companyId, int start, int end, OrderByComparator<TagsAndTokens> orderByComparator,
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
        List<TagsAndTokens> list = null;
        if (useFinderCache)
        {
            list = (List<TagsAndTokens>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TagsAndTokens tagsAndTokens : list)
                {
                    if (companyId != tagsAndTokens.getCompanyId())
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
            sb.append(_SQL_SELECT_TAGSANDTOKENS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TagsAndTokensModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TagsAndTokens>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    @Override
    public TagsAndTokens findByCompanyId_First(long companyId, OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByCompanyId_First(companyId, orderByComparator);
        if (tagsAndTokens != null)
        {
            return tagsAndTokens;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTagsAndTokensException(sb.toString());
    }


    /**
     * Returns the first tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByCompanyId_First(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        List<TagsAndTokens> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    @Override
    public TagsAndTokens findByCompanyId_Last(long companyId, OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByCompanyId_Last(companyId, orderByComparator);
        if (tagsAndTokens != null)
        {
            return tagsAndTokens;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTagsAndTokensException(sb.toString());
    }


    /**
     * Returns the last tags and tokens in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tags and tokens, or <code>null</code> if a matching tags
     *         and tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByCompanyId_Last(long companyId, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TagsAndTokens> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tags and tokenses before and after the current tags and tokens in the
     * ordered set where companyId = &#63;.
     *
     * @param tagsAndTokensPK the primary key of the current tags and tokens
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens[] findByCompanyId_PrevAndNext(TagsAndTokensPK tagsAndTokensPK, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator) throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = findByPrimaryKey(tagsAndTokensPK);
        Session session = null;
        try
        {
            session = openSession();
            TagsAndTokens[] array = new TagsAndTokensImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, tagsAndTokens, companyId, orderByComparator, true);
            array[1] = tagsAndTokens;
            array[2] = getByCompanyId_PrevAndNext(session, tagsAndTokens, companyId, orderByComparator, false);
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


    protected TagsAndTokens getByCompanyId_PrevAndNext(Session session, TagsAndTokens tagsAndTokens, long companyId,
            OrderByComparator<TagsAndTokens> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TAGSANDTOKENS_WHERE);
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
            sb.append(TagsAndTokensModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(tagsAndTokens))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TagsAndTokens> list = query.list();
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
     * Removes all the tags and tokenses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TagsAndTokens tagsAndTokens : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(tagsAndTokens);
        }
    }


    /**
     * Returns the number of tags and tokenses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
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
            sb.append(_SQL_COUNT_TAGSANDTOKENS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "tagsAndTokens.companyId = ?";
    private FinderPath _finderPathFetchByEntityAndEntityIndexAndTagName;
    private FinderPath _finderPathCountByEntityAndEntityIndexAndTagName;


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTagsAndTokensException</code> if it could not be found.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the matching tags and tokens
     * @throws NoSuchTagsAndTokensException if a matching tags and tokens could not be
     *             found
     */
    @Override
    public TagsAndTokens findByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
        if (tagsAndTokens == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("entity=");
            sb.append(entity);
            sb.append(", entityIndex=");
            sb.append(entityIndex);
            sb.append(", tagToken=");
            sb.append(tagToken);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchTagsAndTokensException(sb.toString());
        }
        return tagsAndTokens;
    }


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or returns <code>null</code> if it could not
     * be found. Uses the finder cache.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the matching tags and tokens, or <code>null</code> if a matching tags and
     *         tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
    {
        return fetchByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId, true);
    }


    /**
     * Returns the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; or returns <code>null</code> if it could not
     * be found, optionally using the finder cache.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tags and tokens, or <code>null</code> if a matching tags and
     *         tokens could not be found
     */
    @Override
    public TagsAndTokens fetchByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId,
            boolean useFinderCache)
    {
        entity = Objects.toString(entity, "");
        tagToken = Objects.toString(tagToken, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{entity, entityIndex, tagToken, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByEntityAndEntityIndexAndTagName, finderArgs);
        }
        if (result instanceof TagsAndTokens)
        {
            TagsAndTokens tagsAndTokens = (TagsAndTokens) result;
            if (!Objects.equals(entity, tagsAndTokens.getEntity()) || (entityIndex != tagsAndTokens.getEntityIndex())
                    || !Objects.equals(tagToken, tagsAndTokens.getTagToken()) || (companyId != tagsAndTokens.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_TAGSANDTOKENS_WHERE);
            boolean bindEntity = false;
            if (entity.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_3);
            }
            else
            {
                bindEntity = true;
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITYINDEX_2);
            boolean bindTagToken = false;
            if (tagToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_3);
            }
            else
            {
                bindTagToken = true;
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEntity)
                {
                    queryPos.add(entity);
                }
                queryPos.add(entityIndex);
                if (bindTagToken)
                {
                    queryPos.add(tagToken);
                }
                queryPos.add(companyId);
                List<TagsAndTokens> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByEntityAndEntityIndexAndTagName, finderArgs, list);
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
                                finderArgs = new Object[]{entity, entityIndex, tagToken, companyId};
                            }
                            _log.warn(
                                    "TagsAndTokensPersistenceImpl.fetchByEntityAndEntityIndexAndTagName(String, long, String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    TagsAndTokens tagsAndTokens = list.get(0);
                    result = tagsAndTokens;
                    cacheResult(tagsAndTokens);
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
            return (TagsAndTokens) result;
        }
    }


    /**
     * Removes the tags and tokens where entity = &#63; and entityIndex = &#63; and
     * tagToken = &#63; and companyId = &#63; from the database.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the tags and tokens that was removed
     */
    @Override
    public TagsAndTokens removeByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
            throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = findByEntityAndEntityIndexAndTagName(entity, entityIndex, tagToken, companyId);
        return remove(tagsAndTokens);
    }


    /**
     * Returns the number of tags and tokenses where entity = &#63; and entityIndex =
     * &#63; and tagToken = &#63; and companyId = &#63;.
     *
     * @param entity the entity
     * @param entityIndex the entity index
     * @param tagToken the tag token
     * @param companyId the company ID
     * @return the number of matching tags and tokenses
     */
    @Override
    public int countByEntityAndEntityIndexAndTagName(String entity, long entityIndex, String tagToken, long companyId)
    {
        entity = Objects.toString(entity, "");
        tagToken = Objects.toString(tagToken, "");
        FinderPath finderPath = _finderPathCountByEntityAndEntityIndexAndTagName;
        Object[] finderArgs = new Object[]{entity, entityIndex, tagToken, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_TAGSANDTOKENS_WHERE);
            boolean bindEntity = false;
            if (entity.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_3);
            }
            else
            {
                bindEntity = true;
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITYINDEX_2);
            boolean bindTagToken = false;
            if (tagToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_3);
            }
            else
            {
                bindTagToken = true;
                sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEntity)
                {
                    queryPos.add(entity);
                }
                queryPos.add(entityIndex);
                if (bindTagToken)
                {
                    queryPos.add(tagToken);
                }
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

    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_2 = "tagsAndTokens.id.entity = ? AND ";
    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITY_3 = "(tagsAndTokens.id.entity IS NULL OR tagsAndTokens.id.entity = '') AND ";
    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_ENTITYINDEX_2 = "tagsAndTokens.id.entityIndex = ? AND ";
    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_2 = "tagsAndTokens.id.tagToken = ? AND ";
    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_TAGTOKEN_3 = "(tagsAndTokens.id.tagToken IS NULL OR tagsAndTokens.id.tagToken = '') AND ";
    private static final String _FINDER_COLUMN_ENTITYANDENTITYINDEXANDTAGNAME_COMPANYID_2 = "tagsAndTokens.companyId = ?";


    public TagsAndTokensPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("entityIndex", "entityindex");
        dbColumnNames.put("tagToken", "tag_token");
        setDBColumnNames(dbColumnNames);
        setModelClass(TagsAndTokens.class);
        setModelImplClass(TagsAndTokensImpl.class);
        setModelPKClass(TagsAndTokensPK.class);
        setTable(TagsAndTokensTable.INSTANCE);
    }


    /**
     * Caches the tags and tokens in the entity cache if it is enabled.
     *
     * @param tagsAndTokens the tags and tokens
     */
    @Override
    public void cacheResult(TagsAndTokens tagsAndTokens)
    {
        entityCache.putResult(TagsAndTokensImpl.class, tagsAndTokens.getPrimaryKey(), tagsAndTokens);
        finderCache.putResult(_finderPathFetchByEntityAndEntityIndexAndTagName,
                new Object[]{tagsAndTokens.getEntity(), tagsAndTokens.getEntityIndex(), tagsAndTokens.getTagToken(), tagsAndTokens.getCompanyId()},
                tagsAndTokens);
    }


    /**
     * Caches the tags and tokenses in the entity cache if it is enabled.
     *
     * @param tagsAndTokenses the tags and tokenses
     */
    @Override
    public void cacheResult(List<TagsAndTokens> tagsAndTokenses)
    {
        for (TagsAndTokens tagsAndTokens : tagsAndTokenses)
        {
            if (entityCache.getResult(TagsAndTokensImpl.class, tagsAndTokens.getPrimaryKey()) == null)
            {
                cacheResult(tagsAndTokens);
            }
        }
    }


    /**
     * Clears the cache for all tags and tokenses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(TagsAndTokensImpl.class);
        finderCache.clearCache(TagsAndTokensImpl.class);
    }


    /**
     * Clears the cache for the tags and tokens.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TagsAndTokens tagsAndTokens)
    {
        entityCache.removeResult(TagsAndTokensImpl.class, tagsAndTokens);
    }


    @Override
    public void clearCache(List<TagsAndTokens> tagsAndTokenses)
    {
        for (TagsAndTokens tagsAndTokens : tagsAndTokenses)
        {
            entityCache.removeResult(TagsAndTokensImpl.class, tagsAndTokens);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(TagsAndTokensImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(TagsAndTokensImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(TagsAndTokensModelImpl tagsAndTokensModelImpl)
    {
        Object[] args = new Object[]{tagsAndTokensModelImpl.getEntity(), tagsAndTokensModelImpl.getEntityIndex(),
                tagsAndTokensModelImpl.getTagToken(), tagsAndTokensModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByEntityAndEntityIndexAndTagName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByEntityAndEntityIndexAndTagName, args, tagsAndTokensModelImpl);
    }


    /**
     * Creates a new tags and tokens with the primary key. Does not add the tags and
     * tokens to the database.
     *
     * @param tagsAndTokensPK the primary key for the new tags and tokens
     * @return the new tags and tokens
     */
    @Override
    public TagsAndTokens create(TagsAndTokensPK tagsAndTokensPK)
    {
        TagsAndTokens tagsAndTokens = new TagsAndTokensImpl();
        tagsAndTokens.setNew(true);
        tagsAndTokens.setPrimaryKey(tagsAndTokensPK);
        tagsAndTokens.setCompanyId(CompanyThreadLocal.getCompanyId());
        return tagsAndTokens;
    }


    /**
     * Removes the tags and tokens with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens that was removed
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens remove(TagsAndTokensPK tagsAndTokensPK) throws NoSuchTagsAndTokensException
    {
        return remove((Serializable) tagsAndTokensPK);
    }


    /**
     * Removes the tags and tokens with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the tags and tokens
     * @return the tags and tokens that was removed
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens remove(Serializable primaryKey) throws NoSuchTagsAndTokensException
    {
        Session session = null;
        try
        {
            session = openSession();
            TagsAndTokens tagsAndTokens = (TagsAndTokens) session.get(TagsAndTokensImpl.class, primaryKey);
            if (tagsAndTokens == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTagsAndTokensException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(tagsAndTokens);
        }
        catch (NoSuchTagsAndTokensException noSuchEntityException)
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
    protected TagsAndTokens removeImpl(TagsAndTokens tagsAndTokens)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(tagsAndTokens))
            {
                tagsAndTokens = (TagsAndTokens) session.get(TagsAndTokensImpl.class, tagsAndTokens.getPrimaryKeyObj());
            }
            if (tagsAndTokens != null)
            {
                session.delete(tagsAndTokens);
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
        if (tagsAndTokens != null)
        {
            clearCache(tagsAndTokens);
        }
        return tagsAndTokens;
    }


    @Override
    public TagsAndTokens updateImpl(TagsAndTokens tagsAndTokens)
    {
        boolean isNew = tagsAndTokens.isNew();
        if (!(tagsAndTokens instanceof TagsAndTokensModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(tagsAndTokens.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(tagsAndTokens);
                throw new IllegalArgumentException("Implement ModelWrapper in tagsAndTokens proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TagsAndTokens implementation " + tagsAndTokens.getClass());
        }
        TagsAndTokensModelImpl tagsAndTokensModelImpl = (TagsAndTokensModelImpl) tagsAndTokens;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(tagsAndTokens);
            }
            else
            {
                tagsAndTokens = (TagsAndTokens) session.merge(tagsAndTokens);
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
        entityCache.putResult(TagsAndTokensImpl.class, tagsAndTokensModelImpl, false, true);
        cacheUniqueFindersCache(tagsAndTokensModelImpl);
        if (isNew)
        {
            tagsAndTokens.setNew(false);
        }
        tagsAndTokens.resetOriginalValues();
        return tagsAndTokens;
    }


    /**
     * Returns the tags and tokens with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tags and tokens
     * @return the tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens findByPrimaryKey(Serializable primaryKey) throws NoSuchTagsAndTokensException
    {
        TagsAndTokens tagsAndTokens = fetchByPrimaryKey(primaryKey);
        if (tagsAndTokens == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTagsAndTokensException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return tagsAndTokens;
    }


    /**
     * Returns the tags and tokens with the primary key or throws a
     * <code>NoSuchTagsAndTokensException</code> if it could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens
     * @throws NoSuchTagsAndTokensException if a tags and tokens with the primary key
     *             could not be found
     */
    @Override
    public TagsAndTokens findByPrimaryKey(TagsAndTokensPK tagsAndTokensPK) throws NoSuchTagsAndTokensException
    {
        return findByPrimaryKey((Serializable) tagsAndTokensPK);
    }


    /**
     * Returns the tags and tokens with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tagsAndTokensPK the primary key of the tags and tokens
     * @return the tags and tokens, or <code>null</code> if a tags and tokens with the
     *         primary key could not be found
     */
    @Override
    public TagsAndTokens fetchByPrimaryKey(TagsAndTokensPK tagsAndTokensPK)
    {
        return fetchByPrimaryKey((Serializable) tagsAndTokensPK);
    }


    /**
     * Returns all the tags and tokenses.
     *
     * @return the tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @return the range of tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findAll(int start, int end, OrderByComparator<TagsAndTokens> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tags and tokenses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TagsAndTokensModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tags and tokenses
     * @param end the upper bound of the range of tags and tokenses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tags and tokenses
     */
    @Override
    public List<TagsAndTokens> findAll(int start, int end, OrderByComparator<TagsAndTokens> orderByComparator, boolean useFinderCache)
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
        List<TagsAndTokens> list = null;
        if (useFinderCache)
        {
            list = (List<TagsAndTokens>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TAGSANDTOKENS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TAGSANDTOKENS;
                sql = sql.concat(TagsAndTokensModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TagsAndTokens>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tags and tokenses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TagsAndTokens tagsAndTokens : findAll())
        {
            remove(tagsAndTokens);
        }
    }


    /**
     * Returns the number of tags and tokenses.
     *
     * @return the number of tags and tokenses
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
                Query query = session.createQuery(_SQL_COUNT_TAGSANDTOKENS);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "tagsAndTokensPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TAGSANDTOKENS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TagsAndTokensModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tags and tokens persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TagsAndTokensModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByTagsAndTokensByPlan = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByTagsAndTokensByPlan", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"entityindex", "companyId"}, true);
        _finderPathWithoutPaginationFindByTagsAndTokensByPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByTagsAndTokensByPlan",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"entityindex", "companyId"}, true);
        _finderPathCountByTagsAndTokensByPlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByTagsAndTokensByPlan",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"entityindex", "companyId"}, false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
        _finderPathFetchByEntityAndEntityIndexAndTagName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByEntityAndEntityIndexAndTagName",
                new String[]{String.class.getName(), Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"entity", "entityindex", "tag_token", "companyId"}, true);
        _finderPathCountByEntityAndEntityIndexAndTagName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByEntityAndEntityIndexAndTagName",
                new String[]{String.class.getName(), Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"entity", "entityindex", "tag_token", "companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(TagsAndTokensImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_TAGSANDTOKENS = "SELECT tagsAndTokens FROM TagsAndTokens tagsAndTokens";
    private static final String _SQL_SELECT_TAGSANDTOKENS_WHERE = "SELECT tagsAndTokens FROM TagsAndTokens tagsAndTokens WHERE ";
    private static final String _SQL_COUNT_TAGSANDTOKENS = "SELECT COUNT(tagsAndTokens) FROM TagsAndTokens tagsAndTokens";
    private static final String _SQL_COUNT_TAGSANDTOKENS_WHERE = "SELECT COUNT(tagsAndTokens) FROM TagsAndTokens tagsAndTokens WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "tagsAndTokens.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TagsAndTokens exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TagsAndTokens exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TagsAndTokensPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"entityIndex", "tagToken"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"entity", "entityIndex", "tagToken"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TagsAndTokensModelArgumentsResolver implements ArgumentsResolver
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
            TagsAndTokensModelImpl tagsAndTokensModelImpl = (TagsAndTokensModelImpl) baseModel;
            long columnBitmask = tagsAndTokensModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(tagsAndTokensModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= tagsAndTokensModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(tagsAndTokensModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TagsAndTokensImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TagsAndTokensTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TagsAndTokensModelImpl tagsAndTokensModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = tagsAndTokensModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = tagsAndTokensModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}