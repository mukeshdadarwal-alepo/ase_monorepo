package com.alepo.report.birt.portlet;

import com.alepo.report.birt.constants.ReportsPortletKeys;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.Portlet;
import javax.portlet.PortletContext;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpSession;

import org.eclipse.birt.report.engine.api.IGetParameterDefinitionTask;
import org.eclipse.birt.report.engine.api.IParameterDefnBase;
import org.eclipse.birt.report.engine.api.IParameterGroupDefn;
import org.eclipse.birt.report.engine.api.IParameterSelectionChoice;
import org.eclipse.birt.report.engine.api.IReportEngine;
import org.eclipse.birt.report.engine.api.IReportRunnable;
import org.eclipse.birt.report.engine.api.IRunAndRenderTask;
import org.eclipse.birt.report.engine.api.IScalarParameterDefn;
import org.osgi.service.component.annotations.Component;


/**
 * @author jitendra.jaware
 */
@Component(
        immediate = true,
        property = {"com.liferay.portlet.display-category=category.sample", "com.liferay.portlet.header-portlet-css=/css/main.css",
                "com.liferay.portlet.instanceable=true", "javax.portlet.display-name=Reports", "javax.portlet.init-param.template-path=/",
                "javax.portlet.init-param.view-template=/view.jsp", "javax.portlet.name=" + ReportsPortletKeys.REPORTS,
                "javax.portlet.resource-bundle=content.Language", "javax.portlet.security-role-ref=power-user,user"},
        service = Portlet.class)
public class ReportsPortlet extends MVCPortlet
{

    private static Log logger = LogFactoryUtil.getLog(ReportAction.class);
    List<ReportParameters> ReportParamList = new ArrayList<ReportParameters>();
    List<ReportParameters> PromptParamList = new ArrayList<ReportParameters>();
    boolean isAffiliate = false;
    Integer affiliateIndex = 0;
    Map<String, String> confMap = ConfUtil.getInstance().getKeyValues("[BirtReport]", "Message.properties");
    /**
     * Constructor of the object.
     */
    private IReportEngine birtReportEngine = null;
    ReportsCommonUtil reportUtil = new ReportsCommonUtil();
    String ReportPrefix = null;
    RenderRequest renderRequest = null;
    RenderResponse renderResponse = null;
    String language = null;
    String localeI18N = null;
    String loc = null;
    Properties localeProperties = new Properties();


    @Override
    public void processAction(ActionRequest req, ActionResponse res) throws IOException, PortletException
    {
        language = req.getLocale().getLanguage();
        loc = BirtEngine.getRptLocation();
        logger.info("entering processAction method of ReportAction. lastTabInSession" + req.getParameter("lastTab"));
        HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
        session.setAttribute("lastTabInSession", req.getParameter("lastTab"));
        logger.info("entering processAction method of ReportAction. lastTabInSession" + session.getAttribute("lastTabInSession"));
        String filePath = System.getProperty("catalina.base") + System.getProperty("file.separator") + "webapps"
                + System.getProperty("file.separator") + req.getContextPath() + System.getProperty("file.separator") + "Reports"
                + System.getProperty("file.separator") + loc + System.getProperty("file.separator") + "messages_" + language + ".properties";
        logger.info("READING configuration file From : " + filePath);
        req.setAttribute("parameterMap", req.getParameterMap());
        File file = new File(filePath);
        logger.info("reading configuration file: " + file.getAbsolutePath());
        try
        {
            FileInputStream in = new FileInputStream(file);
            localeProperties.load(in);
            in.close();
        }
        catch (Exception e)
        {
            logger.info("Exception Occured while loading locale related properties: " + e.getMessage());
        }
        logger.info("leaving processAction method of ReportAction.");
    }


