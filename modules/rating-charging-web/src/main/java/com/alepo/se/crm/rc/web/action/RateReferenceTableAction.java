package com.alepo.se.crm.rc.web.action;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.processor.ajax.GenericAjaxProcessor;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.rc.constants.RatingErrorKeys;
import com.alepo.se.crm.rc.model.RateReferenceTables;
import com.alepo.se.crm.rc.utils.tools.ajax.RateReferenceTableSQLAjaxProcessor;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.helper.CRUDOperationVO;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletContext;
import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The RateReferenceTableAction class extends the GenericCRUDPortlet to provide specific
 * CRUD operations for rate reference tables. It encapsulates the logic required to
 * create, read, update, and delete entries in rate reference tables, ensuring that all
 * business rules and validations are enforced.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RateReferenceTableAction extends GenericCRUDPortlet
{

    /**
     * Processes a create operation for a given entity. This method handles the
     * validation, persistence, and any additional business logic required to add a new
     * entity to the system.
     *
     * @param req The ActionRequest containing the data for the new entity.
     * @param entity The class of the entity to be created.
     * @return An instance of ActionResponseClass containing the result of the create
     *         operation.
     * @throws AlepoCustomException if there is an error during the creation process or if
     *             the entity fails validation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processCreate(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass(0, "Contet Rate imported successfully!");
        String existingReferenceTableName = "";
        String referenceTableName = "";
        try
        {
            RateReferenceTableImportHelper helperInstance = RateReferenceTableImportHelper.getInstance();
            existingReferenceTableName = GetterUtil.getString(req.getParameter("existingReferenceTableName"), "");
            referenceTableName = GetterUtil.getString(req.getParameter("referenceTableName"), "");
            if (StringUtils.isNotEmpty(existingReferenceTableName))
            {
                actionResponseClass = helperInstance.importData(req, existingReferenceTableName);
            }
            else
            {
                RateReferenceTables entityImplObj = (RateReferenceTables) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
                entityImplObj.setReferenceTableName(req.getParameter("referenceTableName"));
                entityImplObj.setDescription(req.getParameter("description"));
                processUniqueCheck(req, entity, entityImplObj);
                try
                {
                    Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                    if (ParamUtil.get(req, "generatePrimaryKey", false))
                    {
                        logger.debug("generatePrimaryKey is set to true using counterLocalService");
                        Map<String, Method> methods = AjaxHelper.getSetterMethods(entity);
                        Method pkMethod = methods.get(StringPoolExt.PRIMARYKEY);
                        pkMethod.invoke(entityImplObj, CounterLocalServiceUtil.increment(entity.getName()));
                    }
                    Method method = entityUtilClass.getMethod(StringPoolExt.ADD + entity.getSimpleName(), entity);
                    logger.debug("Adding New Entry: " + entityImplObj);
                    method.invoke(null, entityImplObj);
                    AlepoCustomException ae = new AlepoCustomException("CREATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_SUCCESS);
                    ActionResponseClass processCreateResponse = new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage(), entityImplObj);
                    if (processCreateResponse.getStatusCode() == 0)
                    {
                        logger.info("Table name added in ratereferencetables");
                        helperInstance.createContentRateTable(referenceTableName);
                        logger.info("New table named " + referenceTableName + " created in DB.");
                        if (StringUtils.isEmpty(existingReferenceTableName))
                        {
                            actionResponseClass = helperInstance.importData(req, referenceTableName);
                        }
                    }
                    else
                    {
                        actionResponseClass = processCreateResponse;
                    }
                }
                catch (AlepoCustomException exception)
                {
                    throw exception;
                }
                catch (Exception exception)
                {
                    throw new AlepoCustomException("CREATE_" + entity.getSimpleName(), AdminErrorCodes.KEY_UNKNOWN_ERROR, exception);
                }
            }
        }
        catch (SystemException | ClassNotFoundException e)
        {
            throw new AlepoCustomException("ImportContentRate", RatingErrorKeys.KEY_FAILED_TO_IMPORT_CONTENT_RATE, e);
        }
        catch (IOException e)
        {
            throw new AlepoCustomException("ImportContentRate", RatingErrorKeys.KEY_FAILED_TO_IMPORT_FILE_FOR_CONTENT_RATE, e);
        }
        return actionResponseClass;
    }


    /**
     * Processes a delete operation for a given entity. It ensures that all relevant
     * checks are performed and the entity is removed from the system if no constraints
     * are violated.
     *
     * @param req The ActionRequest containing the details of the entity to be deleted.
     * @param entity The class of the entity to be deleted.
     * @return An instance of ActionResponseClass containing the result of the delete
     *         operation.
     * @throws AlepoCustomException if an error occurs during the delete process or if
     *             deletion is not permitted.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
        ActionResponseClass actionResponseClass = null;
        int count = 0;
        try
        {
            String rateReferenceTableName = GetterUtil.getString(req.getParameter("rateReferenceTableName"));
            if (pKeys != null && pKeys.length != 0)
            {
                for (int i = 0; i < pKeys.length; i++)
                {
                    String _deleteQuery = SqlQueriesUtil.getInstance().getQuery("RATING_CHARGING.RATE_REFERENCE_TABLE.DELETE_BY_SERVICE_CATEGORY");
                    _deleteQuery = _deleteQuery.replace("${TABLE_NAME}", rateReferenceTableName);
                    _deleteQuery = _deleteQuery.replace("${SERVICE_CATEGORY_INDEX}", pKeys[i]);
                    CustomQueryLocalServiceUtil.queryExecute(_deleteQuery, null);
                    count++;
                }
            }
            actionResponseClass = new ActionResponseClass(0, count + " records deleted successfully from " + rateReferenceTableName);
        }
        catch (SystemException e)
        {
            logger.error("Error While deleting data from ratereferencetables." + e.getMessage());
            logger.trace(e);
            throw new AlepoCustomException("deleteContetRate", RatingErrorKeys.KEY_FAILED, e);
        }
        return actionResponseClass;
    }


    /**
     * Handles AJAX calls and resource requests within the portlet, allowing for dynamic
     * content updates without a full page refresh. It processes the request and generates
     * the appropriate response.
     *
     * @param actionRequest The request object containing the resource data and
     *            parameters.
     * @param actionResponse The response object used to return data back to the client.
     * @throws IOException if an input or output exception occurs.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void serveResource(ResourceRequest actionRequest, ResourceResponse actionResponse) throws IOException, PortletException
    {
        PrintWriter out;
        try
        {
            out = actionResponse.getWriter();
            HttpServletRequest request = PortalUtil.getHttpServletRequest(actionRequest);
            HttpServletResponse response = PortalUtil.getHttpServletResponse(actionResponse);
            logger.info("processor type=" + request.getParameter("processorType"));
            response.setContentType("application/json");
            PortletContext pc = actionRequest.getPortletSession().getPortletContext();
            if (request.getParameter("processorType") != null
                    && request.getParameter("processorType").equals(RateReferenceTableSQLAjaxProcessor.class.getName())
                    || request.getParameter("queryId") != null)
            {
                String path = pc.getRealPath("/WEB-INF/sql/sql_queries.properties");
                RateReferenceTableSQLAjaxProcessor processor = RateReferenceTableSQLAjaxProcessor.getInstance();
                out.print(processor.processRequest(request, request.getParameter("queryId")));
            }
            else
            {
                out.print(new GenericAjaxProcessor(request, Class.forName(request.getParameter("modelClass"))).processRequest());
            }
        }
        catch (IOException e)
        {
            throw new PortletException(RatingErrorKeys.KEY_FAILED, e);
        }
        catch (Exception e)
        {
            throw new PortletException(RatingErrorKeys.KEY_FAILED, e);
        }
    }


    /**
     * Processes a request to check for uniqueness constraints on a given entity. This
     * method is typically called during create or update operations to ensure that entity
     * attributes that are expected to be unique across the system do not have duplicate
     * values.
     *
     * @param req The ActionRequest containing the data to be checked for uniqueness.
     * @param entity The class of the entity being checked.
     * @param entityImplObj The actual entity object to be checked for uniqueness.
     * @throws AlepoCustomException if a uniqueness constraint is violated or if there is
     *             an error during processing.
     *
     * @AIGeneratedComment.
     */
    public void processUniqueCheck(ActionRequest req, Class<?> entity, Object entityImplObj) throws AlepoCustomException
    {
        try
        {
            String uniqueCheckColumns = req.getParameter("uniqueCheckColumns");
            logger.debug("uniqueCheckColumns : " + uniqueCheckColumns);
            String primaryCheckColumns = req.getParameter("primaryCheckColumns");
            CRUDOperationVO uniqueCheckRequest = new CRUDOperationVO();
            uniqueCheckRequest.setEntity(entity);
            uniqueCheckRequest.setOperationCode("UNIQUECHECK_" + entity.getSimpleName());
            uniqueCheckRequest.setUser(PortalUtil.getUser(req));
            uniqueCheckRequest.setPrimaryCheckColumns(primaryCheckColumns);
            uniqueCheckRequest.setUniqueCheckColumns(uniqueCheckColumns);
            uniqueCheckRequest.setEntityImplObject(entityImplObj);
            if (ParamUtil.getString(req, StringPoolExt.CMD).equalsIgnoreCase(StringPoolExt.EDIT))
            {
                uniqueCheckRequest.setOperationCommand(StringPoolExt.UPDATE);
            }
            else if (ParamUtil.getString(req, StringPoolExt.OPERATION.toUpperCase()).equalsIgnoreCase(StringPoolExt.EDIT))
            {
                uniqueCheckRequest.setOperationCommand(StringPoolExt.UPDATE);
            }
            uniqueCheck(uniqueCheckRequest);
        }
        catch (AlepoCustomException exception)
        {
            throw exception;
        }
        catch (Exception exception)
        {
            throw new AlepoCustomException("ProcessUniqueCheck", AdminErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, exception, exception.getMessage());
        }
    }


    /**
     * Ensures that the operation being performed does not violate any unique constraints.
     * The method throws an exception if the uniqueness check fails.
     *
     * @param operationVO The object containing the details of the CRUD operation to be
     *            checked.
     * @throws Exception if a uniqueness constraint is violated.
     *
     * @AIGeneratedComment.
     */
    public void uniqueCheck(CRUDOperationVO operationVO) throws Exception
    {
        RateReferenceTables entityImplObj = (RateReferenceTables) operationVO.getEntityImplObject();
        Class<?> entityClass = operationVO.getEntity();
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entityClass);
        Map<String, Method> methods = AjaxHelper.getGetterMethods(entityClass);
        String columnNameDisplay = "";
        String columnPKeys = operationVO.getPrimaryCheckColumns();
        logger.debug("columnPKeys : " + columnPKeys);
        String operationCommand = operationVO.getOperationCommand();
        if (StringUtils.isNotBlank(columnPKeys))
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityClass.getClassLoader());
            String[] columns = columnPKeys.split(",");
            // List<String> pKey = new ArrayList<String>();
            Object columnValue = null;
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                // pKey.add(LanguageUtil.get(operationVO.getUser().getLocale(), column));
                columnValue = methods.get(columnName).invoke(entityImplObj);
                query.add(PropertyFactoryUtil.forName("primaryKey." + columnName).eq(columnValue));
            }
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            Object list = queryMethod.invoke(null, query);
            List listObj = (List) list;
            if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
            {
                if (listObj.size() > 0)
                {
                    Object obj = listObj.get(0);
                    String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                    String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                    if (!objVal.equals(primaryKey))
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                String.valueOf(columnValue));
                    }
                }
                else if (listObj.size() > 1)
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            String.valueOf(columnValue));
                }
            }
            else
            {
                if (!listObj.isEmpty())
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            String.valueOf(columnValue));
                }
            }
        }
        // Unique Columns Check
        String uniqueCheckColumns = operationVO.getUniqueCheckColumns();
        if (StringUtils.isNotBlank(uniqueCheckColumns))
        {
            String[] columns = uniqueCheckColumns.split(",");
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityClass.getClassLoader())
                        .add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
                Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                Object list = queryMethod.invoke(null, query);
                List listObj = (List) list;
                if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
                {
                    if (listObj.size() > 0)
                    {
                        Object obj = listObj.get(0);
                        String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                        String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                        if (!objVal.equals(primaryKey))
                        {
                            throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                    GetterUtil.getString(columnValue, StringPoolExt.NULL));
                        }
                    }
                    else if (listObj.size() > 1)
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columnValue, StringPoolExt.NULL));
                    }
                }
                else
                {
                    if (!listObj.isEmpty())
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columnValue, StringPoolExt.NULL));
                    }
                }
            }
        }
        // Composite Unique Columns Check
        String compositeUniqueCheckColumns = operationVO.getCompositeUniqueCheckColumns();
        if (StringUtils.isNotBlank(compositeUniqueCheckColumns))
        {
            String[] columns = compositeUniqueCheckColumns.split(",");
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(entityClass, entityClass.getClassLoader());
            for (String column : columns)
            {
                String columnName = column.trim();
                columnNameDisplay = LanguageUtil.get(operationVO.getUser().getLocale(), columnName);
                Object columnValue = methods.get(columnName).invoke(entityImplObj);
                query.add(PropertyFactoryUtil.forName(columnName).eq(columnValue));
            }
            Method queryMethod = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
            Object list = queryMethod.invoke(null, query);
            List listObj = (List) list;
            if (StringPoolExt.UPDATE.equalsIgnoreCase(operationCommand))
            {
                if (listObj.size() > 0)
                {
                    Object obj = listObj.get(0);
                    String objVal = methods.get(StringPoolExt.PRIMARYKEY).invoke(obj).toString();
                    String primaryKey = methods.get(StringPoolExt.PRIMARYKEY).invoke(entityImplObj).toString();
                    if (!objVal.equals(primaryKey))
                    {
                        throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                                GetterUtil.getString(columns, StringPoolExt.NULL));
                    }
                }
                else if (listObj.size() > 1)
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            GetterUtil.getString(columns, StringPoolExt.NULL));
                }
            }
            else
            {
                if (!listObj.isEmpty())
                {
                    throw new AlepoCustomException(operationVO.getOperationCode(), AdminErrorCodes.KEY_ALREADY_EXISTS, columnNameDisplay,
                            GetterUtil.getString(columns, StringPoolExt.NULL));
                }
            }
        }
    }
}