package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.taglib.util.RoleBasedAccessUtility;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;


@Component(service = RequestProcessorAbstract.class)
public class CheckAndValidateValuesProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(CheckAndValidateValuesProcessor.class);


    public CheckAndValidateValuesProcessor() throws Exception
    {
        super(null, false);
    }


    public CheckAndValidateValuesProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        logger_.info("request initiated.....");
        Map<String, String> userCategoryMap = ConfUtil.getInstance().getKeyValues("[UserCategory]", "admin.conf");
        Map<String, String> userSubCategoryMap = ConfUtil.getInstance().getKeyValues("[UserSubCategory]", "admin.conf");
        DelegateResponse response = getNewResponseObject();
        String checkParam = getConfigurationParamName();
        String[] checkParams = checkParam.split(",");
        Map<String, String> chkMap = new HashMap<String, String>();
        for (String param : checkParams)
        {
            StringTokenizer token = new StringTokenizer(param, ":");
            if (token.countTokens() > 1)
            {
                chkMap.put(token.nextToken(), token.nextToken());
            }
            else
            {
                chkMap.put(param, "String");
            }
        }
        Map<String, Object> requestMap = ctx.getKeyparamMap();
        for (Entry<String, Object> entry : requestMap.entrySet())
        {
            for (String param : chkMap.keySet())
            {
                if (entry.getKey().contains(param))
                {
                    String key = ctx.getStringValue(entry.getKey()).replaceAll(",", "");
                    if (chkMap.get(param).equalsIgnoreCase("int") && StringUtils.isNotBlank(key) && !NumberUtils.isDigits(key))
                    {
                        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, entry.getKey(), entry.getKey());
                        return response;
                    }
                    else if (chkMap.get(param).equalsIgnoreCase("long") && StringUtils.isNotBlank(key) && !isDouble(key))
                    {
                        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, entry.getKey(), entry.getKey());
                        return response;
                    }
                }
            }
        }
        if (!ctx.getStringValue("Password").equals(ctx.getStringValue("ConfirmPassword")))
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PASSWORD_AND_CONFIRM_PASSWORD_DOESNOT_MATCH);
            return response;
        }
        if (ctx.containsKey("userCategory"))
        {
            String category = ctx.getStringValue("userCategory");
            if (!userCategoryMap.containsKey(category))
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_CATEGORY_BLANK_OR_NOT_CONFIGURED);
                return response;
            }
            boolean isAPIUser = false;
            try
            {
                isAPIUser = RoleBasedAccessUtility.getInstance().hasRole("API", ctx.getUser().getUserId());
            }
            catch (Exception e)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
                return response;
            }
            if (isAPIUser)
            {
                if (ctx.containsKey("userSubCategory"))
                {
                    if (StringUtils.isBlank(ctx.getStringValue("userSubCategory")))
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_SUBCATEGORY_BLANK);
                        return response;
                    }
                    else
                    {
                        String subCategory = ctx.getStringValue("userSubCategory");
                        String subCategoryKey = null;
                        for (Map.Entry<String, String> entry : userSubCategoryMap.entrySet())
                        {
                            String[] subCategories = entry.getValue().split(",");
                            for (String elem : subCategories)
                            {
                                if (elem.equals(subCategory))
                                {
                                    subCategoryKey = entry.getKey();
                                    break;
                                }
                            }
                            if (subCategoryKey != null)
                            {
                                break;
                            }
                        }
                        if (!category.equals(subCategoryKey))
                        {
                            response.setStatusKey(ctx.getOperationCode(),
                                    SubscriberActivityErrorKeys.KEY_USER_SUBCATEGORY_NOT_CONFIGURED_WITH_CATAGORY);
                            return response;
                        }
                    }
                }
            }
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    private boolean isDouble(String strNum)
    {
        if (strNum == null)
        {
            return false;
        }
        try
        {
            Double.parseDouble(strNum);
        }
        catch (NumberFormatException nfe)
        {
            return false;
        }
        return true;
    }
}
