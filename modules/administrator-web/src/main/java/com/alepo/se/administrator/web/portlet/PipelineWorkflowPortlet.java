package com.alepo.se.administrator.web.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.PipelineOperationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.io.FileUtils;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.pojo.PipelineOperationVO;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.service.PipelineWorkflowUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.upload.UploadServletRequest;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;


/**
 * The PipelineWorkflowPortlet class extends the GenericPortlet and provides a specialized
 * portlet for managing a pipeline workflow.
 *
 * This class is responsible for processing user requests related to the pipeline
 * operations, such as initializing, executing specific actions, and deleting operations.
 * It acts as a controller in the MVC pattern, orchestrating the workflow and interacting
 * with the underlying business logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineWorkflowPortlet extends GenericPortlet
{

    private static final String OPERATIONDOT = "operation.";


    /**
     * The method processSpecific is designed to handle specific actions within the
     * pipeline workflow. It takes an ActionRequest containing the details of the action
     * to be performed, a PortletURL for redirection purposes, and a generic entity class
     * parameter for flexibility in handling different types of pipeline entities. This
     * method can throw an Exception if it encounters issues in processing the specific
     * action.
     *
     * @param req The ActionRequest with the action details.
     * @param url The PortletURL for post-action redirection.
     * @param entity The Class object representing the type of entity being processed.
     * @return An instance of ActionResponseClass with the result of processing the
     *         specific action.
     * @throws Exception if any issues arise during the action
     *             processing. @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String CMD = ParamUtil.getString(req, StringPoolExt.CMD, StringPool.BLANK);
        if ("saveOperation".equalsIgnoreCase(CMD))
        {
            PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineOperations.class);
            PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineProcessors.class);
            return processSaveOperation(req, entity);
        }
        else if ("loadOperation".equalsIgnoreCase(CMD))
        {
            return processLoadOperation(req);
        }
        else if ("testOperation".equalsIgnoreCase(CMD))
        {
            return processTestOperation(req);
        }
        else if ("reinitalizePipeline".equalsIgnoreCase(CMD))
        {
            return processReInitialize();
        }
        else if ("deletePipelineOperation".equalsIgnoreCase(CMD))
        {
            return deletePipelineOperation(req, url, entity);
        }
        return super.processSpecific(req, url, entity);
    }


    /**
     * The method deletePipelineOperation handles the deletion of a pipeline operation. It
     * uses the provided ActionRequest to identify which operation to delete and performs
     * the necessary cleanup and state management. The PortletURL is used for redirecting
     * after the operation, and the entity class is used for type-checking the operation.
     * This method may throw an Exception if the deletion process encounters any issues.
     *
     * @param req The ActionRequest containing the necessary information to identify the
     *            operation.
     * @param url The PortletURL to which the user will be redirected after the operation.
     * @param entity The class of the entity associated with the pipeline operation.
     * @return An instance of ActionResponseClass representing the outcome of the deletion
     *         process.
     * @throws Exception if there is an error during the operation deletion
     *             process. @AIGeneratedComment.
     */
    private ActionResponseClass deletePipelineOperation(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass response = super.processSpecific(req, url, entity);
        if (response.isSucceeded())
        {
            DelegateHandler.getInstance().deleteDelegates(ParamUtil.getString(req, "operationName"));
        }
        // sendUpdateNotification();
        return response;
    }


    /**
     * The method processReInitialize is responsible for re-initializing the state of the
     * pipeline. It is intended to be invoked when the pipeline workflow needs to be reset
     * to its initial state. This could be used in scenarios such as error recovery or
     * reprocessing after a configuration change.
     *
     * @return An instance of ActionResponseClass containing the result of the
     *         re-initialization process. @AIGeneratedComment.
     */
    private ActionResponseClass processReInitialize()
    {
        DelegateHandler.getInstance().initializePipeline();
        return new ActionResponseClass(0, "Operations reinitialized successfully");
    }


    /**
     * The method serveResource is the main entry point for serving resources in a portlet
     * environment. It processes the ResourceRequest to perform various operations like
     * import, export, conversion, and others, and writes the results to the
     * ResourceResponse. It may throw IOException or PortletException if any issues arise
     * during the resource serving process.
     *
     * @param actionRequest The request containing the details of the resource to be
     *            served.
     * @param actionResponse The response object where the results of the resource serving
     *            are written.
     * @throws IOException if an I/O error occurs during the serving process.
     * @throws PortletException if a portlet-specific exception
     *             occurs. @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        String CMD = ParamUtil.getString(actionRequest, "CMD", StringPool.BLANK);
        if (CMD.equalsIgnoreCase("exportOperations"))
        {
            processExportOperations(actionRequest, actionResponse);
        }
        else if (CMD.equalsIgnoreCase("importOperations"))
        {
            PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineOperations.class);
            PipelineWorkflowUtil.getInstance().resetCounterVal(PipelineProcessors.class);
            processImportOperations(actionRequest, actionResponse);
        }
        else if (CMD.equalsIgnoreCase("convertPipeline"))
        {
            processConvertPipeline(actionRequest, actionResponse);
        }
        else
        {
            super.serveResource(actionRequest, actionResponse);
        }
    }


    /**
     * The method processConvertPipeline is responsible for converting pipeline data as
     * per the ResourceRequest and writing the converted data into the ResourceResponse.
     * This method is typically used to transform pipeline data into a different format or
     * structure.
     *
     * @param actionRequest The request containing the pipeline data to convert.
     * @param actionResponse The response object where the converted data will be
     *            written. @AIGeneratedComment.
     */
    private void processConvertPipeline(ResourceRequest actionRequest, ResourceResponse actionResponse)
    {
        PrintWriter out = null;
        HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
        try
        {
            out = actionResponse.getWriter();
            StringBuilder convertedString = null;
            String operation = ParamUtil.getString(actionRequest, StringPoolExt.OPERATION, StringPool.BLANK);
            if (operation.equalsIgnoreCase("exportworkflow"))
            {
                convertedString = exportWorkFlow(actionRequest);
            }
            else
            {
                convertedString = convertPipline(actionRequest);
            }
            response.setContentType("text/plain");
            response.setHeader("Content-Disposition", "attachment; filename=\"export.txt\"");
            out.print(convertedString.toString());
        }
        catch (Exception ex)
        {
            response.setContentType("application/json");
            JSONObject obj = JSONFactoryUtil.createJSONObject();
            obj.put("statusCode", 9999);
            obj.put("statusText", ex.getMessage());
            out.print(obj);
        }
    }


    /**
     * The method convertPipline takes a ResourceRequest and converts the pipeline data
     * contained within it into a format suitable for processing or storage. It returns a
     * StringBuilder containing the converted pipeline data. If an I/O exception occurs,
     * it is propagated to the caller.
     *
     * @param actionRequest The request with the pipeline data to convert.
     * @return A StringBuilder with the converted pipeline data.
     * @throws IOException if an I/O error occurs during the conversion
     *             process. @AIGeneratedComment.
     */
    private StringBuilder convertPipline(ResourceRequest actionRequest) throws IOException
    {
        String pipelineString = ParamUtil.getString(actionRequest, "configurationFile", StringPool.BLANK);
        StringReader reader = new StringReader(pipelineString);
        StringBuilder convertedString = new StringBuilder();
        Properties configProperty_ = new Properties();
        configProperty_.load(reader);
        Set<Object> keySet = configProperty_.keySet();
        Iterator<Object> it = keySet.iterator();
        while (it.hasNext())
        {
            String keyName = (String) it.next();
            if (!keyName.startsWith(OPERATIONDOT))
            {
                String configValue = configProperty_.getProperty(keyName);
                if (!StringUtils.isEmpty(configValue))
                {
                    convertedString.append(String.format(
                            "INSERT INTO `SYSTEMCONFIGURATIONS`(`CONFIGKEY`,`CONFIGVALUE`,`VALUETYPE`,`SUBSYSTEMINDEX`,`CONFIGGROUP`,`DISABLED`) VALUES ('%s','%s','text',1,'PipelineConfig',0);",
                            keyName, StringEscapeUtils.escapeSql(configValue)));
                    convertedString.append(StringPool.NEW_LINE);
                    convertedString.append(StringPool.NEW_LINE);
                }
            }
        }
        return convertedString;
    }


    /**
     * The method exportWorkFlow constructs a StringBuilder object that contains the
     * workflow data to be exported. This data is extracted based on the information
     * provided in the actionRequest. If an I/O error occurs during the process, it is
     * thrown to the caller.
     *
     * @param actionRequest The request containing the details for the workflow export
     *            operation.
     * @return A StringBuilder object containing the exported workflow data.
     * @throws IOException if an I/O error occurs while constructing the export
     *             data. @AIGeneratedComment.
     */
    private StringBuilder exportWorkFlow(ResourceRequest actionRequest) throws IOException
    {
        String pipelineString = ParamUtil.getString(actionRequest, "configurationFile", StringPool.BLANK);
        StringReader reader = new StringReader(pipelineString);
        StringBuilder convertedString = new StringBuilder();
        Properties configProperty_ = new Properties();
        configProperty_.load(reader);
        Set<Object> keySet = configProperty_.keySet();
        Iterator<Object> it = keySet.iterator();
        while (it.hasNext())
        {
            String operationName = (String) it.next();
            if (operationName.startsWith(OPERATIONDOT))
            {
                String commaSeperatedDelegate = configProperty_.getProperty(operationName);
                if (StringUtils.isNotEmpty(commaSeperatedDelegate))
                {
                    operationName = operationName.replaceFirst(OPERATIONDOT, StringPool.BLANK);
                    convertedString.append("[" + operationName + "]");
                    convertedString.append(StringPool.NEW_LINE);
                    String[] delegates = commaSeperatedDelegate.split(",");
                    logger.info("Delegates for Operation [" + operationName + "] - [" + commaSeperatedDelegate + "]");
                    for (int i = 0; i < delegates.length; i++)
                    {
                        String delegateRepresentation = delegates[i];
                        if (delegateRepresentation.trim().startsWith(OPERATIONDOT))
                        {
                            convertedString.append("Operation");
                            convertedString.append(StringPoolExt.IMPORTSEPARATOR);
                            convertedString.append(delegateRepresentation.replaceFirst(OPERATIONDOT, StringPool.BLANK));
                        }
                        else if (delegateRepresentation.trim().contains("[") && delegateRepresentation.trim().contains("]"))
                        {
                            int startConstParamIndex = delegateRepresentation.indexOf('[');
                            int endConstParamIndex = delegateRepresentation.indexOf(']');
                            if (startConstParamIndex > 0 && endConstParamIndex > 0)
                            {
                                String className = delegateRepresentation.substring(0, startConstParamIndex);
                                String constParam = delegateRepresentation.substring(startConstParamIndex + 1, endConstParamIndex);
                                if (startConstParamIndex >= endConstParamIndex)
                                {
                                    constParam = StringPool.BLANK;
                                }
                                convertedString.append("JavaProcessor");
                                convertedString.append(StringPoolExt.IMPORTSEPARATOR);
                                convertedString.append(className);
                                convertedString.append(StringPoolExt.IMPORTSEPARATOR);
                                convertedString.append(constParam);
                            }
                        }
                        else
                        {
                            convertedString.append("JavaProcessor");
                            convertedString.append(StringPoolExt.IMPORTSEPARATOR);
                            convertedString.append(delegateRepresentation);
                        }
                        convertedString.append(StringPool.NEW_LINE);
                    }
                    convertedString.append(StringPool.NEW_LINE);
                    convertedString.append(StringPool.NEW_LINE);
                }
            }
        }
        return convertedString;
    }


    /**
     * The method processImportOperations is responsible for importing data from a given
     * resource request. It processes the request and populates the resource response with
     * the results of the import operation.
     *
     * @param req The resource request containing the import data.
     * @param res The resource response that will be populated with the results of the
     *            import. @AIGeneratedComment.
     */
    private void processImportOperations(ResourceRequest req, ResourceResponse res)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass(99999, "Blank Import File");
        PrintWriter out = null;
        try
        {
            out = res.getWriter();
            res.setContentType("application/json");
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            UploadServletRequest uploadRequest = PortalUtil.getUploadServletRequest(request);
            File source = uploadRequest.getFile("importfile");
            List<String> dataFileContent = FileUtils.readContents(source);
            org.json.JSONObject jsonObject = new org.json.JSONObject(actionResponseClass);
            if (!dataFileContent.isEmpty())
            {
                ActionResponseClass response = PipelineWorkflowUtil.getInstance().importOperations(dataFileContent);
                jsonObject = new org.json.JSONObject(response);
            }
            out.print(jsonObject);
        }
        catch (Exception ex)
        {
            actionResponseClass.setStatusText(ex.getMessage());
            out.print(new org.json.JSONObject(actionResponseClass));
        }
    }


    /**
     * The method processExportOperations handles the export operations for resources. It
     * takes a ResourceRequest and writes the export results to the provided
     * ResourceResponse. If an I/O exception occurs during the process, it is thrown to
     * the caller.
     *
     * @param actionRequest The request containing the details for the export operation.
     * @param actionResponse The response object to which the export data will be written.
     * @throws IOException if an I/O error occurs while processing the export
     *             operation. @AIGeneratedComment.
     */
    private void processExportOperations(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException
    {
        long operationIndex = ParamUtil.getLong(actionRequest, "operationIndex", 0L);
        Map<String, PipelineOperationVO> allOperations = null;
        if (operationIndex == 0L)
        {
            allOperations = PipelineWorkflowUtil.getInstance().getAllOperations();
        }
        else
        {
            allOperations = new HashMap<String, PipelineOperationVO>();
            PipelineOperationVO operation = PipelineWorkflowUtil.getInstance().getOperation(operationIndex);
            allOperations.put(operation.getOperationName(), operation);
        }
        PrintWriter out = actionResponse.getWriter();
        HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
        response.setContentType("text/plain");
        response.setHeader("Content-Disposition", "attachment; filename=\"export.txt\"");
        StringBuilder exportString = new StringBuilder();
        for (Map.Entry<String, PipelineOperationVO> entry : allOperations.entrySet())
        {
            exportString.append("[" + entry.getKey() + "]");
            PipelineOperationVO operationVO = entry.getValue();
            if (operationVO.getOperationDescription() != null && !operationVO.getOperationDescription().trim().equals(StringPool.BLANK))
            {
                exportString.append("[" + operationVO.getOperationDescription().replaceAll("\\n", " ") + "]");
            }
            exportString.append(getExportString(operationVO.getProcessors()));
            exportString.append("\n\n\n");
        }
        out.print(exportString.toString());
    }


    /**
     * The method getExportString generates a string representation of the list of
     * pipeline processors. This string is typically used for exporting the configuration
     * or state of the processors.
     *
     * @param processors A linked list of PipelineProcessorVO objects to be converted into
     *            a string.
     * @return A string representation of the pipeline processors. @AIGeneratedComment.
     */
    private String getExportString(LinkedList<PipelineProcessorVO> processors)
    {
        StringBuilder exportString = new StringBuilder();
        for (PipelineProcessorVO processorObj : processors)
        {
            exportString.append(StringPool.NEW_LINE);
            if (processorObj.getProcessorType().equalsIgnoreCase("ErrorCondition"))
            {
                exportString.append(processorObj.getProcessorType());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorData());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.isReturnExecution());
                exportString.append(StringPool.NEW_LINE);
                exportString.append("<errorCodeProcessors>");
                exportString.append(getExportString(processorObj.getProcessors()));
                exportString.append(StringPool.NEW_LINE);
                exportString.append("</errorCodeProcessors>");
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("BeanShell"))
            {
                exportString.append(processorObj.getProcessorType());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorData());
                exportString.append(StringPool.NEW_LINE);
                exportString.append("<beanshell>");
                exportString.append(StringPool.NEW_LINE);
                exportString.append(processorObj.getBeanShell());
                exportString.append(StringPool.NEW_LINE);
                exportString.append("</beanshell>");
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("Operation"))
            {
                exportString.append(processorObj.getProcessorType());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorData());
            }
            else if (processorObj.getProcessorType().equalsIgnoreCase("LoopProcessor"))
            {
                exportString.append(processorObj.getProcessorType());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorData());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.isReturnExecution());
                exportString.append(StringPool.NEW_LINE);
                exportString.append("<loopProcessors>");
                exportString.append(getExportString(processorObj.getProcessors()));
                exportString.append(StringPool.NEW_LINE);
                exportString.append("</loopProcessors>");
            }
            else
            {
                exportString.append(processorObj.getProcessorType());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorData());
                exportString.append(StringPoolExt.IMPORTSEPARATOR);
                exportString.append(processorObj.getProcessorArguments());
            }
        }
        return exportString.toString();
    }


    /**
     * The method processTestOperation is used to test certain operations on an entity as
     * specified by the action request. This method performs validations and checks, and
     * throws an AlepoCustomException if any test fails.
     *
     * @param req The action request containing details about the test operation.
     * @return An instance of ActionResponseClass that contains the results of the test
     *         operation.
     * @throws AlepoCustomException if the test operation encounters any
     *             issues. @AIGeneratedComment.
     */
    private ActionResponseClass processTestOperation(ActionRequest req) throws AlepoCustomException
    {
        try
        {
            JSONObject processorData = JSONFactoryUtil.createJSONObject("{ objectData : " + ParamUtil.getString(req, "processorData") + "}");
            logger.info("Processor Data " + processorData);
            JSONObject keyParamData = JSONFactoryUtil.createJSONObject("{ objectData : " + ParamUtil.getString(req, "keyvalData") + "}");
            logger.info("Processor Data " + processorData);
            logger.info("KeyParamData Data " + keyParamData);
            String operationName = ParamUtil.getString(req, "operationName", StringPool.BLANK);
            return PipelineWorkflowUtil.getInstance().testDelegateOperation(operationName, processorData, keyParamData);
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("TEST_OPERATION", BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, e, e.getMessage());
        }
    }


    /**
     * The method processLoadOperation retrieves data for a specific entity based on the
     * provided action request. It constructs an ActionResponseClass object that
     * encapsulates the loaded data.
     *
     * @param req The action request containing the necessary information to perform the
     *            load operation.
     * @return An instance of ActionResponseClass with the loaded
     *         data. @AIGeneratedComment.
     */
    private ActionResponseClass processLoadOperation(ActionRequest req)
    {
        long operationIndex = ParamUtil.getLong(req, "operationIndex", 0L);
        if (operationIndex != 0)
        {
            try
            {
                PipelineOperationVO operation = PipelineWorkflowUtil.getInstance().getOperation(operationIndex);
                return new ActionResponseClass(0, "Fetched Successfully", operation);
            }
            catch (Exception ex)
            {
                return new ActionResponseClass(99999, "Failed to load operation");
            }
        }
        return new ActionResponseClass(99999, "operationIndex missing");
    }


    /**
     * The method processSaveOperation handles the save operation for a given entity. It
     * processes the action request to save the entity's state to the database or relevant
     * storage system. If the operation encounters any issues, an AlepoCustomException is
     * thrown.
     *
     * @param req The action request containing the necessary data to perform the save
     *            operation.
     * @param entity The class of the entity that is being saved.
     * @return An instance of ActionResponseClass containing the result of the save
     *         operation.
     * @throws AlepoCustomException if there are issues processing the save
     *             operation. @AIGeneratedComment.
     */
    private ActionResponseClass processSaveOperation(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        String commandOperation = ParamUtil.getString(req, "OPERATION", StringPool.BLANK);
        boolean addMode = false;
        if (StringPoolExt.ADD.equalsIgnoreCase(commandOperation))
        {
            addMode = true;
        }
        try
        {
            PipelineOperations operationEntity = (PipelineOperations) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            JSONObject processorData = JSONFactoryUtil.createJSONObject("{ objectData : " + ParamUtil.getString(req, "processorData") + "}");
            logger.info("Processor Data " + processorData);
            operationEntity = PipelineOperationsLocalServiceUtil.savePipelineOperations(operationEntity, addMode, processorData);
            // sendUpdateNotification();
            return new ActionResponseClass(0, "Operation Saved Successfully");
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("PipelineSaveOperation", AdminErrorCodes.KEY_FAILED, e, e.getMessage());
        }
    }
}
