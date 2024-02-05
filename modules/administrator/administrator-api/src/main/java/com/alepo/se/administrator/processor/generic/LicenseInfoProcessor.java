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


public class LicenseInfoProcessor extends RequestProcessor
{

    SimpleDateFormat dateFormat = new SimpleDateFormat(ConfUtil.get("admin.date.format"));


    public LicenseInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
