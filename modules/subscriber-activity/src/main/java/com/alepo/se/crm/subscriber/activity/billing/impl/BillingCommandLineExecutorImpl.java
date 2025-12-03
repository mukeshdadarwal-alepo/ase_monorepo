package com.alepo.se.crm.subscriber.activity.billing.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.subscriber.activity.billing.AbstractBillingExecutor;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.liferay.petra.string.StringPool;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * Implements billing command line execution functionality.
 *
 * This class extends AbstractBillingExecutor and provides specific implementations for
 * executing billing commands via command line interfaces. It is responsible for handling
 * all the steps involved in executing billing commands, from parameter preparation to
 * process invocation and response handling.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BillingCommandLineExecutorImpl extends AbstractBillingExecutor
{

    private static String billLocation = System.getenv("RBS_HOME") + "/rbsbill";


    /**
     * Constructor for BillingCommandLineExecutorImpl. This constructor initializes a new
     * instance of the BillingCommandLineExecutorImpl class.
     *
     * @AIGeneratedComment.
     */
    public BillingCommandLineExecutorImpl()
    {
        super(billLocation);
    }


    /**
     * Initiates the billing process with the given run parameters. This method is used to
     * start a new billing process, typically by invoking an external billing system or
     * script.
     *
     * @param runParams Parameters required to initiate the billing process.
     * @return A BillingResponse object containing the outcome of the initiated billing
     *         process.
     *
     * @AIGeneratedComment.
     */
    private BillingResponse spawnISPBill(String[] runParams)
    {
        String enableBilling = "1";
        Map<String, String> responseMap = null;
        enableBilling = ConfUtil.getInstance().getKeyValue("Billing", "EnableBilling", "admin.conf");
        if (StringUtils.isBlank(enableBilling))
        {
            enableBilling = "1";
        }
        if (enableBilling.equals(String.valueOf(1)))
        {
            Process process;
            int exitVal = -1;
            Map<String, String> responseVar = Collections.emptyMap();
            try
            {
                logger.info("Executing command " + StringUtils.join(runParams, " "));
                process = Runtime.getRuntime().exec(runParams);
                exitVal = process.waitFor();
                String statusMessage = getBillingResponse(process.getInputStream());
                responseMap = parseResponse(statusMessage);
                logger.info("Exiting value : " + exitVal);
                return new BillingResponse(exitVal, statusMessage, responseMap);
            }
            catch (IOException exception)
            {
                logger.error(exception);
                return new BillingResponse(-1, exception.getMessage(), responseVar);
            }
            catch (InterruptedException exception)
            {
                logger.error(exception);
                return new BillingResponse(-1, exception.getMessage(), responseVar);
            }
        }
        else
        {
            return new BillingResponse(0, "enableBilling Flag off", responseMap);
        }
    }


    /**
     * Parses the billing response status into a map of key-value pairs. This method takes
     * a response string, typically in the format of 'key=value' pairs, and parses it into
     * a map.
     *
     * @param statusString The response status string to parse.
     * @return A Map containing the parsed key-value pairs from the status string.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> parseResponse(String statusString)
    {
        return super.parseResponseFromStatusString(statusString);
    }


    /**
     * Retrieves the billing response from an InputStream. This method is responsible for
     * reading the billing response data from the stream and returning it as a string.
     *
     * @param inputStream The InputStream containing the billing response data.
     * @return A String representation of the billing response.
     *
     * @AIGeneratedComment.
     */
    private String getBillingResponse(InputStream inputStream)
    {
        try
        {
            String statusString = readInputStreamAsString(inputStream);
            logger.info("Billing Status Value : " + statusString);
            return statusString;
        }
        catch (IOException e)
        {
            logger.error(e.getMessage());
        }
        finally
        {
            closeStream(inputStream);
        }
        return StringPool.BLANK;
    }


    /**
     * Closes the provided InputStream. This method ensures that the InputStream is closed
     * to free up system resources.
     *
     * @param inputStream The InputStream to be closed.
     *
     * @AIGeneratedComment.
     */
    private void closeStream(InputStream inputStream)
    {
        if (inputStream != null)
        {
            try
            {
                inputStream.close();
            }
            catch (IOException exception)
            {
                logger.error(exception);
            }
        }
    }


    /**
     * Converts the contents of an InputStream into a String. This method reads all the
     * data from the input stream and converts it into a string representation.
     *
     * @param in The InputStream to be read and converted.
     * @return A String containing the data from the InputStream.
     * @throws IOException If an I/O error occurs while reading from the InputStream.
     *
     * @AIGeneratedComment.
     */
    public String readInputStreamAsString(InputStream in) throws IOException
    {
        BufferedInputStream bis = new BufferedInputStream(in);
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        int result = bis.read();
        while (result != -1)
        {
            byte b = (byte) result;
            buf.write(b);
            result = bis.read();
        }
        return buf.toString(Charset.defaultCharset().name());
    }


    /**
     * Executes the billing process for a given subscriber without refreshing the
     * subscriber's session. This method is typically used when the subscriber's session
     * state does not need to be updated during billing.
     *
     * @param subscriberId The unique identifier of the subscriber to be billed.
     * @param runParams Parameters required for the billing execution.
     * @return A BillingResponse object containing the outcome of the billing process.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams)
    {
        return spawnISPBill(runParams);
    }
}
