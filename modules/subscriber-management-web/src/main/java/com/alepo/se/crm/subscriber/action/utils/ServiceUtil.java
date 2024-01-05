/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.action.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.processor.base.SubscriberManagementErrorKeys;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceUtil provides some useful utility methods for service handling.
 */
public final class ServiceUtil
{

    private static final Log logger = LogFactoryUtil.getLog(ServiceUtil.class);


    /**
     * Instantiates a new service util.
     */
    private ServiceUtil()
    {
        super();
    }


    /**
     * Converts the service parameters.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    public static void convertServiceParametersForAddSubscriber(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (ctx.getValue("serviceOptions") != null)
            {
                String[] serviceOptions = GetterUtil.getString((String) ctx.getValue("serviceOptions")).split(StringPool.COMMA, -1);
                logger.info("serviceOptions" + Arrays.toString(serviceOptions));
                for (String serviceOptionInstance : serviceOptions)
                {
                    setParameterInContextForAddSubscriber(ctx, serviceOptionInstance);
                }
            }
        }
        catch (NumberFormatException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
    }


    private static void setParameterInContextForAddSubscriber(DelegateContext ctx, String serviceOptionInstance)
            throws PortalException, SystemException
    {
        logger.info("serviceOptionInstance :" + serviceOptionInstance);
        long serviceOptionIndex = Long.parseLong(serviceOptionInstance.split("_")[1]);
        ServiceOptions serviceOptionsObject = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
        StringBuilder parameters = new StringBuilder();
        if (ctx.containsKey("parameterName_" + serviceOptionInstance))
        {
            logger.info("parameterName : " + ctx.getValue("parameterName_" + serviceOptionInstance));
            String[] paramterName = GetterUtil.getString((String) ctx.getValue("parameterName_" + serviceOptionInstance)).split(StringPool.COMMA, -1);
            for (int index = 0; index < paramterName.length; index++)
            {
                String paramterValue = GetterUtil
                        .getString((String) ctx.getValue("parameterValue_" + serviceOptionInstance + "_" + paramterName[index]));
                logger.info("ParamterName : " + paramterName[index] + " ParamterValue :" + paramterValue);
                if (index != 0)
                {
                    parameters.append(StringPool.SEMICOLON);
                }
                parameters.append(paramterName[index]);
                parameters.append(StringPool.EQUAL);
                parameters.append(paramterValue);
            }
        }
        logger.info("parameters object" + parameters);
        ctx.setValue("service_" + serviceOptionsObject.getServiceName(), serviceOptionsObject.getServiceOptionName());
        ctx.setValue(serviceOptionsObject.getServiceName() + "_parameters", parameters);
    }


    /**
     * Converts the service parameters.
     *
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    public static void convertServiceParameters(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (ctx.getValue("services") != null)
            {
                String[] services = GetterUtil.getString((String) ctx.getValue("services")).split(StringPool.COMMA, -1);
                if (services.length > 0)
                {
                    getServiceAccountIndex(ctx);
                    String[] serviceOptionIndex = GetterUtil.getString((String) ctx.getValue("serviceOptionIndex")).split(StringPool.COMMA, -1);
                    for (int index = 0; index < services.length; index++)
                    {
                        String serviceName;
                        serviceName = ServicesLocalServiceUtil.getServices(Long.valueOf(services[index])).getServiceName();
                        String serviceOptionName;
                        serviceOptionName = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(serviceOptionIndex[index]))
                                .getServiceOptionName();
                        setParameterInContext(ctx, serviceOptionIndex, index, serviceName, serviceOptionName);
                    }
                }
            }
        }
        catch (NumberFormatException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
        catch (PortalException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
        catch (SystemException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_INVALID_SERVICE_REQUEST, e);
        }
    }


    /**
     * Sets the parameters based on service option index, service name and service option
     * name.
     *
     * @param ctx the ctx
     * @param serviceOptionIndex the service option index
     * @param soIndex the so index
     * @param serviceName the service name
     * @param serviceOptionName the service option name
     */
    private static void setParameterInContext(DelegateContext ctx, String[] serviceOptionIndex, int soIndex, String serviceName,
            String serviceOptionName)
    {
        StringBuilder parameters = new StringBuilder();
        if (ctx.containsKey("parameterName_" + serviceOptionIndex[soIndex]))
        {
            String[] paramterName = GetterUtil.getString((String) ctx.getValue("parameterName_" + serviceOptionIndex[soIndex]))
                    .split(StringPool.COMMA, -1);
            for (int index = 0; index < paramterName.length; index++)
            {
                String[] paramterValue = GetterUtil
                        .getString((String) ctx.getValue("parameterValue_" + serviceOptionIndex[soIndex] + paramterName[index]))
                        .split(StringPool.COMMA, -1);
                String value = StringUtils.join(paramterValue, StringPool.COMMA);
                if (index != 0)
                {
                    parameters.append(StringPool.SEMICOLON);
                }
                parameters.append(paramterName[index]);
                parameters.append(StringPool.EQUAL);
                parameters.append(value);
            }
        }
        ctx.setValue("service_" + serviceName, serviceOptionName);
        ctx.setValue(serviceName + "_parameters", parameters);
    }


