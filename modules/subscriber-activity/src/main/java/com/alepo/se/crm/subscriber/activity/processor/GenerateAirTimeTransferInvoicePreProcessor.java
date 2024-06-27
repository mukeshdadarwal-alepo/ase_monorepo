package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;
import com.alepo.se.crm.subscriber.service.AirtimeTransferHistoryLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;

import org.osgi.service.component.annotations.Component;


@SuppressWarnings("serial")
/**
 * Handles the preprocessing of airtime transfer invoice generation requests.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for the
 * initial processing of airtime transfer invoices. It includes methods to validate
 * request data, generate preliminary documentation, and prepare the processing context
 * for subsequent steps in the workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirTimeTransferInvoicePreProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GenerateAirTimeTransferInvoicePreProcessor.
     *
     * Initializes a new instance of the preprocessor class responsible for handling the
     * initial steps in generating an airtime transfer invoice. It may throw an exception
     * if initialization fails due to configuration errors or other issues.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public GenerateAirTimeTransferInvoicePreProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the airtime transfer request based on the provided delegate context.
     *
     * This protected method is an override from the RequestProcessorAbstract class. It
     * handles the specific logic required to process airtime transfer invoice requests,
     * ensuring that the necessary validations and operations are performed.
     *
     * @param ctx The delegate context containing the request details and necessary data
     *            to process the request.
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
     * Generates a transfer note for the given delegate context.
     *
     * This private method is responsible for creating a transfer note document, which is
     * a record of the airtime transfer request being processed. The method uses the
     * context information provided to generate the note.
     *
     * @param ctx The delegate context containing necessary information for generating the
     *            transfer note.
     * @return A DelegateResponse object containing the generated transfer note details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse generateTransferNote(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            Long historyIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("historyIndex")), 0);
            if (historyIndex == 0)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_AIRTIME_HISTORY_INDEX_NOT_PASSED);
                return response;
            }
            AirtimeTransferHistory airtimeTransferHistory = null;
            try
            {
                airtimeTransferHistory = AirtimeTransferHistoryLocalServiceUtil.getAirtimeTransferHistory(historyIndex);
            }
            catch (SystemException e)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_TRANSFER_AIRTIME_NOT_FOUND, historyIndex.toString());
                return response;
            }
            catch (PortalException e)
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_TRANSFER_AIRTIME_NOT_FOUND, historyIndex.toString());
                return response;
            }
            StringBuilder outputfilePath = new StringBuilder(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "GlobalFileBasePath"));
            String templateFileName = outputfilePath + File.separator + "airtimeinvoice.rptdesign";
            String outputfileName = "airtimetransferinvoice_" + historyIndex + "." + CommonUtils.getRPTFileExtension();
            outputfilePath.append(File.separator);
            outputfilePath.append("airtime_transfer_invoice");
            outputfilePath.append(File.separator);
            String downloadFilePath = outputfilePath + outputfileName;
            String screenName = UserObjectThreadLocal.getObject().getUser().getScreenName();
            ctx.setValue("userId", screenName);
            ctx.setValue("historyIndex", historyIndex);
            ctx.setValue("design-file", templateFileName);
            ctx.setValue("outputfilePath", outputfilePath);
            ctx.setValue("outputfileName", outputfileName);
            ctx.setValue("transferFrom", airtimeTransferHistory.getTransferFrom());
            ctx.setValue("transferTo", airtimeTransferHistory.getTransferTo());
            ctx.setValue("comment", airtimeTransferHistory.getComments());
            ctx.setValue("attachment", downloadFilePath);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_CREATE_AIRTIME_INVOICE);
        }
        return response;
    }
}
