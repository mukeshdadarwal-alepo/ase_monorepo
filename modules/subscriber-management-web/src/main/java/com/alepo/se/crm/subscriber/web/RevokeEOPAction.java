package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.struts.model.ActionForward;
import com.alepo.se.utils.PipelineOperationsConstants;

import java.io.IOException;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;


/**
 * Represents an action that revokes the End of Processing (EOP) status for a portlet.
 * This class extends GenericPortlet and provides custom logic to handle the revocation of
 * EOP status, typically triggered by user actions in the portlet's interface.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RevokeEOPAction extends GenericPortlet
{

    protected final Log log = LogFactoryUtil.getLog(this.getClass());
    public static final String operationProductEOPName = "SwitchProductConfigEOP";
    public static final String operationFinalizeEOPName = "setForfinalizeSubscriberEOP";
    public static final String operationRevokeCancelServiceEOP="revokeCancelServiceEOP";

    private static final String operationRevokeConfigEOP = PipelineOperationsConstants.REVOKESWITCHPRODUCTCONFIGEOP;

    /**
     * Constructor for RevokeEOPAction. Initializes a new instance of the action
     * responsible for revoking End of Processing (EOP) status.
     *
     * @AIGeneratedComment.
     */
    public RevokeEOPAction()
    {
    }


    /**
     * Processes a specific action request and creates a response. This method handles
     * custom business logic associated with an action request and typically updates the
     * state of the portlet or stores information to a database.
     *
     * @param actionRequest The action request object containing the client's request
     *            data.
     * @param url The PortletURL to which the response is to be sent.
     * @param entity The class of the entity involved in the processing.
     * @throws Exception if a general error occurs during the action processing.
     *
     * @AIGeneratedComment.
     */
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
        else if (operationRevokeConfigEOP.equalsIgnoreCase(ctx.getOperationCode()))
        {
            return super.processOperation(ctx);
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
    }


    /**
     * Renders a specific portion of the Portlet in response to a render request. This
     * method is called by the portlet container to allow the portlet to generate the
     * content corresponding to a render request. This is where the portlet's view is
     * generated.
     *
     * @param renderRequest The render request object representing the client's request.
     * @param renderResponse The render response object representing the portlet's
     *            response.
     * @throws IOException if an input or output error occurs while rendering.
     * @throws PortletException if the portlet cannot fulfill the rendering request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        String operation = "";
        if (cmd.equalsIgnoreCase("revokeplaneopform"))
        {
            operation = operationProductEOPName;
        }
        else if(cmd.equalsIgnoreCase("revokeCancelServiceEOP")){
            operation = operationRevokeCancelServiceEOP;
        }

        else
        {
            operation = operationFinalizeEOPName;
        }
        ThemeDisplay themeDisplay = (ThemeDisplay) renderRequest.getAttribute(WebKeys.THEME_DISPLAY);
        String portletName = themeDisplay.getPortletDisplay().getPortletName();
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
                log.debug("Fetching for operation:" + operation);
                if (operationEvent == null)
                {
                    renderRequest.setAttribute("operationDate", "");
                    throw new AlepoCustomException(BasicErrorCodes.KEY_INVALID_OPERATION);
                }
                else
                {
                    String operationEventIndex = String.valueOf(operationEvent.getOperationsEventIndex());
                    OperationsHistory operationhistory = OperationsHistoryLocalServiceUtil.getByUserAndEventIndex(UserIndex,
                            Long.parseLong(operationEventIndex));
                    renderRequest.setAttribute("operationDate", operationhistory.getEventDate());
                }
            }
            catch (NoSuchOperationsEventException e)
            {
                logger.error("No such operation event exist: " + e.getMessage());
            }
            catch (AlepoCustomException | SystemException e)
            {
                logger.error("Error occurred: " + e.getMessage());
            }
            // return mapping.findForward("ase." + portletName + StringPool.PERIOD + cmd);
        }
        else
        {
            super.renderSpecific(renderRequest, renderResponse);
        }
    }
}