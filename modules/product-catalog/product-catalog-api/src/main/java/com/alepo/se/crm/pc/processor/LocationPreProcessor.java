package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import java.util.Map;
import org.osgi.service.component.annotations.Component;


/**
 * Preprocessor for location-based filtering in product list operations. This processor
 * converts location names to their corresponding locationIndex values from
 * systemconfigurations, enabling filtering by numeric locationIndex instead of location
 * names.
 *
 * The processor performs the following: 1. Retrieves the location name from the request
 * context 2. Looks up the corresponding CONFIGVALUE (locationIndex) from
 * systemconfigurations table 3. Creates a comma-separated list including the found
 * locationIndex and 0 (for "All" location) 4. Sets locationIndex parameter in context for
 * use in SQL filtering
 *
 * Example: "New York" -> looks up systemconfigurations -> finds CONFIGVALUE=5 -> sets
 * locationIndex="5,0"
 *
 * @author adarsh.kotian - SBN-716
 */
@Component(service = RequestProcessorAbstract.class)
public class LocationPreProcessor extends RequestProcessorAbstract
{

    private static final Log logger = LogFactoryUtil.getLog(LocationPreProcessor.class);

    /**
     * Constructor for LocationPreProcessor.
     *
     * @throws AlepoCustomException If initialization fails
     */
    public LocationPreProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to convert location name to locationIndex.
     *
     * The method performs the following: 1. Retrieves the location name from the context
     * (defaults to "All" if not present) 2. Looks up the corresponding CONFIGVALUE
     * (locationIndex) from systemconfigurations table 3. Creates a comma-separated list
     * including the found locationIndex and 0 (for "All" location) 4. Sets locationIndex
     * parameter in context for use in SQL filtering
     *
     * @param ctx The DelegateContext containing the request parameters
     * @return DelegateResponse with success or failure status
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            // Retrieve location from context, default to "All" if not present
            String location = ctx.containsKey("location") ? String.valueOf(ctx.getValue("location")) : "All";
            long companyId = ctx.getUser().getCompanyId();
            // Get locationIndex from systemconfigurations for the given location name
            String locationIndex = getLocationIndex(location, companyId);
            // Always include "0" for "All" location
            String modifiedLocationIndex;
            if ("All".equalsIgnoreCase(location) || locationIndex == null)
            {
                modifiedLocationIndex = "0";
            }
            else
            {
                // Include both the specific locationIndex and 0 (All)
                modifiedLocationIndex = locationIndex + ",0";
            }
            // Set locationIndex in context instead of location name
            ctx.setValue("locationIndex", modifiedLocationIndex);
            logger.debug("LocationPreProcessor: Converted location '" + location + "' to locationIndex: " + modifiedLocationIndex);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger.error("Error in LocationPreProcessor while processing location parameter: ", e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        }
        return response;
    }


    /**
     * Retrieves the locationIndex (CONFIGVALUE) for a given location name from
     * systemconfigurations table. The lookup is case-insensitive to handle variations
     * like "pune", "Pune", "PUNE".
     *
     * @param location The location name to look up (e.g., "New York", "Pune")
     * @param companyId The company ID
     * @return The locationIndex (CONFIGVALUE) as a String, or null if not found
     */
    private String getLocationIndex(String location, long companyId)
    {
        try
        {
            // Fetch all configurations for allowedplanlocations group
            Map<String, String> configMap = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
            if (configMap != null)
            {
                // Case-insensitive lookup: iterate through map entries
                for (Map.Entry<String, String> entry : configMap.entrySet())
                {
                    if (entry.getKey().equalsIgnoreCase(location))
                    {
                        String configValue = entry.getValue();
                        logger.debug("Found locationIndex '" + configValue + "' for location '" + location + "' (matched with key '" + entry.getKey()
                                + "')");
                        return configValue;
                    }
                }
                logger.debug("Location '" + location + "' not found in systemconfigurations for companyId " + companyId);
            }
        }
        catch (Exception e)
        {
            logger.warn("Error fetching location configuration for '" + location + "' in companyId " + companyId + ": " + e.getMessage());
        }
        return null;
    }
}