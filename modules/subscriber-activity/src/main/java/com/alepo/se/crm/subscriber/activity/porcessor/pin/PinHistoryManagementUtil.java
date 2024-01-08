package com.alepo.se.crm.subscriber.activity.porcessor.pin;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.alepo.product.ase.model.PinHistory;
import com.alepo.product.ase.service.PinHistoryLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

public class PinHistoryManagementUtil {

	private final static Log logger = LogFactoryUtil.getLog(PinHistoryManagementUtil.class);

	public static void deleteSubscriberPINHistory(Long subscriberIndex) {
		logger.info("Deleting PIN history for : " + subscriberIndex);
		List<PinHistory> userPINHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
				.sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
		List<Long> subscriberPINHistoryIndexList = userPINHistoryList.stream().map(PinHistory::getPinHistoryIndex)
				.collect(Collectors.toList());
		for (Long pk : subscriberPINHistoryIndexList) {
			try {
				PinHistoryLocalServiceUtil.deletePinHistory(pk);
			} catch (PortalException | SystemException e) {
				logger.error("Error while deleting PIN History", e);
			}
		}
	}

}