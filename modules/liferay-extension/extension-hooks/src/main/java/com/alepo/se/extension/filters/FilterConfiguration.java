package com.alepo.se.extension.filters;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

import aQute.bnd.annotation.metatype.Meta;


@ExtendedObjectClassDefinition(category = "security-tools", scope = ExtendedObjectClassDefinition.Scope.SYSTEM)
@Meta.OCD(
        factory = true, id = "com.alepo.se.extension.filters.FilterConfiguration", localization = "content/Language",
        name = "Security_FilterConfiguration")
/**
 * The FilterConfiguration interface defines the contract for filter settings.
 *
 * It serves as a blueprint for classes that encapsulate the configuration parameters
 * necessary to control and adjust the behavior of filtering mechanisms within an
 * application. Implementing classes will provide concrete configurations for specific
 * types of filters.
 *
 * @AIGeneratedComment.
 */
public interface FilterConfiguration
{

    @Meta.AD(
            description = "Content-Security-Policy",
            deflt = "default-src 'self';connect-src * data: blob: filesystem:;style-src 'self' data: 'unsafe-inline';img-src 'self' https://www.datatables.net data:;frame-src * data:;font-src 'self' https://fonts.gstatic.com data:;media-src * data: blob: filesystem:;script-src * 'unsafe-inline' 'unsafe-eval'; object-src 'self';frame-ancestors *",
            required = false)
    public String contentSecurityPolicy();


    @Meta.AD(description = "Allowed-Hosts : comma separated list of allowed host", deflt = "", required = false)
    public String allowedHosts();
}