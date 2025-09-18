package com.alepo.se.crm.subscriber.wsrc.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.PortRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PortRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.CountryLocalServiceUtil;
import com.liferay.portal.kernel.service.RegionLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The GetSubscriberInfoProcessor class handles the retrieval of subscriber information in
 * the system.
 *
 * This class extends RequestProcessorAbstract and provides functionality to process
 * requests related to subscriber information, such as fetching subscriber details,
 * calculating rewards, and checking contract durations. It is designed to encapsulate the
 * business logic associated with subscriber information processing.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetSubscriberInfoProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(GetSubscriberInfoProcessor.class);


    /**
     * Constructor for GetSubscriberInfoProcessor which initializes the processor for
     * handling subscriber information requests. It may throw an AlepoCustomException if
     * an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to system or configuration
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public GetSubscriberInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the request of a delegate operation in the context of a subscriber
     * information request. This method takes the context of the request, applies business
     * logic, and prepares the response. It is intended to be overridden by subclasses to
     * implement specific request processing logic.
     *
     * @param ctx The context of the delegate operation containing the request
     *            information.
     * @return The DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        if (ctx.containsKey(Subscriber.class.getName()))
        {
            return processResponse(ctx);
        }
        else
        {
            DelegateResponse delegateResponse = DelegateResponse.createResponse();
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            return delegateResponse;
        }
    }


    /**
     * Processes the response of a delegate operation in the context of a subscriber
     * information request. This method takes the context of the request, performs
     * necessary processing on the response, and returns the processed response.
     *
     * @param ctx The context of the delegate operation containing both the request and
     *            response information.
     * @return The processed DelegateResponse after applying business logic to the initial
     *         response.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processResponse(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SUCCESS);
        try
        {
            Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
            Map<String, String> invoicePreferenceMap = ConfUtil.getInstance().getKeyValues("[invoicePreference]", "rbs.conf");
            String currencySymbol = constantsMap.get("CurrencySymbol");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            Date expiryDate = subscriber.getExpiryDate();
            // Use optimized UIHelper method for better performance
            // This includes all computed/derived fields that getModelAttributes() misses
            Map<String, Object> subscriberObjectMap = UIHelper.getObjectPropertiesAsMapOptimized(subscriber);
            // Remove sensitive fields
            subscriberObjectMap.remove("password");
            subscriberObjectMap.remove("pin");
            subscriberObjectMap.remove("ccEncryptionMethod");
            subscriberObjectMap.remove("deviceToken");
            subscriberObjectMap.remove("originalDeviceToken");
            subscriberObjectMap.remove("lockoutCount");
            subscriberObjectMap.remove("lockoutTime");
            subscriberObjectMap.remove("pushNotificationToken");
            for (Map.Entry<String, Object> entry : subscriberObjectMap.entrySet())
            {
                Object value = entry.getValue();
                response.getKeyparamMap().put(entry.getKey(), value != null ? value : "");
            }
            // For backward compatibility , setting in userIndex & userId
            response.setValue("userId", subscriber.getSubscriberId());
            response.setValue("userIndex", subscriber.getSubscriberIndex());
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            // Use optimized UIHelper method for subscriberDetail as well
            Map<String, Object> subscriberDetailMap = UIHelper.getObjectPropertiesAsMapOptimized(subscriberDetail);
            for (Map.Entry<String, Object> entry : subscriberDetailMap.entrySet())
            {
                Object value = entry.getValue();
                response.getKeyparamMap().put(entry.getKey(), value != null ? value : "");
            }
            response.setValue("userCategory", subscriberDetail.getUserCategoryName());
            response.setValue("timeRemaining", subscriber.fetchDaysToExpire());
            response.setValue("userName", subscriberDetail.getFirstName() + " " + subscriberDetail.getLastName());
            response.setValue("paymentDueDate", subscriber.getPaymentDueDate());
            logger.info("loggged in user" + ctx.getUser().getScreenName());
            response.setValue("gender", subscriberDetail.getUserGenderName());
            if (DelegateContext.SOURCE_WSRC.equalsIgnoreCase(ctx.getUser().getScreenName())
                    || DelegateContext.WSRC_SUBSYSTEM.equalsIgnoreCase(ctx.getUser().getScreenName()))
            {
                Boolean Enable = subscriber.getEnableSelfCare();
                if (!Enable)
                {
                    logger.info("Selfcare Access for this user :" + Enable);
                    response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_SELFCARE_NOT_ACCESSIBLE);
                    return response;
                }
            }
            if (subscriber.isPrepaid())
            {
                response.setValue("manualExpirationDate", AjaxHelper.formatDate(expiryDate).split(" ")[0]);
                response.setValue("userExpiryDate", "");
            }
            else
            {
                response.setValue("userExpiryDate", AjaxHelper.formatDate(expiryDate).split(" ")[0]);
                response.setValue("manualExpirationDate", "");
                if (subscriber.fetchBillingPolicy() != null && subscriber.fetchBillingPolicy().isIsBillInAdvance())
                {
                    Bills lastBill = BillsLocalServiceUtil.getLastBill(subscriber.getSubscriberIndex());
                    if (null != lastBill && null != lastBill.getDueDate())
                    {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(lastBill.getDueDate());
                        response.setValue("billsPaymentDueDate", AjaxHelper.formatDate(calendar.getTime()));
                    }
                    else
                    {
                        response.setValue("billsPaymentDueDate", "");
                    }
                }
                else
                {
                    response.setValue("billsPaymentDueDate", subscriber.getPaymentDueDate());
                }
            }
            // TODO upbCharge to set according
            response.setValue("upbCharge", "Disabled");
            response.setValue("createDate", AjaxHelper.formatDate(expiryDate));
            response.setValue("isPrepaid", subscriber.isPrepaid());
            response.setValue("contractType", subscriber.isPrepaid() ? "PREPAID" : "POSTPAID");
            response.setValue("accountStatus", subscriber.getState().name());
            response.setValue("mainWalletBalance", String.valueOf(subscriber.fetchWalletBalance()));
            if ("FREEZE".equals(subscriber.getState().name()))
            {
                List<FreezeRequests> freezeReqList = FreezeRequestsLocalServiceUtil
                        .getSubscriberCurrentYearActiveFreezeRequests(subscriber.getSubscriberIndex());
                if (freezeReqList != null)
                {
                    FreezeRequests freezeRequests = freezeReqList.get(0);
                    String endFreezeDate = AjaxHelper.formatDate(freezeRequests.getEndFreezeDate());
                    response.setValue("endFreezeDate", endFreezeDate);
                }
            }
            if (subscriberDetail.getAffiliateIndex() != 0)
            {
                AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil
                        .getAffiliateHierarchy(GetterUtil.getLong(String.valueOf(subscriberDetail.getAffiliateIndex())));
                if (affiliateHierarchy.getIsRoot())
                {
                    response.setValue("rootAffiliateIndex", affiliateHierarchy.getAffiliateIndex());
                    response.setValue("rootAffiliateName", affiliateHierarchy.getAffiliateName());
                }
                else
                {
                    AffiliateHierarchy rootAffiliateHierarchy = AffiliateHierarchyLocalServiceUtil
                            .getAffiliateHierarchy(GetterUtil.getLong(String.valueOf(affiliateHierarchy.getRootParent())));
                    response.setValue("rootAffiliateIndex", rootAffiliateHierarchy.getAffiliateIndex());
                    response.setValue("rootAffiliateName", rootAffiliateHierarchy.getAffiliateName());
                }
            }
            String accountExpirationDate = "";
            if (subscriber.isPrepaid())
            {
                accountExpirationDate = AjaxHelper.formatDate(expiryDate);
            }
            else
            {
                if (expiryDate != null)
                {
                    accountExpirationDate = AjaxHelper.formatDate(expiryDate);
                }
                try
                {
                    double advancePayment = PaymentAllocationLocalServiceUtil.getAdvancePayment(subscriber.getSubscriberIndex());
                    response.setValue("advancePayment", currencySymbol + " " + advancePayment);
                }
                catch (Exception e)
                {
                    logger.debug("Failed to get advance payment: " + e.getMessage());
                    response.setValue("advancePayment", currencySymbol + " 0.0");
                }
            }
            response.setValue("accountExpirationDate", accountExpirationDate);
            if (subscriber.fetchPlan() != null)
            {
                response.setValue("productName", subscriber.fetchPlan().getPlanName());
                response.setValue("productDescription", subscriber.fetchPlan().getDescription());
            }
            else
            {
                response.setValue("productName", "");
                response.setValue("productDescription", "");
            }
            if (subscriberDetail.getMbrUserIndex() > 0)
            {
                Subscriber mbrParentUser = subscriber.fetchParentSubscriber();
                SubscriberDetail parentSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(mbrParentUser.getSubscriberIndex());
                response.setValue("mbrParentUserId", mbrParentUser.getSubscriberId());
                JSONObject parentObject = JSONFactoryUtil.createJSONObject();
                parentObject.put("subscriberIndex", mbrParentUser.getSubscriberIndex());
                parentObject.put("subscriberId", mbrParentUser.getSubscriberId());
                parentObject.put("firstName", parentSubscriberDetail.getFirstName());
                parentObject.put("lastName", parentSubscriberDetail.getLastName());
                response.setValue("parentSubscriber", parentObject);
            }
            List<Subscriber> childUsers = subscriber.fetchChlidSubscribers();
            String[] childUsersArr = new String[childUsers.size()];
            String[] mbrListWithIndex = new String[childUsers.size()];
            int counter = 0;
            JSONArray childSubscribers = JSONFactoryUtil.createJSONArray();
            for (Subscriber userObj : childUsers)
            {
                childUsersArr[counter] = userObj.getSubscriberId();
                mbrListWithIndex[counter++] = userObj.getSubscriberIndex() + "=" + userObj.getSubscriberId();
                JSONObject childObject = JSONFactoryUtil.createJSONObject();
                SubscriberDetail childSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userObj.getSubscriberIndex());
                childObject.put("subscriberIndex", userObj.getSubscriberIndex());
                childObject.put("subscriberId", userObj.getSubscriberId());
                childObject.put("firstName", childSubscriberDetail.getFirstName());
                childObject.put("lastName", childSubscriberDetail.getLastName());
                childObject.put("imageUri", userObj.getCustomField1());
                childObject.put("accountStatus", userObj.getState().name());
                childSubscribers.put(childObject);
            }
            response.setValue("childMbrUsers", StringUtils.join(childUsersArr, ","));
            response.setValue("childMbrWithUserIndex", StringUtils.join(mbrListWithIndex, ","));
            response.setValue("childSubscribers", childSubscribers);
            // TODO : userBonusPoints to be named as rewardPoints and should be
            // brought from users tables column
            response.setValue("userBonusPoints", getRewardPoint(subscriber));
            response.setValue("rewardPoints", SubscriberRewardPointLocalServiceUtil.getRewardPoint(subscriber.getSubscriberIndex()));
            // Total credit calculated
            response.setValue("totalCredit", currencySymbol + " " + subscriber.fetchBalance());
            // setting user associated inventories in response object
            response.setValue("userInventories", subscriber.fetchAllocatedInventories());
            response.setValue("isAlepoPCRFDeployed", checkIsAlepoPCRFDeployed());
            response.setValue("invoicePreferenceValue", invoicePreferenceMap.get(String.valueOf(subscriberDetail.getInvoicePreference())));
            response.setValue("invoicePreference", String.valueOf(subscriberDetail.getInvoicePreference()));
            response.setValue("preferredCurrency", String.valueOf(subscriberDetail.getPreferredCurrency()));
            response.setValue("contractIndex", String.valueOf(subscriber.getContractIndex()));
            response.setValue("destinationPlanName", "");
            response.setValue("destinationPlanDescription", "");
            response.setValue("planChangeScheduled", "");
            if (subscriberDetail.getNewPlanIndex() != 0)
            {
                Plan destinationPlan = PlanLocalServiceUtil.getPlan(Long.parseLong(String.valueOf(subscriberDetail.getNewPlanIndex())));
                response.setValue("destinationPlanName", destinationPlan.getPlanName());
                response.setValue("destinationPlanDescription", destinationPlan.getDescription());
                response.setValue("planChangeScheduled", subscriber.getExpiryDate());
            }
            if (StringUtils.isBlank(subscriber.getPin()))
            {
                response.setValue("isPinSet", false);
            }
            else
            {
                response.setValue("isPinSet", true);
            }
            response.setValue("deviceToken", subscriber.getDeviceToken());
            if (subscriber.getContractIndex() != 0)
            {
                Contract contractObj = ContractLocalServiceUtil.getContract(subscriber.getContractIndex());
                response.setValue("contractName", contractObj.getName());
                response.setValue("contractDescription", contractObj.getDescription());
                response.setValue("contractTenure", contractObj.getTenure());
                response.setValue("timeSpentInContract", String.valueOf(getTimeSpentInContract(subscriber.getPurchaseContractDate())));
            }
            String state = subscriberDetail.getState();
            if (state != null && !state.isEmpty())
            {
                try
                {
                    response.setValue("stateName", RegionLocalServiceUtil.getRegion(Long.parseLong(state)).getName());
                }
                catch (Exception e)
                {
                    logger.warn("Could not retrieve state name for subscriber: " + subscriber.getSubscriberId() + ", state: " + state);
                    response.setValue("stateName", "");
                }
            }
            else
            {
                response.setValue("stateName", "");
            }
            long country = subscriberDetail.getCountry();
            if (country > 0)
            {
                try
                {
                    response.setValue("countryName", CountryLocalServiceUtil.getCountry(country).getNameCurrentValue());
                }
                catch (Exception e)
                {
                    logger.warn("Could not retrieve country name for subscriber: " + subscriber.getSubscriberId() + ", country: " + country);
                    response.setValue("countryName", "");
                }
            }
            else
            {
                response.setValue("countryName", "");
            }
            String shippingState = subscriberDetail.getShippingstate();
            if (shippingState != null && !shippingState.isEmpty())
            {
                try
                {
                    response.setValue("shippingStateName", RegionLocalServiceUtil.getRegion(Long.parseLong(shippingState)).getName());
                }
                catch (Exception e)
                {
                    logger.warn("Could not retrieve shipping state name for subscriber: " + subscriber.getSubscriberId() + ", shippingState: "
                            + shippingState);
                    response.setValue("shippingStateName", "");
                }
            }
            else
            {
                response.setValue("shippingStateName", "");
            }
            response.setValue("shippingCountryName", subscriberDetail.getShippingCountryName());
            checkEsimAssociation(subscriber, response);
            checkPortInIdentifierAssociation(subscriber, response);
        }
        catch (Exception e)
        {
            logger.error("Error occured while fetching subscriber data :" + e);
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        return response;
    }


    /**
     * Checks if the given subscriber has an associated eSIM.
     *
     * @param subscriber The subscriber to check for eSIM association
     * @param response The response object to store the result
     */
    @SuppressWarnings("unchecked")
    private void checkEsimAssociation(Subscriber subscriber, DelegateResponse response)
    {
        try
        {
            response.setValue("hasEsim", StringPool.FALSE);
            boolean hasEsim = false;
            try
            {
                hasEsim = subscriber.hasEsim();
            }
            catch (Exception e)
            {
                logger.debug("Failed to check if subscriber has eSIM: " + e.getMessage());
            }
            if (hasEsim)
            {
                response.setValue("hasEsim", StringPool.TRUE);
                InventoryType iccidType = InventoryTypeLocalServiceUtil.getInventoryType("ICCID");
                List<InventoryRepository> inventories = (List<InventoryRepository>) response.getKeyparamMap().get("userInventories");
                if (inventories != null)
                {
                    for (InventoryRepository inventory : inventories)
                    {
                        if (inventory.getInventoryTypeIndex() == iccidType.getInventoryTypeIndex())
                        {
                            response.setValue("esimProfileStatus", InventoryState.getInventoryStateName(inventory.getEsimStatus()));
                            break;
                        }
                    }
                }
            }
        }
        catch (SystemException | NoSuchInventoryTypeException e)
        {
            logger.error("Error checking eSIM association for subscriber: " + subscriber.getSubscriberId());
        }
    }


    /**
     * Checks if the given subscriber has an associated port in identifier.
     *
     * @param subscriber The subscriber to check for port in identifier association
     * @param response The response object to store the result
     */
    @SuppressWarnings("unchecked")
    private void checkPortInIdentifierAssociation(Subscriber subscriber, DelegateResponse response)
    {
        try
        {
            response.setValue("hasPortRequest", StringPool.FALSE);
            String subscriberId = subscriber.getSubscriberId();
            if (subscriberId != null)
            {
                PortRequests portRequest = PortRequestsLocalServiceUtil.getPortRequestsBySubscriberId(subscriberId);
                if (portRequest != null)
                {
                    response.setValue("portStatus", String.valueOf(portRequest.getPortStatus()));
                    response.setValue("hasPortRequest", StringPool.TRUE);
                }
            }
        }
        catch (Exception e)
        {
            logger.debug("Error checking Port In Identifier association for subscriber: "
                    + (subscriber != null ? subscriber.getSubscriberId() : "null") + ", error: " + e.getMessage());
            response.setValue("hasPortRequest", StringPool.FALSE);
        }
    }


    /**
     * Calculates the time spent by a subscriber in a contract since the purchase date.
     * This method uses the purchase contract date to determine the duration of time a
     * subscriber has been in the contract. It returns the time spent in days.
     *
     * @param purchaseContractDate The date when the subscriber's contract was purchased.
     * @return The number of days the subscriber has spent in the contract.
     *
     * @AIGeneratedComment.
     */
    private int getTimeSpentInContract(Date purchaseContractDate)
    {
        LocalDate purchaseLocalDate = purchaseContractDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate contextLocalDate = new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Period period = Period.between(purchaseLocalDate, contextLocalDate);
        return period.getMonths();
    }


    /**
     * Checks if the Alepo PCRF (Policy and Charging Rules Function) is deployed in the
     * system. This method queries the system configuration to determine the deployment
     * status of Alepo PCRF. It returns a string indicating the deployment status.
     *
     * @return A string indicating whether Alepo PCRF is deployed or not.
     *
     * @AIGeneratedComment.
     */
    private String checkIsAlepoPCRFDeployed()
    {
        String isAlepoPCRFDeployed = "false";
        try
        {
            Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[AlepoDeployedSystems]", "admin.conf");
            isAlepoPCRFDeployed = GetterUtil.get(constantsMap.get("PCRF"), "false");
        }
        catch (Exception e)
        {
            logger.info("AlepoDeployedSystems system configuration is not define. It checks Alepo PCRF system is deployed or not.");
        }
        return isAlepoPCRFDeployed;
    }


    /**
     * Retrieves the reward points for the given subscriber. This method looks up the
     * subscriber's account and calculates the reward points based on their subscription
     * details. It may throw a SystemException if there is an issue accessing the
     * subscriber's information.
     *
     * @param subscriber The subscriber whose reward points need to be retrieved.
     * @return The number of reward points associated with the subscriber.
     * @throws SystemException If there is a system error preventing retrieval of reward
     *             points.
     *
     * @AIGeneratedComment.
     */
    private String getRewardPoint(Subscriber subscriber) throws SystemException
    {
        StringBuffer str = new StringBuffer("");
        List<SubscriberRewardPoint> rewardPoints = SubscriberRewardPointLocalServiceUtil.getActiveRewardPoints(subscriber.getSubscriberIndex());
        if (!rewardPoints.isEmpty())
        {
            for (SubscriberRewardPoint rewardPoint : rewardPoints)
            {
                str.append(rewardPoint.getRewardPoint());
                str.append(" valid up to ");
                str.append(rewardPoint.getExpiryDateString());
                str.append(",");
            }
        }
        else
        {
            str.append("0");
        }
        return str.toString();
    }
}