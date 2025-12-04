package com.alepo.se.extension.listener;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = DelegatePreOperationListener.class)
public class OperationRolePermissionsListener implements DelegatePreOperationListener
{

    private static Log _logger = LogFactoryUtil.getLog(OperationRolePermissionsListener.class);


    @Activate
    protected void activate(BundleContext bundleContext)
    {
        _logger.debug("OperationRolePermissionsListener.activate()");
        try
        {
            _delegateHandlerService.registerPreListener(this);
        }
        catch (Exception e)
        {
            _logger.error("AdministratorBundleActivator.activate()" + e.getMessage());
        }
    }

    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Verifies the request and removes the invalid keys.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    public void verifyRequestAndRemoveInvalidKeys(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            if (ctx.getOperationEvent() != null)
            {
                String portletName = getPortletName(ctx);
                PortletMapClass mapClassObject = FetchRoles.getPortletMapClass(portletName, null, ctx.getUser(), false);
                RoleBasedAccess rolebasedAccess = new RoleBasedAccess(mapClassObject);
                removeInvalidParamFromContext(rolebasedAccess, ctx);
            }
        }
        catch (Exception ex)
        {
            _logger.error(ex);
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR, ex, ex.getMessage());
        }
    }


    /**
     * Returns the portlet name.
     * 
     * @param ctx the ctx
     * @return the portlet name
     */
    private String getPortletName(DelegateContext ctx)
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        String fieldPermissionKey = "";
        if (StringUtils.isBlank(operationsEvent.getFieldPermissionKey()))
        {
            fieldPermissionKey = ctx.getOperationCode();
        }
        else
        {
            fieldPermissionKey = operationsEvent.getFieldPermissionKey();
        }
        return "_" + fieldPermissionKey + "_";
    }


    /**
     * Removes the invalid parameter from context.
     * 
     * @param rolebasedAccess the rolebased access
     * @param ctx the ctx
     */
    private void removeInvalidParamFromContext(RoleBasedAccess rolebasedAccess, DelegateContext ctx)
    {
        Map<String, Object> keyparamMap = ctx.getKeyparamMap();
        Set<String> removedKeySet = new HashSet<String>();
        for (String contextKey : keyparamMap.keySet())
        {
            if (rolebasedAccess.isReadonly(contextKey) || !rolebasedAccess.isShowable(contextKey))
            {
                _logger.debug("Context parameter \"" + contextKey + "\" is not allowed to update for the role assigned to user :"
                        + ctx.getUser().getScreenName());
                removedKeySet.add(contextKey);
                ctx.getKeyparamMap().remove(contextKey);
            }
        }
        if (!removedKeySet.isEmpty())
        {
            ctx.setValue("removedKeySet", removedKeySet);
        }
    }


    @Override
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        verifyRequestAndRemoveInvalidKeys(ctx);
    }
}
