/*
 * Alepo Copyright
 */
package com.alepo.se.utils.pojo;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.io.FileUtils;


/**
 * The class LogWriterVO provides information on the log error messages and redirects it
 * to the storage destination.
 */
public class LogWriterVO
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(LogWriterVO.class);
    /** The error code. */
    private String errorCode;
    /** The error message. */
    private String errorMessage;
    /** The parameter map. */
    private Map<String, String> parameterMap;
    /** The column list. */
    private String columnList;


    /**
     * Returns the column list.
     * 
     * @return the column list
     */
    public String getColumnList()
    {
        return columnList;
    }


    /**
     * Sets the column list.
     * 
     * @param columnList the new column list
     */
    public void setColumnList(String columnList)
    {
        this.columnList = columnList;
    }


    /**
     * Returns the error code.
     * 
     * @return the error code
     */
    public String getErrorCode()
    {
        return errorCode;
    }


    /**
     * Sets the error code.
     * 
     * @param errorCode the new error code
     */
    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }


    /**
     * Returns the parameter map.
     * 
     * @return the parameter map
     */
    public Map<String, String> getParameterMap()
    {
        return parameterMap;
    }


    /**
     * Sets the parameter map.
     * 
     * @param parameterMap the parameter map
     */
    public void setParameterMap(Map<String, String> parameterMap)
    {
        this.parameterMap = parameterMap;
    }


    /**
     * Sets the parameter map with array.
     * 
     * @param parametersMap the map
     */
    public void setParameterMapWithArray(Map<String, String[]> parametersMap)
    {
        parametersMap.remove("dataFile");
        Map<String, String> map = new HashMap<String, String>();
        for (Entry<String, String[]> entry : parametersMap.entrySet())
        {
            map.put(entry.getKey(), getFirstElementOfArray(entry.getValue()));
        }
        this.parameterMap = map;
    }


    /**
     * Returns the first element of array.
     * 
     * @param strArray the str array
     * @return the first element of array
     */
    public static String getFirstElementOfArray(String[] strArray)
    {
        if (strArray == null)
        {
            return null;
        }
        return strArray[0];
    }


    /**
     * Writes the log file.
     * 
     * @param listLogWriterVO the list log writer vo
     * @return the string
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public static String writeLogFile(List<LogWriterVO> listLogWriterVO) throws IOException
    {
        return writeLogFile(listLogWriterVO, false);
    }


    /**
     * Writes the log file.
     * 
     * @param listLogWriterVO the list log writer vo
     * @param skipErrorLogs the skip error logs
     * @return the string
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public static String writeLogFile(List<LogWriterVO> listLogWriterVO, boolean skipErrorLogs) throws IOException
    {
        if (listLogWriterVO != null && !listLogWriterVO.isEmpty())
        {
            String aseHome = System.getProperty("catalina.base");
            logger.debug("ase_home: " + aseHome);
            File dir = new File(aseHome + File.separator + "logs" + File.separator + "import");
            if (!dir.exists())
            {
                FileUtils.forceMkdir(dir);
            }
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy.HHmmss"));
            String completePath = aseHome + File.separator + "logs" + File.separator + "import" + File.separator + "ImportErrorLogs." + date
                    + ".logs";
            logger.debug("completepath: " + completePath);
            File filePath = new File(completePath);
            createFileIfNotExist(filePath);
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filePath), Charset.defaultCharset()));
            try
            {
                if (!skipErrorLogs)
                {
                    bw.write("following error(s) occured while importing data: \n");
                }
                for (LogWriterVO logWriterVO : listLogWriterVO)
                {
                    writeLog(logWriterVO, bw, skipErrorLogs);
                }
            }
            finally
            {
                closeWriter(bw);
            }
            return completePath;
        }
        return "error occurred in generating file.";
    }


    /**
     * Creates the file if it does not exist.
     *
     * @param file the file
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private static void createFileIfNotExist(File file) throws IOException
    {
        if (!file.exists())
        {
            boolean createNewFile = file.createNewFile();
            if (!createNewFile)
            {
                logger.debug("Failed to create folder @: " + file.getAbsolutePath());
            }
        }
    }


    /**
     * Closes the writer.
     *
     * @param bw the bw
     */
    private static void closeWriter(BufferedWriter bw)
    {
        if (bw != null)
        {
            try
            {
                bw.close();
            }
            catch (IOException e)
            {
                logger.error(e);
            }
        }
    }


    /**
     * Writes the log.
     *
     * @param logWriterVO the log writer vo
     * @param bw the bw
     * @param skipErrorLogs the skip error logs
     * @throws IOException Signals that an I/O exception has occurred.
     */
    private static void writeLog(LogWriterVO logWriterVO, BufferedWriter bw, boolean skipErrorLogs) throws IOException
    {
        if (logWriterVO.getParameterMap() == null || logWriterVO.getParameterMap().isEmpty())
        {
            if (skipErrorLogs)
            {
                bw.write(logWriterVO.getColumnList());
            }
            else
            {
                bw.write("errorCode: " + logWriterVO.getErrorCode() + " ,errorMessage=" + logWriterVO.getErrorMessage() + " ,importRow: "
                        + logWriterVO.getColumnList());
            }
        }
        else
        {
            if (skipErrorLogs)
            {
                bw.write(logWriterVO.getColumnList());
            }
            else
            {
                bw.write("errorCode: " + logWriterVO.getErrorCode() + " ,errorMessage=" + logWriterVO.getErrorMessage() + " ,parameters passed: "
                        + logWriterVO.getParameterMap() + " ,importRow: " + logWriterVO.getColumnList());
            }
        }
        bw.write("\n");
    }


    /**
     * Sets the error message.
     * 
     * @param errorMessage the new error message
     */
    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    /**
     * Returns the error message.
     * 
     * @return the error message
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }
}
