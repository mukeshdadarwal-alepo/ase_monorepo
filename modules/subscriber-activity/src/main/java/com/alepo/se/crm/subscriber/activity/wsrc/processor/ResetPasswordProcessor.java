/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryValidateUtil;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The class ResetPasswordProcessor extends a request processor class to perform the Reset
 * password operation.
 */
@Component(service = RequestProcessorAbstract.class)
public class ResetPasswordProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new WSC login processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public ResetPasswordProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        String token = ctx.getValue("reset_password_token").toString();
        String password = ctx.getValue("password").toString();
        try
        {
            if (StringUtils.isEmpty(token))
            {
                throw new SystemException("Invalid url Id");
            }
            if (StringUtils.isEmpty(password))
            {
                throw new SystemException("Invalid passowrd");
            }
            long subscriberIndex = validateToken(token);
            if (subscriberIndex == 0)
            {
                logger_.info("Invalid subscriber !");
                throw new SystemException("Invalid reset url!");
            }
            Subscriber subscribers = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            if (null != subscribers)
            {
                List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                        .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
                int allowedPasswordSize = 0;
                String regex = null;
                List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
                if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
                {
                    CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
                    allowedPasswordSize = customerPasswordPolicy.getUniquePasswordCount();
                    regex = customerPasswordPolicy.getPattern();
                }
                ctx.setValue("subscriberIndex", subscriberIndex);
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
                boolean presentInPasswordHistory = false;
                for (int i = 0; i < allowedPasswordSize && i < userPasswordHistoryList.size(); i++)
                {
                    PasswordHistory passwordHistory = (PasswordHistory) userPasswordHistoryList.get(i);
                    PasswordHistory passwordHistoryiml = PasswordHistoryLocalServiceUtil.createPasswordHistory(0L);
                    String decryptedPassword = passwordHistoryiml.decryptPassword(passwordHistory.getPassword());
                    if (decryptedPassword.equals(password))
                    {
                        presentInPasswordHistory = true;
                        break;
                    }
                }
                if (validatePasswordRegex(password, regex))
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_PASSWORD, password);
                }
                else if (subscriber.getPassword().equals(password))
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PASSWORD_SAME_AS_CURRENT_ERROR);
                }
                else if (presentInPasswordHistory)
                {
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_UPDATE_PASSWORD,
                            Integer.toString(allowedPasswordSize));
                }
                else
                {
                    PasswordHistoryValidateUtil.validateUpdatePassword(ctx, response);
                    subscribers.setPassword(password);
                    SubscriberLocalServiceUtil.updateSubscriber(subscribers);
                    response.setStatusKey("requestPassword", SubscriberActivityErrorKeys.KEY_SUCCESS);
                }
            }
        }
        catch (SystemException | PortalException | NumberFormatException | AlepoRollBackException e)
        {
            response.setStatusKey("requestPassword", SubscriberActivityErrorKeys.KEY_RESET_LINK_EXPIRED);
        }
        return response;
    }


    private long validateToken(String token)
    {
        EncoderAlgo decoder = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            String decryptedOTP = decoder.decrypt(token);
            LocalDateTime localDateTime = LocalDateTime.now();
            StringTokenizer tokenArray = new StringTokenizer(decryptedOTP);
            if (tokenArray.countTokens() == 2)
            {
                String timeStamp = tokenArray.nextToken();
                boolean isExpired = localDateTime.isBefore(LocalDateTime.parse(timeStamp));
                if (!isExpired)
                {
                    logger_.info("password reset link is already expired!");
                    throw new SystemException("password reset link is already expired!");
                }
                return GetterUtil.getLong(tokenArray.nextToken());
            }
            else
            {
                logger_.info("unbale to validate token for rest the password");
            }
        }
        catch (Exception e)
        {
            logger_.error("Error occurred in validating token: " + e.getMessage());
        }
        return 0L;
    }


    private boolean validatePasswordRegex(String password, String regex)
    {
        try
        {
            logger_.info("Password : " + password);
            logger_.info("Regex : " + regex);
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(password);
            logger_.info("Is Password Valid ::" + matcher.matches());
            if (!matcher.matches())
                return true;
        }
        catch (Exception e)
        {
            logger_.error("Error occurred in validating password regex: " + e.getMessage());
        }
        return false;
    }
}
