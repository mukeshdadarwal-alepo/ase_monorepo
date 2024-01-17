package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class CancelServiceEOPProcessor extends RequestProcessorAbstract
{

    public static final String operationName = "switchProductEOP";


    public CancelServiceEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            long serviceTransactionIndex = GetterUtil.getLong(ctx.getValue("serviceTransactionIndex") + "");
            ServiceFacade serviceface = ServiceFacade.getInstance(ctx.getOperationCode());
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            CanceledInventoriesThreadLocal.setOperationName(operationName);
            CanceledBankInstancesThreadLocal.setOperationName(operationName);
            CanceledBankInstancesThreadLocal.createBankInstancesList(GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex"))));
            serviceface.cancelServiceEOP(ctx, serviceTransaction, ctx.getDateStamp());
        }
        catch (SystemException se)
        {
            logger_.error(se);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_CANCEL_SERVICE_IN_EOP_SWITCH);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILD_TO_CANCEL_SERVICE_IN_EOP_SWITCH);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }
}
