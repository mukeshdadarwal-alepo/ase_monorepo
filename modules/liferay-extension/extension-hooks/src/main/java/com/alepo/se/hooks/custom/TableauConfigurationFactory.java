package com.alepo.se.hooks.custom;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;


/**
 * The TableauConfigurationFactory class is responsible for creating and managing
 * instances of TableauConfiguration.
 *
 * This factory class encapsulates the logic required to create a TableauConfiguration
 * object. It provides a centralized point of configuration creation, which can be
 * beneficial when configurations need to be shared or centrally managed throughout the
 * application. It follows the Factory design pattern to abstract the instantiation
 * process of TableauConfiguration objects.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TableauConfigurationFactory
{

    private static final Log _log = LogFactoryUtil.getLog(TableauConfigurationFactory.class);


    /**
     * Retrieves the current TableauConfiguration instance used for managing Tableau
     * server connections. This method ensures that there is a single, global point of
     * access to the Tableau configuration settings. It follows the Singleton design
     * pattern to provide a consistent configuration throughout the application.
     *
     * @return The single instance of TableauConfiguration that is initialized and ready
     *         to use.
     *
     * @AIGeneratedComment.
     */
    public static TableauConfiguration getConfiguration()
    {
        TableauConfiguration configuration = new TableauConfiguration();
        Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("[TableauSettings]", "admin.conf");
        if (!configMap.isEmpty())
        {
            configuration.setEnabled(GetterUtil.getBoolean(configMap.get("enabled"), false));
            configuration.setInternetProtocol(GetterUtil.getString(configMap.get("internetProtocol"), "http"));
            configuration.setServerIP(GetterUtil.getString(configMap.get("serverIP")));
            configuration.setServerPort(GetterUtil.getString(configMap.get("serverPort")));
            configuration.setServerUserName(GetterUtil.getString(configMap.get("serverUserName")));
            _log.debug("Tableau configuration loaded...");
        }
        else
        {
            configuration.setEnabled(false);
        }
        _log.debug("Is Tableau Enabled :" + configuration.isEnabled());
        return configuration;
    }
}
