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
 * @author jitendra.jaware
 */
@SuppressWarnings("deprecation")
public class AuditTrailPortlet extends GenericPortlet
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(AuditTrailPortlet.class);


    /*
     * Processes the action request.
     * 
     * @see com.alepo.action.GenericAction#processAction(org.apache.struts.action.
     * ActionMapping, org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ActionRequest, javax.portlet.ActionResponse)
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
                Map<String, String[]> parameterMap1 = actionRequest.getParameterMap();
                List<AuditTrailCompareVO> columnHeaderlist = new ArrayList<AuditTrailCompareVO>();
                String[] pKeys = parameterMap1.get("deleteItem[]");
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


    /*
     * Renders the action forward request.
     * 
     * @see com.alepo.action.GenericAction#renderSpecific(org.apache.struts.action.
     * ActionMapping, org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.RenderRequest, javax.portlet.RenderResponse)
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
     * Compares the revision.
     *
     * @param session the session
     * @param mapping the mapping
     * @return the action forward
     */
    private void compareRevision(RenderRequest request)
    {
        String recordId = String.valueOf(request.getAttribute("recordId"));
        request.setAttribute("recordId", recordId);
    }


    /**
     * Returns the audit detail.
     *
     * @param req the req
     * @param session the session
     * @param mapping the mapping
     * @return the audit details
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the audit history.
     *
     * @param req the req
     * @param request the session
     * @param mapping the mapping
     * @return the audit history
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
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
     * Returns the operation.
     * 
     * @param opration the opration
     * @return the operation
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
     * Creates the audit trail list.
     *
     * @param actionLogData the action log data
     * @return the list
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