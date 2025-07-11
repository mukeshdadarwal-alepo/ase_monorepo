package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.administrator.utils.CustomQueryHelper;
import com.alepo.se.crm.inventory.service.persistence.CustomQueryFinder;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;


@Component(service = CustomQueryFinder.class)
public class CustomQueryFinderImpl extends CustomQueryFinderBaseImpl implements CustomQueryFinder
{

    private static final Log logger = LogFactoryUtil.getLog(CustomQueryFinderImpl.class);

    private String addCompanyIdRestriction(String sql)
    {
        if (sql == null || sql.trim().isEmpty())
        {
            return sql;
        }
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId() == 0 ? PortalUtil.getDefaultCompanyId() : CompanyThreadLocal.getCompanyId();
            // Normalize the query string by replacing newline and carriage return
            String normalizedSql = sql.replace("\n", " ").replace("\r", " ").trim();
            // Use case-insensitive regular expression to match ${companyId} in any case
            Pattern pattern = Pattern.compile("\\$\\{companyId\\}", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(normalizedSql);
            // Replace all occurrences of the pattern with the actual companyId
            normalizedSql = matcher.replaceAll(String.valueOf(companyId));
            return normalizedSql;
        }
        catch (RuntimeException e)
        {
            logger.error("Error in addCompanyIdRestriction: " + e.getMessage(), e);
            return sql;
        }
    }


    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        List<Object> queryList = new ArrayList<Object>();
        StringBuilder queryString = new StringBuilder(addCompanyIdRestriction(customQuery));
        try
        {
            session = openSession();
            queryList = CustomQueryHelper.getInstance().queryResultSet(queryString, filters, entityMap, filterClause, startCount, maxCount, session);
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
