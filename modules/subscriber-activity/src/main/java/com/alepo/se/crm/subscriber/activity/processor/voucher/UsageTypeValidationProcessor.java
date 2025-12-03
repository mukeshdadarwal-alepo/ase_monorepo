package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class UsageTypeValidationProcessor extends RequestProcessorAbstract
{

    private static final Log _log = LogFactoryUtil.getLog(UsageTypeValidationProcessor.class);
    private static Map<String, Integer> usageTypeBankCategoryMapping = new HashMap<>();


    public UsageTypeValidationProcessor() throws AlepoCustomException
    {
        super(null, false);
        usageTypeBankCategoryMapping.put("monetary", 1);
        usageTypeBankCategoryMapping.put("voice", 2);
        usageTypeBankCategoryMapping.put("data", 3);
        usageTypeBankCategoryMapping.put("sms", 5);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String usageType = ctx.getStringValue("usageType");
            String bankName = ctx.getStringValue("bankName");
            if (!usageTypeBankCategoryMapping.keySet().contains(usageType.toLowerCase()))
            {
                response.setStatusKey(operation, "UNSUPPORTED_USAGE_TYPE", "Unsupported usage type: " + usageType);
                return response;
            }
            if (!isValidUsageType(usageType, bankName))
            {
                response.setStatusKey(operation, "INVALID_USAGE_TYPE", "Invalid usage type for the given bank name");
                return response;
            }
            response.setStatusKey(operation, "SUCCESS", "Usage type validation successful");
        }
        catch (Exception e)
        {
            _log.error("Error validating usage type: " + e.getMessage(), e);
            response.setStatusKey(operation, "ERROR_VALIDATING_USAGE_TYPE", e.getMessage());
        }
        return response;
    }


    private boolean isValidUsageType(String usageType, String bankName) throws SystemException
    {
        // Get the bank category value from the mapping
        int bankCategoryValue = -1;
        try
        {
            bankCategoryValue = usageTypeBankCategoryMapping.get(usageType.toLowerCase());
        }
        catch (NumberFormatException e)
        {
            _log.error("Invalid bank category value in configuration: " + bankCategoryValue);
            return false;
        }
        // Validate against the bankTypes record
        try
        {
            int bankCategory = BankTypesLocalServiceUtil.getBankType(bankName).getBankCategory();
            return bankCategory == bankCategoryValue;
        }
        catch (Exception e)
        {
            _log.error("Error retrieving bank type information: " + e.getMessage(), e);
            return false;
        }
    }
}