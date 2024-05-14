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
package com.alepo.se.crm.rc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.service.base.BankTypesLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the bank types local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.rc.service.BankTypesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.BankTypes", service = AopService.class)
public class BankTypesLocalServiceImpl extends BankTypesLocalServiceBaseImpl
{

    /** The Constant logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(BankTypesLocalServiceImpl.class);


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.base.BankTypesLocalServiceBaseImpl#addBankTypes(com.
     * alepo.product.ase.model.BankTypes)
     */
    @Override
    public BankTypes addBankTypes(BankTypes bankTypes) throws SystemException
    {
        BankTypes addBankTypes = super.addBankTypes(bankTypes);
        try
        {
            return getBankType(addBankTypes.getBankName());
        }
        catch (NoSuchBankTypesException e)
        {
            throw new SystemException(e);
        }
    }


    /**
     * Returns the bank category index based on bank type.
     *
     * @param bankTypeIndex the bank type index
     * @return bank category index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public int getBankCategory(Long bankTypeIndex) throws PortalException, SystemException
    {
        return this.bankTypesPersistence.findByBankCategory(bankTypeIndex).getBankCategory();
    }


    /**
     * Checks whether the bank type contains bank category or not.
     *
     * @param bankIndex the bank index
     * @param bankCategory the bank category
     * @return true or false
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public boolean iskBankTypeHasCategory(long bankIndex, int bankCategory) throws PortalException, SystemException
    {
        int banksCategory = getBankCategory(bankIndex);
        if (banksCategory == bankCategory)
        {
            return true;
        }
        return false;
    }


    /**
     * Returns the bank object via bank name. If no such bank exists, return null.
     *
     * @param bankName the bank name
     * @return the bank type
     * @throws NoSuchBankTypesException the no such bank types exception
     * @throws SystemException the system exception
     */
    public BankTypes getBankType(String bankName) throws NoSuchBankTypesException, SystemException
    {
        BankTypes bank = null;
        try
        {
            DynamicQuery query = BankTypesLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("bankName").eq(bankName));
            bank = (BankTypes) BankTypesLocalServiceUtil.dynamicQuery(query).get(0);
            if (bank == null)
            {
                throw new NoSuchBankTypesException("'" + bankName + "' does not exist");
            }
            return bank;
        }
        catch (IndexOutOfBoundsException e)
        {
            throw new NoSuchBankTypesException("'" + bankName + "' does not exist");
        }
    }


    /**
     * Returns the list of active banks.
     *
     * @return the active banks
     * @throws SystemException the system exception
     */
    public List<BankTypes> getActiveBanks() throws SystemException
    {
        List<BankTypes> bankTypesList = bankTypesPersistence.findByStatus(1);
        return bankTypesList;
    }


    /**
     * Activates the banks.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    public boolean activateBanks(String bankIndex) throws SystemException
    {
        boolean flag = true;
        try
        {
            logger_.info("Deactivate bank type index : " + bankIndex);
            for (String bIndex : bankIndex.split(","))
            {
                BankTypes bankObj;
                bankObj = BankTypesLocalServiceUtil.getBankTypes(Long.valueOf(bIndex));
                bankObj.setIsActive(1);
                BankTypes newB = BankTypesLocalServiceUtil.updateBankTypes(bankObj);
                logger_.info("Bank type activated status : " + newB.getIsActive());
            }
        }
        catch (NumberFormatException e)
        {
            logger_.error("error in deactivating bank: " + e);
            flag = false;
        }
        catch (PortalException e)
        {
            logger_.error("error in deactivating bank: " + e);
            flag = false;
        }
        catch (SystemException e)
        {
            logger_.error("error in deactivating bank: " + e);
            flag = false;
        }
        return flag;
    }


    /**
     * Checks the association of bank with Discount Policy, Rate Plan, Service Option and
     * Credit Transfer Policy. If bank is not associated with any of these, it will not
     * de-activate the bank.
     *
     * @param bankIndex the bank index
     * @return Delegate Response
     * @throws SystemException the system exception
     */
    public boolean deActivateBanks(String bankIndex) throws SystemException
    {
        boolean flag = true;
        try
        {
            logger_.info("Activate bank type index : " + bankIndex);
            BankTypes bankObj = BankTypesLocalServiceUtil.getBankTypes(Long.valueOf(bankIndex));
            if (checkBankDependency(bankObj))
            {
                bankObj.setIsActive(0);
                BankTypes newB = BankTypesLocalServiceUtil.updateBankTypes(bankObj);
                logger_.info(newB.getIsActive());
                flag = true;
            }
            else
            {
                flag = false;
            }
        }
        catch (Exception e)
        {
            logger_.error("error in deactivating bank: " + e);
            flag = false;
        }
        return flag;
    }


    /**
     * Checks the bank dependency.
     *
     * @param bankObj the bank obj
     * @return true, if successful
     */
    private boolean checkBankDependency(BankTypes bankObj)
    {
        boolean flag = true;
        try
        {
            DependentCheckUtil.getInstance().validateDependencies("banktypes", bankObj.getBankName(), bankObj);
        }
        catch (AlepoRollBackException e)
        {
            AlepoCustomException ae = new AlepoCustomException(e);
            logger_.error("Failed to deactivate bank : " + ae.getErrorCode() + " = " + ae.getErrorMessage());
            flag = false;
        }
        return flag;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.BankTypesLocalService#findByBankTypesByCategory(int)
     */
    public List<BankTypes> findByBankTypesByCategory(int bankCategory) throws PortalException, SystemException
    {
        return this.bankTypesPersistence.findByBankTypesByCategory(bankCategory);
    }
}
