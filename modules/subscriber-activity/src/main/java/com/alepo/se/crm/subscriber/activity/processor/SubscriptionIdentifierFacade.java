package com.alepo.se.crm.subscriber.activity.processor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class SubscriptionIdentifierFacade
{

    private String operation;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public SubscriptionIdentifierFacade(String operationCode)
    {
        this.operation = operationCode;
    }


    public DelegateResponse getServiceIdentifier(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            List<Map<String, String>> mapObj = getRowMapOfServiceIdentifier(subscriber);
            response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error("Error occured while fetching ServiceIdentifier : " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_GET_IDENTIFIERS);
        }
        catch (SystemException e)
        {
            logger_.error("Error occured while fetching ServiceIdentifier : " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_GET_IDENTIFIERS);
        }
        return response;
    }


    public List<Map<String, String>> getRowMapOfServiceIdentifier(Subscriber subscriber) throws PortalException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        Map<String, String> fetchUnqiueServiceIdentifierMap = SubscriptionIdentifierLocalServiceUtil
                .fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriber.getSubscriberIndex());
        Set<Entry<String, String>> serviceIdentifierSet = fetchUnqiueServiceIdentifierMap.entrySet();
        StringBuffer identifierBuffer = new StringBuffer();
        for (Entry<String, String> entry : serviceIdentifierSet)
        {
            Map<String, String> parameterMap = createParameterMap();
            identifierBuffer.append(entry.getValue());
            parameterMap.put("subscritionIdentifier", entry.getKey());
            parameterMap.put("subscritionIdentifierValue", entry.getValue());
            mapObj.add(parameterMap);
        }
        logger_.debug(mapObj.size() + " ServiceIdentifier found ");
        return mapObj;
    }


    public Map<String, String> createParameterMap()
    {
        return new ConcurrentHashMap<String, String>();
    }
}
