package com.alepo.se.crm.subscriber.action.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * Provides a collection of static utility methods for service parameter manipulation. The
 * ServiceUtil class is designed to centralize common operations related to service
 * parameters within the system, such as conversion and context setting for different
 * scenarios.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ServiceUtil
{

    private static final Log logger = LogFactoryUtil.getLog(ServiceUtil.class);


    /**
     * Private constructor to prevent instantiation of this utility class. ServiceUtil is
     * a final class containing static utility methods, and as such, it is not meant to be
     * instantiated.
     *
     * @AIGeneratedComment.
     */
    private ServiceUtil()
    {
        super();
    }


    /**
     * Converts service parameters for adding a new subscriber within the delegate
     * context. This method is responsible for transforming service parameters when a new
     * subscriber is being added, ensuring that the parameters meet the required format
     * and standards.
     *
     * @param ctx The delegate context containing the service parameters for the new
     *            subscriber.
     * @throws AlepoCustomException If the conversion of parameters fails due to
     *             system-specific rules.
     *
     * @AIGeneratedComment.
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


    /**
     * Sets a parameter in the context specifically for the 'add subscriber' operation.
     * This private method assists in preparing the context with the necessary service
     * option parameters when adding a new subscriber to the system.
     *
     * @param ctx The delegate context to be modified.
     * @param serviceOptionInstance The instance of the service option to be set in the
     *            context.
     *
     * @AIGeneratedComment.
     */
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
     * Converts service parameters within the delegate context for general processing.
     * This method handles the conversion of service parameters to a format required by
     * the system, potentially throwing a custom exception if the conversion fails.
     *
     * @param ctx The delegate context containing the service parameters to be converted.
     * @throws AlepoCustomException If there is an issue with the conversion process.
     *
     * @AIGeneratedComment.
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
     * Sets a specific service parameter in the delegate context based on provided indices
     * and names. This private method is used internally to assign values to service
     * options within the context, using the indices and names to locate and update the
     * correct parameter.
     *
     * @param ctx The delegate context in which to set the parameter.
     * @param serviceOptionIndex An array of indices to identify the service option.
     * @param soIndex The index of the service option within the context.
     * @param serviceName The name of the service to which the option belongs.
     * @param serviceOptionName The name of the service option to be set.
     *
     * @AIGeneratedComment.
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
     * Retrieves the index of the service account from the delegate context. This method
     * is used to extract the service account index which is essential for other
     * operations that require a reference to a specific service account within the
     * context.
     *
     * @param ctx The delegate context from which to retrieve the service account index.
     *
     * @AIGeneratedComment.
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
     * Processes service parameters for update or purchase operations within the delegate
     * context. This method takes the current delegate context and applies transformations
     * to the service parameters, preparing them for subsequent update or purchase
     * actions.
     *
     * @param ctx The delegate context containing the service parameters to be processed.
     *
     * @AIGeneratedComment.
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