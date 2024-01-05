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


public class SubscriptionDetails
{

    private static Log log = LogFactoryUtil.getLog(SubscriptionDetails.class);
    private String planName;
    private String planDescription;
    private Subscriber subscriber;
    private List<SubscriptionInfo> blocks = new ArrayList<SubscriptionInfo>();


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


    public String getPlanName()
    {
        return planName;
    }


    public void setPlanName(String planName)
    {
        this.planName = planName;
    }


    public String getPlanDescription()
    {
        return planDescription;
    }


    public void setPlanDescription(String planDescription)
    {
        this.planDescription = planDescription;
    }


    public List<SubscriptionInfo> getBlocks()
    {
        return blocks;
    }


    public void setBlocks(List<SubscriptionInfo> blocks)
    {
        this.blocks = blocks;
    }

    public class SubscriptionInfo
    {

        private String indentifier;
        private String iType;
        private String subscriptionType;
        private OptionAndParameter option = new OptionAndParameter();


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


        public String getIndentifier()
        {
            return indentifier;
        }


        public void setIndentifier(String indentifier)
        {
            this.indentifier = indentifier;
        }


        public String getiType()
        {
            return iType;
        }


        public void setiType(String iType)
        {
            this.iType = iType;
        }


        public OptionAndParameter getOption()
        {
            return option;
        }


        public void setOption(OptionAndParameter option)
        {
            this.option = option;
        }


        @Override
        public String toString()
        {
            return "{ indentifier:" + indentifier + ", iType:" + iType + ", option :" + option + "}";
        }


        public String getSubscriptionType()
        {
            return subscriptionType;
        }


        public void setSubscriptionType(String subscriptionType)
        {
            this.subscriptionType = subscriptionType;
        }
    }
    public class OptionAndParameter
    {

        private List<BankInstances> banks = new ArrayList<BankInstances>();
        private List<ServiceDetails> serviceDetails = new ArrayList<ServiceDetails>();


        public List<BankInstances> getBanks()
        {
            Collections.sort(banks, new BankComp());
            return banks;
        }


        public void setBanks(List<BankInstances> banks)
        {
            this.banks = banks;
        }


        public List<ServiceDetails> getServiceDetails()
        {
            return serviceDetails;
        }


        public void setServiceDetails(List<ServiceDetails> serviceDetails)
        {
            this.serviceDetails = serviceDetails;
        }

        private class BankComp implements Comparator<BankInstances>
        {

            @Override
            public int compare(BankInstances o1, BankInstances o2)
            {
                try
                {
                    /**
                     * Return in reverse order of natural ordering by BankName
                     */
                    return -(o1.getBankName().compareTo(o2.getBankName()));
                }
                catch (Exception e)
                {
                    log.error(e);
                }
                return 1;
            }
        }


        @Override
        public String toString()
        {
            return "{ banks: " + banks + ", serviceDetails:" + serviceDetails + "}";
        }
    }
    public class ServiceDetails
    {

