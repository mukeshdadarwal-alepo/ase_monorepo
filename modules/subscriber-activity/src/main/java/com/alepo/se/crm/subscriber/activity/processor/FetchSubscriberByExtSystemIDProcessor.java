package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;
import java.util.Map;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.CorrelationIds;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.impl.SubscriberImpl;
import com.alepo.product.ase.service.CorrelationIdsLocalServiceUtil;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;


public class FetchSubscriberByExtSystemIDProcessor extends RequestProcessor
{

    public FetchSubscriberByExtSystemIDProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String userIndex = StringPool.BLANK, userId = StringPool.BLANK;
        Subscriber subscriber=new SubscriberImpl();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            Map rowMaps[] = (Map[]) ctx.getValue("rowMap");
            if (!rowMaps[0].containsKey("userIndex"))
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "userIndex");
                return response;
            }
            userIndex = (String) rowMaps[0].get("userIndex");
            userId = (String) rowMaps[0].get("userID");
            logger_.debug("fetching correlation record by userId " + userId);
            List<Object> list = CorrelationIdsLocalServiceUtil.dynamicQuery(
                    DynamicQueryFactoryUtil.forClass(CorrelationIds.class).add(RestrictionsFactoryUtil.eq("externalSystemId", userId)));
            logger_.debug("list of correlations Id : " + list);
            if (!list.isEmpty())
            {
                CorrelationIds correlationIds = (CorrelationIds) list.get(0);
                Long serviceTransactionIndex = correlationIds.getServiceTransactionIndex();
                logger_.debug("Transaction Index : " + serviceTransactionIndex);
                ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                userIndex = String.valueOf(servicesTransactions.getUserIndex());
                subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(userIndex));
            }
            rowMaps[0].put("userIndex", subscriber.getSubscriberIndex());
            rowMaps[0].put("hotlineStatus", subscriber.getHotLineStatus());
            logger_.debug("hotlineStatus added : " + subscriber.getHotLineStatus());
            rowMaps[0].put("productIndex", subscriber.getProductIndex());
            rowMaps[0].put("userId", subscriber.getSubscriberId());
            response.setValue("rowMap", rowMaps);
        }
        catch (Throwable e)
        {
            logger_.debug("error in fetch::" + e.getMessage());
        }
        return response;
    }
}
