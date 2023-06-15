package com.alepo.se.administrator.processor.generic;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class SystemConfigurationProcessor helps to instantiate and view the system
 * configuration parameters.
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemConfigurationProcessor extends RequestProcessorAbstract
{

    /** The Constant GET_CONFIGURATION. */
    public static final String GET_CONFIGURATION = "getConfiguration";
    /** The Constant SUB_SYSTEM_TYPE. */
    public static final String SUB_SYSTEM_TYPE = "subSystemType";
    /** The Constant CONFIG_GROUP. */
    public static final String CONFIG_GROUP = "configGroup";
    public static final String TAGS = "tags";


    /**
     * Instantiates a new system configuration processor.
     *
     * @throws Exception the exception
     */
    public SystemConfigurationProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            delegateResponse = getConfiguration(ctx);
        }
        catch (SystemException e)
        {
            logger_.debug("Exception : ", e);
            logger_.error("Exception : " + e.getMessage());
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAILED_TO_GET_CONFIGURATION, e.getMessage());
        }
        return delegateResponse;
    }


    /**
     * Returns the configuration.
     *
     * @param ctx the ctx
     * @return the configuration
     * @throws SystemException the system exception
     */
    private DelegateResponse getConfiguration(DelegateContext ctx) throws SystemException
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        Map<String, Object> reqKeyparamMap = ctx.getKeyparamMap();
        // Check If Any Parameter Missing
        if (StringUtils.isEmpty((String) reqKeyparamMap.get(CONFIG_GROUP)))
        {
            logger_.debug("Parameter CONFIG_GROUP missing");
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, CONFIG_GROUP);
            return delegateResponse;
        }
        String subSystemId = getSubSystemName(ctx.getSource());
        String configGroup = (String) ctx.getValue(CONFIG_GROUP, "");
        configGroup = configGroup.replace("[", "").replace("]", "");
        logger_.debug("Parameter CONFIG_GROUP -- " + configGroup);
        try
        {
            if (reqKeyparamMap.containsKey(TAGS) && !StringUtils.isEmpty((String) reqKeyparamMap.get(TAGS)))
            {
                String tags_input = (String) reqKeyparamMap.get(TAGS);
                Map<String, String> values = SystemConfigurationsLocalServiceUtil.getConfiguration(subSystemId, configGroup, tags_input);
                for (Entry<String, String> entry : values.entrySet())
                {
                    delegateResponse.setValue(entry.getKey(), entry.getValue());
                }
            }
            else
            {
                Map<String, String> values = SystemConfigurationsLocalServiceUtil.getConfiguration(subSystemId, configGroup);
                for (Entry<String, String> entry : values.entrySet())
                {
                    delegateResponse.setValue(entry.getKey(), entry.getValue());
                }
            }
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAILED_TO_GET_CONFIGURATION);
        }
        return delegateResponse;
    }


    private String getSubSystemName(String source)
    {
        if (source.equalsIgnoreCase("Selfcare Portal"))
        {
            return "wsrc";
        }
        else
        {
            return "admin";
        }
    }
}