        private ServiceOptions sOption;
        private Long serviceTransactionIndex;
        private Map<String, Map<String, String>> sParameters = new HashMap<String, Map<String, String>>();
        private String serviceName = StringPool.BLANK;
        private String serviceValidity = StringPool.BLANK;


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
            /**
             * try { DelegateContext context = new DelegateContext();
             * context.setOperationCode(Operations.GET_USERS_SERVICES);
             * context.setValue("subscriberId", subscriber.getSubscriberId());
             * DelegateResponse delegateResponse =
             * DelegateHandler.getInstance().process(context); if
             * (delegateResponse.getStatusCode().intValue() == 0) { if
             * (delegateResponse.getKeyparamMap().size() != 0) { Map<String, Object>
             * responseMap = delegateResponse.getKeyparamMap(); if
             * (responseMap.containsKey("rowMap")) { Map<String, String>[] rows =
             * (Map<String, String>[]) responseMap.get("rowMap"); for (Map<String, String>
             * map : rows) { if (map.containsKey("serviceParameters") &&
             * StringUtils.isNotBlank(map.get("serviceParameters"))) { String
             * serviceParameters = map.get("serviceParameters"); log.debug("ServiceDetails
             * Service Parameter : " + serviceParameters); String[] parameters =
             * serviceParameters.split("@@"); for (int pIndex = 0; pIndex <
             * parameters.length; pIndex++) { String[] keyValueParam =
             * parameters[pIndex].split(";"); Map<String, String> keyValueMap = new
             * HashMap<String, String>(); for (int keyParamIndex = 0; keyParamIndex <
             * keyValueParam.length; keyParamIndex++) { String[] keyValue =
             * keyValueParam[keyParamIndex].split("="); if (keyValue.length == 2) {
             * keyValueMap.put(keyValue[0], keyValue[1]); } else {
             * keyValueMap.put(keyValue[0], ""); } } int sti =
             * Integer.parseInt(keyValueMap.get("serviceTransactionIndex")); String
             * serviceTransactionColumnName = ""; if
             * (keyValueMap.get("serviceTransactionColumn") != null &&
             * !keyValueMap.get("serviceTransactionColumn").equals("null")) {
             * serviceTransactionColumnName = keyValueMap.get("serviceTransactionColumn");
             * } String parameterName = keyValueMap.get("parameterName"); String
             * valueInputControl = keyValueMap.get("valueInputControl"); if
             * (valueInputControl.equals("0") || valueInputControl.equals("2")) {
             * Map<String, String> objMap1 = ConfUtil.getInstance().getKeyValues("[" +
             * parameterName + "]", "admin.conf"); Set<String> objValues =
             * objMap1.keySet(); log.trace("objMap1====" + objMap1); String
             * convertedStValue = ""; Iterator<String> objIterator = objValues.iterator();
             * while (objIterator.hasNext()) { String objEntry = objIterator.next();
             * List<String> optionIds11 = null; if (serviceTransactionColumnName != null)
             * { optionIds11 = Arrays.asList(serviceTransactionColumnName.split(",")); }
             * log.trace("optionIds11====" + optionIds11); if (optionIds11 != null &&
             * optionIds11.contains(objEntry)) { if
             * (StringUtils.isEmpty(convertedStValue)) { log.trace("adding value in string
             * ======" + objEntry); convertedStValue = objMap1.get(objEntry); } else {
             * log.trace("adding value in string ======" + objMap1.get(objEntry));
             * convertedStValue = convertedStValue + "," + objMap1.get(objEntry); } } }
             * serviceTransactionColumnName = convertedStValue; } if
             * (!sParameters.containsKey(sti + "")) { sParameters.put(sti + "", new
             * HashMap<String, String>()); } if
             * (StringUtils.isNotEmpty(keyValueMap.get("displayType")) &&
             * !keyValueMap.get("displayType").equalsIgnoreCase("4")) { if
             * (valueInputControl.equals("4")) { sParameters.get(sti +
             * "").put(keyValueMap.get("parameterName"), "****"); } else {
             * sParameters.get(sti + "").put(keyValueMap.get("parameterName"),
             * serviceTransactionColumnName); } } } } else { log.debug("ServiceDetails
             * Service Parameter is EMPTY"); } } } } } } catch (RuntimeException runExcp)
             * { log.error(runExcp); log.debug(runExcp.getMessage()); }
             **/
        }


        public String getServiceName()
        {
            return serviceName;
        }


        public ServiceOptions getsOption()
        {
            return sOption;
        }


        public void setsOption(ServiceOptions sOption)
        {
            this.sOption = sOption;
        }


        public Map<String, String> getParameters()
        {
            return sParameters.get(serviceTransactionIndex + "");
        }


        public Long getServiceTransactionIndex()
        {
            return serviceTransactionIndex;
        }


        public void setServiceTransactionIndex(Long serviceTransactionIndex)
        {
            this.serviceTransactionIndex = serviceTransactionIndex;
        }


        public String getServiceValidity()
        {
            return serviceValidity;
        }


        public void setServiceValidity(String serviceValidity)
        {
            this.serviceValidity = serviceValidity;
        }


        @Override
        public String toString()
        {
            return "{ sOption:" + sOption + ",serviceTransactionIndex:" + serviceTransactionIndex + ",sParameters:" + sParameters + " ,serviceName:"
                    + serviceName + " ,serviceValidity:" + serviceValidity + " }";
        }
    }


    @Override
    public String toString()
    {
        return "{planName:" + planName + ",planDescription:" + planDescription + ",subscriber:" + subscriber + ",blocks:" + blocks + "}";
    }
}