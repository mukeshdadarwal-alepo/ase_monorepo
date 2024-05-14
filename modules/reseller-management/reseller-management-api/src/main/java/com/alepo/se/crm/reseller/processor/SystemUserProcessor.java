package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.constants.LiferayExtensionErrorKeys;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.extension.utils.SystemUserHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.AddressCityException;
import com.liferay.portal.kernel.exception.AddressStreetException;
import com.liferay.portal.kernel.exception.AddressZipException;
import com.liferay.portal.kernel.exception.ContactNameException;
import com.liferay.portal.kernel.exception.PhoneNumberException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.exception.UserEmailAddressException;
import com.liferay.portal.kernel.exception.UserIdException;
import com.liferay.portal.kernel.exception.UserPasswordException;
import com.liferay.portal.kernel.exception.UserScreenNameException;


/**
 * SystemUserProcessor does add update of affiliate users.
 * 
 * @author Hussain Rana & ratnesh.sachan
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemUserProcessor extends RequestProcessorAbstract
{

    private static Log _logger = LogFactoryUtil.getLog(SystemUserProcessor.class);


    /**
     * Instantiates a new SystemUserProcessor.
     * 
     * @throws Exception the exception
     */
    public SystemUserProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public SystemUserProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String cmd = getConfigurationParamName();
        try
        {
            switch (cmd)
            {
                case "ADD" :
                    return addSystemUser(ctx);
                case "UPDATE" :
                    return updateSystemUser(ctx);
                case "SETPIN" :
                    return setSystemUserPIN(ctx);
                case "AUTHPIN" :
                    return authenticatePIN(ctx);
                default :
                    throw new IllegalArgumentException("Invalid command: " + cmd);
            }
        }
        catch (PortalException | SystemException ex)
        {
            setErrorMessageKey(response, ctx, ex);
        }
        catch (RuntimeException e)
        {
            String errorMessageKey = e.getMessage();
            if (e.getCause().getMessage().contains("UQ_systemuserextended_mobile"))
            {
                errorMessageKey = LiferayExtensionErrorKeys.KEY_MOBILE_NUMBER_ALREADY_EXISTS_ERROR;
            }
            response.setStatusKey(ctx.getOperationCode(), LanguageUtil.get(CommonUtils.getUserLocale(), errorMessageKey));
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    private void setErrorMessageKey(DelegateResponse response, DelegateContext ctx, Exception e)
    {
        String errorMessageKey = e.getMessage();
        //
        if (e.getCause() instanceof UserScreenNameException.MustNotBeDuplicate)
        {
            errorMessageKey = "the-screen-name-you-requested-is-already-taken";
        }
        else if (e.getCause() instanceof UserScreenNameException.MustNotBeReserved)
        {
            errorMessageKey = "the-screen-name-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserScreenNameException.MustValidate)
        {
            errorMessageKey = "Please enter a valid User ID.";
        }
        else if (e.getCause() instanceof UserScreenNameException)
        {
            errorMessageKey = "Please enter a valid User ID.";
        }
        else if (e.getCause() instanceof UserEmailAddressException.MustNotBeDuplicate)
        {
            errorMessageKey = "the-email-address-you-requested-is-already-taken";
        }
        else if (e.getCause() instanceof UserEmailAddressException.MustNotBeReserved)
        {
            errorMessageKey = "the-email-address-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserEmailAddressException)
        {
            errorMessageKey = "please-enter-a-valid-email-address";
        }
        else if (e.getCause() instanceof ContactNameException.MustHaveFirstName)
        {
            errorMessageKey = "please-enter-a-valid-first-name";
        }
        else if (e.getCause() instanceof ContactNameException.MustHaveLastName)
        {
            errorMessageKey = "please-enter-a-valid-last-name";
        }
        else if (e.getCause() instanceof UserIdException.MustNotBeReserved)
        {
            errorMessageKey = "the-user-id-you-requested-is-reserved";
        }
        else if (e.getCause() instanceof UserIdException.MustNotBeNull)
        {
            errorMessageKey = "please-enter-a-valid-user-id";
        }
        else if (e.getCause() instanceof AddressCityException)
        {
            errorMessageKey = "please-enter-a-valid-city";
        }
        else if (e.getCause() instanceof AddressStreetException)
        {
            errorMessageKey = "please-enter-a-valid-street";
        }
        else if (e.getCause() instanceof AddressZipException)
        {
            errorMessageKey = "please-enter-a-valid-zip";
        }
        else if (e.getCause() instanceof NumberFormatException)
        {
            errorMessageKey = "please-enter-a-valid-phone-number";
        }
        else if (e.getCause() instanceof PhoneNumberException)
        {
            errorMessageKey = "please-enter-a-valid-phone-number";
        }
        if (e.getCause() instanceof UserPasswordException.MustNotBeRecentlyUsed)
        {
            errorMessageKey = "that-password-has-already-been-used-please-enter-in-a-different-password";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeTrivial)
        {
            errorMessageKey = "that-password-uses-common-words-please-enter-in-a-password-that-is-harder-to-guess-i-e-contains-a-mix-of-numbers-and-letters";
        }
        else if (e.getCause() instanceof UserPasswordException.MustBeLonger)
        {
            errorMessageKey = "that-password-is-too-short-or-too-long-please-make-sure-your-password-is-between-x-and-512-characters";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeChanged)
        {
            errorMessageKey = "your-password-cannot-be-changed";
        }
        else if (e.getCause() instanceof UserPasswordException.MustNotBeEqualToCurrent)
        {
            errorMessageKey = "your-new-password-cannot-be-the-same-as-your-old-password-please-enter-in-a-different-password";
        }
        if (e.getCause() instanceof UserPasswordException.MustNotBeChangedYet)
        {
            errorMessageKey = "you-cannot-change-your-password-yet-please-wait-at-least-x-before-changing-your-password-again";
        }
        else if (e.getCause() instanceof UserPasswordException.MustMatch)
        {
            errorMessageKey = "the-passwords-you-entered-do-not-match-each-other-please-re-enter-your-password";
        }
        else if (e.getCause() instanceof UserPasswordException)
        {
            errorMessageKey = "that-password-is-invalid-please-enter-in-a-different-password";
        }
        //
        response.setStatusKey(ctx.getOperationCode(), LanguageUtil.get(CommonUtils.getUserLocale(), errorMessageKey));
    }


    /*
     * Adds the affiliate system user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns DelegateResponse the DelegateResponse
     */
    private DelegateResponse addSystemUser(DelegateContext ctx) throws AlepoCustomException, PortalException
    {
        DelegateResponse response = new DelegateResponse();
        Affiliates affiliate = getAffiliate(ctx.getOperationCode(), ctx.getKeyparamMap());
        ctx.setValue("affiliateIndex", affiliate.getAffiliateIndex());
        ctx.setValue("email", SystemUserHelper.getString(ctx.getKeyparamMap(), "emailAddress"));
        boolean status = (affiliate.getAccountStatus() == AffiliateState.Active.getIntValue());
        SystemUserHelper.addUser(ctx.getKeyparamMap(), UserObjectThreadLocal.getObject().getUser().getUserId(), CompanyThreadLocal.getCompanyId(),
                status);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        response.setValue("status", BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    private Affiliates getAffiliate(String operationCode, Map<String, Object> map) throws AlepoCustomException
    {
        Affiliates affiliate = AffiliatesLocalServiceUtil.createAffiliates(0L);
        if (map.containsKey("affiliateId"))
        {
            String affiliateId = (String) map.get("affiliateId");
            affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateId);
            if (affiliate == null)
            {
                throw new AlepoCustomException(operationCode, ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND, affiliateId);
            }
            return affiliate;
        }
        return affiliate;
    }


    /*
     * Updates the affiliate system user .
     * 
     * @param DelegateContext the DelegateContext
     * 
     * @returns DelegateResponse the DelegateResponse
     */
    private DelegateResponse updateSystemUser(DelegateContext ctx) throws PortalException, AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        Affiliates affiliate = getAffiliate(ctx.getOperationCode(), ctx.getKeyparamMap());
        ctx.setValue("affiliateIndex", affiliate.getAffiliateIndex());
        SystemUserHelper.updateSystemUser(ctx.getKeyparamMap(), CompanyThreadLocal.getCompanyId());
        // TODO: To be checked and remove this comment after testing. The keycloak
        // password update is removed from here.
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        response.setValue("status", BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * this method will find the user linked to email id and then will set pin & device
     * token for that user.
     * 
     * @param ctx
     * @return
     */
    private DelegateResponse setSystemUserPIN(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        SystemUserExtended sysUser = null;
        _logger.info("set PIN request Invoked..");
        response = checkMandatoryParams(response, ctx);
        if (response.getStatusCode() != 0)
        {
            _logger.info("getting error on mandatory check processor......");
            return response;
        }
        sysUser = SystemUserHelper.getSystemUser(ctx);
        if (null == sysUser)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND, "User Not Found");
            return response;
        }
        sysUser.setPin(encryptPIN(ctx.getStringValue("PIN")));
        sysUser.setDeviceToken(ctx.getStringValue("deviceToken"));
        try
        {
            SystemUserExtendedLocalServiceUtil.updateSystemUserExtended(sysUser);
            response.setValue("status", "SUCCESS");
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (SystemException e)
        {
            response.setStatusKey(ctx.getOperationCode(), "Unable to set PIN", e.getMessage());
            _logger.warn("Error occurred in setting system user pin: " + e.getMessage());
        }
        return response;
    }


    /**
     * this method is used to check mandatory params and do validations
     * 
     * @param DelegateContext,DelegateResponse
     * @param ctx
     * @return DelegateResponse
     */
    private DelegateResponse checkMandatoryParams(DelegateResponse response, DelegateContext ctx)
    {
        String cmd = getConfigurationParamName();
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("email") && !ctx.containsKey("systemUserId") && !ctx.containsKey("mobileNumber"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                    "deviceToken / email / systemUserId / mobileNumber");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("email") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("email")))
                || (ctx.containsKey("systemUserId") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("systemUserId")))
                || (ctx.containsKey("mobileNumber") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("mobileNumber"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED,
                    "deviceToken / email / systemUserId / mobileNumber");
            return response;
        }
        String pinLength = null;
        try
        {
            pinLength = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "SystemUserPINLength");
        }
        catch (SystemException e)
        {
            _logger.error("Error occurred: " + e.getMessage());
        }
        if (!NumberUtils.isDigits(String.valueOf(ctx.getValue("PIN"))))
        {
            response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            return response;
        }
        if (String.valueOf(ctx.getValue("PIN")).length() < GetterUtil.getInteger(pinLength))
        {
            response.setStatusKey(cmd, LiferayExtensionErrorKeys.KEY_PIN_LENGTH_ERROR, pinLength);
            return response;
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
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
            _logger.error("Error occurred: " + e.getMessage());
        }
        return null;
    }


    /**
     * This method will authenticate PIN linked to device token.
     * 
     * @param ctx
     * @return
     * @throws Exception
     */
    private DelegateResponse authenticatePIN(DelegateContext ctx) throws NoSuchSystemUserExtendedException
    {
        DelegateResponse response = new DelegateResponse();
        response = checkMandatoryParams(response, ctx);
        if (response.getStatusCode() != 0)
        {
            return response;
        }
        SystemUserExtended sysUser;
        sysUser = SystemUserHelper.getSystemUser(ctx);
        if (null == sysUser)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, "User Not Found");
            return response;
        }
        if (!(sysUser.getPin()).equalsIgnoreCase(encryptPIN(ctx.getStringValue("PIN"))))
        {
            response.setStatusKey(ctx.getOperationCode(), LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            response.setValue("status", LiferayExtensionErrorKeys.KEY_INVALID_PIN);
            return response;
        }
        if (StringUtils.isNotBlank(sysUser.getDeviceToken()))
        {
            ctx.setValue("deviceToken", sysUser.getDeviceToken());
        }
        return DelegateHandler.getInstance().process(ctx, "fetchSystemUserByAttribute");
    }
}
