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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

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


/**
 * The ReauthorizeOnlineSession class extends RequestProcessorAbstract to provide specific
 * functionality for online session reauthorization. It handles the logic required to
 * validate and refresh user sessions in an online environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ReauthorizeOnlineSession extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ReauthorizeOnlineSession.class);
    private static ExecutorService executor = Executors.newSingleThreadExecutor(new ReauthorizeSessionAsyncThreadFactory());


    /**
     * Constructor for ReauthorizeOnlineSession which initializes the necessary resources.
     * This may involve setting up connections, preparing data structures, or other
     * initialization tasks.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ReauthorizeOnlineSession() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for session reauthorization. This method delegates
     * the reauthorization task to the processAuthorization method and returns its
     * response.
     *
     * @param ctx The delegate context containing session and authorization information.
     * @return The response of the request processing, encapsulated in a DelegateResponse
     *         object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            ReauthorizeSessionAsync execturorThread = new ReauthorizeSessionAsync(ctx, CompanyThreadLocal.getCompanyId());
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


    /**
     * Processes the authorization logic using the provided delegate context. This method
     * is responsible for validating and reauthorizing the session based on the context.
     *
     * @param ctx The delegate context containing session and authorization information.
     * @return The response of the authorization process, encapsulated in a
     *         DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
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

    /**
     * The ReauthorizeSessionAsync is a private static class that implements the Runnable
     * interface. It encapsulates the logic for asynchronous session reauthorization to be
     * run in a separate thread.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class ReauthorizeSessionAsync implements Runnable
    {

        DelegateContext ctx;
        private long companyId;


        /**
         * Constructor for ReauthorizeSessionAsync with the provided delegate context.
         * This context contains necessary information for the session reauthorization
         * process.
         *
         * @param ctx The delegate context containing session and authorization
         *            information.
         *
         * @AIGeneratedComment.
         */
        public ReauthorizeSessionAsync(DelegateContext ctx, long companyId)
        {
            this.ctx = ctx;
            this.companyId = companyId;
        }


        /**
         * Executes the core logic of the session reauthorization in an asynchronous
         * manner. This method is called when the thread starts and handles the
         * reauthorization process.
         *
         * @AIGeneratedComment.
         */
        @Override
        public void run()
        {
            try
            {
                CompanyThreadLocal.setCompanyId(this.companyId);
                ReauthorizeOnlineSession session = new ReauthorizeOnlineSession();
                session.processAuthorization(ctx);
            }
            catch (Exception e)
            {
                logger.error("Failed to process requthorization request" + e.getMessage());
            }
            finally
            {
                this.ctx = null;
                this.companyId = 0;
                CompanyThreadLocal.setCompanyId(0L);
            }
        }
    }
    /**
     * The ReauthorizeSessionAsyncThreadFactory is a private static class implementing the
     * ThreadFactory interface. It provides a means to create new threads for handling
     * asynchronous session reauthorization.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class ReauthorizeSessionAsyncThreadFactory implements ThreadFactory
    {

        /**
         * Constructor for creating an instance of ReauthorizeSessionAsyncThreadFactory.
         * This factory is used to create new threads for asynchronous session
         * reauthorization tasks.
         *
         * @AIGeneratedComment.
         */
        public ReauthorizeSessionAsyncThreadFactory()
        {
            logger.info("Initialized ReauthorizeSession ExecutorService thread");
        }


        /**
         * Creates a new thread to execute the given Runnable task.
         *
         * @param runnable The Runnable task to be executed by the new thread.
         * @return A new Thread object executing the specified Runnable task.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-ReauthorizeSession-Thread-1");
        }
    }
}