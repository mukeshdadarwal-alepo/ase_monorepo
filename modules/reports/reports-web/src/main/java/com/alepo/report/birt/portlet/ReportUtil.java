/*
 * Alepo Copyright
 */
package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.security.EncryptDecrypt;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.eclipse.birt.report.engine.api.IGetParameterDefinitionTask;
import org.eclipse.birt.report.engine.api.IParameterDefnBase;
import org.eclipse.birt.report.engine.api.IParameterGroupDefn;
import org.eclipse.birt.report.engine.api.IParameterSelectionChoice;
import org.eclipse.birt.report.engine.api.IReportEngine;
import org.eclipse.birt.report.engine.api.IReportRunnable;
import org.eclipse.birt.report.engine.api.IRunAndRenderTask;
import org.eclipse.birt.report.engine.api.IScalarParameterDefn;
import org.eclipse.birt.report.engine.api.PDFRenderOption;


// TODO: Auto-generated Javadoc
/**
 * The class ReportUtil contains the utility methods to manage the report parameters and
 * generate reports.
 */
public final class ReportUtil
{

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(ReportUtil.class);
    /** The report util. */
    private ReportCommonUtil reportUtil = new ReportCommonUtil();
    /** The catalina home. */
    private static String CATALINA_HOME = System.getProperty("catalina.base");


    /**
     * Instantiates a new report util.
     */
    private ReportUtil()
    {
    }


