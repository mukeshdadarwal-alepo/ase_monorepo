package com.alepo.se.notification.scheduler;

import aQute.bnd.annotation.metatype.Meta;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

/**
 * @author Jamie Sammons
 */
@ExtendedObjectClassDefinition(category = "community-tools")
@Meta.OCD(id = "com.liferay.akismet.internal.configuration.AkismetServiceConfiguration", localization = "content/Language", name = "akismet-configuration-name")
public interface AkismetServiceConfiguration {

	@Meta.AD(name = "api-key", required = false)
	public String akismetApiKey();

	@Meta.AD(name = "enable-for-message-boards", required = false)
	public boolean messageBoardsEnabled();

	@Meta.AD(deflt = "30", name = "reportable-time", required = false)
	public int akismetReportableTime();

	@Meta.AD(deflt = "50", name = "check-threshold", required = false)
	public int akismetCheckThreshold();

	@Meta.AD(deflt = "30", name = "retain-spam-time", required = false)
	public int akismetRetainSpamTime();

}