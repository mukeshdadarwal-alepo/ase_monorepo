package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.StockTransferHistory;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.processor.AffiliateAllowedStateUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.util.Locale;
import java.util.Map;
import org.osgi.service.component.annotations.Component;
import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of inventory transfer acceptance requests.
 *
 * This class is responsible for orchestrating the steps involved in accepting inventory
 * transfers, including validation, updating inventory records, and maintaining
 * transaction integrity. It extends the RequestProcessor to utilize common request
 * handling infrastructure.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AcceptInventoryTransferProcessor extends RequestProcessor
{

    /**
     * Constructor for AcceptInventoryTransferProcessor with a configuration parameter.
     * Initializes the processor with the specified configuration, which could include
     * settings relevant to the inventory transfer process.
     *
     * @param configurationParam A string containing configuration parameters for the
     *            processor.
     * @throws Exception If there is an issue initializing the processor with the given
     *             configuration.
     *
     * @AIGeneratedComment.
     */
    public AcceptInventoryTransferProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes the incoming request for inventory transfer. This method is a protected
     * entry point for handling requests related to inventory transfer, delegating the
     * actual processing to the execute method.
     *
     * @param ctx The delegate context containing the request details.
     * @return A DelegateResponse with the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return execute(ctx);
    }


    /**
     * Executes the inventory transfer process within the given context. This method
     * orchestrates the steps involved in transferring inventory items from one location
     * to another and returns the result as a DelegateResponse.
     *
     * @param ctx The delegate context that provides necessary information for the
     *            execution.
     * @return A DelegateResponse indicating the outcome of the execution process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse execute(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        Map<String, String[]> parameterMap = ctx.getHTTPParameterMap();
        String[] transferIndexArray = parameterMap.get("transferIndex");
        int successCount = 0;
        int failedCount = 0;
        try
        {
            for (String transferIndex : transferIndexArray)
            {
                long noteIndex = GetterUtil.getLong(transferIndex, 0);
                try
                {
                    StockTransferNotes stockTransferNotes = StockTransferNotesLocalServiceUtil.getStockTransferNotes(noteIndex);
                    if (stockTransferNotes.getStatus() == 0)
                    {
                        validateAffiliateStatus(stockTransferNotes.getTransferTo());
                        acceptInventoryTransfer(stockTransferNotes, 1, ctx);
                    }
                    else if (stockTransferNotes.getStatus() == 2)
                    {
                        validateAffiliateStatus(stockTransferNotes.getTransferFrom());
                        acceptInventoryTransfer(stockTransferNotes, 3, ctx);
                    }
                    else
                    {
                        failedCount++;
                        successCount--;
                    }
                    successCount++;
                }
                catch (AlepoRollBackException ar)
                {
                    throw new AlepoCustomException(operation, ar);
                }
                catch (PortalException | SystemException e)
                {
                    throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_ACCEPT_TRANSFER);
                }
            }
            String responseMessage = StringPool.BLANK;
            Locale locale = CommonUtils.getUserLocale();
            if (successCount > 0)
            {
                if (failedCount > 0)
                {
                    responseMessage = LanguageUtil.get(locale, "INVENTORY_ACCEPT_SUCCESS_FAILED_COUNTS");
                }
                else
                {
                    responseMessage = LanguageUtil.get(locale, "INVENTORY_ACCEPT_SUCCESS_COUNTS");
                }
                responseMessage = responseMessage.replace("{successCount}", Integer.toString(successCount));
                responseMessage = responseMessage.replace("{failedCount}", Integer.toString(failedCount));
                response.setStatusKey(operation, InventoryErrorKeys.KEY_INVENTORY_REJECTED_SUCCESSFULLY, responseMessage);
            }
            else
            {
                response.setStatusKey(operation, BasicErrorCodes.KEY_USER_NOT_ALLOWED_TO_PERFORM_OPERATION);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Accepts an inventory transfer request and updates the transfer status accordingly.
     * This method processes the stock transfer notes, updates the inventory, and sets the
     * transfer status to the provided value within the given context.
     *
     * @param stockTransferNotes The stock transfer notes containing the details of the
     *            transfer.
     * @param transferStatus The status to be set for the inventory transfer.
     * @param ctx The delegate context in which the operation is performed.
     *
     * @AIGeneratedComment.
     */
    private void acceptInventoryTransfer(StockTransferNotes stockTransferNotes, int transferStatus, DelegateContext ctx)
            throws PortalException, SystemException
    {
        int destInventoryStatus = GetterUtil.getInteger(String.valueOf(ctx.getValue("destInventoryStatus")), 0);
        InventoryRepositoryLocalServiceUtil.updateAndAcceptInventoryRepository(stockTransferNotes, destInventoryStatus);
        stockTransferNotes.setStatus(transferStatus);
        StockTransferNotesLocalServiceUtil.updateStockTransferNotes(stockTransferNotes);
        StockTransferHistory stockTransferHistory = StockTransferHistoryLocalServiceUtil
                .createStockTransferHistory(CounterLocalServiceUtil.increment(StockTransferHistory.class.getName()));
        stockTransferHistory.setStockTransferId(stockTransferNotes.getNoteIndex());
        stockTransferHistory.setStatus(stockTransferNotes.getStatus());
        stockTransferHistory.setPerformedBy(ctx.getUser().getScreenName());
        stockTransferHistory.setTransactionDate(ctx.getDateStamp());
        StockTransferHistoryLocalServiceUtil.addStockTransferHistory(stockTransferHistory);
        logger_.info("Added history for : " + stockTransferHistory.getStockTransferId() + " " + stockTransferHistory.getPerformedBy() + " "
                + stockTransferHistory.getTransactionDate());
        deleteStockTransferNotesFile(stockTransferNotes);
    }


    /**
     * Deletes the file associated with the stock transfer notes. This method ensures that
     * the file related to the stock transfer notes is removed from the system to maintain
     * data integrity and free up storage.
     *
     * @param stockTransferNotes The stock transfer notes object whose associated file is
     *            to be deleted.
     * @throws SystemException If there is a system-level error preventing the file
     *             deletion.
     *
     * @AIGeneratedComment.
     */
    private void deleteStockTransferNotesFile(StockTransferNotes stockTransferNotes) throws SystemException
    {
        StringBuilder filePath = new StringBuilder(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "GlobalFileBasePath"));
        String fileName = "stocktransfernotes_" + stockTransferNotes.getNoteIndex() + "." + CommonUtils.getRPTFileExtension();
        filePath.append(File.separator);
        filePath.append("stock_transfer_notes");
        filePath.append(File.separator);
        String downloadFilePath = filePath + fileName;
        File stockTransferNote = new File(downloadFilePath);
        stockTransferNote.delete();
    }


    /**
     * Validates the status of an affiliate based on the provided affiliate ID. This
     * method checks if the affiliate is active and eligible for transactions. If the
     * affiliate's status is not valid, it throws an exception.
     *
     * @param affiliateId The unique identifier of the affiliate to be validated.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is an issue specific to the portal logic.
     * @throws AlepoRollBackException If there is a need to roll back the transaction due
     *             to an invalid affiliate status.
     *
     * @AIGeneratedComment.
     */
    private void validateAffiliateStatus(String affiliateId) throws SystemException, PortalException, AlepoRollBackException
    {
        Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
        AffiliateAllowedStateUtil.checkAffiliateState(affiliate, getConfigurationParamName());
    }
}