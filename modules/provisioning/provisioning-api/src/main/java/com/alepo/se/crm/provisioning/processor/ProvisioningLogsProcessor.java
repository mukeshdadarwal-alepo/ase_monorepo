package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningLogs;
import com.alepo.se.crm.provisioning.service.ProvisioningLogsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The ProvisioningLogsProcessor class, extends the GenericEntityProcessor to handle the
 * processing of provisioning logs.
 *
 * This class is responsible for interpreting and processing logs related to the
 * provisioning of services. It deals with extracting relevant information from the logs,
 * performing necessary business logic, and persisting any changes. It may also interact
 * with other systems or services to complete the provisioning process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ProvisioningLogsProcessor extends GenericEntityProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningLogs.class);
    DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
    private static final String SUCCESS_CODE = "0";


    /**
     * Constructor for ProvisioningLogsProcessor, initializes the processor with the given
     * configuration parameter. It sets up the necessary environment or context needed for
     * processing provisioning logs based on the configuration.
     *
     * @param configurationParam The configuration parameter used to set up the
     *            ProvisioningLogsProcessor.
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningLogsProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * The method processUpdate, handles the update logic for an entity within the
     * delegate context. It processes business logic specific to the entity's update
     * scenario and returns a DelegateResponse. This may involve updating the entity's
     * state, validating the update, and persisting changes.
     *
     * @param ctx The delegate context in which the entity update is being processed.
     * @param entity The class of the entity that is being updated.
     * @return DelegateResponse object containing the outcome of the update operation.
     * @throws AlepoCustomException if there is an error during the update process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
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
            String errorMessage = "operationName: " + ctx.getOperationCode() + "," + BasicErrorCodes.KEY_SUCCESS;
            if (!errorCode.equalsIgnoreCase(SUCCESS_CODE))
            {
                errorMessage = "operationName: " + ctx.getOperationCode() + "," + BasicErrorCodes.KEY_FAILED;
            }
            ctx.setValue("errorMessage", errorMessage);
            ctx.setValue("provisioningLogIndex", provisioningLogs.getProvisioningLogIndex());
            ctx.setValue("dateOfProvisioning", dateFormat.format(provisioningLogs.getDateOfProvisioning()));
            ctx.setValue(ProvisioningLogs.class.getName(), provisioningLogs);
            response = super.processUpdate(ctx, entity);
            if (!response.isSucceeded())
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
