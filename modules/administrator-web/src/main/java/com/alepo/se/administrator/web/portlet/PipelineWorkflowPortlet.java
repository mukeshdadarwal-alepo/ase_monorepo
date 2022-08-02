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


public class PipelineWorkflowPortlet extends GenericPortlet
{

    /** The Constant OPERATIONDOT. */
    private static final String OPERATIONDOT = "operation.";


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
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


    private ActionResponseClass deletePipelineOperation(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass response = super.processSpecific(req, url, entity);
        if (response.getStatusCode() == 0)
        {
            DelegateHandler.getInstance().deleteDelegates(ParamUtil.getString(req, "operationName"));
        }
        // sendUpdateNotification();
        return response;
    }


    /**
     * Re-initializes the process.
     * 
     * @return the action response class
     */
    private ActionResponseClass processReInitialize()
    {
        DelegateHandler.getInstance();
        // sendUpdateNotification();
        return new ActionResponseClass(0, "Operations reinitialized successfully");
    }


    /*
     * Serves the resource.
     * 
     * @see com.alepo.action.GenericAction#serveResource(org.apache.struts.action.
     * ActionMapping , org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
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
     * Processes the converted pipeline.
     * 
     * @param actionRequest the action request
     * @param actionResponse the action response
     * @throws Exception the exception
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
     * Converts the pipeline.
     *
     * @param actionRequest the action request
     * @return the string builder
     * @throws IOException Signals that an I/O exception has occurred.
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
     * Exports the work flow.
     *
     * @param actionRequest the action request
     * @return the string builder
     * @throws IOException Signals that an I/O exception has occurred.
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
     * Processes the import operation.
     * 
     * @param req the req
     * @param res the res
     * @throws Exception the exception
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
     * Processes the export operation.
     * 
     * @param actionRequest the action request
     * @param actionResponse the action response
     * @throws IOException
     * @throws Exception the exception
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
     * Returns the export string.
     * 
     * @param processors the processors
     * @return the export string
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
     * Processes the test operation.
     *
     * @param req the req
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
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
     * Processes the load operation.
     * 
     * @param req the req
     * @return the action response class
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
     * Processes the save operation.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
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
