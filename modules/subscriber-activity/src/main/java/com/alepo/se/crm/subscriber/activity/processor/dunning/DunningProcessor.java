package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.DunningFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The DunningProcessor class is responsible for processing dunning requests.
 *
 * This class extends RequestProcessorAbstract to implement dunning-specific request
 * processing. It handles the logic for managing debt collection processes and implements
 * methods to execute dunning actions based on the system's configuration.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DunningProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new DunningProcessor with the given configuration parameter. This
     * constructor initializes the processor with necessary configurations required for
     * dunning operations.
     *
     * @param configurationParam The configuration parameter for the dunning processor.
     * @throws AlepoCustomException If there is an error in setting up the processor with
     *             the given configuration.
     *
     * @AIGeneratedComment.
     */
    public DunningProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }

    private static Log logger = LogFactoryUtil.getLog(DunningProcessor.class);


    /**
     * Processes a delegate request using the provided DelegateContext. This method is
     * responsible for handling the specifics of the delegate request processing logic,
     * such as validation, execution of business rules, and preparation of the response.
     *
     * @param ctx The DelegateContext containing information necessary for processing the
     *            request.
     * @return The processed response encapsulated in a DelegateResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String type = getConfigurationParamName();
            if (type.equalsIgnoreCase("setChildDunningStatus") && ctx.containsKey("operationCommand"))
            {
                type = String.valueOf(ctx.getValue("operationCommand"));
            }
            ctx.setValue("operationType", type);
            ctx.setValue("operationName", ctx.getOperationCode());
            if (ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SUSPENDSUBSCRIPTIONS)
                    && StringUtils.isEmpty(GetterUtil.getString(String.valueOf(ctx.getValue("reason")))))
                ctx.setValue("reason", "Automated Suspension Due to Non Payment");
            DunningFacade dunningFacade = DunningFacade.getInstance();
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            dunningFacade.processDunningActions(ctx, type, subscriber);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        catch (NumberFormatException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION, e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION, e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION, e.getMessage());
        }
        return response;
    }
}
