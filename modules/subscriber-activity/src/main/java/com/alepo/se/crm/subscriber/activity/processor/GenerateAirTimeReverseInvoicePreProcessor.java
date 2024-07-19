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
 * The GenerateAirTimeReverseInvoicePreProcessor class processes airtime transaction
 * requests to generate reverse invoices.
 *
 * It extends the RequestProcessorAbstract class to inherit common request processing
 * capabilities and implements additional logic specific to reverse invoice generation for
 * airtime transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeReverseInvoicePreProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GenerateAirTimeReverseInvoicePreProcessor.
     *
     * This constructor initializes the preprocessor for generating reverse invoices for
     * airtime transactions. It may throw an exception if initialization fails due to
     * environment or configuration issues.
     *
     * @throws Exception if the preprocessor cannot be properly initialized.
     *
     * @AIGeneratedComment.
     */
    public GenerateAirTimeReverseInvoicePreProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and prepares a response.
     *
     * This protected method takes a DelegateContext object, which contains the request
     * details, and processes it to generate an appropriate DelegateResponse with the
     * result of the request handling.
     *
     * @param ctx The DelegateContext object encapsulating request data.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return generateTransferNote(ctx);
    }


    /**
     * Generates a transfer note based on the context provided.
     *
     * This method uses the DelegateContext to extract necessary information and create a
     * transfer note, which is a detailed document used to authorize the transfer of goods
     * or services.
     *
     * @param ctx The context containing information required for generating the transfer
     *            note.
     * @return A DelegateResponse object containing the transfer note details.
     *
     * @AIGeneratedComment.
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
