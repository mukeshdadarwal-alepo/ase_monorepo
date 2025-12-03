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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link DispatchOrder}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrder
 * @generated
 */
public class DispatchOrderWrapper extends BaseModelWrapper<DispatchOrder> implements DispatchOrder, ModelWrapper<DispatchOrder>
{

    public DispatchOrderWrapper(DispatchOrder dispatchOrder)
    {
        super(dispatchOrder);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("dispatchOrderIndex", getDispatchOrderIndex());
        attributes.put("DispatchDate", getDispatchDate());
        attributes.put("salesOrderIndex", getSalesOrderIndex());
        attributes.put("customerName", getCustomerName());
        attributes.put("customerMobile", getCustomerMobile());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("SystemUserIndex", getSystemUserIndex());
        attributes.put("taxTotal", getTaxTotal());
        attributes.put("discountTotal", getDiscountTotal());
        attributes.put("costTotal", getCostTotal());
        attributes.put("totalPayable", getTotalPayable());
        attributes.put("paymentMethod", getPaymentMethod());
        attributes.put("downloadFilePath", getDownloadFilePath());
        attributes.put("remark", getRemark());
        attributes.put("glCode", getGlCode());
        attributes.put("debitedFrom", getDebitedFrom());
        attributes.put("creditedTo", getCreditedTo());
        attributes.put("rewardPoints", getRewardPoints());
        attributes.put("paymentMethodsDetails", getPaymentMethodsDetails());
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
        Long dispatchOrderIndex = (Long) attributes.get("dispatchOrderIndex");
        if (dispatchOrderIndex != null)
        {
            setDispatchOrderIndex(dispatchOrderIndex);
        }
        Date DispatchDate = (Date) attributes.get("DispatchDate");
        if (DispatchDate != null)
        {
            setDispatchDate(DispatchDate);
        }
        Long salesOrderIndex = (Long) attributes.get("salesOrderIndex");
        if (salesOrderIndex != null)
        {
            setSalesOrderIndex(salesOrderIndex);
        }
        String customerName = (String) attributes.get("customerName");
        if (customerName != null)
        {
            setCustomerName(customerName);
        }
        String customerMobile = (String) attributes.get("customerMobile");
        if (customerMobile != null)
        {
            setCustomerMobile(customerMobile);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long SystemUserIndex = (Long) attributes.get("SystemUserIndex");
        if (SystemUserIndex != null)
        {
            setSystemUserIndex(SystemUserIndex);
        }
        Double taxTotal = (Double) attributes.get("taxTotal");
        if (taxTotal != null)
        {
            setTaxTotal(taxTotal);
        }
        Double discountTotal = (Double) attributes.get("discountTotal");
        if (discountTotal != null)
        {
            setDiscountTotal(discountTotal);
        }
        Double costTotal = (Double) attributes.get("costTotal");
        if (costTotal != null)
        {
            setCostTotal(costTotal);
        }
        Double totalPayable = (Double) attributes.get("totalPayable");
        if (totalPayable != null)
        {
            setTotalPayable(totalPayable);
        }
        Integer paymentMethod = (Integer) attributes.get("paymentMethod");
        if (paymentMethod != null)
        {
            setPaymentMethod(paymentMethod);
        }
        String downloadFilePath = (String) attributes.get("downloadFilePath");
        if (downloadFilePath != null)
        {
            setDownloadFilePath(downloadFilePath);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Integer glCode = (Integer) attributes.get("glCode");
        if (glCode != null)
        {
            setGlCode(glCode);
        }
        Long debitedFrom = (Long) attributes.get("debitedFrom");
        if (debitedFrom != null)
        {
            setDebitedFrom(debitedFrom);
        }
        Long creditedTo = (Long) attributes.get("creditedTo");
        if (creditedTo != null)
        {
            setCreditedTo(creditedTo);
        }
        String rewardPoints = (String) attributes.get("rewardPoints");
        if (rewardPoints != null)
        {
            setRewardPoints(rewardPoints);
        }
        String paymentMethodsDetails = (String) attributes.get("paymentMethodsDetails");
        if (paymentMethodsDetails != null)
        {
            setPaymentMethodsDetails(paymentMethodsDetails);
        }
    }


    /**
     * Returns the affiliate index of this dispatch order.
     *
     * @return the affiliate index of this dispatch order
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this dispatch order.
     *
     * @return the company ID of this dispatch order
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost total of this dispatch order.
     *
     * @return the cost total of this dispatch order
     */
    @Override
    public double getCostTotal()
    {
        return model.getCostTotal();
    }


    /**
     * Returns the credited to of this dispatch order.
     *
     * @return the credited to of this dispatch order
     */
    @Override
    public long getCreditedTo()
    {
        return model.getCreditedTo();
    }


    /**
     * Returns the customer mobile of this dispatch order.
     *
     * @return the customer mobile of this dispatch order
     */
    @Override
    public String getCustomerMobile()
    {
        return model.getCustomerMobile();
    }


    /**
     * Returns the customer name of this dispatch order.
     *
     * @return the customer name of this dispatch order
     */
    @Override
    public String getCustomerName()
    {
        return model.getCustomerName();
    }


    /**
     * Returns the debited from of this dispatch order.
     *
     * @return the debited from of this dispatch order
     */
    @Override
    public long getDebitedFrom()
    {
        return model.getDebitedFrom();
    }


    /**
     * Returns the discount total of this dispatch order.
     *
     * @return the discount total of this dispatch order
     */
    @Override
    public double getDiscountTotal()
    {
        return model.getDiscountTotal();
    }


    /**
     * Returns the dispatch date of this dispatch order.
     *
     * @return the dispatch date of this dispatch order
     */
    @Override
    public Date getDispatchDate()
    {
        return model.getDispatchDate();
    }


    /**
     * Fetches a list of DispatchOrderDetail objects associated with the current dispatch
     * order. Each DispatchOrderDetail contains information about a specific part of the
     * dispatch, such as item details, quantities, and shipment information.
     *
     * @return A list of DispatchOrderDetail objects representing the details of the
     *         dispatch order. @AIGeneratedComment.
     */
    @Override
    public java.util.List<DispatchOrderDetail> getDispatchOrderDetail()
    {
        return model.getDispatchOrderDetail();
    }


    /**
     * Returns the dispatch order index of this dispatch order.
     *
     * @return the dispatch order index of this dispatch order
     */
    @Override
    public long getDispatchOrderIndex()
    {
        return model.getDispatchOrderIndex();
    }


    /**
     * Returns the download file path of this dispatch order.
     *
     * @return the download file path of this dispatch order
     */
    @Override
    public String getDownloadFilePath()
    {
        return model.getDownloadFilePath();
    }


    /**
     * Returns the gl code of this dispatch order.
     *
     * @return the gl code of this dispatch order
     */
    @Override
    public int getGlCode()
    {
        return model.getGlCode();
    }


    /**
     * Retrieves the name of the user or system process that has processed the order. This
     * method is useful for audit trails and tracking order processing.
     *
     * @return The name of the user or system process that processed the
     *         order. @AIGeneratedComment.
     */
    @Override
    public String getOrderProcessedBy()
    {
        return model.getOrderProcessedBy();
    }


    /**
     * Returns the payment method of this dispatch order.
     *
     * @return the payment method of this dispatch order
     */
    @Override
    public int getPaymentMethod()
    {
        return model.getPaymentMethod();
    }


    /**
     * Returns the payment methods details of this dispatch order.
     *
     * @return the payment methods details of this dispatch order
     */
    @Override
    public String getPaymentMethodsDetails()
    {
        return model.getPaymentMethodsDetails();
    }


    /**
     * Returns the primary key of this dispatch order.
     *
     * @return the primary key of this dispatch order
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this dispatch order.
     *
     * @return the remark of this dispatch order
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the reward points of this dispatch order.
     *
     * @return the reward points of this dispatch order
     */
    @Override
    public String getRewardPoints()
    {
        return model.getRewardPoints();
    }


    /**
     * Returns the sales order index of this dispatch order.
     *
     * @return the sales order index of this dispatch order
     */
    @Override
    public long getSalesOrderIndex()
    {
        return model.getSalesOrderIndex();
    }


    /**
     * Returns the system user index of this dispatch order.
     *
     * @return the system user index of this dispatch order
     */
    @Override
    public long getSystemUserIndex()
    {
        return model.getSystemUserIndex();
    }


    /**
     * Returns the tax total of this dispatch order.
     *
     * @return the tax total of this dispatch order
     */
    @Override
    public double getTaxTotal()
    {
        return model.getTaxTotal();
    }


    /**
     * Returns the total payable of this dispatch order.
     *
     * @return the total payable of this dispatch order
     */
    @Override
    public double getTotalPayable()
    {
        return model.getTotalPayable();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this dispatch order.
     *
     * @param affiliateIndex the affiliate index of this dispatch order
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this dispatch order.
     *
     * @param companyId the company ID of this dispatch order
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost total of this dispatch order.
     *
     * @param costTotal the cost total of this dispatch order
     */
    @Override
    public void setCostTotal(double costTotal)
    {
        model.setCostTotal(costTotal);
    }


    /**
     * Sets the credited to of this dispatch order.
     *
     * @param creditedTo the credited to of this dispatch order
     */
    @Override
    public void setCreditedTo(long creditedTo)
    {
        model.setCreditedTo(creditedTo);
    }


    /**
     * Sets the customer mobile of this dispatch order.
     *
     * @param customerMobile the customer mobile of this dispatch order
     */
    @Override
    public void setCustomerMobile(String customerMobile)
    {
        model.setCustomerMobile(customerMobile);
    }


    /**
     * Sets the customer name of this dispatch order.
     *
     * @param customerName the customer name of this dispatch order
     */
    @Override
    public void setCustomerName(String customerName)
    {
        model.setCustomerName(customerName);
    }


    /**
     * Sets the debited from of this dispatch order.
     *
     * @param debitedFrom the debited from of this dispatch order
     */
    @Override
    public void setDebitedFrom(long debitedFrom)
    {
        model.setDebitedFrom(debitedFrom);
    }


    /**
     * Sets the discount total of this dispatch order.
     *
     * @param discountTotal the discount total of this dispatch order
     */
    @Override
    public void setDiscountTotal(double discountTotal)
    {
        model.setDiscountTotal(discountTotal);
    }


    /**
     * Sets the dispatch date of this dispatch order.
     *
     * @param DispatchDate the dispatch date of this dispatch order
     */
    @Override
    public void setDispatchDate(Date DispatchDate)
    {
        model.setDispatchDate(DispatchDate);
    }


    /**
     * Sets the dispatch order index of this dispatch order.
     *
     * @param dispatchOrderIndex the dispatch order index of this dispatch order
     */
    @Override
    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        model.setDispatchOrderIndex(dispatchOrderIndex);
    }


    /**
     * Sets the download file path of this dispatch order.
     *
     * @param downloadFilePath the download file path of this dispatch order
     */
    @Override
    public void setDownloadFilePath(String downloadFilePath)
    {
        model.setDownloadFilePath(downloadFilePath);
    }


    /**
     * Sets the gl code of this dispatch order.
     *
     * @param glCode the gl code of this dispatch order
     */
    @Override
    public void setGlCode(int glCode)
    {
        model.setGlCode(glCode);
    }


    /**
     * Sets the payment method of this dispatch order.
     *
     * @param paymentMethod the payment method of this dispatch order
     */
    @Override
    public void setPaymentMethod(int paymentMethod)
    {
        model.setPaymentMethod(paymentMethod);
    }


    /**
     * Sets the payment methods details of this dispatch order.
     *
     * @param paymentMethodsDetails the payment methods details of this dispatch order
     */
    @Override
    public void setPaymentMethodsDetails(String paymentMethodsDetails)
    {
        model.setPaymentMethodsDetails(paymentMethodsDetails);
    }


    /**
     * Sets the primary key of this dispatch order.
     *
     * @param primaryKey the primary key of this dispatch order
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this dispatch order.
     *
     * @param remark the remark of this dispatch order
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the reward points of this dispatch order.
     *
     * @param rewardPoints the reward points of this dispatch order
     */
    @Override
    public void setRewardPoints(String rewardPoints)
    {
        model.setRewardPoints(rewardPoints);
    }


    /**
     * Sets the sales order index of this dispatch order.
     *
     * @param salesOrderIndex the sales order index of this dispatch order
     */
    @Override
    public void setSalesOrderIndex(long salesOrderIndex)
    {
        model.setSalesOrderIndex(salesOrderIndex);
    }


    /**
     * Sets the system user index of this dispatch order.
     *
     * @param SystemUserIndex the system user index of this dispatch order
     */
    @Override
    public void setSystemUserIndex(long SystemUserIndex)
    {
        model.setSystemUserIndex(SystemUserIndex);
    }


    /**
     * Sets the tax total of this dispatch order.
     *
     * @param taxTotal the tax total of this dispatch order
     */
    @Override
    public void setTaxTotal(double taxTotal)
    {
        model.setTaxTotal(taxTotal);
    }


    /**
     * Sets the total payable of this dispatch order.
     *
     * @param totalPayable the total payable of this dispatch order
     */
    @Override
    public void setTotalPayable(double totalPayable)
    {
        model.setTotalPayable(totalPayable);
    }


    @Override
    protected DispatchOrderWrapper wrap(DispatchOrder dispatchOrder)
    {
        return new DispatchOrderWrapper(dispatchOrder);
    }
}