    /**
     * Handles the parameters.
     * 
     * @param psQueryString the ps query string
     * @param pdesign the pdesign
     * @param pRunAndRenderTask the run and render task
     * @param bReportFormatReceieved the b report format receieved
     * @param pasReportFormat the pas report format
     * @param reportPrefix the report prefix
     * @param CATALINA_HOME the catalina home
     * @return the string
     */
    private void handleParameters(String psQueryString, IReportRunnable pdesign, IRunAndRenderTask pRunAndRenderTask, boolean bReportFormatReceieved,
            String[] pasReportFormat, String reportPrefix, String CATALINA_HOME)
    {
        IGetParameterDefinitionTask taskParameterDefinition = ReportBirtEngine.getBirtEngine().createGetParameterDefinitionTask(pdesign);
        Collection params = taskParameterDefinition.getParameterDefns(true);
        String heading = "heading";
        logger.trace("Firing Form Heading Is::::" + heading);
        int iNumParameters = 0;
        List<ReportParameters> reportParamList = new ArrayList<ReportParameters>();
        // List<ReportParameters> promptParamList = new ArrayList<ReportParameters>();
        Iterator iter = params.iterator();
        while (iter.hasNext())
        {
            IParameterDefnBase param = (IParameterDefnBase) iter.next();
            if ((param instanceof IParameterGroupDefn))
            {
                IParameterGroupDefn group = (IParameterGroupDefn) param;
                logger.trace("Parameter Group: " + group.getName());
                Iterator i2 = group.getContents().iterator();
                while (i2.hasNext())
                {
                    IScalarParameterDefn scalar = (IScalarParameterDefn) i2.next();
                    logger.trace("\t " + scalar.getName());
                    logger.debug("TESTING = " + scalar.getControlType());
                }
            }
            else
            {
                IScalarParameterDefn scalar = (IScalarParameterDefn) param;
                Object value = taskParameterDefinition.getDefaultValue(param);
                if (param.getName().equals("ALEPO_DS_DriverClass"))
                {
                    value = PropsUtil.get("jdbc.default.driverClassName");
                    taskParameterDefinition.setParameterValue(param.getName(), value);
                }
                else if (param.getName().equals("ALEPO_DS_DBURL"))
                {
                    value = PropsUtil.get("jdbc.default.url");
                    taskParameterDefinition.setParameterValue(param.getName(), value);
                }
                else if (param.getName().equals("ALEPO_DS_USERID"))
                {
                    value = PropsUtil.get("jdbc.default.username");
                    taskParameterDefinition.setParameterValue(param.getName(), value);
                }
                else if (param.getName().equals("ALEPO_DS_PASSWORD"))
                {
                    String password = EncryptDecrypt.getInstance().decryptedText(PropsUtil.get("jdbc.default.password"));
                    value = password;
                    taskParameterDefinition.setParameterValue(param.getName(), password);
                }
                logger.trace(param.getName() + " param.getName()  " + taskParameterDefinition.getParameterValue(param.getName()));
                String sDisplayType = "TextBox";
                StringBuffer sDDLOptionsBuf = new StringBuffer();
                String sType = ReportCommonUtil.getType(scalar);
                Iterator sliter;
                if (scalar.getControlType() == 1)
                {
                    sDisplayType = "DDL";
                    System.out.println("Param in  LIST BOX:" + param.getName());
                    Collection selectionList = taskParameterDefinition.getSelectionList(param.getName());
                    logger.trace("List Box Is Getting Formed ::::");
                    if (selectionList != null)
                    {
                        for (sliter = selectionList.iterator(); sliter.hasNext();)
                        {
                            IParameterSelectionChoice selectionItem = (IParameterSelectionChoice) sliter.next();
                            sDDLOptionsBuf.append(selectionItem.getLabel());
                            sDDLOptionsBuf.append("=");
                            sDDLOptionsBuf.append(selectionItem.getValue());
                        }
                    }
                }
                logger.trace("Scalar Params" + param + " Value: " + value + " Type:" + sType);
                ReportParameters reportParameters = new ReportParameters();
                reportParameters.setParameterType(scalar.getDataType());
                if (sDisplayType.equalsIgnoreCase("TextBox"))
                    reportParameters.setParameterValue(value == null ? null : value.toString());
                else
                {
                    reportParameters.setParameterValue(sDDLOptionsBuf.toString());
                }
                reportParameters.setParameterName(param.getName());
                reportParameters.setDisplayType(sDisplayType);
                reportParamList.add(reportParameters);
                logger.trace("reportParameters.GetParameterName()" + reportParameters.getParameterName() + " Value: "
                        + reportParameters.getParameterValue() + " Type:" + reportParameters.getParameterType());
                iNumParameters++;
            }
        }
        Map InputParamMap = new TreeMap();
        if (iNumParameters > 0)
        {
            logger.trace("Need to Handle " + iNumParameters + " Report Parameters *******");
            if (StringUtils.isEmpty(psQueryString))
            {
                logger.trace("Query string not receieved... : ");
            }
            else
            {
                this.reportUtil.parseQueryString(InputParamMap, psQueryString);
                ReportCommonUtil.getInstance().setPassedParametersAsDefaults(pRunAndRenderTask, reportParamList, InputParamMap);
                logger.trace("In HandleParameters, bReportFormatReceieved::::" + bReportFormatReceieved);
                if (!bReportFormatReceieved)
                {
                    logger.trace("Report Format not received... : ");
                    pasReportFormat[0] = ((String) InputParamMap.get("ReportFormat"));
                }
                for (int i = 0; i < reportParamList.size(); i++)
                {
                    String sParamValue = null;
                    sParamValue = (String) InputParamMap.get(((ReportParameters) reportParamList.get(i)).getParameterName());
                    if (((ReportParameters) reportParamList.get(i)).getParameterName().equalsIgnoreCase("ALEPO_DS_PASSWORD"))
                    {
                        sParamValue = String.valueOf(EncryptDecrypt.getInstance().decryptedText(sParamValue));
                    }
                    logger.trace("==unformatted sParamValue====" + sParamValue + "====="
                            + ((ReportParameters) reportParamList.get(i)).getParameterName() + "=====");
                    /*
                     * if (StringUtils.isEmpty(sParamValue)) {
                     * promptParamList.add(reportParamList.get(i)); } else {
                     */
                    String sModifiedParamValue = "None";
                    Object setValue = null;
                    if (((ReportParameters) reportParamList.get(i)).getParameterType() == 7)
                    {
                        sParamValue = sParamValue.replace("/", "-");
                        logger.trace("==formatted sParamValue date ====" + sParamValue);
                        int lastDashLoc = sParamValue.lastIndexOf("-");
                        int FirstDashLoc = sParamValue.indexOf("-");
                        if (FirstDashLoc > 2)
                        {
                            sModifiedParamValue = sParamValue;
                        }
                        else
                        {
                            sModifiedParamValue = sParamValue.substring(lastDashLoc + 1);
                            sModifiedParamValue = sModifiedParamValue + "-";
                            if (lastDashLoc - FirstDashLoc == 2)
                                sModifiedParamValue = sModifiedParamValue + "0";
                            logger.trace("===sParamValue====" + sParamValue);
                            sModifiedParamValue = sModifiedParamValue + sParamValue.substring(FirstDashLoc + 1, lastDashLoc);
                            sModifiedParamValue = sModifiedParamValue + "-";
                            if (FirstDashLoc == 1)
                                sModifiedParamValue = sModifiedParamValue + "0";
                            sModifiedParamValue = sModifiedParamValue + sParamValue.substring(0, FirstDashLoc);
                        }
                        logger.trace("Setting value of Date: " + ((ReportParameters) reportParamList.get(i)).getParameterName() + " To : "
                                + sParamValue + "Modified:" + sModifiedParamValue + " *******" + pRunAndRenderTask);
                        java.sql.Date date = java.sql.Date.valueOf(sModifiedParamValue);
                        if (((ReportParameters) reportParamList.get(i)).getParameterName().equalsIgnoreCase("ReportEndDate"))
                        {
                            date.setTime(date.getTime() + 86400000L);
                        }
                        logger.trace("Date after setting time:" + date.toString());
                        setValue = date;
                    }
                    else
                    {
                        setValue = sParamValue;
                    }
                    logger.trace("Setting value of : " + ((ReportParameters) reportParamList.get(i)).getParameterName() + " To : " + sParamValue
                            + "Modified:" + sModifiedParamValue + " *******" + pRunAndRenderTask);
                    pRunAndRenderTask.setParameterValue(((ReportParameters) reportParamList.get(i)).getParameterName(), setValue);
                    logger.trace("Value Set OK **** ");
                }
                /* } */
            }
        }
        else if (!bReportFormatReceieved)
        {
            if (StringUtils.isNotBlank(psQueryString))
            {
                logger.trace("No form parameters, no format received, query string received... : ");
                this.reportUtil.parseQueryString(InputParamMap, psQueryString);
                ReportCommonUtil.getInstance().setPassedParametersAsDefaults(pRunAndRenderTask, reportParamList, InputParamMap);
                pasReportFormat[0] = ((String) InputParamMap.get("ReportFormat"));
            }
            else
            {
                logger.trace("No form parameters, no format received, no query string... : ");
                pasReportFormat[0] = null;
            }
        }
        taskParameterDefinition.close();
    }


