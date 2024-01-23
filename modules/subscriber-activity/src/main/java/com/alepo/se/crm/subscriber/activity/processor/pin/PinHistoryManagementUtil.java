package com.alepo.se.crm.subscriber.activity.processor.pin;

import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.service.PinHistoryLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class PinHistoryManagementUtil
{

    private final static Log logger = LogFactoryUtil.getLog(PinHistoryManagementUtil.class);


    public static void deleteSubscriberPINHistory(Long subscriberIndex)
    {
        logger.info("Deleting PIN history for : " + subscriberIndex);
        List<PinHistory> userPINHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        List<Long> subscriberPINHistoryIndexList = userPINHistoryList.stream().map(PinHistory::getPinHistoryIndex).collect(Collectors.toList());
        for (Long pk : subscriberPINHistoryIndexList)
        {
            try
            {
                PinHistoryLocalServiceUtil.deletePinHistory(pk);
            }
            catch (PortalException | SystemException e)
            {
                logger.error("Error while deleting PIN History", e);
            }
        }
    }
}