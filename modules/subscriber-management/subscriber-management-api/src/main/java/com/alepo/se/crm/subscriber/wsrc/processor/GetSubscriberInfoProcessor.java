/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.wsrc.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentAllocationLocalServiceUtil;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPoint;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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
 * The class GetSubscriberInfoProcessor extends a request processor class which fetches
 * the subscriber information.
 */
@Component(service = RequestProcessorAbstract.class)
public class GetSubscriberInfoProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(GetSubscriberInfoProcessor.class);


    /**
     * Instantiates a new get subscriber info processor.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public GetSubscriberInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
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
            Map<String, Object> subscriberObjectMap = UIHelper.getObjectPropertiesAsMap(subscriber);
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
                response.getKeyparamMap().put(entry.getKey(), Optional.ofNullable(entry.getValue()).orElse(""));
            }
            // For backward compatibility , setting in userIndex & userId
            response.setValue("userId", subscriber.getSubscriberId());
            response.setValue("userIndex", subscriber.getSubscriberIndex());
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            for (Map.Entry<String, Object> entry : UIHelper.getObjectPropertiesAsMap(subscriberDetail).entrySet())
            {
                response.getKeyparamMap().put(entry.getKey(), Optional.ofNullable(entry.getValue()).orElse(""));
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
                if (subscriber.fetchBillingPolicy().isIsBillInAdvance())
                {
                    Bills lastBill = BillsLocalServiceUtil.getLastBill(subscriber.getSubscriberIndex());
                    if (null != lastBill && null != lastBill.getDueDate())
                    {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(lastBill.getDueDate());
                        response.setValue("billsPaymentDueDate", calendar.getTime());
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
                response.setValue("advancePayment",
                        currencySymbol + " " + PaymentAllocationLocalServiceUtil.getAdvancePayment(subscriber.getSubscriberIndex()));
            }
            response.setValue("accountExpirationDate", accountExpirationDate);
            response.setValue("productName", subscriber.fetchPlan().getPlanName());
            response.setValue("productDescription", subscriber.fetchPlan().getDescription());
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
        }
        catch (Exception e)
        {
            logger.error("Error occured while fetching subscriber data :" + e);
            response.setStatusKey(operation, SubscriberManagementErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        return response;
    }


    private int getTimeSpentInContract(Date purchaseContractDate)
    {
        LocalDate purchaseLocalDate = purchaseContractDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate contextLocalDate = new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Period period = Period.between(purchaseLocalDate, contextLocalDate);
        return period.getMonths();
    }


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