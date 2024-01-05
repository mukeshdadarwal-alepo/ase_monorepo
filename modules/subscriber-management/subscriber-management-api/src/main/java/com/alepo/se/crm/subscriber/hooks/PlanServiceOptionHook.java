package com.alepo.se.crm.subscriber.hooks;

import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.rc.model.ChargeableEvent;
import com.alepo.se.crm.rc.model.RatePlan;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;
import com.alepo.se.crm.rc.service.ChargeableEventLocalServiceUtil;
import com.alepo.se.crm.rc.service.RatePlanLocalServiceUtil;
import com.alepo.se.crm.rc.service.TieredTariffPolicyLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


// TODO:resolve the interface
public class PlanServiceOptionHook // implements ImportExportHook
{

    @SuppressWarnings({"rawtypes", "unchecked"})
    public Map<String, Set<String>> process(String entity, List list, Map<String, Set<String>> map)
    {
        List<ServiceOptions> options = (List<ServiceOptions>) list;
        Set<String> chargableEventNames = new HashSet<String>();
        Set<String> rateOrTieredNames = new HashSet<String>();
        for (ServiceOptions so : options)
        {
            String ratingToken = so.getRatingTokens();
            if (!ratingToken.isEmpty())
            {
                String ratingTokenArray[] = ratingToken.split(",");
                for (String rt : ratingTokenArray)
                {
                    String arr[] = rt.split("=");
                    chargableEventNames.add(arr[0]);
                    rateOrTieredNames.add(arr[1]);
                }
            }
        }
        DynamicQuery dynamicQuery = ChargeableEventLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("eventName").in(chargableEventNames.toArray()));
        try
        {
            List<ChargeableEvent> chargableEvents = (List) ChargeableEventLocalServiceUtil.dynamicQuery(dynamicQuery);
            Set<String> indicesEvent = new HashSet<String>();
            if (chargableEvents.size() > 0)
            {
                for (ChargeableEvent event : chargableEvents)
                {
                    indicesEvent.add(String.valueOf(event.getChargeableEventIndex()));
                }
                if (!map.containsKey("ChargeableEvent"))
                {
                    map.put("ChargeableEvent", new HashSet<String>());
                }
                if (!indicesEvent.isEmpty())
                {
                    map.get("ChargeableEvent").addAll(indicesEvent);
                }
            }
        }
        catch (SystemException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        DynamicQuery dynamicQuery2 = RatePlanLocalServiceUtil.dynamicQuery();
        dynamicQuery2.add(PropertyFactoryUtil.forName("name").in(rateOrTieredNames.toArray()));
        try
        {
            List<RatePlan> ratePlans = (List) RatePlanLocalServiceUtil.dynamicQuery(dynamicQuery2);
            List<String> indicesPlans = new ArrayList<String>();
            if (ratePlans.size() > 0)
            {
                for (RatePlan ratePlan : ratePlans)
                {
                    indicesPlans.add(Long.valueOf(ratePlan.getRatePlanIndex()).toString());
                }
                if (!map.containsKey("RatePlan"))
                {
                    map.put("RatePlan", new HashSet<String>());
                }
                if (!indicesPlans.isEmpty())
                {
                    map.get("RatePlan").addAll(indicesPlans);
                }
            }
        }
        catch (SystemException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        DynamicQuery dynamicQuery3 = TieredTariffPolicyLocalServiceUtil.dynamicQuery();
        dynamicQuery3.add(PropertyFactoryUtil.forName("name").in(rateOrTieredNames.toArray()));
        try
        {
            List<TieredTariffPolicy> tieredTariffPolicies = (List) TieredTariffPolicyLocalServiceUtil.dynamicQuery(dynamicQuery3);
            List<String> indicesTarrif = new ArrayList<String>();
            if (tieredTariffPolicies.size() > 0)
            {
                for (TieredTariffPolicy tieredTariffPolicy : tieredTariffPolicies)
                {
                    indicesTarrif.add(String.valueOf(tieredTariffPolicy.getTieredTariffPolicyIndex()));
                }
                if (!map.containsKey("TieredTariffPolicy"))
                {
                    map.put("TieredTariffPolicy", new HashSet<String>());
                }
                if (!indicesTarrif.isEmpty())
                {
                    map.get("TieredTariffPolicy").addAll(indicesTarrif);
                }
            }
        }
        catch (SystemException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return map;
    }
}