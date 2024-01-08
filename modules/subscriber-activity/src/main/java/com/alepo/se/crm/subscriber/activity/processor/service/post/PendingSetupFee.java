/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchSubscriberException;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.alepo.product.ase.model.InstalmentCharge;
import com.alepo.product.ase.service.InstalmentChargeLocalServiceUtil;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
// TODO: Auto-generated Javadoc
/**
 * The class ServiceConfigurationPostProcessor extends an request processor to process the service configurations for a subscriber.
 * 
 */
public class PendingSetupFee extends RequestProcessor
{

    private static int SETUP_FEE_CHARGE_TYPE = 11;
    /**
     * Instantiates a new service configuration post processor.
     * 
     * @throws Exception the exception
     */
    public PendingSetupFee() throws Exception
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
    @SuppressWarnings("unchecked")
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject(); 
        String subscriberId = ctx.getValue("subscriberId").toString();   
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        double balanceSetupFee = 0d;
        Map<String, String> parameterMap = new ConcurrentHashMap<String, String>();
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);  
            List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil.getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            for (ServicesTransactions servicesTransaction : servicesTransactions)
            {
                balanceSetupFee = 0d;
                long ServiceOptionIndex = servicesTransaction.getServiceOptionIndex();
                List<InstalmentCharge> instalmentCharge = InstalmentChargeLocalServiceUtil.getBalanceSetupFee(subscriber.getSubscriberIndex(), subscriber.getProductIndex(),
                        ServiceOptionIndex, SETUP_FEE_CHARGE_TYPE);
                for (InstalmentCharge BalanceSetupFee : instalmentCharge)
                {
                    if (BalanceSetupFee.getBilled() == 0)
                    {
                        balanceSetupFee = balanceSetupFee + BalanceSetupFee.getCharge();
                    }
                }
                ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
                if(balanceSetupFee > 0d)
                {
                    parameterMap.put("serviceOptionName_"+ServiceOptions.getServiceOptionName(),String.valueOf(balanceSetupFee));
                }
            }
            mapObj.add(parameterMap);
        }
        catch (NoSuchSubscriberException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (SystemException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        catch (PortalException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

       response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));           
       response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
       return response;
    }

}
