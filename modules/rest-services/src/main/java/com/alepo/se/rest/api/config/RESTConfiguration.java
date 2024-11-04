package com.alepo.se.rest.api.config;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

import aQute.bnd.annotation.metatype.Meta;


@ExtendedObjectClassDefinition(category = "foundation", scope = ExtendedObjectClassDefinition.Scope.SYSTEM)
@Meta.OCD(factory = true, id = "com.alepo.se.rest.api.config.RESTConfiguration", localization = "content/Language", name = "REST_Configuration")
public interface RESTConfiguration
{

    @Meta.AD(description = "Information", deflt = "unknown", required = false)
    public String info();


    @Meta.AD(description = "Ranking", deflt = "5", required = false)
    public int infoNum();
}