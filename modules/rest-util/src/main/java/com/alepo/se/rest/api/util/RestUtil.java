package com.alepo.se.rest.api.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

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
}
