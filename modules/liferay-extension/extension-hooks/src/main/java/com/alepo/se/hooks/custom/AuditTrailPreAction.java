package com.alepo.se.hooks.custom;

import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Set;
import java.util.Map.Entry;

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

		// System.out.println("AuditTrailPreAction servlet.service.events.pre=" +
		// lifecycleEvent);

		if (_log.isInfoEnabled()) {
			_log.info("AuditTrailPreAction");
		}

		Set<Entry<String, String[]>> entrySet = lifecycleEvent.getRequest().getParameterMap().entrySet();
		for (Entry<String, String[]> entry : entrySet)
			_log.trace("Key: " + entry.getKey() + " Value:" + entry.getValue());

	}

	/** */
	private static final Log _log = LogFactoryUtil.getLog(AuditTrailPreAction.class);
}