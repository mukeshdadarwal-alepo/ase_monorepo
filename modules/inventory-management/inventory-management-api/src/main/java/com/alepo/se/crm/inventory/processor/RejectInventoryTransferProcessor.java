/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.CommonUtils;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.StockTransferHistory;
import com.alepo.product.ase.model.StockTransferNotes;
import com.alepo.product.ase.processor.AffiliateAllowedStateUtil;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferHistoryLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferNotesLocalServiceUtil;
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
public class RejectInventoryTransferProcessor extends RequestProcessor
{

    /**
     * Instantiates a new inventory transfer processor.
     * 
     * @throws Exception the exception
     */
    public RejectInventoryTransferProcessor(String configurationParam) throws Exception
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
            long loggedInAffiliateIndex = LiferayExtensionHelper.getLoggedInAffiliateIndex();
            if (loggedInAffiliateIndex < 0)
            {
                throw new AlepoCustomException(operation, BasicErrorCodes.KEY_USER_NOT_ALLOWED_TO_PERFORM_OPERATION);
            }
            for (String transferIndex : transferIndexArray)
            {
                long noteIndex = GetterUtil.getLong(transferIndex, 0);
                try
                {
                    StockTransferNotes stockTransferNotes = StockTransferNotesLocalServiceUtil.getStockTransferNotes(noteIndex);
                    if (stockTransferNotes.getStatus() == 0)
                    {
                        Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(stockTransferNotes.getTransferTo());
                        AffiliateAllowedStateUtil.checkAffiliateState(affiliate, getConfigurationParamName());
                        rejectInventoryTransfer(stockTransferNotes, 2, 6, ctx);
                        successCount++;
                    }
                    else
                    {
                        failedCount++;
                    }
                }
                catch (AlepoRollBackException ar)
                {
                    throw new AlepoCustomException(operation, ar);
                }
                catch (PortalException | SystemException e)
                {
                    throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_REJECT_TRANSFER);
                }
            }
            String responseMessage = StringPool.BLANK;
            Locale locale = CommonUtils.getUserLocale();
            if (successCount > 0)
            {
                if (failedCount > 0)
                {
                    responseMessage = LanguageUtil.get(locale, "INVENTORY_REJECT_SUCCESS_FAILED_COUNTS");
                }
                else
                {
                    responseMessage = LanguageUtil.get(locale, "INVENTORY_REJECT_SUCCESS_COUNTS");
                }
                responseMessage = responseMessage.replace("{successCount}", Integer.toString(successCount));
                responseMessage = responseMessage.replace("{failedCount}", Integer.toString(failedCount));
                response.setStatusKey(operation, InventoryErrorKeys.KEY_INVENTORY_ACCEPTED_SUCCESSFULLY, responseMessage);
            }
            else
            {
                response.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_REJECT_TRANSFER);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private void rejectInventoryTransfer(StockTransferNotes stockTransferNotes, int transferStatus, int destInventoryStatus, DelegateContext ctx)
            throws PortalException, SystemException
    {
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
    }
}