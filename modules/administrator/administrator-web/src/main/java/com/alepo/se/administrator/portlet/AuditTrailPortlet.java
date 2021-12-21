package com.alepo.se.administrator.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.utils.CommonUtils;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailCompareVO;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailDetailVO;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailHistoryVO;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;


/**
 * @author jitendra.jaware
 */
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
    public void processAction(ActionRequest req, ActionResponse res) throws IOException
    {
        // PortletURL url = ((ActionResponseImpl) res).createRenderURL();
        try
        {
            String cmd = GetterUtil.getString(req.getParameter(StringPoolExt.CMD), StringPool.BLANK);
            HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
            List<AuditTrailDetailVO> intermediateList = new ArrayList<AuditTrailDetailVO>();
            if ("compareRevision".equals(cmd))
            {
                logger.info("In compareRevision Method=====");
                Map<String, String[]> parameterMap1 = req.getParameterMap();
                List<AuditTrailCompareVO> columnHeaderlist = new ArrayList<AuditTrailCompareVO>();
                String[] pKeys = parameterMap1.get("deleteItem");
                List compareList = new ArrayList();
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
                session.setAttribute("auditTrailCompareList", compareList);
                session.setAttribute("columnHeaderlist", columnHeaderlist);
                // url.setParameter(StringPoolExt.STRUTS_ACTION,
                // "/ase/auditTrail_action");
                // url.setParameter(StringPoolExt.CMD, "compareRevision");
            }
        }
        catch (SystemException e)
        {
            // url.setParameter(StringPoolExt.STRUTS_ACTION, "/ase/auditTrail_action");
        }
        catch (PortalException e)
        {
            // url.setParameter(StringPoolExt.STRUTS_ACTION, "/ase/auditTrail_action");
        }
        // res.sendRedirect(url.toString());
    }


    /*
     * Renders the action forward request.
     * 
     * @see com.alepo.action.GenericAction#render(org.apache.struts.action.ActionMapping,
     * org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.RenderRequest, javax.portlet.RenderResponse)
     */
    public void renderSpecific(RenderRequest req, RenderResponse res)
    {
        try
        {
            String cmd = GetterUtil.getString(req.getParameter(StringPoolExt.CMD), StringPool.BLANK);
            HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
            if ("history".equals(cmd))
            {
                return getAuditHistory(req, session);
            }
            else if ("details".equals(cmd))
            {
                return getAuditDetails(req, session;
            }
            else if ("compareRevision".equals(cmd))
            {
                return compareRevision(session, mapping);
            }
            else if ("form".equals(cmd))
            {
                return mapping.findForward("ase.auditTrail.form");
            }
        }
        catch (SystemException e)
        {
            logger.error("Failed to render view " + e.getMessage());
            logger.trace(e);
            throw new AlepoCustomException("AuditTrail", KEY_FAIELD_TO_RENDER, e, e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error("Failed to render view " + e.getMessage());
            logger.trace(e);
            throw new AlepoCustomException("AuditTrail", KEY_FAIELD_TO_RENDER, e, e.getMessage());
        }
        return mapping.findForward("ase.auditTrail.view");
    }


    /**
     * Compares the revision.
     *
     * @param session the session
     * @param mapping the mapping
     * @return the action forward
     */
    private ActionForward compareRevision(HttpSession session, ActionMapping mapping)
    {
        String actionLogIndex = String.valueOf(session.getAttribute("actionLogIndex"));
        session.setAttribute("recId", actionLogIndex);
        return mapping.findForward("ase.auditTrail.compare");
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
    private ActionForward getAuditDetails(RenderRequest req, HttpSession session, ActionMapping mapping) throws PortalException, SystemException
    {
        Long actionLogIndex = GetterUtil.getLong(req.getParameter("recId"), 0);
        ActionLog actionLog = ActionLogLocalServiceUtil.getActionLog(actionLogIndex);
        List<AuditTrailDetailVO> intermediateList = new ArrayList<AuditTrailDetailVO>();
        if (!StringUtils.isEmpty(actionLog.getActionLogData()))
        {
            String actionLogData = actionLog.getActionLogData();
            intermediateList = createAuditTrailList(actionLogData);
        }
        session.setAttribute("auditTrailDetailList", intermediateList);
        return mapping.findForward("ase.auditTrail.details");
    }


    /**
     * Returns the audit history.
     *
     * @param req the req
     * @param session the session
     * @param mapping the mapping
     * @return the audit history
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    private void getAuditHistory(RenderRequest req, HttpSession session) throws SystemException, PortalException
    {
        List<AuditTrailHistoryVO> auditTrailHisotryList = new ArrayList<AuditTrailHistoryVO>();
        session.setAttribute("auditTrailHisotryList", null);
        Long actionLogIndex = GetterUtil.getLong(req.getParameter("recId"), 0);
        ActionLog actionLog = ActionLogLocalServiceUtil.getActionLog(actionLogIndex);
        String tableName = StringPool.BLANK;
        String recordId = StringPool.BLANK;
        tableName = actionLog.getTableName();
        recordId = actionLog.getRecordId();
        List<ActionLog> list = (List) ActionLogLocalServiceUtil.getActionLogByTableNameRecordId(tableName, recordId);
        for (ActionLog actionLogObj : list)
        {
            AuditTrailHistoryVO auditTrailHistoryVO = AuditTrailHistoryVO.createObject();
            auditTrailHistoryVO.setAuditLogIndex(actionLogObj.getActionLogIndex().toString());
            auditTrailHistoryVO.setAuditLogTime(AjaxHelper.formatDate(actionLogObj.getActionTime()));
            auditTrailHistoryVO.setUserId(actionLogObj.getUserId());
            auditTrailHistoryVO.setAction(getOperation(actionLogObj.getOperation()));
            auditTrailHistoryVO.setIpAddress(CommonUtils.getInstance().convertIpToString(actionLogObj.getIPAddress()));
            auditTrailHisotryList.add(auditTrailHistoryVO);
        }
        session.setAttribute("auditTrailHisotryList", auditTrailHisotryList);
        session.setAttribute("tableName", tableName);
        session.setAttribute("recordId", recordId);
        session.setAttribute("actionLogIndex", actionLogIndex);
        return mapping.findForward("ase.auditTrail.history");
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
}