/**
 * 
 */
package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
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
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

import org.apache.commons.collections.MapUtils;
import org.osgi.service.component.annotations.Component;


/**
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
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