    /**
     * Generates the report.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException
     */
    public void generateReport(DelegateContext ctx) throws AlepoCustomException
    {
        logger.trace("jdbc.default.driverClassName" + PropsUtil.get("jdbc.default.driverClassName"));
        if (!ctx.containsKey("design-file"))
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, "Design file not given in context!");
        }
        String reportPrefix = ctx.getValue("design-file").toString();
        String queryString = "ReportFormat=pdf&CurrencySymbol=Dollar";
        if (ctx.containsKey("language") && StringUtils.isNotBlank(ctx.getStringValue("language")))
        {
            Map<String, String> paramPreferredLanguageLocale = ConfUtil.getConfiguration("admin", "", "PreferredLanguageLocale");
            String preferredlanguageLocale = paramPreferredLanguageLocale.get(ctx.getStringValue("language"));
            if (StringUtils.isNotBlank(preferredlanguageLocale))
            {
                logger.info(" user's preferred language locale : " + preferredlanguageLocale);
                queryString = queryString + "&__locale=" + preferredlanguageLocale;
                queryString = queryString + "&__Locale=" + preferredlanguageLocale;
            }
            else
            {
                logger.info(
                        " default locale [en_US] will be used as the preferred labguage is not configurred in system paremeter [PreferredLanguageLocale] ");
                queryString = queryString + "&__locale=en_US";
                queryString = queryString + "&__Locale=en_US";
            }
        }
        else
        {
            logger.info(" language is not present in context ");
            queryString = queryString + "&__locale=en_US";
            queryString = queryString + "&__Locale=en_US";
        }
        String requestURI = "/group/admin/" + reportPrefix;
        HashMap<String, String> map = ReportCommonUtil.getReportPrefix(requestURI);
        String RenderType = (String) map.get("renderType");
        String reportDesignPath = ctx.getValue("design-file").toString();
        logger.trace("ReportFile Synthesized : " + reportDesignPath + " Render Type: " + RenderType);
        IReportEngine birtReportEngine = ReportBirtEngine.getBirtEngine();
        String sConfigParams = ReportBirtEngine.getAllReportPropertyAsQueryString();
        if (StringUtils.isNotBlank(sConfigParams))
        {
            logger.trace("sConfigParams : " + sConfigParams);
            queryString = queryString + "&" + sConfigParams;
        }
        File designFile = new File(ctx.getValue("design-file").toString());
        if (!designFile.exists())
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, "Specified report design-file does not exist");
        }
        // Checking if all system configuration are set
        try
        {
            logger.trace("Report file path after mapping databse vender : " + reportDesignPath);
            /**
             * PDF generation logic starts
             */
            String reportDesignFile = reportDesignPath;
            IReportRunnable design = birtReportEngine.openReportDesign(reportDesignFile);
            logger.trace("The user index is=> report template file for this operation is =>" + reportDesignFile);
            IRunAndRenderTask task = birtReportEngine.createRunAndRenderTask(design);
            StringBuffer tempQueryStringBuffer = new StringBuffer();
            String[] asReportFormat = new String[1];
            tempQueryStringBuffer.append(queryString);
            Map<String, Object> contextMap = ctx.getKeyparamMap();
            Set<Map.Entry<String, Object>> contextValues = contextMap.entrySet();
            Iterator<Map.Entry<String, Object>> contextIterator = contextValues.iterator();
            while (contextIterator.hasNext())
            {
                Map.Entry<String, Object> contextEntry = contextIterator.next();
                tempQueryStringBuffer.append("&");
                tempQueryStringBuffer.append(contextEntry.getKey());
                tempQueryStringBuffer.append("=");
                tempQueryStringBuffer.append(contextEntry.getValue());
            }
            logger.trace("tempQueryString =>" + tempQueryStringBuffer.toString());
            // handleParameters(tempQueryStringBuffer.toString(), design, task, false,
            // asReportFormat, "", CATALINA_HOME);
            Map<String, String> params = Arrays.stream(tempQueryStringBuffer.toString().split("&")).map(pair -> pair.split("="))
                    .collect(Collectors.toMap(pair -> pair[0], pair -> pair.length > 1 ? pair[1] : ""));
            // Iterate through the map and set parameter values
            for (Map.Entry<String, String> entry : params.entrySet())
            {
                task.setParameterValue(entry.getKey(), entry.getValue());
            }
            PDFRenderOption pdfOptions = new PDFRenderOption();
            pdfOptions.setOutputFormat("pdf");
            String reportPath = ctx.getValue("outputfileName").toString();
            String sOutputFileName = ctx.getValue("outputfilePath").toString() + reportPath;
            String sRelativePath = ctx.getValue("outputfilePath").toString() + reportPath;
            ctx.setValue("pdfFile", sOutputFileName);
            logger.trace("PDF file loc : " + sOutputFileName + " PDF relative loc : " + sRelativePath);
            pdfOptions.setOutputFileName(sOutputFileName);
            task.setRenderOption(pdfOptions);
            task.run();
            task.close();
            verifyGeneratedFile(sOutputFileName);
        }
        catch (AlepoCustomException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger.info(e);
        }
        catch (Throwable e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
    }


    private void verifyGeneratedFile(String sOutputFileName) throws AlepoCustomException
    {
        File pdfFilePath = new File(sOutputFileName);
        if (!pdfFilePath.exists() || pdfFilePath.length() <= 0)
        {
            boolean deleted = pdfFilePath.delete();
            logger.info("PDF file deleted : " + deleted);
            throw new AlepoCustomException(AdminErrorCodes.KEY_ZERO_SIZE_PDF_GENERATED, sOutputFileName);
        }
    }


    public static ReportUtil getInstance()
    {
        return new ReportUtil();
    }
}
