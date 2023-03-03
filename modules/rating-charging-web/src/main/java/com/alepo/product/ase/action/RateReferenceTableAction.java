package com.alepo.product.ase.action;

import java.io.IOException;
import java.io.PrintWriter;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletContext;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import com.alepo.action.GenericCRUDAction;
import com.alepo.ase.action.ActionResponseClass;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.processor.base.RatingErrorKeys;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.util.tools.ajax.GenericAjaxProcessor;
import com.alepo.util.tools.ajax.RateReferenceTableSQLAjaxProcessor;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.util.PortalUtil;


// TODO: Auto-generated Javadoc
/**
 * The class RateReferenceTableAction is used to process the action request on rate reference table and display the response accordingly.
 */
public class RateReferenceTableAction extends GenericCRUDAction
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericCRUDAction#processCreate(javax.portlet.ActionRequest,
     * java.lang.Class)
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
                ActionResponseClass processCreateResponse = super.processCreate(req, entity);
                if (processCreateResponse.getStatusCode() == 0)
                {
                    //
                    logger.info("Table name added in ratereferencetables");
                    //
                    helperInstance.createContentRateTable(referenceTableName);
                    logger.info("New table named " + referenceTableName + " created in DB.");
                    if (null != req.getParameter("existingDataFile") && !req.getParameter("existingDataFile").equals(""))
                    {
                        actionResponseClass = helperInstance.importData(req, referenceTableName);
                    }
                }
                else
                {
                    actionResponseClass = processCreateResponse;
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
     * @see com.alepo.action.GenericCRUDAction#processDelete(javax.portlet.ActionRequest,
     * java.lang.Class)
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
     * com.alepo.action.GenericAction#serveResource(org.apache.struts.action.ActionMapping
     * , org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
     */
    @Override
    public void serveResource(ActionMapping mapping, ActionForm form, PortletConfig portletConfig, ResourceRequest actionRequest,
            ResourceResponse actionResponse) throws AlepoCustomException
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
                RateReferenceTableSQLAjaxProcessor processor = RateReferenceTableSQLAjaxProcessor.getInstance(path,
                        ParamUtil.getBoolean(actionRequest, "BLOCK_MODE", false));
                out.print(processor.processRequest(request, request.getParameter("queryId")));
            }
            else
            {
                out.print(new GenericAjaxProcessor(request, Class.forName(request.getParameter("modelClass"))).processRequest());
            }
        }
        catch (IOException e)
        {
            throw new AlepoCustomException("listContetRate", RatingErrorKeys.KEY_FAILED, e);
        }
        catch (Exception e)
        {
            throw new AlepoCustomException("listContetRate", RatingErrorKeys.KEY_FAILED, e);
        }
    }
}