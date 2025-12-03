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


/**
 * Provides utility methods for managing PIN history records for subscribers.
 *
 * This class includes operations such as deleting old PIN records and querying PIN
 * history. It serves as a helper for maintaining the security and integrity of subscriber
 * PIN data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PinHistoryManagementUtil
{

    private final static Log logger = LogFactoryUtil.getLog(PinHistoryManagementUtil.class);


    /**
     * Deletes the PIN history records associated with the given subscriber index.
     *
     * @param subscriberIndex The unique index of the subscriber whose PIN history is to
     *            be deleted.
     *
     * @AIGeneratedComment.
     */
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