    @Override
    public final void render(RenderRequest req, RenderResponse res) throws IOException, PortletException
    {
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.putAll((Map) req.getAttribute("parameterMap"));
        isAffiliate = false;
        User user = null;
        try
        {
            user = PortalUtil.getUser(req);
        }
        catch (PortalException e1)
        {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        logger.info("default Community for " + user.getFullName() + ":" + Arrays.toString(user.getRoleIds()) + " " + user.getRoles() + " : "
                + user.getUserId());
        Iterator<Role> roleIter = user.getRoles().iterator();
        while (roleIter.hasNext())
        {
            Role role = (Role) roleIter.next();
            logger.info("Role of this user" + role.getName());
            if (role.getName().equalsIgnoreCase("POS Admin"))
            {
                isAffiliate = true;
            }
        }
        if (isAffiliate)
        {
            List<Object> userList = new ArrayList<Object>();
            String queryStr = "select affiliateindex from users,userdetails where users.userindex=userdetails.userindex and userdetails.liferayuserid="
                    + user.getUserId();
            userList = CustomQueryLocalServiceUtil.queryResultSet(queryStr, null, null, null, 100);
            if (userList.size() > 0)
            {
                affiliateIndex = (Integer) userList.get(0);
            }
        }
        this.renderRequest = req;
        this.renderResponse = res;
        language = req.getLocale().getLanguage();
        logger.info("Portlet langauage is " + language);
        logger.info("Portlet locale is " + req.getLocale().getLanguage());
        boolean renderHtmlFlag = req.getParameter("render_html").toString().equals("1") ? true : false;
        logger.info("renderHtmlFlag : " + renderHtmlFlag);
        String requestURI = req.getParameter("reportName");// (String)
        // req.getAttribute("javax.servlet.forward.request_uri");
        logger.info("requestURI : " + requestURI);
        res.setContentType("text/html");
        boolean bReportFormatReceieved = false;
        // Get the report Name. ITs the last parameter before a "/"
        ReportPrefix = req.getParameter("reportName");
        // Get the render type
        String RenderType = parameterMap.get("ReportFormat") == null ? "html" : parameterMap.get("ReportFormat")[0];
        if (parameterMap.get("ReportFormat") != null)
        {
            bReportFormatReceieved = true;
        }
        // Name of your report
        String reportName = ReportPrefix;
        String sPromptHtml = null;
        logger.info("ReportFile Synthesized : " + reportName + " Render Type: " + RenderType);
        PortletContext pc = req.getPortletSession().getPortletContext();
        this.birtReportEngine = BirtEngine.getBirtEngine(pc);
        parameterMap.putAll(BirtEngine.GetAllReportPropertyMap());
        parameterMap.put("ContextPath", toArray(req.getContextPath()));
        logger.info("image directory " + pc.getRealPath("/images"));
        logger.info("image path " + req.getContextPath() + "/images");
        logger.info("Report Path directory " + pc.getRealPath("/Reports"));
        logger.info("ContextPath: " + req.getContextPath());
        loc = BirtEngine.getRptLocation();
        IReportRunnable design;
        try
        {
            // Open report design
            design = birtReportEngine.openReportDesign(pc.getRealPath("/Reports/" + loc) + "/" + reportName);
            logger.info("Report file path after mapping databse vender : " + pc.getRealPath("/Reports/" + loc + ""));
            // create task to run and render report
            IRunAndRenderTask task = birtReportEngine.createRunAndRenderTask(design);
            String[] asReportFormat = new String[1];
            logger.info("====queryString=====" + parameterMap);
            sPromptHtml = HandleParameters(renderHtmlFlag, parameterMap, design, task, requestURI, bReportFormatReceieved, asReportFormat,
                    ReportPrefix);
            if (bReportFormatReceieved == false && asReportFormat[0] != null)
            {
                logger.info("bReportFormatReceieved == false && asReportFormat[0] != null");
                RenderType = asReportFormat[0];
            }
            reportUtil.setRenderType(RenderType, sPromptHtml, ReportPrefix, task, req, res, pc);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            throw new javax.portlet.PortletException(e);
        }
        // return mapping.findForward("report.report.list");
    }


    public String HandleParameters(boolean renderHtmlFlag, Map<String, String[]> parameterMap, IReportRunnable pdesign,
            IRunAndRenderTask pRunAndRenderTask, String psrequestURI, boolean bReportFormatReceieved, String[] pasReportFormat, String reportPrefix)
    {
        this.ReportPrefix = reportPrefix;
        boolean bParametersToBeHandled = false;
        String sParameterForm = null;
        boolean bOnlyReportFormat = false;
        PortletContext pc = renderRequest.getPortletSession().getPortletContext();
        this.birtReportEngine = BirtEngine.getBirtEngine(pc);
        // Gets the query parameters, queries the report to obtain the report
        // parameters
        //
        // SB
        IGetParameterDefinitionTask taskParameterDefinition = birtReportEngine.createGetParameterDefinitionTask(pdesign);
        Collection params = taskParameterDefinition.getParameterDefns(true);
        logger.info("The report prefix is " + reportPrefix);
        logger.info("Key Found In The Properties File :" + localeProperties.getProperty(reportPrefix.split("\\.")[0], "Heading Unavailable"));
        String heading = null;
        if (localeProperties != null && localeProperties.containsKey(reportPrefix.split("\\.")[0]))
        {
            heading = localeProperties.getProperty(reportPrefix.split("\\.")[0], "Heading Unavailable");
        }
        logger.info("Properties read from reports.properties file::::" + localeProperties);
        logger.info("Firing Form Heading Is::::" + heading);
        int iNumParameters = 0;
        List<ReportParameters> ReportParamList = new ArrayList<ReportParameters>();
        List<ReportParameters> PromptParamList = new ArrayList<ReportParameters>();
        Iterator iter = params.iterator();
        // Iterate over all parameters
        while (iter.hasNext())
        {
            IParameterDefnBase param = (IParameterDefnBase) iter.next();
            // Group section found
            if (param instanceof IParameterGroupDefn)
            {
                // Get Group Name
                IParameterGroupDefn group = (IParameterGroupDefn) param;
                logger.info("Parameter Group: " + group.getName());
                // Get the parameters within a group
                Iterator i2 = group.getContents().iterator();
                while (i2.hasNext())
                {
                    IScalarParameterDefn scalar = (IScalarParameterDefn) i2.next();
                    logger.info("    " + scalar.getName());
                    logger.debug("TESTING = " + scalar.getControlType());
                }
            }
            else
            {
                // Parameters are not in a group
                IScalarParameterDefn scalar = (IScalarParameterDefn) param;
                Object value = taskParameterDefinition.getDefaultValue(param);
                if (param.getName().equals("ALEPO_DS_DriverClass"))
                {
                    value = confMap.get("DB_DRIVER_CLASS");
                    taskParameterDefinition.setParameterValue(param.getName(), confMap.get("DB_DRIVER_CLASS"));
                }
                else if (param.getName().equals("ALEPO_DS_DBURL"))
                {
                    value = confMap.get("DB_URL");
                    taskParameterDefinition.setParameterValue(param.getName(), confMap.get("DB_URL"));
                }
                else if (param.getName().equals("ALEPO_DS_USERID"))
                {
                    value = confMap.get("DB_USER_NAME");
                    taskParameterDefinition.setParameterValue(param.getName(), confMap.get("DB_USER_NAME"));
                }
                else if (param.getName().equals("ALEPO_DS_PASSWORD"))
                {
                    // TODO:Remove hardcoded value
                    String password = "password";// EncryptDecrypt.getInstance().decryptedText(confMap.get("DB_PASSWORD"));
                    value = password;
                    taskParameterDefinition.setParameterValue(param.getName(), password);
                }
                logger.info(param.getName() + " param.getName()  " + taskParameterDefinition.getParameterValue(param.getName()));
                String sDisplayType = "TextBox";
                String sDDLOptions = "";
                String sType = ReportsCommonUtil.getType(scalar);
                // Parameter is a List Box
                if (scalar.getControlType() == IScalarParameterDefn.LIST_BOX)
                {
                    sDisplayType = "DDL"; // Show as drop down list...
                    System.out.println("Param in  LIST BOX:" + param.getName());
                    Collection selectionList = taskParameterDefinition.getSelectionList(param.getName());
                    logger.info("List Box Is Getting Formed ::::");
                    // Selection contains data
                    if (selectionList != null)
                    {
                        for (Iterator sliter = selectionList.iterator(); sliter.hasNext();)
                        {
                            // Print out the selection choices
                            IParameterSelectionChoice selectionItem = (IParameterSelectionChoice) sliter.next();
                            String value1 = (String) selectionItem.getValue();
                            String label = selectionItem.getLabel();
                            sDDLOptions += label + "=" + value1 + ";";
                        }
                    }
                }
                logger.info("Scalar Params" + param + " Value: " + value + " Type:" + sType);
                ReportParameters reportParameters = new ReportParameters();
                reportParameters.SetParameterType(scalar.getDataType());
                if (sDisplayType.equalsIgnoreCase("TextBox"))
                {
                    reportParameters.SetParameterValue(value == null ? null : value.toString());
                }
                else
                {
                    reportParameters.SetParameterValue(sDDLOptions);
                }
                // reportParameters.SetParameterValue(currencyName);
                reportParameters.SetParameterName(param.getName());
                reportParameters.SetDisplayType(sDisplayType);
                if (scalar.getScalarParameterType().equals("multi-value"))
                {
                    reportParameters.setScalarParamType("multi-value");
                }
                reportParameters.setRequired(scalar.isRequired());
                ReportParamList.add(reportParameters);
                logger.info("reportParameters.GetParameterName()" + reportParameters.GetParameterName() + " Value: "
                        + reportParameters.GetParameterValue() + " Type:" + reportParameters.GetParameterType());
                iNumParameters++;
            }
        }
        // Map<String, String> InputParamMap = new TreeMap<String, String>();
        if (iNumParameters > 0)
        {
            // Check if any parameters have been passed on the command line.
            // If yes, then store their values in the map
            logger.info("Need to Handle " + iNumParameters + " Report Parameters *******");
            if (renderHtmlFlag)
            {
                logger.info("Query string not receieved... : ");
                sParameterForm = CreateHTMLForm(ReportParamList, psrequestURI, bOnlyReportFormat, heading, parameterMap);
                logger.info("HTML Form Created: " + sParameterForm + " *******");
                bParametersToBeHandled = true;
            }
            else
            {
                ReportsCommonUtil.setPassedParametersAsDefaults(taskParameterDefinition, ReportParamList, parameterMap);
                // Get the report format.
                logger.info("In HandleParameters, bReportFormatReceieved::::" + bReportFormatReceieved);
                if (bReportFormatReceieved == false)
                {
                    logger.info("Report Format not received... : ");
                    pasReportFormat[0] = parameterMap.get("ReportFormat")[0];
                    if (pasReportFormat[0] == null)
                    {
                        sParameterForm = CreateHTMLForm(ReportParamList, psrequestURI, bOnlyReportFormat, heading, parameterMap);
                        logger.info("HTML Form Created: " + sParameterForm + " *******");
                        bParametersToBeHandled = true;
                    }
                }
                String[] valuesString = null;
                for (int i = 0; i < ReportParamList.size(); i++)
                {
                    String sParamValue = null;
                    sParamValue = parameterMap.get(ReportParamList.get(i).GetParameterName())[0];
                    if (ReportParamList.get(i).GetParameterName().equalsIgnoreCase("ALEPO_DS_PASSWORD"))
                    {
                        // TODO:
                        sParamValue = "password";// new
                                                 // String(EncryptDecrypt.getInstance().decryptedText(sParamValue));
                    }
                    logger.info("==unformatted sParamValue====" + sParamValue + "=====" + ReportParamList.get(i).GetParameterName() + "=====");
                    if (sParamValue == null)
                    {
                        bParametersToBeHandled = true;
                        // Add parameter to the list of parameters to be
                        // prompted.
                        PromptParamList.add(ReportParamList.get(i));
                    }
                    else
                    {
                        logger.info("Form Parameter : " + ReportParamList.get(i).GetParameterName() + " Found with Value "
                                + ReportParamList.get(i).GetParameterValue() + " *******");
                        // Set the date in the engine.
                        // Setting value
                        String sModifiedParamValue = "None";
                        Object setValue = null;
                        if (ReportParamList.get(i).GetParameterType() == IScalarParameterDefn.TYPE_DATE)
                        {
                            // start added code for datepicker format change
                            sParamValue = sParamValue.replace("/", "-");
                            logger.info("==formatted sParamValue date ====" + sParamValue);
                            // end added code for datepicker format change
                            int lastDashLoc = sParamValue.lastIndexOf("-");
                            int FirstDashLoc = sParamValue.indexOf("-");
                            // Check the format... if it is of type yyyy-mm-dd,
                            // then we don;t need
                            // to do any conversion
                            if (FirstDashLoc > 2)
                            {
                                // Format is of type yyyy-mm-dd
                                sModifiedParamValue = sParamValue;
                            }
                            else
                            {
                                // Format is of type dd-mm-yyyy
                                sModifiedParamValue = sParamValue.substring(lastDashLoc + 1);
                                sModifiedParamValue += "-";
                                if (lastDashLoc - FirstDashLoc == 2)
                                    sModifiedParamValue += "0";
                                logger.info("===sParamValue====" + sParamValue);
                                sModifiedParamValue += sParamValue.substring(FirstDashLoc + 1, lastDashLoc);
                                sModifiedParamValue += "-";
                                if (FirstDashLoc == 1)
                                    sModifiedParamValue += "0";
                                sModifiedParamValue += sParamValue.substring(0, FirstDashLoc);
                            }
                            logger.info("Setting value of Date: " + ReportParamList.get(i).GetParameterName() + " To : " + sParamValue + "Modified:"
                                    + sModifiedParamValue + " *******" + pRunAndRenderTask);
                            Date date = Date.valueOf(sModifiedParamValue);
                            if (ReportParamList.get(i).GetParameterName().equalsIgnoreCase("ReportEndDate"))
                            {
                                date.setTime(date.getTime() + 1 * 24 * 60 * 60 * 1000);
                            }
                            logger.info("Date after setting time:" + date.toString());
                            setValue = date;
                        }
                        else if (ReportParamList.get(i).getScalarParamType().equals("multi-value"))
                        {
                            valuesString = parameterMap.get(ReportParamList.get(i).GetParameterName());
                        }
                        else
                        {
                            setValue = sParamValue;
                        }
                        if (!ReportParamList.get(i).getScalarParamType().equals("multi-value"))
                        {
                            logger.info("Setting value of : " + ReportParamList.get(i).GetParameterName() + " To : " + sParamValue + "Modified:"
                                    + sModifiedParamValue + " *******" + pRunAndRenderTask);
                            pRunAndRenderTask.setParameterValue(ReportParamList.get(i).GetParameterName(), setValue);
                            logger.info("Value Set OK **** ");
                        }
                        else
                        {
                            logger.info("Setting value of : " + ReportParamList.get(i).GetParameterName() + " To : "
                                    + Arrays.toString(parameterMap.get(ReportParamList.get(i).GetParameterName())) + "Modified:"
                                    + Arrays.toString(valuesString) + " *******" + pRunAndRenderTask);
                            pRunAndRenderTask.setParameterValue(ReportParamList.get(i).GetParameterName(), valuesString);
                        }
                    }
                }
                if (bParametersToBeHandled == true)
                {
                    logger.info("HTML Form Created: " + sParameterForm + " *******");
                    sParameterForm = CreateHTMLForm(PromptParamList, psrequestURI, bOnlyReportFormat, heading, parameterMap);
                }
            }
        }
        // SB - End
        taskParameterDefinition.close();
        return sParameterForm;
    }


    public String CreateHTMLForm(List<ReportParameters> pReportParamList, String sFormURI, boolean bOnlyReportFormat, String reportHeading,
            Map<String, String[]> parameterMap)
    {
        try
        {
            String sHtmlForm = "<html>";
            // Create Form header
            // start added code for datepicker format change
            sHtmlForm += "<script type=\"text/javascript\"> $(document).ready(function(){ $(\".date\").datepicker({ showOn: \'button\', buttonImageOnly: true, buttonImage: \'"
                    + parameterMap.get("ContextPath")[0]
                    + "/images/calendar.png\',dateFormat: \"dd/mm/yy\",changeMonth: true,changeYear: true,onSelect: function( selectedDate ) {instance = $( this ).data(\"datepicker\" ),date = $.datepicker.parseDate(instance.settings.dateFormat ||$.datepicker._defaults.dateFormat,    selectedDate, instance.settings ); } }); });    </script>";
            sHtmlForm += "<script type=\"text/javascript\"> $(document).ready(function(){   jQuery( \".dateTime\" ).datetimepicker({showOn: \"both\",buttonImage: \""
                    + parameterMap.get("ContextPath")[0]
                    + "/images/calendar.png\",dateFormat: \"dd/MM/yyyy HH:MM:ss\",buttonImageOnly: true,onSelect: function( selectedDate ) {var hour = $('.ui-datepicker .dateimepicker-hour').val();var minuts = $('.ui-datepicker .dateimepicker-minuts').val();var second = $('.ui-datepicker .dateimepicker-second').val();var time = hour + \":\" + minuts; $(this).val(selectedDate + \" \" + time);}});   });    </script>";
            sHtmlForm += "<body onload=\"javascript: loadForm();\"><form  id=\"ReportParemeterform\"  name=\"ReportParemeterform\" action=\" "
                    + sFormURI + "\" method=\"POST\"> ";
            sHtmlForm += "<a class=\"ui-dialog-titlebar-close\" href=\"#\" unselectable=\"on\" onclick=\"Liferay.Popup.close(this);\" style=\"-moz-user-select: none;\"><span unselectable=\"on\" style=\"-moz-user-select: none;\">X</span></a>";
            logger.info("Script for object transperency generated::::");
            logger.info("sFormURI::::" + sFormURI);
            ReportParameters pReportParameters;
            String localeSpecificReportHeading = sFormURI.substring(sFormURI.lastIndexOf("/") + 1);
            logger.info("localeSpecificReportHeading::::" + localeSpecificReportHeading);
            // String javascript =
            // "var a = $(\"[name='productname']\").val();
            // $(\"[name='productname']\").attr(\"readonly\",\"readonly\");
            // $(\"[name='productname']\").after(\"<a href='#' name='a' >clickme</a>\");";
            sHtmlForm += "<script type=\"text/javascript\" src=\"" + parameterMap.get("ContextPath")[0] + "/js/portlet_js.js?\"></script>";
            sHtmlForm += "<style type=\"text/css\"> label.error { color: red; float: none; padding-left: 0.2em; vertical-align: top; } </style>";
            // end added code for datepicker format change
            sHtmlForm += "<script language=\"javascript\" type=\"text/javascript\">$(document).ready(function(){";
            for (int i = 0; i < pReportParamList.size(); i++)
            {
                if (pReportParamList.get(i).isRequired())
                {
                    sHtmlForm += " $('#" + pReportParamList.get(i).GetParameterName() + "').after('<em style=\"color:red\">&nbsp;*</em>');";
                }
            }
            sHtmlForm += " $('#ReportParemeterform').validate(); }); </script>";
            sHtmlForm += " <fieldset> ";
            sHtmlForm += " <div id=\"ReportParameterdiv\" > ";
            sHtmlForm += "<table  id=\"ReportParameterTable\" width=\"350\" align=\"center\" cellspacing=\"30\">";
            if (bOnlyReportFormat == false)
            {
                for (int i = 0; i < pReportParamList.size(); i++)
                {
                    if (!pReportParamList.get(i).GetParameterName().equals("ALEPO_DS_DriverClass")
                            && !pReportParamList.get(i).GetParameterName().equals("ALEPO_DS_DBURL")
                            && !pReportParamList.get(i).GetParameterName().equals("ALEPO_DS_USERID")
                            && !pReportParamList.get(i).GetParameterName().equals("ALEPO_DS_PASSWORD"))
                    {
                        // For each map element create a HTML input element.
                        // Populate the default value provided in the form with
                        // it.
                        pReportParameters = pReportParamList.get(i);
                        // if(pReportParameters.GetParameterName()!=null &&
                        // pReportParameters.GetParameterName().equals("__Locale")){
                        //
                        // }
                        // else
                        // {
                        sHtmlForm += " <tr> ";
                        sHtmlForm += " <td valign=\"top\" align=\"left\" style=\"width:25%\"> ";
                        if (!pReportParameters.GetParameterName().equalsIgnoreCase("CurrencySymbol")
                                && !pReportParameters.GetParameterName().equalsIgnoreCase("__Locale"))
                        {
                            sHtmlForm += "<span id='span" + pReportParameters.GetParameterName() + "'>";
                            sHtmlForm += localeProperties == null
                                    ? pReportParameters.GetParameterName()
                                    : (localeProperties.getProperty(pReportParameters.GetParameterName(), pReportParameters.GetParameterName()));
                            sHtmlForm += "</span>";
                            // sHtmlForm += ": ";
                        }
                        sHtmlForm += " </td> ";
                        sHtmlForm += " <td> ";
                        if (pReportParameters.GetDisplayType().equalsIgnoreCase("TextBox"))
                        {
                            if (!pReportParameters.GetParameterName().equalsIgnoreCase("CurrencySymbol"))
                            {
                                if (pReportParameters.GetParameterType() == IScalarParameterDefn.TYPE_DATE
                                        || pReportParameters.GetParameterType() == IScalarParameterDefn.TYPE_DATE_TIME)
                                {
                                    // Spit the calendar control.
                                    sHtmlForm += "<input type=\"text\" id=\"" + pReportParameters.GetParameterName() + "\" ";
                                    sHtmlForm += " name=\"" + pReportParameters.GetParameterName() + "\" ";
                                    // Set Todays date as default..
                                    java.util.Date date = new java.util.Date();
                                    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                                    sHtmlForm += " value=\"" + dateFormat.format(date) + "\" ";
                                    sHtmlForm += " style=\"width:2cm\" class='date' readOnly=true\">";
                                    sHtmlForm += "<br><br></td>";
                                }
                                else
                                {
                                    logger.info("pReportParameters.GetParameterType()::::" + pReportParameters.GetParameterType());
                                    if (pReportParameters.GetParameterType() == IScalarParameterDefn.TYPE_INTEGER)
                                    {
                                        sHtmlForm += "<input type=\"text\" id=\"" + pReportParameters.GetParameterName() + "\" class='"
                                                + (pReportParameters.isRequired() ? "required" : "") + "' style=\"width:2cm\" name=\""
                                                + pReportParameters.GetParameterName() + "\" " + "placeholder=\""
                                                + (pReportParameters.GetParameterType() == 6 ? "" : "") + "\" "
                                                + "onsubmit=\"return validateForm()\" ";
                                        sHtmlForm += " value=\""
                                                + (pReportParameters.GetParameterValue() == null ? "" : pReportParameters.GetParameterValue())
                                                + "\" onkeydown=\"this.value=this.value.replace(/\\D/,'')\"";
                                        // sHtmlForm += " value=\""+
                                        // (pReportParameters.GetParameterValue()==null?"":pReportParameters.GetParameterValue())+
                                        // "\"
                                        // onchange=\"if(isNaN(this.value)){this.value='';this.focus();return
                                        // (false);}\"";
                                        sHtmlForm += " /> ";
                                    }
                                    else
                                    {
                                        sHtmlForm += "<input type=\"text\" id=\"" + pReportParameters.GetParameterName() + "\" class='"
                                                + (pReportParameters.isRequired() ? "required" : "") + "' style=\"width:2cm\" name=\""
                                                + pReportParameters.GetParameterName() + "\" " + "placeholder=\""
                                                + (pReportParameters.GetParameterType() == 6 ? "" : "") + "\" "
                                                + "onsubmit=\"return validateForm()\" ";
                                        sHtmlForm += " value=\""
                                                + (pReportParameters.GetParameterValue() == null ? "" : pReportParameters.GetParameterValue())
                                                + "\" ";
                                        sHtmlForm += "/> ";
                                    }
                                    sHtmlForm += "<br><br></td> ";
                                }
                            }
                        }
                        else if (pReportParameters.GetParameterName().equalsIgnoreCase("__Locale"))
                        {
                            // A dropdown list needs to be rendered...
                            String loc = confMap.get("REPORT_LOCALE");
                            logger.info("loc::::" + loc);
                            sHtmlForm += "<input type=\"hidden\" name=\"" + pReportParameters.GetParameterName() + "\" value=\""
                                    + (language == null ? loc : language) + "\">";
                            // Parse the string and get the options and values..
                            logger.info("hidden *******" + sHtmlForm);
                            sHtmlForm += "</td>";
                        }
                        else if (pReportParameters.GetDisplayType().equalsIgnoreCase("DDL"))
                        {
                            // A dropdown list needs to be rendered...
                            String multipleOrSimple = ""; // empty string( "" ) read as
                            // 'simple'
                            if (pReportParameters.getScalarParamType().equals("multi-value"))
                            {
                                multipleOrSimple = "multiple";
                            }
                            sHtmlForm += "<select class='" + (pReportParameters.isRequired() ? "required" : "") + "' name=\""
                                    + pReportParameters.GetParameterName() + "\" id=\"" + pReportParameters.GetParameterName()
                                    + "\" style=\"width:5cm\" " + multipleOrSimple + "> ";
                            if (localeSpecificReportHeading.contains("datapass") && isAffiliate
                                    && (pReportParameters.GetParameterName().equals("Datapass")
                                            || pReportParameters.GetParameterName().equals("Template")))
                            {
                                String dataPassQuery = "SELECT PpCardTemplateName FROM prepaycardtemplate where cardType=4 and affiliateIndex="
                                        + affiliateIndex;
                                List<Object> templateObjList = CustomQueryLocalServiceUtil.queryResultSet(dataPassQuery, null, null, null, 100);
                                String selected = "";
                                if (!multipleOrSimple.equals("multiple"))
                                {
                                    sHtmlForm += "<option value=\"\">" + "" + "</option> ";
                                }
                                else
                                {
                                    selected = "selected=\"selected\"";
                                }
                                for (Object obj : templateObjList)
                                {
                                    String datapassObj = (String) obj;
                                    sHtmlForm += "<option " + selected + " value=\"" + datapassObj + "\">" + datapassObj + "</option> ";
                                    selected = "";
                                }
                            }
                            else
                            {
                                // Parse the string and get the options and values..
                                String sOptionString = pReportParameters.GetParameterValue();
                                String sOptionName = "";
                                String sOptionValue = "";
                                logger.info("DDL Options*******" + sOptionString);
                                StringTokenizer st = new StringTokenizer(sOptionString, ";");
                                String selected = "";
                                if (!multipleOrSimple.equals("multiple"))
                                {
                                    sHtmlForm += "<option value=\"" + sOptionValue + "\">" + "" + "</option> ";
                                }
                                else
                                {
                                    selected = "selected=\"selected\"";
                                }
                                while (st.hasMoreTokens())
                                {
                                    String keyValPair = st.nextToken();
                                    StringTokenizer stKvPair = new StringTokenizer(keyValPair, "=");
                                    if (stKvPair.hasMoreTokens())
                                    {
                                        sOptionName = stKvPair.nextToken();
                                        sOptionValue = stKvPair.nextToken();
                                        logger.info("DDL Option Pair*******" + "Value=" + sOptionValue + " Display=" + sOptionName);
                                        sHtmlForm += "<option " + selected + " value=\"" + sOptionValue + "\">" + sOptionName + "</option> ";
                                        selected = "";
                                    }
                                }
                            }
                            sHtmlForm += "</select> ";
                            sHtmlForm += "<br><br></td>";
                            // logger.info("DDL *******" + sHtmlForm);
                        }
                        // }
                        // sHtmlForm += "<br/><br/>";
                        // sHtmlForm += "</td></tr>";
                    }
                }
            }
            sHtmlForm += "</tr> ";
            sHtmlForm += " <tr> ";
            sHtmlForm += "  <td style=\"width:20%\"> ";
            sHtmlForm += localeProperties == null ? "Report Format: " : localeProperties.getProperty("Reporting-Format", "Report Format");
            sHtmlForm += " </td> ";
            sHtmlForm += "<td>";
            sHtmlForm += "  <INPUT TYPE=\"radio\" NAME=\"ReportFormat\" VALUE=\"html\" CHECKED> HTML &nbsp ";
            sHtmlForm += "  <INPUT TYPE=\"radio\" NAME=\"ReportFormat\" VALUE=\"pdf\"> PDF &nbsp";
            if (localeSpecificReportHeading.toString().toLowerCase().contains("detail")
                    || localeSpecificReportHeading.toString().toLowerCase().contains("promotionalofferratio"))
            {
                sHtmlForm += "<INPUT TYPE=\"radio\" NAME=\"ReportFormat\" VALUE=\"xls\"> Excel </br>";
            }
            // sHtmlForm +=
            // "<INPUT TYPE=\"radio\" NAME=\"ReportFormat\" VALUE=\"xls\"> XLS </br>";
            sHtmlForm += "</td>";
            sHtmlForm += "</tr>";
            // adding the code for sign Doller
            Map<String, String> objMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
            logger.debug("objectmap-----------------------" + objMap);
            logger.debug("flag-----------------------" + objMap.get("CurrencySymbol"));
            String CurrencySymbol = (String) objMap.get("CurrencyName");
            logger.debug("currencyName -----------------------" + CurrencySymbol);
            // end code
            sHtmlForm += "<tr>";
            sHtmlForm += "     <td style=\"display: none\">";
            sHtmlForm += "      <INPUT TYPE=\"hidden\" NAME=\"CurrencySymbol\" VALUE=\"" + CurrencySymbol + "\"/>";
            // sFormURI +="&CurrencySymbol1=";
            // sFormURI +=CurrencySymbol;
            // ///
            sHtmlForm += "    </td>";
            sHtmlForm += "    <td colspan=\"2\"> <br>";
            logger.info("language is null??" + (language == null));
            sHtmlForm += "<input type=\"button\" onclick=\"javascript: renderReport(this.form);\" value="
                    + ((language == null || language.equalsIgnoreCase("en")) ? "\"View\"" : localeProperties.getProperty("submit", "submit")) + ">";
            // sHtmlForm +=
            // "&nbsp;&nbsp;&nbsp;<input type=\"reset\" value="+((language==null ||
            // language.equalsIgnoreCase("en"))?"\"Reset\"":localeProperties.getProperty("reset","Reset"))+">";
            sHtmlForm += "    </td>";
            sHtmlForm += "</tr>";
            sHtmlForm += "</table><br />";
            sHtmlForm += "</div> ";
            sHtmlForm += "</fieldset> ";
            sHtmlForm += "<input type=\"hidden\" name=\"lastTab\" value=\"" + parameterMap.get("lastTab")[0] + "\">";
            sHtmlForm += "<input type=\"hidden\" name=\"report_name\" value=\"" + parameterMap.get("reportName")[0] + "\">";
            sHtmlForm += "</form></html>";
            // logger.info("html form printed === "+sHtmlForm);
            return sHtmlForm;
        }
        catch (Exception e)
        {
            logger.info("In Catch createHtml::::");
            e.printStackTrace();
            return null;
        }
    }


    private String[] toArray(String parameter)
    {
        String[] valueArray = {parameter};
        return valueArray;
    }
}