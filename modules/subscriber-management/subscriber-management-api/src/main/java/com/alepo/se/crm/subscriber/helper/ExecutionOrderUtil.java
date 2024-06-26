package com.alepo.se.crm.subscriber.helper;

import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * The ExecutionOrderUtil class provides utilities for determining the execution order of
 * service requests. It contains methods for comparing and sorting service requests based
 * on predefined business rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExecutionOrderUtil
{

    private static final Log logger = LogFactoryUtil.getLog(ExecutionOrderUtil.class);


    /**
     * Checks whether the given ServiceRequest (o1) has a subscription identifier. The
     * presence of a subscription identifier may be critical for further processing of the
     * service request.
     *
     * @param o1 The ServiceRequest to check for a subscription identifier.
     * @return true if a subscription identifier is present, false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Compares two ServiceRequest objects (SR1 and SR2) for order. Returns a negative
     * integer, zero, or a positive integer as the first argument is less than, equal to,
     * or greater than the second. This method is typically used for sorting or
     * prioritizing service requests.
     *
     * @param SR1 The first ServiceRequest to be compared.
     * @param SR2 The second ServiceRequest to be compared.
     * @return a negative integer, zero, or a positive integer as SR1 is less than, equal
     *         to, or greater than SR2.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Determines if the first ServiceRequest (o1) is the main service compared to the
     * second ServiceRequest (o2). The business logic to determine the 'main' service is
     * implemented within this method.
     *
     * @param o1 The first ServiceRequest object to compare.
     * @param o2 The second ServiceRequest object to compare.
     * @return true if o1 is the main service, false otherwise.
     *
     * @AIGeneratedComment.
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