package com.alepo.se.crm.subscriber.activity.processor.pin;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PINHistoryValidateUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;


@Component(service = RequestProcessorAbstract.class)
public class GeneratePinProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GeneratePinProcessor.class);


    /**
     * Instantiates a Generate PIN Processor processor.
     * 
     * @throws Exception the exception
     */
    public GeneratePinProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public GeneratePinProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    private DelegateResponse setSubscriberPIN(DelegateContext ctx, String cmd) throws AlepoCustomException
    {
        logger_.info("Set subscriber pin initiated..");
        String subscriberId = "";
        DelegateResponse response = new DelegateResponse();
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("subscriberId"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "deviceToken / subscriberId");
            return response;
        }
        try
        {
            String pinLength = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "SubscriberPINLength");
            if (!NumberUtils.isDigits(ctx.getStringValue("PIN")))
            {
                response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_INVALID_PIN);
                return response;
            }
            if (String.valueOf(ctx.getValue("PIN")).length() < GetterUtil.getInteger(pinLength))
            {
                response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_PIN_LENGTH_ERROR, pinLength);
                return response;
            }
            Subscriber subscriber = getSubscriber(ctx);
            if (null == subscriber)
            {
                response.setStatusKey(cmd, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
                return response;
            }
            if (ctx.containsKey("deviceToken") && StringUtils.isNotBlank(ctx.getStringValue("deviceToken")) && cmd.equals("ADD"))
            {
                subscriber.setDeviceToken(ctx.getStringValue("deviceToken"));
            }
            if (ctx.containsKey("pushNotificationToken") && StringUtils.isNotBlank(ctx.getStringValue("pushNotificationToken")) && cmd.equals("ADD"))
            {
                subscriber.setPushNotificationToken(ctx.getStringValue("pushNotificationToken"));
            }
            subscriber.setPin(encryptPIN(ctx.getStringValue("PIN")));
            if (!PINHistoryValidateUtil.validateUpdatePIN(ctx, response))
            {
                return response;
            }
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            logger_.info("PIN set for subscriber " + subscriberId);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), "Unable to set PIN", e.getMessage());
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }


    private String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            logger_.error("Error occurred in encrypting PIN: " + e.getMessage());
        }
        return null;
    }


    private DelegateResponse authenticateSubscriberPIN(DelegateContext ctx) throws AlepoCustomException
    {
        logger_.info("Authenticated pin initiated..");
        DelegateResponse response = new DelegateResponse();
        String subscriberId = "";
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("subscriberId"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "deviceToken / subscriberId");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("subscriberId") && StringUtils.isBlank(ctx.getStringValue("subscriberId"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, "deviceToken / subscriberId");
            return response;
        }
        try
        {
            Subscriber subscriber = getSubscriber(ctx);
            if (null == subscriber)
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "User Not Found");
                return response;
            }
            if (StringUtils.isBlank(subscriber.getPin()))
            {
                response.setStatusKey(ctx.getOperationCode(), LiferayExtensionErrorKeys.KEY_PIN_NOT_INITIALIZED);
                response.setValue("status", LiferayExtensionErrorKeys.KEY_PIN_NOT_INITIALIZED);
                return response;
            }
            if (!(subscriber.getPin()).equalsIgnoreCase(encryptPIN(ctx.getStringValue("PIN"))))
            {
                response.setStatusKey(ctx.getOperationCode(), LiferayExtensionErrorKeys.KEY_INVALID_PIN);
                response.setValue("status", LiferayExtensionErrorKeys.KEY_INVALID_PIN);
                return response;
            }
            logger_.info("User Authenticated for" + subscriberId);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, e.getMessage());
            logger_.error("Error occurred in authenticating subscriber PIN: " + e.getMessage());
        }
        return response;
    }


    private Subscriber getSubscriber(DelegateContext ctx)
    {
        Subscriber subscriber = null;
        try
        {
            if (ctx.containsKey("subscriberId"))
            {
                String subscriberId = ctx.getStringValue("subscriberId");
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            }
            else
            {
                String deviceToken = ctx.getStringValue("deviceToken");
                subscriber = SubscriberLocalServiceUtil.getSubscriberAssociatedWithToken(deviceToken);
            }
        }
        catch (NoSuchSubscriberException | SystemException e)
        {
            logger_.info("Unable fetch Subscriber Details for given subscriberId");
            logger_.error("Error occurred: " + e.getMessage());
        }
        return subscriber;
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String cmd = getConfigurationParamName();
        logger_.info("INITIATED PIN PROCESS......." + cmd);
        try
        {
            if (cmd.equals("ADD"))
            {
                return setSubscriberPIN(ctx, cmd);
            }
            else
            {
                return authenticateSubscriberPIN(ctx);
            }
        }
        catch (AlepoCustomException e)
        {
            response.setStatusKey(ctx.getOperationCode(), "Unable to update PIN", e.getMessage());
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
