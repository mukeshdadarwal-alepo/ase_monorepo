/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import static com.alepo.se.crm.inventory.constants.InventoryErrorKeys.KEY_FAILED_TO_CREATE_TRANSFER_NOTE;
import static com.alepo.se.crm.inventory.constants.InventoryErrorKeys.KEY_TRANSFER_NOTE_INDEX_NOT_PASSED;
import static com.alepo.se.crm.inventory.constants.InventoryErrorKeys.KEY_TRANSFER_NOTE_NOT_FOUND;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;

import org.osgi.service.component.annotations.Component;


/**
 * The class GenerateTransferNotePreProcessor reads data from the request processor and
 * generates transfer notes.
 */
@SuppressWarnings("serial")
@Component(service = RequestProcessorAbstract.class)
public class GenerateTransferNotePreProcessor extends RequestProcessor
{

    /**
     * Instantiates a new generate transfer note from the pre processor.
     * 
     * @throws Exception the exception
     */
    public GenerateTransferNotePreProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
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
            Long noteIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("noteIndex")), 0);
            if (noteIndex == 0)
            {
                response.setStatusKey(operation, KEY_TRANSFER_NOTE_INDEX_NOT_PASSED);
                return response;
            }
            StockTransferNotes stockTransferNotes = null;
            try
            {
                stockTransferNotes = StockTransferNotesLocalServiceUtil.getStockTransferNotes(noteIndex);
            }
            catch (SystemException e)
            {
                response.setStatusKey(operation, KEY_TRANSFER_NOTE_NOT_FOUND, noteIndex.toString());
                return response;
            }
            catch (PortalException e)
            {
                response.setStatusKey(operation, KEY_TRANSFER_NOTE_NOT_FOUND, noteIndex.toString());
                return response;
            }
            StringBuilder outputfilePath = new StringBuilder(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "GlobalFileBasePath"));
            String templateFileName = outputfilePath + File.separator + "stocktransfernote.rptdesign";
            String outputfileName = "stocktransfernotes_" + noteIndex + "." + CommonUtils.getRPTFileExtension();
            outputfilePath.append(File.separator);
            outputfilePath.append("stock_transfer_notes");
            outputfilePath.append(File.separator);
            String downloadFilePath = outputfilePath + outputfileName;
            String screenName = UserObjectThreadLocal.getObject().getUser().getScreenName();
            ctx.setValue("userId", screenName);
            ctx.setValue("noteIndex", noteIndex);
            ctx.setValue("design-file", templateFileName);
            ctx.setValue("outputfilePath", outputfilePath);
            ctx.setValue("outputfileName", outputfileName);
            ctx.setValue("transferFrom", stockTransferNotes.getTransferFrom());
            Affiliates transferToAffiliate = AffiliatesLocalServiceUtil.getAffiliates(stockTransferNotes.getTransferTo());
            ctx.setValue("transferTo", null != transferToAffiliate ? transferToAffiliate.getAffiliateName() : "");
            ctx.setValue("transferToMail", null != transferToAffiliate ? transferToAffiliate.getEmail() : "");
            ctx.setValue("comment", stockTransferNotes.getComment());
            ctx.setValue("attachment", downloadFilePath);
            response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_FAILED_TO_CREATE_TRANSFER_NOTE);
        }
        return response;
    }
}