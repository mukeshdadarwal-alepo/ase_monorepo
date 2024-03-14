/*
 * Alepo Copyright
 */
package com.alepo.report.birt.portlet;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.eclipse.birt.report.engine.api.IRunAndRenderTask;
import org.eclipse.birt.report.engine.api.IScalarParameterDefn;


// TODO: Auto-generated Javadoc
/**
 * The class ReportCommonUtil contains the utility methods to set and manage the report
 * parameters.
 */
public class ReportCommonUtil
{

    /** The Constant logger. */
    protected final static Log logger = LogFactoryUtil.getLog(ReportCommonUtil.class);
    private static ReportCommonUtil instance = new ReportCommonUtil();


    public static ReportCommonUtil getInstance()
    {
        return instance;
    }


    /**
     * Returns the type.
     * 
     * @param scalar the scalar
     * @return the type
     */
    public static String getType(IScalarParameterDefn scalar)
    {
        String sType = "No Value Set ";
        if (scalar.getDataType() == 6)
            sType = " Integer Type ";
        else if (scalar.getDataType() == 7)
            sType = " Date Type ";
        else if (scalar.getDataType() == 4)
            sType = " DateTime Type ";
        else if (scalar.getDataType() == 1)
        {
            sType = " String Type ";
        }
        return sType;
    }


    /**
     * Returns the report prefix.
     * 
     * @param requestURI the request uri
     * @return the report prefix
     */
    public static HashMap<String, String> getReportPrefix(String requestURI)
    {
        HashMap<String, String> map = new HashMap<String, String>();
        int LastSlashLoc = requestURI.lastIndexOf("/");
        String reportPrefix = requestURI.substring(LastSlashLoc + 1);
        String renderType = "html";
        String bReportFormatReceieved = "0";
        if ((reportPrefix.equalsIgnoreCase("html")) || (reportPrefix.equalsIgnoreCase("pdf")) || (reportPrefix.equalsIgnoreCase("xls")))
        {
            logger.trace("Format Synthesized : " + reportPrefix);
            if (reportPrefix.equalsIgnoreCase("pdf"))
                renderType = "pdf";
            else if (reportPrefix.equalsIgnoreCase("xls"))
            {
                renderType = "xls";
            }
            int SecondLastSlashLoc = requestURI.lastIndexOf("/", LastSlashLoc - 1);
            reportPrefix = requestURI.substring(SecondLastSlashLoc + 1, LastSlashLoc);
            logger.trace("New Report prefix  : " + reportPrefix);
            bReportFormatReceieved = "1";
        }
        map.put("reportPrefix", StringUtils.trimToEmpty(reportPrefix));
        map.put("renderType", renderType);
        map.put("bReportFormatReceieved", bReportFormatReceieved);
        return map;
    }
}
