/**
 * 
 */
package com.alepo.product.ase.processor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

import org.apache.commons.collections.MapUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServiceOptionsFees;
import com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.product.ase.model.FeesType;
import com.alepo.product.ase.service.FeesTypeLocalServiceUtil;

import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author KailasChougule
 *
 */
public class AddUpdateServiceOptionsFees extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * @throws AlepoCustomException
     */
    public AddUpdateServiceOptionsFees() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        ServiceOptions serviceOption = (ServiceOptions) ctx.getValue("entity");
        try
        {
            processServiceOptionFees(ctx, serviceOption);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private void processServiceOptionFees(DelegateContext ctx, ServiceOptions serviceOption) throws AlepoCustomException
    {
        SortedMap<String, Object> optionFeeMap = getByPrefix((NavigableMap<String, Object>) ctx.getKeyparamMap(), "optionFeeType-");
        try
        {
            if (optionFeeMap != null && MapUtils.isNotEmpty(optionFeeMap))
            {
                boolean formulateFeeFlag = GetterUtil.getBoolean((String) ctx.getValue("formulateFee"), false);
                long serviceOptionIndex = serviceOption.getServiceOptionIndex();
                List<ServiceOptionsFees> existingServiceFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex);
                List<Long> updatedOptionFeeTypeIndex = new ArrayList<Long>();
                for (Map.Entry<String, Object> entry : optionFeeMap.entrySet())
                {
                    String indexVal = entry.getKey().split("-")[1];
                    long optionFeeTypeIndex = Long.parseLong(entry.getValue().toString());
                    if (optionFeeTypeIndex != 0)
                    {
                        updatedOptionFeeTypeIndex.add(new Long(optionFeeTypeIndex));
                        String optionFeePriceColumn = StringPool.BLANK;
                        double optionFeeMultiplier = 0.0;
                        double optionFeeAmount = 0.0;
                        if (formulateFeeFlag)
                        {
                            String itemName = GetterUtil.getString((String) ctx.getValue("itemList"), StringPool.BLANK);
                            optionFeePriceColumn = GetterUtil.getString((String) ctx.getValue("optionFeePriceColumn-" + indexVal));
                            if (optionFeePriceColumn != null && !optionFeePriceColumn.isEmpty())
                                optionFeePriceColumn = itemName + optionFeePriceColumn;
                            optionFeeMultiplier = GetterUtil.getDouble((String) ctx.getValue("optionFeeMultiplier-" + indexVal), 0.0);
                        }
                        else
                            optionFeeAmount = GetterUtil.getDouble((String) ctx.getValue("optionFeeAmount-" + indexVal));
                        FeesType feesType = FeesTypeLocalServiceUtil.getFeesType(optionFeeTypeIndex);
                        int feeCategory = feesType.getFeeCategory();
                        ServiceOptionsFeesLocalServiceUtil.updateServiceOptionsFees(serviceOptionIndex, optionFeeTypeIndex, optionFeeAmount,
                                optionFeePriceColumn, optionFeeMultiplier, formulateFeeFlag, feeCategory);
                    }
                }
                logger.debug("Total Option Fee Type Index : " + updatedOptionFeeTypeIndex);
                for (ServiceOptionsFees obj : existingServiceFeesList)
                {
                    if (!updatedOptionFeeTypeIndex.contains(obj.getFeeTypeIndex()))
                    {
                        logger_.debug("Deleting service option fee entry --- " + obj.getServiceOptionFeeIndex());
                        ServiceOptionsFeesLocalServiceUtil.deleteServiceOptionsFees(obj.getServiceOptionFeeIndex());
                    }
                }
            }
        }
        catch (SystemException | PortalException sysExcp)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ADD_SERVICE_OPATON_FEES, sysExcp);
        }
    }


    private static SortedMap<String, Object> getByPrefix(NavigableMap<String, Object> myMap, String prefix)
    {
        return myMap.subMap(prefix, prefix + Character.MAX_VALUE);
    }
}
