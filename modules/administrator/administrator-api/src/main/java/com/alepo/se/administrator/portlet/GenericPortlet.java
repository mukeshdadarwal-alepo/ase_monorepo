package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor;
import com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.Status;
import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.administrator.utils.TimezoneHelper;
import com.alepo.se.utils.constants.AdminConstants;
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
import java.util.Arrays;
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
 * The GenericPortlet class serves as a base class for creating portlets that follow the
 * MVC pattern.
 *
 * This class provides a generic implementation of a portlet that can be extended to
 * create specific portlets with custom behavior. It encapsulates common portlet
 * operations and lifecycle management, allowing developers to focus on the specifics of
 * their individual portlet.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class GenericPortlet extends MVCPortlet
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());
    String[] pKeys;


    /**
     * Processes the given action request and updates the action response accordingly.
     * This method is responsible for handling action requests within the portlet's action
     * phase. It takes the incoming actionRequest, performs the necessary business logic,
     * and updates the actionResponse object to reflect the outcome of the action.
     *
     * @param actionRequest The ActionRequest object containing the request data.
     * @param actionResponse The ActionResponse object to be updated with the result of
     *            the action processing.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes a specific action request for a given entity and constructs an action
     * response. This method handles the action by using the provided actionRequest and
     * entity class parameters, constructs the appropriate URL for the response using the
     * given PortletURL, and returns an ActionResponseClass object encapsulating the
     * result.
     *
     * @param actionRequest The ActionRequest object containing the request data.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The Class object of the entity for which the action is being
     *            processed.
     * @return An instance of ActionResponseClass representing the result of the action
     *         processing.
     * @throws Exception If any error occurs during the processing of the action request.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes multiple action requests for a given entity class and generates a
     * callback URL. This method is used when multiple requests need to be handled and a
     * response URL is required for the client to follow upon completion.
     *
     * @param actionRequest The collection of action requests to be processed.
     * @param url The PortletURL to which the client will be redirected after processing.
     * @param entity The entity class that the action requests target.
     * @return An instance of ActionResponseClass representing the collective outcome of
     *         the processed requests.
     *
     * @AIGeneratedComment.
     */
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
    /**
     * Processes action requests in parallel for a given entity class. This method allows
     * for concurrent handling of requests to improve performance. However, it must ensure
     * that the concurrency does not lead to data inconsistency or conflicts.
     *
     * @param actionRequest The action request to be processed.
     * @param entity The entity class that the action request targets.
     * @return An instance of ActionResponseClass representing the result of the parallel
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private ActionResponseClass processParallelly(ActionRequest actionRequest, Class<?> entity)
    {
        ActionResponseClass actionResponseClass = null;
        try
        {
            DelegateResponse delegateResponse = new DelegateResponse();
            String operation = actionRequest.getParameter(StringPoolExt.CMD);
            // final String KEYENTITYDEPENDENCY = operation + "_" +
            // AdminErrorCodes.KEY_DEPENDENT_ENTITY_CHECK;
            //
            String entityName = GetterUtil.getString(entity.getSimpleName(), StringPool.BLANK);
            entityName = entityName
                    .replaceAll(String.format("%s|%s|%s", "(?<=[A-Z])(?=[A-Z][a-z])", "(?<=[^A-Z])(?=[A-Z])", "(?<=[A-Za-z])(?=[^A-Za-z])"), " ");
            //
            Class concurrentProcessorClass = Class.forName("com.alepo.se.batchjob.bulkprocess.util.ConcurrentProcessorUtil");
            Constructor constructor = concurrentProcessorClass
                    .getDeclaredConstructor(new Class[]{GenericPortlet.class, ActionRequest.class, String[].class});
            Runnable concurrentProcessor = (Runnable) constructor.newInstance(new Object[]{this, actionRequest, pKeys});
            Thread concurrentProcessorThread = new Thread(concurrentProcessor);
            concurrentProcessorThread.start();
            Status status = StatusCodeUtil.getInstance().getStatusCodeAndMessage(operation, AdminErrorCodes.KEY_DELETION_INITIATED);
            actionResponseClass = new ActionResponseClass();
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_DELETION_INITIATED, String.valueOf(pKeys.length),
                    LanguageUtil.get(CommonUtils.getUserLocale(), entityName));
            actionResponseClass.setStatusText(delegateResponse.getStatusMessage());
            actionResponseClass.setStatusCode(status.getStatusCode());
            JSONObject json = JSONFactoryUtil.createJSONObject();
            Method method = concurrentProcessorClass.getMethod("getBatchLogIndex");
            json.put("BatchLogIndex", String.valueOf(method.invoke(concurrentProcessor)));
            actionResponseClass.setAdditionalAttributes(json);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            logger.info("Error in processParallelly" + e.getCause());
        }
        catch (InstantiationException e)
        {
            logger.error("Error occurred in instantiation: " + e.getMessage());
            logger.info("Error in processParallelly" + e.getCause());
        }
        catch (IllegalAccessException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            logger.info("Error in processParallelly" + e.getCause());
        }
        catch (IllegalArgumentException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            logger.info("Error in processParallelly" + e.getCause());
        }
        catch (InvocationTargetException e)
        {
            logger.error("Error occurred: " + e.getMessage());
            logger.info("Error in processParallelly" + e.getCause());
        }
        return actionResponseClass;
    }


    /**
     * Processes action requests sequentially for a given entity class. This method
     * ensures that requests are handled one after the other, maintaining transactional
     * integrity and avoiding concurrency issues.
     *
     * @param actionRequest The action request to be processed.
     * @param entity The entity class that the action request targets.
     * @return An instance of ActionResponseClass representing the result of the
     *         sequential processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes a composite primary key for the entity associated with the delegate
     * context. This method handles the parsing and validation of composite primary keys
     * used in database operations.
     *
     * @param ctx The delegate context associated with the current operation.
     * @param pKey The composite primary key as a string to be processed.
     *
     * @AIGeneratedComment.
     */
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
     * Processes a business operation within a given delegate context. This method serves
     * as a template for executing a series of steps that constitute a business
     * transaction.
     *
     * @param ctx The delegate context that provides the necessary environment for the
     *            operation.
     * @return An instance of ActionResponseClass representing the outcome of the
     *         operation.
     *
     * @AIGeneratedComment.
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


    /**
     * The main entry point for the portlet rendering phase. This method calls
     * 'renderSpecific' to perform the actual rendering logic which can be customized in
     * subclasses. It ensures a consistent entry point for all rendering operations.
     *
     * @param request The render request object representing the client's request.
     * @param response The render response object used for sending render output to the
     *            client.
     * @throws IOException if an input or output exception occurs.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public final void render(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
        themeDisplay.setIncludePortletCssJs(true);
        renderSpecific(request, response);
    }


    /**
     * Handles the rendering of specific content for a portlet request. This method is
     * intended to be overridden by subclasses to provide custom rendering behavior.
     *
     * @param request The render request object containing the client's request
     *            information.
     * @param response The render response object used to send the HTML content to the
     *            client.
     * @throws IOException if an input or output exception occurs.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        super.render(request, response);
    }


    /**
     * Sets an error message into the JSON response object when an exception occurs. This
     * method ensures that the client-side can understand and handle errors gracefully.
     *
     * @param obj The JSONObject where the error message will be set.
     * @param ex The exception that contains the error details to be set in the response.
     *
     * @AIGeneratedComment.
     */
    protected void setErrorMessageToResponse(JSONObject obj, Exception ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, 99999);
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getMessage(), "Unknown Error. Contact Administrator for Details."));
    }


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
     * Adds additional attributes to the JSON response object from the action response
     * class. This method is used to enrich the response with extra information that may
     * be necessary for the client-side to process the response effectively.
     *
     * @param actionResponseClass The action response class containing additional
     *            attributes to be added.
     * @param obj The JSONObject to which additional attributes are to be added.
     *
     * @AIGeneratedComment.
     */
    private void setJsonResponseAdditionalAttributes(ActionResponseClass actionResponseClass, JSONObject obj)
    {
        if (actionResponseClass.getAdditionalAttributes() != null)
        {
            obj.put("additional", actionResponseClass.getAdditionalAttributes());
        }
    }


    /**
     * Sets the JSON response entity by populating the provided JSONObject with the data
     * from the given action response class.
     *
     * @param actionResponseClass The action response class containing the data to be set
     *            in the JSON object.
     * @param obj The JSONObject to be populated with response data.
     *
     * @AIGeneratedComment.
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
     * Sets an error message from an AlepoCustomException into a JSON response object.
     * This utility method is used to communicate error details from custom exceptions to
     * the client.
     *
     * @param obj The JSON object that will carry the error message.
     * @param ex The AlepoCustomException that contains the error information.
     *
     * @AIGeneratedComment.
     */
    // TODO: merge methods
    protected void setAlepoErrorMessageToResponse(JSONObject obj, AlepoCustomException ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, ex.getErrorCode());
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getErrorMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    /**
     * Sets an error message from an AlepoRollBackException into a JSON response object.
     * This method is used to capture exception details and relay them to the client in a
     * structured JSON format.
     *
     * @param obj The JSON object to which the error message will be added.
     * @param ex The AlepoRollBackException containing the error details.
     *
     * @AIGeneratedComment.
     */
    protected void setAlepoErrorMessageToResponse(JSONObject obj, AlepoRollBackException ex)
    {
        obj.put(StringPoolExt.STATUS_CODE, ex.getErrorCode());
        obj.put(StringPoolExt.STATUS_TEXT, GetterUtil.getString(ex.getErrorMessage(), "Unknown Error. Contact Administrator for Details."));
    }


    /**
     * Creates a context for an action request within a portlet. This method is designed
     * to extract relevant information from an ActionRequest and encapsulate it into a
     * DelegateContext for use in portlet actions.
     *
     * @param actionRequest The request object from which to create the context.
     * @return A new DelegateContext object representing the context of the action
     *         request.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext createContext(ActionRequest actionRequest)
    {
        DelegateContext ctx = new DelegateContext();
        String commandName = actionRequest.getParameter("CMD");
        ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(actionRequest.getParameterMap()));
        ctx.setOperationCode(commandName);
        convertDatesToSystemTimezone(ctx);
        return ctx;
    }


    /**
     * Converts date values in the delegate context from their current timezone to the
     * system timezone.
     * 
     * This method retrieves a list of date field keys from system configuration and
     * processes each corresponding date value in the context. Only non-empty date values
     * are converted and updated back into the context.
     * 
     * @param ctx the delegate context containing date values to be converted
     */
    private void convertDatesToSystemTimezone(DelegateContext ctx)
    {
        String dateKeysConfig = SystemConfigurationsLocalServiceUtil.get("dateKeys");
        if (StringUtils.isBlank(dateKeysConfig))
        {
            return;
        }
        String[] keys = dateKeysConfig.split(StringPoolExt.COMMA);
        for (String key : keys)
        {
            String dateValue = ctx.getStringValue(key);
            if (StringUtils.isNotBlank(dateValue))
            {
                String convertedDate = TimezoneHelper.convertToSystemTimezone(dateValue);
                ctx.setValue(key, convertedDate);
            }
        }
    }


    /**
     * Handles resource serving requests in a portlet environment. This method is invoked
     * to serve resources, such as files or dynamic content, that are requested by the
     * client.
     *
     * @param resourceRequest The request object containing resource request details.
     * @param resourceResponse The response object used to serve the requested resource.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws IOException, PortletException
    {
        super.serveResource(resourceRequest, resourceResponse);
        if (StringUtils.isNotBlank(resourceRequest.getParameter("downloadRequest"))
                && StringUtils.isNotBlank(resourceRequest.getParameter("fileName")))
        {
            generateAndDownloadFile(resourceRequest, resourceResponse, null);
        }
        else
        {
            PrintWriter out = resourceResponse.getWriter();
            try
            {
                HttpServletRequest request = PortalUtil.getHttpServletRequest(resourceRequest);
                resourceResponse.setContentType(ContentTypes.APPLICATION_JSON);
                if ("REMOTE".equalsIgnoreCase(request.getParameter("MODE")))
                {
                    // This needs to be removed as this is creating unnecessary dependency
                    // WebServiceTableAjaxProcessor processor =
                    // WebServiceTableAjaxProcessor.getInstance();
                    // out.print(processor.processRequest(request,
                    // request.getParameter("REMOTE_COMMAND")));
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
            catch (Exception e)
            {
                throw new PortletException(e.getMessage());
            }
            finally
            {
                out.close();
            }
        }
    }


    /**
     * Creates a new DelegateContext based on the ResourceRequest. This method extracts
     * necessary information from the actionRequest to construct a new context for further
     * processing.
     *
     * @param actionRequest The request object from which to create the context.
     * @return A newly created DelegateContext object.
     *
     * @AIGeneratedComment.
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
     * Adds or overrides values in the given context. This method allows for updating the
     * context with new values or replacing existing ones with those from the map
     * provided.
     *
     * @param ctx The original context to be updated.
     * @param contextToOverride A map containing values that will add to or override the
     *            existing context values.
     * @return The updated DelegateContext object.
     *
     * @AIGeneratedComment.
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
     * Generates a file based on the parameters provided and initiates its download. This
     * method can be used to create reports or export data, and then send it to the user.
     *
     * @param actionRequest The request object containing parameters for file generation.
     * @param actionResponse The response object to which the file will be written.
     * @param overriderRequest A map containing additional parameters that may override
     *            default behavior.
     *
     * @AIGeneratedComment.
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
     * Initiates the download of a file with the given file name. This method sets up the
     * necessary headers and streams the file content to the response object.
     *
     * @param actionResponse The response object to which the file will be written.
     * @param fileName The name of the file to be downloaded.
     * @throws AlepoCustomException If there is an error during file download.
     *
     * @AIGeneratedComment.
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


    /**
     * Creates a file path based on the context provided. This method constructs a file
     * path where files related to the context should be stored or retrieved from.
     *
     * @param ctx The context containing information needed to create the file path.
     * @return A DelegateContext object that includes the file path.
     *
     * @AIGeneratedComment.
     */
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
            path = AdminConstants.getTemplatesFolderPath();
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
     * Overrides the existing context for deletion with a new primary key. This method is
     * used when a specific context needs to be deleted and is identified by its primary
     * key.
     *
     * @param ctx The context that is to be overridden for deletion.
     * @param primaryKey The new primary key to identify the context.
     *
     * @AIGeneratedComment.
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