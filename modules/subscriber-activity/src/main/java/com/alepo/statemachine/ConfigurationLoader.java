/*
 * Alepo Copyright
 */
package com.alepo.statemachine;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Set;


// TODO: Auto-generated Javadoc
/**
 * The class ConfigurationLoader is used to initialize and load the state machine configurations.
 */
public class ConfigurationLoader
{

    /** The state machine config beans. */
    private Set<StateMachineConfig> stateMachineConfigBeans;
    
    /** The log_. */
    private static Log log_ = LogFactoryUtil.getLog(ConfigurationLoader.class);


    /**
     * Instantiates a new configuration loader.
     *
     * @param stateMachineConfigBeans the state machine config beans
     */
    public ConfigurationLoader(Set<StateMachineConfig> stateMachineConfigBeans)
    {
        this.stateMachineConfigBeans = stateMachineConfigBeans;
    }


    /**
     * Initializes the state machine configuration.
     *
     * @throws Exception the exception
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
