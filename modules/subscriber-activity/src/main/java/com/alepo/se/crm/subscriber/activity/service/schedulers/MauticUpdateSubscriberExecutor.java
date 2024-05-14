package com.alepo.se.crm.subscriber.activity.service.schedulers;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.rc.constants.BankCategory;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.StringJoiner;

import org.json.JSONException;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


public class MauticUpdateSubscriberExecutor implements Runnable
{

    private Log logger = LogFactoryUtil.getLog(this.getClass());
    private final String MAUTIC_SUB_LIST_QUERY_ID = "MAUTIC_SUBSCRIBERS.LIST";
    private AlepoRESTClient ffmClient = null;
    private ProvisioningTargets provisioningTarget = null;
    private String mauticParam;
    private int limit;
    private int offset;
    private String userId;
    private String mauticUpdateUserId;
    private String serviceOption;
    private String subscriptionIdentifier;
    private String walletBalance;
    private String timeBalance;
    private String dataBalance;
    private String smsBalance;
    private String mmsBalance;


    public MauticUpdateSubscriberExecutor(AlepoRESTClient ffmClient, ProvisioningTargets provisioningTarget, String mauticParam, int startIndex,
            int endIndex)
    {
        this.ffmClient = ffmClient;
        this.provisioningTarget = provisioningTarget;
        this.mauticParam = mauticParam;
        this.offset = startIndex;
        this.limit = endIndex;
    }


    @Override
    public void run()
    {
        fetchAndUpdateSubscriberOnMautic();
    }


    private void fetchAndUpdateSubscriberOnMautic()
    {
        String query = SqlQueriesUtil.getInstance().getQuery(MAUTIC_SUB_LIST_QUERY_ID);
        try
        {
            List<Object[]> subscribersList = (List) CustomQueryLocalServiceUtil.queryResultSet(query, offset, limit);
            logger.debug("Subscribers Count : " + subscribersList.size() + " Offset:Limit : " + offset + ":" + limit);
            for (Object[] subscriber : subscribersList)
            {
                String userId = String.valueOf(subscriber[0]);
                logger.debug("User Id :" + userId);
                updateSubscriberOnMautic(userId);
            }
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching subscribers list");
            logger.error(e.getMessage());
        }
    }


