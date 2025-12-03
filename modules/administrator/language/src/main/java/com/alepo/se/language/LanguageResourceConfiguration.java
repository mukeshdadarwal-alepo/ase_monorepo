package com.alepo.se.language;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

import aQute.bnd.annotation.metatype.Meta;

@ExtendedObjectClassDefinition(category = "translation", scope = ExtendedObjectClassDefinition.Scope.SYSTEM)

@Meta.OCD(factory = true, id = "com.alepo.se.language.LanguageResourceConfiguration", localization = "content/Language", name = "LanguageResourceConfiguration")
public interface LanguageResourceConfiguration {

	@Meta.AD(deflt = "true", required = false)
	public String updateResourceFile();

}