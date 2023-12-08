/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pc.web.portlet;

import com.alepo.action.GenericAction;
import com.alepo.constants.FeesTypeGLCodeConstant;
import com.alepo.product.ase.model.FeesType;
import com.alepo.product.ase.model.ServiceOptionsFees;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.service.FeesTypeLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.product.ase.service.ServicesLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.struts.model.ActionForward;
import com.liferay.portal.struts.model.ActionMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;

import jdk.vm.ci.services.Services;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceParameterAction processes the service parameter action request and
 * returns the service parameter list.
 */
public class ServiceParameterAction extends GenericAction
{

    private static final List<String> referanceTableColumns = Arrays.asList("SERVICECATEGORYINDEX", "CONTENTLABEL", "CATEGORY", "DESCRIPTION", "RATE",
            "RATE2", "RATE3");


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(ActionRequest, PortletURL,
     * Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        actionResponseClass.setStatusCode(0);
        actionResponseClass.setStatusText("Request Processed Successfully");
        String operationIdentifer = ParamUtil.getString(actionRequest, "operationIdentifer", StringPool.BLANK);
        if ("getServiceList".equalsIgnoreCase(operationIdentifer))
        {
            List<Services> serviceses = ServicesLocalServiceUtil.getServiceses(0, ServicesLocalServiceUtil.getServicesesCount());
            if (!serviceses.isEmpty())
            {
                try
                {
                    actionResponseClass.setAdditionalAttributes(UIHelper.getJSONObject(serviceses));
                }
                catch (Exception e)
                {
                    logger.error("enable to create json object" + e.getMessage());
                    logger.trace(e);
                }
            }
        }
        else if ("getServiceParamList".equalsIgnoreCase(operationIdentifer))
        {
            int serviceIndex = ParamUtil.getInteger(actionRequest, "serviceIndex", 0);
            List<ServiceParameters> servicsParamters = ServiceParametersLocalServiceUtil.getServiceParamters(serviceIndex);
            if (!servicsParamters.isEmpty())
            {
                try
                {
                    actionResponseClass.setAdditionalAttributes(UIHelper.getJSONObject(servicsParamters));
                }
                catch (Exception e)
                {
                    logger.error("enable to create json object" + e.getMessage());
                    logger.trace(e);
                }
            }
        }
        else
        {
            actionResponseClass = super.processSpecific(actionRequest, url, entity);
        }
        return actionResponseClass;
    }


    @Override
    public ActionForward renderSpecific(ActionMapping mapping, ActionForm form, PortletConfig config, RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        String cmd = renderRequest.getParameter("CMD");
        if ("selectchannellist".equals(cmd))
        {
            long serviceOptionIndex = Long.parseLong(renderRequest.getParameter("serviceOptionIndex"));
            try
            {
                List<String> feesHeaderColumns = new ArrayList<String>();
                List<String[]> feesColumns = getFeesColumns(feesHeaderColumns, serviceOptionIndex);
                String referenceTableName = getTableName(serviceOptionIndex);
                List<String> additionalColumns = getAdditionalColumns(referenceTableName);
                Map<String, String> uniqueTags = getTagsMap(referenceTableName);
                renderRequest.setAttribute("referenceTableName", referenceTableName);
                renderRequest.setAttribute("feesColumnsInfo", feesColumns);
                renderRequest.setAttribute("uniqueTags", uniqueTags);
                renderRequest.setAttribute("additionalFeesHeaderColumns", feesHeaderColumns);
                renderRequest.setAttribute("additionalColumns", additionalColumns);
            }
            catch (SystemException | PortalException e)
            {
                logger.error("unable to set pc channels params" + e.getMessage());
            }
        }
        return super.renderSpecific(mapping, form, config, renderRequest, renderResponse);
    }


    private String getTableName(long serviceOptionIndex) throws SystemException
    {
        // At-least one fee is configured for the service option
        ServiceOptionsFees feeConfigured = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex).stream()
                .filter(fee -> (null != fee.getReferenceColumn() && !fee.getReferenceColumn().isEmpty())).findFirst().orElse(null);
        
        return null != feeConfigured ? feeConfigured.getReferenceColumn().split("\\$")[0] : "";
    }


    private List<String[]> getFeesColumns(List<String> additionalfeesHeaderColumns, long serviceOptionIndex) throws SystemException, PortalException
    {
        List<String[]> feesColumns = new ArrayList<String[]>();
        ServiceOptionsFees periodFee = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex,
                FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE);
        ServiceOptionsFees setupFee = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex,
                FeesTypeGLCodeConstant.SERVICE_SETUP_FEE);
        ServiceOptionsFees depositFee = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeTypeGLCode(serviceOptionIndex,
                FeesTypeGLCodeConstant.DEPOSIT_FEE);
        List<ServiceOptionsFees> feeList = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex);
        List<ServiceOptionsFees> feesListExt = new ArrayList<ServiceOptionsFees>();
        feesListExt.addAll(feeList);
        feesColumns.add(getFeeArray(periodFee));
        feesColumns.add(getFeeArray(setupFee));
        feesColumns.add(getFeeArray(depositFee));
        feesListExt.remove(periodFee);
        feesListExt.remove(setupFee);
        feesListExt.remove(depositFee);
        for (ServiceOptionsFees fee : feesListExt)
        {
            feesColumns.add(getFeeArray(fee));
            FeesType feesTypeObj = FeesTypeLocalServiceUtil.getFeesType(fee.getFeeTypeIndex());
            additionalfeesHeaderColumns.add(feesTypeObj.getName());
        }
        return feesColumns;
    }


    private Map<String, String> getTagsMap(String referenceTableName) throws SystemException
    {
        List<String> tagsGroupList = new ArrayList<String>();
        String tagsQuery = "select CATEGORY from " + referenceTableName;
        tagsGroupList = (List) CustomQueryLocalServiceUtil.queryResultSet(tagsQuery, null, null, null);
        Map<String, String> uniqueTags = new ConcurrentHashMap<String, String>();
        tagsGroupList.parallelStream().forEach(tags -> {
            for (String tag : tags.split(","))
            {
                uniqueTags.put(tag, tag);
            }
        });
        return uniqueTags;
    }


    private String[] getFeeArray(ServiceOptionsFees Fee)
    {
        String[] feesArr = new String[2];
        if (StringUtils.isBlank(Fee.getReferenceColumn()))
        {
            feesArr[0] = "1";
            feesArr[1] = "0.0";
            return feesArr;
        }
        feesArr[0] = Fee.getReferenceColumn().split("\\$")[1];
        feesArr[1] = String.valueOf(Fee.getFeeMultiplier());
        return feesArr;
    }


    private List<String> getAdditionalColumns(String referenceTableName) throws SystemException
    {
        List<String> additionalColumns = new ArrayList<String>();
        String columnsInfoQuery = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME ='" + referenceTableName+"'";
        List<Object> columnsMetaData = (List) CustomQueryLocalServiceUtil.queryResultSet(columnsInfoQuery, null, null, null);
        for (Object column : columnsMetaData)
        {         
            if (!referanceTableColumns.contains(column.toString()))
            {
                additionalColumns.add(column.toString());
            }
        }
        return additionalColumns;
    }
}
