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
package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException;
import com.alepo.se.administrator.model.CustomFieldsEntity;
import com.alepo.se.administrator.model.CustomFieldsEntityTable;
import com.alepo.se.administrator.model.impl.CustomFieldsEntityImpl;
import com.alepo.se.administrator.model.impl.CustomFieldsEntityModelImpl;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
 * The persistence implementation for the custom fields entity service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CustomFieldsEntityPersistence.class, BasePersistence.class})
public class CustomFieldsEntityPersistenceImpl extends BasePersistenceImpl<CustomFieldsEntity> implements CustomFieldsEntityPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CustomFieldsEntityUtil</code> to access the custom fields entity persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CustomFieldsEntityImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByEntityName;
    private FinderPath _finderPathWithoutPaginationFindByEntityName;
    private FinderPath _finderPathCountByEntityName;


    /**
     * Returns all the custom fields entities where entityName = &#63; and companyId =
     * &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByEntityName(String entityName, long companyId)
    {
        return findByEntityName(entityName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the custom fields entities where entityName = &#63; and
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
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end)
    {
        return findByEntityName(entityName, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the custom fields entities where entityName = &#63;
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
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return findByEntityName(entityName, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the custom fields entities where entityName = &#63;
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
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache)
    {
        entityName = Objects.toString(entityName, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByEntityName;
                finderArgs = new Object[]{entityName, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByEntityName;
            finderArgs = new Object[]{entityName, companyId, start, end, orderByComparator};
        }
        List<CustomFieldsEntity> list = null;
        if (useFinderCache)
        {
            list = (List<CustomFieldsEntity>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CustomFieldsEntity customFieldsEntity : list)
                {
                    if (!entityName.equals(customFieldsEntity.getEntityName()) || (companyId != customFieldsEntity.getCompanyId()))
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
            sb.append(_SQL_SELECT_CUSTOMFIELDSENTITY_WHERE);
            boolean bindEntityName = false;
            if (entityName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_3);
            }
            else
            {
                bindEntityName = true;
                sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYNAME_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CustomFieldsEntityModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEntityName)
                {
                    queryPos.add(entityName);
                }
                queryPos.add(companyId);
                list = (List<CustomFieldsEntity>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    @Override
    public CustomFieldsEntity findByEntityName_First(String entityName, long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = fetchByEntityName_First(entityName, companyId, orderByComparator);
        if (customFieldsEntity != null)
        {
            return customFieldsEntity;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("entityName=");
        sb.append(entityName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomFieldsEntityException(sb.toString());
    }


    /**
     * Returns the first custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    @Override
    public CustomFieldsEntity fetchByEntityName_First(String entityName, long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        List<CustomFieldsEntity> list = findByEntityName(entityName, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    @Override
    public CustomFieldsEntity findByEntityName_Last(String entityName, long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = fetchByEntityName_Last(entityName, companyId, orderByComparator);
        if (customFieldsEntity != null)
        {
            return customFieldsEntity;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("entityName=");
        sb.append(entityName);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomFieldsEntityException(sb.toString());
    }


    /**
     * Returns the last custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    @Override
    public CustomFieldsEntity fetchByEntityName_Last(String entityName, long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        int count = countByEntityName(entityName, companyId);
        if (count == 0)
        {
            return null;
        }
        List<CustomFieldsEntity> list = findByEntityName(entityName, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the custom fields entities before and after the current custom fields
     * entity in the ordered set where entityName = &#63; and companyId = &#63;.
     *
     * @param customFieldsEntityPK the primary key of the current custom fields entity
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity[] findByEntityName_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, String entityName, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException
    {
        entityName = Objects.toString(entityName, "");
        CustomFieldsEntity customFieldsEntity = findByPrimaryKey(customFieldsEntityPK);
        Session session = null;
        try
        {
            session = openSession();
            CustomFieldsEntity[] array = new CustomFieldsEntityImpl[3];
            array[0] = getByEntityName_PrevAndNext(session, customFieldsEntity, entityName, companyId, orderByComparator, true);
            array[1] = customFieldsEntity;
            array[2] = getByEntityName_PrevAndNext(session, customFieldsEntity, entityName, companyId, orderByComparator, false);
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


    protected CustomFieldsEntity getByEntityName_PrevAndNext(Session session, CustomFieldsEntity customFieldsEntity, String entityName,
            long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CUSTOMFIELDSENTITY_WHERE);
        boolean bindEntityName = false;
        if (entityName.isEmpty())
        {
            sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_3);
        }
        else
        {
            bindEntityName = true;
            sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_2);
        }
        sb.append(_FINDER_COLUMN_ENTITYNAME_COMPANYID_2);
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
            sb.append(CustomFieldsEntityModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindEntityName)
        {
            queryPos.add(entityName);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(customFieldsEntity))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CustomFieldsEntity> list = query.list();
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
     * Removes all the custom fields entities where entityName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     */
    @Override
    public void removeByEntityName(String entityName, long companyId)
    {
        for (CustomFieldsEntity customFieldsEntity : findByEntityName(entityName, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(customFieldsEntity);
        }
    }


    /**
     * Returns the number of custom fields entities where entityName = &#63; and companyId
     * = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the number of matching custom fields entities
     */
    @Override
    public int countByEntityName(String entityName, long companyId)
    {
        entityName = Objects.toString(entityName, "");
        FinderPath finderPath = _finderPathCountByEntityName;
        Object[] finderArgs = new Object[]{entityName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CUSTOMFIELDSENTITY_WHERE);
            boolean bindEntityName = false;
            if (entityName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_3);
            }
            else
            {
                bindEntityName = true;
                sb.append(_FINDER_COLUMN_ENTITYNAME_ENTITYNAME_2);
            }
            sb.append(_FINDER_COLUMN_ENTITYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindEntityName)
                {
                    queryPos.add(entityName);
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

    private static final String _FINDER_COLUMN_ENTITYNAME_ENTITYNAME_2 = "customFieldsEntity.id.entityName = ? AND ";
    private static final String _FINDER_COLUMN_ENTITYNAME_ENTITYNAME_3 = "(customFieldsEntity.id.entityName IS NULL OR customFieldsEntity.id.entityName = '') AND ";
    private static final String _FINDER_COLUMN_ENTITYNAME_COMPANYID_2 = "customFieldsEntity.id.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator,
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
        List<CustomFieldsEntity> list = null;
        if (useFinderCache)
        {
            list = (List<CustomFieldsEntity>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CustomFieldsEntity customFieldsEntity : list)
                {
                    if (companyId != customFieldsEntity.getCompanyId())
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
            sb.append(_SQL_SELECT_CUSTOMFIELDSENTITY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CustomFieldsEntityModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CustomFieldsEntity>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    @Override
    public CustomFieldsEntity findByCompanyId_First(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = fetchByCompanyId_First(companyId, orderByComparator);
        if (customFieldsEntity != null)
        {
            return customFieldsEntity;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomFieldsEntityException(sb.toString());
    }


    /**
     * Returns the first custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    @Override
    public CustomFieldsEntity fetchByCompanyId_First(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        List<CustomFieldsEntity> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    @Override
    public CustomFieldsEntity findByCompanyId_Last(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = fetchByCompanyId_Last(companyId, orderByComparator);
        if (customFieldsEntity != null)
        {
            return customFieldsEntity;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomFieldsEntityException(sb.toString());
    }


    /**
     * Returns the last custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    @Override
    public CustomFieldsEntity fetchByCompanyId_Last(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CustomFieldsEntity> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the custom fields entities before and after the current custom fields
     * entity in the ordered set where companyId = &#63;.
     *
     * @param customFieldsEntityPK the primary key of the current custom fields entity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity[] findByCompanyId_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = findByPrimaryKey(customFieldsEntityPK);
        Session session = null;
        try
        {
            session = openSession();
            CustomFieldsEntity[] array = new CustomFieldsEntityImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, customFieldsEntity, companyId, orderByComparator, true);
            array[1] = customFieldsEntity;
            array[2] = getByCompanyId_PrevAndNext(session, customFieldsEntity, companyId, orderByComparator, false);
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


    protected CustomFieldsEntity getByCompanyId_PrevAndNext(Session session, CustomFieldsEntity customFieldsEntity, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CUSTOMFIELDSENTITY_WHERE);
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
            sb.append(CustomFieldsEntityModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(customFieldsEntity))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CustomFieldsEntity> list = query.list();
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
     * Removes all the custom fields entities where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CustomFieldsEntity customFieldsEntity : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(customFieldsEntity);
        }
    }


    /**
     * Returns the number of custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching custom fields entities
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
            sb.append(_SQL_COUNT_CUSTOMFIELDSENTITY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "customFieldsEntity.id.companyId = ?";


    public CustomFieldsEntityPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("orderNumber", "OrderNumber");
        setDBColumnNames(dbColumnNames);
        setModelClass(CustomFieldsEntity.class);
        setModelImplClass(CustomFieldsEntityImpl.class);
        setModelPKClass(CustomFieldsEntityPK.class);
        setTable(CustomFieldsEntityTable.INSTANCE);
    }


    /**
     * Caches the custom fields entity in the entity cache if it is enabled.
     *
     * @param customFieldsEntity the custom fields entity
     */
    @Override
    public void cacheResult(CustomFieldsEntity customFieldsEntity)
    {
        entityCache.putResult(CustomFieldsEntityImpl.class, customFieldsEntity.getPrimaryKey(), customFieldsEntity);
    }


    /**
     * Caches the custom fields entities in the entity cache if it is enabled.
     *
     * @param customFieldsEntities the custom fields entities
     */
    @Override
    public void cacheResult(List<CustomFieldsEntity> customFieldsEntities)
    {
        for (CustomFieldsEntity customFieldsEntity : customFieldsEntities)
        {
            if (entityCache.getResult(CustomFieldsEntityImpl.class, customFieldsEntity.getPrimaryKey()) == null)
            {
                cacheResult(customFieldsEntity);
            }
        }
    }


    /**
     * Clears the cache for all custom fields entities.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(CustomFieldsEntityImpl.class);
        finderCache.clearCache(CustomFieldsEntityImpl.class);
    }


    /**
     * Clears the cache for the custom fields entity.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CustomFieldsEntity customFieldsEntity)
    {
        entityCache.removeResult(CustomFieldsEntityImpl.class, customFieldsEntity);
    }


    @Override
    public void clearCache(List<CustomFieldsEntity> customFieldsEntities)
    {
        for (CustomFieldsEntity customFieldsEntity : customFieldsEntities)
        {
            entityCache.removeResult(CustomFieldsEntityImpl.class, customFieldsEntity);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(CustomFieldsEntityImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(CustomFieldsEntityImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new custom fields entity with the primary key. Does not add the custom
     * fields entity to the database.
     *
     * @param customFieldsEntityPK the primary key for the new custom fields entity
     * @return the new custom fields entity
     */
    @Override
    public CustomFieldsEntity create(CustomFieldsEntityPK customFieldsEntityPK)
    {
        CustomFieldsEntity customFieldsEntity = new CustomFieldsEntityImpl();
        customFieldsEntity.setNew(true);
        customFieldsEntity.setPrimaryKey(customFieldsEntityPK);
        customFieldsEntity.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customFieldsEntity;
    }


    /**
     * Removes the custom fields entity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity that was removed
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity remove(CustomFieldsEntityPK customFieldsEntityPK) throws NoSuchCustomFieldsEntityException
    {
        return remove((Serializable) customFieldsEntityPK);
    }


    /**
     * Removes the custom fields entity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the custom fields entity
     * @return the custom fields entity that was removed
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity remove(Serializable primaryKey) throws NoSuchCustomFieldsEntityException
    {
        Session session = null;
        try
        {
            session = openSession();
            CustomFieldsEntity customFieldsEntity = (CustomFieldsEntity) session.get(CustomFieldsEntityImpl.class, primaryKey);
            if (customFieldsEntity == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCustomFieldsEntityException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(customFieldsEntity);
        }
        catch (NoSuchCustomFieldsEntityException noSuchEntityException)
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
    protected CustomFieldsEntity removeImpl(CustomFieldsEntity customFieldsEntity)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(customFieldsEntity))
            {
                customFieldsEntity = (CustomFieldsEntity) session.get(CustomFieldsEntityImpl.class, customFieldsEntity.getPrimaryKeyObj());
            }
            if (customFieldsEntity != null)
            {
                session.delete(customFieldsEntity);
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
        if (customFieldsEntity != null)
        {
            clearCache(customFieldsEntity);
        }
        return customFieldsEntity;
    }


    @Override
    public CustomFieldsEntity updateImpl(CustomFieldsEntity customFieldsEntity)
    {
        boolean isNew = customFieldsEntity.isNew();
        if (!(customFieldsEntity instanceof CustomFieldsEntityModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(customFieldsEntity.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(customFieldsEntity);
                throw new IllegalArgumentException("Implement ModelWrapper in customFieldsEntity proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom CustomFieldsEntity implementation " + customFieldsEntity.getClass());
        }
        CustomFieldsEntityModelImpl customFieldsEntityModelImpl = (CustomFieldsEntityModelImpl) customFieldsEntity;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(customFieldsEntity);
            }
            else
            {
                customFieldsEntity = (CustomFieldsEntity) session.merge(customFieldsEntity);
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
        entityCache.putResult(CustomFieldsEntityImpl.class, customFieldsEntityModelImpl, false, true);
        if (isNew)
        {
            customFieldsEntity.setNew(false);
        }
        customFieldsEntity.resetOriginalValues();
        return customFieldsEntity;
    }


    /**
     * Returns the custom fields entity with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity findByPrimaryKey(Serializable primaryKey) throws NoSuchCustomFieldsEntityException
    {
        CustomFieldsEntity customFieldsEntity = fetchByPrimaryKey(primaryKey);
        if (customFieldsEntity == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCustomFieldsEntityException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return customFieldsEntity;
    }


    /**
     * Returns the custom fields entity with the primary key or throws a
     * <code>NoSuchCustomFieldsEntityException</code> if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    @Override
    public CustomFieldsEntity findByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK) throws NoSuchCustomFieldsEntityException
    {
        return findByPrimaryKey((Serializable) customFieldsEntityPK);
    }


    /**
     * Returns the custom fields entity with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity, or <code>null</code> if a custom fields entity
     *         with the primary key could not be found
     */
    @Override
    public CustomFieldsEntity fetchByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK)
    {
        return fetchByPrimaryKey((Serializable) customFieldsEntityPK);
    }


    /**
     * Returns all the custom fields entities.
     *
     * @return the custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findAll(int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of custom fields entities
     */
    @Override
    public List<CustomFieldsEntity> findAll(int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache)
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
        List<CustomFieldsEntity> list = null;
        if (useFinderCache)
        {
            list = (List<CustomFieldsEntity>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CUSTOMFIELDSENTITY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CUSTOMFIELDSENTITY;
                sql = sql.concat(CustomFieldsEntityModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CustomFieldsEntity>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the custom fields entities from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CustomFieldsEntity customFieldsEntity : findAll())
        {
            remove(customFieldsEntity);
        }
    }


    /**
     * Returns the number of custom fields entities.
     *
     * @return the number of custom fields entities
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
                Query query = session.createQuery(_SQL_COUNT_CUSTOMFIELDSENTITY);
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
        return "customFieldsEntityPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CUSTOMFIELDSENTITY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CustomFieldsEntityModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the custom fields entity persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CustomFieldsEntityModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByEntityName = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByEntityName", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"entityName", "companyId"}, true);
        _finderPathWithoutPaginationFindByEntityName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByEntityName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"entityName", "companyId"}, true);
        _finderPathCountByEntityName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByEntityName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"entityName", "companyId"}, false);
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
        entityCache.removeCache(CustomFieldsEntityImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_CUSTOMFIELDSENTITY = "SELECT customFieldsEntity FROM CustomFieldsEntity customFieldsEntity";
    private static final String _SQL_SELECT_CUSTOMFIELDSENTITY_WHERE = "SELECT customFieldsEntity FROM CustomFieldsEntity customFieldsEntity WHERE ";
    private static final String _SQL_COUNT_CUSTOMFIELDSENTITY = "SELECT COUNT(customFieldsEntity) FROM CustomFieldsEntity customFieldsEntity";
    private static final String _SQL_COUNT_CUSTOMFIELDSENTITY_WHERE = "SELECT COUNT(customFieldsEntity) FROM CustomFieldsEntity customFieldsEntity WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "customFieldsEntity.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CustomFieldsEntity exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CustomFieldsEntity exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CustomFieldsEntityPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"orderNumber"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"companyId", "entityName", "fieldName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CustomFieldsEntityModelArgumentsResolver implements ArgumentsResolver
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
            CustomFieldsEntityModelImpl customFieldsEntityModelImpl = (CustomFieldsEntityModelImpl) baseModel;
            long columnBitmask = customFieldsEntityModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(customFieldsEntityModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= customFieldsEntityModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(customFieldsEntityModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CustomFieldsEntityImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CustomFieldsEntityTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CustomFieldsEntityModelImpl customFieldsEntityModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = customFieldsEntityModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = customFieldsEntityModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}