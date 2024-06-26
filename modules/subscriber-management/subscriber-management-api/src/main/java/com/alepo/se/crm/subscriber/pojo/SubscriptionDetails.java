package com.alepo.se.crm.subscriber.pojo;

import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Encapsulates the detailed information about a subscriber's subscription.
 *
 * The SubscriptionDetails class is designed to hold all the necessary information about a
 * subscriber's plan, including the plan name, subscription blocks, and other relevant
 * details. It provides methods to access and manipulate this information.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriptionDetails
{

    private static Log log = LogFactoryUtil.getLog(SubscriptionDetails.class);
    private String planName;
    private String planDescription;
    /**
     * Holds a list of SubscriptionInfo blocks representing the various aspects of a
     * subscription.
     *
     * This list is used to store detailed information about the subscription, such as
     * billing cycles, service tiers, and feature entitlements. The ArrayList is
     * initialized empty and is intended to be populated with SubscriptionInfo objects as
     * the subscription is defined and modified.
     *
     * @AIGeneratedComment.
     */
    private Subscriber subscriber;
    private List<SubscriptionInfo> blocks = new ArrayList<SubscriptionInfo>();


    /**
     * Constructs a new SubscriptionDetails instance for a given subscriber.
     *
     * This constructor initializes the SubscriptionDetails object with the data from the
     * provided Subscriber instance. It is responsible for setting up the initial state of
     * the object that will hold detailed information about the subscriber's subscription.
     *
     * @param subscriber The Subscriber object containing the information needed to
     *            initialize the details.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionDetails(Subscriber subscriber)
    {
        try
        {
            Plan plan = PlanLocalServiceUtil.getPlan(subscriber.getProductIndex());
            this.subscriber = subscriber;
            this.planName = plan.getPlanName();
            this.planDescription = plan.getDescription();
            try
            {
                List<SubscriptionIdentifier> subscriptionIdentifierList = SubscriptionIdentifierLocalServiceUtil
                        .getBySubscriberIndex(subscriber.getSubscriberIndex());
                for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifierList)
                {
                    blocks.add(new SubscriptionInfo(subscriber, subscriptionIdentifier.getSubscriptionIdentifierIndex(),
                            subscriptionIdentifier.getIdentifierKey(), subscriptionIdentifier.getIdentifierValue(),
                            subscriptionIdentifier.getSubscriptionType()));
                }
            }
            catch (Exception e)
            {
                log.error(e);
            }
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Retrieves the name of the plan associated with the current subscription.
     *
     * This method is used to obtain the human-readable name of the plan that the
     * subscriber is currently enrolled in. It is typically called when displaying
     * subscription details in the user interface or generating reports.
     *
     * @return The name of the subscription plan as a String.
     *
     * @AIGeneratedComment.
     */
    public String getPlanName()
    {
        return planName;
    }


    /**
     * Sets the name of the subscription plan. This name is used to identify the plan
     * within the system and to present it to users.
     *
     * @param planName the name of the subscription plan to be set
     *
     * @AIGeneratedComment.
     */
    public void setPlanName(String planName)
    {
        this.planName = planName;
    }


    /**
     * Retrieves the description of the subscription plan. This description provides
     * additional details about the plan and its features.
     *
     * @return The description of the subscription plan.
     *
     * @AIGeneratedComment.
     */
    public String getPlanDescription()
    {
        return planDescription;
    }


    /**
     * Sets the description of the subscription plan. This description provides additional
     * details about the plan and its features.
     *
     * @param planDescription the description of the subscription plan to be set
     *
     * @AIGeneratedComment.
     */
    public void setPlanDescription(String planDescription)
    {
        this.planDescription = planDescription;
    }


    /**
     * Retrieves the list of subscription blocks associated with the current subscription.
     * Each block in the list represents a segment or part of the overall subscription.
     *
     * @return A list of SubscriptionInfo blocks.
     *
     * @AIGeneratedComment.
     */
    public List<SubscriptionInfo> getBlocks()
    {
        return blocks;
    }


    /**
     * Sets the list of subscription blocks for the current subscription. Each block in
     * the list represents a segment or part of the overall subscription and can contain
     * its own subscription information.
     *
     * @param blocks the list of SubscriptionInfo blocks to be set
     *
     * @AIGeneratedComment.
     */
    public void setBlocks(List<SubscriptionInfo> blocks)
    {
        this.blocks = blocks;
    }

    /**
     * The SubscriptionInfo class encapsulates all the information related to a
     * subscription. It includes details such as subscriber information, subscription
     * identifiers, and subscription type. This class provides methods to access and
     * modify these details.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    public class SubscriptionInfo
    {

        private String indentifier;
        private String iType;
        /**
         * An instance of OptionAndParameter used to store options and parameters related
         * to the subscription. This variable is initialized to a new instance of
         * OptionAndParameter.
         *
         * @AIGeneratedComment.
         */
        private String subscriptionType;
        private OptionAndParameter option = new OptionAndParameter();


        /**
         * Constructs a new SubscriptionInfo object with the provided subscriber details
         * and subscription parameters. This constructor initializes the subscription with
         * the given identifier index, key, value, and type.
         *
         * @param subscriber the Subscriber associated with this subscription
         * @param subscriptionIdentifierIndex the index of the identifier for the
         *            subscription
         * @param identifierKey the key part of the identifier
         * @param identifierValue the value part of the identifier
         * @param subscriptionType the type of the subscription
         *
         * @AIGeneratedComment.
         */
        public SubscriptionInfo(Subscriber subscriber, Long subscriptionIdentifierIndex, String identifierKey, String identifierValue,
                String subscriptionType)
        {
            try
            {
                this.iType = identifierKey.toLowerCase();
                this.indentifier = identifierValue;
                this.subscriptionType = subscriptionType;
                List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil
                        .getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, ServiceState.ACTIVE.getIntValue());
                for (ServicesTransactions servicesTransaction : servicesTransactions)
                {
                    ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil
                            .getServiceOptions((long) servicesTransaction.getServiceOptionIndex());
                    if (serviceOption.getPurchaseOption() == 0)
                    {
                        option.getServiceDetails().add(new ServiceDetails(serviceOption, servicesTransaction));
                    }
                }
                List<BankInstances> bankMappings = BankInstancesLocalServiceUtil.fetchSubscriberAllBankUsingIndetifier(this.iType, this.indentifier,
                        subscriber.getSubscriberIndex());
                for (BankInstances bankInstances : bankMappings)
                {
                    option.getBanks().add(bankInstances);
                }
            }
            catch (Exception e)
            {
                log.error(e);
            }
        }


        /**
         * Retrieves the identifier of the subscription. This identifier is unique to each
         * subscription and is used to reference the subscription within the system.
         *
         * @return The identifier of the subscription.
         *
         * @AIGeneratedComment.
         */
        public String getIndentifier()
        {
            return indentifier;
        }


        /**
         * Sets the identifier for the subscription. This identifier is used to uniquely
         * identify a subscription within the system.
         *
         * @param indentifier the unique identifier to be set for the subscription
         *
         * @AIGeneratedComment.
         */
        public void setIndentifier(String indentifier)
        {
            this.indentifier = indentifier;
        }


        /**
         * Retrieves the iType property of this instance. The iType is a string that
         * represents a specific type identifier for the instance.
         *
         * @return The string representing the type identifier.
         *
         * @AIGeneratedComment.
         */
        public String getiType()
        {
            return iType;
        }


        /**
         * Sets the iType property of this instance. The iType is a string that represents
         * a specific type identifier for the instance.
         *
         * @param iType The string representing the type identifier.
         *
         * @AIGeneratedComment.
         */
        public void setiType(String iType)
        {
            this.iType = iType;
        }


        /**
         * Retrieves the option part of this instance. This method returns the
         * OptionAndParameter object that represents the configuration of the option.
         *
         * @return The OptionAndParameter object representing the option part.
         *
         * @AIGeneratedComment.
         */
        public OptionAndParameter getOption()
        {
            return option;
        }


        /**
         * Sets the option part of this instance with the provided OptionAndParameter
         * object. This method allows for the configuration of the option details.
         *
         * @param option The OptionAndParameter object to set as the option part.
         *
         * @AIGeneratedComment.
         */
        public void setOption(OptionAndParameter option)
        {
            this.option = option;
        }


        /**
         * Provides a string representation of the OptionAndParameter object for debugging
         * or logging purposes. This method overrides the default toString method and is
         * used to give a textual representation of the instance's state.
         *
         * @return A string representation of the OptionAndParameter object.
         *
         * @AIGeneratedComment.
         */
        @Override
        public String toString()
        {
            return "{ indentifier:" + indentifier + ", iType:" + iType + ", option :" + option + "}";
        }


        /**
         * Retrieves the subscription type associated with the option or parameter. The
         * returned string represents the category or nature of the subscription.
         *
         * @return The string representing the subscription type.
         *
         * @AIGeneratedComment.
         */
        public String getSubscriptionType()
        {
            return subscriptionType;
        }


        /**
         * Sets the type of subscription associated with an option or parameter. The
         * subscription type is a string that identifies the category or nature of the
         * subscription.
         *
         * @param subscriptionType The string representing the type of subscription.
         *
         * @AIGeneratedComment.
         */
        public void setSubscriptionType(String subscriptionType)
        {
            this.subscriptionType = subscriptionType;
        }
    }
    /**
     * Represents a collection of options and parameters that are used to configure
     * services or products. This class serves as a container for various settings and
     * configurations.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    public class OptionAndParameter
    {

        /**
         * Maintains a list of BankInstances that represent different banking instances
         * available. This list is initially empty and is intended to be filled with
         * BankInstances as needed.
         *
         * @AIGeneratedComment.
         */
        /**
         * Holds a list of ServiceDetails objects that represent various services
         * associated with an option or parameter. The list is initialized as empty and
         * can be populated with ServiceDetails instances.
         *
         * @AIGeneratedComment.
         */
        private List<BankInstances> banks = new ArrayList<BankInstances>();
        private List<ServiceDetails> serviceDetails = new ArrayList<ServiceDetails>();


        /**
         * Retrieves the list of bank instances. This method returns the current set of
         * bank instances that have been configured or set for the context.
         *
         * @return A list of BankInstances objects.
         *
         * @AIGeneratedComment.
         */
        public List<BankInstances> getBanks()
        {
            Collections.sort(banks, new BankComp());
            return banks;
        }


        /**
         * Sets the list of bank instances for the current context. This method allows for
         * the updating of bank instance information associated with a particular process
         * or transaction.
         *
         * @param banks A list of BankInstances objects to set.
         *
         * @AIGeneratedComment.
         */
        public void setBanks(List<BankInstances> banks)
        {
            this.banks = banks;
        }


        /**
         * Retrieves the list of service details. This method returns the current set of
         * service details that have been configured or set for the context.
         *
         * @return A list of ServiceDetails objects.
         *
         * @AIGeneratedComment.
         */
        public List<ServiceDetails> getServiceDetails()
        {
            return serviceDetails;
        }


        /**
         * Sets the list of service details for the current context. This method allows
         * for the updating of service details associated with a particular process or
         * transaction.
         *
         * @param serviceDetails A list of ServiceDetails objects to set.
         *
         * @AIGeneratedComment.
         */
        public void setServiceDetails(List<ServiceDetails> serviceDetails)
        {
            this.serviceDetails = serviceDetails;
        }

        /**
         * The BankComp class provides comparison logic for BankInstances objects. It
         * implements the Comparator interface, allowing it to be used to sort collections
         * of BankInstances.
         *
         * @AIGeneratedComment.
         *
         * @author jitendra.jaware
         */
        private class BankComp implements Comparator<BankInstances>
        {

            /**
             * Compares two BankInstances objects to determine their ordering with respect
             * to each other. This method is used for sorting purposes and can be utilized
             * by sort functions that require a comparison logic.
             *
             * @param o1 The first BankInstances object to be compared.
             * @param o2 The second BankInstances object to be compared.
             * @return A negative integer, zero, or a positive integer as the first
             *         argument is less than, equal to, or greater than the second.
             *
             * @AIGeneratedComment.
             */
            @Override
            public int compare(BankInstances o1, BankInstances o2)
            {
                try
                {
                    return -(o1.getBankName().compareTo(o2.getBankName()));
                }
                catch (Exception e)
                {
                    log.error(e);
                }
                return 1;
            }
        }


        /**
         * Provides a string representation of the ServiceDetails object, typically for
         * logging or debugging purposes. This method overrides the default toString
         * method to provide detailed information about the service details.
         *
         * @return A string representation of the ServiceDetails instance.
         *
         * @AIGeneratedComment.
         */
        @Override
        public String toString()
        {
            return "{ banks: " + banks + ", serviceDetails:" + serviceDetails + "}";
        }
    }
    /**
     * The ServiceDetails class encapsulates all the relevant information about a service,
     * including its options and transactional data. It holds the parameters and provides
     * methods to access and manipulate the service details.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    public class ServiceDetails
    {

        private ServiceOptions sOption;
        private Long serviceTransactionIndex;
        /**
         * A map holding service parameters with a nested map structure. The outer map's
         * key is a string representing the service parameter category, while the inner
         * map holds key-value pairs of the actual parameters.
         *
         * @AIGeneratedComment.
         */
        private Map<String, Map<String, String>> sParameters = new HashMap<String, Map<String, String>>();
        private String serviceName = StringPool.BLANK;
        private String serviceValidity = StringPool.BLANK;


        /**
         * Constructs a new ServiceDetails object with the specified service options and
         * service transactions. This constructor initializes the service details with the
         * given options and transactional data.
         *
         * @param sOption The service options to be used for this service detail.
         * @param serviceTransaction The transactional data associated with the service.
         *
         * @AIGeneratedComment.
         */
        public ServiceDetails(ServiceOptions sOption, ServicesTransactions serviceTransaction)
        {
            DateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
            this.sOption = sOption;
            this.serviceTransactionIndex = serviceTransaction.getServiceTransactionIndex();
            try
            {
                if (serviceTransaction.getEndDate() != null)
                    this.serviceValidity = dateFormat.format(serviceTransaction.getEndDate());
                else
                    this.serviceValidity = StringPool.BLANK;
                this.serviceName = ServicesLocalServiceUtil.getServices((long) sOption.getServiceIndex()).getServiceName();
            }
            catch (PortalException porExcp)
            {
                log.error(porExcp);
                // log.debug(porExcp.getMessage());
            }
            catch (SystemException sysExcp)
            {
                log.error(sysExcp);
                // log.debug(sysExcp.getMessage());
            }
        }


        /**
         * Obtains the name of the service. This name is typically a human-readable
         * identifier used to reference the service in various operations.
         *
         * @return The name of the service as a string.
         *
         * @AIGeneratedComment.
         */
        public String getServiceName()
        {
            return serviceName;
        }


        /**
         * Retrieves the current set of options for the service. These options may include
         * configurations that affect the service's behavior.
         *
         * @return The current ServiceOptions object containing the service's
         *         configuration.
         *
         * @AIGeneratedComment.
         */
        public ServiceOptions getsOption()
        {
            return sOption;
        }


        /**
         * Sets the options for the service. The sOption parameter allows for the
         * configuration of service-specific options that may alter its behavior.
         *
         * @param sOption The ServiceOptions object containing configuration options for
         *            the service.
         *
         * @AIGeneratedComment.
         */
        public void setsOption(ServiceOptions sOption)
        {
            this.sOption = sOption;
        }


        /**
         * Gets a map of the parameters associated with the service. These parameters are
         * key-value pairs used to store additional information required by the service.
         *
         * @return A map containing the service parameters as key-value pairs.
         *
         * @AIGeneratedComment.
         */
        public Map<String, String> getParameters()
        {
            return sParameters.get(serviceTransactionIndex + "");
        }


        /**
         * Retrieves the index of the service transaction. This index is a unique
         * identifier for the transaction and can be used in tracking and managing service
         * operations.
         *
         * @return The unique index of the service transaction.
         *
         * @AIGeneratedComment.
         */
        public Long getServiceTransactionIndex()
        {
            return serviceTransactionIndex;
        }


        /**
         * Assigns an index to the service transaction. This index is used to uniquely
         * identify the transaction within a set of service operations.
         *
         * @param serviceTransactionIndex The unique index to be set for the service
         *            transaction.
         *
         * @AIGeneratedComment.
         */
        public void setServiceTransactionIndex(Long serviceTransactionIndex)
        {
            this.serviceTransactionIndex = serviceTransactionIndex;
        }


        /**
         * Retrieves the validity period of the service. This method returns a string that
         * represents the duration or expiry of the service.
         *
         * @return The validity period of the service as a string.
         *
         * @AIGeneratedComment.
         */
        public String getServiceValidity()
        {
            return serviceValidity;
        }


        /**
         * Sets the validity period of the service. The serviceValidity parameter is
         * expected to represent the duration or expiry of the service in a predefined
         * format.
         *
         * @param serviceValidity The string representation of the service's validity
         *            period.
         *
         * @AIGeneratedComment.
         */
        public void setServiceValidity(String serviceValidity)
        {
            this.serviceValidity = serviceValidity;
        }


        /**
         * Overrides the default toString method to provide a string representation of the
         * object. Typically used for logging and debugging purposes where a
         * human-readable format of the object is required.
         *
         * @return A string description of the object, including its state and values of
         *         its attributes.
         *
         * @AIGeneratedComment.
         */
        @Override
        public String toString()
        {
            return "{ sOption:" + sOption + ",serviceTransactionIndex:" + serviceTransactionIndex + ",sParameters:" + sParameters + " ,serviceName:"
                    + serviceName + " ,serviceValidity:" + serviceValidity + " }";
        }
    }


    /**
     * Converts the current state of the object into a string representation. This can be
     * used for logging or debugging purposes to get a quick textual snapshot of the
     * object's state.
     *
     * @return A string representation of the object's current state.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "{planName:" + planName + ",planDescription:" + planDescription + ",subscriber:" + subscriber + ",blocks:" + blocks + "}";
    }
}