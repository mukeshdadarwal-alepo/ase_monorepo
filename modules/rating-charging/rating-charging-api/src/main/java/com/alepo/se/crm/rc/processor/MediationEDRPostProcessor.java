package com.alepo.se.crm.rc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.utils.BankTypesHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Component;


/**
 * The MediationEDRPostProcessor class extends the functionality of RequestProcessor to
 * handle mediation and EDR (Event Data Record) post-processing tasks.
 *
 * This class is responsible for performing post-processing actions on EDRs, such as data
 * enrichment, validation, and conversion before they are further processed or stored. It
 * typically works with network mediation systems to process billing and usage data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class MediationEDRPostProcessor extends RequestProcessor
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for MediationEDRPostProcessor. Initializes a new instance of the
     * MediationEDRPostProcessor class, setting up necessary configurations or resources.
     * It may throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If there is an error during the post processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public MediationEDRPostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated in the DelegateContext. This method
     * serves as the entry point for processing requests and is expected to be overridden
     * by subclasses to implement specific business logic.
     *
     * @param ctx The DelegateContext containing the request data to be processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return convertBankNameAndValue(ctx);
    }


    /**
     * Converts the bank name and value from the context to a DelegateResponse object.
     * This method is responsible for extracting bank-related information from the context
     * and converting it into a structured response format that can be used by delegates.
     *
     * @param ctx The DelegateContext containing the bank information to be converted.
     * @return A DelegateResponse object containing the formatted bank name and value.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse convertBankNameAndValue(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            if (ctx.containsKey("rowMap"))
            {
                Map<String, String>[] rowMap = (Map<String, String>[]) ctx.getValue("rowMap");
                List<Map<String, String>> collectedList = Arrays.stream(rowMap).map(listMapper -> {
                    logger.info(listMapper + " test :" + listMapper.get("BankDeducted"));
                    if (listMapper.containsKey("BankDeducted") && listMapper.get("BankDeducted") != null && !listMapper.get("BankDeducted").isEmpty())
                    {
                        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
                        String bankDeducted = listMapper.get("BankDeducted");
                        String[] bankNameValueArray = bankDeducted.split(",");
                        for (String bankNameValue : bankNameValueArray)
                        {
                            try
                            {
                                JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
                                String[] banksArray = bankNameValue.split(":");
                                if (banksArray.length == 2)
                                {
                                    BankTypesHelper helper = BankTypesHelper.getInstance();
                                    BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(Long.parseLong(banksArray[0]));
                                    String categoryValue = helper.getCategoryValue(String.valueOf(bankTypes.getBankCategory()));
                                    String usageVal = helper.convertSmallUnitToBigUnit(categoryValue, Double.parseDouble(banksArray[1]));
                                    String categoryUnit = helper.getBankTypeUnitAndValue(categoryValue)[0];
                                    jsonObject.put("bankName", bankTypes.getBankName());
                                    jsonObject.put("unit", categoryUnit);
                                    jsonObject.put("bankValue", usageVal);
                                    jsonObject.put("isMainWallet", bankTypes.isMainWallet());
                                    jsonArray.put(jsonObject);
                                }
                            }
                            catch (NumberFormatException | PortalException | SystemException e)
                            {
                                logger.warn("failed to parse the bank string:" + e.getMessage());
                                // jsonArray.put(new JSONObjectImpl());
                            }
                        }
                        listMapper.put("BankDeducted", jsonArray.toString());
                    }
                    return listMapper;
                }).collect(Collectors.toList());
                logger.info("collectedList " + collectedList);
                response.setValue("rowMap", collectedList.toArray(new Map[collectedList.size()]));
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error occurred .." + e);
        }
        return response;
    }
}