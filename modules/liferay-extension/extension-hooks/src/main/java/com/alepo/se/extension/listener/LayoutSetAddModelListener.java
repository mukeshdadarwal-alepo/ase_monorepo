package com.alepo.se.extension.listener;

import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.LayoutSet;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.service.GroupServiceUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

@Component(immediate = true, service = ModelListener.class)
public class LayoutSetAddModelListener extends BaseModelListener<LayoutSet> {

	@Override
	public void onAfterCreate(LayoutSet layoutset) throws ModelListenerException {
		try {
			Group group = GroupServiceUtil.getGroup(layoutset.getGroupId());
			logger_.debug("onAfterCreate: " + group);
			if (group.isSite()) {
				String privateCommunityLar = PropsUtil.get("default.group." + group.getName() + ".private.layouts.lar");
				if (!StringUtils.isEmpty(privateCommunityLar)) {
					File privateLARFile = new File(privateCommunityLar);
					if (privateLARFile.exists()) {
						logger_.info(
								"Uplading Private LAR file " + privateLARFile + " to community " + group.getName());
						Map<String, String[]> parameterMap = new HashMap<String, String[]>();
						// parameterMap.put(PortletDataHandlerKeys.CATEGORIES, new String[] {
						// Boolean.TRUE.toString() });
						parameterMap.put(PortletDataHandlerKeys.PERMISSIONS, new String[] { Boolean.TRUE.toString() });
						parameterMap.put(PortletDataHandlerKeys.PORTLET_DATA, new String[] { Boolean.TRUE.toString() });
						parameterMap.put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT,
								new String[] { Boolean.TRUE.toString() });
						parameterMap.put(PortletDataHandlerKeys.PORTLET_SETUP,
								new String[] { Boolean.TRUE.toString() });
						// parameterMap.put(PortletDataHandlerKeys.USER_PERMISSIONS, new String[] {
						// Boolean.TRUE.toString() });
						// LayoutLocalServiceUtil.addLayout(userId, groupId, privateLayout,
						// parentLayoutId, name, title, layoutset.get, group.getType(), false,
						// group.getFriendlyURL(), null)
						// parameterMap, privateLARFile);
					} else {
						logger_.error("Private LAR file " + privateLARFile + " does not exist");
						privateLARFile = null;
					}
				}
			}
		} catch (Exception e) {
			logger_.error("Error while uploading lar file for layoutset:" + layoutset, e);
		}
	}

	/** The logger_. */
	private static Log logger_ = LogFactoryUtil.getLog(LayoutSetAddModelListener.class);
}
