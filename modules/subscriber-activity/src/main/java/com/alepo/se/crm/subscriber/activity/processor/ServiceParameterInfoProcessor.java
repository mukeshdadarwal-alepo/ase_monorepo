package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.ServicesTransactions;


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
