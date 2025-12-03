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
 * Handles the addition and updating of service contract fees in the system.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * adding or updating service contract fees. It encapsulates the business logic required
 * to process these types of requests and ensure that contract fees are correctly managed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateServiceContractFees extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for AddUpdateServiceContractFees.
     *
     * Initializes a new instance of the AddUpdateServiceContractFees class, setting up
     * any necessary state or resources needed for the addition or update of service
     * contract fees. May throw an AlepoCustomException if an error occurs during
     * initialization.
     *
     * @throws AlepoCustomException If initialization fails due to an error.
     *
     * @AIGeneratedComment.
     */
    public AddUpdateServiceContractFees() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming service contract fee request.
     *
     * This method is responsible for processing the request to add or update service
     * contract fees. It utilizes the delegate context to apply the necessary business
     * logic and return the result encapsulated in a DelegateResponse object.
     *
     * @param ctx The delegate context that contains information and state needed for
     *            processing.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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


    /**
     * Adds or updates service option contract fees within the given context.
     *
     * This method handles the logic for adding or updating the contract fees associated
     * with a service option. It takes the service option as input and updates the fees in
     * the system's context. If the operation fails, an AlepoCustomException is thrown.
     *
     * @param ctx The delegate context in which the operation is performed.
     * @param serviceOption The service option for which contract fees are being added or
     *            updated.
     * @throws AlepoCustomException If there is an error during the operation.
     *
     * @AIGeneratedComment.
     */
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
