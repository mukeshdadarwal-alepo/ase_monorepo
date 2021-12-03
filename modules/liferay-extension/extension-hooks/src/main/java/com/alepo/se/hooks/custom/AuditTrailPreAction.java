package com.alepo.se.hooks.custom;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.Map.Entry;
import java.util.Set;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.MDC;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = "key=servlet.service.events.pre", service = LifecycleAction.class)
public class AuditTrailPreAction implements LifecycleAction {

	@Activate
	public void activate() {

		if (_log.isInfoEnabled()) {
			_log.info("activate");
		}
	}

	@Override
	public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
		putMDCValuesInContext(lifecycleEvent.getRequest());
		if (_log.isInfoEnabled()) {
			_log.info("AuditTrailPreAction");
		}
		Set<Entry<String, String[]>> entrySet = lifecycleEvent.getRequest().getParameterMap().entrySet();
		for (Entry<String, String[]> entry : entrySet) {
			_log.trace("Key: " + entry.getKey() + " Value:" + entry.getValue());
		}
	}

	private void putMDCValuesInContext(HttpServletRequest httpServletRequest) {
		String subscriberIndex = ParamUtil.get(httpServletRequest, "subscriberIndex", StringPool.BLANK);
		String subscriberId = ParamUtil.get(httpServletRequest, "subscriberId", StringPool.BLANK);
		MDC.put("subscriberIndex", subscriberIndex);
		MDC.put("subscriberId", subscriberId);
		MDC.put("RequestId", getRequestId(httpServletRequest));
	}

	private String getRequestId(HttpServletRequest httpServletRequest) {
		String transactionId = ParamUtil.get(httpServletRequest, "transactionId", StringPool.BLANK);
		String requestId = ParamUtil.get(httpServletRequest, "RequestId", StringPool.BLANK);
		if (transactionId.equalsIgnoreCase(StringPool.BLANK) && requestId.equalsIgnoreCase(StringPool.BLANK)) {
			requestId = UUID.randomUUID().toString();
		}
		return requestId;
	}

	/** */
	private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}