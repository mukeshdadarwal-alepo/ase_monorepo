/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.model.PipelineBeanShells;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineProcessors;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineBeanShellsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineOperationsLocalServiceUtil;
import com.alepo.se.administrator.service.PipelineProcessorsLocalServiceUtil;
import com.alepo.se.administrator.service.TransactionHandlerLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.PipelineWorkflowComnands;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateFactory;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.DelegateThreadObject;
import com.alepo.se.workflow.pojo.PipelineOperationVO;
import com.alepo.se.workflow.pojo.PipelineProcessorVO;
import com.alepo.se.workflow.service.executor.PipelineOperationExecutor;
import com.alepo.se.workflow.service.util.PipelineWorkflowOperationsUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.hibernate.exception.ConstraintViolationException;


/**
 * The class PipelineWorkflowUtil contains the utility methods to perform and manage the
 * pipeline work flow operation.
 */
public class PipelineWorkflowUtil
{

    /** The logger. */
    protected Log logger = LogFactoryUtil.getLog(PipelineWorkflowUtil.class);
    /** The instance. */
    private static PipelineWorkflowUtil instance = new PipelineWorkflowUtil();


    /**
     * Resets the counter val.
     * 
     * @param cls the cls
     */
    public void resetCounterVal(Class<?> cls)
    {
        try
        {
            String query = null;
            if (cls.getSimpleName().equals("PipelineOperations"))
            {
                query = "select max(operationIndex),1 from pipelineoperations";
            }
            else if (cls.getSimpleName().equals("PipelineProcessors"))
            {
                query = "select max(processorIndex),1 from pipelineprocessors";
            }
            CounterLocalServiceUtil.reset(cls.getName());
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 1);
            long counterVal = 0L;
            for (Object item : items)
            {
                Object[] values = (Object[]) item;
                counterVal = GetterUtil.getLong(String.valueOf(values[0]));
                try
                {
                    String updateQuery = "update counter set currentId=" + counterVal + " where name = '" + cls.getName() + "'";
                    int queryExecute = CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
                    if (queryExecute == 0)
                    {
                        String insertQuery = "insert into counter (name,currentId) values('" + cls.getName() + "'," + counterVal + ")";
                        CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
                    }
                }
                catch (Exception ex)
                {
                    String insertQuery = "insert into counter (name,currentId) values('" + cls.getName() + "'," + counterVal + ")";
                    CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
                }
            }
        }
        catch (Exception e)
        {
        }
    }


    /**
     * Returns the single instance of pipeline workflow util.
     * 
     * @return single instance of PipelineWorkflowUtil
     */
    public static PipelineWorkflowUtil getInstance()
    {
        return instance;
    }


    /**
     * Returns the operation.
     * 
     * @param operationIndex the operation index
     * @return the operation
     * @throws Exception the exception
     */
    public PipelineOperationVO getOperation(long operationIndex)
    {
        try
        {
            PipelineOperations operation = PipelineOperationsLocalServiceUtil.getPipelineOperations(operationIndex);
            // get all processors
            PipelineOperationVO operationVO = new PipelineOperationVO(operation.getOperationName(), operationIndex);
            operationVO.setOperationDescription(operation.getOperationDescription());
            operationVO.setProcessors(populateProcessorVO(operationIndex, 0));
            return operationVO;
        }
        catch (PortalException e)
        {
            return null;
        }
    }


    /**
     * Returns the operation.
     * 
     * @param operationName the operation name
     * @return the operation
     * @throws Exception the exception
     */
    public PipelineOperationVO getOperation(String operationName) throws Exception
    {
        PipelineOperations operation = PipelineOperationsLocalServiceUtil.getPipelineOperation(operationName);
        /*
         * (PipelineOperations)
         * DynamicQueryHelper.getObjectByColumnFilter("operationName", operationName,
         * PipelineOperations.class);
         */
        // get all processors
        if (operation != null)
        {
            PipelineOperationVO operationVO = new PipelineOperationVO(operation.getOperationName(), operation.getOperationIndex());
            operationVO.setProcessors(populateProcessorVO(operation.getOperationIndex(), 0));
            return operationVO;
        }
        throw new Exception("[" + operationName + "] operation not present");
    }


    /**
     * Returns the delegates.
     * 
     * @param operationIndex the operation index
     * @return the delegates
     * @throws Exception the exception
     */
    public PipelineOperationExecutor getDelegates(long operationIndex) throws Exception
    {
        PipelineOperationVO operation = getOperation(operationIndex);
        PipelineOperationExecutor pipelineOperationExecutor = new PipelineOperationExecutor(operation);
        return pipelineOperationExecutor;
    }


    /**
     * Reloads the operation.
     * 
     * @param operationIndex the operation index
     * @param command the command
     * @throws SystemException the system exception
     */
    public void reloadOperation(long operationIndex, PipelineWorkflowComnands command) throws SystemException
    {
        try
        {
            PipelineOperationVO operation = getOperation(operationIndex);
            if (command == PipelineWorkflowComnands.DELETE)
            {
                logger.info("Removing Delegate Operation [" + operation.getOperationName() + "]");
                DelegateHandler.getInstance().deleteDelegates(operation.getOperationName());
            }
            else
            {
                logger.info("Reloading Delegate Operation [" + operation.getOperationName() + "]");
                DelegateHandler.getInstance().addDelegates(operation);
            }
            DelegateFactory.getInstance().cleanProcessorMap();
        }
        catch (InvocationTargetException ex)
        {
            if (command != PipelineWorkflowComnands.DELETE)
            {
                throw new SystemException(ex.getMessage());
            }
        }
        catch (ClassNotFoundException ex)
        {
            if (command != PipelineWorkflowComnands.DELETE)
            {
                throw new SystemException(ex.getMessage());
            }
        }
        catch (Throwable th)
        {
            logger.error(th.getMessage());
            logger.debug(th);
            if (command != PipelineWorkflowComnands.DELETE)
            {
                throw new SystemException(th.getMessage());
            }
        }
    }


    /**
     * Returns all the operation.
     * 
     * @return the all operations
     * @throws Exception the exception
     */
    public Map<String, PipelineOperationVO> getAllOperations()
    {
        Map<String, PipelineOperationVO> allOperationsMap = new HashMap<String, PipelineOperationVO>();
        try
        {
            List<PipelineOperations> allOperations = PipelineOperationsLocalServiceUtil.getPipelineOperationses(0,
                    PipelineOperationsLocalServiceUtil.getPipelineOperationsesCount());
            for (PipelineOperations operation : allOperations)
            {
                try
                {
                    allOperationsMap.put(operation.getOperationName(), getOperation(operation.getOperationIndex()));
                }
                catch (Exception ex)
                {
                    logger.error("Failed to read operation [" + operation.getOperationName() + "] data");
                }
            }
        }
        catch (NullPointerException e)
        {
            // TODO: handle exception
            logger.error("Pipeline initialization error " + e.getMessage() + " It will automatically retried!");
        }
        return allOperationsMap;
    }


    /**
     * Populates the processor vo.
     * 
     * @param operationIndex the operation index
     * @param parentProcessorIndex the parent processor index
     * @return the linked list
     * @throws Exception the exception
     */
    private LinkedList<PipelineProcessorVO> populateProcessorVO(long operationIndex, long parentProcessorIndex)
    {
        LinkedList<PipelineProcessorVO> processors = new LinkedList<PipelineProcessorVO>();
        try
        {
            DynamicQuery query = PipelineProcessorsLocalServiceUtil.dynamicQuery();
            query.add(RestrictionsFactoryUtil.eq("operationIndex", operationIndex));
            query.add(RestrictionsFactoryUtil.eq("parentProcessorIndex", parentProcessorIndex));
            query.addOrder(OrderFactoryUtil.asc("processorIndex"));
            List<Object> processorList = PipelineProcessorsLocalServiceUtil.dynamicQuery(query);
            for (Object tempObject : processorList)
            {
                PipelineProcessors processorObj = (PipelineProcessors) tempObject;
                if (processorObj.getProcessorType().equalsIgnoreCase("ErrorCondition"))
                {
                    PipelineProcessorVO pipelineProcessorVO = new PipelineProcessorVO();
                    pipelineProcessorVO.setProcessorType(processorObj.getProcessorType());
                    pipelineProcessorVO.setProcessorArguments(processorObj.getProcessorArguments());
                    pipelineProcessorVO.setReturnExecution(processorObj.getReturnExecution());
                    pipelineProcessorVO.setProcessorData(processorObj.getProcessorData());
                    pipelineProcessorVO.setProcessors(populateProcessorVO(operationIndex, processorObj.getProcessorIndex()));
                    processors.add(pipelineProcessorVO);
                }
                else if (processorObj.getProcessorType().equalsIgnoreCase("BeanShell"))
                {
                    // fetch beanshell script here
                    PipelineBeanShells beanShell = PipelineBeanShellsLocalServiceUtil.getPipelineBeanShells(processorObj.getProcessorIndex());
                    PipelineProcessorVO pipelineProcessorVO = new PipelineProcessorVO();
                    pipelineProcessorVO.setProcessorType(processorObj.getProcessorType());
                    pipelineProcessorVO.setProcessorArguments(processorObj.getProcessorArguments());
                    pipelineProcessorVO.setProcessorData(processorObj.getProcessorData());
                    pipelineProcessorVO.setBeanShell(beanShell.getBeanShellScript());
                    processors.add(pipelineProcessorVO);
                }
                else if (processorObj.getProcessorType().equalsIgnoreCase("LoopProcessor"))
                {
                    PipelineProcessorVO pipelineProcessorVO = new PipelineProcessorVO();
                    pipelineProcessorVO.setProcessorType(processorObj.getProcessorType());
                    pipelineProcessorVO.setProcessorArguments(processorObj.getProcessorArguments());
                    pipelineProcessorVO.setReturnExecution(processorObj.getReturnExecution());
                    pipelineProcessorVO.setProcessorData(processorObj.getProcessorData());
                    pipelineProcessorVO.setProcessors(populateProcessorVO(operationIndex, processorObj.getProcessorIndex()));
                    processors.add(pipelineProcessorVO);
                }
                else
                {
                    PipelineProcessorVO pipelineProcessorVO = new PipelineProcessorVO();
                    pipelineProcessorVO.setProcessorType(processorObj.getProcessorType());
                    pipelineProcessorVO.setProcessorArguments(processorObj.getProcessorArguments());
                    pipelineProcessorVO.setProcessorData(processorObj.getProcessorData());
                    processors.add(pipelineProcessorVO);
                }
            }
        }
        catch (PortalException e)
        {
            // TODO: handle exception
        }
        return processors;
    }


    /**
     * Tests the delegate operation.
     * 
     * @param operationName the operation name
     * @param processorData the processor data
     * @param keyParamData the key param data
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass testDelegateOperation(String operationName, JSONObject processorData, JSONObject keyParamData) throws Exception
    {
        JSONArray processorArrays = processorData.getJSONArray("objectData");
        PipelineOperationVO operationVO = new PipelineOperationVO(operationName, 0);
        operationVO.setProcessors(getOperationData(processorArrays));
        logger.info("Operation VO Data :" + operationVO);
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode(operationName);
        JSONArray keyParamArray = keyParamData.getJSONArray("objectData");
        setContextParmaeter(ctx, keyParamArray);
        DelegateResponse response = new DelegateResponse();
        PipelineOperationExecutor pipelineOperationExecutor = new PipelineOperationExecutor(operationVO);
        DelegateFactory.getInstance().cleanProcessorMap();
        long startTime = System.currentTimeMillis();
        setContextProcessDateStamp(ctx);
        try
        {
            setContextUser(ctx);
            TransactionCommitHandlerVO commitHandlerVO = new TransactionCommitHandlerVO();
            DelegateThreadObject object = DelegateHandlerThreadLocal.getThreadObect();
            object.setContext(ctx);
            commitHandlerVO.setProcessorIterator(pipelineOperationExecutor.getProcesssors().iterator());
            boolean commitException = false;
            do
            {
                try
                {
                    commitException = false;
                    TransactionHandlerLocalServiceUtil.process(commitHandlerVO);
                    response = object.getResponse();
                }
                catch (TransactionCommitExeception ex)
                {
                    commitException = true;
                    logger.info("Transaction committed");
                }
            }
            while (commitException);
        }
        catch (ErrorCodeProcessorException ae)
        {
            response.setStatus(ae);
        }
        catch (AlepoRollBackException ae)
        {
            response.setStatus(ae);
        }
        catch (Exception e)
        {
            if (e instanceof AlepoCustomException)
            {
                response.setStatus((AlepoCustomException) e);
            }
            else if (e instanceof ConstraintViolationException)
            {
                ConstraintViolationException exception = (ConstraintViolationException) e;
                SQLException sqlException = exception.getSQLException();
                response.setStatusKey(operationName, BasicErrorCodes.KEY_DATABASE_ERROR, sqlException.getLocalizedMessage());
            }
            else
            {
                response.setStatusKey(operationName, BasicErrorCodes.KEY_UNKNOWN_ERROR);
            }
        }
        finally
        {
            PerformanceLogger.logPerformance(this.getClass(), ctx.getOperationCode(), ctx.getValue("userIndex"),
                    (System.currentTimeMillis() - startTime), response.getStatusCode(), response.getStatusMessage(), response.getStatusKey());
            DelegateHandlerThreadLocal.getThreadObect().reset();
            DelegateHandlerThreadLocal.setObject(null);
        }
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage(), response.getKeyparamMap());
    }


    /**
     * Sets the context parameter.
     *
     * @param ctx the ctx
     * @param keyParamArray the key param array
     */
    private void setContextParmaeter(DelegateContext ctx, JSONArray keyParamArray)
    {
        for (int i = 0; i < keyParamArray.length(); i++)
        {
            JSONObject obj = keyParamArray.getJSONObject(i);
            String key = obj.getString("key");
            String value = GetterUtil.getString(obj.getString("value"));
            if (key != null)
            {
                if (key.equalsIgnoreCase("serviceSpeed"))
                {
                    value = value.replace("_", " ");
                }
                if (!key.equalsIgnoreCase("commandName"))
                {
                    ctx.setValue(key, value);
                }
            }
        }
    }


    /**
     * Sets the context user.
     *
     * @param ctx the new context user
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    // TODO : Duplicate method in DelegateHandler
    private void setContextUser(DelegateContext ctx) throws PortalException, SystemException
    {
        User user = null;
        if (UserObjectThreadLocal.getObject() != null)
        {
            user = UserObjectThreadLocal.getObject().getUser();
        }
        else
        {
            user = UserLocalServiceUtil.getDefaultUser(PortalUtil.getDefaultCompanyId());
        }
        ctx.setUser(user);
        ctx.setPerformedBy(user.getUserId());
        ctx.setSource(GetterUtil.getString(user.getExpandoBridge().getAttribute("source"), user.getScreenName()));
    }


    /**
     * Sets the context process date stamp.
     *
     * @param ctx the new context process date stamp
     */
    private void setContextProcessDateStamp(DelegateContext ctx)
    {
        if (!ctx.containsKey("process_dateStamp"))
        {
            ctx.setValue("process_dateStamp", AjaxHelper.formatDate(new Date()));
            logger.trace("dateStamp NOT given, setting it to: " + ctx.getValue("process_dateStamp"));
        }
        else
        {
            logger.trace("dateStamp is ALREADY SET to: " + ctx.getValue("process_dateStamp"));
        }
    }


    /**
     * Returns the operation data.
     * 
     * @param processorArrays the processor arrays
     * @return the operation data
     * @throws Exception the exception
     */
    private LinkedList<PipelineProcessorVO> getOperationData(JSONArray processorArrays) throws Exception
    {
        LinkedList<PipelineProcessorVO> processorVOList = new LinkedList<PipelineProcessorVO>();
        for (int i = 0; i < processorArrays.length(); i++)
        {
            JSONObject obj = processorArrays.getJSONObject(i);
            PipelineProcessorVO processorVO = new PipelineProcessorVO();
            String processorType = obj.getString("processor");
            processorVO.setProcessorType(processorType);
            if (processorType.equalsIgnoreCase("BeanShell"))
            {
                processorVO.setProcessorData("BeanShellProcessor");
                processorVO.setBeanShell(obj.getString("value"));
            }
            else if (processorType.equalsIgnoreCase("JavaProcessor"))
            {
                processorVO.setProcessorData(obj.getString("className"));
                processorVO.setProcessorArguments(obj.getString("classArgument"));
            }
            else if (processorType.equalsIgnoreCase("Operation"))
            {
                processorVO.setProcessorData(obj.getString("operationName"));
            }
            else if (processorType.equalsIgnoreCase("ErrorCondition"))
            {
                processorVO.setProcessorData(obj.getString("errorCode"));
                processorVO.setReturnExecution(GetterUtil.getBoolean(obj.getString("returnOnExection")));
                processorVO.setProcessors(getOperationData(obj.getJSONArray("errorProcessors")));
            }
            else if (processorType.equalsIgnoreCase("LoopProcessor"))
            {
                processorVO.setProcessorData(obj.getString("iterator"));
                processorVO.setReturnExecution(GetterUtil.getBoolean(obj.getString("breakLoopOnError")));
                processorVO.setProcessors(getOperationData(obj.getJSONArray("loopProcessors")));
            }
            processorVOList.add(processorVO);
        }
        return processorVOList;
    }


    /**
     * Imports the operation.
     * 
     * @param dataFileContent the data file content
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass importOperations(List<String> dataFileContent) throws Exception
    {
        String seperator = "@\\|@";
        if (dataFileContent != null)
        {
            Iterator<String> contentIter = dataFileContent.iterator();
            String currentOperation = null;
            String operationDescription = null;
            Map<String, JSONObject> operationsMap = new TreeMap<String, JSONObject>(String.CASE_INSENSITIVE_ORDER);
            do
            {
                String contentString = contentIter.next().trim();
                if (!StringUtils.isEmpty(contentString))
                {
                    if (contentString.startsWith("["))
                    {
                        String[] substringsBetween = StringUtils.substringsBetween(contentString, "[", "]");
                        currentOperation = substringsBetween[0];
                        if (substringsBetween.length > 1)
                        {
                            operationDescription = substringsBetween[1];
                        }
                        if (operationsMap.containsKey(currentOperation))
                        {
                            throw new Exception("Duplicate import of operation  " + currentOperation);
                        }
                        JSONObject obj = JSONFactoryUtil.createJSONObject();
                        obj.put("operationName", currentOperation);
                        obj.put("operationDescription", operationDescription);
                        obj.put("processorData", JSONFactoryUtil.createJSONArray());
                        operationsMap.put(currentOperation, obj);
                    }
                    else if (currentOperation == null)
                    {
                        throw new Exception("Invalid Start of File, [Operation] expected at the start");
                    }
                    else
                    {
                        JSONObject pipelineOperationVO = operationsMap.get(currentOperation);
                        JSONArray processors = pipelineOperationVO.getJSONArray("processorData");
                        storeProcessor(contentIter, seperator, processors, contentString);
                    }
                }
            }
            while (contentIter.hasNext());
            logger.info("Operation Map :" + operationsMap);
            Map<String, String> processAddMap = new HashMap<String, String>();
            try
            {
                PipelineWorkflowOperationsUtil.getInstance().importOperations(operationsMap, processAddMap);
                return new ActionResponseClass(0, "Operation processed successfully", new org.json.JSONObject(processAddMap));
            }
            catch (Exception ex)
            {
                logger.error("Error" + ex.getMessage() + processAddMap);
                return new ActionResponseClass(9999, ex.getMessage(), new org.json.JSONObject(processAddMap));
            }
        }
        return new ActionResponseClass(9999, "Invalid operation");
    }


    /**
     * Returns the processor.
     * 
     * @param contentIter the content iter
     * @return the processors
     * @throws Exception the exception
     */
    private JSONArray getProcessors(Iterator<String> contentIter) throws Exception
    {
        String seperator = "@\\|@";
        JSONArray processors = JSONFactoryUtil.createJSONArray();
        boolean startTag = false;
        while (contentIter.hasNext())
        {
            String contentString = contentIter.next().trim();
            if (!StringUtils.isEmpty(contentString))
            {
                if (contentString.equalsIgnoreCase("<errorCodeProcessors>") || contentString.equalsIgnoreCase("<loopProcessors>"))
                {
                    startTag = true;
                }
                else if (contentString.equalsIgnoreCase("</errorCodeProcessors>") || contentString.equalsIgnoreCase("</loopProcessors>"))
                {
                    return processors;
                }
                else
                {
                    if (!startTag)
                    {
                        throw new Exception("Invalid start Of Error Processor");
                    }
                    storeProcessor(contentIter, seperator, processors, contentString);
                }
            }
        }
        return null;
    }


    /**
     * Returns the import bean shell.
     * 
     * @param contentIter the content iter
     * @return the import bean shell
     * @throws Exception the exception
     */
    private String getImportBeanShell(Iterator<String> contentIter) throws Exception
    {
        StringBuilder beanShell = new StringBuilder();
        boolean startTag = false;
        while (contentIter.hasNext())
        {
            String contentString = contentIter.next().trim();
            if (!StringUtils.isEmpty(contentString))
            {
                if (contentString.equalsIgnoreCase("<beanshell>"))
                {
                    startTag = true;
                }
                else if (contentString.equalsIgnoreCase("</beanshell>"))
                {
                    return beanShell.toString();
                }
                else
                {
                    if (!startTag)
                    {
                        throw new Exception("Invalid start Of Beanshell script");
                    }
                    beanShell.append(contentString + " \n");
                }
            }
        }
        return null;
    }


    /**
     * Stores the processor.
     * 
     * @param contentIter the content iter
     * @param seperator the seperator
     * @param processors the processors
     * @param contentString the content string
     * @throws Exception the exception
     */
    private void storeProcessor(Iterator<String> contentIter, String seperator, JSONArray processors, String contentString) throws Exception
    {
        String[] pData = contentString.split(seperator, -1);
        String processorType = pData[0];
        if (processorType.equalsIgnoreCase("ErrorCondition"))
        {
            processors.put(getErrorConditionJObject(pData, contentIter));
        }
        else if (processorType.equalsIgnoreCase("BeanShell"))
        {
            processors.put(getBeanShellJObject(contentIter));
        }
        else if (processorType.equalsIgnoreCase("Operation"))
        {
            processors.put(getOperationJObject(pData));
        }
        else if (processorType.equalsIgnoreCase("JavaProcessor"))
        {
            processors.put(getJavaProcessorJObject(pData));
        }
        else if (processorType.equalsIgnoreCase("LoopProcessor"))
        {
            processors.put(getLoopProcessorJObject(pData, contentIter));
        }
        else
        {
            throw new Exception("Invalid Processor Type " + processorType);
        }
    }


    /**
     * Returns the loop processor J object.
     *
     * @param pData the data
     * @param contentIter the content iter
     * @return the loop processor j object
     * @throws Exception the exception
     */
    private JSONObject getLoopProcessorJObject(String[] pData, Iterator<String> contentIter) throws Exception
    {
        if (pData.length < 2)
        {
            throw new Exception("Invalid Processor data for Error Code Processor");
        }
        JSONObject pVO = JSONFactoryUtil.createJSONObject();
        pVO.put("processor", "LoopProcessor");
        pVO.put("iterator", pData[1]);
        if (pData.length > 2)
        {
            pVO.put("breakLoopOnError", String.valueOf(GetterUtil.getBoolean(pData[2], false)));
        }
        JSONArray errorProcessors = getProcessors(contentIter);
        pVO.put("loopProcessors", errorProcessors);
        return pVO;
    }


    /**
     * Returns the Java processor J object.
     *
     * @param pData the data
     * @return the java processor j object
     * @throws Exception the exception
     */
    private JSONObject getJavaProcessorJObject(String[] pData) throws Exception
    {
        if (pData.length < 2)
        {
            throw new Exception("Invalid Processor data for Java Processor");
        }
        JSONObject pVO = JSONFactoryUtil.createJSONObject();
        pVO.put("processor", "JavaProcessor");
        pVO.put("className", pData[1]);
        if (pData.length > 2)
        {
            pVO.put("classArgument", pData[2]);
        }
        return pVO;
    }


    /**
     * Returns the operation J object.
     *
     * @param pData the data
     * @return the operation j object
     * @throws Exception the exception
     */
    private JSONObject getOperationJObject(String[] pData) throws Exception
    {
        if (pData.length < 2)
        {
            throw new Exception("Invalid Processor data for Operation Processor");
        }
        JSONObject pVO = JSONFactoryUtil.createJSONObject();
        pVO.put("processor", "Operation");
        pVO.put("operationName", pData[1]);
        return pVO;
    }


    /**
     * Returns the bean shell J object.
     *
     * @param contentIter the content iter
     * @return the bean shell j object
     * @throws Exception the exception
     */
    private JSONObject getBeanShellJObject(Iterator<String> contentIter) throws Exception
    {
        JSONObject pVO = JSONFactoryUtil.createJSONObject();
        pVO.put("processor", "BeanShell");
        String beanShell = getImportBeanShell(contentIter);
        if (beanShell == null || beanShell.trim().equalsIgnoreCase(""))
        {
            throw new Exception("Invalid Beanshell Script");
        }
        pVO.put("value", beanShell);
        return pVO;
    }


    /**
     * Returns the error condition J object.
     *
     * @param pData the data
     * @param contentIter the content iter
     * @return the error condition j object
     * @throws Exception the exception
     */
    private JSONObject getErrorConditionJObject(String[] pData, Iterator<String> contentIter) throws Exception
    {
        if (pData.length < 2)
        {
            throw new Exception("Invalid Processor data for Error Code Processor");
        }
        JSONObject pVO = JSONFactoryUtil.createJSONObject();
        pVO.put("processor", "ErrorCondition");
        pVO.put("errorCode", pData[1]);
        if (pData.length > 2)
        {
            pVO.put("returnOnExection", String.valueOf(GetterUtil.getBoolean(pData[2], false)));
        }
        JSONArray errorProcessors = getProcessors(contentIter);
        pVO.put("errorProcessors", errorProcessors);
        return pVO;
    }
}
