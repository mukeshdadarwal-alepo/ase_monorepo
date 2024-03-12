/*
 * Alepo Copyright
 */
package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.eclipse.birt.report.engine.api.IReportEngine;
import org.eclipse.birt.report.engine.api.IReportRunnable;
import org.eclipse.birt.report.engine.api.IRunAndRenderTask;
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
    private static String invoiceType = Objects.requireNonNullElse(ConfUtil.getInstance().getKeyValue("BirtReport", "InvoiceType", ""), "pdf");


    /**
     * Instantiates a new report util.
     */
    private ReportUtil()
    {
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
        String queryString = "ReportFormat=" + invoiceType + "&CurrencySymbol=Dollar";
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
            Map<String, String> params = Arrays.stream(tempQueryStringBuffer.toString().split("&")).map(pair -> pair.split("="))
                    .collect(Collectors.toMap(pair -> pair[0], pair -> pair.length > 1 ? pair[1] : ""));
            // Iterate through the map and set parameter values
            for (Map.Entry<String, String> entry : params.entrySet())
            {
                if (entry.getKey().equalsIgnoreCase("paymentnumber"))
                {
                    task.setParameterValue(entry.getKey(), GetterUtil.getInteger(entry.getValue()));
                }
                else
                {
                    task.setParameterValue(entry.getKey(), entry.getValue());
                }
            }
            PDFRenderOption pdfOptions = new PDFRenderOption();
            pdfOptions.setOutputFormat(invoiceType);
            String reportPath = ctx.getValue("outputfileName").toString();
            String sOutputFileName = ctx.getValue("outputfilePath").toString() + reportPath;
            sOutputFileName = verifyFileExtension(sOutputFileName);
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


    private String verifyFileExtension(String filename)
    {
        if (filename == null || filename.endsWith(invoiceType))
        {
            return filename; // Return the original filename if it's null or doesn't end
                             // with .pdf
        }
        return filename.substring(0, filename.lastIndexOf(".pdf")) + "." + invoiceType;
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
