package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.administrator.utils.CustomQueryHelper;
import com.alepo.se.crm.inventory.service.persistence.CustomInventoryQueryFinder;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


@Component(service = CustomInventoryQueryFinder.class)
public class CustomInventoryQueryFinderImpl extends CustomInventoryQueryFinderBaseImpl implements CustomInventoryQueryFinder
{

    private static final Log logger = LogFactoryUtil.getLog(CustomInventoryQueryFinderImpl.class);


    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        List<Object> queryList = new ArrayList<Object>();
        StringBuilder queryString = new StringBuilder(customQuery);
        try
        {
            session = openSession();
            queryList = CustomQueryHelper.getInstance().queryResultSet(queryString, filters, entityMap, filterClause, startCount, maxCount, session,
                    queryList);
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
