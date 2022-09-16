/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


/**
 * The class DependentCheckUtil is used to validate the dependent check query ids from the
 * database records.
 */
public class DependentCheckUtil
{

    /** The instance. */
    private static DependentCheckUtil instance = new DependentCheckUtil();
    /** The depentent entity check confgroup. */
    private static final String DEPENTENT_ENTITY_CHECK_CONFGROUP = "DependentCheckQueryIds";
    /** The Constant LOG. */
    protected static final Log LOG = LogFactoryUtil.getLog(DependentCheckUtil.class);


    /**
     * Returns the single instance of dependent check util.
     * 
     * @return single instance of DependentCheckUtil
     */
    public static DependentCheckUtil getInstance()
    {
        return instance;
    }


    /**
     * Validates the dependencies of database records. This method accepts the system
     * configuration key from dependentCheckQueryIds, splits it with comma and validates
     * query.
     * 
     * @param systemConfigurationKey the system configuration key
     * @param entityIdentifier the entity identifier
     * @param entity the entity
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void validateDependencies(String systemConfigurationKey, String entityIdentifier, Object entity) throws AlepoRollBackException
    {
        String statusMessage = StringPool.BLANK;
        try
        {
            String dependentQueiesIdString = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                    DEPENTENT_ENTITY_CHECK_CONFGROUP, systemConfigurationKey);
            if (StringUtils.isNotBlank(dependentQueiesIdString))
            {
                Map<String, Object> entityMap = UIHelper.getObjectPropertiesAsMap(entity);
                // split query ids
                String[] dependentQueiesIds = dependentQueiesIdString.split(",");
                for (String queryId : dependentQueiesIds)
                {
                    // replace params here...
                    String translateQuery = translateQuery(queryId, entityMap);
                    LOG.debug("Dependency query :" + translateQuery);
                    List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(translateQuery, 1);
                    LOG.debug("Dependency query result:" + obj.size());
                    if (!obj.isEmpty())
                    {
                        statusMessage = getMessageKey(queryId);
                        LOG.debug("Message Key:" + statusMessage);
                        throw new AlepoRollBackException(statusMessage, entityIdentifier);
                    }
                }
            }
        }
        catch (Exception e)
        {
            LOG.error(e.getMessage());
            LOG.trace(e);
            if (StringUtils.isBlank(statusMessage))
            {
                statusMessage = AdminErrorCodes.KEY_FAILED_TO_EVALUDATE_DEPENDECY;
            }
            throw new AlepoRollBackException(statusMessage, e, entityIdentifier);
        }
    }


    private String getMessageKey(String queryId)
    {
        final String KEYENTITYDEPENDENCY = queryId + StringPool.UNDERLINE + AdminErrorCodes.KEY_DEPENDENT_ENTITY_CHECK;
        String statusMessage = LanguageUtil.get(CommonUtils.getUserLocale(), KEYENTITYDEPENDENCY);
        if (KEYENTITYDEPENDENCY.equals(statusMessage))
        {
            return AdminErrorCodes.KEY_FAILED_TO_EVALUDATE_DEPENDECY;
        }
        return KEYENTITYDEPENDENCY;
    }


    /**
     * Translates the query.
     * 
     * @param queryId the query id
     * @param filterMap the filter map
     * @return the string
     */
    private String translateQuery(String queryId, Map<String, Object> filterMap)
    {
        String translatedQuery = SqlQueriesUtil.getInstance().getQuery(queryId);
        if (translatedQuery != null && filterMap != null)
        {
            List<String> extractQueryVariables = extractQueryVariables(translatedQuery);
            StringBuilder buffer = new StringBuilder();
            for (String queryVar : extractQueryVariables)
            {
                buffer.append("\\[").append(queryVar).append("\\]");
                translatedQuery = Matcher.quoteReplacement(translatedQuery).replaceAll(buffer.toString(),
                        Matcher.quoteReplacement(String.valueOf(filterMap.get(queryVar))));
                buffer.setLength(0);
            }
        }
        return translatedQuery;
    }


    /**
     * Extracts the variable.
     * 
     * @param query the query
     * @return the list
     */
    protected List<String> extractQueryVariables(String query)
    {
        List<String> variables = new ArrayList<String>();
        Pattern pattern = Pattern.compile("\\[(.*?)\\]");
        for (Matcher matcher = pattern.matcher(query); matcher.find(); variables.add(matcher.group(1)))
        {
        }
        return variables;
    }
}
