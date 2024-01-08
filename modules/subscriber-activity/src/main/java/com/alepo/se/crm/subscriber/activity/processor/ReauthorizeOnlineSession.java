/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

import org.apache.commons.lang.StringUtils;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import sun.misc.BASE64Encoder;


// TODO: Auto-generated Javadoc
/**
 * The class ReauthorizeOnlineSession is used to reauthorize subscribers online sessions.
 */
public class ReauthorizeOnlineSession extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ReauthorizeOnlineSession.class);
    private static ExecutorService executor = Executors.newSingleThreadExecutor(new ReauthorizeSessionAsyncThreadFactory());

    /**
     * Instantiates a new processor.
     *
     * @throws Exception the exception
     */
    public ReauthorizeOnlineSession() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            ReauthorizeSessionAsync execturorThread = new ReauthorizeSessionAsync(ctx);
            executor.execute(execturorThread);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (RuntimeException ex)
        {
            logger.error(ex);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
        }
        return response;
    }


    private DelegateResponse processAuthorization(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        InputStream inStream = null;
        String jsonData = "";
        BufferedReader rd = null;
        try
        {
            if (ctx.containsKey("subscriberId"))
            {
                String userId = ctx.getValue("subscriberId").toString();
                ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCRF");
                String endpoint = provisioningTargets.getWebServiceEndPoint();
                logger_.info("endpoint " + endpoint);
                String stringUrl = endpoint + "subscriptions/" + userId + "/onlinesession/reauthorize";
                URL url = new URL(stringUrl);
                HttpURLConnection uCon = (HttpURLConnection) url.openConnection();
                String userpass = "external:password";
                if (StringUtils.isNotEmpty(provisioningTargets.getWebServiceEndPointUser())
                        && StringUtils.isNotEmpty(provisioningTargets.getWebServiceEndPointPassword()))
                {
                    userpass = provisioningTargets.getWebServiceEndPointUser() + ":" + provisioningTargets.getWebServiceEndPointPassword();
                }
                String basicAuth = "Basic " + new String(new BASE64Encoder().encode(userpass.getBytes("utf-8")));
                uCon.setRequestProperty("Authorization", basicAuth);
                uCon.setRequestProperty("Accept", "application/json");
                uCon.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                uCon.setRequestMethod("PUT");
                logger_.info("REQUEST : " + uCon.toString() + " >> " + uCon.getRequestProperties());
                logger_.info("ResponseCode : ResponseMessage   " + uCon.getResponseCode() + " : " + uCon.getResponseMessage());
                inStream = uCon.getInputStream();
                String line = "";
                rd = new BufferedReader(new InputStreamReader(inStream, "UTF-8"));
                while ((line = rd.readLine()) != null)
                {
                    jsonData += line + "\n";
                }
                rd.close();
                logger_.info("RESPONSE : " + jsonData);
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        finally
        {
            try
            {
                if (rd != null)
                    rd.close();
            }
            catch (IOException ex)
            {
                logger_.error(ex);
            }
        }
        return response;
    }

    private static class ReauthorizeSessionAsync implements Runnable
    {

        DelegateContext ctx;

        public ReauthorizeSessionAsync(DelegateContext ctx)
        {
            this.ctx = ctx;
        }


        @Override
        public void run()
        {
            try
            {
                ReauthorizeOnlineSession session = new ReauthorizeOnlineSession();
                session.processAuthorization(ctx);
            }
            catch (Exception e)
            {
                logger.error("Failed to process requthorization request" + e.getMessage());
            }
        }
    }
    private static class ReauthorizeSessionAsyncThreadFactory implements ThreadFactory
    {

        /**
         * Instantiates a new provisioning thread factory.
         */
        public ReauthorizeSessionAsyncThreadFactory()
        {
            logger.info("Initialized ReauthorizeSession ExecutorService thread");
        }


        /*
         * (non-Javadoc)
         * 
         * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-ReauthorizeSession-Thread-1");
        }
    }
}