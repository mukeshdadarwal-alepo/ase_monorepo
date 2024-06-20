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
 * Provides utility functions for checking dependencies and constraints within the
 * system's configuration. This class encapsulates the logic required to validate entity
 * dependencies against system-defined rules. It is designed to be used as a singleton to
 * ensure consistent application of validation logic throughout the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DependentCheckUtil
{

    /**
     * The singleton instance of the DependentCheckUtil class. Initialized eagerly to
     * ensure thread safety and simplicity of the instance access
     * method. 
 *
 * @AIGeneratedComment.
     */
    private static DependentCheckUtil instance = new DependentCheckUtil();
    private static final String DEPENTENT_ENTITY_CHECK_CONFGROUP = "DependentCheckQueryIds";
    protected static final Log LOG = LogFactoryUtil.getLog(DependentCheckUtil.class);


    /**
     * Provides access to the singleton instance of the DependentCheckUtil class. This
     * method ensures that only one instance of the utility class is created and provides
     * a global point of access to that instance.
     *
     * @return The singleton instance of the DependentCheckUtil
     *         class. 
 *
 * @AIGeneratedComment.
     */
    public static DependentCheckUtil getInstance()
    {
        return instance;
    }


    /**
     * Validates the dependencies of a given entity against system configuration rules.
     * This method checks if the entity is compliant with the dependencies defined in the
     * system configuration. If not, it throws an AlepoRollBackException to indicate a
     * validation failure.
     *
     * @param systemConfigurationKey The key from the system configuration that contains
     *            dependency rules.
     * @param entityIdentifier The identifier of the entity being validated.
     * @param entity The actual entity object that needs to be validated.
     * @throws AlepoRollBackException If validation fails due to unsatisfied
     *             dependencies. 
 *
 * @AIGeneratedComment.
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


    /**
     * Retrieves the message key associated with a given query identifier. This is
     * typically used to fetch user-friendly error or information messages that correspond
     * to specific queries executed within the system.
     *
     * @param queryId The identifier of the query for which the message key is required.
     * @return The message key as a String, which can be used to lookup localized
     *         messages. 
 *
 * @AIGeneratedComment.
     */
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
     * Translates a query identifier into an executable SQL query. This method uses the
     * provided queryId to fetch the corresponding SQL template, then replaces
     * placeholders in the template with actual values from filterMap.
     *
     * @param queryId The identifier of the query to be translated.
     * @param filterMap A map containing the key-value pairs to replace placeholders in
     *            the SQL query.
     * @return The translated SQL query with placeholders substituted by actual
     *         values. 
 *
 * @AIGeneratedComment.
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
     * Extracts the list of placeholder variables from a given SQL query string. The
     * method searches for patterns within the query that match SQL variable placeholders
     * (e.g., :variableName) and adds them to a list.
     *
     * @param query The SQL query string containing placeholder variables.
     * @return A List of strings, each representing a variable name found in the
     *         query. 
 *
 * @AIGeneratedComment.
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
