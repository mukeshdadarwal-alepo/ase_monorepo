package com.alepo.product.ase.processor;

import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_SUCCESS;
import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_FAILED;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.GenericEntityProcessor;
import com.alepo.delegate.processor.base.ProvisioningErrorKeys;
import com.alepo.product.ase.NoSuchProvisioningLogsException;
import com.alepo.product.ase.model.ProvisioningLogs;
import com.alepo.product.ase.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.utils.AjaxHelper;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


public class ProvisioningLogsProcessor extends GenericEntityProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningLogs.class);
    DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
    private static final String SUCCESS_CODE = "0";

    public ProvisioningLogsProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        ProvisioningLogs provisioningLogs = null;
        try
        {
            Long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            if (ctx.containsKey("provisioningDate"))
            {
                Date provisioningDate = dateFormat.parse(String.valueOf(ctx.getValue("provisioningDate")));
                provisioningLogs = ProvisioningLogsLocalServiceUtil
                        .getByProvisioningTransactionIdAndUserIndexAndDate(ctx.getStringValue("transactionID"), subscriberIndex, provisioningDate);
            }
            else
            {
                provisioningLogs = ProvisioningLogsLocalServiceUtil.getByProvisioningTransactionId(ctx.getStringValue("transactionID"));
            }
            ctx.setValue("lastProvisionedDate", dateFormat.format(new Date()));
            String errorCode = String.valueOf(ctx.getValue("status"));
            ctx.setValue("errorcode", errorCode);
            String errorMessage = "operationName: " + ctx.getOperationCode() + "," + KEY_SUCCESS;
            if (!errorCode.equalsIgnoreCase(SUCCESS_CODE))
            {
                errorMessage = "operationName: " + ctx.getOperationCode() + "," + KEY_FAILED;
            }
            ctx.setValue("errorMessage", errorMessage);
            ctx.setValue("provisioningLogIndex", provisioningLogs.getProvisioningLogIndex());
            ctx.setValue("dateOfProvisioning", dateFormat.format(provisioningLogs.getDateOfProvisioning()));
            ctx.setValue(ProvisioningLogs.class.getName(), provisioningLogs);
            response = super.processUpdate(ctx, entity);
            if (response.getStatusCode() != 0)
            {
                response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_FAILED_TO_UPDATE_PROVISIONINGLOG);
                return response;
            }
        }
        catch (NoSuchProvisioningLogsException | SystemException e)
        {
            logger.error(e);
            logger.debug("Fail to update provisioniong Status : " + e.getCause());
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_TRANSACTIONID,
                    e.getMessage());
        }
        catch (ParseException e)
        {
            logger.error(e);
            logger.debug("Fail to update provisioniong Status : " + e.getCause());
            response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_FAILED_TO_UPDATE_PROVISIONINGLOG_INVALID_DATE_FORMATE,
                    e.getMessage());
        }
        return response;
    }
}
