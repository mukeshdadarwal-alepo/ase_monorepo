package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.cache.ClusteredCacheManager;
import com.alepo.se.administrator.exception.NoSuchSubSystemsException;
import com.alepo.se.administrator.model.SubSystems;
import com.alepo.se.administrator.model.SystemConfigurations;
import com.alepo.se.administrator.model.impl.SystemConfigurationsImpl;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.SystemConfigurationsLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.util.PropsValues;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The SystemConfigurationsLocalServiceImpl class provides a concrete implementation of
 * the SystemConfigurationsLocalService interface. It is used to manage system
 * configurations within the local service layer, allowing for the retrieval, addition,
 * and modification of system configuration entries.
 *
 * This class serves as an intermediary between the application's business logic and the
 * underlying database, ensuring that system configuration data is accessed and
 * manipulated in a consistent manner.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.SystemConfigurations", service = AopService.class)
public class SystemConfigurationsLocalServiceImpl extends SystemConfigurationsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.SystemConfigurationsLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil</code
     * >.
     */

    @Deprecated
    private static final long ADMIN = 1;
    @Deprecated
    private static final long WSRC = 2;
    @Deprecated
    private static final long DUNNING = 3;
    @Deprecated
    private static final long BILLING = 4;
    protected static final Log logger = LogFactoryUtil.getLog(SystemConfigurationsLocalServiceImpl.class);
    /**
     * A static cache for storing system configuration values in a case-insensitive sorted
     * map. This cache is used to reduce the number of database calls by keeping
     * frequently accessed configuration values in memory. The outer map's keys are
     * configuration categories, and the inner maps contain the configuration key-value
     * pairs for those categories.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Map<String, String>> cacheValues = new TreeMap<String, Map<String, String>>(String.CASE_INSENSITIVE_ORDER);
    @Reference
    ClusteredCacheManager clusteredCacheManager;


    /**
     * Adds a new system configuration to the database. This method persists a new system
     * configuration entity in the database. It ensures that all necessary validation is
     * performed before saving the entity. In case of any validation failure or if the
     * persistence operation fails, a SystemException is thrown.
     *
     * @param systemConfigurations The SystemConfigurations object to be added to the
     *            database.
     * @return The SystemConfigurations object that has been persisted in the database.
     * @throws SystemException If there is a failure in persisting the system
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    @Override
    public SystemConfigurations addSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        SystemConfigurations addSystemConfigurations = super.addSystemConfigurations(systemConfigurations);
        this.clearCache();
        return addSystemConfigurations;
    }


    /**
     * Updates the system configurations with the provided SystemConfigurations object.
     * This method applies the changes contained within the object to the system,
     * potentially altering the behavior of the system based on the new settings.
     *
     * @param systemConfigurations The SystemConfigurations object containing the new
     *            settings to apply.
     * @return The updated SystemConfigurations object reflecting the changes that were
     *         applied.
     * @throws SystemException If an error occurs during the update process or if the
     *             configurations are invalid.
     *
     * @AIGeneratedComment.
     */
    @Override
    public SystemConfigurations updateSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        SystemConfigurations addSystemConfigurations = super.updateSystemConfigurations(systemConfigurations);
        this.clearCache();
        return addSystemConfigurations;
    }


    /**
     * Retrieves a map of configuration key-value pairs for a given subsystem ID and
     * configuration group. This method is used to fetch all configurations within a
     * specified scope without any tag-based filtering.
     *
     * @param subSystemId The identifier for the subsystem whose configurations are to be
     *            retrieved.
     * @param configGroup The configuration group within the subsystem.
     * @return A map containing all configurations within the specified group and
     *         subsystem.
     * @throws SystemException If an error occurs during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getConfiguration(String subSystemId, String configGroup) throws SystemException
    {
        Map<String, String> values = null;
        Long companyId = CompanyThreadLocal.getCompanyId();
        final String configGroup_SystemId = new StringBuilder().append(companyId).append(StringPool.UNDERLINE).append(configGroup)
                .append(StringPool.UNDERLINE).append(subSystemId).toString();
        logger.trace("Key to find the systemConfigurations in the cache : " + configGroup_SystemId);
        // Checking if the SystemConfigurations cache is empty. If it empty then reloading
        // it with values from database.
        // reinitialize.
        // SystemConfigurations cache might can be empty as a result of
        // SystemConfigurations update
        // on the other node in the same cluster
        if (cacheValues.isEmpty() || !cacheValues.containsKey(configGroup_SystemId) || cacheValues.get(configGroup_SystemId).size() == 0
                || (PropsValues.CLUSTER_LINK_ENABLED && clusteredCacheManager.isCacheRefreshed(SystemConfigurations.class.getName())))
        {
            synchronized (cacheValues)
            {
                values = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
                long subSystemIndex = getSubSystemIndex(subSystemId);
                List<SystemConfigurations> systemConfigurationsList = this.systemConfigurationsPersistence
                        .findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, CompanyThreadLocal.getCompanyId());
                if (systemConfigurationsList.size() > 0)
                {
                    for (SystemConfigurations systemConfigurations : systemConfigurationsList)
                    {
                        if (!systemConfigurations.isDisabled())
                        {
                            String configValue = systemConfigurations.getConfigValue();
                            if (systemConfigurations.getConfigKey().toUpperCase().endsWith("PATH"))
                            {
                                configValue = resolveEnvVars(configValue);
                            }
                            values.put(systemConfigurations.getConfigKey().trim(), configValue.trim());
                        }
                    }
                }
                cacheValues.put(configGroup_SystemId, values);
                // If cluster is enabled then only change cache.
                if (PropsValues.CLUSTER_LINK_ENABLED)
                {
                    clusteredCacheManager.put(SystemConfigurations.class.getName(), SystemConfigurations.class.getName());
                }
            }
        }
        else
        {
            return cacheValues.get(configGroup_SystemId);
        }
        return values;
    }


    /**
     * Retrieves a map of configuration key-value pairs for a given subsystem ID and
     * configuration group, filtered by specified tags. This method allows for fetching
     * configurations that match certain criteria, making it easier to manage
     * configurations that are tagged for specific purposes or environments.
     *
     * @param subSystemId The identifier for the subsystem whose configurations are to be
     *            retrieved.
     * @param configGroup The configuration group within the subsystem.
     * @param tags_input The tags used to filter the configurations.
     * @return A map containing the filtered configurations.
     * @throws SystemException If an error occurs during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input) throws SystemException
    {
        Map<String, String> values = null;
        Long companyId = CompanyThreadLocal.getCompanyId();
        final String configGroup_SystemId_tags = new StringBuilder().append(companyId).append(StringPool.UNDERLINE).append(configGroup)
                .append(StringPool.UNDERLINE).append(subSystemId).append(StringPool.UNDERLINE).append(tags_input).toString();
        logger.debug("Input Tags passed: " + tags_input);
        if (cacheValues.isEmpty() || !cacheValues.containsKey(configGroup_SystemId_tags))
        {
            synchronized (cacheValues)
            {
                values = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
                long subSystemIndex = getSubSystemIndex(subSystemId);
                List<SystemConfigurations> systemConfigurationsList = this.systemConfigurationsPersistence
                        .findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex, CompanyThreadLocal.getCompanyId());
                if (systemConfigurationsList.size() > 0)
                {
                    String[] tags_array = tags_input.split(",");
                    boolean flag = true;
                    for (SystemConfigurations systemConfigurations : systemConfigurationsList)
                    {
                        String tags_data = systemConfigurations.getTags();
                        if (tags_data.length() > 0)
                        {
                            for (int i = 0; i < tags_array.length; i++)
                            {
                                if (!tags_data.contains(tags_array[i]))
                                {
                                    flag = false;
                                    break;
                                }
                            }
                            if (!systemConfigurations.isDisabled() && flag)
                            {
                                String configValue = systemConfigurations.getConfigValue();
                                if (systemConfigurations.getConfigKey().toUpperCase().endsWith("PATH"))
                                {
                                    configValue = resolveEnvVars(configValue);
                                }
                                values.put(systemConfigurations.getConfigKey().trim(), configValue.trim());
                            }
                        }
                        flag = true;
                    }
                    cacheValues.put(configGroup_SystemId_tags, values);
                }
            }
        }
        else
        {
            return cacheValues.get(configGroup_SystemId_tags);
        }
        return values;
    }


    /**
     * Clears the cache of system configurations. This method is intended to be used when
     * system configurations have been updated and the cache needs to be refreshed to
     * reflect the new settings.
     *
     * @AIGeneratedComment.
     */
    public void clearCache()
    {
        logger.debug("Before clearing SystemConfigurations cache..." + cacheValues.size());
        synchronized (cacheValues)
        {
            cacheValues.clear();
            clusteredCacheManager.delete(SystemConfigurations.class.getName());
        }
        logger.debug("After clearing SystemConfigurations cache..." + cacheValues.size());
    }


    /**
     * Resolves environment variable placeholders within the input string. This utility
     * method replaces placeholders of the form ${ENV_VAR} with the actual values of the
     * environment variables.
     *
     * @param input The string containing environment variable placeholders to resolve.
     * @return The input string with all environment variable placeholders resolved to
     *         their actual values.
     *
     * @AIGeneratedComment.
     */
    private String resolveEnvVars(String input)
    {
        if (null == input)
        {
            return null;
        }
        // match ${ENV_VAR_NAME} or $ENV_VAR_NAME
        Pattern p = Pattern.compile("\\$\\{(\\w+)\\}|\\$(\\w+)");
        Matcher m = p.matcher(input); // get a matcher object
        StringBuffer sb = new StringBuffer();
        while (m.find())
        {
            String envVarName = null == m.group(1) ? m.group(2) : m.group(1);
            String envVarValue = System.getenv(envVarName);
            m.appendReplacement(sb, null == envVarValue ? "" : envVarValue);
        }
        m.appendTail(sb);
        return sb.toString();
    }


    /**
     * Retrieves the index of a subsystem based on its identifier. This index is used
     * internally to manage subsystem configurations within an array or list structure.
     *
     * @param subsystemId The identifier of the subsystem to find the index for.
     * @return The index of the subsystem in the internal management structure.
     *
     * @AIGeneratedComment.
     */
    private long getSubSystemIndex(String subsystemId)
    {
        try
        {
            SubSystems subSystemId = subSystemsPersistence.findBySubSystemId(subsystemId, CompanyThreadLocal.getCompanyId());
            return subSystemId.getSubSystemIndex();
        }
        catch (NoSuchSubSystemsException e)
        {
            return 0;
        }
    }


    /**
     * Retrieves a specific configuration value identified by the subsystem ID,
     * configuration group, and configuration key. This method is typically used to fetch
     * fine-grained configuration settings that are scoped within a particular subsystem
     * and group.
     *
     * @param subSystemId The identifier for the subsystem.
     * @param configGroup The configuration group within the subsystem.
     * @param configKey The key for the specific configuration value to retrieve.
     * @return The configuration value as a string.
     * @throws SystemException If an error occurs during retrieval or if the configuration
     *             cannot be found.
     *
     * @AIGeneratedComment.
     */
    public String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey) throws SystemException
    {
        Map<String, String> mapOfConfiguration = getConfiguration(subSystemId, configGroup);
        return mapOfConfiguration.get(configKey.trim());
    }


    /**
     * Retrieves the value associated with the specified key from the system
     * configurations. If the key does not exist, a SystemException is thrown.
     *
     * @param key The key for which the value is to be retrieved.
     * @return The value associated with the key.
     * @throws SystemException If the key does not exist or an error occurs while
     *             retrieving the configuration.
     *
     * @AIGeneratedComment.
     */
    public String get(String key) throws SystemException
    {
        return getSystemConfigurationValue("admin", "Misc", key.trim());
    }


    /**
     * Retrieves the value associated with the specified key from the system
     * configurations. If the key is not found, the provided default value is returned
     * instead.
     *
     * @param key The key for which the value is to be retrieved.
     * @param defaultValue The default value to return if the key is not found.
     * @return The value associated with the key, or the default value if the key is not
     *         present.
     * @throws SystemException If an error occurs while retrieving the configuration.
     *
     * @AIGeneratedComment.
     */
    public String get(String key, String defaultValue) throws SystemException
    {
        String value = getSystemConfigurationValue("admin", "Misc", key.trim());
        if (value == null)
        {
            value = defaultValue;
        }
        return value;
    }


    /**
     * Updates the global tags used by the system with the provided tags string. This
     * method can be used to set system-wide tags that may be used for filtering or
     * categorization purposes across various system components.
     *
     * @param tags A string containing the tags to be updated in the system.
     * @throws SystemException If an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    public void updateSystemGlobalTags(String tags) throws SystemException
    {
        Map<String, String> globalSubscriberTagsMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "SubscriberTags");
        List<String> list = Arrays.asList(tags.split(","));
        //
        list.stream().filter(item -> !item.equalsIgnoreCase("")).filter(item -> !globalSubscriberTagsMap.values().contains(item)).map(item -> {
            try
            {
                SystemConfigurations systemConfigurations = new SystemConfigurationsImpl();
                systemConfigurations.setSubSystemIndex(1);
                systemConfigurations.setConfigGroup("SubscriberTags");
                systemConfigurations.setConfigKey(item);
                systemConfigurations.setConfigValue(item);
                systemConfigurations.setValueType("text");
                SystemConfigurationsLocalServiceUtil.addSystemConfigurations(systemConfigurations);
            }
            catch (SystemException e)
            {
                logger.error("Failed to add global tag");
            }
            return item;
        }).count();
    }
}
