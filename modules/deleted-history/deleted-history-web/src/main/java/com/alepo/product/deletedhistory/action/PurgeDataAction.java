package com.alepo.product.deletedhistory.action;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.workflow.audit.AuditTrailHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;

/**
 * Copyright (c) 2000-2008 Trans IT mPower Labs PVT Ltd, Inc. All rights reserved.
 * 
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this
 * software and associated documentation files (the "Software"), to deal in the Software
 * without restriction, including without limitation the rights to use, copy, modify,
 * merge, publish, distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to the following
 * conditions:
 * 
 * The above copyright notice and this permission notice shall be included in all copies
 * or substantial portions of the Software.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A
 * PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF
 * CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR
 * THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 * 
 * ======================================================================== File generated
 * by mPire, an innovation by mPower Labs. Generated on - Fri Feb 11 16:20:30 IST 2011
 * ========================================================================
 **/
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringUtils;


/**
 * The class PurgeDataAction is used to purge the data in the database.
 * 
 */
public class PurgeDataAction extends GenericPortlet
{

    private static final String DATE_PATTERN = "yyMMdd";
    private final DateFormat formattoQuery;
    private final Log logger = LogFactoryUtil.getLog(PurgeDataAction.class);


    public PurgeDataAction()
    {
        formattoQuery = new SimpleDateFormat(DATE_PATTERN, Locale.ENGLISH);
    }


    /**
     * Processes the specific action request.
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
    {
        try
        {
            String cmd = req.getParameter("CMD");
            if (cmd.equalsIgnoreCase("purgeData"))
            {
                return purgeData(req);
            }
            else if (cmd.equalsIgnoreCase("resetStats"))
            {
                return resetStats(req);
            }
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        return new ActionResponseClass(0, "Request has been processed successfully.");
    }


    /**
     * Purges the data.
     * 
     * @param req
     * @return
     * @throws SystemException
     */
    private ActionResponseClass purgeData(ActionRequest req) throws SystemException
    {
        ActionResponseClass response = new ActionResponseClass();
        try
        {
            String tableNamePurge = req.getParameter("tableNamePurge");
            String columnNamePurge = req.getParameter("columnNamePurge");
            String purgeToDate = req.getParameter("purgeToDate");
            logger.debug("tableNamePurge=" + tableNamePurge + ", purgeToDate=" + purgeToDate + ", columnNamePurge=" + columnNamePurge);
            if (StringUtils.isEmpty(purgeToDate))
            {
                response.setStatusCode(-1);
                response.setStatusText("Purge Date Cannot be Empty");
                return response;
            }
            String sqlQuery;
            if (tableNamePurge.equalsIgnoreCase("statgroups") || tableNamePurge.equalsIgnoreCase("statgroupsdaily")
                    || tableNamePurge.equalsIgnoreCase("statnas") || tableNamePurge.equalsIgnoreCase("statradius")
                    || tableNamePurge.equalsIgnoreCase("statsystem"))
            {
                Date date = AjaxHelper.convertStringToDate(purgeToDate);
                sqlQuery = SqlQueriesUtil.getInstance().getQuery("DELETED_HISTORY.PURGE_STATS_DATA");
                sqlQuery = sqlQuery.replace("${TABLE_NAME}", tableNamePurge);
                sqlQuery = sqlQuery.replace("${COLUMN_NAME}", columnNamePurge);
                sqlQuery = sqlQuery.replace("${PURGE_DATE}", formattoQuery.format(date));
            }
            else
            {
                sqlQuery = SqlQueriesUtil.getInstance().getQuery("DELETED_HISTORY.PURGE_DATA");
                sqlQuery = sqlQuery.replace("${TABLE_NAME}", tableNamePurge);
                sqlQuery = sqlQuery.replace("${COLUMN_NAME}", columnNamePurge);
                sqlQuery = sqlQuery.replace("${PURGE_DATE}", AjaxHelper.getDbDateFormat(purgeToDate));
            }
            logger.debug("SQL Query to fire=" + sqlQuery);
            int result = executeQuery(sqlQuery);
            response.setStatusCode(0);
            response.setStatusText(result + " records from " + tableNamePurge + " deleted successfully.");
            if (result > 0)
            {
                addActionLog(req, tableNamePurge, purgeToDate);
            }
        }
        catch (AlepoCustomException e)
        {
            throw new SystemException(e);
        }
        return response;
    }


    /**
     * Resets the table name.
     * 
     * @param req
     * @return
     * @throws SystemException
     */
    private ActionResponseClass resetStats(ActionRequest req) throws SystemException
    {
        String whereClause = null;
        String tableNameReset = req.getParameter("tableNameReset");
        logger.debug("tableNameReset=" + tableNameReset);
        String sqlQuery = SqlQueriesUtil.getInstance().getQuery("DELETED_HISTORY.RESET_STATS");
        sqlQuery = sqlQuery.replace("${TABLE_NAME}", tableNameReset);
        if (!StringUtils.isEmpty(whereClause))
        {
            sqlQuery = sqlQuery.replace("${WHERE_CLAUSE}", " WHERE " + whereClause);
        }
        else
        {
            sqlQuery = sqlQuery.replace("${WHERE_CLAUSE}", "");
        }
        logger.debug("SQL Query to fire=" + sqlQuery);
        int result = executeQuery(sqlQuery);
        ActionResponseClass response = new ActionResponseClass();
        response.setStatusCode(0);
        response.setStatusText(result + " records from " + tableNameReset + " deleted successfully.");
        if (result > 0)
        {
            addActionLog(req, tableNameReset, new Date() + StringPool.BLANK);
        }
        return response;
    }


    private int executeQuery(String sqlQuery) throws SystemException
    {
        int result = CustomQueryLocalServiceUtil.queryExecute(sqlQuery, new HashMap<String, Object>());
        logger.debug("SQL Query Result=" + result);
        return result;
    }


    private void addActionLog(ActionRequest req, String tableNamePurge, String purgeToDate)
    {
        long primaryKey = 0;
        ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(0L);
        try
        {
            primaryKey = CounterLocalServiceUtil.increment(ActionLog.class.getName());
        }
        catch (SystemException e1)
        {
            e1.printStackTrace();
        }
        actionLog.setPrimaryKey(primaryKey);
        actionLog.setActionTime(new Date());
        actionLog.setOperation(AuditTrailHelper.DELETE);
        String LOGGEDINUSER = PortalUtil.getHttpServletRequest(req).getSession().getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)
                + StringPool.BLANK;
        actionLog.setUserId(LOGGEDINUSER);
        actionLog.setTableName(tableNamePurge + "(Clean)");
        actionLog.setRecordId(purgeToDate);
        try
        {
            ActionLogLocalServiceUtil.addActionLog(actionLog);
            logger.error("Deleted data added in actionlog table..");
        }
        catch (SystemException e)
        {
            logger.error("Unable to insert deleted data in actionlog table.. " + e.getMessage());
        }
    }
}