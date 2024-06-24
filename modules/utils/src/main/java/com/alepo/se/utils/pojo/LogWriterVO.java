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
 * The LogWriterVO class represents a value object for holding log entry information. It
 * encapsulates details such as error codes, error messages, and parameter maps that are
 * used during the process of writing logs to a file.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LogWriterVO
{

    private static Log logger = LogFactoryUtil.getLog(LogWriterVO.class);
    private String errorCode;
    private String errorMessage;
    private Map<String, String> parameterMap;
    private String columnList;


    /**
     * Retrieves the list of columns currently stored in this instance, represented as a
     * comma-separated string.
     *
     * @return The comma-separated string representing the list of columns, or null if no
     *         column list is set.
     *
     * @AIGeneratedComment.
     */
    public String getColumnList()
    {
        return columnList;
    }


    /**
     * Sets the list of columns for this instance, represented as a comma-separated
     * string.
     *
     * @param columnList The comma-separated string representing the list of columns to be
     *            set.
     *
     * @AIGeneratedComment.
     */
    public void setColumnList(String columnList)
    {
        this.columnList = columnList;
    }


    /**
     * Retrieves the error code currently stored in this instance.
     *
     * @return The error code string or null if no error code is set.
     *
     * @AIGeneratedComment.
     */
    public String getErrorCode()
    {
        return errorCode;
    }


    /**
     * Sets the error code for this instance.
     *
     * @param errorCode The error code as a string to be set.
     *
     * @AIGeneratedComment.
     */
    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }


    /**
     * Retrieves the current map of parameters, with each key mapping to a single string
     * value.
     *
     * @return The current parameter map.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getParameterMap()
    {
        return parameterMap;
    }


    /**
     * Sets the map of parameters where each key is associated with a single string value.
     *
     * @param parameterMap The map of parameters to set, with each key mapping to a single
     *            String value.
     *
     * @AIGeneratedComment.
     */
    public void setParameterMap(Map<String, String> parameterMap)
    {
        this.parameterMap = parameterMap;
    }


    /**
     * Sets the map of parameters where each key is associated with an array of strings.
     *
     * @param parametersMap The map of parameters to set, with each key mapping to a
     *            String array.
     *
     * @AIGeneratedComment.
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
     * Retrieves the first element from an array of strings if the array is not empty,
     * otherwise returns null.
     *
     * @param strArray The array of strings to retrieve the first element from.
     * @return The first string element of the array, or null if the array is empty.
     *
     * @AIGeneratedComment.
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
     * Writes log entries from a list of LogWriterVO objects to a log file and returns the
     * path of the log file.
     *
     * @param listLogWriterVO The list of LogWriterVO objects to write to the log file.
     * @return The file path of the created log file.
     * @throws IOException If an I/O error occurs during writing to the log file.
     *
     * @AIGeneratedComment.
     */
    public static String writeLogFile(List<LogWriterVO> listLogWriterVO) throws IOException
    {
        return writeLogFile(listLogWriterVO, false);
    }


    /**
     * Writes log entries from a list of LogWriterVO objects to a log file. Can optionally
     * skip writing error logs. Returns the path of the written log file.
     *
     * @param listLogWriterVO The list of LogWriterVO objects containing log information.
     * @param skipErrorLogs If true, error logs are not written to the log file.
     * @return The file path of the created log file.
     * @throws IOException If an I/O error occurs during writing to the log file.
     *
     * @AIGeneratedComment.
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
     * Ensures that a file exists on the filesystem. If the file does not exist, it is
     * created.
     *
     * @param file The File object representing the file to check or create.
     * @throws IOException If an I/O error occurs while creating the file.
     *
     * @AIGeneratedComment.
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
     * Closes the provided BufferedWriter.
     *
     * @param bw The BufferedWriter to close.
     *
     * @AIGeneratedComment.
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
     * Writes log information from the provided LogWriterVO object to the given
     * BufferedWriter. Can optionally skip writing logs marked as error logs based on the
     * skipErrorLogs parameter.
     *
     * @param logWriterVO The LogWriterVO object containing log information to write.
     * @param bw The BufferedWriter to write the log information to.
     * @param skipErrorLogs If true, error logs are not written to the BufferedWriter.
     * @throws IOException If an I/O error occurs while writing the log.
     *
     * @AIGeneratedComment.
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
     * Sets the error message for this instance.
     *
     * @param errorMessage The error message string to be set.
     *
     * @AIGeneratedComment.
     */
    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    /**
     * Retrieves the error message currently stored in this instance.
     *
     * @return The error message string or null if no error message is set.
     *
     * @AIGeneratedComment.
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }
}
