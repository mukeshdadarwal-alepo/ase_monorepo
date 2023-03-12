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
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningExecuteProcessor executes the provisioning processor and
 * populates response for every action.
 */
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
        CorrelationIds correlationIds = CorrelationIdsLocalServiceUtil.createCorrelationIds(correlationIdsPK);
        try
        {
            Long serviceTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
            String externalSystemName = ctx.getStringValue("externalSystemName");
            String externalSystemId = ctx.getStringValue("externalSystemId");
            correlationIds.setServiceTransactionIndex(serviceTransactionIndex);
            correlationIds.setExternalSystemName(externalSystemName);
            correlationIds.setExternalSystemId(externalSystemId);
            String command = ctx.getStringValue("command");
            if ("delete".equalsIgnoreCase(command))
            {
                CorrelationIdsLocalServiceUtil.deleteCorrelationIds(correlationIds);
            }
            else
            {
                // TODO:CRM - to be tested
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
        return response;
    }
}
