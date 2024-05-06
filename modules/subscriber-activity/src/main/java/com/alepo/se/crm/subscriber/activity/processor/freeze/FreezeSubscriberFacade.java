/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.facade.ExternalAPIMethodCallFacade;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.TimeUnit;

import org.apache.commons.lang.StringUtils;


/**
 * Handles operations related to freezing a subscriber, including adjusting data pass
 * validity based on specified intervals. This class facilitates operations on subscriber
 * accounts, particularly for freezing their service and adjusting the validity of data
 * packages.
 */
public final class FreezeSubscriberFacade
{

    // LOGGER to log information, debug messages, and errors. It's defined as private,
    // static, and final to ensure it's available at the class level and not modifiable.
    private static final Log LOGGER = LogFactoryUtil.getLog(FreezeSubscriberFacade.class);
    // Operation name for logging and exception handling
    private String operation = StringPool.BLANK;


    // Private constructor to prevent direct instantiation from outside the class
    private FreezeSubscriberFacade()
    {
        // Prevent direct instantiation
    }


    // Private constructor used by the getInstance method to create an instance with an
    // operation
    private FreezeSubscriberFacade(String operation)
    {
        this.operation = operation;
    }


    // Public static factory method to get an instance of the class without an operation
    public static FreezeSubscriberFacade getInstance()
    {
        return new FreezeSubscriberFacade();
    }


    // Public static factory method to get an instance of the class with an operation
    public static FreezeSubscriberFacade getInstance(String operation)
    {
        return new FreezeSubscriberFacade(operation);
    }


    /**
     * Adjusts the validity of data passes for a subscriber based on the specified
     * interval. This method checks for active data passes and adjusts their validity if
     * applicable.
     *
     * @param ctx The delegate context containing subscriber and operation information.
     * @param validityType The type of validity adjustment (e.g., extension or reduction).
     * @param intervalPeriodDays The number of days by which to adjust the data pass
     *            validity.
     * @throws SystemException If a system exception occurs.
     * @throws JSONException If a JSON parsing error occurs.
     * @throws AlepoRollBackException If an error occurs that requires rolling back the
     *             operation.
     * @throws AlepoCustomException If an Alepo custom exception occurs.
     */
    public void adjustDataPassValidity(DelegateContext ctx, String validityType, long intervalPeriodDays)
            throws SystemException, JSONException, AlepoRollBackException, AlepoCustomException
    {
        ExternalAPIMethodCallFacade methodCall;
        try
        {
            methodCall = new ExternalAPIMethodCallFacade("PCRF");
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            LOGGER.error("Provisioning target not found", e);
            return;
        }
        if (intervalPeriodDays > 0 && methodCall.getProvisioningTargets().isActive())
        {
            JSONObject datapassJSON = methodCall.getAllDatapass(ctx);
            JSONArray passesArray = getDataPassArray(datapassJSON);
            if (passesArray != null && passesArray.length() > 0)
            {
                for (int i = 0; i < passesArray.length(); i++)
                {
                    JSONObject pass = passesArray.getJSONObject(i);
                    String status = pass.getString("status");
                    if ("1".equals(status))
                    {
                        String id = pass.getString("id");
                        LOGGER.debug("Adjusting validity for datapass ID: " + id + " with status: " + status);
                        ctx.setValue("datapassid", id);
                        ctx.setValue(validityType, TimeUnit.SECONDS.convert(intervalPeriodDays, TimeUnit.DAYS));
                        try
                        {
                            JSONObject validityJSON = methodCall.adjustValidityDataPass(ctx);
                            if (!"0".equals(validityJSON.getString("statusCode")))
                            {
                                LOGGER.error("Failed to adjust datapass validity for ID: " + id);
                                throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_ADJUST_DATAPASS_VALIDITY);
                            }
                            LOGGER.info("Successfully adjusted datapass: " + id);
                        }
                        catch (AlepoCustomException e)
                        {
                            LOGGER.error(e);
                            throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_UNABLE_TO_ADJUST_DATAPASS_VALIDITY);
                        }
                    }
                }
            }
            else
            {
                LOGGER.info("No active datapasses found for adjustment.");
            }
        }
        else
        {
            LOGGER.info("Adjustment skipped due to zero interval or inactive provisioning target.");
        }
    }


    /**
     * Extracts the array of data passes from the given JSON object. This method parses
     * the JSON object to extract an array of data passes for further processing.
     *
     * @param datapassJSON The JSON object containing data pass information.
     * @return A JSONArray of data passes, or null if no data pass information is found.
     * @throws JSONException If a JSON parsing error occurs.
     */
    private JSONArray getDataPassArray(JSONObject datapassJSON) throws JSONException
    {
        String datapassStr = datapassJSON.getString("datapass");
        if (StringUtils.isNotBlank(datapassStr))
        {
            JSONObject datapassObj = JSONFactoryUtil.createJSONObject(datapassStr);
            return datapassObj.getJSONObject("data").getJSONArray("passes");
        }
        LOGGER.debug("No datapass information found in JSON.");
        return null;
    }
}
