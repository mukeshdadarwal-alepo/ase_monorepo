/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import java.io.File;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.CommonUtils;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.StockTransferHistory;
import com.alepo.product.ase.model.StockTransferNotes;
import com.alepo.product.ase.processor.AffiliateAllowedStateUtil;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferHistoryLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferNotesLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.BasicErrorCodes;
import com.alepo.se.crm.inventory.processor.base.RequestProcessor;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class InventoryTransferProcessor manages inventory transfer movement from one location to another.
 */
public class AcceptInventoryTransferProcessor extends RequestProcessor
{

    /**
     * Instantiates a new inventory transfer processor.
     * 
     * @throws Exception the exception
     */
    public AcceptInventoryTransferProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return execute(ctx);
    }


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
     * @param stockTransferNotes
     * @throws SystemException
     */
    private void deleteStockTransferNotesFile(StockTransferNotes stockTransferNotes) throws SystemException
    {
        StringBuilder filePath = new StringBuilder(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "GlobalFileBasePath"));
        String fileName = "stocktransfernotes_" + stockTransferNotes.getNoteIndex() + ".pdf";
        filePath.append(File.separator);
        filePath.append("stock_transfer_notes");
        filePath.append(File.separator);
        String downloadFilePath = filePath + fileName;
        File stockTransferNote = new File(downloadFilePath);
        stockTransferNote.delete();
    }


    /**
     * @param affiliateId
     * @param configurationParams
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    private void validateAffiliateStatus(String affiliateId) throws SystemException, PortalException, AlepoRollBackException
    {
        Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
        AffiliateAllowedStateUtil.checkAffiliateState(affiliate, getConfigurationParamName());
    }
}