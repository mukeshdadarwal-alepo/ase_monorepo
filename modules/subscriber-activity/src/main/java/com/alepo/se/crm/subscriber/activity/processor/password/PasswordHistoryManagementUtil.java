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


public class PasswordHistoryManagementUtil
{

    private final static Log logger = LogFactoryUtil.getLog(PasswordHistoryManagementUtil.class);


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
