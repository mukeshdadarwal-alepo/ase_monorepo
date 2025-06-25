package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.producer.ProvisioningCommandProducer;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.utils.constants.AdminConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The InvokeTroubleTicktetProvisioningProcessor class is responsible for handling trouble
 * ticket provisioning requests. It extends the RequestProcessorAbstract class to inherit
 * common request processing functionalities.
 *
 * This class specifically deals with the logic required to process trouble ticket
 * provisioning within the system, ensuring that all necessary parameters and
 * configurations are applied correctly.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InvokeTroubleTicktetProvisioningProcessor extends RequestProcessorAbstract
{

    private String configurationParamString = StringPool.BLANK;
    private static Log logger = LogFactoryUtil.getLog(InvokeTroubleTicktetProvisioningProcessor.class);


    /**
     * Constructor for InvokeTroubleTicktetProvisioningProcessor that initializes it with
     * the given configuration. The configuration parameter is used to set up the
     * processor according to the system's needs.
     *
     * @param configurationParam The configuration parameter required to initialize the
     *            processor.
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public InvokeTroubleTicktetProvisioningProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        this.configurationParamString = configurationParam;
    }


    /**
     * Processes the incoming provisioning request and generates a response. This method
     * uses the provided DelegateContext to access request details and to perform
     * provisioning operations based on the implemented business logic.
     *
     * @param ctx The context of the delegate containing information about the current
     *            request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        Long troubleTicketIndex = GetterUtil.getLong(ctx.getStringValue("troubleTicketIndex")) != 0l
                ? GetterUtil.getLong(ctx.getStringValue("troubleTicketIndex"))
                : GetterUtil.getLong(ctx.getStringValue("primaryKey"));
        try
        {
            JSONObject configurationJson = JSONFactoryUtil.createJSONObject(configurationParamString);
            logger.debug("Current pipeline configuration input parameters: " + configurationJson);
            List<String> listOfSubCategory = Arrays.asList(configurationJson.getString("subCategory").split(","));
            String subCategoryName = TroubleTicketSubcategoryLocalServiceUtil
                    .getTroubleTicketSubcategory(GetterUtil.getLong(ctx.getStringValue("ttSubCategoryIndex"))).getTtSubcategoryName();
            if (listOfSubCategory.contains(subCategoryName))
            {
                /**
                 * Holds the parameters required for provisioning in a key-value pair
                 * format. The LinkedHashMap ensures that the insertion order of
                 * parameters is maintained.
                 *
                 * @AIGeneratedComment.
                 */
                Map<String, String> provisioningParameterMap = new LinkedHashMap<>();
                TroubleTickets troubleTicketObj = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicketIndex);
                Subscriber subscriber = null;
                if (troubleTicketObj.getRaisedFor().equals("Customer"))
                {
                    subscriber = SubscriberLocalServiceUtil.getSubscriber(troubleTicketObj.getSubscriberIndex());
                    provisioningParameterMap.put("USERINDEX", String.valueOf(troubleTicketObj.getSubscriberIndex()));
                    provisioningParameterMap.put("USERID", subscriber.getSubscriberId());
                }
                else if (troubleTicketObj.getRaisedFor().equals("Affiliate"))
                {
                    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(troubleTicketObj.getAffiliateIndex());
                    subscriber = SubscriberLocalServiceUtil.getSubscriber(affiliate.getAffiliateName());
                    provisioningParameterMap.put("AFFILIATEINDEX", String.valueOf(affiliate.getAffiliateIndex()));
                    provisioningParameterMap.put("AFFILIATENAME", affiliate.getAffiliateName());
                }
                if (subscriber != null)
                {
                    // Default service transaction index for TT service order workflow
                    Long serviceTransactionIndex = 0L;
                    String scriptFilePath = AdminConstants.ASE_FOLDER + File.separator + CompanyThreadLocal.getCompanyId() + File.separator
                            + "templates" + File.separator + "provisioning_script" + File.separator + configurationJson.getString("file");
                    provisioningParameterMap.put("OPERATIONNAME", ctx.getOperationCode());
                    provisioningParameterMap.put("TROUBLETICKETINDEX", String.valueOf(troubleTicketIndex));
                    provisioningParameterMap.put("TTCATEGORYINDEX", ctx.getStringValue("ttCategoryIndex"));
                    provisioningParameterMap.put("TTSUBCATEGORYINDEX", ctx.getStringValue("ttSubCategoryIndex"));
                    provisioningParameterMap.put("RAISEDFOR", troubleTicketObj.getRaisedFor());
                    provisioningParameterMap.put("SUBSCRIBERSTATE", subscriber.getState().toString());
                    ProvisioningTargets provisioningTarget = ProvisioningTargetsLocalServiceUtil
                            .getProvisioningTargets(configurationJson.getString("externalSystem"));
                    logger.debug("Provisioning Target: " + provisioningTarget);
                    provisioningParameterMap.put(ProvisioningConstants.TARGETSYSTEM, provisioningTarget.getProvisioningTargetName());
                    logger.info("Provisioning Parameter Map: " + provisioningParameterMap.entrySet());
                    ProvisioningCommandProducer
                            .getInstance(subscriber.getSubscriberIndex(), serviceTransactionIndex, new HashMap<String, Object>(),
                                    configurationJson.getString("commandName"), provisioningTarget)
                            .queueTTWorkOrderCommand(provisioningParameterMap, scriptFilePath);
                }
                else
                {
                    logger.info("Subscriber is null. Unable to fetch the user object.");
                }
            }
            else
            {
                logger.info("Provisioning skipped for the subcategory " + subCategoryName);
            }
        }
        catch (AlepoCustomException | SystemException | PortalException e)
        {
            logger.error("Unable to provision the trouble ticket with trouble ticket index  " + troubleTicketIndex + " getting error " + e);
            response.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_UNABLE_INVOKE_PROVISIONING);
        }
        return response;
    }
}