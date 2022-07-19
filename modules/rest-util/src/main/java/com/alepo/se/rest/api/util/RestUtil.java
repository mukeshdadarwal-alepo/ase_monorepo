package com.alepo.se.rest.api.util;

import com.alepo.se.rest.api.impl.RestConverter;
import com.alepo.se.rest.api.pojo.RestResponse;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;


public class RestUtil
{

    public static boolean validateQueryParam(MultivaluedMap<String, String> queryParams, String[] requiredKeys, boolean allowNone)
    {
        boolean isRequiredKeyExist = true;
        for (String key : requiredKeys)
        {
            if (!queryParams.containsKey(key))
            {
                isRequiredKeyExist = false;
                break;
            }
        }
        if (queryParams.size() == 0 && allowNone)
        {
            return true;
        }
        else if (!isRequiredKeyExist)
        {
            queryParams.add("invalidQueryParam", GetterUtil.getString(queryParams.entrySet().stream().findFirst().get().getKey(), StringPool.BLANK));
        }
        return isRequiredKeyExist;
    }


    public RestResponse notFound(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(GetterUtil.getString(formParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK),
                BasicErrorCodes.KEY_MESSAGE_RECORD_NOT_FOUND);
        return RestConverter.createRestResponse(delegateResponse);
    }


    public RestResponse invalidQueryParamResponse(MultivaluedMap<String, String> queryParams)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        String operationName = GetterUtil.getString(queryParams.getFirst(StringPoolExt.OPERATION), StringPool.BLANK);
        delegateResponse.setStatusKey(operationName, "INVALID_PARAMETER_NAME", queryParams.entrySet().stream().findFirst().get().getKey());
        return RestConverter.createRestResponse(delegateResponse);
    }
}
