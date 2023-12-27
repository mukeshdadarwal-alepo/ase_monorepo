package com.alepo.report.birt.portlet;

import com.alepo.report.birt.model.ReportRoleMapping;
import com.alepo.report.birt.model.Reports;
import com.alepo.report.birt.service.ReportRoleMappingLocalServiceUtil;
import com.alepo.report.birt.service.ReportsLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.io.FileUtils;


public class ReportConfigAction extends GenericPortlet
{

    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, StringPoolExt.CMD);
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        if (cmd != null && cmd.equals("saveReport"))
        {
            actionResponseClass = createReport(req, entity);
        }
        else if (cmd != null && cmd.equals("updateReport"))
        {
            actionResponseClass = updateReport(req, entity);
        }
        else if (cmd != null && cmd.equals("deleteReport"))
        {
            actionResponseClass = deleteReports(req, entity);
        }
        return actionResponseClass;
    }


    @SuppressWarnings("deprecation")
    private ActionResponseClass createReport(ActionRequest req, Class<?> entityClass) throws Exception
    {
        logger.debug("In processReports action of ReportConfigAction .....");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.putAll(req.getParameterMap());
        String message = "";
        Reports report = ReportsLocalServiceUtil.createReports(0L);
        File rptDestFile = null;
        File rptsource = null;
        try
        {
            if (parameterMap.get("reportLanguageKey") == null || parameterMap.get("reportLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Report name not given !");
            }
            if (parameterMap.get("tabLanguageKey") == null || parameterMap.get("tabLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Tab not specified for report!");
            }
            String reportFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "reports-dashboard-5.2.3.1"
                    + File.separator + "Reports" + File.separator + ReportBirtEngine.getRptLocation() + File.separator;
            String iconFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "reports-dashboard-5.2.3.1"
                    + File.separator + "images" + File.separator;
            UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
            rptsource = uploadRequest.getFile("rptFileName");
            String rptFileName = uploadRequest.getFileName("rptFileName");
            rptDestFile = new File(reportFilePath + rptFileName.toLowerCase());
            String reportName = parameterMap.get("reportLanguageKey")[0];
            DynamicQuery query = ReportsLocalServiceUtil.dynamicQuery();
            List<Object> reportsList = ReportsLocalServiceUtil.dynamicQuery(query);
            for (Object obj : reportsList)
            {
                Reports rptObj = (Reports) obj;
                if (rptObj.getReportLanguageKey().equals(reportName))
                {
                    throw new AlepoCustomException("Report with this name already exists!");
                }
                if (rptObj.getRptFileName().equals(rptFileName))
                {
                    throw new AlepoCustomException("rptdesign file with the same name already exists");
                }
            }
            if (rptsource.length() <= 0)
            {
                throw new AlepoCustomException("Invalid rptdesign file");
            }
            if (rptsource.exists())
            {
                logger.debug("source : " + rptsource + " Dir :" + rptDestFile);
                FileUtils.copyFile(rptsource, rptDestFile);
            }
            else
            {
                throw new AlepoCustomException("rptdesign file is not selected to upload");
            }
            UploadPortletRequest uploadIconRequest = PortalUtil.getUploadPortletRequest(req);
            File iconSource = uploadIconRequest.getFile("iconPath");
            File iconDestFile = new File(iconFilePath + rptFileName.split("\\.")[0] + ".png");
            if (iconSource.exists())
            {
                logger.debug("source : " + iconSource + " Dir :" + iconDestFile);
                FileUtils.copyFile(iconSource, iconDestFile);
            }
            long reportIndex = CounterLocalServiceUtil.increment(Reports.class.getName());
            report.setReportIndex(reportIndex);
            report.setReportLanguageKey(reportName);
            report.setRptFileName(rptFileName);
            report.setIconPath(iconDestFile.getName());
            report.setTabLanguageKey(parameterMap.get("tabLanguageKey")[0]);
            report.setEnabled(GetterUtil.getBoolean(parameterMap.get("enabled")[0]));
            report.setLastUpdatedBy(String.valueOf(UserObjectThreadLocal.getObject().getUser().getUserId()));
            report.setLastUpdatedOn(new Date());
            ReportsLocalServiceUtil.addReports(report);
            if (parameterMap.get("liferayRoleId") != null)
            {
                for (String roleId : parameterMap.get("liferayRoleId"))
                {
                    if (!roleId.equalsIgnoreCase(""))
                    {
                        logger.info("roleId >> " + roleId);
                        ReportRoleMapping roleMapping = ReportRoleMappingLocalServiceUtil.createReportRoleMapping(0L);
                        roleMapping.setPrimaryKey(CounterLocalServiceUtil.increment(ReportRoleMapping.class.getName()));
                        roleMapping.setRoleId(GetterUtil.getLong(roleId));
                        roleMapping.setReportIndex(reportIndex);
                        ReportRoleMappingLocalServiceUtil.addReportRoleMapping(roleMapping);
                    }
                }
            }
            message = "Reports Added Successfully !";
        }
        catch (AlepoCustomException ex)
        {
            if (ex.getErrorCode() == 777 && rptDestFile != null)
            {
                rptDestFile.delete();
            }
            if (logger.isDebugEnabled())
            {
                logger.debug(ex);
            }
            message = ex.getErrorMessage();
            throw ex;
        }
        catch (Exception e)
        {
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
            message = e.getMessage();
        }
        finally
        {
            if (rptsource.exists())
            {
                rptsource.delete();
            }
        }
        logger.debug("In processReports action of ReportConfigAction .....end ");
        return new ActionResponseClass(0, message, report);
    }


    @SuppressWarnings("deprecation")
    private ActionResponseClass updateReport(ActionRequest req, Class<?> entityClass) throws Exception
    {
        logger.debug("In updateReport action of ReportConfigAction .....");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.putAll(req.getParameterMap());
        String message = "";
        Reports report = null;
        File rptDestFile = null;
        File rptsource = null;
        try
        {
            if (parameterMap.get("reportLanguageKey") == null || parameterMap.get("reportLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Report name not given !");
            }
            if (parameterMap.get("tabLanguageKey") == null || parameterMap.get("tabLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Tab not specified for report!");
            }
            String reportFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "reports-dashboard-5.2.3.1"
                    + File.separator + "Reports" + File.separator + ReportBirtEngine.getRptLocation() + File.separator;
            String iconFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "reports-dashboard-5.2.3.1"
                    + File.separator + "images" + File.separator;
            String rptFileName = "";
            report = ReportsLocalServiceUtil.getReports(Long.parseLong(parameterMap.get("reportIndex")[0]));
            if (parameterMap.get("reportLanguageKey") == null || parameterMap.get("reportLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Report name not given !");
            }
            if (parameterMap.get("tabLanguageKey") == null || parameterMap.get("tabLanguageKey")[0].equals(""))
            {
                throw new AlepoCustomException("Tab not specified for report!");
            }
            File iconDestFile = null;
            if (parameterMap.get("iconPath")[0] != null && parameterMap.get("iconPath") != null && (!parameterMap.get("iconPath")[0].equals("")))
            {
                UploadPortletRequest uploadIconRequest = PortalUtil.getUploadPortletRequest(req);
                String iconFileName = uploadIconRequest.getFileName("iconPath");
                if (!iconFileName.equals(""))
                {
                    File iconSource = uploadIconRequest.getFile("iconPath");
                    iconDestFile = new File(iconFilePath + report.getRptFileName().split("\\.")[0] + ".png");
                    if (iconSource.exists())
                    {
                        logger.debug("source : " + iconSource + " Dir :" + iconDestFile);
                        FileUtils.copyFile(iconSource, iconDestFile);
                        report.setIconPath(iconFileName);
                    }
                }
            }
            String reportName = parameterMap.get("reportLanguageKey")[0];
            DynamicQuery query = ReportsLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("reportLanguageKey", reportName));
            List<Object> reportsList = ReportsLocalServiceUtil.dynamicQuery(query);
            if (reportsList.size() != 0)
            {
                for (Object obj : reportsList)
                {
                    Reports rpt = (Reports) obj;
                    if (rpt.getReportIndex() != report.getReportIndex() && rpt.getReportLanguageKey().equals(reportName))
                        throw new AlepoCustomException("Report with this name already exists!");
                }
            }
            File oldRptFile = null;
            if (parameterMap.get("rptFileName")[0] != null && parameterMap.get("rptFileName") != null
                    && (!parameterMap.get("rptFileName")[0].equals("")))
            {
                oldRptFile = new File(reportFilePath + report.getRptFileName().toLowerCase());
                UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
                rptFileName = uploadRequest.getFileName("rptFileName");
                rptsource = uploadRequest.getFile("rptFileName");
                rptDestFile = new File(reportFilePath + rptFileName.toLowerCase());
                if (rptsource.exists())
                {
                    if (rptsource.length() <= 0)
                    {
                        throw new AlepoCustomException("Invalid rptdesign file");
                    }
                    logger.debug("source : " + rptsource + " Dir :" + rptDestFile);
                    FileUtils.copyFile(rptsource, rptDestFile);
                    report.setRptFileName(rptFileName);
                }
                if (oldRptFile.exists())
                {
                    logger.debug("Deleting old RPT file : " + oldRptFile);
                    oldRptFile.delete();
                }
            }
            report.setReportLanguageKey(reportName);
            report.setTabLanguageKey(parameterMap.get("tabLanguageKey")[0]);
            report.setLastUpdatedBy(String.valueOf(UserObjectThreadLocal.getObject().getUser().getUserId()));
            report.setLastUpdatedOn(new Date());
            report.setEnabled(GetterUtil.getBoolean(parameterMap.get("enabled")[0]));
            ReportsLocalServiceUtil.updateReports(report);
            // Deleting rolemapping to add fresh rolemapping for this report
            deleteReportsRoleMapping(report.getReportIndex());
            if (parameterMap.get("liferayRoleId") != null)
            {
                for (String roleId : parameterMap.get("liferayRoleId")[0].split(","))
                {
                    if (!roleId.equalsIgnoreCase(""))
                    {
                        ReportRoleMapping roleMapping = ReportRoleMappingLocalServiceUtil.createReportRoleMapping(0L);
                        roleMapping.setPrimaryKey(CounterLocalServiceUtil.increment(ReportRoleMapping.class.getName()));
                        roleMapping.setRoleId(GetterUtil.getLong(roleId));
                        roleMapping.setReportIndex(report.getReportIndex());
                        ReportRoleMappingLocalServiceUtil.addReportRoleMapping(roleMapping);
                    }
                }
            }
            message = "Reports Update Successfully !";
        }
        catch (AlepoCustomException ex)
        {
            if (ex.getErrorCode() == 777 && rptDestFile != null)
            {
                rptDestFile.delete();
            }
            if (logger.isDebugEnabled())
            {
                logger.debug(ex);
            }
            message = ex.getErrorMessage();
            throw ex;
        }
        catch (Exception e)
        {
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
            message = e.getMessage();
        }
        finally
        {
            if (rptsource != null && rptsource.exists())
            {
                rptsource.delete();
            }
        }
        logger.debug("In updateReport action of ReportConfigAction .....end ");
        return new ActionResponseClass(0, message, report);
    }


    @SuppressWarnings("deprecation")
    private ActionResponseClass deleteReports(ActionRequest req, Class<?> entityClass) throws Exception
    {
        logger.debug("In deleteReports action of ReportConfigAction .....");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.putAll(req.getParameterMap());
        String[] pKeysDelete = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
        String message = "";
        int successCount = 0, failureCount = 0;
        try
        {
            String reportFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "reports-dashboard-5.2.3.1"
                    + File.separator + "Reports" + File.separator + ReportBirtEngine.getRptLocation() + File.separator;
            String iconFilePath = System.getProperty("catalina.base") + File.separator + "webapps" + "reports-dashboard-5.2.3.1" + File.separator
                    + "images" + File.separator;
            for (int i = 0; i < pKeysDelete.length; i++)
            {
                String string = pKeysDelete[i];
                try
                {
                    Reports report = ReportsLocalServiceUtil.getReports(Long.parseLong(string));
                    ReportsLocalServiceUtil.deleteReports(report);
                    File rptDestFile = new File(reportFilePath + report.getRptFileName());
                    File rptIconFile = new File(iconFilePath + report.getIconPath());
                    rptDestFile.delete();
                    rptIconFile.delete();
                    // Deleting rolemapping for this report
                    deleteReportsRoleMapping(report.getReportIndex());
                    ++successCount;
                }
                catch (Exception e)
                {
                    ++failureCount;
                    // TODO: handle exception
                }
            }
        }
        catch (Exception e)
        {
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
            message = e.getMessage();
        }
        message = successCount + " Reports deleted successfully.";
        if (failureCount > 0)
        {
            message += "Reports failed to delete.";
        }
        logger.debug("In deleteReports action of ReportConfigAction .....end ");
        return new ActionResponseClass(0, message);
    }


    private void deleteReportsRoleMapping(Long reportIndex) throws SystemException
    {
        try
        {
            DynamicQuery deleteQuery = ReportRoleMappingLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("reportIndex").eq(reportIndex));
            List<Object> deleteRoleMapping = ReportRoleMappingLocalServiceUtil.dynamicQuery(deleteQuery);
            for (Object deleteRoleMappingObj : deleteRoleMapping)
            {
                ReportRoleMapping obj = (ReportRoleMapping) deleteRoleMappingObj;
                ReportRoleMappingLocalServiceUtil.deleteReportRoleMapping(obj.getMappingIndex());
                logger.debug("ReportRoleMapping  Object for reportIndex" + reportIndex + " is deleted" + obj.toString());
            }
        }
        catch (Exception e)
        {
            if (logger.isDebugEnabled())
            {
                logger.debug(e);
            }
        }
    }
}
