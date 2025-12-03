package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The ServiceParameterInfoProcessor class is responsible for processing service parameter
 * information requests.
 *
 * It extends RequestProcessorAbstract to inherit common request processing behaviors, and
 * provides specific implementations for service parameter related operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceParameterInfoProcessor extends RequestProcessorAbstract
{

    /**
     * Constant representing hidden display type for service parameters
     */
    private static final int DISPLAY_TYPE_HIDDEN = 4;


    /**
     * Constructor for ServiceParameterInfoProcessor. Initializes a new instance of the
     * processor which may throw an AlepoCustomException.
     *
     * @throws AlepoCustomException If an initialization error occurs.
     *
     * @AIGeneratedComment.
     */
    public ServiceParameterInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request using the provided DelegateContext. This method acts
     * as a central entry point for handling specific service parameter requests.
     *
     * @param ctx The context of the incoming request.
     * @return A DelegateResponse resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getServiceParameterInfo(ctx);
    }


    /**
     * Retrieves service parameter information based on the provided DelegateContext.
     *
     * @param ctx The context containing information required to fetch service parameters.
     * @return A DelegateResponse with the service parameter details.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getServiceParameterInfo(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        try
        {
            Long serviceTransactionIndex = GetterUtil.getLong((String) ctx.getValue("serviceTransactionIndex"), 0);
            if (serviceTransactionIndex > 0)
            {
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil
                        .getAllServiceParameter(serviceTransaction.fetchServiceOption());
                if (serviceParamMap != null)
                {
                    for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
                    {
                        ServiceParameters serviceParameter = entry.getValue();
                        if (serviceParameter.getStoreValueIn().contains("ServicesTransactions")
                                && (serviceParameter.getDisplayType() != DISPLAY_TYPE_HIDDEN
                                        || serviceParameter.getParameterName().equals(StringPoolExt.ESIM)))
                        {
                            String value = (String) UIHelper.getValue(serviceTransaction, serviceParameter.getServiceTransactionColumn(), true);
                            if (serviceParameter.getValueInputControl() == 0)
                            {
                                try
                                {
                                    value = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                                            serviceParameter.getParameterName(), value);
                                }
                                catch (Exception ex)
                                {
                                    logger_.error("Failed to fetch system configuration for key: " + value + ", group: "
                                            + serviceParameter.getParameterName() + ". Error: " + ex.getMessage());
                                }
                            }
                            logger_.info("column:" + serviceParameter.getParameterName() + " value :" + value);
                            delegateResponse.setValue(serviceParameter.getParameterName(), value);
                        }
                    }
                }
                delegateResponse.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
        }
        catch (PortalException | SystemException e)
        {
            logger_.warn("No data found : " + e.getMessage());
        }
        return delegateResponse;
    }
}
