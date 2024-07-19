package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


/**
 * Provides utility methods for managing the password history of subscribers.
 *
 * This class contains static methods to add and delete password history records. It is
 * used to enforce password policies by keeping track of old passwords and ensuring they
 * are not reused.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PasswordHistoryManagementUtil
{

    private final static Log logger = LogFactoryUtil.getLog(PasswordHistoryManagementUtil.class);


    /**
     * Adds a new entry to the password history for a specific subscriber.
     *
     * This method records a new password change by storing the provided password
     * associated with the subscriber's index. It is typically called during password
     * updates to maintain a history of passwords for security purposes.
     *
     * @param subscriberIndex The unique index of the subscriber whose password history is
     *            being updated.
     * @param password The new password to be added to the history.
     *
     * @AIGeneratedComment.
     */
    public static void addSubscriberPasswordHistory(Long subscriberIndex, String password)
    {
        logger.info("Adding password history for : " + subscriberIndex);
        PasswordHistory passwordHistory = PasswordHistoryLocalServiceUtil.createPasswordHistory(0L);
        passwordHistory.setSubscriberIndex(subscriberIndex);
        passwordHistory.setPassword(passwordHistory.enryptPassword(password));
        passwordHistory.setUpdatedTimeStamp(new Date());
        try
        {
            PasswordHistoryLocalServiceUtil.addPasswordHistory(passwordHistory);
        }
        catch (SystemException e)
        {
            logger.error("Error while adding Password History", e);
        }
    }


    /**
     * Deletes the password history associated with a given subscriber index.
     *
     * This method is used to clear the historical passwords of a subscriber when the
     * password history is no longer needed, for instance, after a password reset.
     *
     * @param subscriberIndex The unique index of the subscriber whose password history is
     *            to be deleted.
     *
     * @AIGeneratedComment.
     */
    public static void deleteSubscriberPasswordHistory(Long subscriberIndex)
    {
        logger.info("Deleting password history for : " + subscriberIndex);
        List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        List<Long> subscriberPasswordHistoryIndexList = userPasswordHistoryList.stream().map(PasswordHistory::getPasswordHistoryIndex)
                .collect(Collectors.toList());
        for (Long pk : subscriberPasswordHistoryIndexList)
        {
            try
            {
                PasswordHistoryLocalServiceUtil.deletePasswordHistory(pk);
            }
            catch (PortalException | SystemException e)
            {
                logger.error("Error while deleting Password History", e);
            }
        }
    }
}
