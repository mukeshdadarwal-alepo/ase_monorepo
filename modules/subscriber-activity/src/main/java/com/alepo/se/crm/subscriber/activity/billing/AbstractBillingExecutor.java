/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.billing;

import com.alepo.se.crm.subscriber.activity.billing.utils.BillUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.DateUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The class AbstractBillingExecutor implements billing executor interface to perform and
 * handle billing operations.
 */
public abstract class AbstractBillingExecutor implements BillingExecutor
{

    /** The bill location. */
    private String billLocation;
    /** The Constant TEST USER BILL */
    public static final List<String> NOT_USER_BILL_OPERATION = new ArrayList<String>()
    {

        {
            add("testuserbill");
            add("proformainvoice");
        }
    };
    /** The logger. */
    protected Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Instantiates a new abstract billing executor.
     *
     * @param billLocation the bill location
     */
    public AbstractBillingExecutor(String billLocation)
    {
        this.billLocation = billLocation;
    }


    /**
     * Executes the billing without refreshing page.
     *
     * @param subscriberId the subscriber id
     * @param runParams the run params
     * @return the billing response
     */
    protected abstract BillingResponse executeBillingWithoutRefresh(String subscriberId, String[] runParams);


    /**
     * Executes the billing.
     *
     * @param subscriberId the subscriber id
     * @param runParams the run params
     * @return the billing response
     */
    public BillingResponse executeBilling(String subscriberId, String[] runParams)
    {
        BillingResponse executeBillingResponse = executeBillingWithoutRefresh(subscriberId, runParams);
        if (!NOT_USER_BILL_OPERATION.contains(runParams[1]))
        {
            BillUtil.refreshSubscriberObject(subscriberId);
        }
        return executeBillingResponse;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#newUserBill(java.lang.String,
     * java.lang.String)
     */
    @Override
    public BillingResponse newUserBill(String subscriberId, String affiliateName, String promotionalDiscountIndex)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("newuser");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/Aff=" + affiliateName);
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, list.toArray(new String[list.size()]));
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#finalizeSubscriber(java.lang.String)
     */
    @Override
    public BillingResponse finalizeSubscriber(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "finalizeuser";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        return executeBilling(subscriberId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#renewUser(java.lang.String,
     * java.lang.String)
     */
    @Override
    public BillingResponse renewUser(String subscriberId, String forceRenew)
    {
        String[] runParams = new String[4];
        runParams[0] = billLocation;
        runParams[1] = "updateuser";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/ForceRenew=" + forceRenew + "";
        return executeBilling(subscriberId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor #switchUserNewAccount(java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.util.Date,
     * java.lang.String)
     */
    @Override
    public BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, String promotionIndex, Date dateStamp,
            String overagecharges)
    {
        String[] runParams = new String[8];
        runParams[0] = billLocation;
        runParams[1] = "switchusernewaccount";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Acct=" + accountIndex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        runParams[5] = "/PromotionIndex=" + promotionIndex;
        runParams[6] = "/Aff=" + affiliateName;
        runParams[7] = "/overagecharges=" + overagecharges;
        return executeBilling(subscriberId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor #switchUserNewAccount(java.lang.String,
     * java.lang.String, java.lang.String, java.util.Date, java.lang.String)
     */
    @Override
    public BillingResponse switchUserNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp, String overagecharges)
    {
        String[] runParams = new String[7];
        runParams[0] = billLocation;
        runParams[1] = "switchusernewaccount";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Acct=" + accountIndex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        runParams[5] = "/Aff=" + affiliateName;
        runParams[6] = "/overagecharges=" + overagecharges;
        return executeBilling(subscriberId, runParams);
    }


    /**
     * @param subscriberId
     * @param accountIndex
     * @param affiliateName
     * @param dateStamp
     * @param overagecharges
     * @param promotionalDiscountIndex
     * @return
     */
    @Override
    public BillingResponse switchUserNowNewAccount(String subscriberId, String accountIndex, String affiliateName, Date dateStamp,
            String overagecharges, String promotionalDiscountIndex)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("switchusernewaccount");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/Acct=" + accountIndex);
        list.add("/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault()));
        list.add("/Aff=" + affiliateName);
        list.add("/overagecharges=" + overagecharges);
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, list.toArray(new String[list.size()]));
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#newUserService(java.lang.String,
     * java.lang.String, java.lang.String)
     */
    @Override
    public BillingResponse newUserService(String subscriberId, String canSerXList, String purSerXList, String promotionalDiscountIndex,
            String optionSwitch)
    {
        List<String> list = new ArrayList<String>();
        list.add(billLocation);
        list.add("newuserservice");
        list.add("/u=\"" + subscriberId + "\"");
        list.add("/CanSerXList=" + canSerXList + "\"");
        list.add("/PurSerXList=" + purSerXList + "\"");
        list.add("/OptionSwitch=" + optionSwitch + "\"");
        if (StringUtils.isNotEmpty(promotionalDiscountIndex))
        {
            list.add("/DiscountPolicyIndex=" + promotionalDiscountIndex);
        }
        return executeBilling(subscriberId, list.toArray(new String[list.size()]));
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#finalizeService(java.lang.String,
     * java.lang.String, java.lang.String)
     */
    @Override
    public BillingResponse finalizeService(String subscriberId, String service, String serviceTransactionIndex, String optionSwitch)
    {
        String[] runParams = new String[6];
        runParams[0] = billLocation;
        runParams[1] = "finalizeservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=" + service;
        runParams[4] = "/SerivceList=" + serviceTransactionIndex;
        runParams[5] = "/OptionSwitch=" + optionSwitch;
        return executeBilling(subscriberId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#newUserBill_Autoapprove(java.lang.String)
     */
    // method added by shivsagar to pass the charge with userId
    public BillingResponse newUserBill_Autoapprove(String userId)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "newuser";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=" + "0.000000";
        runParams[4] = "/PerformBalanceCheck=" + "1";
        return executeBilling(userId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#generateInvoice(java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String)
     */
    @Override
    public BillingResponse generateInvoice(JSONObject billingData) throws JSONException
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "generateinvoice";
        runParams[2] = "/data=" + billingData;
        String subscriberId = billingData.getString("userid");
        return executeBilling(subscriberId, runParams);
    }


    public BillingResponse adHocBill(String userId, String charge, String billingFunctionCode, String billEndDate, String glCode, String remark)
    {
        String[] runParams = new String[8];
        runParams[0] = billLocation;
        runParams[1] = "adhocbill";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/BillingFunctionCode=\"" + billingFunctionCode + "\"";
        runParams[5] = "/d=\"" + billEndDate + "\"";
        runParams[6] = "/GLCode=\"" + glCode + "\"";
        runParams[7] = "/Remark=\"" + remark + "\"";
        return executeBilling(userId, runParams);
    }


    public BillingResponse adHocBill(String userId, String charge, String billingFunctionCode, String billEndDate, String glCode, String remark,
            String eventId, String contractIndex)
    {
        String[] runParams = new String[10];
        runParams[0] = billLocation;
        runParams[1] = "adhocbill";
        runParams[2] = "/u=\"" + userId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/BillingFunctionCode=\"" + billingFunctionCode + "\"";
        runParams[5] = "/d=\"" + billEndDate + "\"";
        runParams[6] = "/GLCode=\"" + glCode + "\"";
        runParams[7] = "/Remark=\"" + remark + "\"";
        runParams[8] = "/eventId=\"" + eventId + "\"";
        runParams[9] = "/contractIndex=\"" + contractIndex + "\"";
        return executeBilling(userId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#fetchAdvancePayments(java.lang.String)
     */
    @Override
    public BillingResponse fetchAdvancePayments(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "fetchadvancepayments";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        return executeBilling(subscriberId, runParams);
    }


    @Override
    public BillingResponse testUserBill(String testTargetName, String dateRange)
    {
        String[] runParams = new String[4];
        runParams[0] = billLocation;
        runParams[1] = "testuserbill";
        runParams[2] = "/TestBillTargetName=\"" + testTargetName + "\"";
        runParams[3] = "/dr=\"" + dateRange + "\"";
        logger.info("runParams " + runParams[2] + " " + runParams[3]);
        return executeBilling(testTargetName, runParams);
    }


    /*
     * This method is used to call unfreezeSubscriber API
     * 
     * @param subscriberId
     * 
     * @param freezepolicyindex
     * 
     * @param dateStamp
     * 
     * @return This function return response provided by billing
     */
    @Override
    public BillingResponse unfreezeSubscriber(String subscriberId, String freezepolicyindex, Date dateStamp)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "unfreezsubscriber";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/FreezPolicy=" + freezepolicyindex;
        runParams[4] = "/dt=" + DateUtil.getDate(dateStamp, "dd-MM-yy:HH:mm:ss", Locale.getDefault());
        logger.info("Freez policy index parameter in unfreezsubscriber billing call: " + runParams[3]);
        return executeBilling(subscriberId, runParams);
    }


    /**
     * To notify billing for block service so that billing can generate the charge.
     *
     */
    @Override
    public BillingResponse blockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "blocksubscriberservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=\"" + serviceOptionIndex + "\"";
        runParams[4] = "/ServiceInstance=\"" + serviceTransactionIndex + "\"";
        logger.info("Block Subscriber Service called for serviceOptionIndex " + runParams[3]);
        logger.info("Block Subscriber Service called for service transaction " + runParams[4]);
        return executeBilling(subscriberId, runParams);
    }


    /**
     * To notify billing for unblock service so that billing can generate the charge.
     *
     */
    @Override
    public BillingResponse unblockSubscriberService(String subscriberId, String serviceTransactionIndex, String serviceOptionIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "unblocksubscriberservice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Service=\"" + serviceOptionIndex + "\"";
        runParams[4] = "/ServiceInstance=\"" + serviceTransactionIndex + "\"";
        logger.info("Unblock Subscriber Service called for serviceOptionIndex " + runParams[3]);
        logger.info("Unblock Subscriber Service called for service transaction " + runParams[4]);
        return executeBilling(subscriberId, runParams);
    }


    /**
     * Proforma Bill
     */
    @Override
    public BillingResponse proformaBill(String subscriberId)
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "proformabill";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        logger.info("Proforma Bill called for subscriberId " + runParams[2]);
        return executeBilling(subscriberId, runParams);
    }


    @Override
    public BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items)
    {
        String[] runParams = new String[9];
        runParams[0] = billLocation;
        runParams[1] = "proformainvoice";
        runParams[2] = "/planname=\"" + planName + "\"";
        runParams[3] = "/serviceoptions=" + serviceOptions;
        runParams[4] = "/userid=" + subscriberId;
        runParams[5] = "/eventid=" + eventId;
        runParams[6] = "/DiscountPolicyIndex=" + discountPolicyIndex;
        runParams[7] = "/ServiceTransIndices=" + serviceTransIndices;
        runParams[8] = "/items=" + items;
        return executeBilling(subscriberId, runParams);
    }


    @Override
    public BillingResponse proformaInvoice(String planName, String serviceOptions, String subscriberId, String eventId, String discountPolicyIndex,
            String serviceTransIndices, String items, Long contractIndex)
    {
        String[] runParams = new String[10];
        runParams[0] = billLocation;
        runParams[1] = "proformainvoice";
        runParams[2] = "/planname=\"" + planName + "\"";
        runParams[3] = "/serviceoptions=" + serviceOptions;
        runParams[4] = "/userid=" + subscriberId;
        runParams[5] = "/eventid=" + eventId;
        runParams[6] = "/DiscountPolicyIndex=" + discountPolicyIndex;
        runParams[7] = "/ServiceTransIndices=" + serviceTransIndices;
        runParams[8] = "/items=" + items;
        runParams[7] = "/ContractIndex=" + contractIndex;
        return executeBilling(subscriberId, runParams);
    }


    @Override
    public BillingResponse cancelInvoice(String subscriberId, long subscriberIndex, String billIndex)
    {
        String[] runParams = new String[5];
        runParams[0] = billLocation;
        runParams[1] = "cancelinvoice";
        runParams[2] = "/userid=" + subscriberId;
        runParams[3] = "/userindex=" + subscriberIndex;
        runParams[4] = "/billindex=" + billIndex;
        return executeBilling(subscriberId, runParams);
    }


    @Override
    public BillingResponse regenerateInvoice(JSONObject billingData) throws JSONException
    {
        String[] runParams = new String[3];
        runParams[0] = billLocation;
        runParams[1] = "regenerateinvoice";
        runParams[2] = "/data=" + billingData;
        String subscriberId = billingData.getString("userid");
        return executeBilling(subscriberId, runParams);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.billing.BillingExecutor#createInvoice(java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String)
     */
    @Override
    public BillingResponse createInvoice(String subscriberId, String charge, String glCode, String remark)
    {
        String[] runParams = new String[6];
        runParams[0] = billLocation;
        runParams[1] = "generateinvoice";
        runParams[2] = "/u=\"" + subscriberId + "\"";
        runParams[3] = "/Charge=\"" + charge + "\"";
        runParams[4] = "/GLCode=\"" + glCode + "\"";
        runParams[5] = "/Remark=\"" + remark + "\"";
        return executeBilling(subscriberId, runParams);
    }


    public Map<String, String> parseResponseFromStatusString(String returnmessage)
    {
        return Collections.emptyMap();
    }
}
