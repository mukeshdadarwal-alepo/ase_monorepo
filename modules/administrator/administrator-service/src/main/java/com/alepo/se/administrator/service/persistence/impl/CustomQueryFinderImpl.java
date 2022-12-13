package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.service.persistence.CustomQueryFinder;
import com.alepo.se.administrator.specs.QueryContext;
import com.liferay.portal.dao.orm.hibernate.SessionFactoryImpl;
import com.liferay.portal.dao.orm.hibernate.VerifySessionFactoryWrapper;
import com.liferay.portal.kernel.dao.jdbc.DataSourceFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.spring.hibernate.PortletHibernateConfiguration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang.StringUtils;
import org.hibernate.engine.SessionFactoryImplementor;
import org.osgi.service.component.annotations.Component;


@Component(service = CustomQueryFinder.class)
public class CustomQueryFinderImpl extends CustomQueryFinderBaseImpl implements CustomQueryFinder
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CustomQueryFinderImpl.class);


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param maxCount the max count
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(customQuery);
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = openSession();
            if (filterClause != null && !filterClause.isEmpty())
            {
                for (Iterator iterator = filterClause.keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = filterClause.get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (entityMap != null && !entityMap.isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = entityMap.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (filters != null)
            {
                for (int i = 0; i < filters.length; i++)
                {
                    qPos.add(filters[i]);
                }
            }
            query.setFirstResult(startCount);
            query.setMaxResults(maxCount);
            long startTime = System.currentTimeMillis();
            queryList = query.list();
            if (logger.isDebugEnabled())
            {
                StringBuffer buff = new StringBuffer("Executing Query [\n\t" + queryString.toString() + "\n]");
                buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Fetched ["
                        + queryList.size() + "]");
                logger.trace(buff.toString());
            }
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return queryList;
    }


    private Session getSecondarySessionIfConfigured(String hibernateSessionId)
    {
        Session openSession = null;
        try
        {
            if ("secondarySessionFactory".equalsIgnoreCase(hibernateSessionId))
            {
                DataSource dataSource = DataSourceFactoryUtil.initDataSource(PropsUtil.getProperties("jdbc.secondary.", true));
                ClassLoader classLoader = getClass().getClassLoader();
                PortletHibernateConfiguration portletHibernateConfiguration = new PortletHibernateConfiguration(classLoader, dataSource);
                SessionFactoryImplementor _sessionFactoryImplementor = (SessionFactoryImplementor) portletHibernateConfiguration
                        .buildSessionFactory();
                SessionFactoryImpl sessionFactoryImpl = new SessionFactoryImpl();
                sessionFactoryImpl.setSessionFactoryClassLoader(classLoader);
                sessionFactoryImpl.setSessionFactoryImplementor(_sessionFactoryImplementor);
                SessionFactory sessionFactory = VerifySessionFactoryWrapper.createVerifySessionFactoryWrapper(sessionFactoryImpl);
                setSessionFactory(sessionFactory);
                openSession = sessionFactory.openSession();
            }
            else
            {
                DataSource dataSource = DataSourceFactoryUtil.initDataSource(PropsUtil.getProperties("jdbc.read.", true));
                ClassLoader classLoader = getClass().getClassLoader();
                PortletHibernateConfiguration portletHibernateConfiguration = new PortletHibernateConfiguration(classLoader, dataSource);
                SessionFactoryImplementor _sessionFactoryImplementor = (SessionFactoryImplementor) portletHibernateConfiguration
                        .buildSessionFactory();
                SessionFactoryImpl sessionFactoryImpl = new SessionFactoryImpl();
                sessionFactoryImpl.setSessionFactoryClassLoader(classLoader);
                sessionFactoryImpl.setSessionFactoryImplementor(_sessionFactoryImplementor);
                SessionFactory sessionFactory = VerifySessionFactoryWrapper.createVerifySessionFactoryWrapper(sessionFactoryImpl);
                setSessionFactory(sessionFactory);
                openSession = sessionFactory.openSession();
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return openSession;
    }


    /**
     * Queries the result set iterator.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param endCount the end count
     * @return the iterator
     * @throws SystemException the system exception
     */
    public Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int endCount) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(customQuery);
        try
        {
            session = openSession();
            if (filterClause != null && !filterClause.isEmpty())
            {
                for (Iterator iterator = filterClause.keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = filterClause.get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (entityMap != null && !entityMap.isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = entityMap.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (filters != null)
            {
                for (int i = 0; i < filters.length; i++)
                {
                    qPos.add(filters[i]);
                }
            }
            logger.trace("Executing Query [\n\t" + queryString.toString() + "\n]");
            query.setFirstResult(startCount);
            query.setMaxResults(endCount);
            return query.iterate();
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return null;
    }


    /**
     * Queries the result set.
     *
     * @param queryContext the query context
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(QueryContext queryContext) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(queryContext.getCustomQuery());
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = getSecondarySessionIfConfigured(queryContext.getHibernateSessionId());
            if (queryContext.getFilterClause() != null && !queryContext.getFilterClause().isEmpty())
            {
                for (Iterator iterator = queryContext.getFilterClause().keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = queryContext.getFilterClause().get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (queryContext.getEntityMap() != null && !queryContext.getEntityMap().isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = queryContext.getEntityMap().entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (queryContext.getFilters() != null)
            {
                for (int i = 0; i < queryContext.getFilters().length; i++)
                {
                    qPos.add(queryContext.getFilters()[i]);
                }
            }
            query.setFirstResult(queryContext.getStartCount());
            query.setMaxResults(queryContext.getMaxCount());
            long startTime = System.currentTimeMillis();
            queryList = query.list();
            if (logger.isDebugEnabled())
            {
                StringBuffer buff = new StringBuffer("Executing Query [\n\t" + queryString.toString() + "\n]");
                buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Fetched ["
                        + queryList.size() + "]");
                logger.trace(buff.toString());
            }
        }
        catch (ORMException e)
        {
            throw new SystemException(e);
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                try
                {
                    closeSession(session);
                }
                catch (Exception e2)
                {
                    logger.error("Failed to close session : " + e2.getMessage());
                }
                try
                {
                    session.close();
                }
                catch (Exception e2)
                {
                    logger.error("Failed to close session : " + e2.getMessage());
                }
            }
        }
        return queryList;
    }


    /**
     * Executes the query.
     *
     * @param customQuery the custom query
     * @return the int
     * @throws SystemException the system exception
     */
    public int queryExecute(String customQuery) throws SystemException
    {
        int updateCount = 0;
        Session session = null;
        try
        {
            session = openSession();
            if (!StringUtils.isEmpty(customQuery))
            {
                SQLQuery query = session.createSQLQuery(customQuery);
                long startTime = System.currentTimeMillis();
                updateCount = query.executeUpdate();
                if (logger.isDebugEnabled())
                {
                    StringBuffer buff = new StringBuffer("Executing Query [\n\t" + customQuery + "\n]");
                    buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Modified ["
                            + updateCount + "]");
                    logger.debug(buff.toString());
                }
            }
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + customQuery + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.debug(e);
            throw new SystemException(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return updateCount;
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param maxCount the max count
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(customQuery);
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = getSecondarySessionIfConfigured("secondarySessionFactory");
            if (filterClause != null && !filterClause.isEmpty())
            {
                for (Iterator iterator = filterClause.keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = filterClause.get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (entityMap != null && !entityMap.isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = entityMap.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (filters != null)
            {
                for (int i = 0; i < filters.length; i++)
                {
                    qPos.add(filters[i]);
                }
            }
            query.setFirstResult(startCount);
            query.setMaxResults(maxCount);
            long startTime = System.currentTimeMillis();
            queryList = query.list();
            if (logger.isDebugEnabled())
            {
                StringBuffer buff = new StringBuffer("Executing Query [\n\t" + queryString.toString() + "\n]");
                buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Fetched ["
                        + queryList.size() + "]");
                logger.trace(buff.toString());
            }
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return queryList;
    }
}
