/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ServicesTransactionsUpdateHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsUpdateHistory
 * @generated
 */
public class ServicesTransactionsUpdateHistoryWrapper extends BaseModelWrapper<ServicesTransactionsUpdateHistory>
        implements
            ModelWrapper<ServicesTransactionsUpdateHistory>,
            ServicesTransactionsUpdateHistory
{

    public ServicesTransactionsUpdateHistoryWrapper(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        super(servicesTransactionsUpdateHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyIndex", getHistoryIndex());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("servicePurchaseDate", getServicePurchaseDate());
        attributes.put("serviceActivationDate", getServiceActivationDate());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
        attributes.put("inputData1", getInputData1());
        attributes.put("inputData2", getInputData2());
        attributes.put("inputData3", getInputData3());
        attributes.put("inputData4", getInputData4());
        attributes.put("inputData5", getInputData5());
        attributes.put("inputData6", getInputData6());
        attributes.put("inputData7", getInputData7());
        attributes.put("inputData8", getInputData8());
        attributes.put("inputData9", getInputData9());
        attributes.put("inputData10", getInputData10());
        attributes.put("provisioningStatus", getProvisioningStatus());
        attributes.put("state", getState());
        attributes.put("serviceCycleCount", getServiceCycleCount());
        attributes.put("alertsCount", getAlertsCount());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("inputData11", getInputData11());
        attributes.put("inputData12", getInputData12());
        attributes.put("inputData13", getInputData13());
        attributes.put("inputData14", getInputData14());
        attributes.put("inputData15", getInputData15());
        attributes.put("inputData16", getInputData16());
        attributes.put("inputData17", getInputData17());
        attributes.put("inputData18", getInputData18());
        attributes.put("inputData19", getInputData19());
        attributes.put("inputData20", getInputData20());
        attributes.put("inputData21", getInputData21());
        attributes.put("inputData22", getInputData22());
        attributes.put("inputData23", getInputData23());
        attributes.put("inputData24", getInputData24());
        attributes.put("inputData25", getInputData25());
        attributes.put("inputData26", getInputData26());
        attributes.put("inputData27", getInputData27());
        attributes.put("inputData28", getInputData28());
        attributes.put("inputData29", getInputData29());
        attributes.put("inputData30", getInputData30());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("serviceTokens", getServiceTokens());
        attributes.put("ratingTokens", getRatingTokens());
        attributes.put("priorityTokens", getPriorityTokens());
        attributes.put("suspendDate", getSuspendDate());
        attributes.put("barringStatus", getBarringStatus());
        attributes.put("deposit", getDeposit());
        attributes.put("depositWaiverAmount", getDepositWaiverAmount());
        attributes.put("subscriptionIdentifierIndex", getSubscriptionIdentifierIndex());
        attributes.put("setupFeeWaiverAmount", getSetupFeeWaiverAmount());
        attributes.put("billingActionCode", getBillingActionCode());
        attributes.put("LastModify", getLastModify());
        attributes.put("SubscriptionIndex", getSubscriptionIndex());
        attributes.put("LasthistoryIndex", getLasthistoryIndex());
        attributes.put("taxExemptionCode", getTaxExemptionCode());
        attributes.put("taxSitusRule", getTaxSitusRule());
        attributes.put("regulatoryCode", getRegulatoryCode());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long historyIndex = (Long) attributes.get("historyIndex");
        if (historyIndex != null)
        {
            setHistoryIndex(historyIndex);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Integer serviceIndex = (Integer) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Date servicePurchaseDate = (Date) attributes.get("servicePurchaseDate");
        if (servicePurchaseDate != null)
        {
            setServicePurchaseDate(servicePurchaseDate);
        }
        Date serviceActivationDate = (Date) attributes.get("serviceActivationDate");
        if (serviceActivationDate != null)
        {
            setServiceActivationDate(serviceActivationDate);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date endDate = (Date) attributes.get("endDate");
        if (endDate != null)
        {
            setEndDate(endDate);
        }
        String inputData1 = (String) attributes.get("inputData1");
        if (inputData1 != null)
        {
            setInputData1(inputData1);
        }
        String inputData2 = (String) attributes.get("inputData2");
        if (inputData2 != null)
        {
            setInputData2(inputData2);
        }
        String inputData3 = (String) attributes.get("inputData3");
        if (inputData3 != null)
        {
            setInputData3(inputData3);
        }
        String inputData4 = (String) attributes.get("inputData4");
        if (inputData4 != null)
        {
            setInputData4(inputData4);
        }
        String inputData5 = (String) attributes.get("inputData5");
        if (inputData5 != null)
        {
            setInputData5(inputData5);
        }
        String inputData6 = (String) attributes.get("inputData6");
        if (inputData6 != null)
        {
            setInputData6(inputData6);
        }
        String inputData7 = (String) attributes.get("inputData7");
        if (inputData7 != null)
        {
            setInputData7(inputData7);
        }
        String inputData8 = (String) attributes.get("inputData8");
        if (inputData8 != null)
        {
            setInputData8(inputData8);
        }
        String inputData9 = (String) attributes.get("inputData9");
        if (inputData9 != null)
        {
            setInputData9(inputData9);
        }
        String inputData10 = (String) attributes.get("inputData10");
        if (inputData10 != null)
        {
            setInputData10(inputData10);
        }
        Integer provisioningStatus = (Integer) attributes.get("provisioningStatus");
        if (provisioningStatus != null)
        {
            setProvisioningStatus(provisioningStatus);
        }
        Integer state = (Integer) attributes.get("state");
        if (state != null)
        {
            setState(state);
        }
        Integer serviceCycleCount = (Integer) attributes.get("serviceCycleCount");
        if (serviceCycleCount != null)
        {
            setServiceCycleCount(serviceCycleCount);
        }
        Integer alertsCount = (Integer) attributes.get("alertsCount");
        if (alertsCount != null)
        {
            setAlertsCount(alertsCount);
        }
        Integer serviceOptionIndex = (Integer) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        String inputData11 = (String) attributes.get("inputData11");
        if (inputData11 != null)
        {
            setInputData11(inputData11);
        }
        String inputData12 = (String) attributes.get("inputData12");
        if (inputData12 != null)
        {
            setInputData12(inputData12);
        }
        String inputData13 = (String) attributes.get("inputData13");
        if (inputData13 != null)
        {
            setInputData13(inputData13);
        }
        String inputData14 = (String) attributes.get("inputData14");
        if (inputData14 != null)
        {
            setInputData14(inputData14);
        }
        String inputData15 = (String) attributes.get("inputData15");
        if (inputData15 != null)
        {
            setInputData15(inputData15);
        }
        String inputData16 = (String) attributes.get("inputData16");
        if (inputData16 != null)
        {
            setInputData16(inputData16);
        }
        String inputData17 = (String) attributes.get("inputData17");
        if (inputData17 != null)
        {
            setInputData17(inputData17);
        }
        String inputData18 = (String) attributes.get("inputData18");
        if (inputData18 != null)
        {
            setInputData18(inputData18);
        }
        String inputData19 = (String) attributes.get("inputData19");
        if (inputData19 != null)
        {
            setInputData19(inputData19);
        }
        String inputData20 = (String) attributes.get("inputData20");
        if (inputData20 != null)
        {
            setInputData20(inputData20);
        }
        String inputData21 = (String) attributes.get("inputData21");
        if (inputData21 != null)
        {
            setInputData21(inputData21);
        }
        String inputData22 = (String) attributes.get("inputData22");
        if (inputData22 != null)
        {
            setInputData22(inputData22);
        }
        String inputData23 = (String) attributes.get("inputData23");
        if (inputData23 != null)
        {
            setInputData23(inputData23);
        }
        String inputData24 = (String) attributes.get("inputData24");
        if (inputData24 != null)
        {
            setInputData24(inputData24);
        }
        String inputData25 = (String) attributes.get("inputData25");
        if (inputData25 != null)
        {
            setInputData25(inputData25);
        }
        String inputData26 = (String) attributes.get("inputData26");
        if (inputData26 != null)
        {
            setInputData26(inputData26);
        }
        String inputData27 = (String) attributes.get("inputData27");
        if (inputData27 != null)
        {
            setInputData27(inputData27);
        }
        String inputData28 = (String) attributes.get("inputData28");
        if (inputData28 != null)
        {
            setInputData28(inputData28);
        }
        String inputData29 = (String) attributes.get("inputData29");
        if (inputData29 != null)
        {
            setInputData29(inputData29);
        }
        String inputData30 = (String) attributes.get("inputData30");
        if (inputData30 != null)
        {
            setInputData30(inputData30);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        String serviceTokens = (String) attributes.get("serviceTokens");
        if (serviceTokens != null)
        {
            setServiceTokens(serviceTokens);
        }
        String ratingTokens = (String) attributes.get("ratingTokens");
        if (ratingTokens != null)
        {
            setRatingTokens(ratingTokens);
        }
        String priorityTokens = (String) attributes.get("priorityTokens");
        if (priorityTokens != null)
        {
            setPriorityTokens(priorityTokens);
        }
        Date suspendDate = (Date) attributes.get("suspendDate");
        if (suspendDate != null)
        {
            setSuspendDate(suspendDate);
        }
        Integer barringStatus = (Integer) attributes.get("barringStatus");
        if (barringStatus != null)
        {
            setBarringStatus(barringStatus);
        }
        String deposit = (String) attributes.get("deposit");
        if (deposit != null)
        {
            setDeposit(deposit);
        }
        String depositWaiverAmount = (String) attributes.get("depositWaiverAmount");
        if (depositWaiverAmount != null)
        {
            setDepositWaiverAmount(depositWaiverAmount);
        }
        Long subscriptionIdentifierIndex = (Long) attributes.get("subscriptionIdentifierIndex");
        if (subscriptionIdentifierIndex != null)
        {
            setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        }
        String setupFeeWaiverAmount = (String) attributes.get("setupFeeWaiverAmount");
        if (setupFeeWaiverAmount != null)
        {
            setSetupFeeWaiverAmount(setupFeeWaiverAmount);
        }
        Integer billingActionCode = (Integer) attributes.get("billingActionCode");
        if (billingActionCode != null)
        {
            setBillingActionCode(billingActionCode);
        }
        Date LastModify = (Date) attributes.get("LastModify");
        if (LastModify != null)
        {
            setLastModify(LastModify);
        }
        Integer SubscriptionIndex = (Integer) attributes.get("SubscriptionIndex");
        if (SubscriptionIndex != null)
        {
            setSubscriptionIndex(SubscriptionIndex);
        }
        Integer LasthistoryIndex = (Integer) attributes.get("LasthistoryIndex");
        if (LasthistoryIndex != null)
        {
            setLasthistoryIndex(LasthistoryIndex);
        }
        String taxExemptionCode = (String) attributes.get("taxExemptionCode");
        if (taxExemptionCode != null)
        {
            setTaxExemptionCode(taxExemptionCode);
        }
        String taxSitusRule = (String) attributes.get("taxSitusRule");
        if (taxSitusRule != null)
        {
            setTaxSitusRule(taxSitusRule);
        }
        String regulatoryCode = (String) attributes.get("regulatoryCode");
        if (regulatoryCode != null)
        {
            setRegulatoryCode(regulatoryCode);
        }
    }


    /**
     * Returns the alerts count of this services transactions update history.
     *
     * @return the alerts count of this services transactions update history
     */
    @Override
    public int getAlertsCount()
    {
        return model.getAlertsCount();
    }


    /**
     * Returns the barring status of this services transactions update history.
     *
     * @return the barring status of this services transactions update history
     */
    @Override
    public int getBarringStatus()
    {
        return model.getBarringStatus();
    }


    /**
     * Returns the billing action code of this services transactions update history.
     *
     * @return the billing action code of this services transactions update history
     */
    @Override
    public int getBillingActionCode()
    {
        return model.getBillingActionCode();
    }


    /**
     * Returns the company ID of this services transactions update history.
     *
     * @return the company ID of this services transactions update history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the deposit of this services transactions update history.
     *
     * @return the deposit of this services transactions update history
     */
    @Override
    public String getDeposit()
    {
        return model.getDeposit();
    }


    /**
     * Returns the deposit waiver amount of this services transactions update history.
     *
     * @return the deposit waiver amount of this services transactions update history
     */
    @Override
    public String getDepositWaiverAmount()
    {
        return model.getDepositWaiverAmount();
    }


    /**
     * Returns the end date of this services transactions update history.
     *
     * @return the end date of this services transactions update history
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the history index of this services transactions update history.
     *
     * @return the history index of this services transactions update history
     */
    @Override
    public long getHistoryIndex()
    {
        return model.getHistoryIndex();
    }


    /**
     * Returns the input data1 of this services transactions update history.
     *
     * @return the input data1 of this services transactions update history
     */
    @Override
    public String getInputData1()
    {
        return model.getInputData1();
    }


    /**
     * Returns the input data10 of this services transactions update history.
     *
     * @return the input data10 of this services transactions update history
     */
    @Override
    public String getInputData10()
    {
        return model.getInputData10();
    }


    /**
     * Returns the input data11 of this services transactions update history.
     *
     * @return the input data11 of this services transactions update history
     */
    @Override
    public String getInputData11()
    {
        return model.getInputData11();
    }


    /**
     * Returns the input data12 of this services transactions update history.
     *
     * @return the input data12 of this services transactions update history
     */
    @Override
    public String getInputData12()
    {
        return model.getInputData12();
    }


    /**
     * Returns the input data13 of this services transactions update history.
     *
     * @return the input data13 of this services transactions update history
     */
    @Override
    public String getInputData13()
    {
        return model.getInputData13();
    }


    /**
     * Returns the input data14 of this services transactions update history.
     *
     * @return the input data14 of this services transactions update history
     */
    @Override
    public String getInputData14()
    {
        return model.getInputData14();
    }


    /**
     * Returns the input data15 of this services transactions update history.
     *
     * @return the input data15 of this services transactions update history
     */
    @Override
    public String getInputData15()
    {
        return model.getInputData15();
    }


    /**
     * Returns the input data16 of this services transactions update history.
     *
     * @return the input data16 of this services transactions update history
     */
    @Override
    public String getInputData16()
    {
        return model.getInputData16();
    }


    /**
     * Returns the input data17 of this services transactions update history.
     *
     * @return the input data17 of this services transactions update history
     */
    @Override
    public String getInputData17()
    {
        return model.getInputData17();
    }


    /**
     * Returns the input data18 of this services transactions update history.
     *
     * @return the input data18 of this services transactions update history
     */
    @Override
    public String getInputData18()
    {
        return model.getInputData18();
    }


    /**
     * Returns the input data19 of this services transactions update history.
     *
     * @return the input data19 of this services transactions update history
     */
    @Override
    public String getInputData19()
    {
        return model.getInputData19();
    }


    /**
     * Returns the input data2 of this services transactions update history.
     *
     * @return the input data2 of this services transactions update history
     */
    @Override
    public String getInputData2()
    {
        return model.getInputData2();
    }


    /**
     * Returns the input data20 of this services transactions update history.
     *
     * @return the input data20 of this services transactions update history
     */
    @Override
    public String getInputData20()
    {
        return model.getInputData20();
    }


    /**
     * Returns the input data21 of this services transactions update history.
     *
     * @return the input data21 of this services transactions update history
     */
    @Override
    public String getInputData21()
    {
        return model.getInputData21();
    }


    /**
     * Returns the input data22 of this services transactions update history.
     *
     * @return the input data22 of this services transactions update history
     */
    @Override
    public String getInputData22()
    {
        return model.getInputData22();
    }


    /**
     * Returns the input data23 of this services transactions update history.
     *
     * @return the input data23 of this services transactions update history
     */
    @Override
    public String getInputData23()
    {
        return model.getInputData23();
    }


    /**
     * Returns the input data24 of this services transactions update history.
     *
     * @return the input data24 of this services transactions update history
     */
    @Override
    public String getInputData24()
    {
        return model.getInputData24();
    }


    /**
     * Returns the input data25 of this services transactions update history.
     *
     * @return the input data25 of this services transactions update history
     */
    @Override
    public String getInputData25()
    {
        return model.getInputData25();
    }


    /**
     * Returns the input data26 of this services transactions update history.
     *
     * @return the input data26 of this services transactions update history
     */
    @Override
    public String getInputData26()
    {
        return model.getInputData26();
    }


    /**
     * Returns the input data27 of this services transactions update history.
     *
     * @return the input data27 of this services transactions update history
     */
    @Override
    public String getInputData27()
    {
        return model.getInputData27();
    }


    /**
     * Returns the input data28 of this services transactions update history.
     *
     * @return the input data28 of this services transactions update history
     */
    @Override
    public String getInputData28()
    {
        return model.getInputData28();
    }


    /**
     * Returns the input data29 of this services transactions update history.
     *
     * @return the input data29 of this services transactions update history
     */
    @Override
    public String getInputData29()
    {
        return model.getInputData29();
    }


    /**
     * Returns the input data3 of this services transactions update history.
     *
     * @return the input data3 of this services transactions update history
     */
    @Override
    public String getInputData3()
    {
        return model.getInputData3();
    }


    /**
     * Returns the input data30 of this services transactions update history.
     *
     * @return the input data30 of this services transactions update history
     */
    @Override
    public String getInputData30()
    {
        return model.getInputData30();
    }


    /**
     * Returns the input data4 of this services transactions update history.
     *
     * @return the input data4 of this services transactions update history
     */
    @Override
    public String getInputData4()
    {
        return model.getInputData4();
    }


    /**
     * Returns the input data5 of this services transactions update history.
     *
     * @return the input data5 of this services transactions update history
     */
    @Override
    public String getInputData5()
    {
        return model.getInputData5();
    }


    /**
     * Returns the input data6 of this services transactions update history.
     *
     * @return the input data6 of this services transactions update history
     */
    @Override
    public String getInputData6()
    {
        return model.getInputData6();
    }


    /**
     * Returns the input data7 of this services transactions update history.
     *
     * @return the input data7 of this services transactions update history
     */
    @Override
    public String getInputData7()
    {
        return model.getInputData7();
    }


    /**
     * Returns the input data8 of this services transactions update history.
     *
     * @return the input data8 of this services transactions update history
     */
    @Override
    public String getInputData8()
    {
        return model.getInputData8();
    }


    /**
     * Returns the input data9 of this services transactions update history.
     *
     * @return the input data9 of this services transactions update history
     */
    @Override
    public String getInputData9()
    {
        return model.getInputData9();
    }


    /**
     * Returns the lasthistory index of this services transactions update history.
     *
     * @return the lasthistory index of this services transactions update history
     */
    @Override
    public int getLasthistoryIndex()
    {
        return model.getLasthistoryIndex();
    }


    /**
     * Returns the last modify of this services transactions update history.
     *
     * @return the last modify of this services transactions update history
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Returns the plan index of this services transactions update history.
     *
     * @return the plan index of this services transactions update history
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this services transactions update history.
     *
     * @return the primary key of this services transactions update history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority tokens of this services transactions update history.
     *
     * @return the priority tokens of this services transactions update history
     */
    @Override
    public String getPriorityTokens()
    {
        return model.getPriorityTokens();
    }


    /**
     * Returns the provisioning status of this services transactions update history.
     *
     * @return the provisioning status of this services transactions update history
     */
    @Override
    public int getProvisioningStatus()
    {
        return model.getProvisioningStatus();
    }


    /**
     * Returns the rating tokens of this services transactions update history.
     *
     * @return the rating tokens of this services transactions update history
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the regulatory code of this services transactions update history.
     *
     * @return the regulatory code of this services transactions update history
     */
    @Override
    public String getRegulatoryCode()
    {
        return model.getRegulatoryCode();
    }


    /**
     * Returns the service activation date of this services transactions update history.
     *
     * @return the service activation date of this services transactions update history
     */
    @Override
    public Date getServiceActivationDate()
    {
        return model.getServiceActivationDate();
    }


    /**
     * Returns the service cycle count of this services transactions update history.
     *
     * @return the service cycle count of this services transactions update history
     */
    @Override
    public int getServiceCycleCount()
    {
        return model.getServiceCycleCount();
    }


    /**
     * Returns the service index of this services transactions update history.
     *
     * @return the service index of this services transactions update history
     */
    @Override
    public int getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this services transactions update history.
     *
     * @return the service option index of this services transactions update history
     */
    @Override
    public int getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service purchase date of this services transactions update history.
     *
     * @return the service purchase date of this services transactions update history
     */
    @Override
    public Date getServicePurchaseDate()
    {
        return model.getServicePurchaseDate();
    }


    /**
     * Returns the service tokens of this services transactions update history.
     *
     * @return the service tokens of this services transactions update history
     */
    @Override
    public String getServiceTokens()
    {
        return model.getServiceTokens();
    }


    /**
     * Returns the service transaction index of this services transactions update history.
     *
     * @return the service transaction index of this services transactions update history
     */
    @Override
    public Long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the setup fee waiver amount of this services transactions update history.
     *
     * @return the setup fee waiver amount of this services transactions update history
     */
    @Override
    public String getSetupFeeWaiverAmount()
    {
        return model.getSetupFeeWaiverAmount();
    }


    /**
     * Returns the start date of this services transactions update history.
     *
     * @return the start date of this services transactions update history
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the state of this services transactions update history.
     *
     * @return the state of this services transactions update history
     */
    @Override
    public int getState()
    {
        return model.getState();
    }


    /**
     * Returns the subscription identifier index of this services transactions update
     * history.
     *
     * @return the subscription identifier index of this services transactions update
     *         history
     */
    @Override
    public long getSubscriptionIdentifierIndex()
    {
        return model.getSubscriptionIdentifierIndex();
    }


    /**
     * Returns the subscription index of this services transactions update history.
     *
     * @return the subscription index of this services transactions update history
     */
    @Override
    public int getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    /**
     * Returns the suspend date of this services transactions update history.
     *
     * @return the suspend date of this services transactions update history
     */
    @Override
    public Date getSuspendDate()
    {
        return model.getSuspendDate();
    }


    /**
     * Returns the tax exemption code of this services transactions update history.
     *
     * @return the tax exemption code of this services transactions update history
     */
    @Override
    public String getTaxExemptionCode()
    {
        return model.getTaxExemptionCode();
    }


    /**
     * Returns the tax situs rule of this services transactions update history.
     *
     * @return the tax situs rule of this services transactions update history
     */
    @Override
    public String getTaxSitusRule()
    {
        return model.getTaxSitusRule();
    }


    /**
     * Returns the user index of this services transactions update history.
     *
     * @return the user index of this services transactions update history
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the alerts count of this services transactions update history.
     *
     * @param alertsCount the alerts count of this services transactions update history
     */
    @Override
    public void setAlertsCount(int alertsCount)
    {
        model.setAlertsCount(alertsCount);
    }


    /**
     * Sets the barring status of this services transactions update history.
     *
     * @param barringStatus the barring status of this services transactions update
     *            history
     */
    @Override
    public void setBarringStatus(int barringStatus)
    {
        model.setBarringStatus(barringStatus);
    }


    /**
     * Sets the billing action code of this services transactions update history.
     *
     * @param billingActionCode the billing action code of this services transactions
     *            update history
     */
    @Override
    public void setBillingActionCode(int billingActionCode)
    {
        model.setBillingActionCode(billingActionCode);
    }


    /**
     * Sets the company ID of this services transactions update history.
     *
     * @param companyId the company ID of this services transactions update history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the deposit of this services transactions update history.
     *
     * @param deposit the deposit of this services transactions update history
     */
    @Override
    public void setDeposit(String deposit)
    {
        model.setDeposit(deposit);
    }


    /**
     * Sets the deposit waiver amount of this services transactions update history.
     *
     * @param depositWaiverAmount the deposit waiver amount of this services transactions
     *            update history
     */
    @Override
    public void setDepositWaiverAmount(String depositWaiverAmount)
    {
        model.setDepositWaiverAmount(depositWaiverAmount);
    }


    /**
     * Sets the end date of this services transactions update history.
     *
     * @param endDate the end date of this services transactions update history
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the history index of this services transactions update history.
     *
     * @param historyIndex the history index of this services transactions update history
     */
    @Override
    public void setHistoryIndex(long historyIndex)
    {
        model.setHistoryIndex(historyIndex);
    }


    /**
     * Sets the input data1 of this services transactions update history.
     *
     * @param inputData1 the input data1 of this services transactions update history
     */
    @Override
    public void setInputData1(String inputData1)
    {
        model.setInputData1(inputData1);
    }


    /**
     * Sets the input data10 of this services transactions update history.
     *
     * @param inputData10 the input data10 of this services transactions update history
     */
    @Override
    public void setInputData10(String inputData10)
    {
        model.setInputData10(inputData10);
    }


    /**
     * Sets the input data11 of this services transactions update history.
     *
     * @param inputData11 the input data11 of this services transactions update history
     */
    @Override
    public void setInputData11(String inputData11)
    {
        model.setInputData11(inputData11);
    }


    /**
     * Sets the input data12 of this services transactions update history.
     *
     * @param inputData12 the input data12 of this services transactions update history
     */
    @Override
    public void setInputData12(String inputData12)
    {
        model.setInputData12(inputData12);
    }


    /**
     * Sets the input data13 of this services transactions update history.
     *
     * @param inputData13 the input data13 of this services transactions update history
     */
    @Override
    public void setInputData13(String inputData13)
    {
        model.setInputData13(inputData13);
    }


    /**
     * Sets the input data14 of this services transactions update history.
     *
     * @param inputData14 the input data14 of this services transactions update history
     */
    @Override
    public void setInputData14(String inputData14)
    {
        model.setInputData14(inputData14);
    }


    /**
     * Sets the input data15 of this services transactions update history.
     *
     * @param inputData15 the input data15 of this services transactions update history
     */
    @Override
    public void setInputData15(String inputData15)
    {
        model.setInputData15(inputData15);
    }


    /**
     * Sets the input data16 of this services transactions update history.
     *
     * @param inputData16 the input data16 of this services transactions update history
     */
    @Override
    public void setInputData16(String inputData16)
    {
        model.setInputData16(inputData16);
    }


    /**
     * Sets the input data17 of this services transactions update history.
     *
     * @param inputData17 the input data17 of this services transactions update history
     */
    @Override
    public void setInputData17(String inputData17)
    {
        model.setInputData17(inputData17);
    }


    /**
     * Sets the input data18 of this services transactions update history.
     *
     * @param inputData18 the input data18 of this services transactions update history
     */
    @Override
    public void setInputData18(String inputData18)
    {
        model.setInputData18(inputData18);
    }


    /**
     * Sets the input data19 of this services transactions update history.
     *
     * @param inputData19 the input data19 of this services transactions update history
     */
    @Override
    public void setInputData19(String inputData19)
    {
        model.setInputData19(inputData19);
    }


    /**
     * Sets the input data2 of this services transactions update history.
     *
     * @param inputData2 the input data2 of this services transactions update history
     */
    @Override
    public void setInputData2(String inputData2)
    {
        model.setInputData2(inputData2);
    }


    /**
     * Sets the input data20 of this services transactions update history.
     *
     * @param inputData20 the input data20 of this services transactions update history
     */
    @Override
    public void setInputData20(String inputData20)
    {
        model.setInputData20(inputData20);
    }


    /**
     * Sets the input data21 of this services transactions update history.
     *
     * @param inputData21 the input data21 of this services transactions update history
     */
    @Override
    public void setInputData21(String inputData21)
    {
        model.setInputData21(inputData21);
    }


    /**
     * Sets the input data22 of this services transactions update history.
     *
     * @param inputData22 the input data22 of this services transactions update history
     */
    @Override
    public void setInputData22(String inputData22)
    {
        model.setInputData22(inputData22);
    }


    /**
     * Sets the input data23 of this services transactions update history.
     *
     * @param inputData23 the input data23 of this services transactions update history
     */
    @Override
    public void setInputData23(String inputData23)
    {
        model.setInputData23(inputData23);
    }


    /**
     * Sets the input data24 of this services transactions update history.
     *
     * @param inputData24 the input data24 of this services transactions update history
     */
    @Override
    public void setInputData24(String inputData24)
    {
        model.setInputData24(inputData24);
    }


    /**
     * Sets the input data25 of this services transactions update history.
     *
     * @param inputData25 the input data25 of this services transactions update history
     */
    @Override
    public void setInputData25(String inputData25)
    {
        model.setInputData25(inputData25);
    }


    /**
     * Sets the input data26 of this services transactions update history.
     *
     * @param inputData26 the input data26 of this services transactions update history
     */
    @Override
    public void setInputData26(String inputData26)
    {
        model.setInputData26(inputData26);
    }


    /**
     * Sets the input data27 of this services transactions update history.
     *
     * @param inputData27 the input data27 of this services transactions update history
     */
    @Override
    public void setInputData27(String inputData27)
    {
        model.setInputData27(inputData27);
    }


    /**
     * Sets the input data28 of this services transactions update history.
     *
     * @param inputData28 the input data28 of this services transactions update history
     */
    @Override
    public void setInputData28(String inputData28)
    {
        model.setInputData28(inputData28);
    }


    /**
     * Sets the input data29 of this services transactions update history.
     *
     * @param inputData29 the input data29 of this services transactions update history
     */
    @Override
    public void setInputData29(String inputData29)
    {
        model.setInputData29(inputData29);
    }


    /**
     * Sets the input data3 of this services transactions update history.
     *
     * @param inputData3 the input data3 of this services transactions update history
     */
    @Override
    public void setInputData3(String inputData3)
    {
        model.setInputData3(inputData3);
    }


    /**
     * Sets the input data30 of this services transactions update history.
     *
     * @param inputData30 the input data30 of this services transactions update history
     */
    @Override
    public void setInputData30(String inputData30)
    {
        model.setInputData30(inputData30);
    }


    /**
     * Sets the input data4 of this services transactions update history.
     *
     * @param inputData4 the input data4 of this services transactions update history
     */
    @Override
    public void setInputData4(String inputData4)
    {
        model.setInputData4(inputData4);
    }


    /**
     * Sets the input data5 of this services transactions update history.
     *
     * @param inputData5 the input data5 of this services transactions update history
     */
    @Override
    public void setInputData5(String inputData5)
    {
        model.setInputData5(inputData5);
    }


    /**
     * Sets the input data6 of this services transactions update history.
     *
     * @param inputData6 the input data6 of this services transactions update history
     */
    @Override
    public void setInputData6(String inputData6)
    {
        model.setInputData6(inputData6);
    }


    /**
     * Sets the input data7 of this services transactions update history.
     *
     * @param inputData7 the input data7 of this services transactions update history
     */
    @Override
    public void setInputData7(String inputData7)
    {
        model.setInputData7(inputData7);
    }


    /**
     * Sets the input data8 of this services transactions update history.
     *
     * @param inputData8 the input data8 of this services transactions update history
     */
    @Override
    public void setInputData8(String inputData8)
    {
        model.setInputData8(inputData8);
    }


    /**
     * Sets the input data9 of this services transactions update history.
     *
     * @param inputData9 the input data9 of this services transactions update history
     */
    @Override
    public void setInputData9(String inputData9)
    {
        model.setInputData9(inputData9);
    }


    /**
     * Sets the lasthistory index of this services transactions update history.
     *
     * @param LasthistoryIndex the lasthistory index of this services transactions update
     *            history
     */
    @Override
    public void setLasthistoryIndex(int LasthistoryIndex)
    {
        model.setLasthistoryIndex(LasthistoryIndex);
    }


    /**
     * Sets the last modify of this services transactions update history.
     *
     * @param LastModify the last modify of this services transactions update history
     */
    @Override
    public void setLastModify(Date LastModify)
    {
        model.setLastModify(LastModify);
    }


    /**
     * Sets the plan index of this services transactions update history.
     *
     * @param planIndex the plan index of this services transactions update history
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this services transactions update history.
     *
     * @param primaryKey the primary key of this services transactions update history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority tokens of this services transactions update history.
     *
     * @param priorityTokens the priority tokens of this services transactions update
     *            history
     */
    @Override
    public void setPriorityTokens(String priorityTokens)
    {
        model.setPriorityTokens(priorityTokens);
    }


    /**
     * Sets the provisioning status of this services transactions update history.
     *
     * @param provisioningStatus the provisioning status of this services transactions
     *            update history
     */
    @Override
    public void setProvisioningStatus(int provisioningStatus)
    {
        model.setProvisioningStatus(provisioningStatus);
    }


    /**
     * Sets the rating tokens of this services transactions update history.
     *
     * @param ratingTokens the rating tokens of this services transactions update history
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the regulatory code of this services transactions update history.
     *
     * @param regulatoryCode the regulatory code of this services transactions update
     *            history
     */
    @Override
    public void setRegulatoryCode(String regulatoryCode)
    {
        model.setRegulatoryCode(regulatoryCode);
    }


    /**
     * Sets the service activation date of this services transactions update history.
     *
     * @param serviceActivationDate the service activation date of this services
     *            transactions update history
     */
    @Override
    public void setServiceActivationDate(Date serviceActivationDate)
    {
        model.setServiceActivationDate(serviceActivationDate);
    }


    /**
     * Sets the service cycle count of this services transactions update history.
     *
     * @param serviceCycleCount the service cycle count of this services transactions
     *            update history
     */
    @Override
    public void setServiceCycleCount(int serviceCycleCount)
    {
        model.setServiceCycleCount(serviceCycleCount);
    }


    /**
     * Sets the service index of this services transactions update history.
     *
     * @param serviceIndex the service index of this services transactions update history
     */
    @Override
    public void setServiceIndex(int serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this services transactions update history.
     *
     * @param serviceOptionIndex the service option index of this services transactions
     *            update history
     */
    @Override
    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service purchase date of this services transactions update history.
     *
     * @param servicePurchaseDate the service purchase date of this services transactions
     *            update history
     */
    @Override
    public void setServicePurchaseDate(Date servicePurchaseDate)
    {
        model.setServicePurchaseDate(servicePurchaseDate);
    }


    /**
     * Sets the service tokens of this services transactions update history.
     *
     * @param serviceTokens the service tokens of this services transactions update
     *            history
     */
    @Override
    public void setServiceTokens(String serviceTokens)
    {
        model.setServiceTokens(serviceTokens);
    }


    /**
     * Sets the service transaction index of this services transactions update history.
     *
     * @param serviceTransactionIndex the service transaction index of this services
     *            transactions update history
     */
    @Override
    public void setServiceTransactionIndex(Long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the setup fee waiver amount of this services transactions update history.
     *
     * @param setupFeeWaiverAmount the setup fee waiver amount of this services
     *            transactions update history
     */
    @Override
    public void setSetupFeeWaiverAmount(String setupFeeWaiverAmount)
    {
        model.setSetupFeeWaiverAmount(setupFeeWaiverAmount);
    }


    /**
     * Sets the start date of this services transactions update history.
     *
     * @param startDate the start date of this services transactions update history
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the state of this services transactions update history.
     *
     * @param state the state of this services transactions update history
     */
    @Override
    public void setState(int state)
    {
        model.setState(state);
    }


    /**
     * Sets the subscription identifier index of this services transactions update
     * history.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index of this
     *            services transactions update history
     */
    @Override
    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        model.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Sets the subscription index of this services transactions update history.
     *
     * @param SubscriptionIndex the subscription index of this services transactions
     *            update history
     */
    @Override
    public void setSubscriptionIndex(int SubscriptionIndex)
    {
        model.setSubscriptionIndex(SubscriptionIndex);
    }


    /**
     * Sets the suspend date of this services transactions update history.
     *
     * @param suspendDate the suspend date of this services transactions update history
     */
    @Override
    public void setSuspendDate(Date suspendDate)
    {
        model.setSuspendDate(suspendDate);
    }


    /**
     * Sets the tax exemption code of this services transactions update history.
     *
     * @param taxExemptionCode the tax exemption code of this services transactions update
     *            history
     */
    @Override
    public void setTaxExemptionCode(String taxExemptionCode)
    {
        model.setTaxExemptionCode(taxExemptionCode);
    }


    /**
     * Sets the tax situs rule of this services transactions update history.
     *
     * @param taxSitusRule the tax situs rule of this services transactions update history
     */
    @Override
    public void setTaxSitusRule(String taxSitusRule)
    {
        model.setTaxSitusRule(taxSitusRule);
    }


    /**
     * Sets the user index of this services transactions update history.
     *
     * @param userIndex the user index of this services transactions update history
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected ServicesTransactionsUpdateHistoryWrapper wrap(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        return new ServicesTransactionsUpdateHistoryWrapper(servicesTransactionsUpdateHistory);
    }
}