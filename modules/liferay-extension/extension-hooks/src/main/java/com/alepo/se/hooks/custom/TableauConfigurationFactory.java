package com.alepo.se.hooks.custom;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;


public class TableauConfigurationFactory
{

    private static final Log _log = LogFactoryUtil.getLog(TableauConfigurationFactory.class);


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
