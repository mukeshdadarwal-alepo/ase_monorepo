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
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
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
        String description="";
        try
        {
            RateReferenceTableImportHelper helperInstance = RateReferenceTableImportHelper.getInstance();
            existingReferenceTableName = GetterUtil.getString(req.getParameter("existingReferenceTableName"), "");
            referenceTableName = GetterUtil.getString(req.getParameter("referenceTableName"), "");
            description = GetterUtil.getString(req.getParameter("description"), "");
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
        String[] pKeys = req.getParameterValues("deleteItem");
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
}