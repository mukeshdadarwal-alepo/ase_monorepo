package com.alepo.report.birt.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.portlet.PortletContext;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.eclipse.birt.report.engine.api.EXCELRenderOption;
import org.eclipse.birt.report.engine.api.EngineException;
import org.eclipse.birt.report.engine.api.HTMLRenderOption;
import org.eclipse.birt.report.engine.api.IGetParameterDefinitionTask;
import org.eclipse.birt.report.engine.api.IRunAndRenderTask;
import org.eclipse.birt.report.engine.api.IScalarParameterDefn;
import org.eclipse.birt.report.engine.api.PDFRenderOption;


public class ReportsCommonUtil
{

    protected final static Log logger = LogFactoryUtil.getLog(ReportsCommonUtil.class);


    public static String checkNull(Object obj)
    {
        String str = "";
        if (obj == null)
        {
            return str;
        }
        else
        {
            return obj.toString();
        }
    }


    public int parseQueryString(Map<String, String> pInputParamMap, String psQueryString)
    {
        String sParamString = null;
        String psDecodedQueryString = null;
        try
        {
            psDecodedQueryString = URLDecoder.decode(psQueryString, "UTF-8");
        }
        catch (Exception e)
        {
            psDecodedQueryString = psQueryString;
        }
        // Standard query string of format
        // ?Param1=Param1Val&Param2=Param2Val....
        if (psQueryString.startsWith("?"))
        {
            sParamString = psDecodedQueryString.substring(1);
        }
        else
            sParamString = psDecodedQueryString;
        StringTokenizer st = new StringTokenizer(sParamString, "&");
        String sParam;
        String sParamValue;
        int iEqualLoc;
        int iNumParams = 0;
        while (st.hasMoreTokens())
        {
            String s = st.nextToken();
            iEqualLoc = s.indexOf("=");
            if (iEqualLoc > 0)
            {
                sParam = s.substring(0, iEqualLoc);
                sParamValue = s.substring(iEqualLoc + 1);
                pInputParamMap.put(sParam, sParamValue);
                logger.info("Param: " + s + " Param Name: " + sParam + " Param Value: " + sParamValue + " ********");
            }
            iNumParams++;
        }
        return iNumParams;
    }


    public static void setPassedParametersAsDefaults(IGetParameterDefinitionTask ptaskParameterDefinition, List<ReportParameters> pReportParamList,
            Map<String, String[]> pInputParamMap)
    {
        // Iterate through the report parameter list. Check if the parameter
        // specified
        // has been passed, if yes, set its value through parameter definition
        // task.
        ReportParameters reportParameters = null;
        String sPassedParamValue;
        for (int i = 0; i < pReportParamList.size(); i++)
        {
            // Get the element from the list, get its name and see if it exists
            // in map
            // If yes, get its value and set it using the parameter definition
            // task
            reportParameters = pReportParamList.get(i);
            // Check if this exists in the map
            sPassedParamValue = pInputParamMap.get(reportParameters.GetParameterName())[0];
            if (sPassedParamValue != null)
            {
                logger.info("Setting default value of Param: " + reportParameters.GetParameterName() + " To Param Value: " + sPassedParamValue
                        + " ********");
                ptaskParameterDefinition.setParameterValue(reportParameters.GetParameterName(), sPassedParamValue);
            }
        }
    }


    public static String getType(IScalarParameterDefn scalar)
    {
        String sType = "No Value Set ";
        if (scalar.getDataType() == IScalarParameterDefn.TYPE_INTEGER)
        {
            sType = " Integer Type ";
        }
        else if (scalar.getDataType() == IScalarParameterDefn.TYPE_DATE)
        {
            sType = " Date Type ";
        }
        else if (scalar.getDataType() == IScalarParameterDefn.TYPE_DATE_TIME)
        {
            sType = " DateTime Type ";
        }
        else if (scalar.getDataType() == IScalarParameterDefn.TYPE_STRING)
        {
            sType = " String Type ";
        }
        return sType;
    }


    public static HashMap<String, String> getReportPrefix(String requestURI)
    {
        HashMap<String, String> map = new HashMap<String, String>();
        // Get the report Name. ITs the last parameter before a "/"
        int LastSlashLoc = requestURI.lastIndexOf("/");
        String reportPrefix = requestURI.substring(LastSlashLoc + 1);
        // Get the render type
        String renderType = "html";
        String bReportFormatReceieved = "0";
        // IF the last section is "html" or "pdf" its report type and previous
        // to that
        // is the report name, else this is the report name
        if ((reportPrefix.equalsIgnoreCase("html")) || (reportPrefix.equalsIgnoreCase("pdf")) || (reportPrefix.equalsIgnoreCase("xls")))
        {
            logger.info("Format Synthesized : " + reportPrefix);
            if ((reportPrefix.equalsIgnoreCase("pdf")))
            {
                renderType = "pdf";
            }
            else if ((reportPrefix.equalsIgnoreCase("xls")))
            {
                renderType = "xls";
            }
            // traverse one level back to get the report name.
            int SecondLastSlashLoc = requestURI.lastIndexOf("/", LastSlashLoc - 1);
            reportPrefix = requestURI.substring(SecondLastSlashLoc + 1, LastSlashLoc);
            logger.info("New Report prefix  : " + reportPrefix);
            // lastIndexOf(LastSlashLoc,"/");
            bReportFormatReceieved = "1";
        }
        reportPrefix = checkNull(reportPrefix).trim();
        map.put("reportPrefix", reportPrefix);
        map.put("renderType", renderType);
        map.put("bReportFormatReceieved", bReportFormatReceieved);
        return map;
    }


