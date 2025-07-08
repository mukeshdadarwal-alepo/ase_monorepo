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
import com.alepo.se.workflow.utils.SqlQueriesUtil;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
 * The PipelineWorkflowUtil class, a utility class to manage workflow operations in a
 * pipeline processing system.
 *
 * This class provides methods to manage and track the status of various workflow steps
 * within a pipeline. It ensures that the state of the workflow is maintained consistently
 * across different stages of the pipeline. It might offer functionalities like counters
 * management, state tracking, and singleton access to the utility instance.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PipelineWorkflowUtil
{

    protected Log logger = LogFactoryUtil.getLog(PipelineWorkflowUtil.class);
    /**
     * The singleton instance of the PipelineWorkflowUtil class. This static field holds
     * the single instance of the PipelineWorkflowUtil that is accessed by the
     * getInstance() method. The instance is created when the class is loaded into memory.
     *
     * @AIGeneratedComment.
     */
    private static PipelineWorkflowUtil instance = new PipelineWorkflowUtil();


    /**
     * Resets the internal counter for the specified class type in the workflow utility.
     * This method is typically used to reset the state of the utility when the workflow
     * begins anew or when counters need to be reinitialized to their default state.
     *
     * @param cls The class type for which the counter should be reset.
     *
     * @AIGeneratedComment.
     */
    public void resetCounterVal(Class<?> cls)
    {
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId() == 0 ? PortalUtil.getDefaultCompanyId() : CompanyThreadLocal.getCompanyId();
            String query = null;
            if (cls.getSimpleName().equals("PipelineOperations"))
            {
                query = SqlQueriesUtil.getInstance().getQuery("ADMIN.PIPELINEOPERATIONS.GET_MAX_INDEX");
            }
            else if (cls.getSimpleName().equals("PipelineProcessors"))
            {
                query = SqlQueriesUtil.getInstance().getQuery("ADMIN.PIPELINEPROCESSORS.GET_MAX_INDEX");
            }
            CounterLocalServiceUtil.reset(companyId + "_" + cls.getName());
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, 0, 1);
            long counterVal = 0L;
            for (Object item : items)
            {
                Object[] values = (Object[]) item;
                counterVal = GetterUtil.getLong(String.valueOf(values[0]));
                try
                {
                    String updateQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.COUNTER.UPDATE");
                    updateQuery = updateQuery.replace("${CURRENTID}", String.valueOf(counterVal));
                    updateQuery = updateQuery.replace("${CLASSNAME}", cls.getName());
                    int queryExecute = CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
                    if (queryExecute == 0)
                    {
                        String insertQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.COUNTER.INSERT");
                        insertQuery = insertQuery.replace("${CURRENTID}", String.valueOf(counterVal));
                        insertQuery = insertQuery.replace("${CLASSNAME}", cls.getName());
                        CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
                    }
                }
                catch (Exception ex)
                {
                    String insertQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.COUNTER.INSERT");
                    insertQuery = insertQuery.replace("${CURRENTID}", String.valueOf(counterVal));
                    insertQuery = insertQuery.replace("${CLASSNAME}", cls.getName());
                    CustomQueryLocalServiceUtil.queryExecute(insertQuery, null);
                }
            }
        }
        catch (Exception e)
        {
        }
    }


    /**
     * Provides a global point of access to the singleton instance of the
     * PipelineWorkflowUtil class. This method ensures that only one instance of the
     * PipelineWorkflowUtil is created and provides a global point of access to that
     * instance.
     *
     * @return The single, static instance of the PipelineWorkflowUtil class.
     *
     * @AIGeneratedComment.
     */
    public static PipelineWorkflowUtil getInstance()
    {
        return instance;
    }


    /**
     * Retrieves the PipelineOperationVO object for a given operation index. Similar to
     * the method that retrieves operations by name, this method allows retrieval by
     * operation index, which can be more efficient in scenarios where the index is
     * already known.
     *
     * @param operationIndex The index of the operation to retrieve.
     * @return The PipelineOperationVO object representing the operation.
     *
     * @AIGeneratedComment.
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
     * Retrieves the PipelineOperationVO object for a given operation name. This method is
     * used to obtain the operation value object which contains all the details about a
     * specific operation, including its configuration and current state.
     *
     * @param operationName The name of the operation to retrieve.
     * @return The PipelineOperationVO object representing the operation.
     * @throws Exception If the operation cannot be found or an error occurs during
     *             retrieval.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperationVO getOperation(String operationName) throws Exception
    {
        PipelineOperations operation = PipelineOperationsLocalServiceUtil.getPipelineOperation(operationName);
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
     * Retrieves the PipelineOperationExecutor responsible for executing delegates of a
     * specific operation. This method provides access to the executor that can run the
     * set of delegates associated with an operation identified by the operationIndex.
     *
     * @param operationIndex The index of the operation whose delegates are to be
     *            retrieved.
     * @return The PipelineOperationExecutor that manages the delegates for the specified
     *         operation.
     * @throws Exception If any error occurs while retrieving the executor.
     *
     * @AIGeneratedComment.
     */
    public PipelineOperationExecutor getDelegates(long operationIndex) throws Exception
    {
        PipelineOperationVO operation = getOperation(operationIndex);
        PipelineOperationExecutor pipelineOperationExecutor = new PipelineOperationExecutor(operation);
        return pipelineOperationExecutor;
    }


    /**
     * Reloads an operation in the pipeline based on the specified index and command. This
     * method is used to refresh or update an operation's configuration without restarting
     * the entire pipeline. It can handle different commands such as start, stop, or
     * restart the operation.
     *
     * @param operationIndex The index of the operation to reload.
     * @param command The command to apply to the operation (start, stop, restart, etc.).
     * @throws SystemException If there is an issue reloading the operation.
     *
     * @AIGeneratedComment.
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
     * Retrieves a map of all operations available in the pipeline. This method returns a
     * map where the key is the operation name and the value is the PipelineOperationVO
     * object representing the operation. It is used to get an overview of all the
     * operations that can be performed.
     *
     * @return A Map with operation names as keys and PipelineOperationVO objects as
     *         values.
     *
     * @AIGeneratedComment.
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
     * Populates a list of PipelineProcessorVO objects for a given operation and parent
     * processor. This method is used to create a linked list of processor value objects
     * that represent the processing pipeline for a particular operation.
     *
     * @param operationIndex The index of the operation to populate processors for.
     * @param parentProcessorIndex The index of the parent processor.
     * @return A LinkedList of PipelineProcessorVO objects representing the processors for
     *         the operation.
     *
     * @AIGeneratedComment.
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
     * Tests a delegate operation by name with the provided processor and parameter data.
     * This method is designed to facilitate the testing of delegate operations in
     * isolation, by passing in mock data and evaluating the response.
     *
     * @param operationName The name of the delegate operation to test.
     * @param processorData The mock data to be used by the processor.
     * @param keyParamData The mock key parameters to be used during the operation.
     * @return The response from the delegate operation.
     * @throws Exception If any error occurs during the operation testing.
     *
     * @AIGeneratedComment.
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
     * Populates the DelegateContext with parameters specified in the JSONArray. This
     * method iterates over the keyParamArray and sets each parameter in the context,
     * allowing for dynamic parameter passing during delegate operations.
     *
     * @param ctx The DelegateContext to update with parameters.
     * @param keyParamArray The array of parameters to set in the context.
     *
     * @AIGeneratedComment.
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
     * Sets the user information in the DelegateContext based on the current user session.
     * This method throws exceptions if there is an issue accessing the user information
     * from the portal or system.
     *
     * @param ctx The DelegateContext instance to update with the user information.
     * @throws PortalException If there is a portal-related issue accessing the user data.
     * @throws SystemException If there is a system-level issue accessing the user data.
     *
     * @AIGeneratedComment.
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
            user = UserLocalServiceUtil.getDefaultUser(CompanyThreadLocal.getCompanyId());
        }
        ctx.setUser(user);
        ctx.setPerformedBy(user.getUserId());
        ctx.setSource(GetterUtil.getString(user.getExpandoBridge().getAttribute("source"), user.getFullName()));
    }


    /**
     * Sets the processing date stamp in the provided DelegateContext object. This method
     * is used internally to mark the context with the current date and time, indicating
     * when the processing began.
     *
     * @param ctx The DelegateContext instance to update with the processing date stamp.
     *
     * @AIGeneratedComment.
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
     * Extracts operation data from a JSONArray of processor configurations. This method
     * takes a JSONArray containing JSONObjects, each representing a processor's
     * configuration, and converts it into a LinkedList of PipelineProcessorVO objects
     * that hold the operation data.
     *
     * @param processorArrays A JSONArray of processor configuration JSONObjects.
     * @return A LinkedList of PipelineProcessorVO objects containing the operation data
     *         extracted from the processor configurations.
     * @throws Exception if there is a problem converting the JSONArray to a LinkedList of
     *             PipelineProcessorVO objects.
     *
     * @AIGeneratedComment.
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
     * Imports operations from a list of data file content strings into the system. This
     * method takes a list of strings, each representing a line from a data file, and
     * processes them to import operation definitions into the system's configuration. It
     * returns an instance of ActionResponseClass indicating the success or failure of the
     * import process.
     *
     * @param dataFileContent A list of strings representing the content of a data file.
     * @return An instance of ActionResponseClass reflecting the outcome of the import
     *         operation.
     * @throws Exception if there is an issue processing the data file content or
     *             importing the operations.
     *
     * @AIGeneratedComment.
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
                logger.error("Error :" + ex.getMessage() + processAddMap);
                return new ActionResponseClass(9999, ex.getMessage(), new org.json.JSONObject(processAddMap));
            }
        }
        return new ActionResponseClass(9999, "Invalid operation");
    }


    /**
     * Retrieves an array of processors from the content iterator. This method iterates
     * through the content data and constructs a JSONArray of processors, each represented
     * as a JSONObject with their respective configurations and details.
     *
     * @param contentIter An iterator over the content data.
     * @return A JSONArray of processor JSONObjects.
     * @throws Exception if there is an error during the iteration or JSONArray
     *             construction.
     *
     * @AIGeneratedComment.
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
     * Retrieves the import statements for a BeanShell script from the content iterator.
     * This method parses through the content provided by the iterator to extract the
     * necessary import statements required by a BeanShell script and returns them as a
     * single string.
     *
     * @param contentIter An iterator over the content data.
     * @return A string containing all the import statements for the BeanShell script.
     * @throws Exception if there is an issue extracting the import statements.
     *
     * @AIGeneratedComment.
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
     * Stores processor information from the content iterator into the provided JSONArray.
     * This method reads the content using the iterator and separates entries using the
     * provided separator. It then adds the processed content to the JSONArray of
     * processors.
     *
     * @param contentIter An iterator over the content data.
     * @param separator A string used to separate the content data into individual
     *            processor information.
     * @param processors The JSONArray to which the processor information will be added.
     * @param contentString A string representation of the content to be processed.
     * @throws Exception if there is an issue processing the content or updating the
     *             JSONArray.
     *
     * @AIGeneratedComment.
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
     * Constructs a JSONObject for a loop processor using the data array and content
     * iterator. This method assembles a JSON object that details the configuration of a
     * loop processor, which is used to iterate over a set of data within a processing
     * pipeline.
     *
     * @param pData An array of strings containing loop processor data.
     * @param contentIter An iterator for additional content data.
     * @return A JSONObject representing the loop processor's configuration.
     * @throws Exception if parsing the data or constructing the JSONObject encounters
     *             issues.
     *
     * @AIGeneratedComment.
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
     * Generates a JSONObject for a Java processor based on the provided data array. This
     * method interprets the pData array to create a structured JSON object that defines a
     * Java processor, which is a component responsible for executing custom Java code in
     * the workflow.
     *
     * @param pData An array of strings containing the Java processor configuration.
     * @return A JSONObject detailing the Java processor configuration.
     * @throws Exception if there are difficulties in interpreting the pData or in
     *             creating the JSONObject.
     *
     * @AIGeneratedComment.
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
     * Creates a JSONObject for an operation using the provided data array. This method
     * takes an array of strings containing operation details and constructs a JSONObject
     * that represents the operation within a processing pipeline.
     *
     * @param pData An array of strings containing operation data.
     * @return A JSONObject representing the operation with the included details.
     * @throws Exception if there is a problem parsing the pData or constructing the
     *             JSONObject.
     *
     * @AIGeneratedComment.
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
     * Extracts a JSONObject representing a BeanShell script from the content iterator.
     * This method reads through the content provided by the iterator and constructs a
     * JSON object that represents a BeanShell script used for custom logic in the
     * processing workflow.
     *
     * @param contentIter An iterator over the content data.
     * @return A JSONObject encapsulating the BeanShell script information.
     * @throws Exception if there is an error during parsing or JSONObject creation.
     *
     * @AIGeneratedComment.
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
     * Constructs a JSON object representing an error condition based on provided data and
     * content iterator. This method parses the pData array and content iterator to create
     * a structured JSON object that encapsulates the necessary information for an error
     * condition in the processing pipeline.
     *
     * @param pData An array of strings containing error condition data.
     * @param contentIter An iterator over the content data.
     * @return A JSONObject representing the error condition with the structured data.
     * @throws Exception if there is an issue parsing the data or constructing the
     *             JSONObject.
     *
     * @AIGeneratedComment.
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
