/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing.impl;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.se.crm.subscriber.activity.billing.AbstractBillingExecutor;
import com.alepo.se.crm.subscriber.activity.billing.BillingResponse;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class BillingCommandLineExecutorImpl contains the utility methods to perform the basic billing functions and execute them.
 */
public class BillingCommandLineExecutorImpl extends AbstractBillingExecutor
{

    /** The bill location. */
    private static String billLocation = System.getenv("RBS_HOME") + "/rbsbill";

    /**
     * Instantiates a new billing command line executor impl.
     */
    public BillingCommandLineExecutorImpl()
    {
        super(billLocation);
    }


    /**
     * Spawns the isp bill.
     *
     * @param runParams the run params
     * @return the billing response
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
     * Parses the response.
     *
     * @param statusString the status string
     * @return the map
     */
    private Map<String, String> parseResponse(String statusString)
    {
        return super.parseResponseFromStatusString(statusString);
    }


    /**
     * Returns the billing response.
     *
     * @param inputStream the input stream
     * @return the billing response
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
     * Closes the stream.
     *
     * @param inputStream the input stream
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
     * Reads the input stream as string.
     *
     * @param in the in
     * @return the string
     * @throws IOException Signals that an I/O exception has occurred.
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


    /* (non-Javadoc)
     * @see com.alepo.billing.AbstractBillingExecutor#executeBillingWithoutRefresh(java.lang.String, java.lang.String[])
     */
    @Override
    protected BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams)
    {
        return spawnISPBill(runParams);
    }
}
