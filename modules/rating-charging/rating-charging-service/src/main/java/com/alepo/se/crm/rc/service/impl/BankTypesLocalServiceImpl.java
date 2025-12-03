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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing bank types. This class handles
 * business logic related to bank type entities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.rc.model.BankTypes", service = AopService.class)
public class BankTypesLocalServiceImpl extends BankTypesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.rc.service.BankTypesLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil</code>.
     */

    private static final Log logger_ = LogFactoryUtil.getLog(BankTypesLocalServiceImpl.class);


    /**
     * Adds a new BankTypes object to the system.
     *
     * @param bankTypes The BankTypes object to add.
     * @return The added BankTypes object with a generated identifier.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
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
     * Retrieves the category of a bank identified by the bank type index.
     *
     * @param bankTypeIndex The index of the bank type.
     * @return The category of the bank.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public int getBankCategory(Long bankTypeIndex) throws PortalException, SystemException
    {
        return this.bankTypesPersistence.findByBankCategory(bankTypeIndex, CompanyThreadLocal.getCompanyId()).getBankCategory();
    }


    /**
     * Determines if a bank identified by the index has the specified category.
     *
     * @param bankIndex The index of the bank.
     * @param bankCategory The category to check against the bank.
     * @return True if the bank has the specified category, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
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
     * Retrieves the BankTypes object associated with the given bank name.
     *
     * @param bankName The name of the bank to retrieve.
     * @return The corresponding BankTypes object.
     * @throws NoSuchBankTypesException If no BankTypes object is found with the given
     *             name.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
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
     * Retrieves a list of all active banks.
     *
     * @return A list of BankTypes objects that are currently active.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<BankTypes> getActiveBanks() throws SystemException
    {
        List<BankTypes> bankTypesList = bankTypesPersistence.findByStatus(1, CompanyThreadLocal.getCompanyId());
        return bankTypesList;
    }


    /**
     * Activates a bank identified by the given index.
     *
     * @param bankIndex The index that identifies the bank to be activated.
     * @return True if the operation was successful, false otherwise.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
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
     * Deactivates a bank identified by the given index.
     *
     * @param bankIndex The index that identifies the bank to be deactivated.
     * @return True if the operation was successful, false otherwise.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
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
     * Checks if a given BankTypes object has any dependencies that would prevent
     * operations such as deletion.
     *
     * @param bankObj The BankTypes object to check for dependencies.
     * @return True if dependencies exist, false otherwise.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves a list of BankTypes objects that fall under the specified bank category.
     *
     * @param bankCategory The category of the bank to filter by.
     * @return A list of BankTypes objects matching the specified category.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<BankTypes> findByBankTypesByCategory(int bankCategory) throws PortalException, SystemException
    {
        return this.bankTypesPersistence.findByBankTypesByCategory(bankCategory, CompanyThreadLocal.getCompanyId());
    }
}
