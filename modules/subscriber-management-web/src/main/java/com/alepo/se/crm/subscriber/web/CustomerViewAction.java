package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.BillingInfo;
import com.alepo.se.crm.subscriber.pojo.ContractInfo;
import com.alepo.se.crm.subscriber.pojo.CustomerViewPojo;
import com.alepo.se.crm.subscriber.pojo.SubscriptionDetails;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.google.gson.Gson;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.Base64;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.struts.model.ActionForward;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletSession;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The CustomerViewAction class is a portlet that provides the view logic for
 * customer-related actions. It extends GenericPortlet, leveraging the portlet API for
 * handling requests and responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CustomerViewAction extends GenericPortlet
{

    /**
     * A formatter for parsing and formatting dates in the admin-specific configuration
     * format. This formatter combines both date and time patterns as specified in the
     * configuration.
     *
     * @AIGeneratedComment.
     */
    private static final SimpleDateFormat df = new SimpleDateFormat(ConfUtil.get("admin.date.format") + " " + ConfUtil.get("admin.time.format"));
    private static boolean isViewEnabled = GetterUtil
            .getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));

    
    /**
     * Decodes a Base64 encoded string parameter from the request.
     * 
     * @param request The request containing the encoded parameter
     * @param paramName The name of the parameter to decode
     * @return The decoded string value, or null if not found
     */
    private String decodeParameter(RenderRequest request, String paramName) {
        String encodedValue = request.getParameter(paramName);
        if (encodedValue != null) {
            try {
                return new String(Base64.decode(encodedValue));
            } catch (Exception e) {
                logger.error("Error decoding parameter " + paramName, e);
                return null;
            }
        }
        return null;
    }

    /**
     * Processes a specific action request for a given entity and constructs a response.
     * This method handles custom logic associated with the action request, utilizing the
     * provided URL and entity class to generate an appropriate response.
     *
     * @param actionRequest The action request to process.
     * @param url The PortletURL to use in processing the request.
     * @param entity The class of the entity related to the request.
     * @return An instance of ActionResponseClass representing the processed response.
     * @throws Exception if a general exception occurs during processing.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        logger.trace("Opration name :" + actionRequest.getParameter(StringPoolExt.CMD));
        String cmd = actionRequest.getParameter(StringPoolExt.CMD);
        if ("getBanksBySubscriberIdentiferAndCategory".equals(cmd))
        {
            return getBanksBySubscriberIdentiferAndCategory(actionRequest);
        }
        if ("getServiceTokenFromPlan".equals(cmd))
        {
            return getServiceTokenFromPlan(actionRequest);
        }
        String operationIdentifer = ParamUtil.getString(actionRequest, "operationIdentifer", StringPool.BLANK);
        if ("processMultiple".equalsIgnoreCase(operationIdentifer))
        {
            return processMultiple(actionRequest, url, entity);
        }
        else
        {
            DelegateContext ctx = createContext(actionRequest);
            return processOperation(ctx);
        }
    }


    /**
     * Retrieves banks associated with a subscriber's identifier and category from an
     * action request. This method processes the action request to extract the
     * subscriber's identifier and category and fetches the corresponding banks.
     *
     * @param actionRequest The action request containing the subscriber's identifier and
     *            category.
     * @return An instance of ActionResponseClass with the list of banks.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass getBanksBySubscriberIdentiferAndCategory(ActionRequest actionRequest)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        actionResponseClass.setStatusCode(9999);
        actionResponseClass.setStatusText(SubscriberManagementErrorKeys.KEY_FAILED);
        Gson gson = new Gson();
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        Map<String, String> bankCategoryMap = ConfUtil.getInstance().getKeyValues("BankCategory", "admin.conf");
        String bankCategoryName = null;
        String subscriptionIdentifierForBanks = actionRequest.getParameter("subscriptionIdentifierForBanks");
        String bankCategory = actionRequest.getParameter("bankCategory");
        String subscriberIndex = actionRequest.getParameter("subscriberIndex");
        String subscriptionIdentifier = StringPool.BLANK;
        String subscriptionIdentifierValue = StringPool.BLANK;
        List<BankInstances> bankinstances = new ArrayList<BankInstances>();
        List<Object> bankCategoryList = new ArrayList<Object>();
        try
        {
            if (StringUtils.isNotBlank(subscriptionIdentifierForBanks))
            {
                subscriptionIdentifier = subscriptionIdentifierForBanks.split("-")[1];
                subscriptionIdentifierValue = subscriptionIdentifierForBanks.split("-")[0];
                logger.trace("Bank instances lsit for identifer-- " + subscriptionIdentifier + " ---- " + bankinstances.toString());
                List<BankInstances> bankInstanceList = BankInstancesLocalServiceUtil.fetchSubscriberAllBankUsingIndetifier(subscriptionIdentifier,
                        subscriptionIdentifierValue, GetterUtil.getLong(subscriberIndex, 0));
                for (BankInstances obj : bankInstanceList)
                {
                    int bankcategory = BankTypesLocalServiceUtil.getBankCategory(obj.getBankTypeIndex());
                    bankCategoryName = bankCategoryMap.get(bankcategory + "");
                    Date validity = obj.getValidityDate();
                    boolean isBankValid = validity.after(new Date());
                    if ((("MMS".equals(bankCategoryName) && "SMS".equals(bankCategory)) || bankCategoryName.equals(bankCategory)) && isBankValid)
                    {
                        Map<String, String> bankObject = getBankObject(obj);
                        bankCategoryList.add(bankObject);
                    }
                }
                logger.trace("Bank category instances lsit for category-- " + bankCategory + " ---- " + bankCategoryList.toString());
                String jsonBanksList = gson.toJson(bankCategoryList);
                jsonObject.put("jsonBanksList", jsonBanksList);
                actionResponseClass.setAdditionalAttributes(jsonObject);
                actionResponseClass.setStatusCode(0);
                actionResponseClass.setStatusText("Request Processed Successfully");
            }
        }
        catch (PortalException e)
        {
            actionResponseClass.setStatusCode(9999);
            actionResponseClass.setStatusText("Error");
            logger.error(e);
        }
        catch (SystemException e)
        {
            actionResponseClass.setStatusCode(9999);
            actionResponseClass.setStatusText("Error");
            logger.error(e);
        }
        catch (Throwable e)
        {
            logger.debug("error in fetch::" + e.getMessage());
            logger.error(e);
        }
        return actionResponseClass;
    }


    /**
     * Retrieves a map representation of a bank object. This method extracts properties
     * from a BankInstances object and returns them as a map.
     *
     * @param obj The BankInstances object to convert to a map.
     * @return A map containing the properties of the bank object.
     * @throws PortalException if a portal-specific exception occurs.
     * @throws SystemException if a system-level exception occurs.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getBankObject(BankInstances obj) throws PortalException, SystemException
    {
        /**
         * Initializes a HashMap to store bank object properties as key-value pairs.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> bankObject = new HashMap<String, String>();
        bankObject.put("bankName", obj.getBankName());
        bankObject.put("validityDate", obj.getValidityDateStringified());
        bankObject.put("bankInstanceIndex", obj.getBankInstanceIndex() + "");
        bankObject.put("isCreditLimitUsed", obj.getIsCreditLimitUsed() + "");
        bankObject.put("totalWithUnit", obj.getTotalWithUnit());
        bankObject.put("usageWithUnit", obj.getUsageWithUnit());
        bankObject.put("usagePercentage", obj.getUsedBalancePercentage());
        bankObject.put("creditLimitString", obj.getCreditLimitString());
        bankObject.put("creditLineValidity", obj.getCreditLineValidity());
        bankObject.put("creditLimitUsed", obj.getCreditLimitUsed());
        bankObject.put("isUnlimitedBank", obj.getIsUnlimitedBank() + "");
        // bankObject.put("bankType", obj.getBankType());
        return bankObject;
    }


    /**
     * Handles the rendering of specific portlet components based on the render request.
     * This method processes the render request and prepares the render response
     * accordingly.
     *
     * @param renderRequest The render request with the necessary context for rendering.
     * @param renderResponse The render response to be populated with rendering data.
     * @throws IOException if an input or output exception occurs.
     * @throws PortletException if a portlet processing error occurs.
     *
     * @AIGeneratedComment.
     */
    public void renderSpecific(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        String cmd = renderRequest.getParameter("CMD");
        if (cmd == null)
        {
            cmd = "view";
        }
        
        // Decode Base64 encoded parameters
        String recId = null;
        String encodedRecId = renderRequest.getParameter("recId");
        if (encodedRecId != null) {
            try {
                recId = new String(Base64.decode(encodedRecId));
            } catch (Exception e) {
                logger.error("Error decoding recId: " + e.getMessage(), e);
                recId = encodedRecId; // Fallback to encoded value if decoding fails
            }
        }
        
        // setting user index as recId in session object for recently viewed 360 customer
        PortletSession session = renderRequest.getPortletSession();
        if (recId == null)
        {
            try
            {
                String encodedUserId = renderRequest.getParameter("userId");
                if(encodedUserId != null) {
                    String subscriberId = new String(Base64.decode(encodedUserId));
                    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                    recId = String.valueOf(subscriber.getSubscriberIndex());
                }
            }
            catch (NoSuchSubscriberException | SystemException e)
            {
                logger.debug("User id not found ");
            }
        }
        if (recId == null || StringUtils.isEmpty(recId))
        {
            recId = (String) session.getAttribute("sessionRecId", PortletSession.APPLICATION_SCOPE);
        }
        if (null == session.getAttribute("sessionRecId", PortletSession.APPLICATION_SCOPE))
        {
            session.setAttribute("sessionRecId", recId, PortletSession.APPLICATION_SCOPE);
        }
        /**
         * Initializes a HashMap to store the recent view history as key-value pairs.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> recentViewMap = new HashMap<String, String>();
        if (session.getAttribute("recentViewMap", PortletSession.APPLICATION_SCOPE) == null)
        {
            session.setAttribute("recentViewMap", recentViewMap, PortletSession.APPLICATION_SCOPE);
        }
        recentViewMap = (Map<String, String>) session.getAttribute("recentViewMap", PortletSession.APPLICATION_SCOPE);
        Date d = new Date();
        recentViewMap.put(recId, df.format(d));
        session.setAttribute("recentViewMap", recentViewMap, PortletSession.APPLICATION_SCOPE);
        // end here
        CustomerViewPojo customerPojo = null;
        if (cmd != null && (cmd.equals("view") || cmd.equals("360head")))
        {
            String userIndex = recId;
            logger.debug("cmd: view, userIndex: " + userIndex);
            if (StringUtils.isEmpty(userIndex))
            {
                String encodedUserId = renderRequest.getParameter("userId");
                String userId = null;
                try {
                    userId = new String(Base64.decode(encodedUserId));
                } catch (Exception e) {
                    logger.error("Error decoding userId: " + e.getMessage(), e);
                    userId = encodedUserId; // Fallback to encoded value
                }
                customerPojo = new CustomerViewPojo(userId);
            }
            else
            {
                customerPojo = new CustomerViewPojo(Long.parseLong(userIndex));
            }
            renderRequest.setAttribute("cusPojo", customerPojo);
        }
        else if (cmd.equals("accountsummary"))
        {
            String userIndex = recId;
            logger.debug("cmd: view, userIndex: " + userIndex);
            if (StringUtils.isEmpty(userIndex))
            {
                String encodedUserId = renderRequest.getParameter("userId");
                String userId = null;
                try {
                    userId = new String(Base64.decode(encodedUserId));
                } catch (Exception e) {
                    logger.error("Error decoding userId: " + e.getMessage(), e);
                    userId = encodedUserId; // Fallback to encoded value
                }
                customerPojo = new CustomerViewPojo(userId);
            }
            else
            {
                customerPojo = new CustomerViewPojo(Long.parseLong(userIndex));
            }
            SubscriptionDetails sDetails = new SubscriptionDetails(customerPojo.getSubscriber());
            BillingInfo billingInfo = new BillingInfo(customerPojo.getSubscriber());
            if (customerPojo.getSubscriber().getContractIndex() != 0)
            {
                logger.info("Subscriber have contract.");
                ContractInfo contractInfo = new ContractInfo(customerPojo.getSubscriber());
                renderRequest.setAttribute("contractInfo", contractInfo);
            }
            renderRequest.setAttribute("cusPojo", customerPojo);
            renderRequest.setAttribute("sInfo", sDetails);
            renderRequest.setAttribute("billingInfo", billingInfo);
        }
        // TODO: resolve mapping.findformward
        if (customerPojo != null && customerPojo.getSubscriberDetail() != null
                && checkIfValidAffiliate(renderRequest, customerPojo.getSubscriberDetail().getAffiliateIndex()))
        {
            // return mapping.findForward("ase.subscriberdetails.view"); 
        }
        super.renderSpecific(renderRequest, renderResponse);
    }


    /**
     * Checks if the affiliate index provided is valid for the current user in the render
     * request. This method validates the affiliate index against the user's affiliate
     * data in the request.
     *
     * @param renderRequest The render request containing the user's data.
     * @param usersAffiliateIndex The index of the affiliate to validate.
     * @return True if the affiliate index is valid, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean checkIfValidAffiliate(RenderRequest renderRequest, int usersAffiliateIndex)
    {
        boolean validFlag = false;
        if (isViewEnabled)
        {
            return validFlag;
        }
        HttpServletRequest request = PortalUtil.getHttpServletRequest(renderRequest);
        long affiliateIndex = GetterUtil.getLong(String.valueOf(request.getSession().getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)));
        if (affiliateIndex != (long) usersAffiliateIndex)
        {
            logger.debug("affiliateIndex : " + affiliateIndex);
            validFlag = true;
        }
        try
        {
            Affiliates affiliates = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
            if ((affiliates != null && affiliates.getPartnerType() != 3))
            {
                validFlag = false;
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.info(e.getMessage());
        }
        return validFlag;
    }


    /**
     * Retrieves service tokens associated with a plan from an action request. This method
     * parses the action request to extract necessary information and processes it to
     * obtain service tokens related to a plan.
     *
     * @param actionRequest The action request containing the plan details.
     * @return An instance of ActionResponseClass containing the service tokens.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    public ActionResponseClass getServiceTokenFromPlan(ActionRequest actionRequest)
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        actionResponseClass.setStatusCode(9999);
        actionResponseClass.setStatusText(SubscriberManagementErrorKeys.KEY_FAILED);
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        Gson gson = new Gson();
        try
        {
            String planName = ParamUtil.getString(actionRequest, "planName");
            /**
             * Initializes an empty ArrayList to store tokens for processing.
             *
             * @AIGeneratedComment.
             */
            List<String> tokenList = new ArrayList<>();
            String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
            /**
             * Initializes an empty HashMap to hold filter clauses for a query.
             *
             * @AIGeneratedComment.
             */
            Map<String, Object> filterClause = new HashMap<>();
            filterClause.put("planName", planName);
            tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, filterClause);
            logger.info("size" + tokenList.size());
            //
            String serviceTokens = gson.toJson(tokenList);
            jsonObject.put("serviceToken", serviceTokens);
            actionResponseClass.setAdditionalAttributes(jsonObject);
            actionResponseClass.setStatusCode(0);
            actionResponseClass.setStatusText("Request Processed Successfully");
        }
        catch (SystemException e)
        {
            actionResponseClass.setStatusCode(9999);
            actionResponseClass.setStatusText("Error");
            logger.error(e);
        }
        catch (Throwable e)
        {
            logger.debug("error in fetch::" + e.getMessage());
            logger.error(e);
        }
        return actionResponseClass;
    }
}