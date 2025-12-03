package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.UUID;

import org.json.JSONException;


/**
 * The FinalizedSubscriberEOPExecutor class is responsible for executing end-of-process
 * tasks for finalized subscribers.
 *
 * It implements the Runnable interface, allowing instances of this class to be executed
 * by a thread. The class is designed to handle specific end-of-process operations such as
 * cleanup, notifications, and final provisioning steps after a subscriber's status has
 * been finalized.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class FinalizedSubscriberEOPExecutor implements Runnable
{

    private Object[] string;
    private AlepoRESTClient alepoRest;
    private ProvisioningTargets provisioningTarget;
    private String ffmJobDefiniation;
    private long companyId;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs a FinalizedSubscriberEOPExecutor with the necessary dependencies. This
     * constructor initializes the executor with configurations and clients required for
     * processing.
     *
     * @param string An array of strings used for configuration or data passing.
     * @param alepoRest A client for interacting with Alepo's RESTful services.
     * @param provisioningTarget The target provisioning system.
     * @param ffmJobDefiniation The job definition for FFM (Fault, Configuration,
     *            Accounting, Performance, Security) operations.
     *
     * @AIGeneratedComment.
     */
    public FinalizedSubscriberEOPExecutor(Object[] string, AlepoRESTClient alepoRest, ProvisioningTargets provisioningTarget,
            String ffmJobDefiniation, long companyId)
    {
        this.string = string;
        this.alepoRest = alepoRest;
        this.provisioningTarget = provisioningTarget;
        this.ffmJobDefiniation = ffmJobDefiniation;
        this.companyId = companyId;
    }


    /**
     * Executes the task associated with this executor. This method is the entry point for
     * the executor when it is run as a thread. It contains the core logic that needs to
     * be executed in a separate thread.
     *
     * @AIGeneratedComment.
     */
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            com.liferay.portal.kernel.json.JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            jsonObject.put("SUBSCRIBERINDEX", string[0]);
            jsonObject.put("transactionId", UUID.randomUUID().toString());
            jsonObject.put("definition", ffmJobDefiniation);
            logger.debug("json object send:::" + jsonObject.toString() + "::Target:" + provisioningTarget.getWebServiceEndPoint());
            RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), jsonObject);
            logger.debug("restResponse::" + restResponse.toString());
        }
        catch (JSONException e)
        {
            logger.error(e.getMessage());
        }
        finally
        {
            this.string = null;
            this.alepoRest = null;
            this.provisioningTarget = null;
            this.ffmJobDefiniation = null;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }
}
