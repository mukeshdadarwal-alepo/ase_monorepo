/*
 * Alepo Copyright
 */
package com.alepo.product.ase.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProvisioningErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.model.CorrelationIds;
import com.alepo.product.ase.model.impl.CorrelationIdsImpl;
import com.alepo.product.ase.service.CorrelationIdsLocalServiceUtil;
import com.liferay.portal.SystemException;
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
        CorrelationIds correlationIds = new CorrelationIdsImpl();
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
                CorrelationIdsLocalServiceUtil.updateCorrelationIds(correlationIds, true);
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
