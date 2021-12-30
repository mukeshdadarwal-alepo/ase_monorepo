package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.CommonUtils;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ContentTypes;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.MimeResponse.Copy;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * @author jitendra.jaware
 */
public class GenericPortlet extends MVCPortlet
{

    /** The logger. */
    protected final Log logger = LogFactoryUtil.getLog(this.getClass());
    String[] pKeys;


    @SuppressWarnings("deprecation")
    @Override
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) throws IOException, PortletException
    {
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.putAll(actionRequest.getParameterMap());
        PortalUtil.getHttpServletResponse(actionResponse).setContentType("application/json");
        PortalUtil.getHttpServletResponse(actionResponse).setHeader("Cache-Control", "no-store");
        PrintWriter pw = PortalUtil.getHttpServletResponse(actionResponse).getWriter();
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        PortletURL url = actionResponse.createRedirectURL(Copy.ALL);
        String cmd = ParamUtil.getString(actionRequest, StringPoolExt.CMD);
        logger.info("Initializing request processing for command : " + cmd);
        try
        {
            Class<?> entityClass = getEntityClass(actionRequest);
            ActionResponseClass actionResponseClass = new ActionResponseClass();
            actionResponseClass = processSpecific(actionRequest, url, entityClass);
            obj.put(StringPoolExt.STATUS_CODE, actionResponseClass.getStatusCode());
            obj.put(StringPoolExt.STATUS_TEXT, actionResponseClass.getStatusText());
            setJsonResponseEntity(actionResponseClass, obj);
            setJsonResponseAdditionalAttributes(actionResponseClass, obj);
            //SessionMessages.add(actionRequest, "ADDED_SUCCESSFULLY");
            // actionResponse.setRenderParameter("guestbookId", "0");
            // actionResponse.setRenderParameter("mvcPath",
            // actionRequest.getParameter("redirect"));
            logger.info("actionRequest.getParameterMap()" + actionRequest.getParameterMap());
            actionResponse.getRenderParameterMap().putAll(actionRequest.getParameterMap());
        }
        catch (InvocationTargetException ie)
        {
            Exception ex = (Exception) ie.getTargetException();
            if (ex.getCause() != null)
            {
                ex = (Exception) ex.getCause();
            }
            setErrorMessageToResponse(obj, ex);
        }
        catch (AlepoCustomException ex)
        {
            setAlepoErrorMessageToResponse(obj, ex);
        }
        catch (AlepoRollBackException ex)
        {
            setAlepoErrorMessageToResponse(obj, ex);
        }
        catch (Exception ex)
        {
            setErrorMessageToResponse(obj, ex);
        }
        pw.write(obj.toString());
        pw.close();
    }


    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        logger.debug("Opration name :" + actionRequest.getParameter(StringPoolExt.CMD));
        String operationIdentifer = ParamUtil.getString(actionRequest, "operationIdentifer", StringPool.BLANK);
        if ("processMultiple".equalsIgnoreCase(operationIdentifer))
        {
            return null;// processMultiple(actionRequest, url, entity);
        }
        else
        {
            DelegateContext ctx = createContext(actionRequest);
            return processOperation(ctx);
        }
    }


    /**
     * Calls and processes the operation.
     * 
     * @param ctx the ctx
     * @return the action response class
     */
    public ActionResponseClass processOperation(DelegateContext ctx)
    {
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        actionResponseClass.setStatusCode(response.getStatusCode());
        actionResponseClass.setStatusText(response.getStatusMessage());
        if (!response.getKeyparamMap().isEmpty())
        {
            try
            {
                actionResponseClass.setAdditionalAttributes(UIHelper.getJSONObject(response.getKeyparamMap()));
            }
            catch (Exception e)
            {
                logger.error("enable to create json object" + e.getMessage());
                logger.trace(e);
            }
        }
        if (ctx.containsKey(StringPoolExt.ENTITY))
        {
            actionResponseClass.setEntity(ctx.getValue(StringPoolExt.ENTITY));
        }
        return actionResponseClass;
    }


    @Override
    public final void render(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
        themeDisplay.setIncludePortletCssJs(true);
        //
        // Layout layout = ((Layout) request.getAttribute(WebKeys.LAYOUT));
        //
        long plid = themeDisplay.getPlid();
        String portletId = themeDisplay.getPortletDisplay().getId();
        String portletName = themeDisplay.getPortletDisplay().getPortletName();
        String portletInstanceId = themeDisplay.getPortletDisplay().getInstanceId();
        _log.info("portletId:" + portletId);
        _log.info("portletName :" + portletName);
        _log.info(" portletInstanceId :" + portletInstanceId);
        // set service bean
        // request.setAttribute("fooLocalService", "fooLocalService");
        String portletContextName = request.getPortletContext().getPortletContextName();
        String portletResource = ParamUtil.getString(request, "portletResource");
        _log.info("GenericPortlet render" + plid + " portletResource. :" + portletResource + " portletContextName :" + portletContextName);
        if (_log.isInfoEnabled())
        {
            _log.info("GenericPortlet render" + plid);
        }
        renderSpecific(request, response);
        super.render(request, response);
    }


    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        super.render(request, response);
    }


    /**
     * Sets the error message to response.
     * 
     * @param obj the obj
     * @param ex the ex
     */
    private void setErrorMessageToResponse(JSONObject obj, Exception ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, 99999);
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    /**
     * Returns the entity class.
     *
     * @param actionRequest the action request
     * @return the entity class
     * @throws ClassNotFoundException the class not found exception
     */
    private Class<?> getEntityClass(ActionRequest actionRequest) throws ClassNotFoundException
    {
        String entity = ParamUtil.getString(actionRequest, "ENTITY");
        if (StringUtils.isNotBlank(entity))
        {
            return Class.forName(entity);
        }
        return null;
    }


    /**
     * Sets the JSON response additional attribute.
     *
     * @param actionResponseClass the action response class
     * @param obj the obj
     */
    private void setJsonResponseAdditionalAttributes(ActionResponseClass actionResponseClass, JSONObject obj)
    {
        if (actionResponseClass.getAdditionalAttributes() != null)
        {
            obj.put("additional", actionResponseClass.getAdditionalAttributes());
        }
    }


    /**
     * Sets the JSON response entity.
     *
     * @param actionResponseClass the action response class
     * @param obj the obj
     */
    private void setJsonResponseEntity(ActionResponseClass actionResponseClass, JSONObject obj)
    {
        if (actionResponseClass.getEntity() != null)
        {
            try
            {
                obj.put(StringPoolExt.ENTITY, UIHelper.getJSONObject(actionResponseClass.getEntity()));
            }
            catch (Exception e)
            {
                logger.error("Error occurred in setting JSON response :" + e);
            }
        }
    }


    /**
     * Sets the Alepo error message to response.
     * 
     * @param obj the obj
     * @param ex the ex
     */
    // TODO: merge methods
    private void setAlepoErrorMessageToResponse(JSONObject obj, AlepoCustomException ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, ex.getErrorCode());
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getErrorMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    private void setAlepoErrorMessageToResponse(JSONObject obj, AlepoRollBackException ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, ex.getErrorCode());
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getErrorMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    /**
     * Reads the action request and using request creates the delegate context object.
     * 
     * @param actionRequest the action request
     * @return the delegate context
     */
    public DelegateContext createContext(ActionRequest actionRequest)
    {
        DelegateContext ctx = new DelegateContext();
        String commandName = actionRequest.getParameter("CMD");
        ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(actionRequest.getParameterMap()));
        ctx.setOperationCode(commandName);
        return ctx;
    }


    @Override
    public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws IOException, PortletException
    {
        super.serveResource(resourceRequest, resourceResponse);
        _log.info("serveResource...: ");
        try
        {
            OutputStream portletOutputStream = resourceResponse.getPortletOutputStream();
            // PrintWriter out = resourceResponse.getWriter();
            HttpServletRequest request = PortalUtil.getHttpServletRequest(resourceRequest);
            resourceResponse.setContentType(ContentTypes.APPLICATION_JSON);
            SQLTableAjaxProcessor processor = SQLTableAjaxProcessor.getInstance();
            org.json.JSONObject responseJSON = processor.processRequest(request, request.getParameter("queryId"));
            // responseJSON.get
            portletOutputStream.write(responseJSON.toString().getBytes(Charset.defaultCharset()));
            portletOutputStream.close();
            // out.write(processor.processRequest(request,
            // request.getParameter("queryId")).toString());
            // out.close();
        }
        catch (Exception e)
        {
            throw new PortletException(e.getMessage());
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(GenericPortlet.class);
}