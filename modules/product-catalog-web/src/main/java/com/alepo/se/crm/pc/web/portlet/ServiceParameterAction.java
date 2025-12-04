package com.alepo.se.crm.pc.web.portlet;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.pc.constants.FeesTypeGLCodeConstant;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.portlet.*;

import org.apache.commons.lang.StringUtils;


/**
 * The ServiceParameterAction class extends the GenericPortlet class to provide custom
 * action handling for service parameters within a portlet.
 *
 * This class is designed to interpret and process service parameters passed in portlet
 * requests, facilitating the creation of dynamic and responsive portlet applications. It
 * typically contains methods for handling specific actions, rendering responses, and
 * managing state transitions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceParameterAction extends GenericPortlet
{

    private static final List<String> referanceTableColumns = Arrays.asList("SERVICECATEGORYINDEX", "CONTENTLABEL", "CATEGORY", "DESCRIPTION",
            "RATE1", "RATE2", "RATE3");


    /**
     * Processes the specific action request and generates a response. This method is
     * responsible for handling custom business logic associated with the action phase of
     * a portlet lifecycle. It may alter the state of the entity or interact with other
     * systems based on the action request data.
     *
     * @param actionRequest The action request containing form submission or other data
     *            from the client.
     * @param url The PortletURL to which the client may be redirected after processing.
     * @param entity The class of the entity that is being processed.
     * @return An instance of ActionResponseClass representing the result of the action
     *         processing.
     * @throws Exception if any error occurs during the processing of the action request.
     *
     * @AIGeneratedComment.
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


    /**
     * Renders a specific part of the portlet view based on the given render request and
     * response. This method should handle the rendering logic for a specific scenario or
     * portlet mode.
     *
     * @param renderRequest The render request containing the client's request
     *            information.
     * @param renderResponse The render response object to assist in sending a response to
     *            the client.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException, IOException
    {
        String cmd = renderRequest.getParameter("CMD");
        if ("selectchannellist".equals(cmd))
        {
            long serviceOptionIndex = Long.parseLong(renderRequest.getParameter("serviceOptionIndex"));
            try
            {
                /**
                 * Initializes an empty list to store fee header column names.
                 *
                 * This list will be populated with the names of the columns related to
                 * fees.
                 *
                 * @AIGeneratedComment.
                 */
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
        super.renderSpecific(renderRequest, renderResponse);
    }


    /**
     * Determines the table name associated with the given service option index.
     *
     * @param serviceOptionIndex The index of the service option to determine the table
     *            name for.
     * @return The table name associated with the service option index.
     * @throws SystemException if there is an error accessing the system resources.
     *
     * @AIGeneratedComment.
     */
    private String getTableName(long serviceOptionIndex) throws SystemException
    {
        // At-least one fee is configured for the service option
        ServiceOptionsFees feeConfigured = ServiceOptionsFeesLocalServiceUtil.findByServiceOption(serviceOptionIndex).stream()
                .filter(fee -> (null != fee.getReferenceColumn() && !fee.getReferenceColumn().isEmpty())).findFirst().orElse(null);
        return null != feeConfigured ? feeConfigured.getReferenceColumn().split("\\$")[0] : "";
    }


    /**
     * Retrieves a list of fee column arrays, each containing fee-related information for
     * the specified service option index.
     *
     * @param additionalfeesHeaderColumns A list of additional fee header columns to be
     *            included.
     * @param serviceOptionIndex The index of the service option to get fee columns for.
     * @return A list of fee column arrays with fee-related information.
     * @throws SystemException if there is an error accessing the system resources.
     * @throws PortalException if there is an error specific to the portal operations.
     *
     * @AIGeneratedComment.
     */
    private List<String[]> getFeesColumns(List<String> additionalfeesHeaderColumns, long serviceOptionIndex) throws SystemException, PortalException
    {
        /**
         * Initializes an empty list to store arrays of fee column information.
         *
         * Each array in the list represents a set of fee-related data for a particular
         * fee column.
         *
         * @AIGeneratedComment.
         */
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


    /**
     * Retrieves a map of tag names to their corresponding values based on the provided
     * reference table name.
     *
     * @param referenceTableName The name of the reference table to get tags for.
     * @return A map of tag names to their corresponding values.
     * @throws SystemException if there is an error accessing the system resources.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> getTagsMap(String referenceTableName) throws SystemException
    {
        /**
         * Initializes an empty list to store groups of tags.
         *
         * This list will hold collections of tags that are logically grouped together.
         *
         * @AIGeneratedComment.
         */
        List<String> tagsGroupList = new ArrayList<String>();
        String tagsQuery = SqlQueriesUtil.getInstance().getQuery("PRODUCT_CATALOG.REFERENCE_TABLE.SELECT_CATEGORIES");
        tagsQuery = tagsQuery.replace("${TABLE_NAME}", referenceTableName);
        tagsGroupList = (List) CustomQueryLocalServiceUtil.queryResultSet(tagsQuery, null, null, null);
        /**
         * Initializes a concurrent hash map to store unique tags with their corresponding
         * values.
         *
         * This map allows for thread-safe operations when accessing and modifying tags.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> uniqueTags = new ConcurrentHashMap<String, String>();
        tagsGroupList.parallelStream().forEach(tags -> {
            for (String tag : tags.split(","))
            {
                uniqueTags.put(tag, tag);
            }
        });
        return uniqueTags;
    }


    /**
     * Converts the ServiceOptionsFees object into an array of fee-related strings.
     *
     * @param Fee The ServiceOptionsFees object to be converted.
     * @return An array of strings representing the fee information.
     *
     * @AIGeneratedComment.
     */
    private String[] getFeeArray(ServiceOptionsFees Fee)
    {
        String[] feesArr = new String[2];
        if (Fee == null || StringUtils.isBlank(Fee.getReferenceColumn()))
        {
            feesArr[0] = "1";
            feesArr[1] = "0.0";
            return feesArr;
        }
        String refColumn = Fee.getReferenceColumn();
        String[] splitRef = refColumn.split("\\$");
        if (splitRef.length < 2)
        {
            feesArr[0] = "1";
            feesArr[1] = "0.0";
            return feesArr;
        }
        feesArr[0] = splitRef[1];
        feesArr[1] = String.valueOf(Fee.getFeeMultiplier());
        return feesArr;
    }


    /**
     * Retrieves a list of additional column names based on the provided reference table
     * name.
     *
     * @param referenceTableName The name of the reference table to get additional columns
     *            for.
     * @return A list of additional column names associated with the reference table.
     * @throws SystemException if there is an error accessing the system resources.
     *
     * @AIGeneratedComment.
     */
    private List<String> getAdditionalColumns(String referenceTableName) throws SystemException
    {
        /**
         * Initializes an empty list to store additional column names.
         *
         * @AIGeneratedComment.
         */
        List<String> additionalColumns = new ArrayList<String>();
        String columnsInfoQuery = SqlQueriesUtil.getInstance().getQuery("PRODUCT_CATALOG.INFORMATION_SCHEMA.SELECT_COLUMN_NAMES");
        columnsInfoQuery = columnsInfoQuery.replace("${TABLE_NAME}", "'" + referenceTableName + "'");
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