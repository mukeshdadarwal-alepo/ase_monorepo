package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.sql.BatchUpdateException;
import java.sql.SQLException;

import org.osgi.service.component.annotations.Component;


/**
 * The ManageCorrelationIDProcessor class is responsible for the generation and management
 * of correlation IDs.
 *
 * It extends the RequestProcessor class, inheriting its capabilities for processing
 * requests. This class specifically deals with the creation and assignment of unique
 * correlation IDs to each request for tracking and auditing purposes across the system's
 * various components.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageCorrelationIDProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ManageCorrelationIDProcessor.class);


    /**
     * Constructor for ManageCorrelationIDProcessor. Initializes a new instance of the
     * processor which is responsible for managing correlation IDs. It may throw an
     * exception if the initialization fails due to system or configuration issues.
     *
     * @throws Exception If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ManageCorrelationIDProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming delegate request and manages the correlation ID lifecycle.
     * This method is the entry point for handling requests in the
     * ManageCorrelationIDProcessor. It ensures that each request is assigned a unique
     * correlation ID for tracking and logging purposes.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object that encapsulates the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return createCorrelationId(ctx);
    }


    /**
     * Creates a unique correlation ID for tracking the request through the system. This
     * private method generates a correlation ID based on the context of the delegate
     * request. The correlation ID is used for logging and tracing the request across
     * different components.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object containing the generated correlation ID.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse createCorrelationId(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        CorrelationIdsPK correlationIdsPK = new CorrelationIdsPK();
        // TODO:CRM -
        CorrelationIds correlationIds = null;
        try
        {
            Long serviceTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
            String externalSystemName = ctx.getStringValue("externalSystemName");
            String externalSystemId = ctx.getStringValue("externalSystemId");
            correlationIdsPK.setServiceTransactionIndex(serviceTransactionIndex);
            correlationIdsPK.setExternalSystemName(externalSystemName);
            correlationIds = CorrelationIdsLocalServiceUtil.createCorrelationIds(correlationIdsPK);
            correlationIds.setExternalSystemId(externalSystemId);
            String command = ctx.getStringValue("command");
            if ("delete".equalsIgnoreCase(command))
            {
                CorrelationIdsLocalServiceUtil.deleteCorrelationIds(correlationIds);
            }
            else
            {
                // setNew false since sometimes it was trying to create new record
                correlationIds.setNew(false);
                CorrelationIdsLocalServiceUtil.updateCorrelationIds(correlationIds);
            }
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
            logger.info("CorrelationId " + command + "ed successfully :" + correlationIds);
        }
        catch (SystemException e)
        {
            logger.info("Failed to add CorrelationId :" + correlationIds);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAILED_TO_PROCESS_OPERATION, e.getMessage());
        }
        catch (RuntimeException e)
        {
            if (e.getCause().getMessage().contains("unique constraint"))
            {
                logger.info("CorrelationId already exist with given primary key :" + correlationIds);
                response.setStatusKey(operation, ProvisioningErrorKeys.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(operation, ProvisioningErrorKeys.KEY_FAILED_TO_PROCESS_OPERATION, e.getMessage());
            }
        }
        return response;
    }
}
