/**
 * 
 */
package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * @author KailasChougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateServiceContractFees extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * @throws AlepoCustomException
     */
    public AddUpdateServiceContractFees() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest
     * (com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        ServiceOptions serviceOption = (ServiceOptions) ctx.getValue("entity");
        try
        {
            if (ctx.containsKey("serviceOptionContractFeeJSON") && ctx.getValue("serviceOptionContractFeeJSON") != null
                    && StringUtils.isNotBlank(ctx.getValue("serviceOptionContractFeeJSON").toString()))
            {
                addUpdateServiceOptionContractFee(ctx, serviceOption);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private void addUpdateServiceOptionContractFee(DelegateContext ctx, ServiceOptions serviceOption) throws AlepoCustomException
    {
        try
        {
            JSONObject serviceOptionContractFeeJSON = JSONFactoryUtil.createJSONObject(ctx.getValue("serviceOptionContractFeeJSON").toString());
            int totalContract = GetterUtil.getInteger(serviceOptionContractFeeJSON.getString("totalContract"), 0);
            long serviceOptionIndex = GetterUtil.getLong(serviceOptionContractFeeJSON.getString("serviceOptionIndex"));
            ServiceOptionContractFeesLocalServiceUtil.deleteServiceOptionContractFeesByServiceOption(serviceOptionIndex);
            logger.info("Total contract : " + totalContract);
            JSONArray serviceOptionDataArray = serviceOptionContractFeeJSON.getJSONArray("data");
            if (totalContract > 0)
            {
                for (int i = 0; i < serviceOptionDataArray.length(); i++)
                {
                    JSONObject contractDataJSON = serviceOptionDataArray.getJSONObject(i);
                    long contractIndex = GetterUtil.getLong(contractDataJSON.getString("contractIndex"));
                    logger.debug("Contract Index : " + contractIndex);
                    if (contractIndex != 0)
                    {
                        JSONArray contractDataArray = contractDataJSON.getJSONArray("fees");
                        for (int j = 0; j < contractDataArray.length(); j++)
                        {
                            JSONObject contractFeesJSON = contractDataArray.getJSONObject(j);
                            long feeIndex = GetterUtil.getLong(contractFeesJSON.getString("feeTypeIndex"));
                            double feeAmount = GetterUtil.getDouble(contractFeesJSON.getString("feeAmount"));
                            ServiceOptionContractFees serviceoptioncontractfees = ServiceOptionContractFeesLocalServiceUtil
                                    .createServiceOptionContractFees(CounterLocalServiceUtil.increment(ServiceOptionContractFees.class.getName()));
                            serviceoptioncontractfees.setServiceOptionIndex(serviceOptionIndex);
                            serviceoptioncontractfees.setContractIndex(contractIndex);
                            serviceoptioncontractfees.setFeeTypeIndex(feeIndex);
                            serviceoptioncontractfees.setFeeAmount(feeAmount);
                            ServiceOptionContractFeesLocalServiceUtil.addServiceOptionContractFees(serviceoptioncontractfees);
                            logger.info("Contract fee add : " + serviceoptioncontractfees);
                        }
                    }
                    else
                    {
                        logger.info("Contract index is 0, So service option contract fee is not created.");
                    }
                }
            }
        }
        catch (JSONException jsonExcp)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ADD_SERVICE_OPATON_CONTRACT_FEES, jsonExcp);
        }
        catch (SystemException sysExcp)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ADD_SERVICE_OPATON_CONTRACT_FEES, sysExcp);
        }
        catch (PortalException portExcp)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_ADD_SERVICE_OPATON_CONTRACT_FEES, portExcp);
        }
    }
}
