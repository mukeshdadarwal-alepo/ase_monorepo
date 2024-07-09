package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Component;


/**
 * The FetchPolicyForTransferProcessor class extends the RequestProcessor to handle the
 * retrieval and application of policies for inventory transfers. It provides mechanisms
 * to override inventory transfer costs and prepare necessary data for policy enforcement.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchPolicyForTransferProcessor extends RequestProcessor
{

    /**
     * Constructor for FetchPolicyForTransferProcessor. Initializes a new instance of the
     * processor which is responsible for fetching and applying transfer policies.
     *
     * @throws Exception If there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public FetchPolicyForTransferProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the request contained within the DelegateContext. This is the entry point
     * for handling inventory transfer requests and applying the relevant policies.
     *
     * @param ctx The DelegateContext containing the request and associated data.
     * @return A DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String modeType = (String) ctx.getValue("modeType");
        if (modeType.equalsIgnoreCase("override"))
        {
            response = overRideInventoryTransferCost(ctx);
            return response;
        }
        else if (modeType.equalsIgnoreCase("nooverride"))
        {
            noOverRideInventoryCost(ctx);
        }
        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        return response;
    }


    /**
     * Processes the inventory cost without applying any overrides. This method is used
     * when the delegate context's policies do not require any cost modifications.
     *
     * @param ctx The DelegateContext containing the inventory data.
     *
     * @AIGeneratedComment.
     */
    private void noOverRideInventoryCost(DelegateContext ctx)
    {
        String transferFrom = ctx.getStringValue("transferFrom");
        String[] inventoryIndexArray = ctx.getStringValue("inventoryIndex").split(",", -1);
        Map<Long, StockTransferPolicyDetail> details = null;
        Affiliates affiliates = null;
        try
        {
            affiliates = AffiliatesLocalServiceUtil.getAffiliates(transferFrom);
            if (affiliates != null)
            {
                details = StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliates.getAffiliateIndex(),
                        affiliates.getPolicyIndex(), inventoryIndexArray);
                prepairData(details, ctx, inventoryIndexArray);
            }
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
        }
    }


    /**
     * Prepares the data required for processing stock transfer policies by organizing the
     * provided details. It may modify the DelegateContext to include additional data
     * needed for subsequent operations.
     *
     * @param details A map of stock transfer policy details keyed by their identifiers.
     * @param ctx The DelegateContext to be updated with the prepared data.
     * @param inventoryIndexArray An array of inventory indices used to identify specific
     *            inventory items.
     *
     * @AIGeneratedComment.
     */
    private void prepairData(Map<Long, StockTransferPolicyDetail> details, DelegateContext ctx, String[] inventoryIndexArray)
    {
        try
        {
            logger_.info("stock transfer policy details.. " + details);
            Map<Long, InventoryTransferData> InventoryTransferDataMap = new HashMap<Long, InventoryTransferData>();
            long policyIndex = 0l;
            for (Entry<Long, StockTransferPolicyDetail> entry : details.entrySet())
            {
                InventoryTransferDataMap.put(entry.getKey(), new InventoryTransferData(entry.getValue()));
                policyIndex = entry.getValue().getPolicyIndex();
            }
            for (String inventoryIndex : inventoryIndexArray)
            {
                InventoryRepository iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(GetterUtil.getLong(inventoryIndex));
                if (iRepository != null)
                {
                    if (InventoryTransferDataMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                    {
                        InventoryTransferData data = InventoryTransferDataMap.get((long) iRepository.getInventoryTypeIndex());
                        data.count = data.count + 1;
                        InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                    }
                }
            }
            ctx.setValue("policyIndex", policyIndex);
            ctx.setValue("transferCharge", InventoryTransferDataMap);
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
        }
    }


    /**
     * Overrides the inventory transfer cost based on the policies defined in the
     * DelegateContext. This method calculates the new cost and updates the context with
     * the overridden values.
     *
     * @param ctx The DelegateContext containing the necessary data for processing the
     *            cost override.
     * @return A DelegateResponse containing the result of the cost override operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse overRideInventoryTransferCost(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        try
        {
            String[] inventoryIndexArray = ctx.getStringValue("inventoryIndex").split(",", -1);
            List<String> inventoryTypeIndexArray = Arrays.asList(ctx.getStringValue("inventoryTypeIndex").split(",", -1));
            String[] discounts = ctx.getStringValue("discount").split(",", -1);
            String[] discountType = ctx.getStringValue("discountType").split(",", -1);
            String[] taxTypeIndex = ctx.getStringValue("taxTypeIndex").split(",", -1);
            Map<Long, InventoryTransferData> InventoryTransferDataMap = new HashMap<Long, InventoryTransferData>();
            int j = 0;
            if (inventoryTypeIndexArray.size() == discounts.length && discounts.length == discountType.length
                    && discountType.length == taxTypeIndex.length && inventoryIndexArray != null)
            {
                for (int i = 0; i < inventoryIndexArray.length; i++)
                {
                    long inventoryIndex = Long.parseLong(inventoryIndexArray[i]);
                    InventoryRepository iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryIndex);
                    if (iRepository != null)
                    {
                        if (InventoryTransferDataMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                        {
                            InventoryTransferData data = InventoryTransferDataMap.get((long) iRepository.getInventoryTypeIndex());
                            data.count = data.count + 1;
                            InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                        }
                        else
                        {
                            j = inventoryTypeIndexArray.indexOf(String.valueOf(iRepository.getInventoryTypeIndex()));
                            if (j > -1)
                            {
                                InventoryTransferData data = new InventoryTransferData();
                                data.cost = GetterUtil.getDouble(ctx.getStringValue(iRepository.getInventoryTypeIndex() + "_cost"), 0);
                                data.discount = GetterUtil.getDouble(discounts[j], 0);
                                data.discountType = GetterUtil.getInteger(discountType[j], 0);
                                data.taxTypeIndex = GetterUtil.getInteger(taxTypeIndex[j], 0);
                                data.inventoryTypeIndex = GetterUtil.getInteger(inventoryTypeIndexArray.get(j), 0);
                                data.count = 1;
                                InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                            }
                            else
                            {
                                response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
                                break;
                            }
                        }
                    }
                    else
                    {
                        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
                        break;
                    }
                }
            }
            else
            {
                logger_.info("invalid data received");
                response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
            }
            ctx.setValue("transferCharge", InventoryTransferDataMap);
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
        }
        return response;
    }
}