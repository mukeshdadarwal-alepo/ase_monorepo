package com.alepo.action.pojo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.alepo.product.ase.model.Bills;
import com.alepo.product.ase.model.DiscountPolicies;
import com.alepo.product.ase.model.Payments;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BillsLocalServiceUtil;
import com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil;
import com.alepo.product.ase.service.PaymentsLocalServiceUtil;
import com.alepo.utils.AjaxHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class BillingInfo
{

    private static Log log = LogFactoryUtil.getLog(BillingInfo.class);
    private long subscriberIndex;
    private String discountPolicyIndices;
    private Bills bills;

    public BillingInfo(Subscriber subscriber)
    {
        this.subscriberIndex = subscriber.getSubscriberIndex();
        this.discountPolicyIndices = subscriber.getDiscountPolicyIndex();
        this.bills = BillsLocalServiceUtil.getLastBill(subscriberIndex);
    }


    public Bills getLastBill()
    {
        return bills;
    }


    public Payments getLastPayment()
    {
        return PaymentsLocalServiceUtil.getLastPayment(subscriberIndex);
    }


    public List<DiscountPolicies> getUserDiscounts()
    {
        List<DiscountPolicies> list = new ArrayList<DiscountPolicies>();
        if (!StringUtils.isEmpty(discountPolicyIndices))
        {
            String[] indices = discountPolicyIndices.split(",");
            for (String index : indices)
            {
                try
                {
                    DiscountPolicies dp = DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(index));
                    list.add(dp);
                }
                catch (Exception e)
                {
                    log.error(e);
                }
            }
        }
        return list;
    }


    public String getPaymentDueDate()
    {
        Date d = bills.getDueDate();
        return AjaxHelper.formatDate(d);
    }
}
