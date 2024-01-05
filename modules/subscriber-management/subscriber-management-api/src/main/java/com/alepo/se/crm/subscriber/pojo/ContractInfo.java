/**
 * 
 */
package com.alepo.se.crm.subscriber.pojo;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

import com.alepo.delegate.context.ContextHelperUtil;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * @author KailasChougule
 *
 */
public class ContractInfo
{

    private static Log log = LogFactoryUtil.getLog(ContractInfo.class);
    private String contractName;
    private String contractDescription;
    private int contractTenure;
    private int timeSpentInContract;


    /**
     * 
     */
    public ContractInfo(Subscriber subscriber)
    {
        try
        {
            Contract contractObj = ContractLocalServiceUtil.getContract(subscriber.getContractIndex());
            contractName = contractObj.getName();
            contractDescription = contractObj.getDescription();
            contractTenure = contractObj.getTenure();
            setTimeSpentInContract(subscriber.getPurchaseContractDate());
        }
        catch (PortalException | SystemException e)
        {
            log.debug(e.getCause());
            log.trace(e);
        }
    }


    public String getContractName()
    {
        return contractName;
    }


    public String getContractDescription()
    {
        return contractDescription;
    }


    public int getContractTenure()
    {
        return contractTenure;
    }


    private void setTimeSpentInContract(Date purchaseDate)
    {
        LocalDate purchaseLocalDate = purchaseDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate contextLocalDate = new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Period period = Period.between(purchaseLocalDate, contextLocalDate);
        this.timeSpentInContract = (period.getYears()*12) + period.getMonths();
    }


    public int getTimeSpentInContract()
    {
        return timeSpentInContract;
    }
}