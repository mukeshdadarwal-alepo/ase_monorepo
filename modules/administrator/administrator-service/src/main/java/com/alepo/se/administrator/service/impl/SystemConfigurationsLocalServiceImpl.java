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
 * The implementation of the system configurations local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.SystemConfigurationsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurationsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.SystemConfigurations", service = AopService.class)
public class SystemConfigurationsLocalServiceImpl extends SystemConfigurationsLocalServiceBaseImpl
{

    /** The Constant ADMIN. */
    @Deprecated
    private static final long ADMIN = 1;
    /** The Constant WSRC. */
    @Deprecated
    private static final long WSRC = 2;
    /** The Constant DUNNING. */
    @Deprecated
    private static final long DUNNING = 3;
    /** The Constant BILLING. */
    @Deprecated
    private static final long BILLING = 4;
    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(SystemConfigurationsLocalServiceImpl.class);
    /** The cache values. */
    private static Map<String, Map<String, String>> cacheValues = new TreeMap<String, Map<String, String>>(String.CASE_INSENSITIVE_ORDER);
    /** Clustered Cache Manager **/
    @Reference
    ClusteredCacheManager clusteredCacheManager;


    /*
     * Adds the system configuration.
     * 
     * @see com.alepo.product.ase.service.base.SystemConfigurationsLocalServiceBaseImpl#
     * addSystemConfigurations(com.alepo.se.administrator.model.SystemConfigurations)
     */
    @Override
    public SystemConfigurations addSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        SystemConfigurations addSystemConfigurations = super.addSystemConfigurations(systemConfigurations);
        this.clearCache();
        return addSystemConfigurations;
    }


    /*
     * Updates the system configuration.
     * 
     * @see com.alepo.product.ase.service.base.SystemConfigurationsLocalServiceBaseImpl#
     * updateSystemConfigurations(com.alepo.se.administrator.model.SystemConfigurations)
     */
    @Override
    public SystemConfigurations updateSystemConfigurations(SystemConfigurations systemConfigurations) throws SystemException
    {
        SystemConfigurations addSystemConfigurations = super.updateSystemConfigurations(systemConfigurations);
        this.clearCache();
        return addSystemConfigurations;
    }


    /**
     * Returns the map of system configuration key and value.
     * 
     * @param subSystemId the sub system id
     * @param configGroup the config group
     * @return subsystem Id
     * @throws SystemException the system exception
     */
    public Map<String, String> getConfiguration(String subSystemId, String configGroup) throws SystemException
    {
        Map<String, String> values = null;
        final String configGroup_SystemId = configGroup.concat(StringPool.UNDERLINE).concat(subSystemId);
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
                        .findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex);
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


    public Map<String, String> getConfiguration(String subSystemId, String configGroup, String tags_input) throws SystemException
    {
        Map<String, String> values = null;
        final String configGroup_SystemId_tags = configGroup.concat(StringPool.UNDERLINE).concat(subSystemId).concat(StringPool.UNDERLINE)
                .concat(tags_input);
        logger.debug("Input Tags passed: " + tags_input);
        if (cacheValues.isEmpty() || !cacheValues.containsKey(configGroup_SystemId_tags))
        {
            synchronized (cacheValues)
            {
                values = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
                long subSystemIndex = getSubSystemIndex(subSystemId);
                List<SystemConfigurations> systemConfigurationsList = this.systemConfigurationsPersistence
                        .findByConfigGroupAndSubSystemIndex(configGroup, subSystemIndex);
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


    /*
     * Clears the configuration.
     * 
     * @see com.alepo.product.ase.service.SystemConfigurationsLocalService#clearCache()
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
     * Resolves the env vars.
     * 
     * @param input the input
     * @return the string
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
     * Returns the sub system index.
     * 
     * @param subsystemId the subsystem id
     * @return the sub system index
     */
    private long getSubSystemIndex(String subsystemId)
    {
        try
        {
            SubSystems subSystemId = subSystemsPersistence.findBySubSystemId(subsystemId);
            return subSystemId.getSubSystemIndex();
        }
        catch (NoSuchSubSystemsException e)
        {
            return 0;
        }
    }


    /**
     * Returns the system configuration value.
     * 
     * @param subSystemId the sub system id
     * @param configGroup the config group
     * @param configKey the config key
     * @return system configuration value
     * @throws SystemException the system exception
     */
    public String getSystemConfigurationValue(String subSystemId, String configGroup, String configKey) throws SystemException
    {
        Map<String, String> mapOfConfiguration = getConfiguration(subSystemId, configGroup);
        return mapOfConfiguration.get(configKey.trim());
    }


    /**
     * Returns the system configuration value by key for "Misc" config group.
     * 
     * @param key the key
     * @return system configuration value
     * @throws SystemException the system exception
     */
    public String get(String key) throws SystemException
    {
        return getSystemConfigurationValue("admin", "Misc", key.trim());
    }


    /**
     * Returns the system configuration value by key for "Misc" config group. If key is
     * null then returns the default value.
     * 
     * @param key the key
     * @param defaultValue the default value
     * @return system configuration value
     * @throws SystemException the system exception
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