    public void setRenderType(String renderType, String sPromptHtml, String reportPrefix, IRunAndRenderTask task, RenderRequest req,
            RenderResponse resp, PortletContext pc) throws IOException, EngineException
    {
        if (sPromptHtml == null)
        {
            // set render output options
            if (renderType.equalsIgnoreCase("html"))
            {
                HTMLRenderOption options = new HTMLRenderOption();
                options.setOutputFormat(HTMLRenderOption.OUTPUT_FORMAT_HTML);
                options.setOutputStream(resp.getPortletOutputStream());
                options.setBaseImageURL(req.getContextPath() + "/images");
                options.setImageDirectory(pc.getRealPath("/images"));
                task.setRenderOption(options);
                // run report
                task.run();
                task.close();
            }
            else if (renderType.equalsIgnoreCase("pdf"))
            {
                java.util.Date todayDateTime = new java.util.Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd-HHmmss");
                String sTodaysDateTime = sdf.format(todayDateTime);
                PDFRenderOption pdfOptions = new PDFRenderOption();
                pdfOptions.setOutputFormat(PDFRenderOption.OUTPUT_FORMAT_PDF);
                String sOutputFileName = pc.getRealPath("/pdfs") + "/" + reportPrefix + "_" + sTodaysDateTime + ".pdf";;
                String sRelativePath = req.getContextPath() + "/pdfs/" + reportPrefix + "_" + sTodaysDateTime + ".pdf";
                logger.info("PDF file loc : " + sOutputFileName + " PDF relative loc : " + sRelativePath);
                pdfOptions.setOutputFileName(sOutputFileName);
                String sOutputBuffer = "<object data=\"" + sRelativePath + "\"" + " width=\"100%\" height=\"700\" type=\"application/pdf\">"
                        + " <a href=\"" + sRelativePath + "\">View PDF</a></object>";
                // "/reports/generated/TotalUsageReport.pdf
                logger.info("Output Buffer: " + sOutputBuffer);
                task.setRenderOption(pdfOptions);
                // run report
                task.run();
                task.close();
                // Render the
                byte[] byteArray = sOutputBuffer.getBytes(Charset.defaultCharset());
                resp.getPortletOutputStream().write(byteArray);
            }
            else if (renderType.equalsIgnoreCase("xls"))
            {
                EXCELRenderOption xlsOptions = new EXCELRenderOption();
                xlsOptions.setOutputFormat("xls");
                java.util.Date todayDateTime = new java.util.Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd-HHmmss");
                String sTodaysDateTime = sdf.format(todayDateTime);
                String sOutputFileName = pc.getRealPath("/xlss") + "/" + reportPrefix + "_" + sTodaysDateTime + ".xls";;
                String sRelativePath = req.getContextPath() + "/xlss/" + reportPrefix + "_" + sTodaysDateTime + ".xls";
                logger.info("XLS file loc : " + sOutputFileName + " XLS relative loc : " + sRelativePath);
                xlsOptions.setOutputFileName(sOutputFileName);
                String sOutputBuffer = "<object data=\"" + sRelativePath + "\"" + " width=\"100%\" height=\"700\" type=\"application/vnd.ms-excel\">"
                        + " <a href=\"" + sRelativePath + "\">View XLS</a></object>";
                logger.info("Output Buffer: " + sOutputBuffer);
                // Set all the options in the task
                task.setRenderOption(xlsOptions);
                // run report
                task.run();
                task.close();
                // Render the
                byte[] byteArray = sOutputBuffer.getBytes("UTF-8");
                resp.getPortletOutputStream().write(byteArray);
            }
        }
        else
        {
            // Prompt for Parameters....
            // Render the
            task.close();
            byte[] byteArray = sPromptHtml.getBytes(Charset.forName("UTF-8"));
            resp.getPortletOutputStream().write(byteArray);
        }
    }


    public ReportParameters setReportParameters(int paramType, String paramValue, String paramName)
    {
        ReportParameters reportParameter = new ReportParameters();
        reportParameter.SetParameterType(paramType);
        reportParameter.SetParameterValue(paramValue);
        reportParameter.SetParameterName(paramName);
        return reportParameter;
    }
}
