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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptsException;
import com.alepo.se.crm.provisioning.model.ProvisioningScripts;
import com.alepo.se.crm.provisioning.model.ProvisioningScriptsTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptsImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptsModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningScriptsPersistence;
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
 * The persistence implementation for the provisioning scripts service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningScriptsPersistence.class, BasePersistence.class})
public class ProvisioningScriptsPersistenceImpl extends BasePersistenceImpl<ProvisioningScripts> implements ProvisioningScriptsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningScriptsUtil</code> to access the provisioning scripts
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningScriptsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByScriptName;
    private FinderPath _finderPathCountByScriptName;


    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchProvisioningScriptsException</code> if it could not be found.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    @Override
    public ProvisioningScripts findByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = fetchByScriptName(scriptName, companyId);
        if (provisioningScripts == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("scriptName=");
            sb.append(scriptName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningScriptsException(sb.toString());
        }
        return provisioningScripts;
    }


    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    @Override
    public ProvisioningScripts fetchByScriptName(String scriptName, long companyId)
    {
        return fetchByScriptName(scriptName, companyId, true);
    }


    /**
     * Returns the provisioning scripts where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    @Override
    public ProvisioningScripts fetchByScriptName(String scriptName, long companyId, boolean useFinderCache)
    {
        scriptName = Objects.toString(scriptName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{scriptName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByScriptName, finderArgs);
        }
        if (result instanceof ProvisioningScripts)
        {
            ProvisioningScripts provisioningScripts = (ProvisioningScripts) result;
            if (!Objects.equals(scriptName, provisioningScripts.getScriptName()) || (companyId != provisioningScripts.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PROVISIONINGSCRIPTS_WHERE);
            boolean bindScriptName = false;
            if (scriptName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_3);
            }
            else
            {
                bindScriptName = true;
                sb.append(_FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_2);
            }
            sb.append(_FINDER_COLUMN_SCRIPTNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindScriptName)
                {
                    queryPos.add(scriptName);
                }
                queryPos.add(companyId);
                List<ProvisioningScripts> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByScriptName, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningScripts provisioningScripts = list.get(0);
                    result = provisioningScripts;
                    cacheResult(provisioningScripts);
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
            return (ProvisioningScripts) result;
        }
    }


    /**
     * Removes the provisioning scripts where scriptName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the provisioning scripts that was removed
     */
    @Override
    public ProvisioningScripts removeByScriptName(String scriptName, long companyId) throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = findByScriptName(scriptName, companyId);
        return remove(provisioningScripts);
    }


    /**
     * Returns the number of provisioning scriptses where scriptName = &#63; and companyId
     * = &#63;.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the number of matching provisioning scriptses
     */
    @Override
    public int countByScriptName(String scriptName, long companyId)
    {
        scriptName = Objects.toString(scriptName, "");
        FinderPath finderPath = _finderPathCountByScriptName;
        Object[] finderArgs = new Object[]{scriptName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PROVISIONINGSCRIPTS_WHERE);
            boolean bindScriptName = false;
            if (scriptName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_3);
            }
            else
            {
                bindScriptName = true;
                sb.append(_FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_2);
            }
            sb.append(_FINDER_COLUMN_SCRIPTNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindScriptName)
                {
                    queryPos.add(scriptName);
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

    private static final String _FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_2 = "provisioningScripts.scriptName = ? AND ";
    private static final String _FINDER_COLUMN_SCRIPTNAME_SCRIPTNAME_3 = "(provisioningScripts.scriptName IS NULL OR provisioningScripts.scriptName = '') AND ";
    private static final String _FINDER_COLUMN_SCRIPTNAME_COMPANYID_2 = "provisioningScripts.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the provisioning scriptses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @return the range of matching provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningScripts> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning scriptses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningScripts> orderByComparator,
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
        List<ProvisioningScripts> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningScripts>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningScripts provisioningScripts : list)
                {
                    if (companyId != provisioningScripts.getCompanyId())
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
            sb.append(_SQL_SELECT_PROVISIONINGSCRIPTS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningScriptsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ProvisioningScripts>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    @Override
    public ProvisioningScripts findByCompanyId_First(long companyId, OrderByComparator<ProvisioningScripts> orderByComparator)
            throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = fetchByCompanyId_First(companyId, orderByComparator);
        if (provisioningScripts != null)
        {
            return provisioningScripts;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningScriptsException(sb.toString());
    }


    /**
     * Returns the first provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    @Override
    public ProvisioningScripts fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningScripts> orderByComparator)
    {
        List<ProvisioningScripts> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a matching provisioning scripts could
     *             not be found
     */
    @Override
    public ProvisioningScripts findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningScripts> orderByComparator)
            throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = fetchByCompanyId_Last(companyId, orderByComparator);
        if (provisioningScripts != null)
        {
            return provisioningScripts;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningScriptsException(sb.toString());
    }


    /**
     * Returns the last provisioning scripts in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning scripts, or <code>null</code> if a matching
     *         provisioning scripts could not be found
     */
    @Override
    public ProvisioningScripts fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningScripts> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningScripts> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning scriptses before and after the current provisioning
     * scripts in the ordered set where companyId = &#63;.
     *
     * @param scriptIndex the primary key of the current provisioning scripts
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningScripts[] findByCompanyId_PrevAndNext(long scriptIndex, long companyId,
            OrderByComparator<ProvisioningScripts> orderByComparator) throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = findByPrimaryKey(scriptIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningScripts[] array = new ProvisioningScriptsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, provisioningScripts, companyId, orderByComparator, true);
            array[1] = provisioningScripts;
            array[2] = getByCompanyId_PrevAndNext(session, provisioningScripts, companyId, orderByComparator, false);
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


    protected ProvisioningScripts getByCompanyId_PrevAndNext(Session session, ProvisioningScripts provisioningScripts, long companyId,
            OrderByComparator<ProvisioningScripts> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGSCRIPTS_WHERE);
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
            sb.append(ProvisioningScriptsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningScripts))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningScripts> list = query.list();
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
     * Removes all the provisioning scriptses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ProvisioningScripts provisioningScripts : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningScripts);
        }
    }


    /**
     * Returns the number of provisioning scriptses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning scriptses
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
            sb.append(_SQL_COUNT_PROVISIONINGSCRIPTS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "provisioningScripts.companyId = ?";


    public ProvisioningScriptsPersistenceImpl()
    {
        setModelClass(ProvisioningScripts.class);
        setModelImplClass(ProvisioningScriptsImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningScriptsTable.INSTANCE);
    }


    /**
     * Caches the provisioning scripts in the entity cache if it is enabled.
     *
     * @param provisioningScripts the provisioning scripts
     */
    @Override
    public void cacheResult(ProvisioningScripts provisioningScripts)
    {
        entityCache.putResult(ProvisioningScriptsImpl.class, provisioningScripts.getPrimaryKey(), provisioningScripts);
        finderCache.putResult(_finderPathFetchByScriptName, new Object[]{provisioningScripts.getScriptName(), provisioningScripts.getCompanyId()},
                provisioningScripts);
    }


    /**
     * Caches the provisioning scriptses in the entity cache if it is enabled.
     *
     * @param provisioningScriptses the provisioning scriptses
     */
    @Override
    public void cacheResult(List<ProvisioningScripts> provisioningScriptses)
    {
        for (ProvisioningScripts provisioningScripts : provisioningScriptses)
        {
            if (entityCache.getResult(ProvisioningScriptsImpl.class, provisioningScripts.getPrimaryKey()) == null)
            {
                cacheResult(provisioningScripts);
            }
        }
    }


    /**
     * Clears the cache for all provisioning scriptses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ProvisioningScriptsImpl.class);
        finderCache.clearCache(ProvisioningScriptsImpl.class);
    }


    /**
     * Clears the cache for the provisioning scripts.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningScripts provisioningScripts)
    {
        entityCache.removeResult(ProvisioningScriptsImpl.class, provisioningScripts);
    }


    @Override
    public void clearCache(List<ProvisioningScripts> provisioningScriptses)
    {
        for (ProvisioningScripts provisioningScripts : provisioningScriptses)
        {
            entityCache.removeResult(ProvisioningScriptsImpl.class, provisioningScripts);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ProvisioningScriptsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ProvisioningScriptsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ProvisioningScriptsModelImpl provisioningScriptsModelImpl)
    {
        Object[] args = new Object[]{provisioningScriptsModelImpl.getScriptName(), provisioningScriptsModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByScriptName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByScriptName, args, provisioningScriptsModelImpl);
    }


    /**
     * Creates a new provisioning scripts with the primary key. Does not add the
     * provisioning scripts to the database.
     *
     * @param scriptIndex the primary key for the new provisioning scripts
     * @return the new provisioning scripts
     */
    @Override
    public ProvisioningScripts create(long scriptIndex)
    {
        ProvisioningScripts provisioningScripts = new ProvisioningScriptsImpl();
        provisioningScripts.setNew(true);
        provisioningScripts.setPrimaryKey(scriptIndex);
        provisioningScripts.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningScripts;
    }


    /**
     * Removes the provisioning scripts with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts that was removed
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningScripts remove(long scriptIndex) throws NoSuchProvisioningScriptsException
    {
        return remove((Serializable) scriptIndex);
    }


    /**
     * Removes the provisioning scripts with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning scripts
     * @return the provisioning scripts that was removed
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningScripts remove(Serializable primaryKey) throws NoSuchProvisioningScriptsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningScripts provisioningScripts = (ProvisioningScripts) session.get(ProvisioningScriptsImpl.class, primaryKey);
            if (provisioningScripts == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningScriptsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningScripts);
        }
        catch (NoSuchProvisioningScriptsException noSuchEntityException)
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
    protected ProvisioningScripts removeImpl(ProvisioningScripts provisioningScripts)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningScripts))
            {
                provisioningScripts = (ProvisioningScripts) session.get(ProvisioningScriptsImpl.class, provisioningScripts.getPrimaryKeyObj());
            }
            if (provisioningScripts != null)
            {
                session.delete(provisioningScripts);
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
        if (provisioningScripts != null)
        {
            clearCache(provisioningScripts);
        }
        return provisioningScripts;
    }


    @Override
    public ProvisioningScripts updateImpl(ProvisioningScripts provisioningScripts)
    {
        boolean isNew = provisioningScripts.isNew();
        if (!(provisioningScripts instanceof ProvisioningScriptsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningScripts.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningScripts);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningScripts proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ProvisioningScripts implementation " + provisioningScripts.getClass());
        }
        ProvisioningScriptsModelImpl provisioningScriptsModelImpl = (ProvisioningScriptsModelImpl) provisioningScripts;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Date now = new Date();
        if (isNew && (provisioningScripts.getCreateDate() == null))
        {
            if (serviceContext == null)
            {
                provisioningScripts.setCreateDate(now);
            }
            else
            {
                provisioningScripts.setCreateDate(serviceContext.getCreateDate(now));
            }
        }
        if (!provisioningScriptsModelImpl.hasSetModifiedDate())
        {
            if (serviceContext == null)
            {
                provisioningScripts.setModifiedDate(now);
            }
            else
            {
                provisioningScripts.setModifiedDate(serviceContext.getModifiedDate(now));
            }
        }
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningScripts);
            }
            else
            {
                provisioningScripts = (ProvisioningScripts) session.merge(provisioningScripts);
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
        entityCache.putResult(ProvisioningScriptsImpl.class, provisioningScriptsModelImpl, false, true);
        cacheUniqueFindersCache(provisioningScriptsModelImpl);
        if (isNew)
        {
            provisioningScripts.setNew(false);
        }
        provisioningScripts.resetOriginalValues();
        return provisioningScripts;
    }


    /**
     * Returns the provisioning scripts with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning scripts
     * @return the provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningScripts findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningScriptsException
    {
        ProvisioningScripts provisioningScripts = fetchByPrimaryKey(primaryKey);
        if (provisioningScripts == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningScriptsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningScripts;
    }


    /**
     * Returns the provisioning scripts with the primary key or throws a
     * <code>NoSuchProvisioningScriptsException</code> if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts
     * @throws NoSuchProvisioningScriptsException if a provisioning scripts with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningScripts findByPrimaryKey(long scriptIndex) throws NoSuchProvisioningScriptsException
    {
        return findByPrimaryKey((Serializable) scriptIndex);
    }


    /**
     * Returns the provisioning scripts with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts, or <code>null</code> if a provisioning scripts
     *         with the primary key could not be found
     */
    @Override
    public ProvisioningScripts fetchByPrimaryKey(long scriptIndex)
    {
        return fetchByPrimaryKey((Serializable) scriptIndex);
    }


    /**
     * Returns all the provisioning scriptses.
     *
     * @return the provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @return the range of provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findAll(int start, int end, OrderByComparator<ProvisioningScripts> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning scriptses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning scriptses
     */
    @Override
    public List<ProvisioningScripts> findAll(int start, int end, OrderByComparator<ProvisioningScripts> orderByComparator, boolean useFinderCache)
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
        List<ProvisioningScripts> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningScripts>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGSCRIPTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGSCRIPTS;
                sql = sql.concat(ProvisioningScriptsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningScripts>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the provisioning scriptses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningScripts provisioningScripts : findAll())
        {
            remove(provisioningScripts);
        }
    }


    /**
     * Returns the number of provisioning scriptses.
     *
     * @return the number of provisioning scriptses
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
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGSCRIPTS);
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
        return "scriptIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGSCRIPTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningScriptsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning scripts persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ProvisioningScriptsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByScriptName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByScriptName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"scriptName", "companyId"}, true);
        _finderPathCountByScriptName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByScriptName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"scriptName", "companyId"}, false);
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
        entityCache.removeCache(ProvisioningScriptsImpl.class.getName());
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
    private static final String _SQL_SELECT_PROVISIONINGSCRIPTS = "SELECT provisioningScripts FROM ProvisioningScripts provisioningScripts";
    private static final String _SQL_SELECT_PROVISIONINGSCRIPTS_WHERE = "SELECT provisioningScripts FROM ProvisioningScripts provisioningScripts WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGSCRIPTS = "SELECT COUNT(provisioningScripts) FROM ProvisioningScripts provisioningScripts";
    private static final String _SQL_COUNT_PROVISIONINGSCRIPTS_WHERE = "SELECT COUNT(provisioningScripts) FROM ProvisioningScripts provisioningScripts WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningScripts.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningScripts exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningScripts exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningScriptsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningScriptsModelArgumentsResolver implements ArgumentsResolver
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
            ProvisioningScriptsModelImpl provisioningScriptsModelImpl = (ProvisioningScriptsModelImpl) baseModel;
            long columnBitmask = provisioningScriptsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningScriptsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningScriptsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningScriptsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningScriptsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningScriptsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningScriptsModelImpl provisioningScriptsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningScriptsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningScriptsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}