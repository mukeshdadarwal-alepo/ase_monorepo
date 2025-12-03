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
 * This class is a wrapper for {@link SwitchProductConfigEOPDetails}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetails
 * @generated
 */
public class SwitchProductConfigEOPDetailsWrapper extends BaseModelWrapper<SwitchProductConfigEOPDetails>
        implements
            ModelWrapper<SwitchProductConfigEOPDetails>,
            SwitchProductConfigEOPDetails
{

    public SwitchProductConfigEOPDetailsWrapper(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        super(switchProductConfigEOPDetails);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planChangeDetailsIndex", getPlanChangeDetailsIndex());
        attributes.put("planChangeRequestIndex", getPlanChangeRequestIndex());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
        attributes.put("lastModify", getLastModify());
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
        attributes.put("serviceBillState", getServiceBillState());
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
        attributes.put("lastHistoryIndex", getLastHistoryIndex());
        attributes.put("deposit", getDeposit());
        attributes.put("depositWaiverAmount", getDepositWaiverAmount());
        attributes.put("prorateCoefficient", getProrateCoefficient());
        attributes.put("subscriptionIdentifierIndex", getSubscriptionIdentifierIndex());
        attributes.put("setupFeeWaiverAmount", getSetupFeeWaiverAmount());
        attributes.put("item", getItem());
        attributes.put("renewalOptions", getRenewalOptions());
        attributes.put("billingActionCode", getBillingActionCode());
        attributes.put("commandState", getCommandState());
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
        Long planChangeDetailsIndex = (Long) attributes.get("planChangeDetailsIndex");
        if (planChangeDetailsIndex != null)
        {
            setPlanChangeDetailsIndex(planChangeDetailsIndex);
        }
        Long planChangeRequestIndex = (Long) attributes.get("planChangeRequestIndex");
        if (planChangeRequestIndex != null)
        {
            setPlanChangeRequestIndex(planChangeRequestIndex);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        Integer subscriptionIndex = (Integer) attributes.get("subscriptionIndex");
        if (subscriptionIndex != null)
        {
            setSubscriptionIndex(subscriptionIndex);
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
        Date lastModify = (Date) attributes.get("lastModify");
        if (lastModify != null)
        {
            setLastModify(lastModify);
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
        Integer serviceBillState = (Integer) attributes.get("serviceBillState");
        if (serviceBillState != null)
        {
            setServiceBillState(serviceBillState);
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
        Long lastHistoryIndex = (Long) attributes.get("lastHistoryIndex");
        if (lastHistoryIndex != null)
        {
            setLastHistoryIndex(lastHistoryIndex);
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
        Double prorateCoefficient = (Double) attributes.get("prorateCoefficient");
        if (prorateCoefficient != null)
        {
            setProrateCoefficient(prorateCoefficient);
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
        String item = (String) attributes.get("item");
        if (item != null)
        {
            setItem(item);
        }
        Integer renewalOptions = (Integer) attributes.get("renewalOptions");
        if (renewalOptions != null)
        {
            setRenewalOptions(renewalOptions);
        }
        Integer billingActionCode = (Integer) attributes.get("billingActionCode");
        if (billingActionCode != null)
        {
            setBillingActionCode(billingActionCode);
        }
        Integer commandState = (Integer) attributes.get("commandState");
        if (commandState != null)
        {
            setCommandState(commandState);
        }
    }


    @Override
    public SwitchProductConfigEOPDetails deepClone()
    {
        return model.deepClone();
    }


    @Override
    public com.alepo.se.crm.pc.model.Services fetchService()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchService();
    }


    @Override
    public com.alepo.se.crm.pc.model.ServiceOptions fetchServiceOption()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchServiceOption();
    }


    /**
     * Returns the alerts count of this switch product config eop details.
     *
     * @return the alerts count of this switch product config eop details
     */
    @Override
    public int getAlertsCount()
    {
        return model.getAlertsCount();
    }


    /**
     * Returns the barring status of this switch product config eop details.
     *
     * @return the barring status of this switch product config eop details
     */
    @Override
    public int getBarringStatus()
    {
        return model.getBarringStatus();
    }


    /**
     * Returns the billing action code of this switch product config eop details.
     *
     * @return the billing action code of this switch product config eop details
     */
    @Override
    public int getBillingActionCode()
    {
        return model.getBillingActionCode();
    }


    /**
     * Returns the command state of this switch product config eop details.
     *
     * @return the command state of this switch product config eop details
     */
    @Override
    public int getCommandState()
    {
        return model.getCommandState();
    }


    /**
     * Returns the company ID of this switch product config eop details.
     *
     * @return the company ID of this switch product config eop details
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the deposit of this switch product config eop details.
     *
     * @return the deposit of this switch product config eop details
     */
    @Override
    public String getDeposit()
    {
        return model.getDeposit();
    }


    /**
     * Returns the deposit waiver amount of this switch product config eop details.
     *
     * @return the deposit waiver amount of this switch product config eop details
     */
    @Override
    public String getDepositWaiverAmount()
    {
        return model.getDepositWaiverAmount();
    }


    /**
     * Returns the end date of this switch product config eop details.
     *
     * @return the end date of this switch product config eop details
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the input data1 of this switch product config eop details.
     *
     * @return the input data1 of this switch product config eop details
     */
    @Override
    public String getInputData1()
    {
        return model.getInputData1();
    }


    /**
     * Returns the input data10 of this switch product config eop details.
     *
     * @return the input data10 of this switch product config eop details
     */
    @Override
    public String getInputData10()
    {
        return model.getInputData10();
    }


    /**
     * Returns the input data11 of this switch product config eop details.
     *
     * @return the input data11 of this switch product config eop details
     */
    @Override
    public String getInputData11()
    {
        return model.getInputData11();
    }


    /**
     * Returns the input data12 of this switch product config eop details.
     *
     * @return the input data12 of this switch product config eop details
     */
    @Override
    public String getInputData12()
    {
        return model.getInputData12();
    }


    /**
     * Returns the input data13 of this switch product config eop details.
     *
     * @return the input data13 of this switch product config eop details
     */
    @Override
    public String getInputData13()
    {
        return model.getInputData13();
    }


    /**
     * Returns the input data14 of this switch product config eop details.
     *
     * @return the input data14 of this switch product config eop details
     */
    @Override
    public String getInputData14()
    {
        return model.getInputData14();
    }


    /**
     * Returns the input data15 of this switch product config eop details.
     *
     * @return the input data15 of this switch product config eop details
     */
    @Override
    public String getInputData15()
    {
        return model.getInputData15();
    }


    /**
     * Returns the input data16 of this switch product config eop details.
     *
     * @return the input data16 of this switch product config eop details
     */
    @Override
    public String getInputData16()
    {
        return model.getInputData16();
    }


    /**
     * Returns the input data17 of this switch product config eop details.
     *
     * @return the input data17 of this switch product config eop details
     */
    @Override
    public String getInputData17()
    {
        return model.getInputData17();
    }


    /**
     * Returns the input data18 of this switch product config eop details.
     *
     * @return the input data18 of this switch product config eop details
     */
    @Override
    public String getInputData18()
    {
        return model.getInputData18();
    }


    /**
     * Returns the input data19 of this switch product config eop details.
     *
     * @return the input data19 of this switch product config eop details
     */
    @Override
    public String getInputData19()
    {
        return model.getInputData19();
    }


    /**
     * Returns the input data2 of this switch product config eop details.
     *
     * @return the input data2 of this switch product config eop details
     */
    @Override
    public String getInputData2()
    {
        return model.getInputData2();
    }


    /**
     * Returns the input data20 of this switch product config eop details.
     *
     * @return the input data20 of this switch product config eop details
     */
    @Override
    public String getInputData20()
    {
        return model.getInputData20();
    }


    /**
     * Returns the input data21 of this switch product config eop details.
     *
     * @return the input data21 of this switch product config eop details
     */
    @Override
    public String getInputData21()
    {
        return model.getInputData21();
    }


    /**
     * Returns the input data22 of this switch product config eop details.
     *
     * @return the input data22 of this switch product config eop details
     */
    @Override
    public String getInputData22()
    {
        return model.getInputData22();
    }


    /**
     * Returns the input data23 of this switch product config eop details.
     *
     * @return the input data23 of this switch product config eop details
     */
    @Override
    public String getInputData23()
    {
        return model.getInputData23();
    }


    /**
     * Returns the input data24 of this switch product config eop details.
     *
     * @return the input data24 of this switch product config eop details
     */
    @Override
    public String getInputData24()
    {
        return model.getInputData24();
    }


    /**
     * Returns the input data25 of this switch product config eop details.
     *
     * @return the input data25 of this switch product config eop details
     */
    @Override
    public String getInputData25()
    {
        return model.getInputData25();
    }


    /**
     * Returns the input data26 of this switch product config eop details.
     *
     * @return the input data26 of this switch product config eop details
     */
    @Override
    public String getInputData26()
    {
        return model.getInputData26();
    }


    /**
     * Returns the input data27 of this switch product config eop details.
     *
     * @return the input data27 of this switch product config eop details
     */
    @Override
    public String getInputData27()
    {
        return model.getInputData27();
    }


    /**
     * Returns the input data28 of this switch product config eop details.
     *
     * @return the input data28 of this switch product config eop details
     */
    @Override
    public String getInputData28()
    {
        return model.getInputData28();
    }


    /**
     * Returns the input data29 of this switch product config eop details.
     *
     * @return the input data29 of this switch product config eop details
     */
    @Override
    public String getInputData29()
    {
        return model.getInputData29();
    }


    /**
     * Returns the input data3 of this switch product config eop details.
     *
     * @return the input data3 of this switch product config eop details
     */
    @Override
    public String getInputData3()
    {
        return model.getInputData3();
    }


    /**
     * Returns the input data30 of this switch product config eop details.
     *
     * @return the input data30 of this switch product config eop details
     */
    @Override
    public String getInputData30()
    {
        return model.getInputData30();
    }


    /**
     * Returns the input data4 of this switch product config eop details.
     *
     * @return the input data4 of this switch product config eop details
     */
    @Override
    public String getInputData4()
    {
        return model.getInputData4();
    }


    /**
     * Returns the input data5 of this switch product config eop details.
     *
     * @return the input data5 of this switch product config eop details
     */
    @Override
    public String getInputData5()
    {
        return model.getInputData5();
    }


    /**
     * Returns the input data6 of this switch product config eop details.
     *
     * @return the input data6 of this switch product config eop details
     */
    @Override
    public String getInputData6()
    {
        return model.getInputData6();
    }


    /**
     * Returns the input data7 of this switch product config eop details.
     *
     * @return the input data7 of this switch product config eop details
     */
    @Override
    public String getInputData7()
    {
        return model.getInputData7();
    }


    /**
     * Returns the input data8 of this switch product config eop details.
     *
     * @return the input data8 of this switch product config eop details
     */
    @Override
    public String getInputData8()
    {
        return model.getInputData8();
    }


    /**
     * Returns the input data9 of this switch product config eop details.
     *
     * @return the input data9 of this switch product config eop details
     */
    @Override
    public String getInputData9()
    {
        return model.getInputData9();
    }


    /**
     * Returns the item of this switch product config eop details.
     *
     * @return the item of this switch product config eop details
     */
    @Override
    public String getItem()
    {
        return model.getItem();
    }


    /**
     * Returns the last history index of this switch product config eop details.
     *
     * @return the last history index of this switch product config eop details
     */
    @Override
    public long getLastHistoryIndex()
    {
        return model.getLastHistoryIndex();
    }


    /**
     * Returns the last modify of this switch product config eop details.
     *
     * @return the last modify of this switch product config eop details
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Returns the plan change details index of this switch product config eop details.
     *
     * @return the plan change details index of this switch product config eop details
     */
    @Override
    public long getPlanChangeDetailsIndex()
    {
        return model.getPlanChangeDetailsIndex();
    }


    /**
     * Returns the plan change request index of this switch product config eop details.
     *
     * @return the plan change request index of this switch product config eop details
     */
    @Override
    public long getPlanChangeRequestIndex()
    {
        return model.getPlanChangeRequestIndex();
    }


    /**
     * Returns the plan index of this switch product config eop details.
     *
     * @return the plan index of this switch product config eop details
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this switch product config eop details.
     *
     * @return the primary key of this switch product config eop details
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority tokens of this switch product config eop details.
     *
     * @return the priority tokens of this switch product config eop details
     */
    @Override
    public String getPriorityTokens()
    {
        return model.getPriorityTokens();
    }


    /**
     * Returns the prorate coefficient of this switch product config eop details.
     *
     * @return the prorate coefficient of this switch product config eop details
     */
    @Override
    public Double getProrateCoefficient()
    {
        return model.getProrateCoefficient();
    }


    /**
     * Returns the provisioning status of this switch product config eop details.
     *
     * @return the provisioning status of this switch product config eop details
     */
    @Override
    public int getProvisioningStatus()
    {
        return model.getProvisioningStatus();
    }


    /**
     * Returns the rating tokens of this switch product config eop details.
     *
     * @return the rating tokens of this switch product config eop details
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the renewal options of this switch product config eop details.
     *
     * @return the renewal options of this switch product config eop details
     */
    @Override
    public int getRenewalOptions()
    {
        return model.getRenewalOptions();
    }


    /**
     * Returns the service bill state of this switch product config eop details.
     *
     * @return the service bill state of this switch product config eop details
     */
    @Override
    public int getServiceBillState()
    {
        return model.getServiceBillState();
    }


    /**
     * Returns the service cycle count of this switch product config eop details.
     *
     * @return the service cycle count of this switch product config eop details
     */
    @Override
    public int getServiceCycleCount()
    {
        return model.getServiceCycleCount();
    }


    /**
     * Returns the service index of this switch product config eop details.
     *
     * @return the service index of this switch product config eop details
     */
    @Override
    public int getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this switch product config eop details.
     *
     * @return the service option index of this switch product config eop details
     */
    @Override
    public int getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the service tokens of this switch product config eop details.
     *
     * @return the service tokens of this switch product config eop details
     */
    @Override
    public String getServiceTokens()
    {
        return model.getServiceTokens();
    }


    /**
     * Returns the service transaction index of this switch product config eop details.
     *
     * @return the service transaction index of this switch product config eop details
     */
    @Override
    public long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the setup fee waiver amount of this switch product config eop details.
     *
     * @return the setup fee waiver amount of this switch product config eop details
     */
    @Override
    public String getSetupFeeWaiverAmount()
    {
        return model.getSetupFeeWaiverAmount();
    }


    /**
     * Returns the start date of this switch product config eop details.
     *
     * @return the start date of this switch product config eop details
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the state of this switch product config eop details.
     *
     * @return the state of this switch product config eop details
     */
    @Override
    public int getState()
    {
        return model.getState();
    }


    /**
     * Returns the subscription identifier index of this switch product config eop
     * details.
     *
     * @return the subscription identifier index of this switch product config eop details
     */
    @Override
    public long getSubscriptionIdentifierIndex()
    {
        return model.getSubscriptionIdentifierIndex();
    }


    /**
     * Returns the subscription index of this switch product config eop details.
     *
     * @return the subscription index of this switch product config eop details
     */
    @Override
    public int getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    /**
     * Returns the suspend date of this switch product config eop details.
     *
     * @return the suspend date of this switch product config eop details
     */
    @Override
    public Date getSuspendDate()
    {
        return model.getSuspendDate();
    }


    /**
     * Returns the user index of this switch product config eop details.
     *
     * @return the user index of this switch product config eop details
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
     * Sets the alerts count of this switch product config eop details.
     *
     * @param alertsCount the alerts count of this switch product config eop details
     */
    @Override
    public void setAlertsCount(int alertsCount)
    {
        model.setAlertsCount(alertsCount);
    }


    /**
     * Sets the barring status of this switch product config eop details.
     *
     * @param barringStatus the barring status of this switch product config eop details
     */
    @Override
    public void setBarringStatus(int barringStatus)
    {
        model.setBarringStatus(barringStatus);
    }


    /**
     * Sets the billing action code of this switch product config eop details.
     *
     * @param billingActionCode the billing action code of this switch product config eop
     *            details
     */
    @Override
    public void setBillingActionCode(int billingActionCode)
    {
        model.setBillingActionCode(billingActionCode);
    }


    /**
     * Sets the command state of this switch product config eop details.
     *
     * @param commandState the command state of this switch product config eop details
     */
    @Override
    public void setCommandState(int commandState)
    {
        model.setCommandState(commandState);
    }


    /**
     * Sets the company ID of this switch product config eop details.
     *
     * @param companyId the company ID of this switch product config eop details
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the deposit of this switch product config eop details.
     *
     * @param deposit the deposit of this switch product config eop details
     */
    @Override
    public void setDeposit(String deposit)
    {
        model.setDeposit(deposit);
    }


    /**
     * Sets the deposit waiver amount of this switch product config eop details.
     *
     * @param depositWaiverAmount the deposit waiver amount of this switch product config
     *            eop details
     */
    @Override
    public void setDepositWaiverAmount(String depositWaiverAmount)
    {
        model.setDepositWaiverAmount(depositWaiverAmount);
    }


    /**
     * Sets the end date of this switch product config eop details.
     *
     * @param endDate the end date of this switch product config eop details
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the input data1 of this switch product config eop details.
     *
     * @param inputData1 the input data1 of this switch product config eop details
     */
    @Override
    public void setInputData1(String inputData1)
    {
        model.setInputData1(inputData1);
    }


    /**
     * Sets the input data10 of this switch product config eop details.
     *
     * @param inputData10 the input data10 of this switch product config eop details
     */
    @Override
    public void setInputData10(String inputData10)
    {
        model.setInputData10(inputData10);
    }


    /**
     * Sets the input data11 of this switch product config eop details.
     *
     * @param inputData11 the input data11 of this switch product config eop details
     */
    @Override
    public void setInputData11(String inputData11)
    {
        model.setInputData11(inputData11);
    }


    /**
     * Sets the input data12 of this switch product config eop details.
     *
     * @param inputData12 the input data12 of this switch product config eop details
     */
    @Override
    public void setInputData12(String inputData12)
    {
        model.setInputData12(inputData12);
    }


    /**
     * Sets the input data13 of this switch product config eop details.
     *
     * @param inputData13 the input data13 of this switch product config eop details
     */
    @Override
    public void setInputData13(String inputData13)
    {
        model.setInputData13(inputData13);
    }


    /**
     * Sets the input data14 of this switch product config eop details.
     *
     * @param inputData14 the input data14 of this switch product config eop details
     */
    @Override
    public void setInputData14(String inputData14)
    {
        model.setInputData14(inputData14);
    }


    /**
     * Sets the input data15 of this switch product config eop details.
     *
     * @param inputData15 the input data15 of this switch product config eop details
     */
    @Override
    public void setInputData15(String inputData15)
    {
        model.setInputData15(inputData15);
    }


    /**
     * Sets the input data16 of this switch product config eop details.
     *
     * @param inputData16 the input data16 of this switch product config eop details
     */
    @Override
    public void setInputData16(String inputData16)
    {
        model.setInputData16(inputData16);
    }


    /**
     * Sets the input data17 of this switch product config eop details.
     *
     * @param inputData17 the input data17 of this switch product config eop details
     */
    @Override
    public void setInputData17(String inputData17)
    {
        model.setInputData17(inputData17);
    }


    /**
     * Sets the input data18 of this switch product config eop details.
     *
     * @param inputData18 the input data18 of this switch product config eop details
     */
    @Override
    public void setInputData18(String inputData18)
    {
        model.setInputData18(inputData18);
    }


    /**
     * Sets the input data19 of this switch product config eop details.
     *
     * @param inputData19 the input data19 of this switch product config eop details
     */
    @Override
    public void setInputData19(String inputData19)
    {
        model.setInputData19(inputData19);
    }


    /**
     * Sets the input data2 of this switch product config eop details.
     *
     * @param inputData2 the input data2 of this switch product config eop details
     */
    @Override
    public void setInputData2(String inputData2)
    {
        model.setInputData2(inputData2);
    }


    /**
     * Sets the input data20 of this switch product config eop details.
     *
     * @param inputData20 the input data20 of this switch product config eop details
     */
    @Override
    public void setInputData20(String inputData20)
    {
        model.setInputData20(inputData20);
    }


    /**
     * Sets the input data21 of this switch product config eop details.
     *
     * @param inputData21 the input data21 of this switch product config eop details
     */
    @Override
    public void setInputData21(String inputData21)
    {
        model.setInputData21(inputData21);
    }


    /**
     * Sets the input data22 of this switch product config eop details.
     *
     * @param inputData22 the input data22 of this switch product config eop details
     */
    @Override
    public void setInputData22(String inputData22)
    {
        model.setInputData22(inputData22);
    }


    /**
     * Sets the input data23 of this switch product config eop details.
     *
     * @param inputData23 the input data23 of this switch product config eop details
     */
    @Override
    public void setInputData23(String inputData23)
    {
        model.setInputData23(inputData23);
    }


    /**
     * Sets the input data24 of this switch product config eop details.
     *
     * @param inputData24 the input data24 of this switch product config eop details
     */
    @Override
    public void setInputData24(String inputData24)
    {
        model.setInputData24(inputData24);
    }


    /**
     * Sets the input data25 of this switch product config eop details.
     *
     * @param inputData25 the input data25 of this switch product config eop details
     */
    @Override
    public void setInputData25(String inputData25)
    {
        model.setInputData25(inputData25);
    }


    /**
     * Sets the input data26 of this switch product config eop details.
     *
     * @param inputData26 the input data26 of this switch product config eop details
     */
    @Override
    public void setInputData26(String inputData26)
    {
        model.setInputData26(inputData26);
    }


    /**
     * Sets the input data27 of this switch product config eop details.
     *
     * @param inputData27 the input data27 of this switch product config eop details
     */
    @Override
    public void setInputData27(String inputData27)
    {
        model.setInputData27(inputData27);
    }


    /**
     * Sets the input data28 of this switch product config eop details.
     *
     * @param inputData28 the input data28 of this switch product config eop details
     */
    @Override
    public void setInputData28(String inputData28)
    {
        model.setInputData28(inputData28);
    }


    /**
     * Sets the input data29 of this switch product config eop details.
     *
     * @param inputData29 the input data29 of this switch product config eop details
     */
    @Override
    public void setInputData29(String inputData29)
    {
        model.setInputData29(inputData29);
    }


    /**
     * Sets the input data3 of this switch product config eop details.
     *
     * @param inputData3 the input data3 of this switch product config eop details
     */
    @Override
    public void setInputData3(String inputData3)
    {
        model.setInputData3(inputData3);
    }


    /**
     * Sets the input data30 of this switch product config eop details.
     *
     * @param inputData30 the input data30 of this switch product config eop details
     */
    @Override
    public void setInputData30(String inputData30)
    {
        model.setInputData30(inputData30);
    }


    /**
     * Sets the input data4 of this switch product config eop details.
     *
     * @param inputData4 the input data4 of this switch product config eop details
     */
    @Override
    public void setInputData4(String inputData4)
    {
        model.setInputData4(inputData4);
    }


    /**
     * Sets the input data5 of this switch product config eop details.
     *
     * @param inputData5 the input data5 of this switch product config eop details
     */
    @Override
    public void setInputData5(String inputData5)
    {
        model.setInputData5(inputData5);
    }


    /**
     * Sets the input data6 of this switch product config eop details.
     *
     * @param inputData6 the input data6 of this switch product config eop details
     */
    @Override
    public void setInputData6(String inputData6)
    {
        model.setInputData6(inputData6);
    }


    /**
     * Sets the input data7 of this switch product config eop details.
     *
     * @param inputData7 the input data7 of this switch product config eop details
     */
    @Override
    public void setInputData7(String inputData7)
    {
        model.setInputData7(inputData7);
    }


    /**
     * Sets the input data8 of this switch product config eop details.
     *
     * @param inputData8 the input data8 of this switch product config eop details
     */
    @Override
    public void setInputData8(String inputData8)
    {
        model.setInputData8(inputData8);
    }


    /**
     * Sets the input data9 of this switch product config eop details.
     *
     * @param inputData9 the input data9 of this switch product config eop details
     */
    @Override
    public void setInputData9(String inputData9)
    {
        model.setInputData9(inputData9);
    }


    /**
     * Sets the item of this switch product config eop details.
     *
     * @param item the item of this switch product config eop details
     */
    @Override
    public void setItem(String item)
    {
        model.setItem(item);
    }


    /**
     * Sets the last history index of this switch product config eop details.
     *
     * @param lastHistoryIndex the last history index of this switch product config eop
     *            details
     */
    @Override
    public void setLastHistoryIndex(long lastHistoryIndex)
    {
        model.setLastHistoryIndex(lastHistoryIndex);
    }


    /**
     * Sets the last modify of this switch product config eop details.
     *
     * @param lastModify the last modify of this switch product config eop details
     */
    @Override
    public void setLastModify(Date lastModify)
    {
        model.setLastModify(lastModify);
    }


    /**
     * Sets the plan change details index of this switch product config eop details.
     *
     * @param planChangeDetailsIndex the plan change details index of this switch product
     *            config eop details
     */
    @Override
    public void setPlanChangeDetailsIndex(long planChangeDetailsIndex)
    {
        model.setPlanChangeDetailsIndex(planChangeDetailsIndex);
    }


    /**
     * Sets the plan change request index of this switch product config eop details.
     *
     * @param planChangeRequestIndex the plan change request index of this switch product
     *            config eop details
     */
    @Override
    public void setPlanChangeRequestIndex(long planChangeRequestIndex)
    {
        model.setPlanChangeRequestIndex(planChangeRequestIndex);
    }


    /**
     * Sets the plan index of this switch product config eop details.
     *
     * @param planIndex the plan index of this switch product config eop details
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this switch product config eop details.
     *
     * @param primaryKey the primary key of this switch product config eop details
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority tokens of this switch product config eop details.
     *
     * @param priorityTokens the priority tokens of this switch product config eop details
     */
    @Override
    public void setPriorityTokens(String priorityTokens)
    {
        model.setPriorityTokens(priorityTokens);
    }


    /**
     * Sets the prorate coefficient of this switch product config eop details.
     *
     * @param prorateCoefficient the prorate coefficient of this switch product config eop
     *            details
     */
    @Override
    public void setProrateCoefficient(Double prorateCoefficient)
    {
        model.setProrateCoefficient(prorateCoefficient);
    }


    /**
     * Sets the provisioning status of this switch product config eop details.
     *
     * @param provisioningStatus the provisioning status of this switch product config eop
     *            details
     */
    @Override
    public void setProvisioningStatus(int provisioningStatus)
    {
        model.setProvisioningStatus(provisioningStatus);
    }


    /**
     * Sets the rating tokens of this switch product config eop details.
     *
     * @param ratingTokens the rating tokens of this switch product config eop details
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the renewal options of this switch product config eop details.
     *
     * @param renewalOptions the renewal options of this switch product config eop details
     */
    @Override
    public void setRenewalOptions(int renewalOptions)
    {
        model.setRenewalOptions(renewalOptions);
    }


    /**
     * Sets the service bill state of this switch product config eop details.
     *
     * @param serviceBillState the service bill state of this switch product config eop
     *            details
     */
    @Override
    public void setServiceBillState(int serviceBillState)
    {
        model.setServiceBillState(serviceBillState);
    }


    /**
     * Sets the service cycle count of this switch product config eop details.
     *
     * @param serviceCycleCount the service cycle count of this switch product config eop
     *            details
     */
    @Override
    public void setServiceCycleCount(int serviceCycleCount)
    {
        model.setServiceCycleCount(serviceCycleCount);
    }


    /**
     * Sets the service index of this switch product config eop details.
     *
     * @param serviceIndex the service index of this switch product config eop details
     */
    @Override
    public void setServiceIndex(int serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this switch product config eop details.
     *
     * @param serviceOptionIndex the service option index of this switch product config
     *            eop details
     */
    @Override
    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the service tokens of this switch product config eop details.
     *
     * @param serviceTokens the service tokens of this switch product config eop details
     */
    @Override
    public void setServiceTokens(String serviceTokens)
    {
        model.setServiceTokens(serviceTokens);
    }


    /**
     * Sets the service transaction index of this switch product config eop details.
     *
     * @param serviceTransactionIndex the service transaction index of this switch product
     *            config eop details
     */
    @Override
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the setup fee waiver amount of this switch product config eop details.
     *
     * @param setupFeeWaiverAmount the setup fee waiver amount of this switch product
     *            config eop details
     */
    @Override
    public void setSetupFeeWaiverAmount(String setupFeeWaiverAmount)
    {
        model.setSetupFeeWaiverAmount(setupFeeWaiverAmount);
    }


    /**
     * Sets the start date of this switch product config eop details.
     *
     * @param startDate the start date of this switch product config eop details
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the state of this switch product config eop details.
     *
     * @param state the state of this switch product config eop details
     */
    @Override
    public void setState(int state)
    {
        model.setState(state);
    }


    /**
     * Sets the subscription identifier index of this switch product config eop details.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index of this switch
     *            product config eop details
     */
    @Override
    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        model.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Sets the subscription index of this switch product config eop details.
     *
     * @param subscriptionIndex the subscription index of this switch product config eop
     *            details
     */
    @Override
    public void setSubscriptionIndex(int subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    /**
     * Sets the suspend date of this switch product config eop details.
     *
     * @param suspendDate the suspend date of this switch product config eop details
     */
    @Override
    public void setSuspendDate(Date suspendDate)
    {
        model.setSuspendDate(suspendDate);
    }


    /**
     * Sets the user index of this switch product config eop details.
     *
     * @param userIndex the user index of this switch product config eop details
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    public void updateTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        model.updateTokens(serviceOption);
    }


    @Override
    protected SwitchProductConfigEOPDetailsWrapper wrap(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return new SwitchProductConfigEOPDetailsWrapper(switchProductConfigEOPDetails);
    }
}