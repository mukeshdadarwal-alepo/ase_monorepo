package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class BonusPointAccrualProcessor extends RequestProcessorAbstract
{

    public BonusPointAccrualProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            List<Long> serviceOptionsidx = new ArrayList<>();
            if (ctx.getOperationCode().equalsIgnoreCase("addSubscriber"))
            {
                serviceOptionsidx = findServiceOptionIndexHavingRewardPoints(ctx);
            }
            if (subscriber.getState() != SubscriberState.UNAPPROVED && RewardPointUtils.isOperationAllowed(ctx.getOperationCode()))
            {
                long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")), 0);
                long bonusPoint = RewardPointUtils.getRewardPoint(ctx);
                String comments = RewardPointUtils.getComments(ctx);
                if ((ctx.containsKey("paymentNumber") && StringUtils.isNotBlank(ctx.getValue("paymentNumber").toString())))
                {
                    logger_.info("Add Payment promotion Reward points");
                    long paymentNumber = Long.parseLong(ctx.getValue("paymentNumber").toString());
                    logger_.debug("Payment number found : " + paymentNumber);
                    RewardPointUtils.setRewardPointAndMakeStatement(bonusPoint, subscriberIndex, comments, paymentNumber, serviceOptionsidx);
                }
                else
                {
                    RewardPointUtils.setRewardPointAndMakeStatement(bonusPoint, subscriberIndex, comments, serviceOptionsidx);
                }
            }
        }
        catch (PortalException e)
        {
            logger_.error("Error in Bonus Point accrual ", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ACCRUAL_POINTS, e.getMessage(), operation);
        }
        catch (SystemException e)
        {
            logger_.error("Error in Bonus Point accrual ", e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ACCRUAL_POINTS, e.getMessage(), operation);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    private List<Long> findServiceOptionIndexHavingRewardPoints(DelegateContext ctx)
    {
        List<Long> serviceOptionsidex = new ArrayList<Long>();
        if (ctx.containsKey("serviceOptions") && StringUtils.isNotEmpty(ctx.getStringValue("serviceOptions")))
        {
            String str = ctx.getStringValue("serviceOptions");
            List<String> serviceOptionsList = Arrays.asList(str.split("\\s*,\\s*"));
            for (String st : serviceOptionsList)
            {
                String[] parts = st.split("_");
                if (parts.length > 0)
                {
                    Long sOptidx = Long.parseLong(parts[1]);
                    try
                    {
                        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(sOptidx);
                        if (serviceOptions.getRewardPoint() > 0)
                        {
                            serviceOptionsidex.add(sOptidx);
                        }
                    }
                    catch (PortalException | SystemException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        }
        else
        {
            SortedMap<String, Object> serviceMap = getByPrefix((NavigableMap<String, Object>) ctx.getKeyparamMap(), "service_");
            if (serviceMap != null && MapUtils.isNotEmpty(serviceMap))
            {
                for (Map.Entry<String, Object> entry : serviceMap.entrySet())
                {
                    String param = entry.getKey();
                    String serviceOptionName = (String) entry.getValue();
                    if (StringUtils.isNotEmpty(param) && StringUtils.isNotEmpty(serviceOptionName))
                    {
                        try
                        {
                            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
                            if (serviceOptions.getRewardPoint() > 0)
                                serviceOptionsidex.add(serviceOptions.getServiceOptionIndex());
                        }
                        catch (PortalException | SystemException e)
                        {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        return serviceOptionsidex;
    }


    private static SortedMap<String, Object> getByPrefix(NavigableMap<String, Object> myMap, String prefix)
    {
        return myMap.subMap(prefix, prefix + Character.MAX_VALUE);
    }
}
