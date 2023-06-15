package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.processor.list.WebServiceTableAjaxProcessor;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.Status;
import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.impl.AuditTrailPostListener;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ContentTypes;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.WebKeys;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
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

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;


/**
 * @author jitendra.jaware
 */
public class GenericPortlet extends MVCPortlet
{

    /** The logger. */
    protected final Log logger = LogFactoryUtil.getLog(this.getClass());
    String[] pKeys;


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
            AuditTrailPostListener.genericActionAudit(cmd, parameterMap, actionResponseClass);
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


    @SuppressWarnings("deprecation")
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        logger.debug("Opration name :" + actionRequest.getParameter(StringPoolExt.CMD));
        String operationIdentifer = ParamUtil.getString(actionRequest, "operationIdentifer", StringPool.BLANK);
        if ("processMultiple".equalsIgnoreCase(operationIdentifer))
        {
            return processMultiple(actionRequest, url, entity);
        }
        else
        {
            DelegateContext ctx = createContext(actionRequest);
            return processOperation(ctx);
        }
    }


    public ActionResponseClass processMultiple(ActionRequest actionRequest, PortletURL url, Class<?> entity)
    {
        String multipleParamName = ParamUtil.getString(actionRequest, "processParamName");
        pKeys = UIHelper.getStringValues(actionRequest, multipleParamName);
        ActionResponseClass actionResponseClass;
        int bulkOperationThreshold = GetterUtil.getInteger(ConfUtil.getInstance().getKeyValue("BulkOperation", "BulkOperationThreshold", ""), 50);
        if (pKeys.length < bulkOperationThreshold)
        {
            actionResponseClass = processSequentially(actionRequest, entity);
        }
        else
        {
            logger.info("calling processParallelly");
            actionResponseClass = processParallelly(actionRequest, entity);
        }
        return actionResponseClass;
    }


    // TODO: ConcurrentProcessorUtil from import-export needs to be resolved
    private ActionResponseClass processParallelly(ActionRequest actionRequest, Class<?> entity)
    {
        ActionResponseClass actionResponseClass = null;
        try
        {
            DelegateResponse delegateResponse = new DelegateResponse();
            String operation = actionRequest.getParameter(StringPoolExt.CMD);
            final String KEYENTITYDEPENDENCY = operation + "_" + AdminErrorCodes.KEY_DEPENDENT_ENTITY_CHECK;
            Class concurrentProcessorClass = Class.forName("com.alepo.product.bulkprocess.util.ConcurrentProcessorUtil");
            Constructor constructor = concurrentProcessorClass
                    .getDeclaredConstructor(new Class[]{GenericPortlet.class, ActionRequest.class, String[].class});
            Runnable concurrentProcessor = (Runnable) constructor.newInstance(new Object[]{this, actionRequest, pKeys});
            Thread concurrentProcessorThread = new Thread(concurrentProcessor);
            concurrentProcessorThread.start();
            Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, AdminErrorCodes.KEY_RECORD_DELETED_SUCCESSFULLY);
            actionResponseClass = new ActionResponseClass();
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_RECORD_DELETED_SUCCESSFULLY,
                    LanguageUtil.get(CommonUtils.getUserLocale(), KEYENTITYDEPENDENCY));
            actionResponseClass.setStatusText(delegateResponse.getStatusMessage());
            actionResponseClass.setStatusCode(status.getStatusCode());
            JSONObject json = JSONFactoryUtil.createJSONObject();
            Method method = concurrentProcessorClass.getMethod("getBatchLogIndex");
            json.put("BatchLogIndex", String.valueOf(method.invoke(concurrentProcessor)));
            actionResponseClass.setAdditionalAttributes(json);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (InstantiationException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (IllegalAccessException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (IllegalArgumentException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (InvocationTargetException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return actionResponseClass;
    }


    private ActionResponseClass processSequentially(ActionRequest actionRequest, Class<?> entity)
    {
        String multipleParamName = ParamUtil.getString(actionRequest, "processParamName");
        String operation = actionRequest.getParameter(StringPoolExt.CMD);
        int deletedRecords = 0;
        int notDeletedRecords = 0;
        Map<Long, String> errorMap = new HashMap<Long, String>();
        DelegateResponse delegateResponse = new DelegateResponse();
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        for (String pKey : pKeys)
        {
            DelegateContext ctx = createContext(actionRequest);
            ctx.getKeyparamMap().remove(multipleParamName);
            overrideDeleteContext(ctx, pKey);
            if (pKey.contains("@@"))
            {
                processCompositePrimaryKey(ctx, pKey);
            }
            actionResponseClass = processOperation(ctx);
            if (actionResponseClass.getStatusCode() == StatusCodeUtil.getInstance().getStatusCode(operation, AdminErrorCodes.KEY_SUCCESS))
            {
                deletedRecords++;
            }
            else
            {
                notDeletedRecords++;
                errorMap.put(actionResponseClass.getStatusCode(), actionResponseClass.getStatusText());
            }
        }
        final String KEYENTITYDEPENDENCY = operation + "_" + AdminErrorCodes.KEY_DEPENDENT_ENTITY_CHECK;
        if (deletedRecords == pKeys.length)
        {
            String entityName = GetterUtil.getString(entity.getSimpleName(), StringPool.BLANK);
            entityName = entityName
                    .replaceAll(String.format("%s|%s|%s", "(?<=[A-Z])(?=[A-Z][a-z])", "(?<=[^A-Z])(?=[A-Z])", "(?<=[A-Za-z])(?=[^A-Za-z])"), " ");
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_RECORD_DELETED_SUCCESSFULLY, String.valueOf(deletedRecords),
                    LanguageUtil.get(CommonUtils.getUserLocale(), entityName));
        }
        else if (pKeys.length == 1 && notDeletedRecords == 1)
        {
            // TODO:CRM - this may be required for all cases - removed the operation check
            // temporarily
            String statusMessage = StringUtils.join(errorMap.values(), ",");
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAIELD_TO_DELETE_ALL, notDeletedRecords + StringPool.BLANK, statusMessage);
        }
        else if (deletedRecords == 0 && pKeys.length > 0)
        {
            String statusMessage = LanguageUtil.get(CommonUtils.getUserLocale(), KEYENTITYDEPENDENCY);
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAIELD_TO_DELETE_ALL, notDeletedRecords + StringPool.BLANK, statusMessage);
        }
        else
        {
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_FAIELD_TO_DELETE_SOME, deletedRecords + StringPool.BLANK,
                    notDeletedRecords + StringPool.BLANK, LanguageUtil.get(CommonUtils.getUserLocale(), KEYENTITYDEPENDENCY));
        }
        logger.info(delegateResponse.printStatusInfo());
        logger.info(StringUtils.join(errorMap.values(), ","));
        actionResponseClass.setStatusText(delegateResponse.getStatusMessage());
        actionResponseClass.setStatusCode(delegateResponse.getStatusCode());
        return actionResponseClass;
    }


    private void processCompositePrimaryKey(DelegateContext ctx, String pKey)
    {
        String[] split = pKey.split("@@");
        for (String key : split)
        {
            String ctxKey = key.split("=")[0];
            String ctxValue = GetterUtil.getString(key.split("=")[1], StringPool.BLANK);
            ctx.setValue(ctxKey, ctxValue);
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
        // super.render(request, response);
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
    protected void setErrorMessageToResponse(JSONObject obj, Exception ex)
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
    protected Class<?> getEntityClass(ActionRequest actionRequest) throws ClassNotFoundException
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
    protected void setAlepoErrorMessageToResponse(JSONObject obj, AlepoCustomException ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, ex.getErrorCode());
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getErrorMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    protected void setAlepoErrorMessageToResponse(JSONObject obj, AlepoRollBackException ex)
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
        PrintWriter out = resourceResponse.getWriter();
        try
        {
            if (StringUtils.isNotBlank(resourceRequest.getParameter("downloadRequest"))
                    && StringUtils.isNotBlank(resourceRequest.getParameter("fileName")))
            {
                generateAndDownloadFile(resourceRequest, resourceResponse, null);
            }
            else
            {
                HttpServletRequest request = PortalUtil.getHttpServletRequest(resourceRequest);
                resourceResponse.setContentType(ContentTypes.APPLICATION_JSON);
                if ("REMOTE".equalsIgnoreCase(request.getParameter("MODE")))
                {
                    WebServiceTableAjaxProcessor processor = WebServiceTableAjaxProcessor.getInstance();
                    out.print(processor.processRequest(request, request.getParameter("REMOTE_COMMAND")));
                }
                else if (!ParamUtil.getString(resourceRequest, "modelClass", StringPool.BLANK).equals(""))
                {
                    out.print(new GenericAjaxProcessor(request, Class.forName(request.getParameter("modelClass"))).processRequest());
                }
                else if (DataTableAjaxProcessor.class.getName().equalsIgnoreCase(ParamUtil.getString(resourceRequest, "processorType")))
                {
                    DataTableAjaxProcessor processor = DataTableAjaxProcessor.getInstance();
                    out.print(processor.processRequest(request, request.getParameter("queryId")));
                }
                else
                {
                    SQLTableAjaxProcessor processor = SQLTableAjaxProcessor.getInstance();
                    out.print(processor.processRequest(request, request.getParameter("queryId")));
                }
            }
        }
        catch (Exception e)
        {
            throw new PortletException(e.getMessage());
        }
        finally
        {
            out.close();
        }
    }


    /**
     * Reads the action request and using request creates the delegate context object.
     * 
     * @param actionRequest the action request
     * @return the delegate context
     */
    public DelegateContext createContext(ResourceRequest actionRequest)
    {
        DelegateContext ctx = new DelegateContext();
        String commandName = actionRequest.getParameter("CMD");
        ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(actionRequest.getParameterMap()));
        ctx.setOperationCode(commandName);
        return ctx;
    }


    /**
     * Reads the action request and using request creates the delegate context object.
     * 
     * @param actionRequest the action request
     * @return the delegate context
     */
    public DelegateContext addValuesContext(DelegateContext ctx, Map<String, Object> contextToOverride)
    {
        if (contextToOverride != null && !contextToOverride.isEmpty())
        {
            contextToOverride.entrySet().stream().forEach(entry -> {
                ctx.setValue(entry.getKey(), entry.getValue());
            });
        }
        return ctx;
    }


    /**
     * 
     * @param actionResponse
     * @param fileName
     * @throws Exception
     */
    public void generateAndDownloadFile(ResourceRequest actionRequest, ResourceResponse actionResponse, Map<String, Object> overriderRequest)
            throws IOException
    {
        try
        {
            DelegateContext ctx = createContext(actionRequest);
            ctx = addValuesContext(ctx, overriderRequest);
            if (ctx.containsKey("fileName"))
            {
                String fileName = String.valueOf(ctx.getValue("fileName"));
                if (ctx.containsKey("operationString"))
                {
                    if (overriderRequest.containsKey("operationString"))
                    {
                        String operationName = String.valueOf(overriderRequest.get("operationString"));
                        logger.debug("setting operation name" + operationName);
                        ctx.setOperationCode(operationName);
                        overriderRequest.remove("operationName");
                    }
                }
                if (ctx.containsKey("generateOperation"))
                {
                    ActionResponseClass actionResponseClass = processOperation(ctx);
                    JSONObject additionalAttributes = actionResponseClass.getAdditionalAttributes();
                    fileName = additionalAttributes.getString(String.valueOf(ctx.getValue("responseAttribute")));
                    if (StringUtils.isBlank(fileName))
                    {
                        fileName = String.valueOf(ctx.getValue(String.valueOf(ctx.getValue("responseAttribute"))));
                    }
                    downloadFile(actionResponse, fileName);
                }
                else
                {
                    ctx = createFilePath(ctx);
                    fileName = String.valueOf(ctx.getValue("fileName"));
                    File file = new File(fileName);
                    if (!file.exists() && ctx.getOperationCode().equalsIgnoreCase("generateReport"))
                    {
                        String outputfileName = file.getName();
                        String outputfilePath = file.getParent() + File.separator;
                        ctx.setValue("outputfilePath", outputfilePath);
                        ctx.setValue("outputfileName", outputfileName);
                        processOperation(ctx);
                    }
                    if (!ctx.containsKey("noDownload"))
                    {
                        downloadFile(actionResponse, fileName);
                    }
                }
            }
        }
        catch (AlepoCustomException e)
        {
            logger.info(" Exception : " + e.getMessage());
        }
    }


    /**
     * 
     * @param actionResponse
     * @param fileName
     * @throws Exception
     */
    public void downloadFile(ResourceResponse actionResponse, String fileName) throws AlepoCustomException
    {
        try
        {
            logger.info(" fileName : " + fileName);
            if (StringUtils.isNotBlank(fileName))
            {
                File file = new File(fileName);
                actionResponse.setContentType(MimeTypesUtil.getContentType(file));
                actionResponse.addProperty(HttpHeaders.CACHE_CONTROL, "max-age=3600, must-revalidate");
                actionResponse.setProperty("Content-disposition", "attachment; filename=\"" + file.getName() + "\"");
                OutputStream outputStream = actionResponse.getPortletOutputStream();
                InputStream in = new FileInputStream(file);
                IOUtils.copy(in, outputStream);
                outputStream.flush();
            }
        }
        catch (IOException e)
        {
            logger.info(" IOException : " + e.getMessage());
            throw new AlepoCustomException("downloadFile", AdminErrorCodes.KEY_FAILED_TO_DOWNLOAD, e.getMessage());
        }
    }


    private DelegateContext createFilePath(DelegateContext ctx)
    {
        String fileName = String.valueOf(ctx.getValue("fileName"));
        boolean isPathAvailable = GetterUtil.getBoolean(ctx.getValue("isPathAvailable", "false").toString());
        if (isPathAvailable)
        {
            return ctx;
        }
        String path = StringPool.BLANK;
        String group = String.valueOf(ctx.getValue("group"));
        String key = String.valueOf(ctx.getValue("key"));
        String dir = String.valueOf(ctx.getValue("dir"));
        if (ctx.containsKey("key") && ctx.containsKey("group"))
        {
            path = ConfUtil.getInstance().getKeyValue(group, key, "Message.properties");
            if (ctx.containsKey("design-file"))
            {
                String designFile = path + File.separator + ctx.getValue("design-file");
                logger.info("designFile" + designFile);
                ctx.setValue("design-file", designFile);
            }
        }
        else
        {
            path = System.getProperty("catalina.base");
        }
        if (StringUtils.isNotBlank(dir))
        {
            path = path + File.separator + dir;
        }
        if (StringUtils.isNotBlank(fileName))
        {
            fileName = path + File.separator + fileName;
            ctx.setValue("fileName", fileName);
        }
        logger.info("file:" + fileName);
        return ctx;
    }


    /**
     * Overrides the delete context.
     * 
     * @param ctx the ctx
     * @param primaryKey the primary key
     */
    public void overrideDeleteContext(DelegateContext ctx, String primaryKey)
    {
        if (ctx.containsKey("overridePrimaryKeyWith"))
        {
            ctx.setValue(String.valueOf(ctx.getValue("overridePrimaryKeyWith")), primaryKey);
            ctx.getKeyparamMap().remove("overridePrimaryKeyWith");
        }
        else
        {
            ctx.setValue("primaryKey", primaryKey);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(GenericPortlet.class);
}