/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.io.File;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.AirtimeTransferHistory;
import com.alepo.product.ase.service.AirtimeTransferHistoryLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferNotesLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.security.auth.UserObjectThreadLocal;



// TODO: Auto-generated Javadoc
/**
 * The class GenerateAirTimeTransferInvoicePreProcessor reads data from the request processor and generates airtime transfer invoice.
 */
@SuppressWarnings("serial")
public class GenerateAirTimeTransferInvoicePreProcessor extends RequestProcessor
{

    /**
     * Instantiates a new generate transfer note from the pre processor.
     * 
     * @throws Exception the exception
     */
    public GenerateAirTimeTransferInvoicePreProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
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
            String outputfileName = "airtimetransferinvoice_" + historyIndex + ".pdf";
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
            response.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_CREATE_AIRTIME_INVOICE);
        }
        return response;
    }
}
