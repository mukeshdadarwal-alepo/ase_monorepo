package com.alepo.se.notification.utils;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The NotificationCSVGenerator class is responsible for generating CSV reports from
 * database query results. It allows for specifying the number of records to retrieve and
 * optionally setting the headers for the CSV file.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class NotificationCSVGenerator
{

    private final String query;
    private final Log _log = LogFactoryUtil.getLog(NotificationCSVGenerator.class);
    private final int count;
    private String[] headers;


    /**
     * Constructs a NotificationCSVGenerator with a specific query and count limit. This
     * constructor is used when the headers are not provided and will be determined at
     * runtime.
     *
     * @param query The SQL query used to fetch data for the report.
     * @param count The maximum number of records to include in the report.
     *
     * @AIGeneratedComment.
     */
    public NotificationCSVGenerator(String query, int count)
    {
        this.query = query;
        this.count = count;
        // generateReport();
    }


    /**
     * Constructs a NotificationCSVGenerator with a specific query, count limit, and
     * headers. This constructor is used when the headers for the CSV report are known and
     * provided.
     *
     * @param query The SQL query used to fetch data for the report.
     * @param count The maximum number of records to include in the report.
     * @param headers The headers to be used for the CSV columns.
     *
     * @AIGeneratedComment.
     */
    public NotificationCSVGenerator(String query, int count, String[] headers)
    {
        this.query = query;
        this.count = count;
        this.headers = headers.clone();
        // generateReport();
    }


    /**
     * Generates a report based on a predefined query and count. This report is generated
     * in CSV format with the headers specified during the object creation.
     *
     * @return A String representation of the CSV report.
     *
     * @AIGeneratedComment.
     */
    public String generateReport()
    {
        PrintWriter writer = null;
        String fileName = null;
        try
        {
            long fileId = CounterLocalServiceUtil.increment(NotificationCSVGenerator.class.getName());
            StringBuffer path = new StringBuffer(System.getProperty("java.io.tmpdir"));
            fileName = path.append("").append(fileId).append(".csv").toString();
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, count);
            Writer w = new OutputStreamWriter(new FileOutputStream(fileName), Charset.defaultCharset());
            writer = new PrintWriter(w);
            if (headers != null)
            {
                writer.append(StringUtils.join(headers, ','));
                writer.append("\n");
            }
            for (Object item : items)
            {
                Object obj = item;
                Object[] values = (Object[]) obj;
                if (headers != null && headers.length < values.length)
                {
                    throw new Exception("Header and Values lenght should be same");
                }
                writer.append(StringUtils.join(values, ','));
                writer.append("\n");
            }
        }
        catch (Exception e)
        {
            _log.error(e);
        }
        finally
        {
            try
            {
                if (writer != null)
                {
                    writer.close();
                }
            }
            catch (Exception ex)
            {
                _log.error("error in close io " + ex);
            }
        }
        return fileName;
    }
}
