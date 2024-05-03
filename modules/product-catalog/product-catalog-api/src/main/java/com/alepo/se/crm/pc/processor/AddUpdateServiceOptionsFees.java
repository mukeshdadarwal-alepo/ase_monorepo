/**
 * 
 */
package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.FeeCategoryConstants;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

import org.apache.commons.collections.MapUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class AddUpdateServiceOptionsFees extends RequestProcessorAbstract
{

    // Class Logger
    protected final Log logger = LogFactoryUtil.getLog(AddUpdateServiceOptionsFees.class);


    // Constructor
    public AddUpdateServiceOptionsFees() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        try
        {
            logger.trace("Processing service option fees for the operation " + ctx.getOperationCode());
            ServiceOptions serviceOption = (ServiceOptions) ctx.getValue("entity");
            SortedMap<String, Object> optionFeeTypeIndexMap = getKeysWithPrefix((NavigableMap<String, Object>) ctx.getKeyparamMap(),
                    "optionFeeType-");
            logger.debug("Size of optionFeeTypeIndexMap " + (optionFeeTypeIndexMap != null ? optionFeeTypeIndexMap.size() : 0));
            // Handling FeeTypes
            if (MapUtils.isNotEmpty(optionFeeTypeIndexMap))
            {
                handleFeeTypesProcessing(ctx, serviceOption, optionFeeTypeIndexMap);
            }
            if (ctx.getOperationCode().equals("createServiceOption"))
            {
                checkAlacarteTag(serviceOption, ctx);
            }
        }
        catch (AlepoCustomException e)
        {
            logger.error("Exception occurred while processing service option fees " + e.getErrorMessage());
            response.setStatus(e);
        }
        return response;
    }


    /**
     * This function check for the Alacarte tag for a service option creation.
     */
    public void checkAlacarteTag(ServiceOptions serviceOption, DelegateContext ctx)
    {
        logger.info("Checking for Alacarte tag for service option" + serviceOption.getServiceOptionIndex());
        long serviceIndex = serviceOption.getServiceIndex();
        List<String> serviceTagsList = new ArrayList<String>();
        try
        {
            Services service = ServicesLocalServiceUtil.getServices(serviceIndex);
            serviceTagsList = Arrays.asList(TagsAndTokensLocalServiceUtil.getTag(Long.valueOf(serviceIndex), Services.class).split(","));
            if (serviceTagsList.contains("Alacarte"))
            {
                logger.info("Alacarte Service Found");
                String updateQuery = "update serviceoptions set UPDATEALLOWED = 0 where serviceoptionIndex = "
                        + serviceOption.getServiceOptionIndex();
                CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Exception occurred while fetching service tags for service index " + serviceIndex + " " + e.getMessage());
        }
    }


    /**
     * This function handles fee types processing for a particular service
     */
    private void handleFeeTypesProcessing(DelegateContext ctx, ServiceOptions serviceOption, SortedMap<String, Object> optionFeeTypeIndexMap)
            throws AlepoCustomException
    {
        logger.trace("Start handling fee types processing for service option: " + serviceOption.getServiceOptionIndex());
        boolean isFeeFormulaBased = GetterUtil.getBoolean(ctx.getStringValue("formulateFee"), false);
        List<Long> defaultFeeTypeIndices = Arrays.asList(FeeCategoryConstants.FeeCategory.SERVICE_PERIOD_FEE.getDefaultTypeIndex(),
                FeeCategoryConstants.FeeCategory.SERVICE_SETUP_FEE.getDefaultTypeIndex(),
                FeeCategoryConstants.FeeCategory.DEPOSIT_FEE.getDefaultTypeIndex());
        HashSet<Long> feeTypeIndicesFromInput = getfeeTypeIndicesFromInput(optionFeeTypeIndexMap);
        addDefaultServiceOptionFees(ctx, optionFeeTypeIndexMap, isFeeFormulaBased, defaultFeeTypeIndices, feeTypeIndicesFromInput);
        updateServiceOptionFees(ctx, serviceOption, optionFeeTypeIndexMap, isFeeFormulaBased);
    }


    /**
     * Function to fetch fee type indexes from user input
     */
    private HashSet<Long> getfeeTypeIndicesFromInput(SortedMap<String, Object> optionFeeTypeIndexMap)
    {
        HashSet<Long> feeTypeIndicesFromInput = new HashSet<>();
        for (Map.Entry<String, Object> entry : optionFeeTypeIndexMap.entrySet())
        {
            feeTypeIndicesFromInput.add(Long.parseLong(entry.getValue().toString()));
        }
        return feeTypeIndicesFromInput;
    }


    /**
     * This method adds default service option fees based on whether fee is formula-based
     * or not, checks if fee type indices from input contain default fee type index. If
     * not, it will be inserted.
     */
    private void addDefaultServiceOptionFees(DelegateContext ctx, SortedMap<String, Object> optionFeeTypeIndexMap, boolean isFeeFormulaBased,
            List<Long> defaultFeeTypeIndices, Set<Long> feeTypeIndicesFromInput)
    {
        logger.debug("Default fee type indexes: " + defaultFeeTypeIndices + ", Fee type indexes from input: " + feeTypeIndicesFromInput);
        for (long defaultFeeTypeIndex : defaultFeeTypeIndices)
        {
            if (!feeTypeIndicesFromInput.contains(defaultFeeTypeIndex))
            {
                int identifierIndex = optionFeeTypeIndexMap.size() + 1;
                String optionFeeTypeKey = "optionFeeType-" + identifierIndex;
                optionFeeTypeIndexMap.put(optionFeeTypeKey, defaultFeeTypeIndex);
                ctx.setValue(optionFeeTypeKey, defaultFeeTypeIndex);
                if (isFeeFormulaBased)
                {
                    ctx.setValue("optionFeePriceColumn-" + identifierIndex, "");
                    ctx.setValue("optionFeeMultiplier-" + identifierIndex, "0.0");
                    logger.trace("Added default service options fees for the fee type index " + defaultFeeTypeIndex
                            + ", fee price column $Rate1 and fee multiplier 0.0");
                }
                else
                {
                    ctx.setValue("optionFeeAmount-" + identifierIndex, "0.0");
                    logger.trace("Added default service options fees for the fee type index " + defaultFeeTypeIndex + " and fee amount 0.0");
                }
            }
        }
    }


    /**
     * This function updates service option fees and deletes any unupdated service option
     * fees.
     */
    private void updateServiceOptionFees(DelegateContext ctx, ServiceOptions serviceOption, SortedMap<String, Object> optionFeeTypeIndexMap,
            boolean isFeeFormulaBased) throws AlepoCustomException
    {
        try
        {
            long serviceOptionIndex = serviceOption.getServiceOptionIndex();
            logger.debug("Fetching existing service options fees for service option index " + serviceOptionIndex);
            List<ServiceOptionsFees> existingServiceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex);
            List<Long> updatedOptionFeeTypeIndexList = updateOptionFeeTypeIndexes(ctx, optionFeeTypeIndexMap, serviceOptionIndex, isFeeFormulaBased);
            logger.info("List of all the fees type index associated with the service option index " + serviceOptionIndex + " is as follows "
                    + updatedOptionFeeTypeIndexList);
            deleteUnupdatedServiceOptionFees(existingServiceOptionsFeesList, updatedOptionFeeTypeIndexList);
        }
        catch (SystemException | PortalException sysExcp)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ADD_SERVICE_OPATON_FEES, sysExcp);
        }
    }


    /**
     * This function parses all the entries in the option types index map and update each
     * single service option fee
     */
    private List<Long> updateOptionFeeTypeIndexes(DelegateContext ctx, SortedMap<String, Object> optionFeeTypeIndexMap, long serviceOptionIndex,
            boolean isFeeFormulaBased) throws SystemException, PortalException
    {
        List<Long> updatedOptionFeeTypeIndexList = new ArrayList<Long>();
        for (Map.Entry<String, Object> entry : optionFeeTypeIndexMap.entrySet())
        {
            String indexValue = entry.getKey().split("-")[1];
            long optionFeeTypeIndex = Long.parseLong(entry.getValue().toString());
            if (optionFeeTypeIndex != 0)
            {
                updatedOptionFeeTypeIndexList.add(optionFeeTypeIndex);
                logger.trace("Processing optionFeeTypeIndex: " + optionFeeTypeIndex);
                updateSingleServiceOptionFee(ctx, indexValue, serviceOptionIndex, optionFeeTypeIndex, isFeeFormulaBased);
            }
        }
        return updatedOptionFeeTypeIndexList;
    }


    /**
     * Updates single service option fee
     */
    private void updateSingleServiceOptionFee(DelegateContext ctx, String indexValue, long serviceOptionIndex, long optionFeeTypeIndex,
            boolean isFeeFormulaBased) throws SystemException, PortalException
    {
        String optionFeePriceColumn = StringPool.BLANK;
        double optionFeeMultiplier = 0.0;
        double optionFeeAmount = 0.0;
        if (isFeeFormulaBased)
        {
            String itemName = GetterUtil.getString((String) ctx.getValue("itemList"), StringPool.BLANK);
            optionFeePriceColumn = GetterUtil.getString((String) ctx.getValue("optionFeePriceColumn-" + indexValue));
            if (optionFeePriceColumn != null && !optionFeePriceColumn.isEmpty())
                optionFeePriceColumn = itemName + optionFeePriceColumn;
            optionFeeMultiplier = GetterUtil.getDouble(ctx.getStringValue("optionFeeMultiplier-" + indexValue), 0.0);
        }
        else
        {
            optionFeeAmount = GetterUtil.getDouble(ctx.getStringValue("optionFeeAmount-" + indexValue), 0.0);
        }
        FeesType feesType = FeesTypeLocalServiceUtil.getFeesType(optionFeeTypeIndex);
        int feeCategory = feesType.getFeeCategory();
        ServiceOptionsFeesLocalServiceUtil.updateServiceOptionsFees(serviceOptionIndex, optionFeeTypeIndex, optionFeeAmount, optionFeePriceColumn,
                optionFeeMultiplier, isFeeFormulaBased, feeCategory);
        logger.debug("Service option fee updated successfully for fee type index " + optionFeeTypeIndex);
    }


    /**
     * Deletes service options fees that were not updated
     */
    private void deleteUnupdatedServiceOptionFees(List<ServiceOptionsFees> existingServiceOptionsFeesList, List<Long> updatedOptionFeeTypeIndexList)
            throws PortalException, SystemException
    {
        for (ServiceOptionsFees optionFees : existingServiceOptionsFeesList)
        {
            if (!updatedOptionFeeTypeIndexList.contains(optionFees.getFeeTypeIndex()))
            {
                logger.debug("Deleting service options fees for the fees type index " + optionFees.getFeeTypeIndex());
                ServiceOptionsFeesLocalServiceUtil.deleteServiceOptionsFees(optionFees.getServiceOptionFeeIndex());
            }
        }
    }


    /**
     * Helper method to get a submap from input map where keys start with a certain prefix
     */
    private static SortedMap<String, Object> getKeysWithPrefix(NavigableMap<String, Object> inputMap, String keyPrefix)
    {
        return inputMap.subMap(keyPrefix, keyPrefix + Character.MAX_VALUE);
    }
}
