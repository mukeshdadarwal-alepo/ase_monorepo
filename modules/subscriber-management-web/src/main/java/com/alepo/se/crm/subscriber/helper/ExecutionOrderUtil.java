package com.alepo.se.crm.subscriber.helper;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.crm.subscriber.delegate.vo.ServiceRequest;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class ExecutionOrderUtil
{

    private static final Log logger = LogFactoryUtil.getLog(ExecutionOrderUtil.class);


    private static boolean hasSubscriptionIdentifier(ServiceRequest o1)
    {
        try
        {
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(o1.getServiceOptionName());
            Map<String, ServiceParameters> allServiceParameter = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
            for (Entry<String, ServiceParameters> param : allServiceParameter.entrySet())
            {
                if (param.getValue().isServiceIdentifier())
                {
                    return true;
                }
            }
            return false;
        }
        catch (Exception ex)
        {
            return false;
        }
    }


    public static int compare(ServiceRequest SR1, ServiceRequest SR2)
    {
        boolean isSR1TokensRequired = isMainService(SR1, SR2);
        boolean isSR2TokensRequired = isMainService(SR2, SR1);
        int priotizeSR1 = -1;
        int noChange = 1;
        if (isSR1TokensRequired != isSR2TokensRequired)
        {
            if (isSR1TokensRequired)
            {
                return priotizeSR1;
            }
            else
            {
                return noChange;
            }
        }
        else if (hasSubscriptionIdentifier(SR1))
        {
            return priotizeSR1;
        }
        else if (SR1.getPurchaseOption() == 0 && SR2.getPurchaseOption() != 0)
        {
            return priotizeSR1;
        }
        return noChange;
    }


/*       public static int compare(ServiceRequest o1, ServiceRequest o2)
    {
        boolean isMainService = isMainService(o1, o2);
        boolean hasInventoryParameter = hasInventoryParameter(o1);
        if (o1.getPurchaseOption() == 0 && hasInventoryParameter)
        {
            if (isMainService)
            {
                return -1;
            }
            else
            {
                return 1;
            }
        }
        else if (hasInventoryParameter)
        {
            if (isMainService)
            {
                return -1;
            }
            else
            {
                return 1;
            }
        }
        else
        {
            if (isMainService)
            {
                return -1;
            }
            else
            {
                return 1;
            }
        }
    }

*/

    private static boolean isMainService(ServiceRequest o1, ServiceRequest o2)
    { 
        if (StringUtils.isNotEmpty(o1.getProvideTokens()))
        {
            List<String> sTokenList = Arrays.asList(o1.getProvideTokens().split(","));
            List<String> rTokenList = Arrays.asList(o2.getRequiredTokens().split(","));
            for (String sToken : sTokenList)
            {
                if (rTokenList.contains(sToken))
                {
                    return true;
                }
            }
        }
        return false;
    }
}