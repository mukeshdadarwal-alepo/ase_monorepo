package com.alepo.se.administrator.web.portlet;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.portlet.helper.audit.AuditTrailCompareVO;
import com.alepo.se.administrator.portlet.helper.audit.AuditTrailDetailVO;
import com.alepo.se.administrator.portlet.helper.audit.AuditTrailHistoryVO;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.apache.commons.lang.StringUtils;


/**
 * The AuditTrailPortlet class, extends the GenericPortlet and provides functionality for
 * tracking and displaying audit trails within a portal environment.
 *
 * This class defines the behavior of the portlet for handling render and action requests,
 * managing audit trail data, and providing user interfaces for audit history and details.
 * It serves as the primary entry point for the audit trail functionality in the portal.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("deprecation")
public class AuditTrailPortlet extends GenericPortlet
{

    private static Log logger = LogFactoryUtil.getLog(AuditTrailPortlet.class);


    /**
     * Processes action requests sent to the portlet, such as form submissions or AJAX
     * calls. This method coordinates the handling of action requests, updating state or
     * storing information as needed, and triggering any follow-up actions such as sending
     * notifications or redirecting to different views.
     *
     * @param actionRequest The ActionRequest object representing the client's request for
     *            action.
     * @param actionResponse The ActionResponse object representing the portlet's response
     *            to the action request.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet-specific exception occurs.
     *
     * @AIGeneratedComment.
     */
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) throws IOException, PortletException
    {
        try
        {
            String cmd = GetterUtil.getString(actionRequest.getParameter(StringPoolExt.CMD), StringPool.BLANK);
            List<AuditTrailDetailVO> intermediateList = new ArrayList<AuditTrailDetailVO>();
            if ("compareRevision".equals(cmd))
            {
                logger.info("In compareRevision Method=====");
                List<AuditTrailCompareVO> columnHeaderlist = new ArrayList<AuditTrailCompareVO>();
                String[] pKeys = ParamUtil.getStringValues(actionRequest, StringPoolExt.DELETEITEM);
                List<List<AuditTrailDetailVO>> compareList = new ArrayList<>();
                for (int i = 0; i < pKeys.length; i++)
                {
                    AuditTrailCompareVO auditTrailCompareVO = new AuditTrailCompareVO();
                    Long actionLogIndex = GetterUtil.getLong(pKeys[i], 0);
                    ActionLog actionLog = ActionLogLocalServiceUtil.getActionLog(actionLogIndex);
                    if (actionLog != null && !StringUtils.isEmpty(actionLog.getActionLogData()))
                    {
                        String actionLogData = actionLog.getActionLogData();
                        auditTrailCompareVO.setActionTime(AjaxHelper.formatDate(actionLog.getActionTime()));
                        auditTrailCompareVO.setOperationName(getOperation(actionLog.getOperation()));
                        auditTrailCompareVO.setPerformedBy(actionLog.getUserId());
                        columnHeaderlist.add(auditTrailCompareVO);
                        intermediateList = createAuditTrailList(actionLogData);
                    }
                    compareList.add(intermediateList);
                }
                actionRequest.setAttribute("auditTrailCompareList", compareList);
                actionRequest.setAttribute("columnHeaderlist", columnHeaderlist);
                actionRequest.setAttribute("recordId", actionRequest.getParameter("recordId"));
                actionRequest.setAttribute("actionLogIndex", Long.parseLong(actionRequest.getParameter("actionLogIndex")));
                actionResponse.setRenderParameter("mvcPath", "/audittrail/audit_trail_compare.jsp");
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error occurred while comparing objects" + e.getLocalizedMessage());
        }
    }


    /**
     * Handles the rendering of specific views in the portlet based on the request
     * parameters. This method determines which view to render and prepares any necessary
     * data by delegating to more specific handler methods like getAuditHistory or
     * getAuditDetails.
     *
     * @param request The RenderRequest object representing the client's request for
     *            rendering.
     * @param response The RenderResponse object representing the portlet's response to
     *            the render request.
     * @throws IOException If an input or output exception occurs.
     * @throws PortletException If a portlet-specific exception occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void renderSpecific(RenderRequest request, RenderResponse response) throws IOException, PortletException
    {
        try
        {
            String cmd = GetterUtil.getString(request.getParameter(StringPoolExt.CMD), StringPool.BLANK);
            if ("history".equals(cmd))
            {
                getAuditHistory(request);
            }
            else if ("details".equals(cmd))
            {
                getAuditDetails(request);
            }
            else if ("compareRevision".equals(cmd))
            {
                compareRevision(request);
            }
            super.renderSpecific(request, response);
        }
        catch (SystemException e)
        {
            logger.error("Failed to render view " + e.getMessage());
            logger.trace(e);
        }
        catch (PortalException e)
        {
            logger.error("Failed to render view " + e.getMessage());
            logger.trace(e);
        }
    }


    /**
     * Compares different revisions of an audited item to highlight changes. This method
     * is used in the audit review process to compare two versions of an item, typically
     * to identify what has changed between them. The results are used to generate a
     * comparison view for the end user.
     *
     * @param request The RenderRequest containing parameters specifying the revisions to
     *            compare.
     *
     * @AIGeneratedComment.
     */
    private void compareRevision(RenderRequest request)
    {
        String recordId = String.valueOf(request.getAttribute("recordId"));
        request.setAttribute("recordId", recordId);
    }


    /**
     * Retrieves detailed information about a specific audit event based on the request
     * parameters. This method is responsible for obtaining the details of an audit event,
     * such as user actions and changes, and making them available for display in the
     * audit details view.
     *
     * @param request The RenderRequest containing parameters identifying the specific
     *            audit event to detail.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level error occurs during the operation.
     *
     * @AIGeneratedComment.
     */
    private void getAuditDetails(RenderRequest request) throws PortalException, SystemException
    {
        Long actionLogIndex = GetterUtil.getLong(request.getParameter("actionLogIndex"), 0);
        ActionLog actionLog = ActionLogLocalServiceUtil.getActionLog(actionLogIndex);
        List<AuditTrailDetailVO> intermediateList = new ArrayList<AuditTrailDetailVO>();
        if (!StringUtils.isEmpty(actionLog.getActionLogData()))
        {
            String actionLogData = actionLog.getActionLogData();
            intermediateList = createAuditTrailList(actionLogData);
        }
        request.setAttribute("auditTrailDetailList", intermediateList);
    }


    /**
     * Retrieves the audit history for a given request and populates relevant data
     * structures for rendering. This method extracts parameters from the request, queries
     * the audit history, and prepares the data for presentation in the user interface.
     *
     * @param request The RenderRequest containing parameters used to query the audit
     *            history.
     * @throws SystemException If a system-level error occurs during the operation.
     * @throws PortalException If a portal-specific exception occurs.
     *
     * @AIGeneratedComment.
     */
    private void getAuditHistory(RenderRequest request) throws SystemException, PortalException
    {
        List<AuditTrailHistoryVO> auditTrailHisotryList = new ArrayList<AuditTrailHistoryVO>();
        request.setAttribute("auditTrailHisotryList", null);
        Long actionLogIndex = GetterUtil.getLong(request.getParameter("actionLogIndex"), 0);
        ActionLog actionLog = ActionLogLocalServiceUtil.getActionLog(actionLogIndex);
        String tableName = StringPool.BLANK;
        String recordId = StringPool.BLANK;
        tableName = actionLog.getTableName();
        recordId = actionLog.getRecordId();
        List<ActionLog> list = (List<ActionLog>) ActionLogLocalServiceUtil.getActionLogByTableNameRecordId(tableName, recordId);
        for (ActionLog actionLogObj : list)
        {
            AuditTrailHistoryVO auditTrailHistoryVO = AuditTrailHistoryVO.createObject();
            auditTrailHistoryVO.setAuditLogIndex(String.valueOf(actionLogObj.getActionLogIndex()));
            auditTrailHistoryVO.setAuditLogTime(AjaxHelper.formatDate(actionLogObj.getActionTime()));
            auditTrailHistoryVO.setUserId(actionLogObj.getUserId());
            auditTrailHistoryVO.setAction(getOperation(actionLogObj.getOperation()));
            auditTrailHistoryVO.setIpAddress(CommonUtils.getInstance().convertIpToString(actionLogObj.getIPAddress()));
            auditTrailHisotryList.add(auditTrailHistoryVO);
        }
        request.setAttribute("auditTrailHisotryList", auditTrailHisotryList);
        request.setAttribute("tableName", tableName);
        request.setAttribute("recordId", recordId);
        request.setAttribute("actionLogIndex", actionLogIndex);
    }


    /**
     * Retrieves the textual representation of an operation code. This method maps an
     * integer operation code to its corresponding string description, which is used for
     * display or logging purposes.
     *
     * @param opration The integer code of the operation.
     * @return The string description of the operation.
     *
     * @AIGeneratedComment.
     */
    private String getOperation(int opration)
    {
        String oprationStr;
        switch (opration)
        {
            case 1 :
                oprationStr = "Add";
                break;
            case 2 :
                oprationStr = "Update";
                break;
            case 3 :
                oprationStr = "Delete";
                break;
            case 4 :
                oprationStr = "Transfer";
                break;
            default :
                oprationStr = StringPool.BLANK;
                break;
        }
        return oprationStr;
    }


    /**
     * Creates a list of AuditTrailDetailVO objects from a given string containing action
     * log data. This method is a general-purpose creator that is agnostic of the data
     * format, and it delegates the actual parsing to specific converter methods based on
     * the data format.
     *
     * @param actionLogData The string containing the action log data.
     * @return A list of AuditTrailDetailVO objects representing the parsed action log
     *         data.
     *
     * @AIGeneratedComment.
     */
    private List<AuditTrailDetailVO> createAuditTrailList(String actionLogData)
    {
        List<AuditTrailDetailVO> list = new ArrayList<AuditTrailDetailVO>();
        try
        {
            list = convertJSONToList(actionLogData);
        }
        catch (JSONException e)
        {
            list = convertLegacyDataToList(actionLogData);
        }
        return list;
    }


    /**
     * Converts legacy formatted string data of audit trail into a list of
     * AuditTrailDetailVO objects. This method is used for handling data in an older
     * format, ensuring backward compatibility.
     *
     * @param actionLogData The string containing the legacy formatted audit trail data.
     * @return A list of AuditTrailDetailVO objects that are created from the legacy data
     *         format.
     *
     * @AIGeneratedComment.
     */
    private List<AuditTrailDetailVO> convertLegacyDataToList(String actionLogData)
    {
        List<AuditTrailDetailVO> list = new ArrayList<AuditTrailDetailVO>();
        String[] convertStringToArray = actionLogData.split(", ");
        String columnName = StringPool.BLANK;
        String columnValue = StringPool.BLANK;
        for (String value : convertStringToArray)
        {
            AuditTrailDetailVO auditTrailDetailVO = AuditTrailDetailVO.createObject();
            logger.info("value==" + value);
            if (value.contains(StringPool.EQUAL))
            {
                String[] column = value.split(StringPool.EQUAL);
                if (column.length > 2)
                {
                    if (value.contains(StringPool.EQUAL))
                    {
                        int index = value.indexOf(StringPool.EQUAL);
                        columnName = column[0];
                        if (value.length() > index)
                        {
                            columnValue = value.substring(index + 1);
                        }
                    }
                }
                else
                {
                    boolean flag = value.endsWith(StringPool.EQUAL);
                    if (flag)
                    {
                        columnName = column[0];
                        columnValue = StringPool.BLANK;
                    }
                    else
                    {
                        columnName = column[0];
                        if (column.length > 1)
                        {
                            columnValue = column[1];
                        }
                    }
                }
                auditTrailDetailVO.setColumn_name(columnName);
                auditTrailDetailVO.setColumn_value(columnValue);
                list.add(auditTrailDetailVO);
            }
            else
            {
                auditTrailDetailVO = list.get(list.size() - 1);
                columnValue = auditTrailDetailVO.getColumn_value() + ", " + value;
                auditTrailDetailVO.setColumn_value(columnValue);
                list.remove(list.size() - 1);
                list.add(auditTrailDetailVO);
            }
        }
        return list;
    }


    /**
     * Converts a JSON string representation of audit trail data into a list of
     * AuditTrailDetailVO objects. This method parses the JSON data and creates a list of
     * AuditTrailDetailVO objects that represent the action log details.
     *
     * @param actionLogData The JSON string containing the audit trail data.
     * @return A list of AuditTrailDetailVO objects representing the action log details.
     * @throws JSONException If there is an error in parsing the JSON data.
     *
     * @AIGeneratedComment.
     */
    private List<AuditTrailDetailVO> convertJSONToList(String actionLogData) throws JSONException
    {
        List<AuditTrailDetailVO> list = new ArrayList<AuditTrailDetailVO>();
        JSONObject jSONObject = JSONFactoryUtil.createJSONObject(actionLogData);
        Iterator<String> iterator = jSONObject.keys();
        while (iterator.hasNext())
        {
            String key = iterator.next();
            AuditTrailDetailVO auditTrailDetailVO = AuditTrailDetailVO.createObject();
            auditTrailDetailVO.setColumn_name(key);
            auditTrailDetailVO.setColumn_value(jSONObject.getString(key));
            list.add(auditTrailDetailVO);
        }
        return list;
    }
}