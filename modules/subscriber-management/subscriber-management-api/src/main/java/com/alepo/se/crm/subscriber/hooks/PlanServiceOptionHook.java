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
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;


/**
 * The PlanServiceOptionHook class provides custom hooks for importing and exporting plan
 * service options. This class is designed to be used within systems that require custom
 * business logic during the import and export processes. It implements the
 * ImportExportHook interface, providing methods that are called during import and export
 * operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
// TODO:resolve the interface
public class PlanServiceOptionHook // implements ImportExportHook
{

    private static Log logger = LogFactoryUtil.getLog(PlanServiceOptionHook.class);


    /**
     * Processes the given entity by applying business rules to the provided list and
     * updating the map accordingly. This method takes an entity name, a list of items
     * related to that entity, and a map that holds sets of strings categorized by entity
     * names. It iterates over the list, applies processing logic based on the entity
     * type, and updates the map with the results.
     *
     * @param entity The name of the entity to be processed.
     * @param list The list of items associated with the entity to be processed.
     * @param map The map to be updated with the processing results, where keys are entity
     *            names and values are sets of strings.
     * @return A map reflecting the updated sets of strings after processing the list for
     *         the given entity.
     *
     * @AIGeneratedComment.
     */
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
            logger.warn("Error occurred: " + e.getMessage());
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
            logger.warn("Error occurred: " + e.getMessage());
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
            logger.warn("Error occurred: " + e.getMessage());
        }
        return map;
    }
}