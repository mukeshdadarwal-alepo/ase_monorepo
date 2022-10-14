package com.alepo.se.extension;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalService;
import com.liferay.portal.kernel.service.RoleLocalServiceWrapper;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class RoleServiceWrapper extends RoleLocalServiceWrapper
{

    @Reference(unbind = "-")
    private void serviceSetter(RoleLocalService roleLocalService)
    {
        setWrappedService(roleLocalService);
    }

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    public RoleServiceWrapper()
    {
        super(null);
    }


    @Override
    public Role addRole(long userId, String className, long classPK, String name, java.util.Map<java.util.Locale, String> titleMap,
            java.util.Map<java.util.Locale, String> descriptionMap, int type, String subtype, ServiceContext serviceContext) throws PortalException
    {
        Role role;
        try
        {
            role = super.addRole(userId, className, classPK, name, titleMap, descriptionMap, type, subtype, serviceContext);
            KeycloakUtil.getInstance().addKeycloakRole(name, getDescription(descriptionMap, serviceContext));
            _logger.debug("Keycloak call in add mode");
        }
        catch (PortalException e)
        {
            throw e;
        }
        return role;
    }


    private String getDescription(Map<Locale, String> descriptionMap, ServiceContext serviceContext)
    {
        String description = StringPool.BLANK;
        try
        {
            if (serviceContext != null)
            {
                description = descriptionMap.get(serviceContext.getLocale());
            }
            else
            {
                Company company = CompanyLocalServiceUtil.getCompany(CompanyThreadLocal.getCompanyId());
                description = descriptionMap.get(company.getLocale());
            }
        }
        catch (Exception e)
        {
        }
        return description;
    }


    @Override
    public Role addRole(Role role)
    {
        _logger.info(" add role 2 ");
        try
        {
            role = super.addRole(role);
            KeycloakUtil.getInstance().addKeycloakRole(role.getName(), role.getDescription());
            _logger.debug("Keycloak call in add mode");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }


    @Override
    public Role updateRole(long roleId, String name, java.util.Map<java.util.Locale, String> titleMap,
            java.util.Map<java.util.Locale, String> descriptionMap, String subtype, ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        Role role;
        try
        {
            role = super.updateRole(roleId, name, titleMap, descriptionMap, subtype, serviceContext);
            KeycloakUtil.getInstance().addKeycloakRole(role.getName(), role.getDescription());
            _logger.debug("Keycloak call in updated mode");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }


    @Override
    public Role updateRole(Role role)
    {
        try
        {
            role = super.updateRole(role);
            KeycloakUtil.getInstance().addKeycloakRole(role.getName(), role.getDescription());
            _logger.debug("Keycloak call in updated mode");
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        return role;
    }
    
    @Override
    public Role deleteRole(Role role) {
        
        try
        {
            role = super.deleteRole(role);
            KeycloakUtil.getInstance().deleteRole(role);
        }
        catch (PortalException e)
        {
        }
        return role;
        
    }
}
