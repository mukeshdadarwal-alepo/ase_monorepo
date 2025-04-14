package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.action.utils.AvailableServiceUtil;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;

import java.io.IOException;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;


/**
 * Provides actions related to service listing in a customer view context.
 *
 * This class extends the CustomerViewAction and is responsible for handling requests
 * related to services that a customer can view or interact with. It defines the logic for
 * displaying and managing the list of services available to customers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceListAction extends CustomerViewAction
{

    private static final long SUCCESS = 0;


    /**
     * Processes a specific action request and generates an appropriate response.
     *
     * This method is designed to handle a particular action within the portlet. It
     * processes the incoming request, performs the necessary business logic, and returns
     * an object encapsulating the result. The method may throw a generic exception if any
     * error occurs during the process.
     *
     * @param actionRequest The action request object containing the client's request
     *            information.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity involved in the action.
     * @return An instance of ActionResponseClass representing the result of the action
     *         processing.
     * @throws Exception if any error occurs during the processing of the action.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        DelegateContext ctx = super.createContext(actionRequest);
        String cmd = actionRequest.getParameter(StringPoolExt.CMD);
        if ("purchaseService".equalsIgnoreCase(cmd) || "updateSubscriberService".equalsIgnoreCase(cmd))
        {
            ServiceUtil.convertServiceParametersForUpdateOrPurchase(ctx);
            return super.processOperation(ctx);
        }
        else if ("getEsimProfileStatus".equalsIgnoreCase(cmd))
        {
            return getEsimProfileStatus(ctx);
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
    }


    /**
     * Renders a custom view for a specific part of the portlet.
     *
     * This method handles the rendering logic for a particular section of the portlet UI.
     * It is responsible for preparing the necessary data and dispatching to the correct
     * view template. Exceptions are thrown if there are issues with I/O or the portlet's
     * state.
     *
     * @param renderRequest The render request object containing the client's request
     *            information.
     * @param renderResponse The render response object used to define the response
     *            content.
     * @throws IOException if there is an I/O error in rendering the view.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) renderRequest.getAttribute(WebKeys.THEME_DISPLAY);
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        String portletName = themeDisplay.getPortletDisplay().getPortletName();
        if ("purchaseService".equalsIgnoreCase(cmd))
        {
            String subscriberId = ParamUtil.getString(renderRequest, "subscriberId");
            String serviceName = ParamUtil.getString(renderRequest, "serviceName");
            String serviceOptionName = ParamUtil.getString(renderRequest, "serviceOptionName");
            Map<String, String>[] availableServiceRowMap = AvailableServiceUtil.getAvailableServiceRowMap(subscriberId, serviceName,
                    serviceOptionName);
            renderRequest.setAttribute("availableServiceRowMap", availableServiceRowMap);
            super.renderSpecific(renderRequest, renderResponse);
        }
        else
        {
            super.renderSpecific(renderRequest, renderResponse);
        }
    }


    private ActionResponseClass getEsimProfileStatus(DelegateContext ctx)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        try
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(ctx.getStringValue("iccid"));
            String esimProfileStatus = InventoryState.getInventoryStateName(inventory.getEsimStatus()).getFormattedName();
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("esimProfileStatus", esimProfileStatus);
            actionResponseClass.setAdditionalAttributes(jsonObject);
            actionResponseClass.setStatusCode(SUCCESS);
        }
        catch (SystemException ex)
        {
            logger.error("Failed to get eSIM profile status for ICCID " + ctx.getStringValue("iccid"));
        }
        return actionResponseClass;
    }
}