    private void updateSubscriberOnMautic(String userId)
    {
        setUserId(userId);
        setMauticUpdateUserId("MauticUpdateUserId"); // currently hard-coded
        try
        {
            Subscriber subscriber = (Subscriber) SubscriberLocalServiceUtil.getSubscriber(userId);
            SubscriberDetail subscriberDetail = (SubscriberDetail) SubscriberDetailLocalServiceUtil.getSubscriberDetails(userId);
            Payments payment = (Payments) PaymentsLocalServiceUtil.getLastPayment(subscriber.getSubscriberIndex());
            List<ServicesTransactions> servicesTransactions = SubscriberLocalServiceUtil.getActiveServicesOfSubscriber(userId);
            StringJoiner serviceOptionName = new StringJoiner(",");
            StringJoiner subscriptionIdentifierName = new StringJoiner(",");
            for (ServicesTransactions txn : servicesTransactions)
            {
                ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil
                        .getServiceOptions(Long.parseLong(String.valueOf(txn.getServiceOptionIndex())));
                serviceOptionName.add(String.valueOf(serviceOptions.getServiceOptionName()));
                if (txn.getSubscriptionIdentifierIndex() > 0)
                {
                    SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                            .getSubscriptionIdentifier(txn.getSubscriptionIdentifierIndex());
                    subscriptionIdentifierName.add(subscriptionIdentifier.getIdentifierKey() + ":" + subscriptionIdentifier.getIdentifierValue());
                }
            }
            setServiceOption(serviceOptionName.toString());
            setSubscriptionIdentifier(subscriptionIdentifierName.toString());
            List<BankInstances> bankInstances = BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
            Double totalWalletBalance = 0d;
            Double totalTimeBalance = 0d;
            Double totalDataBalance = 0d;
            Double totalSmsBalance = 0d;
            Double totalMmsBalance = 0d;
            for (BankInstances bank : bankInstances)
            {
                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(bank.getBankTypeIndex());
                if (bankTypes.getBankCategory() == BankCategory.WALLET_BANK)
                {
                    totalWalletBalance += bank.getBalance();
                }
                else if (bankTypes.getBankCategory() == BankCategory.TIME_BANK)
                {
                    totalTimeBalance += bank.getBalance();
                }
                else if (bankTypes.getBankCategory() == BankCategory.DATA_BANK)
                {
                    totalDataBalance += bank.getBalance();
                }
                else if (bankTypes.getBankCategory() == BankCategory.SMS)
                {
                    totalSmsBalance += bank.getBalance();
                }
                else if (bankTypes.getBankCategory() == BankCategory.MMS)
                {
                    totalMmsBalance += bank.getBalance();
                }
            }
            Long dataBalanceLong = Double.valueOf(totalDataBalance).longValue();
            setWalletBalance(totalWalletBalance.toString());
            setTimeBalance(totalTimeBalance.toString());
            setDataBalance(dataBalanceLong.toString());
            setSmsBalance(totalSmsBalance.toString());
            setMmsBalance(totalMmsBalance.toString());
            org.json.simple.JSONObject outputJO = new org.json.simple.JSONObject();
            JSONParser parser = new JSONParser();
            org.json.simple.JSONObject inputJO = (org.json.simple.JSONObject) parser.parse(mauticParam);
            logger.info("Mautic Param : " + mauticParam);
            System.out.println("Input : " + inputJO);
            for (Object className : inputJO.keySet())
            {
                // logger.info("Class :" + className.toString());
                Class c;
                if ("Class".equals(className.toString()))
                {
                    c = Class.forName(this.getClass().getName());
                }
                else if ("PaymentsImpl".equals(className.toString()))
                {
                    c = Class.forName("com.alepo.se.crm.billing.model.impl." + className.toString());
                }
                else
                {
                    c = Class.forName("com.alepo.se.crm.subscriber.model.impl." + className.toString());
                }
                JSONArray arrayJO = (JSONArray) inputJO.get(className);
                org.json.simple.JSONObject itemJO = (org.json.simple.JSONObject) arrayJO.get(0);
                for (Object mautic : itemJO.keySet())
                {
                    String method = itemJO.get(mautic).toString();
                    // logger.info("Method :" + method.toString());
                    Method m = c.getMethod(method.toString());
                    m.setAccessible(true);
                    Object op = null;
                    switch (className.toString())
                    {
                        case "Class" :
                            op = m.invoke(this);
                            break;
                        case "SubscriberImpl" :
                            op = m.invoke(subscriber);
                            break;
                        case "SubscriberDetailImpl" :
                            op = m.invoke(subscriberDetail);
                            break;
                        case "PaymentsImpl" :
                            if ((Long) payment.getPaymentNumber() != null)
                            {
                                op = m.invoke(payment);
                            }
                            break;
                    }
                    outputJO.put(mautic, op != null ? op.toString() : null);
                }
            }
            logger.info("Json Created:" + outputJO.toString());
            try
            {
                RestResponse restResponse = ffmClient.postFFM(provisioningTarget.getWebServiceEndPoint(),
                        JSONFactoryUtil.createJSONObject(outputJO.toString()));
                String statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
                logger.info("Status Message :" + statusMessage);
            }
            catch (JSONException e)
            {
                logger.error("Error while converting JSON string to JSON OBJECT");
                logger.error(e.getMessage());
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error("Error while fetching service for subscriber :" + e.getMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while getting data from database :" + e.getMessage());
        }
        catch (ParseException e)
        {
            logger.error("Error while parsing mautic parameters from system parameter :" + e.getMessage());
        }
        catch (ClassNotFoundException e)
        {
            logger.error("Class name defined in mautic parameter is invalid :" + e.getMessage());
        }
        catch (NoSuchMethodException e)
        {
            logger.error("Method name defined in mautic parameter is invalid :" + e.getMessage());
        }
        catch (IllegalAccessException | InvocationTargetException e)
        {
            logger.error("Error while invoking the defined method in mautic parameter :" + e.getMessage());
        }
    }


    public String getUserId()
    {
        return userId;
    }


    public void setUserId(String userId)
    {
        this.userId = userId;
    }


    public String getMauticUpdateUserId()
    {
        return mauticUpdateUserId;
    }


    public void setMauticUpdateUserId(String mauticUpdateUserId)
    {
        this.mauticUpdateUserId = mauticUpdateUserId;
    }


    public String getServiceOption()
    {
        return serviceOption;
    }


    public void setServiceOption(String serviceOption)
    {
        this.serviceOption = serviceOption;
    }


    public String getSubscriptionIdentifier()
    {
        return subscriptionIdentifier;
    }


    public void setSubscriptionIdentifier(String subscriptionIdentifier)
    {
        this.subscriptionIdentifier = subscriptionIdentifier;
    }


    public String getWalletBalance()
    {
        return walletBalance;
    }


    public void setWalletBalance(String walletBalance)
    {
        this.walletBalance = walletBalance;
    }


    public String getTimeBalance()
    {
        return timeBalance;
    }


    public void setTimeBalance(String timeBalance)
    {
        this.timeBalance = timeBalance;
    }


    public String getDataBalance()
    {
        return dataBalance;
    }


    public void setDataBalance(String dataBalance)
    {
        this.dataBalance = dataBalance;
    }


    public String getSmsBalance()
    {
        return smsBalance;
    }


    public void setSmsBalance(String smsBalance)
    {
        this.smsBalance = smsBalance;
    }


    public String getMmsBalance()
    {
        return mmsBalance;
    }


    public void setMmsBalance(String mmsBalance)
    {
        this.mmsBalance = mmsBalance;
    }
}