    /**
     * Returns the service option index.
     *
     * @param ctx the ctx
     * @return the service option index
     */
    public static void getServiceAccountIndex(DelegateContext ctx)
    {
        String[] arrayOfServices = GetterUtil.getString((String) ctx.getValue("services")).split(StringPool.COMMA, -1);
        List<String> newServiceOptionIndex = new ArrayList<String>();
        for (int index = 0; index < arrayOfServices.length; index++)
        {
            String serviceAccountIndex = GetterUtil.getString((String) ctx.getValue("serviceOptionIndex" + arrayOfServices[index]))
                    .split(StringPool.COMMA, -1)[0];
            String[] splitServiceAccountIndex = serviceAccountIndex.split("-");
            if (splitServiceAccountIndex != null && splitServiceAccountIndex.length > 1
                    && arrayOfServices[index].equalsIgnoreCase(splitServiceAccountIndex[1]))
            {
                newServiceOptionIndex.add(splitServiceAccountIndex[0]);
            }
        }
        if (!newServiceOptionIndex.isEmpty())
        {
            ctx.setValue("serviceOptionIndex", StringUtils.join(newServiceOptionIndex, StringPool.COMMA));
        }
    }


    /**
     * Converts the service parameters on update or purchase of a service into API
     * compatible parameters.
     *
     * @param ctx the ctx
     */
    public static void convertServiceParametersForUpdateOrPurchase(DelegateContext ctx)
    {
        ctx.setValue("service_" + ctx.getValue("serviceName"), ctx.getValue("serviceOptionName"));
        ctx.setValue(ctx.getValue("serviceName") + "_identifier", ctx.getValue("serviceTransactionIndex"));
        if (ctx.containsKey("serviceParameterName"))
        {
            String[] serviceParameterName = ((String) ctx.getValue("serviceParameterName")).split(",");
            String parameterNameValuesString = "";
            if (serviceParameterName != null && serviceParameterName.length > 0)
            {
                for (int count = 0; count < serviceParameterName.length; count++)
                {
                    String getValueFrom = "serviceTransactionColumn" + serviceParameterName[count];
                    if (ctx.containsKey(getValueFrom))
                    {
                        String[] serviceTransactionColumn = ((String) ctx.getValue(getValueFrom)).split(",");
                        if (StringUtils.isEmpty(parameterNameValuesString))
                        {
                            parameterNameValuesString = serviceParameterName[count] + "=" + StringUtils.join(serviceTransactionColumn, ",");
                        }
                        else
                        {
                            parameterNameValuesString = parameterNameValuesString + ";" + serviceParameterName[count] + "="
                                    + StringUtils.join(serviceTransactionColumn, ",");
                        }
                    }
                }
            }
            ctx.setValue(ctx.getValue("serviceName") + "_parameters", parameterNameValuesString);
        }
    }
    
    
}