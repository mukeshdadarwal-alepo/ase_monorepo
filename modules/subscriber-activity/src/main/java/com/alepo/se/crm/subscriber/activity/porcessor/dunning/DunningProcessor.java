package com.alepo.se.crm.subscriber.activity.porcessor.dunning;

import org.apache.commons.lang.StringUtils;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.INVALID_ACTION;
import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.service.facade.DunningFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class DunningProcessor is used to handle DMS actions.
 * 
 * Actions are : setDunningStatus, removeDunning, resumeDunning, revokeDunning, revokeSuspendDunning, activateSubscriptions, deactivateSubscriptions.
 * 
 * @author aditya.malpani
 *
 */
public class DunningProcessor extends RequestProcessor
{

    public DunningProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }

    private static Log logger = LogFactoryUtil.getLog(DunningProcessor.class);


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String type = getConfigurationParamName();
           
            if(type.equalsIgnoreCase("setChildDunningStatus") && ctx.containsKey("operationCommand"))
            {
                type = String.valueOf(ctx.getValue("operationCommand"));
            }          
            ctx.setValue("operationType", type);
            ctx.setValue("operationName", ctx.getOperationCode());
            if(ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SUSPENDSUBSCRIPTIONS) && StringUtils.isEmpty(GetterUtil.getString(String.valueOf(ctx.getValue("reason")))))
            	ctx.setValue("reason", "Automated Suspension Due to Non Payment");
            
            DunningFacade dunningFacade = DunningFacade.getInstance();
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            dunningFacade.processDunningActions(ctx, type, subscriber);
            response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
            response.setStatus(operation, e);
        }
        catch (NumberFormatException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), INVALID_ACTION, e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), INVALID_ACTION, e.getMessage());
        }
        catch (PortalException e)
        {
            logger.error(e);
            response.setStatusKey(ctx.getOperationCode(), INVALID_ACTION, e.getMessage());
        }
        return response;
    }
}
