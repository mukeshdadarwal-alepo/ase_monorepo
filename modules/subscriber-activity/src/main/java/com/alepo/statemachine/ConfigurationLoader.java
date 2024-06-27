package com.alepo.statemachine;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Set;


/**
 * The ConfigurationLoader class is responsible for loading and parsing state machine
 * configurations.
 *
 * This class provides functionality to read configuration settings from a source and
 * initialize state machines based on these settings. It is typically used during
 * application startup to configure state machine instances according to application
 * needs.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ConfigurationLoader
{

    private Set<StateMachineConfig> stateMachineConfigBeans;
    private static Log log_ = LogFactoryUtil.getLog(ConfigurationLoader.class);


    /**
     * Constructs a new ConfigurationLoader with a set of state machine configurations.
     * This constructor is responsible for setting up the loader with predefined
     * configurations that will be used during the initialization process.
     *
     * @param stateMachineConfigBeans A set of StateMachineConfig objects to be loaded.
     *
     * @AIGeneratedComment.
     */
    public ConfigurationLoader(Set<StateMachineConfig> stateMachineConfigBeans)
    {
        this.stateMachineConfigBeans = stateMachineConfigBeans;
    }


    /**
     * Initializes the configuration loader. This method is responsible for preparing the
     * loader to read and parse configuration settings. It must be called before
     * attempting to load any configurations.
     *
     * @throws Exception if an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public void init() throws Exception
    {
        log_.info("Initializing state machine configurations");
        try
        {
            if (stateMachineConfigBeans != null)
            {
                for (StateMachineConfig configBean : stateMachineConfigBeans)
                {
                    configBean.loadConfigurations();
                }
            }
        }
        catch (Exception ex)
        {
            log_.error("Failed to initialize configurations " + ex.getMessage());
            log_.trace(ex);
        }
    }
}
