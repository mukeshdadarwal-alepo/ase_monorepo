package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import org.osgi.service.component.annotations.Component;


/**
 * Preprocessor for location-based filtering in product list operations. This processor
 * modifies the location parameter to include both the specific location and 'All'
 * location, enabling the retrieval of both location-specific and location-agnostic plans.
 *
 * The processor transforms a single location value (e.g., "Pune") into a format suitable
 * for SQL IN clause (e.g., "'Pune','All'").
 *
 * @author Generated for SBN-1165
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
     * Processes the incoming request to modify the location parameter.
     *
     * The method performs the following: 1. Retrieves the location from the context
     * (defaults to "All" if not present) 2. Modifies the location to include both the
     * specific location and 'All' 3. Updates the context with the modified location value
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
            // Modify location to include both specific location and 'All'
            // Special case: if location is already "All", just keep it as 'All'
            // Note: No quotes needed - SqlTableConfigProcessor handles parameterization
            String modifiedLocation;
            if ("All".equalsIgnoreCase(location))
            {
                modifiedLocation = "All";
            }
            else
            {
                modifiedLocation = location + ",All";
            }
            // Update the context with the modified location
            ctx.setValue("location", modifiedLocation);
            logger.debug("LocationPreProcessor: Modified location parameter from: " + location + " to: " + modifiedLocation);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger.error("Error in LocationPreProcessor while processing location parameter: ", e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        }
        return response;
    }
}