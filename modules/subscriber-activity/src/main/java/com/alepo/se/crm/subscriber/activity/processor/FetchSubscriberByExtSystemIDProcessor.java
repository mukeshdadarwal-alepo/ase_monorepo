package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;

import java.util.List;
import java.util.Map;


@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriberByExtSystemIDProcessor extends RequestProcessorAbstract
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
        Subscriber subscriber = SubscriberLocalServiceUtil.createSubscriber(0L);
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
            List<Object> list = CorrelationIdsLocalServiceUtil
                    .dynamicQuery(DynamicQueryFactoryUtil.forClass(CorrelationIds.class).add(RestrictionsFactoryUtil.eq("externalSystemId", userId)));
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
