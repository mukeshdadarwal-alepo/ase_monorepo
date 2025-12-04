package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.service.AffiliatePlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PlanProcessor class extends the GenericEntityProcessor to provide specialized
 * processing logic for plan-related entities. It is designed to handle the complexities
 * associated with plan operations such as creation, update, and deletion, while ensuring
 * compliance with business rules and system configurations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PlanProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new PlanProcessor using the specified configuration parameter. The
     * configuration parameter typically defines settings and rules specific to the
     * processing of plans, which may include aspects like validation criteria, processing
     * steps, and other operational parameters.
     *
     * @param configurationParam A string parameter used to configure the PlanProcessor.
     * @throws AlepoCustomException if there is an issue with the configuration parameter.
     *
     * @AIGeneratedComment.
     */
    public PlanProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a create request for a new entity within the provided delegate context.
     * This method is responsible for the entire lifecycle of entity creation including
     * validation, persistence, and the application of any business logic specific to the
     * entity being created.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entity The class of the entity to be created.
     * @return A DelegateResponse object encapsulating the result of the create operation.
     * @throws AlepoCustomException if an error occurs during the creation process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = addEntityData(ctx, entity, true);
            Plan planObj = null;
            planObj = PlanLocalServiceUtil.getPlan(ctx.getValue("planName").toString());
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(planObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken", StringPool.BLANK).toString());
            delegateResponse.setValue("entity", ctx.getValue("entity"));
            logger_.debug("Tags and tokens entry added successfully for plan::" + planObj.getPlanName());
            // Create location mappings
            String locations = String.valueOf(ctx.getValue("productLocations"));
            if (locations != null && !locations.trim().isEmpty())
            {
                String[] locationArray = locations.split(",");
                for (String loc : locationArray)
                {
                    try
                    {
                        long locationIndex = Long.parseLong(loc.trim());
                        LocationPlanMapping newMapping = LocationPlanMappingLocalServiceUtil
                                .createLocationPlanMapping(CounterLocalServiceUtil.increment(LocationPlanMapping.class.getName()));
                        newMapping.setPlanIndex(planObj.getPlanIndex());
                        newMapping.setLocationIndex(locationIndex);
                        newMapping.setCompanyId(planObj.getCompanyId());
                        LocationPlanMappingLocalServiceUtil.addLocationPlanMapping(newMapping);
                    }
                    catch (Exception e)
                    {
                        logger_.warn("Failed to create location mapping for: " + loc, e);
                    }
                }
            }
            AffiliatePlanLocalServiceUtil.createAffiliatePlanMaping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productAffiliates")));
            // Create business rule mappings
            String businessRules = String.valueOf(ctx.getValue("businessRules"));
            String ruleCombinationLogic = String.valueOf(ctx.getValue("ruleCombinationLogic", "ALL_MUST_PASS"));
            if (businessRules != null && !businessRules.trim().isEmpty() && !"null".equals(businessRules))
            {
                try
                {
                    PlanBusinessRuleMappingLocalServiceUtil.addRulesToPlan(planObj.getPlanIndex(), businessRules, ruleCombinationLogic, 1 // Default
                                                                                                                                          // priority
                    );
                    logger_.debug("Business rules associated successfully with plan: " + planObj.getPlanName());
                }
                catch (Exception e)
                {
                    logger_.warn("Failed to create business rule mappings for plan: " + planObj.getPlanName(), e);
                }
            }
            if (null != ctx.getValue("serviceOptionIndex") && StringUtils.isNotBlank((String) ctx.getValue("serviceOptionIndex")))
            {
                long serviceOptionIndex = GetterUtil.getLong((String) ctx.getValue("serviceOptionIndex"));
                Integer serviceIndex = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex).getServiceIndex();
                long planIndex = planObj.getPlanIndex();
                logger_.debug("ServiceOptionIndex :: " + serviceOptionIndex + "  &  Plan Index :: " + planIndex);
                long counter = CounterLocalServiceUtil.increment(PlanServiceOptions.class.getName());
                PlanServiceOptions planServiceOptions = PlanServiceOptionsLocalServiceUtil.createPlanServiceOptions(counter);
                planServiceOptions.setServiceIndex(serviceIndex);
                planServiceOptions.setServiceOptionIndex(serviceOptionIndex);
                planServiceOptions.setPlanIndex(planIndex);
                PlanServiceOptionsLocalServiceUtil.addPlanServiceOptions(planServiceOptions);
                logger_.debug("Plan name " + planObj.getPlanName() + " associated successfully with service option index " + serviceOptionIndex);
            }
            return delegateResponse;
        }
        catch (AlepoCustomException alepoException)
        {
            // Re-throw AlepoCustomException as-is to preserve the original error message
            throw alepoException;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, systemException,
                    systemException.getMessage());
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }


    /**
     * Processes an update request for a given entity class within the provided delegate
     * context. It handles the logic necessary to update the entity in the system,
     * including validation, persistence, and any additional business rules specific to
     * the entity being updated.
     *
     * @param ctx The delegate context containing information about the current processing
     *            environment.
     * @param entityClass The class of the entity to be updated.
     * @return A DelegateResponse object encapsulating the result of the update operation.
     * @throws AlepoCustomException if an error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processUpdate(DelegateContext ctx, Class<?> entityClass) throws AlepoCustomException
    {
        try
        {
            DelegateResponse delegateResponse = updateData(ctx, entityClass);
            Plan planObj = PlanLocalServiceUtil.getPlan(ctx.getValue("planName").toString());
            // Only add tags and tokens if tagToken parameter exists
            if (ctx.containsKey("tagToken") && ctx.getValue("tagToken") != null)
            {
                // deleteing existing tags and tokens for plan
                TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, planObj.getPlanIndex());
                logger_.debug("Tags and tokens entry deleted successfully for plan::" + planObj.getPlanName());
                TagsAndTokensLocalServiceUtil.addTagsAndTokens(planObj.getPlanIndex(), Plan.class, ctx.getValue("tagToken").toString());
                logger_.debug("Tags and tokens entry updated successfully for plan::" + planObj.getPlanName());
            }
            // Handle location mappings if productLocations parameter exists
            if (ctx.containsKey("productLocations") && ctx.getValue("productLocations") != null)
            {
                // Validate city removal - prevent removal of cities with active
                // subscribers
                String newLocations = String.valueOf(ctx.getValue("productLocations"));
                // Get current locations for the plan (optimized to fetch only for this
                // plan and company)
                List<Long> currentLocations = LocationPlanMappingLocalServiceUtil.getLocations(planObj.getPlanIndex());
                // Parse new locations
                List<Long> newLocationsList = new ArrayList<>();
                if (newLocations != null && !newLocations.trim().isEmpty())
                {
                    String[] locationArray = newLocations.split(",");
                    for (String loc : locationArray)
                    {
                        try
                        {
                            newLocationsList.add(Long.parseLong(loc.trim()));
                        }
                        catch (NumberFormatException e)
                        {
                            logger_.warn("Invalid location index: " + loc);
                        }
                    }
                }
                // Find locations being removed
                List<Long> removedLocations = new ArrayList<>();
                for (Long currentLoc : currentLocations)
                {
                    if (!newLocationsList.contains(currentLoc))
                    {
                        removedLocations.add(currentLoc);
                    }
                }
                // Validate each removed location
                if (!removedLocations.isEmpty())
                {
                    for (Long locationIndex : removedLocations)
                    {
                        // Check if any active subscribers exist for this plan-location
                        // combination
                        int subscriberCount = getActiveSubscriberCount(planObj.getPlanIndex(), locationIndex);
                        if (subscriberCount > 0)
                        {
                            logger_.error("Cannot remove location from plan " + planObj.getPlanName() + " as it has " + subscriberCount
                                    + " active subscribers. Location Index: " + locationIndex);
                            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_CANNOT_REMOVE_CITY_ACTIVE_SUBSCRIBERS,
                                    String.valueOf(subscriberCount));
                        }
                    }
                }
                // If validation passes, update the locations
                // First remove existing mappings (optimized to fetch only for this plan
                // and company)
                try
                {
                    List<LocationPlanMapping> existingMappings = LocationPlanMappingLocalServiceUtil.getPlanLocationList(planObj.getPlanIndex());
                    for (LocationPlanMapping mapping : existingMappings)
                    {
                        LocationPlanMappingLocalServiceUtil.deleteLocationPlanMapping(mapping);
                    }
                }
                catch (Exception e)
                {
                    logger_.warn("Failed to remove existing location mappings", e);
                }
                // Then create new mappings
                if (newLocations != null && !newLocations.trim().isEmpty())
                {
                    String[] locationArray = newLocations.split(",");
                    for (String loc : locationArray)
                    {
                        try
                        {
                            long locationIndex = Long.parseLong(loc.trim());
                            LocationPlanMapping newMapping = LocationPlanMappingLocalServiceUtil
                                    .createLocationPlanMapping(CounterLocalServiceUtil.increment(LocationPlanMapping.class.getName()));
                            newMapping.setPlanIndex(planObj.getPlanIndex());
                            newMapping.setLocationIndex(locationIndex);
                            newMapping.setCompanyId(planObj.getCompanyId());
                            LocationPlanMappingLocalServiceUtil.addLocationPlanMapping(newMapping);
                        }
                        catch (Exception e)
                        {
                            logger_.warn("Failed to create location mapping for: " + loc, e);
                        }
                    }
                }
            }
            // Handle affiliate mappings if productAffiliates parameter exists
            if (ctx.containsKey("productAffiliates") && ctx.getValue("productAffiliates") != null)
            {
                AffiliatePlanLocalServiceUtil.removeAffiliatePlanMapping(planObj.getPlanIndex());
                AffiliatePlanLocalServiceUtil.createAffiliatePlanMaping(planObj.getPlanIndex(), String.valueOf(ctx.getValue("productAffiliates")));
            }
            // Handle business rule mappings if businessRules parameter exists
            if (ctx.containsKey("businessRules") && ctx.getValue("businessRules") != null)
            {
                String businessRules = String.valueOf(ctx.getValue("businessRules"));
                String ruleCombinationLogic = String.valueOf(ctx.getValue("ruleCombinationLogic", "ALL_MUST_PASS"));
                try
                {
                    // Remove existing business rule mappings
                    PlanBusinessRuleMappingLocalServiceUtil.removePlanRuleMappings(planObj.getPlanIndex());
                    logger_.debug("Removed existing business rule mappings for plan: " + planObj.getPlanName());
                    // Add new business rule mappings if provided
                    if (businessRules != null && !businessRules.trim().isEmpty() && !"null".equals(businessRules))
                    {
                        PlanBusinessRuleMappingLocalServiceUtil.addRulesToPlan(planObj.getPlanIndex(), businessRules, ruleCombinationLogic, 1 // Default
                                                                                                                                              // priority
                        );
                        logger_.debug("Business rules updated successfully for plan: " + planObj.getPlanName());
                    }
                }
                catch (Exception e)
                {
                    logger_.warn("Failed to update business rule mappings for plan: " + planObj.getPlanName(), e);
                }
            }
            return delegateResponse;
        }
        catch (AlepoCustomException alepoException)
        {
            // Re-throw AlepoCustomException as-is to preserve the original error message
            throw alepoException;
        }
        catch (SystemException systemException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, systemException);
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, genericException);
        }
    }


    /**
     * Gets the count of active subscribers for a specific plan and location.
     * 
     * @param planIndex The plan index
     * @param locationIndex The location index
     * @return Count of active subscribers
     */
    private int getActiveSubscriberCount(long planIndex, long locationIndex)
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("PRODUCT_CATALOG.LOCATION_PLAN.COUNT_ACTIVE_SUBSCRIBERS");
            if (query == null || query.isEmpty())
            {
                logger_.warn("Query PRODUCT_CATALOG.LOCATION_PLAN.COUNT_ACTIVE_SUBSCRIBERS not found");
                return 0;
            }
            // Replace parameters in query
            long companyId = CompanyThreadLocal.getCompanyId();
            query = query.replace("${COMPANY_ID}", String.valueOf(companyId));
            query = query.replace("${PLAN_INDEX}", String.valueOf(planIndex));
            query = query.replace("${LOCATION_INDEX}", String.valueOf(locationIndex));
            List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            if (!results.isEmpty() && results.get(0) != null)
            {
                Object firstResult = results.get(0);
                // Handle both Map and direct Number results
                if (firstResult instanceof Map)
                {
                    Map<String, Object> firstRow = (Map<String, Object>) firstResult;
                    Object count = firstRow.get("subscriber_count");
                    if (count != null)
                    {
                        return ((Number) count).intValue();
                    }
                }
                else if (firstResult instanceof Number)
                {
                    // Direct number result (e.g., BigInteger from COUNT query)
                    return ((Number) firstResult).intValue();
                }
            }
        }
        catch (Exception e)
        {
            logger_.error("Failed to get subscriber count for plan " + planIndex + " and location " + locationIndex, e);
        }
        return 0;
    }
}
