package com.alepo.action;

import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_INVALID_OPERATION;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.alepo.action.pojo.CustomerViewPojo;
import com.alepo.delegate.handler.DelegateContext;
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.product.ase.model.OperationsHistory;
import com.alepo.product.ase.service.OperationsEventLocalServiceUtil;
import com.alepo.product.ase.service.OperationsHistoryLocalServiceUtil;
import com.alepo.product.ase.NoSuchOperationsEventException;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.util.PortalUtil;
import com.alepo.util.StringPoolExt;

import com.alepo.ase.action.ActionResponseClass;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;

import com.alepo.util.StringPoolExt;
import com.google.gson.Gson;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
// import comm.alepo.action.utils.ServiceUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.util.PortalUtil;


public class RevokeEOPAction extends GenericAction
{

    protected final Log log = LogFactoryUtil.getLog(this.getClass());
    public static final String operationProductEOPName = "SwitchProductEOP";
    public static final String operationFinalizeEOPName = "setForfinalizeSubscriberEOP";


    public RevokeEOPAction()
    {
        // TODO Auto-generated constructor stub
    }


    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        log.error("Operation name :" + actionRequest.getParameter(StringPoolExt.CMD));
        String cmd = actionRequest.getParameter(StringPoolExt.CMD);
        DelegateContext ctx = super.createContext(actionRequest);
        Long UserIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        if ("revokeSwitchProductEOP".equalsIgnoreCase(ctx.getOperationCode()))
        {
            // ServiceUtil.convertServiceParameters(ctx);
            return super.processOperation(ctx);
        }
        else if ("revokeFinalizeEOP".equalsIgnoreCase(ctx.getOperationCode()))
        {
            // ServiceUtil.convertServiceParameters(ctx);
            return super.processOperation(ctx);
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
    }


    @Override
    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        String operation = operationProductEOPName;
        if (cmd.equalsIgnoreCase("revokeplaneopform"))
        {
            operation = operationProductEOPName;
        }
        else
        {
            operation = operationFinalizeEOPName;
        }
        String portletName = config.getPortletName();
        PortletSession session = renderRequest.getPortletSession();
        String recId = (String) renderRequest.getParameter("recId");
        if (recId == null)
        {
            recId = (String) renderRequest.getAttribute("recId");
        }
        if (recId == null || StringUtils.isEmpty(recId))
        {
            recId = (String) session.getAttribute("sessionRecId", PortletSession.APPLICATION_SCOPE);
        }
        if (null == session.getAttribute("sessionRecId", PortletSession.APPLICATION_SCOPE))
        {
            session.setAttribute("sessionRecId", recId, PortletSession.APPLICATION_SCOPE);
        }
        Long UserIndex = GetterUtil.getLong(recId);
        if ("revokeplaneopform".equalsIgnoreCase(cmd) || "revokeFinalisation".equalsIgnoreCase(cmd))
        {
            try
            {
                OperationsEvent operationEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operation);
                log.error("Fetching for operation:"+operation);
                if (operationEvent == null)
                {
                	renderRequest.setAttribute("operationDate", "");
                    throw new AlepoCustomException(KEY_INVALID_OPERATION);
                }
                else
                {
                	
	                String switchEOPIndex = String.valueOf(operationEvent.getOperationsEventIndex());
	                OperationsHistory operationhistory = OperationsHistoryLocalServiceUtil.getByUserAndEventIndex(UserIndex,Long.parseLong(switchEOPIndex));
	                renderRequest.setAttribute("operationDate", operationhistory.getEventDate());
                }
            }
            catch (NoSuchOperationsEventException e)
            {
                e.printStackTrace();
            }
            catch (AlepoCustomException | SystemException e)
            {
                e.printStackTrace();
            }
            return mapping.findForward("ase." + portletName + StringPool.PERIOD + cmd);
        }
        else
        {
            return super.renderSpecific(mapping, form, config, renderRequest, renderResponse);
        }
    }
}