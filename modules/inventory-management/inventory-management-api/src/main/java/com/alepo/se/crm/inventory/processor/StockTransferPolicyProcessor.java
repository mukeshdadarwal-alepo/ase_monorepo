package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.StringTokenizer;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class StockTransferPolicyProcessor extends RequestProcessorAbstract
{

    public StockTransferPolicyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return createOrUpdateStockTransferPolicy(ctx);
    }


    private DelegateResponse createOrUpdateStockTransferPolicy(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        StockTransferPolicy stockTransferPolicy;
        try
        {
            stockTransferPolicy = (StockTransferPolicy) UIHelper.getObject(ctx.getKeyparamMap(),
                    UIHelper.returnEntityIMPL(StockTransferPolicy.class));
            if ("deleteStockTransferPolicy".equalsIgnoreCase(ctx.getOperationCode()))
            {
                try
                {
                    StockTransferPolicy transferPolicy = StockTransferPolicyLocalServiceUtil
                            .getStockTransferPolicy(stockTransferPolicy.getPolicyIndex());
                    if (transferPolicy == null)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_RECORD_NOT_FOUND);
                    }
                    DependentCheckUtil.getInstance().validateDependencies("stockTransferPolicy", transferPolicy.getStockTransferPolicyName(),
                            transferPolicy);
                    StockTransferPolicyDetailLocalServiceUtil.deletePolicyAndDetails(stockTransferPolicy.getPolicyIndex());
                }
                catch (AlepoCustomException e)
                {
                    delegateResponse.setStatus(e);
                    return delegateResponse;
                }
                catch (PortalException portalException)
                {
                    delegateResponse.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_FAIL_TO_DELETE_Record, stockTransferPolicy.toString());
                    return delegateResponse;
                }
                catch (AlepoRollBackException e)
                {
                    delegateResponse.setStatusKey(ctx.getOperationCode(), e.getErrorKey(), stockTransferPolicy.toString());
                    return delegateResponse;
                }
            }
            else
            {
                if (stockTransferPolicy.getPolicyIndex() == 0)
                {
                    stockTransferPolicy.setPolicyIndex(CounterLocalServiceUtil.increment(StockTransferPolicy.class.getName()));
                    StockTransferPolicyLocalServiceUtil.addStockTransferPolicy(stockTransferPolicy);
                }
                else
                {
                    StockTransferPolicyLocalServiceUtil.updateStockTransferPolicy(stockTransferPolicy);
                }
                createOrUpdateStockTransferPolicyDetail(ctx, stockTransferPolicy);
            }
            delegateResponse.setValue("entity", stockTransferPolicy);
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            delegateResponse.setStatus(e);
        }
        catch (SystemException e)
        {
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_CREATE_UPDATE_POLICY);
            if (e.getCause() instanceof ORMException)
            {
                delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_DUPLICATE_ENTRY);
            }
        }
        catch (ClassNotFoundException e)
        {
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_CREATE_UPDATE_POLICY);
        }
        return delegateResponse;
    }


    private void createOrUpdateStockTransferPolicyDetail(DelegateContext ctx, StockTransferPolicy stockTransferPolicy) throws SystemException
    {
        if (ctx.containsKey("inventoryTypeIndex"))
        {
            String inventoryTypeIndexStr = ctx.getStringValue("inventoryTypeIndex");
            String discountType = ctx.getStringValue("discountType");
            String taxTypeIndex = ctx.getStringValue("taxTypeIndex");
            StringTokenizer inventoryTypeTokenizer = new StringTokenizer(inventoryTypeIndexStr, ",");
            StringTokenizer discountTypeTokenizer = new StringTokenizer(discountType, ",");
            StringTokenizer taxTypeIndexTokenizer = new StringTokenizer(taxTypeIndex, ",");
            while (inventoryTypeTokenizer.hasMoreTokens())
            {
                String inventoryTypeIndex = inventoryTypeTokenizer.nextToken();
                double discounts = GetterUtil.getDouble(ctx.getStringValue(inventoryTypeIndex + "_discount"), 0d);
                int discountTypes = GetterUtil.getInteger(discountTypeTokenizer.nextToken(), 0);
                long taxTypeIdx = GetterUtil.getLong(taxTypeIndexTokenizer.nextToken(), 0l);
                Double inventoryWiseCost = GetterUtil.getDouble(ctx.getStringValue(inventoryTypeIndex + "_cost"), 0);
                StockTransferPolicyDetail stockTransferPolicyDetail = StockTransferPolicyDetailLocalServiceUtil
                        .getStockTransferPolicyDetailByPolicyAndInventory(stockTransferPolicy.getPolicyIndex(),
                                GetterUtil.getLong(inventoryTypeIndex));
                if (stockTransferPolicyDetail == null)
                {
                    StockTransferPolicyDetailPK primaryKey = new StockTransferPolicyDetailPK(
                            CounterLocalServiceUtil.increment(StockTransferPolicyDetail.class.getName()), GetterUtil.getLong(inventoryTypeIndex));
                    stockTransferPolicyDetail = StockTransferPolicyDetailLocalServiceUtil.createStockTransferPolicyDetail(primaryKey);
                    stockTransferPolicyDetail.setPolicyIndex(stockTransferPolicy.getPolicyIndex());
                    stockTransferPolicyDetail.setCost(inventoryWiseCost);
                    stockTransferPolicyDetail.setDiscount(discounts);
                    stockTransferPolicyDetail.setDiscountType(discountTypes);
                    stockTransferPolicyDetail.setTaxTypeIndex(taxTypeIdx);
                    StockTransferPolicyDetailLocalServiceUtil.addStockTransferPolicyDetail(stockTransferPolicyDetail);
                }
                else
                {
                    stockTransferPolicyDetail.setCost(inventoryWiseCost);
                    stockTransferPolicyDetail.setDiscount(discounts);
                    stockTransferPolicyDetail.setDiscountType(discountTypes);
                    stockTransferPolicyDetail.setTaxTypeIndex(taxTypeIdx);
                    StockTransferPolicyDetailLocalServiceUtil.updateStockTransferPolicyDetail(stockTransferPolicyDetail);
                }
            }
        }
    }
}