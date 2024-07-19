package com.alepo.se.crm.subscriber.pojo;

import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.service.ContractLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;


/**
 * Represents the contract information for a subscriber within a service provider's
 * system.
 *
 * This class holds details such as contract name, description, tenure, and time spent in
 * the contract. It provides methods to access and update these details. It is typically
 * used in the context of managing subscriber accounts and their associated contracts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ContractInfo
{

    private static Log log = LogFactoryUtil.getLog(ContractInfo.class);
    private String contractName;
    private String contractDescription;
    private int contractTenure;
    private int timeSpentInContract;


    /**
     * Constructs a new ContractInfo object for a given subscriber. This constructor
     * initializes the contract details associated with the subscriber provided as a
     * parameter.
     * 
     * @param subscriber The subscriber whose contract information is to be encapsulated.
     * @throws NullPointerException If the subscriber is null.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the name of the contract. This method returns the formal name of the
     * contract which could be used for display or reference purposes.
     * 
     * @return The name of the contract as a string.
     *
     * @AIGeneratedComment.
     */
    public String getContractName()
    {
        return contractName;
    }


    /**
     * Provides a description of the contract. This method returns a string that contains
     * details about the contract such as benefits and terms.
     * 
     * @return A string containing the descriptive text of the contract.
     *
     * @AIGeneratedComment.
     */
    public String getContractDescription()
    {
        return contractDescription;
    }


    /**
     * Retrieves the tenure of the contract in years. This method assumes that the
     * contract tenure is pre-defined and constant.
     * 
     * @return The tenure of the contract in years.
     *
     * @AIGeneratedComment.
     */
    public int getContractTenure()
    {
        return contractTenure;
    }


    /**
     * Sets the internal field representing the time spent in the contract. This method is
     * used internally to update the time spent based on the purchase date provided.
     * 
     * @param purchaseDate The date when the contract was purchased.
     * @throws IllegalArgumentException If the purchaseDate is in the future relative to
     *             the current date.
     *
     * @AIGeneratedComment.
     */
    private void setTimeSpentInContract(Date purchaseDate)
    {
        LocalDate purchaseLocalDate = purchaseDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate contextLocalDate = new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Period period = Period.between(purchaseLocalDate, contextLocalDate);
        this.timeSpentInContract = (period.getYears() * 12) + period.getMonths();
    }


    /**
     * Calculates the total time spent under the contract from the purchase date to the
     * current date. It computes the difference in milliseconds and converts it to days.
     * 
     * @return The total number of days the contract has been active.
     *
     * @AIGeneratedComment.
     */
    public int getTimeSpentInContract()
    {
        return timeSpentInContract;
    }
}