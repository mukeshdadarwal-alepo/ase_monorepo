package com.alepo.se.crm.subscriber.activity.porcessor;

import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.exception.LicenseValidationException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.license.LicenseValidator;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;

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
