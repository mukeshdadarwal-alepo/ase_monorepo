package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberOTPLogException;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;
import com.alepo.se.crm.subscriber.service.base.SubscriberOTPLogLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing subscriber OTP logs. This class
 * handles the data access logic required to create, read, update, and delete OTP log
 * entries for subscribers in the system. It extends the base service implementation class
 * to inherit common data access functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SubscriberOTPLog", service = AopService.class)
public class SubscriberOTPLogLocalServiceImpl extends SubscriberOTPLogLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalServiceUtil</code>.
     */

    static Log logger = LogFactoryUtil.getLog(SubscriberOTPLogLocalServiceImpl.class);


    /**
     * Retrieves the OTP log for a subscriber using the given email or mobile number. This
     * method is typically used to fetch the OTP details for verification purposes,
     * ensuring that the user attempting to verify has the correct code.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to
     *            retrieve.
     * @return The SubscriberOTPLog object containing the OTP details, or null if no log
     *         is found.
     *
     * @AIGeneratedComment.
     */
    public SubscriberOTPLog getSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            return subscriberOTPLogPersistence.fetchByEmailOrMobile(emailOrMobile, CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
            logger.warn(" No records found with given combination!");
            return null;
        }
    }


    /**
     * Deletes the OTP log for a subscriber based on the provided email or mobile number.
     * This method is used to remove OTP entries from the database once they are no longer
     * needed, for instance, after the user has successfully verified their identity.
     *
     * @param emailOrMobile The email or mobile number associated with the OTP log to be
     *            deleted.
     *
     * @AIGeneratedComment.
     */
    public void deleteSubscriberOTPLogByEmailOrMobile(String emailOrMobile)
    {
        try
        {
            deleteSubscriberOTPLog(subscriberOTPLogPersistence.findByEmailOrMobile(emailOrMobile, CompanyThreadLocal.getCompanyId()));
        }
        catch (SystemException | NoSuchSubscriberOTPLogException e)
        {
            logger.warn(" No records found with given combination!");
        }
    }
}
