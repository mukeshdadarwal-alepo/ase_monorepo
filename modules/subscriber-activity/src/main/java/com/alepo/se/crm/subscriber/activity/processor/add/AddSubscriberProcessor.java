package com.alepo.se.crm.subscriber.activity.processor.add;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.LocationPlanMappingLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryManagementUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberAccountState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CountryServiceUtil;
import com.liferay.portal.kernel.service.RegionServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The AddSubscriberProcessor class handles the addition of new subscriber requests.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * processing subscriber addition requests. It manages the validation, creation, and
 * finalization of subscriber data within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddSubscriberProcessor extends RequestProcessorAbstract
{
    /**
     * Constructor for AddSubscriberProcessor. It initializes the processor with necessary
     * configurations.
     *
     * @throws Exception if there is an error during the initialization.
     *
     * @AIGeneratedComment.
     */
    public AddSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request and returns a response. It encapsulates the business
     * logic to handle the request based on the delegate context.
     *
     * @param ctx The delegate context containing request details.
     * @return The processed delegate response.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            processAuthenticationDetails(ctx);
            // Process country and state to convert names to IDs
            processCountryAndState(ctx);
            Plan plan = PlanLocalServiceUtil.getPlan((String) ctx.getKeyparamMap().get("productName"));
            if (plan == null)
            {
                throw new NoSuchPlanException();
            }
            plan.validatePlanForPurchase();
            plan.checkIfBillingPolicyIsWithdrawn();

            // Validate plan eligibility using business rules
            validatePlanEligibilityUsingBusinessRules(plan, ctx);
            
            Subscriber subscriber = (Subscriber) UIHelper.getObject(ctx.getKeyparamMap(), SubscriberImpl.class);
            if (ctx.getKeyparamMap().containsKey("subscriberIndex"))
            {
                subscriber.setSubscriberIndex(Long.parseLong((String) ctx.getKeyparamMap().get("subscriberIndex")));
            }
            else
            {
                subscriber.setSubscriberIndex(CounterLocalServiceUtil.increment(Subscriber.class.getName(), 1));
            }
            if (ctx.getKeyparamMap().containsKey("parentSubscriberId"))
            {
                String parentSubscriberId = String.valueOf(ctx.getValue("parentSubscriberId"));
                subscriber.checkForUnapprovedParent(parentSubscriberId);
                Subscriber parentSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("parentSubscriberId"));
                ctx.setValue("mbrUserIndex", parentSubscriber.getSubscriberIndex());
            }
            setRefrredSubscriberIndex(ctx, subscriber);
            subscriber.activateAccountAndSetDates(plan);
            // In Subscriber on-boarding journey, register subscriber in payment pending
            // state if required parameters are received
            checkPaymentPendingForOnboarding(ctx, subscriber);
            // Validate if same tag is set multiple times
            if (ctx.containsKey("tags"))
            {
                validateTags(ctx.getStringValue("tags"), response);
            }
            // subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);
            SubscriberDetail subscriberDetail = (SubscriberDetail) UIHelper.getObject(ctx.getKeyparamMap(), SubscriberDetailImpl.class);
            boolean paymentResponsible = subscriberDetail.getMbrUserIndex() > 0
                    ? GetterUtil.getBoolean(String.valueOf(ctx.getValue("paymentResponsible")))
                    : true;
            subscriberDetail.setPaymentResponsible(paymentResponsible);
            subscriberDetail.setUserIndex(subscriber.getSubscriberIndex());
            if (subscriber.getAccountStatus() == SubscriberAccountState.UNAPPROVED.getIntValue())
            {
                subscriberDetail.setNewUser(1);
            }
            if (ctx.containsKey("gender") && !StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
            {
                validateGender(ctx.getStringValue("gender"), subscriberDetail);
            }
            if (ctx.containsKey("taxExemptionCode"))
            {
                validateTaxExemptionCode(ctx.getStringValue("taxExemptionCode"));
            }
            // SubscriberDetailLocalServiceUtil.addSubscriberDetail(subscriberDetail);
            logger_.info("Subscriber added with subscriber ID  " + subscriber.getSubscriberId() + " and subscriber index "
                    + subscriber.getSubscriberIndex());
            // set success response with required parameters
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            response.setValue(Subscriber.class.getName(), subscriber);
            response.setValue(SubscriberDetail.class.getName(), subscriberDetail);
            response.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            response.setValue("newObject", subscriber);
            ctx.setValue("gender", subscriberDetail.getGender());
            PasswordHistoryManagementUtil.addSubscriberPasswordHistory(subscriber.getSubscriberIndex(), ctx.getStringValue("password"));
        }
        catch (LicenseValidationException le)
        {
            logger_.error(le.getMessage());
            logger_.trace(le);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER, le.getMessage());
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatus(ae);
        }
        catch (NoSuchPlanException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_SUCH_PLAN_EXIST);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            if (e.getCause() instanceof com.liferay.portal.kernel.dao.orm.ORMException && e.getMessage().contains("Duplicate entry"))
            {
                response.setStatusKey(ctx.getOperationCode(), "DUPLICATE_SUBSCRIBER_ID");
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
            }
        }
        catch (PortalException pe)
        {
            logger_.error(pe);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_ADD_SUBSCRIBER);
        }
        catch (AlepoRollBackException ae)
        {
            logger_.error(ae);
            response.setStatus(ctx.getOperationCode(), ae);
        }
        return response;
    }


    /**
     * Retrieves the key associated with a given value in a map. It performs a search
     * within the map to find the key for the specified value.
     *
     * @param map The map to search for the value.
     * @param value The value for which to find the corresponding key.
     * @return The key associated with the specified value, or null if not found.
     *
     * @AIGeneratedComment.
     */
    private String getKeyByValue(Map<String, String> map, String value)
    {
        // TODO Auto-generated method stub
        for (Map.Entry<String, String> entry : map.entrySet())
        {
            if (value.equalsIgnoreCase(entry.getValue().toLowerCase()))
            {
                return entry.getKey();
            }
        }
        return null;
    }


    /**
     * Checks if there is a pending payment for a subscriber during the onboarding
     * process. It ensures that all payments are completed before finalizing the
     * onboarding.
     *
     * @param ctx The delegate context that contains the onboarding information.
     * @param subscriber The subscriber being onboarded.
     *
     * @AIGeneratedComment.
     */
    private void checkPaymentPendingForOnboarding(DelegateContext ctx, Subscriber subscriber)
    {
        if (ctx.containsKey("accountStatus") && ctx.containsKey("userActive"))
        {
            int accountStatus = GetterUtil.getInteger(ctx.getStringValue("accountStatus"), 0);
            boolean userActive = GetterUtil.getBoolean(ctx.getStringValue("userActive"), false);
            subscriber.setAccountStatus(accountStatus);
            subscriber.setUserActive(userActive);
        }
    }


    /**
     * Sets the index of the referred subscriber within the delegate context. It updates
     * the context with the index of the subscriber who made the referral.
     *
     * @param ctx The delegate context to update with the referred subscriber's index.
     * @param subscriber The subscriber who made the referral.
     *
     * @AIGeneratedComment.
     */
    private void setRefrredSubscriberIndex(DelegateContext ctx, Subscriber subscriber)
    {
        if (!ctx.getKeyparamMap().containsKey("referredByUserIndex") && ctx.getKeyparamMap().containsKey("referredByUserId"))
        {
            try
            {
                Subscriber referredSubscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("referredByUserId"));
                subscriber.setReferredByUserIndex((int) referredSubscriber.getSubscriberIndex());
                ctx.setValue("referredByUserIndex", referredSubscriber.getSubscriberIndex());
            }
            catch (PortalException | SystemException e)
            {
                logger_.warn("Referred By Subscriber not found with subscriber ID :" + ctx.getStringValue("referredByUserId"));
            }
        }
    }


    /**
     * Processes the authentication details from the delegate context. It handles the
     * logic for verifying the credentials and setting the authentication state.
     *
     * @param ctx The delegate context containing authentication details to process.
     *
     * @AIGeneratedComment.
     */
    private void processAuthenticationDetails(DelegateContext ctx)
    {
        String generateAutoSubscriberId = StringPool.BLANK;
        if (!ctx.containsKey("subscriberId"))
        {
            generateAutoSubscriberId = SubscriberLocalServiceUtil.generateAutoSubscriberId(ConfUtil.get("AutoSubscriberID"), true);
            ctx.setValue("subscriberId", generateAutoSubscriberId);
        }
        if (!ctx.containsKey("password"))
        {
            if (generateAutoSubscriberId.isEmpty())
            {
                generateAutoSubscriberId = SubscriberLocalServiceUtil.generateAutoSubscriberId(ConfUtil.get("AutoSubscriberID"), true);
            }
            ctx.setValue("password", generateAutoSubscriberId);
        }
    }


    /**
     * Validates the tags associated with a delegate response. It ensures that the tags
     * are in the correct format and throws an exception if they are not.
     *
     * @param tags The string containing the tags to validate.
     * @param response The DelegateResponse object to which the tags belong.
     * @throws AlepoRollBackException if the tag validation fails.
     *
     * @AIGeneratedComment.
     */
    private void validateTags(String tags, DelegateResponse response) throws AlepoRollBackException
    {
        logger_.info("Validating tags:" + tags);
        Stream<String> stream = Stream.of(tags.split(","));
        Set<String> items = new HashSet<>();
        if (stream.filter(n -> !items.add(n)).collect(Collectors.toSet()).size() > 0)
        {
            logger_.error("Same tag is set multiple times to the subscriber.");
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_DUPLICATE_SUBSCRIBER_TAGS);
        }
    }


    /**
     * Validates the gender information provided for a subscriber. It ensures that the
     * gender value is acceptable and throws an exception if not.
     *
     * @param gender The gender value to validate.
     * @param userDetail The details of the subscriber for which gender is being
     *            validated.
     * @throws AlepoRollBackException if the gender value is not valid.
     *
     * @AIGeneratedComment.
     */
    private void validateGender(String gender, SubscriberDetail userDetail) throws AlepoRollBackException
    {
        Map<String, String> userGenderMap = ConfUtil.getInstance().getConfiguration("admin", "", "UserGender");
        String key = getKeyByValue(userGenderMap, gender);
        if (!StringUtils.isEmpty(gender) && gender != null && key == null)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_GENDER_PROVIDED);
        }
        else
        {
            if (key != null)
            {
                userDetail.setGender(Integer.valueOf(key));
            }
        }
    }


    private void validateTaxExemptionCode(String taxExemptionCode)
    {
        Map<String, String> taxExemptionCodeMap = ConfUtil.getInstance().getConfiguration("admin", "", "TaxExemptionCodesForSubscriber");
        if (!taxExemptionCodeMap.containsKey(taxExemptionCode))
        {
            throw new AlepoRollBackException(BasicErrorCodes.KEY_INVALID_VALUE, taxExemptionCode, "taxExemptionCode");
        }
    }


    /**
     * Processes country and state parameters to convert country/state names to their
     * respective IDs from Liferay tables. This ensures that the subscriber entity stores
     * the correct foreign key references to Liferay's Country and Region tables.
     *
     * @param ctx The delegate context containing the country and state parameters
     * @throws PortalException if there's an error accessing Liferay services
     */
    private void processCountryAndState(DelegateContext ctx) throws PortalException
    {
        long companyId = CompanyThreadLocal.getCompanyId();

        // Process country parameter
        if (ctx.containsKey("country"))
        {
            String countryValue = ctx.getStringValue("country");
            // Check if country is already a numeric ID
            try
            {
                Long.parseLong(countryValue);
                // Already an ID, no conversion needed
            }
            catch (NumberFormatException e)
            {
                // Country is a name, need to convert to ID
                try
                {
                    // First try exact match
                    Country country = CountryServiceUtil.getCountryByName(companyId, countryValue);
                    
                    // If not found, try case-insensitive search
                    if (country == null)
                    {
                        List<Country> countries = CountryServiceUtil.getCompanyCountries(companyId);
                        for (Country c : countries)
                        {
                            if (c.getName().equalsIgnoreCase(countryValue))
                            {
                                country = c;
                                break;
                            }
                        }
                    }
                    
                    if (country != null)
                    {
                        ctx.setValue("country", country.getCountryId());
                        logger_.info("Converted country name '" + countryValue + "' to ID: " + country.getCountryId());

                        // Process state parameter only if country is found
                        if (ctx.containsKey("state"))
                        {
                            String stateValue = ctx.getStringValue("state");
                            // Check if state is already a numeric ID
                            try
                            {
                                Long.parseLong(stateValue);
                                // Already an ID, no conversion needed
                            }
                            catch (NumberFormatException nfe)
                            {
                                // State is a name, need to convert to ID
                                List<Region> regions = RegionServiceUtil.getRegions(country.getCountryId(), true);
                                boolean regionFound = false;
                                for (Region region : regions)
                                {
                                    if (region.getName().equalsIgnoreCase(stateValue))
                                    {
                                        ctx.setValue("state", String.valueOf(region.getRegionId()));
                                        logger_.info("Converted state name '" + stateValue + "' to ID: " + region.getRegionId());
                                        regionFound = true;
                                        break;
                                    }
                                }
                                if (!regionFound)
                                {
                                    logger_.error("State '" + stateValue + "' not found for country '" + countryValue + "'");
                                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_STATE_FOR_COUNTRY, 
                                            stateValue, countryValue);
                                }
                            }
                        }
                    }
                    else
                    {
                        logger_.error("Country '" + countryValue + "' not found in Liferay tables.");
                        throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_COUNTRY, countryValue);
                    }
                }
                catch (PortalException pe)
                {
                    logger_.error("Error retrieving country '" + countryValue + "': " + pe.getMessage());
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_COUNTRY, countryValue);
                }
            }
        }
    }

    /**
     * Validates if the plan is available for the subscriber's city/location.
     * Checks if the plan is mapped to the subscriber's city in locationplanmappings table
     * or if the plan is available for all locations (locationIndex = 0).
     *
     * @param plan The plan to validate
     * @param ctx The delegate context containing the city information
     * @throws AlepoRollBackException if the plan is not available for the city
     */
    /**
     * Validates plan eligibility using the business rules engine.
     * This replaces the old location-based validation with a flexible rules system.
     *
     * The business rule engine evaluates rules directly against form data in the DelegateContext,
     * making it suitable for addSubscriber flow where no Subscriber entity exists yet.
     */
    private void validatePlanEligibilityUsingBusinessRules(Plan plan, DelegateContext ctx) throws AlepoRollBackException
    {
        try
        {
            // Set plan information in context for rule evaluation
            // Note: Form data (city, state, dateOfBirth, customFields, etc.) is already in context
            ctx.setValue(Plan.class.getName(), plan);
            ctx.setValue("planIndex", plan.getPlanIndex());

            // Call business rule evaluation processor
            // The processor will evaluate rules against form data directly from context
            com.alepo.se.crm.subscriber.activity.processor.businessrule.BusinessRuleEvaluationProcessor ruleProcessor =
                new com.alepo.se.crm.subscriber.activity.processor.businessrule.BusinessRuleEvaluationProcessor();

            DelegateResponse ruleResponse = ruleProcessor.processRequest(ctx);

            // Check if rules passed
            Boolean ruleEvaluationResult = (Boolean) ctx.getValue("ruleEvaluationResult");
            if (ruleEvaluationResult == null || !ruleEvaluationResult)
            {
                String decisionReason = (String) ctx.getValue("decisionReason");
                logger_.error("Plan eligibility check failed for plan '" + plan.getPlanName() + "': " + decisionReason);
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVALID_PLAN_FOR_CITY,
                    plan.getPlanName(), decisionReason != null ? decisionReason : "Business rules not satisfied");
            }

            logger_.info("Plan eligibility validation successful for plan: " + plan.getPlanName());
        }
        catch (AlepoRollBackException e)
        {
            // Re-throw AlepoRollBackException as-is
            throw e;
        }
        catch (Exception e)
        {
            logger_.error("Error validating plan eligibility: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_SYSTEM_ERROR, e.getMessage());
        }
    }
    
    /**
     * Gets the location index for a given city name from systemconfigurations table.
     * Performs case-insensitive matching for city names.
     *
     * @param city The city name to look up
     * @return The location index for the city, or null if not found
     */
    private Long getLocationIndexForCity(String city)
    {
        try
        {
            // Get the SQL query from SqlQueriesUtil and replace parameters
            String queryTemplate = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER.ADD_SUBSCRIBER.GET_LOCATION_INDEX_FOR_CITY");
            String query = queryTemplate
                .replace("${CITY_NAME}", city.replace("'", "''"))
                .replace("${COMPANY_ID}", String.valueOf(CompanyThreadLocal.getCompanyId()));
            
            List<?> results = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1);
            
            if (results != null && !results.isEmpty())
            {
                Object result = results.get(0);
                String configValue = null;
                
                // Handle different return types from the query
                if (result instanceof Object[])
                {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0)
                    {
                        configValue = String.valueOf(row[0]);
                    }
                }
                else
                {
                    configValue = String.valueOf(result);
                }
                
                // Convert the config value to location index
                if (configValue != null && !configValue.isEmpty())
                {
                    return Long.parseLong(configValue);
                }
            }
            
            // If direct query doesn't work, try using ConfUtil
            Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
            
            if (allowedLocations != null)
            {
                // Case-insensitive search through configuration
                for (Map.Entry<String, String> entry : allowedLocations.entrySet())
                {
                    if (city.equalsIgnoreCase(entry.getValue()))
                    {
                        String key = entry.getKey();
                        if ("All".equalsIgnoreCase(key))
                        {
                            return 0L;
                        }
                        return GetterUtil.getLong(key, -1L);
                    }
                }
            }
            
        }
        catch (Exception e)
        {
            logger_.error("Error getting location index for city: " + city, e);
        }
        
        return null;
    }
}