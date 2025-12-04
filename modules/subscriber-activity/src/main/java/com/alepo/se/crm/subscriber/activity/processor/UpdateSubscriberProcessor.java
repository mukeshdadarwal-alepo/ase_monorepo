package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The UpdateSubscriberProcessor class is responsible for processing subscriber update
 * requests. It extends the functionality of RequestProcessorAbstract to provide specific
 * implementations required for updating subscriber details in the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UpdateSubscriberProcessor. It initializes the processor prepared to
     * handle subscriber update requests. If the initialization fails, it may throw an
     * exception to indicate that the processor cannot be used.
     *
     * @throws Exception if there is an issue with the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public UpdateSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a request based on the provided delegate context. This method
     * orchestrates various validation and processing steps to handle the request.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object encapsulating the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        if (ctx.containsKey("newUserId"))
        {
            if (!StringUtils.isEmpty("" + ctx.getValue("newUserId")))
            {
                ctx.setValue("subscriberId", ctx.getValue("newUserId"));
            }
        }
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            if (ctx.containsKey("affiliateName"))
            {
                validateAffiliateState(ctx, response);
            }
            // Validate if same tag is set multiple times
            if (ctx.containsKey("tags"))
            {
                validateTags(ctx.getStringValue("tags"), response);
            }
            if (ctx.containsKey("preferredCurrency") && StringUtils.isNotBlank(ctx.getStringValue("preferredCurrency")))
            {
                validatePreferredCurrency(ctx, response);
            }
            if (ctx.containsKey("pin") && StringUtils.isNotBlank(ctx.getStringValue("pin")))
            {
                ctx.setValue("pin", encryptPIN(ctx.getStringValue("pin")));
            }
            if (ctx.containsKey("gender") && !StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
            {
                if (validateGender(ctx.getStringValue("gender"), response, ctx) == false)
                {
                    return response;
                }
            }
            if (ctx.containsKey("taxExemptionCode"))
            {
                validateTaxExemptionCode(ctx.getStringValue("taxExemptionCode"));
            }
            if (!ctx.containsKey("ENTITY"))
            {
                logger_.info("ENTITY key missing in request.. getting from Operation History");
                DynamicQuery query = OperationsEventLocalServiceUtil.dynamicQuery()
                        .add(RestrictionsFactoryUtil.ilike("commandName", ctx.getOperationCode()));
                List<Object> resultList = OperationsEventLocalServiceUtil.dynamicQuery(query);
                if (resultList.size() > 0)
                {
                    OperationsEvent oh = (OperationsEvent) resultList.get(0);
                    String eventClass = oh.getEntityClass();
                    if (StringUtils.isEmpty(eventClass))
                    {
                        throw new Exception("OperationEvent class not configured for [command=" + ctx.getOperationCode() + "]");
                    }
                    ctx.setValue("ENTITY", eventClass);
                }
                else
                {
                    throw new Exception("OperationEvent not configured for [command=" + ctx.getOperationCode() + "]");
                }
            }
            String entiryClasses = String.valueOf(ctx.getValue("ENTITY"));
            String entiryClassesArray[] = GetterUtil.getString(entiryClasses).split(",");
            for (String entityClass : entiryClassesArray)
            {
                if (!ctx.containsKey(entityClass))
                {
                    throw new Exception(SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
                }
                Object oldObject = ctx.getValue(entityClass);
                Class<?> entity = Class.forName(entityClass);
                Object entityImplObj = UIHelper.getObjectByType(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(entity));
                logger_.debug("Entity Object : " + entityImplObj);
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                Object actualImplObj = BeanUtils.cloneBean(ctx.getValue(entityClass));
                UIHelper.copyBean(actualImplObj, entityImplObj, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
                Method updateMethod = entityUtilClass.getMethod("update" + entity.getSimpleName(), entity);
                if (oldObject == actualImplObj)
                {
                    logger_.debug("old and new objects references are same ..");
                }
                else
                {
                    logger_.debug("old and new objects references are different ..");
                }
                // SER-8457 Skipping update Tags when updated from UpdatePersonalDetails
                // API
                try
                {
                    if (ctx.containsKey("tags") && !StringPoolExt.SOURCE_ADMIN.equalsIgnoreCase(ctx.getSource()))
                    {
                        Object oldTags = BeanUtils.getProperty(oldObject, "tags");
                        BeanUtils.setProperty(actualImplObj, "tags", oldTags);
                        ctx.getKeyparamMap().put("tags", oldTags);
                    }
                }
                catch (Exception exception)
                {
                    logger_.error("Error while updating tags ", exception);
                }
                if (ctx.containsKey("email") && operation.equalsIgnoreCase(PipelineOperationsConstants.UPDATECONTACTDETAILS))
                {
                    Method method = oldObject.getClass().getMethod("getEmail");
                    Object oldValue = method.invoke(oldObject);
                    if (!oldValue.toString().equalsIgnoreCase(ctx.getStringValue("email")))
                    {
                        ctx.setValue("oldEmail", oldValue.toString());
                        ctx.setValue("newEmail", ctx.getValue("email"));
                    }
                    else
                        ctx.setValue("skipEmail", true);
                }
                if (ctx.containsKey("referredByUserIndex") && StringUtils.isNotBlank(ctx.getStringValue("referredByUserIndex")))
                {
                    try
                    {
                        // Get current subscriber and new referredByUserIndex value
                        long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
                        int newReferredByUserIndex = Integer.parseInt(ctx.getStringValue("referredByUserIndex"));
                        // Get and update current subscriber
                        Subscriber currentUser = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
                        int oldReferredByUserIndex = currentUser.getReferredByUserIndex();
                        currentUser.setReferredByUserIndex(newReferredByUserIndex);
                        SubscriberLocalServiceUtil.updateSubscriber(currentUser);
                        // If this is a new referral (was null or 0 before), increment
                        // referral count of referrer
                        if ((oldReferredByUserIndex == 0 || oldReferredByUserIndex == Integer.MIN_VALUE) && newReferredByUserIndex > 0)
                        {
                            Subscriber referrer = SubscriberLocalServiceUtil.getSubscriber(newReferredByUserIndex);
                            if (referrer != null)
                            {
                                referrer.setReferralCount(referrer.getReferralCount() + 1);
                                SubscriberLocalServiceUtil.updateSubscriber(referrer);
                                logger_.info("Incremented referralCount for user " + newReferredByUserIndex);
                            }
                        }
                    }
                    catch (Exception e)
                    {
                        logger_.error("Error updating referral information: " + e.getMessage(), e);
                    }
                }
                ctx.setValue("newObject", actualImplObj);
                Object oObj = BeanUtils.cloneBean(oldObject);
                ctx.overRideOldObjectValue("oldObject", oObj);
                if (actualImplObj instanceof Subscriber)
                {
                    checkRoleValidation(ctx, (Subscriber) oObj, (Subscriber) actualImplObj);
                    ctx.setValue("subscriberIndex", String.valueOf(((Subscriber) actualImplObj).getSubscriberIndex()));
                    ctx.setValue(Subscriber.class.getName(), actualImplObj);
                    // if password is set to update then skip it
                    if (ctx.containsKey("password") && StringUtils.isNotBlank("password"))
                    {
                        logger_.info("password can not be updated with any other API rather then changepassword");
                        ((Subscriber) actualImplObj).setPassword(String.valueOf(((Subscriber) oObj).getPassword()));
                    }
                }
                else if (actualImplObj instanceof SubscriberDetail)
                {
                    ctx.setValue(SubscriberDetail.class.getName(), actualImplObj);
                    if (!areUserCategoryAndSubCategoryValid(response, ctx))
                    {
                        return response;
                    }
                    // Skip updating sensitive payment fields
                    protectSensitivePaymentFields(ctx, oldObject, actualImplObj);
                }
                logger_.debug("updateMethod=" + updateMethod.getName());
                updateMethod.invoke(null, actualImplObj);
            }
        }
        catch (AlepoRollBackException ae)
        {
            logger_.error(ae);
            response.setStatusKey(operation, ae.getErrorMessage(), "Failed to update subscriber");
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED, "Failed to update subscriber");
        }
        catch (InvocationTargetException invoTarget)
        {
            if (invoTarget.getCause() instanceof AlepoRollBackException)
            {
                logger_.error(invoTarget.getMessage());
                logger_.trace(invoTarget);
                response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUBSCRIBER_ID_NOT_ALLOWED_FOR_UPDATE,
                        "Failed to update subscriber");
            }
        }
        catch (Throwable e)
        {
            logger_.error(e.getMessage(), e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED, "Failed to update subscriber");
        }
        return response;
    }


    /**
     * Checks if the user category and subcategory within the context data are valid. The
     * validation results are updated in the response object.
     *
     * @param response The delegate response to record the validation results.
     * @param contextData The delegate context containing the user category and
     *            subcategory data.
     * @return True if both category and subcategory are valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean areUserCategoryAndSubCategoryValid(DelegateResponse response, DelegateContext contextData)
    {
        logger_.debug("Validating the user category and user sub-category");
        try
        {
            new CheckAndValidateValuesProcessor().validateCategoryAndSubCategory(response, contextData);
        }
        catch (AlepoCustomException exception)
        {
            logger_.error("Validation failed" + exception.getErrorMessage());
            return false;
        }
        return SubscriberActivityErrorKeys.KEY_SUCCESS.equals(response.getStatusKey());
    }


    /**
     * Validates the gender value against the system's accepted values. The validation
     * result is reflected in the response, and context may be used for additional checks.
     *
     * @param gender The gender value to validate.
     * @param response The delegate response to be updated with the validation result.
     * @param ctx The delegate context that may contain additional validation information.
     * @return True if the gender is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("static-access")
    private boolean validateGender(String gender, DelegateResponse response, DelegateContext ctx)
    {
        Map<String, String> userGenderMap = ConfUtil.getInstance().getConfiguration("admin", "", "UserGender");
        String key = getKeyByValue(userGenderMap, gender);
        if (!StringUtils.isEmpty(gender) && gender != null && key == null)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_GENDER_PROVIDED);
            return false;
        }
        else
        {
            if (key != null)
            {
                ctx.setValue("gender", key);
            }
            return true;
        }
    }


    /**
     * Retrieves the key associated with the given value from a map. If the value is not
     * found, null is returned.
     *
     * @param map The map from which to find the key.
     * @param value The value for which the key needs to be found.
     * @return The key corresponding to the given value, or null if the value is not
     *         found.
     *
     * @AIGeneratedComment.
     */
    private String getKeyByValue(Map<String, String> map, String value)
    {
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
     * Validates the preferred currency setting in the delegate context. The response is
     * updated with the outcome of the validation.
     *
     * @param ctx The delegate context containing the preferred currency information.
     * @param response The delegate response to be updated with the validation results.
     *
     * @AIGeneratedComment.
     */
    private void validatePreferredCurrency(DelegateContext ctx, DelegateResponse response)
    {
        if (ctx.containsKey("subscriberIndex"))
        {
            Long userIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
            try
            {
                SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
                logger_.info("User to update the preferred Currency" + subscriberDetail);
                if (!subscriberDetail.getPreferredCurrency().equalsIgnoreCase(ctx.getStringValue("preferredCurrency")))
                {
                    logger_.info("New updateble preferredCurrency : " + ctx.getStringValue("preferredCurrency"));
                    double unpaidAmount = 0f;
                    DynamicQuery dynamicQuery = BillsLocalServiceUtil.dynamicQuery();
                    dynamicQuery.add(RestrictionsFactoryUtil.eq("userIndex", GetterUtil.getLong(ctx.getStringValue("subscriberIndex"))));
                    dynamicQuery.add(RestrictionsFactoryUtil.ne("unpaidAmount", unpaidAmount));
                    try
                    {
                        List<Bills> billsList = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
                        if (billsList.size() != 0)
                        {
                            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_BILL_IS_PENDING_CURRENCY_CAN_NOT_BE_CHANGED);
                        }
                    }
                    catch (SystemException e)
                    {
                        logger_.error("Error occured " + e.getMessage());
                    }
                }
            }
            catch (Exception ex)
            {
                logger_.error("Error occured " + ex.getMessage());
            }
        }
    }


    /**
     * Validates the format and content of the provided tags string. If the tags are
     * invalid, the response is updated with the appropriate error message.
     *
     * @param tags The string containing tags to be validated.
     * @param response The delegate response to be updated based on the validation
     *            results.
     *
     * @AIGeneratedComment.
     */
    private void validateTags(String tags, DelegateResponse response)
    {
        logger_.info("Validating tags:" + tags);
        Stream<String> stream = Stream.of(tags.split(","));
        Set<String> items = new HashSet<>();
        if (stream.filter(n -> !items.add(n)).collect(Collectors.toSet()).size() > 0)
        {
            logger_.error("Same tag is set multiple times to the subscriber.");
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_DUPLICATE_SUBSCRIBER_TAGS);
        }
    }


    /**
     * Validates the state of the affiliate associated with the delegate context. Updates
     * the response with validation results and may throw an exception if validation
     * fails.
     *
     * @param ctx The delegate context containing the affiliate information.
     * @param response The delegate response to be updated with validation results.
     * @throws SystemException If the affiliate state is invalid or cannot be determined.
     *
     * @AIGeneratedComment.
     */
    private void validateAffiliateState(DelegateContext ctx, DelegateResponse response) throws SystemException
    {
        if (StringUtils.isNotEmpty(ctx.getStringValue("affiliateName")))
        {
            String affiliateName = ctx.getStringValue("affiliateName");
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
            if (affiliates != null)
            {
                ctx.setValue("affiliateIndex", affiliates.getAffiliateIndex());
                int currentStatus = affiliates.getAccountStatus();
                if (currentStatus != AffiliateState.Active.getIntValue())
                {
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_OPERATION_NOT_ALLOWED_AFFILIATE_NOT_ACTIVE, affiliateName);
                }
            }
        }
    }


    /**
     * Validates the role of the subscriber based on the context and the changes between
     * the old and new subscriber objects.
     *
     * @param ctx The delegate context containing environmental data for the validation.
     * @param oldObject The original subscriber object before the update.
     * @param actualImplObj The updated subscriber object to be validated.
     *
     * @AIGeneratedComment.
     */
    private void checkRoleValidation(DelegateContext ctx, Subscriber oldObject, Subscriber actualImplObj)
            throws AlepoCustomException, AlepoRollBackException
    {
        int daysInterval = 0;
        if (actualImplObj.getExpiryDate() != null && oldObject.getExpiryDate() != null)
        {
            daysInterval = DateUtil.daysBetween(oldObject.getExpiryDate(), actualImplObj.getExpiryDate());
        }
        Map<String, String> stcSysConf = ConfUtil.getInstance().getKeyValues("[OperationParameterLimit]", "admin.conf");
        if (stcSysConf != null && stcSysConf.containsKey("UpdateAccountInformation"))
        {
            String updateAccountInformationConf = stcSysConf.get("UpdateAccountInformation");
            if (StringUtils.isNotBlank(updateAccountInformationConf))
            {
                logger_.info("SystemConfiguration found for Update Account Information operations");
                User user = ctx.getUser();
                List<Role> userRoles = user.getRoles();
                for (Role userRole : userRoles)
                {
                    String roleName = userRole.getName();
                    logger_.debug("Role Name : " + roleName);
                    int expIntervalConfDays = getRoleConfiguration(updateAccountInformationConf, roleName);
                    if (expIntervalConfDays != 0 && daysInterval > expIntervalConfDays)
                    {
                        throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MAX_VALIDITY_EXTENSION_FOR_THIS_USER_DAYS);
                    }
                }
            }
        }
    }


    /**
     * Retrieves the configuration value for a specific role based on the provided
     * configuration key. It throws an exception if the configuration cannot be retrieved
     * or is invalid.
     *
     * @param updateAccountInformationConf The configuration key for updating account
     *            information.
     * @param roleName The name of the role for which the configuration is being
     *            retrieved.
     * @return The configuration value as an integer.
     * @throws AlepoRollBackException If the configuration retrieval fails or is invalid.
     *
     * @AIGeneratedComment.
     */
    private int getRoleConfiguration(String updateAccountInformationConf, String roleName) throws AlepoRollBackException
    {
        int configValue = 0;
        try
        {
            String[] rows = updateAccountInformationConf.split(StringPool.SEMICOLON);
            for (String row : rows)
            {
                String[] roleConf = row.split(Pattern.quote(StringPool.PERIOD));
                String configRole = roleConf[0];
                String conf = roleConf[1];
                if (configRole.equals(roleName))
                {
                    logger_.info("Role Name found.");
                    configValue = Integer.parseInt(conf.split(StringPool.EQUAL)[1]);
                    break;
                }
            }
        }
        catch (Exception e)
        {
            throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_CONFIG_PARAM_MISSING);
        }
        return configValue;
    }


    /**
     * Encrypts the provided Personal Identification Number (PIN) using the system's
     * encryption algorithm.
     *
     * @param pin The plain text PIN to be encrypted.
     * @return The encrypted PIN as a String.
     *
     * @AIGeneratedComment.
     */
    private String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return null;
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
     * Protects sensitive payment fields from being updated by preserving their original
     * values. This method ensures that critical payment information cannot be modified
     * through general subscriber update operations.
     *
     * @param ctx The delegate context containing the update request
     * @param oldObject The original object before updates
     * @param actualImplObj The object being updated
     *
     * @AIGeneratedComment.
     */
    private void protectSensitivePaymentFields(DelegateContext ctx, Object oldObject, Object actualImplObj)
    {
        // Define sensitive payment fields as a static set for better performance
        final Set<String> SENSITIVE_PAYMENT_FIELDS = Set.of("paymentGatewayIndex", "isAutoDebitEnabled", "paymentGatewayCustomerId",
                "paymentGatewayTokenId", "paymentTransactionIdentifier");
        // Early return if no sensitive fields are present in the request
        boolean hasSensitiveFields = SENSITIVE_PAYMENT_FIELDS.stream().anyMatch(ctx::containsKey);
        if (!hasSensitiveFields)
        {
            return;
        }
        // Process only the sensitive fields that are present in the context
        SENSITIVE_PAYMENT_FIELDS.stream().filter(ctx::containsKey)
                .forEach(sensitiveField -> restoreOriginalFieldValue(ctx, oldObject, actualImplObj, sensitiveField));
    }


    /**
     * Restores the original value of a sensitive field to prevent unauthorized updates.
     *
     * @param ctx The delegate context
     * @param oldObject The original object
     * @param actualImplObj The object being updated
     * @param fieldName The name of the field to restore
     */
    private void restoreOriginalFieldValue(DelegateContext ctx, Object oldObject, Object actualImplObj, String fieldName)
    {
        try
        {
            logger_.info("Skipping update of sensitive payment field: " + fieldName);
            Object oldValue = BeanUtils.getProperty(oldObject, fieldName);
            BeanUtils.setProperty(actualImplObj, fieldName, oldValue);
            // Update context map to maintain consistency
            ctx.getKeyparamMap().put(fieldName, oldValue);
        }
        catch (Exception e)
        {
            logger_.error("Error while skipping update of sensitive field: " + fieldName);
        }
    }
}
