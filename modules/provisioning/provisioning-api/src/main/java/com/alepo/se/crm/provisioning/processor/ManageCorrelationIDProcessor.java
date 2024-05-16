/*
 * Alepo Copyright
 */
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
 * The class ProvisioningExecuteProcessor executes the provisioning processor and
 * populates response for every action.
 */
@Component(service = RequestProcessorAbstract.class)
public class ManageCorrelationIDProcessor extends RequestProcessor
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(ManageCorrelationIDProcessor.class);


    /**
     * Instantiates a new provisioning execute processor.
     * 
     * @throws Exception the exception
     */
    public ManageCorrelationIDProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return createCorrelationId(ctx);
    }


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
