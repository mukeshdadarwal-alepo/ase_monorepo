package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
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
import com.alepo.se.taglib.util.LiferayExtensionHelper;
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

import java.util.Locale;
import java.util.Map;
import org.osgi.service.component.annotations.Component;
import org.apache.commons.lang.StringUtils;


/**
 * The RejectInventoryTransferProcessor class, extends the RequestProcessor to
 * specifically handle the rejection of inventory transfers.
 *
 * This class is responsible for the business logic associated with rejecting inventory
 * transfer requests. It ensures that the transfer is not only rejected but also that the
 * inventory records reflect the correct statuses post-rejection. It is designed to work
 * within a larger inventory management system and interfaces with other components to
 * maintain data integrity.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RejectInventoryTransferProcessor extends RequestProcessor
{

    /**
     * Constructor for RejectInventoryTransferProcessor, initializes the processor with a
     * configuration parameter. The configuration parameter is typically used to set up
     * the processor with necessary settings or context required for the rejection
     * process.
     *
     * @param configurationParam A string parameter used for processor configuration.
     * @throws Exception if there is an issue with processor initialization.
     *
     * @AIGeneratedComment.
     */
    public RejectInventoryTransferProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * The method processRequest, processes the incoming request to reject an inventory
     * transfer. It orchestrates the steps required to perform the rejection, such as
     * validating the request, updating inventory statuses, and handling any exceptions.
     *
     * @param ctx The delegate context which provides the necessary information to process
     *            the request.
     * @return DelegateResponse The response object indicating the success or failure of
     *         the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return execute(ctx);
    }


    /**
     * The method execute, is the entry point for processing a delegate context within the
     * RejectInventoryTransferProcessor. It handles the execution of the business logic
     * associated with the rejection of inventory transfers. The method takes a
     * DelegateContext object, which contains all the necessary data and context for the
     * execution.
     *
     * @param ctx The delegate context containing data for the execution process.
     * @return DelegateResponse The response object representing the result of the
     *         execution.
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


    /**
     * The method rejectInventoryTransfer, rejects a stock transfer request and updates
     * the inventory statuses accordingly. This method takes the stock transfer notes
     * object, the desired transfer status to set, and the destination inventory status to
     * update. It performs the necessary business logic to ensure the transfer is rejected
     * and the inventory statuses reflect this change.
     *
     * @param stockTransferNotes The stock transfer notes containing information about the
     *            transfer.
     * @param transferStatus The status to set for the transfer rejection.
     * @param destInventoryStatus The inventory status to set for the destination
     *            inventory after rejection.
     * @param ctx The delegate context for additional information required during
     *            processing.
     *
     * @AIGeneratedComment.
     */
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