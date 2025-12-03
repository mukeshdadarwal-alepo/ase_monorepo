package com.alepo.se.administrator.processor.generic;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.license.LicenseValidator;
import com.alepo.se.workflow.processor.base.RequestProcessor;

import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

import net.padlocksoftware.padlock.license.License;


/**
 * The LicenseInfoProcessor class extends the functionality of RequestProcessor to handle
 * license information requests.
 *
 * This class is responsible for validating and processing requests related to license
 * information, such as license validity and expiry. It provides methods to calculate
 * expiry days, process requests, and handle exceptions specific to license information
 * processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LicenseInfoProcessor extends RequestProcessor
{

    SimpleDateFormat dateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format"));


    /**
     * Constructor for the LicenseInfoProcessor class. Initializes a new instance of the
     * LicenseInfoProcessor, setting up necessary configurations and validations. It may
     * throw an AlepoCustomException if the initialization fails due to configuration
     * errors or other issues.
     *
     * @throws AlepoCustomException If there is a failure during initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public LicenseInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response based on the license
     * information. This method acts as a core business logic handler for processing
     * license-related requests. It uses the context information provided to validate and
     * process the request, returning a DelegateResponse object with the results.
     *
     * @param ctx The context of the delegate request containing necessary information for
     *            processing.
     * @return The processed response encapsulating the result of the license information
     *         request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            License license = LicenseValidator.getInstance().getLicenseObject();
            response.setValue("LicensedTo", license.getLicensedTo());
            response.setValue("LicenseNumber", license.getLicenseNumber());
            response.setValue("ExpirationDate", dateFormat.format(license.getExpirationDate()));
            response.setValue("DaysRemaining", getLicenseExpiryDaysRemaining());
        }
        catch (LicenseValidationException e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED, e.getMessage());
        }
        return response;
    }


    /**
     * Calculates the number of days remaining until the license expires. This method
     * checks the current date against the expiry date of the license and returns the
     * number of days left. If the license has already expired or if there's an issue with
     * the validation, a LicenseValidationException is thrown.
     *
     * @return A string representing the number of days remaining until license expiry.
     * @throws LicenseValidationException If the license is invalid or has already
     *             expired.
     *
     * @AIGeneratedComment.
     */
    public String getLicenseExpiryDaysRemaining() throws LicenseValidationException
    {
        String alert = "";
        Long timeRemaining = LicenseValidator.getInstance().validateLicense();
        if (timeRemaining <= 0)
        {
            alert = String.valueOf(timeRemaining);
        }
        else
        {
            alert = String.valueOf(TimeUnit.MILLISECONDS.toDays(timeRemaining));
        }
        return alert;
    }
}
