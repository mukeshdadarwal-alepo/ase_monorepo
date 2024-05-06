package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.StringTokenizer;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class CheckAndValidateValuesProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(CheckAndValidateValuesProcessor.class);


    public CheckAndValidateValuesProcessor() throws AlepoCustomException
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
        logger.info("request initiated.....");
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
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
                        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, key, entry.getKey());
                        return response;
                    }
                    else if (chkMap.get(param).equalsIgnoreCase("long") && StringUtils.isNotBlank(key) && !isDouble(key))
                    {
                        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, key, entry.getKey());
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
        validateCategoryAndSubCategory(response, ctx);
        return response;
    }


    /**
     * This method is used to validate user categories and sub-categories.
     * 
     * @param response current DelegateResponse instance
     * @param ctx context of the current delegate. It doesn't return anything but updates
     *            the status key of the response.
     */
    public void validateCategoryAndSubCategory(DelegateResponse response, DelegateContext ctx)
    {
        Map<String, String> userCategoryMap = ConfUtil.getInstance().getKeyValues("[UserCategory]", "admin.conf");
        Map<String, String> userSubCategoryMap = ConfUtil.getInstance().getKeyValues("[UserSubCategory]", "admin.conf");
        if (!ctx.containsKey("userCategory") && ctx.containsKey("userSubCategory"))
        {
            logger.debug("User category not found but user sub-category is present.");
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_CATEGORY_BLANK_OR_NOT_CONFIGURED);
            return;
        }
        if (ctx.containsKey("userCategory"))
        {
            String userCategory = ctx.getStringValue("userCategory");
            if (!userCategoryMap.containsKey(userCategory))
            {
                // If userCategory is not valid update the response status and return it
                logger.debug("Invalid userCategory received " + userCategory);
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_CATEGORY_BLANK_OR_NOT_CONFIGURED);
                return;
            }
            if (ctx.containsKey("userSubCategory"))
            {
                String userSubCategory = ctx.getStringValue("userSubCategory");
                if (StringUtils.isNotBlank(userSubCategory))
                {
                    // Check if any of these subcategories match the input
                    // subcategory. If match found, set the category as subCategoryKey
                    String subCategoryKey = userSubCategoryMap.entrySet().stream()
                            .filter(e -> Arrays.asList(e.getValue().split(",")).contains(userSubCategory)).map(Map.Entry::getKey).findFirst()
                            .orElse(StringPool.BLANK);
                    if (StringUtils.isBlank(subCategoryKey) || !userCategory.equals(subCategoryKey))
                    {
                        logger.debug("User subcategory not configured with category.");
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_USER_SUBCATEGORY_NOT_CONFIGURED_WITH_CATAGORY);
                        return;
                    }
                }
            }
        }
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
