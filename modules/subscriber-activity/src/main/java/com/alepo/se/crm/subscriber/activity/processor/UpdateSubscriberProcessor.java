/*
 * Alepo Copyright
 */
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
import com.alepo.se.utils.PipelineOperationsConstants;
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
 * The class UpdateSubscriberProcessor is used to update the subscriber information.
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdateSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new updated subscriber processor.
     *
     * @throws Exception the exception
     */
    public UpdateSubscriberProcessor() throws Exception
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
     * This Method will validate current affiliate state is Active or Not and will set
     * affiliateIndex (key,param) in Delegate Contex
     * 
     * @param ctx
     * @param response
     * @throws SystemException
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
}
