package com.alepo.se.crm.subscriber.activity.processor;

import java.util.Map;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.utils.UIHelper;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class ServiceParameterInfoProcessor extends RequestProcessor
{

    public ServiceParameterInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getServiceParameterInfo(ctx);
    }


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
                        if (serviceParameter.getStoreValueIn().contains("ServicesTransactions"))
                        {
                            String value = (String) UIHelper.getValue(serviceTransaction, serviceParameter.getServiceTransactionColumn(), true);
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
