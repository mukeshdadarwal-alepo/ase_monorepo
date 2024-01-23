/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class ReauthorizeOnlineSession is used to reauthorize subscribers online sessions.
 */
@Component(service = RequestProcessorAbstract.class)
public class ReauthorizeOnlineSession extends RequestProcessorAbstract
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
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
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
                String encodedAuth = Base64.getEncoder().encodeToString((userpass).getBytes(StandardCharsets.UTF_8));
                String basicAuth = "Basic " + new String(encodedAuth);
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