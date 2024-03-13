/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.service.AirtimeReversalsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;



/**
 * The class GenerateAirTimeTransferInvoicePreProcessor reads data from the request
 * processor and generates airtime transfer invoice.
 */
@SuppressWarnings("serial")
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeReverseInvoicePreProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new generate transfer note from the pre processor.
     * 
     * @throws Exception the exception
     */
    public GenerateAirTimeReverseInvoicePreProcessor() throws Exception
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
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }


    /**
     * Generates the transfer note.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    private DelegateResponse generateTransferNote(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Long airtimeReversalIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("airtimeReversalIndex")), 0);
            if (airtimeReversalIndex == 0)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_AIRTIME_REVERSE_INDEX_NOT_PASSED);
                return response;
            }
            AirtimeReversals airtimereversals = null;
            try
            {
                airtimereversals = AirtimeReversalsLocalServiceUtil.getAirtimeReversals(airtimeReversalIndex);
            }
            catch (SystemException e)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_AIRTIME_REVERSE_NOT_FOUND, airtimeReversalIndex.toString());
                return response;
            }
            catch (PortalException e)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_AIRTIME_REVERSE_NOT_FOUND, airtimeReversalIndex.toString());
                return response;
            }
            StringBuilder outputfilePath = new StringBuilder(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "GlobalFileBasePath"));
            String templateFileName = outputfilePath + File.separator + "airtimereversalinvoice.rptdesign";
            String outputfileName = "airtimereversalinvoice_" + airtimeReversalIndex + "." + CommonUtils.getRPTFileExtension();
            outputfilePath.append(File.separator);
            outputfilePath.append("airtimereversalinvoice");
            outputfilePath.append(File.separator);
            String downloadFilePath = outputfilePath + outputfileName;
            ctx.setValue("airtimeReversalIndex", airtimeReversalIndex);
            ctx.setValue("design-file", templateFileName);
            ctx.setValue("outputfilePath", outputfilePath);
            ctx.setValue("outputfileName", outputfileName);
            ctx.setValue("attachment", downloadFilePath);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_CREATE_AIRTIME_REVERSE_INVOICE);
        }
        return response;
    }
}
