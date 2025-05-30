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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.StringJoiner;

import org.json.JSONException;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


/**
 * The MauticUpdateSubscriberExecutor class is responsible for updating subscriber
 * information in Mautic. It implements the Runnable interface, enabling instances of this
 * class to be executed by a thread. The class is designed to handle the batching and
 * processing of subscriber updates based on provided indices.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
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
    private long companyId;


    /**
     * Constructs a new MauticUpdateSubscriberExecutor with the specified parameters. This
     * constructor initializes the executor with the REST client, provisioning targets,
     * Mautic parameters, and index range for processing.
     *
     * @param ffmClient The REST client used for communication with the server.
     * @param provisioningTarget The provisioning targets to be updated in Mautic.
     * @param mauticParam Parameters specific to Mautic's API needs.
     * @param startIndex The starting index of the subscriber batch to be processed.
     * @param endIndex The ending index of the subscriber batch to be processed.
     *
     * @AIGeneratedComment.
     */
    public MauticUpdateSubscriberExecutor(AlepoRESTClient ffmClient, ProvisioningTargets provisioningTarget, String mauticParam, int startIndex,
            int endIndex, long companyId)
    {
        this.ffmClient = ffmClient;
        this.provisioningTarget = provisioningTarget;
        this.mauticParam = mauticParam;
        this.offset = startIndex;
        this.limit = endIndex;
        this.companyId = companyId;
    }


    /**
     * Executes the core logic of the MauticUpdateSubscriberExecutor in a separate thread.
     * This method is the entry point for the executor when it is run as a thread. It
     * typically contains the main processing workflow for updating subscriber information
     * in Mautic.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            fetchAndUpdateSubscriberOnMautic();
        }
        finally
        {
            this.ffmClient = null;
            this.provisioningTarget = null;
            this.mauticParam = null;
            this.offset = 0;
            this.limit = 0;
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Fetches the subscriber information from the local system and updates the
     * corresponding data in Mautic. This method is used for ensuring that the subscriber
     * information in Mautic is in sync with the local system's data.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Updates the subscriber information in Mautic using the provided user ID. This
     * method is intended to synchronize subscriber data with the Mautic marketing
     * automation tool.
     *
     * @param userId The user ID of the subscriber to update in Mautic.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the user ID associated with the current instance.
     *
     * @return The user ID.
     *
     * @AIGeneratedComment.
     */
    public String getUserId()
    {
        return userId;
    }


    /**
     * Sets the user ID for the current instance.
     *
     * @param userId The new user ID to be set.
     *
     * @AIGeneratedComment.
     */
    public void setUserId(String userId)
    {
        this.userId = userId;
    }


    /**
     * Retrieves the Mautic update user ID associated with the current instance.
     *
     * @return The Mautic update user ID.
     *
     * @AIGeneratedComment.
     */
    public String getMauticUpdateUserId()
    {
        return mauticUpdateUserId;
    }


    /**
     * Sets the user ID for updating a subscriber in Mautic for the current instance.
     *
     * @param mauticUpdateUserId The new Mautic user ID to be set.
     *
     * @AIGeneratedComment.
     */
    public void setMauticUpdateUserId(String mauticUpdateUserId)
    {
        this.mauticUpdateUserId = mauticUpdateUserId;
    }


    /**
     * Retrieves the service option currently set for this instance.
     *
     * @return The service option value.
     *
     * @AIGeneratedComment.
     */
    public String getServiceOption()
    {
        return serviceOption;
    }


    /**
     * Assigns a service option to the current instance.
     *
     * @param serviceOption The service option to be assigned.
     *
     * @AIGeneratedComment.
     */
    public void setServiceOption(String serviceOption)
    {
        this.serviceOption = serviceOption;
    }


    /**
     * Retrieves the subscription identifier associated with the current instance.
     *
     * @return The subscription identifier.
     *
     * @AIGeneratedComment.
     */
    public String getSubscriptionIdentifier()
    {
        return subscriptionIdentifier;
    }


    /**
     * Sets the subscription identifier for the current instance.
     *
     * @param subscriptionIdentifier The new subscription identifier to be set.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriptionIdentifier(String subscriptionIdentifier)
    {
        this.subscriptionIdentifier = subscriptionIdentifier;
    }


    /**
     * Retrieves the current wallet balance of the account.
     *
     * @return The wallet balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getWalletBalance()
    {
        return walletBalance;
    }


    /**
     * Sets the wallet balance for the account.
     *
     * @param walletBalance The new wallet balance to set.
     *
     * @AIGeneratedComment.
     */
    public void setWalletBalance(String walletBalance)
    {
        this.walletBalance = walletBalance;
    }


    /**
     * Retrieves the current time balance of the account.
     *
     * @return The time balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getTimeBalance()
    {
        return timeBalance;
    }


    /**
     * Sets the time balance for the account.
     *
     * @param timeBalance The new time balance to set.
     *
     * @AIGeneratedComment.
     */
    public void setTimeBalance(String timeBalance)
    {
        this.timeBalance = timeBalance;
    }


    /**
     * Retrieves the current data balance of the account.
     *
     * @return The data balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getDataBalance()
    {
        return dataBalance;
    }


    /**
     * Sets the data balance for the account.
     *
     * @param dataBalance The new data balance to set.
     *
     * @AIGeneratedComment.
     */
    public void setDataBalance(String dataBalance)
    {
        this.dataBalance = dataBalance;
    }


    /**
     * Retrieves the current SMS balance of the account.
     *
     * @return The SMS balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getSmsBalance()
    {
        return smsBalance;
    }


    /**
     * Sets the SMS balance for the account.
     *
     * @param smsBalance The new SMS balance to set.
     *
     * @AIGeneratedComment.
     */
    public void setSmsBalance(String smsBalance)
    {
        this.smsBalance = smsBalance;
    }


    /**
     * Retrieves the current MMS balance of the account.
     *
     * @return The MMS balance as a String.
     *
     * @AIGeneratedComment.
     */
    public String getMmsBalance()
    {
        return mmsBalance;
    }


    /**
     * Sets the MMS balance for the account.
     *
     * @param mmsBalance The new MMS balance to set.
     *
     * @AIGeneratedComment.
     */
    public void setMmsBalance(String mmsBalance)
    {
        this.mmsBalance = mmsBalance;
    }
}
