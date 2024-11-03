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


/**
 * The SystemConfigurationProcessor class, extends the functionality of
 * RequestProcessorAbstract to process system configuration requests.
 *
 * It is designed to handle various tasks related to system configuration, such as
 * retrieving, updating, and validating system settings. This class may interact with
 * other components of the system to ensure that configuration requests are processed
 * accurately and efficiently.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemConfigurationProcessor extends RequestProcessorAbstract
{

    public static final String GET_CONFIGURATION = "getConfiguration";
    public static final String SUB_SYSTEM_TYPE = "subSystemType";
    public static final String CONFIG_GROUP = "configGroup";
    public static final String TAGS = "tags";


    /**
     * Constructor for SystemConfigurationProcessor. Initializes a new instance of the
     * processor which is responsible for handling system configuration requests. It may
     * throw an exception if an error occurs during the initialization process.
     *
     * @throws Exception If initialization fails due to an unrecoverable error.
     *
     * @AIGeneratedComment.
     */
    public SystemConfigurationProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request based on the delegate context provided. This method
     * acts as the entry point for handling system configuration requests and is expected
     * to orchestrate the retrieval and processing of configuration data.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
     * Fetches the configuration settings for the delegate context provided. This method
     * is responsible for accessing system configurations and encapsulating them within a
     * DelegateResponse object. If the configuration cannot be retrieved, it throws a
     * SystemException.
     *
     * @param ctx The delegate context containing information needed to obtain the correct
     *            configuration.
     * @return A DelegateResponse object containing the requested configuration settings.
     * @throws SystemException If there is an error in retrieving the system
     *             configuration.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the name of the subsystem based on the provided source identifier. This
     * method is typically used to map the source to a specific subsystem name used
     * internally.
     *
     * @param source The identifier of the source for which the subsystem name is to be
     *            retrieved.
     * @return The name of the subsystem associated with the given source, or null if the
     *         source is not recognized.
     *
     * @AIGeneratedComment.
     */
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
