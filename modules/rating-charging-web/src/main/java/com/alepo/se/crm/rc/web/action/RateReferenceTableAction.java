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


// TODO: Auto-generated Javadoc
/**
 * The class RateReferenceTableAction is used to process the action request on rate
 * reference table and display the response accordingly.
 */
public class RateReferenceTableAction extends GenericCRUDPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericCRUDPortlet#processCreate(javax.portlet.
     * ActionRequest, java.lang.Class)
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
                RateReferenceTables entityImplObj;
            	processUniqueCheck(req, entity);
            	try
                {
                    entityImplObj = (RateReferenceTables) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
                    Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                    if (entityImplObj.getDescription().split(",").length > 0 && entityImplObj.getReferenceTableName().split(",").length > 0 )
    	            {
    	                String desc = entityImplObj.getDescription().toString();
    	                String[] descList = desc.split(",");
    	                String name1 = descList[0];
    	                entityImplObj.setDescription(name1);
    	                
    	                String name = entityImplObj.getReferenceTableName().toString();
    	                String[] namesList = name.split(",");
    	                String name2 = namesList[0];
    	                entityImplObj.setReferenceTableName(name2);
    	                req.setAttribute("description", entityImplObj.getDescription());
    	                logger.info("Desc:"+entityImplObj.getDescription());
    	                req.setAttribute("referenceTableName", entityImplObj.getReferenceTableName());
    	                logger.info("referenceTableName"+entityImplObj.getReferenceTableName());
    	            }                    
                   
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
                    ActionResponseClass processCreateResponse= new ActionResponseClass(ae.getErrorCode(), ae.getErrorMessage(), entityImplObj);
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
                    	actionResponseClass=processCreateResponse;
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
        catch (SystemException e)
        {
            throw new AlepoCustomException("ImportContentRate", RatingErrorKeys.KEY_FAILED_TO_IMPORT_CONTENT_RATE, e);
        }
        catch (IOException e)
        {
            throw new AlepoCustomException("ImportContentRate", RatingErrorKeys.KEY_FAILED_TO_IMPORT_FILE_FOR_CONTENT_RATE, e);
        }
        return actionResponseClass;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericCRUDPortlet#processDelete(javax.portlet.
     * ActionRequest, java.lang.Class)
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
                    String _deleteQuery = "delete from " + rateReferenceTableName + " where servicecategoryindex = " + pKeys[i];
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericPortlet#serveResource(org.apache.struts.action.ActionMapping
     * , org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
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
        //TODO:CRM Exception check
        catch (IOException e)
        {
            //throw new AlepoCustomException("listContetRate", RatingErrorKeys.KEY_FAILED, e);
            throw new PortletException(RatingErrorKeys.KEY_FAILED, e);
        }
        catch (Exception e)
        {
            //throw new AlepoCustomException("listContetRate", RatingErrorKeys.KEY_FAILED, e);
            throw new PortletException(RatingErrorKeys.KEY_FAILED, e);
        }
    }
    
    public void processUniqueCheck(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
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
            UniqueCheck(uniqueCheckRequest);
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
     * Processes the unique check.
     *
     * @param operationVO the operation vo
     * @throws Exception the exception
     */
    public void UniqueCheck(CRUDOperationVO operationVO) throws Exception
    {
    	RateReferenceTables entityImplObj = (RateReferenceTables) operationVO.getEntityImplObject();
        String name = entityImplObj.getReferenceTableName().toString();
        String[] namesList = name.split(",");
        String name2 = namesList[0];
        entityImplObj.setReferenceTableName(name2);
        Class<?> entityUtilClass = UIHelper.returnEntityUTIL(operationVO.getEntity());
        Map<String, Method> methods = AjaxHelper.getGetterMethods(operationVO.getEntity());
        String columnNameDisplay = "";
        String columnPKeys = operationVO.getPrimaryCheckColumns();
        logger.debug("columnPKeys : " + columnPKeys);
        String operationCommand = operationVO.getOperationCommand();
        if (StringUtils.isNotBlank(columnPKeys))
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader());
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
                DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader())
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
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(operationVO.getEntity(), getClass().getClassLoader());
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