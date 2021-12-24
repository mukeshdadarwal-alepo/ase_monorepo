/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.license;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import net.padlocksoftware.padlock.DefaultMacAddressProvider;
import net.padlocksoftware.padlock.MacAddresses;
import net.padlocksoftware.padlock.license.License;
import net.padlocksoftware.padlock.license.LicenseIO;
import net.padlocksoftware.padlock.license.LicenseState;
import net.padlocksoftware.padlock.license.LicenseTest;
import net.padlocksoftware.padlock.license.TestResult;
import net.padlocksoftware.padlock.validator.Validator;
import net.padlocksoftware.padlock.validator.ValidatorException;


// TODO: Auto-generated Javadoc
/**
 * The class LicenseValidator is used to check and validate the user license.
 */
public final class LicenseValidator implements Runnable
{

    /** The total active users_. */
    private long totalActiveUsers_ = Long.MAX_VALUE;
    /** The downward compatibility mode. */
    private int downwardCompatibilityMode = 0;
    /** The hit count_. */
    private int hitCount_ = 0;
    /** The hit count flag. */
    private boolean hitCountFlag = false;
    /** The license_. */
    private License license_ = null;
    /** The validator_. */
    private static volatile LicenseValidator validator_ = null;
    /** The Constant MUTEX. */
    private final static Object MUTEX = new Object();
    /** The Constant trialPublicKey. */
    private static final String trialPublicKey = "bdc83eb9d160ead62344ae95197ac984d64ad3153ef3177790eddddbb491"
            + "9661e1ed74e8f09186d7de2ad15fb2f8cec152f70c192e835f970924fa75" + "c4d6437cbf5abe7c9fbb41e23025b7adbc440d5778b50edce957b99e2ae2"
            + "19b38e9b962fc5af8508159b47cd933814fd5f5df6bff14f09026fe0a9f8" + "01676e30360d0b0d3bc99b19ef7ca7b6c1b74055d447fe34f54c5f0c4e2d"
            + "b4c287d5d929b0dc81333e21524e2fc33ee2f2c25f39fef77d5926c68559" + "409f0409f0bbd453f23db9f135b60539ffbabe35739918d09b5ac75269ef"
            + "87cfb7ac575b3e32ff4a60fecbeac7a608b87f6a976b746003a18f7a1570" + "fa3cb5834b86014f4738db352824092769ecdee4c524f906a9037c0d683a"
            + "6ae0a227025f95892f23c820915bf3873183abfbe780c47c4cb925788355" + "7872f92a7384ad4ccbeb8dc12fa59221819ccb67cd7c7a15a39e29701203"
            + "b82e94cd8a78e2ddde8a5a80f31b0f5c602021c5346245362235124981c7" + "d55c6f13502ddcbf72c9694c878b2db04960e9b1e80b73dca1f007b8eae4"
            + "e2f4af42f8e5fb2ab565761fe4117c931b9792aa2481ac9ff5d949553726" + "535f96b811a52f9e0ea33cf64382c0247367d1f027b68af7e8b8bab8";
    /** The Constant CommercialPublicKey. */
    private static final String CommercialPublicKey = "23c46307a1fc047a2344ae95197ac984d64ad3153ef3177790eddddbb491"
            + "9661e1ed74e8f09186d7de2ad15fb2f8cec152f70c192e835f970924fa75" + "c4d6437cbf5abe7c9fbb41e23025b7adbc440d5778b50edce957b99e2ae2"
            + "19b38e9b962fc5af8508159b47cd933814fd5f5df6bff14f09026fe0a9f8" + "01676e30360d0b0d3bc99b19ef7ca7b6c1b74055d447fe34f54c5f0c4e2d"
            + "b4c287d5d929b0dc81333e21524e2fc33ee2f2c25f39fef77d5926c68559" + "409f0409f0bbd453f23db9f135b60539ffbabe35739918d09b5ac75269ef"
            + "87cfb7ac575b3e32ff4a60fecbeac7a608b87f6a976b746003a18f7a1570" + "fa3cb5834b86014f4738db352824092769ecdee4c524f906a9037c0d683a"
            + "6ae0a227025f95892f23c820915bf3873183abfbe780c47c4cb925788355" + "7872f92a36f01de2a450aaa84df7e058e6e43514bfcadbc8475a3ad30a4f"
            + "eb4a41448ec7ef5614ba80eacd0dcf610bbf3c5c929d3543508b79b6d86a" + "41b7be129d1b9b302e88a1c1813316adec37f0aff106494dfa2fe67023b6"
            + "47d7e00156253a9fd25ca6aa896a428509601fce6db90023bb29957db7e4" + "6b1e48af211051c94969d53438449467446b552dfeb982be55f9b1d3";
    // Grace period configuration
    private final int allowedDaysAfterExpiry = 30;

    // Set of action not allowed in Grace period
    enum NotAllowedAction {
         validateExpressPay, createHostedPaymentLog, redeemRewardPoints, debitRewardPoints, giftCredit, creditLinePurchase, addSubscriberMigration, updateSubscriberAdditionalInformation, updateSubscriberDetailAdditionalInformation, cancelService, addSubscriber, purchaseService, SwitchProduct, SwitchProductEOP, revokeSwitchProductEOP, refillAccountByOffer, manualRenew, refillAccountByVoucher;

        public static boolean contains(String operation)
        {
            for (NotAllowedAction action : values())
            {
                if (action.name().equalsIgnoreCase(operation))
                {
                    return true;
                }
            }
            return false;
        }
    };


    /**
     * Returns the single instance of license validator.
     * 
     * @return single instance of LicenseValidator
     */
    public static LicenseValidator getInstance()
    {
        if (validator_ == null)
        {
            synchronized (MUTEX)
            {
                validator_ = new LicenseValidator();
            }
        }
        return validator_;
    }


    /**
     * Instantiates a new license validator.
     */
    private LicenseValidator()
    {
        Thread t = new Thread(this, "License Validator");
        reload();
        readDownwardCompatibilityMode();
        t.start();
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run()
    {
        while (true)
        {
            try
            {
                synchronized (this)
                {
                    wait(GetterUtil.getLong(ConfUtil.get("licenseReloadTime", "300000"), 300000));
                }
                reload();
            }
            catch (Throwable t)
            {
            }
        }
    }


    /**
     * Reloads the license.
     */
    private void reload()
    {
        try
        {
            logger.info("Reloading License..");
            String licenseLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator
                    + "Alepo-License.lic";
            logger.trace("Searching License file at location " + licenseLocation);
            DefaultMacAddressProvider newProvider = new DefaultMacAddressProvider();
            newProvider.setPermitVMAddresses(true);
            logger.debug("Allowing Virtual Machine's MAC address to be validated");
            MacAddresses.setMacAddressProvider(newProvider);
            license_ = LicenseIO.importLicense(new File(licenseLocation));
            long maxActiveUsers = GetterUtil.getLong(license_.getProperty(LicenseConstants.MAX_ACTIVEUSERS), 0);
            if (maxActiveUsers == 0)
            {
                maxActiveUsers = GetterUtil.getLong(license_.getProperty("active-users"), 0);
            }
            if (maxActiveUsers != 0)
            {
                logger.trace("Querying Active Sessions For license Validation [hitCount = " + hitCount_ + ", currentTime = "
                        + System.currentTimeMillis() + "]");
                String usersQuery = getUsersCountQuery();
                List<Object> obj = CustomQueryLocalServiceUtil.queryResultSet(usersQuery, null, null, null);
                if (obj.size() > 0)
                {
                    totalActiveUsers_ = GetterUtil.getLong(String.valueOf(obj.get(0)), -1);
                }
                else
                {
                    totalActiveUsers_ = -1;
                }
            }
            else
            {
                totalActiveUsers_ = -1;
            }
            hitCount_ = 0;
        }
        catch (Exception e)
        {
            logger.error("Error while reloading License: " + e.getMessage());
            logger.trace(e);
            license_ = null;
            totalActiveUsers_ = Long.MAX_VALUE;
        }
    }


    /**
     * Returns the user count query.
     * 
     * @return the users count query
     */
    private String getUsersCountQuery()
    {
        logger.trace("Compatibility Mode (Use for user count) : " + downwardCompatibilityMode);
        String usersQuery = "select userCount from LICENSEVALIDATIONUSERCOUNT where licensevalidationindex = 1";
        if (downwardCompatibilityMode == 1)
        {
            logger.trace("Count only active user because Compatibility Mode is 1.");
            usersQuery = "select activeUserCount from LICENSEVALIDATIONUSERCOUNT where licensevalidationindex = 1";

        }
        logger.trace("User count query : " + usersQuery);
        return usersQuery;
    }


    /**
     * Reads the downward compatibility mode.
     */
    public void readDownwardCompatibilityMode()
    {
        downwardCompatibilityMode = GetterUtil.getInteger(license_.getProperty("DownwardCompatibilityMode"), 0);
        logger.info("Down word compatibality mode : " + downwardCompatibilityMode);
    }


    /**
     * Returns the active session count.
     * 
     * @return the active session count
     */
    private long getActiveSessionCount()
    {
        if (hitCount_ % 50 == 0)
        {
            synchronized (this)
            {
                hitCountFlag = true;
                notifyAll();
            }
        }
        hitCount_++;
        return totalActiveUsers_;
    }


    /**
     * Validates the license.
     * 
     * @return the long
     * @throws LicenseValidationException the license validation exception
     */
    public Long validateLicense() throws LicenseValidationException
    {
        LicenseState state;
        try
        {
            Validator validatorObj = getValidityStatus();
            state = validatorObj.validate();
            Long allowedUsers = GetterUtil.getLong(license_.getProperty(LicenseConstants.MAX_ACTIVEUSERS), 0);
            if (allowedUsers == 0)
            {
                allowedUsers = GetterUtil.getLong(license_.getProperty("active-users"), 0);
            }
            if (getActiveSessionCount() >= allowedUsers)
            {
                logger.error("License Validation Failed: allowedUsers = " + allowedUsers + ", getActiveSessionCount = " + totalActiveUsers_);
                if (downwardCompatibilityMode == 1)
                {
                    throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.ERROR_USERLIMIT, false)));
                }
                else
                {
                    throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.ERROR_TOTALUSERLIMIT, false)));
                }
            }
            return validatorObj.getTimeRemaining(new Date());
        }
        catch (ValidatorException ex)
        {
            state = ex.getLicenseState();
            for (TestResult result : state.getFailedTests())
            {
                logger.error(result.getTest().getName() + " - " + result.getResultDescription());
                throw new LicenseValidationException(result.getResultDescription(), ex);
            }
            logger.trace(ex);
        }
        catch (Exception e)
        {
            logger.error("License Validation Failed: " + e.getMessage());
            logger.trace(e);
            throw new LicenseValidationException("License Validation Failed: " + e.getMessage(), e);
        }
        return 0L;
    }


    /**
     * Checks the license.
     * 
     * @return the long
     * @throws LicenseValidationException the license validation exception
     */
    public Long checkLicense() throws LicenseValidationException
    {
        LicenseState state;
        try
        {
            Validator validatorObj = getValidityStatus();
            state = validatorObj.validate();
            Long allowedUsers = GetterUtil.getLong(license_.getProperty(LicenseConstants.MAX_ACTIVEUSERS), 0);
            if (allowedUsers == 0)
            {
                allowedUsers = GetterUtil.getLong(license_.getProperty("active-users"), 0);
            }
            if (downwardCompatibilityMode == 1)
            {
                if (getActiveSessionCount() >= allowedUsers)
                {
                    logger.error("License Validation Failed: allowedUsers = " + allowedUsers + ", getActiveSessionCount = " + totalActiveUsers_);
                    throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.ERROR_USERLIMIT, false)));
                }
            }
            return validatorObj.getTimeRemaining(new Date());
        }
        catch (ValidatorException ex)
        {
            state = ex.getLicenseState();
            for (TestResult result : state.getFailedTests())
            {
                logger.error(result.getTest().getName() + " - " + result.getResultDescription());
                throw new LicenseValidationException(result.getResultDescription(), ex);
            }
        }
        catch (Exception e)
        {
            logger.error("License Validation Failed: " + e.getMessage());
            logger.trace(e);
            throw new LicenseValidationException("License Validation Failed: " + e.getMessage(), e);
        }
        return null;
    }


    /**
     * Validates the license expiry date.
     * 
     * @throws LicenseValidationException the license validation exception
     */
    public void validateExpiryDate() throws LicenseValidationException
    {
        LicenseState state;
        try
        {
            Validator validatorObj = getValidityStatus();
            state = validatorObj.validate();
            logger.trace("License state = " + state.isValid());
        }
        catch (ValidatorException ex)
        {
            state = ex.getLicenseState();
            for (TestResult result : state.getFailedTests())
            {
                logger.error(result.getTest().getName() + " - " + result.getResultDescription());
                throw new LicenseValidationException(result.getResultDescription(), ex);
            }
            logger.trace(ex);
        }
        catch (Exception e)
        {
            logger.error("License Validation Failed: " + e.getMessage());
            logger.trace(e);
            throw new LicenseValidationException("License Validation Failed: " + e.getMessage(), e);
        }
    }


    public void checklicenseForAfterExpirey() throws LicenseValidationException
    {
        try
        {
            validateExpiryDate();
        }
        catch (LicenseValidationException e)
        {
            Date newExpirationDate = calaculateDate();
            if (newExpirationDate.after(new Date()))
            {
                return;
            }
            else
            {
                throw e;
            }
        }
    }


    public boolean checklicenseForAfterExpirey(String operation)
    {
        Date newExpirationDate = calaculateDate();
        if (newExpirationDate.after(new Date()))
        {
            if (NotAllowedAction.contains(operation))
            {
                return false;
            }
            else
            {
                return true;
            }
        }
        else
        {
            return false;
        }
    }


    private Date calaculateDate()
    {
        Date expirationDate = license_.getExpirationDate();
        Calendar c = Calendar.getInstance();
        c.setTime(expirationDate);
        c.add(Calendar.DATE, allowedDaysAfterExpiry);
        Date newExpirationDate = c.getTime();
        return newExpirationDate;
    }


    /**
     * Returns the license validity status.
     * 
     * @return the validity status
     * @throws ValidatorException the validator exception
     * @throws LicenseValidationException the license validation exception
     */
    private Validator getValidityStatus() throws ValidatorException, LicenseValidationException
    {
        LicenseState state;
        Validator validator = null;
        try
        {
            if (license_ == null)
            {
                throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.NOTFOUND, false)));
            }
            String licensePublicKey = CommercialPublicKey;
            licensePublicKey = ConfUtil.get("license.key", licensePublicKey);
            validator = new Validator(license_, licensePublicKey);
            validator.setCheckClockTurnback(false);
            logger.info("License details are validated ");
            logger.trace("License details : " + license_);
            validator.validate();
        }
        catch (ValidatorException ex)
        {
            state = ex.getLicenseState();
            for (TestResult result : state.getFailedTests())
            {
                logger.error(result.getTest().getName() + " - " + result.getResultDescription());
                throw new LicenseValidationException(result.getResultDescription(), ex);
            }
            logger.trace(ex);
        }
        return validator;
    }


    /**
     * Validates the license.
     * 
     * @param licenseProperty the license property
     * @return true, if successful
     * @throws ValidatorException the validator exception
     */
    public boolean validateLicense(String licenseProperty) throws ValidatorException
    {
        if (license_ != null)
        {
            String propertyValue = license_.getProperty(licenseProperty);
            if (propertyValue != null)
            {
                try
                {
                    Validator validatorObj = getValidityStatus();
                    if (propertyValue.equalsIgnoreCase("enabled") || propertyValue.equalsIgnoreCase("enable") || GetterUtil.getBoolean(propertyValue)
                            || propertyValue.equalsIgnoreCase("yes"))
                    {
                        return true;
                    }
                    return false;
                }
                catch (ValidatorException ex)
                {
                    logger.error("License Validation Exception :" + ex);
                    logger.trace(ex);
                    throw ex;
                }
                catch (Throwable t)
                {
                    logger.error("License Validation Exception :" + t);
                    logger.trace(t);
                    LicenseTest INTERNALERROR = new LicenseTest("net.padlocksoftware.internalerror", "License Test", "License Error",
                            "License Verification Failed - " + t.getMessage());
                    throw new ValidatorException(new LicenseState(new TestResult(INTERNALERROR, false)));
                }
            }
            return true;
        }
        else
        {
            throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.NOTFOUND, false)));
        }
    }


    /**
     * Returns the license object.
     * 
     * @return the license object
     */
    public License getLicenseObject()
    {
        return license_;
    }


    /**
     * Returns the license state.
     * 
     * @return the license state
     */
    @SuppressWarnings("finally")
    public String getLicenseState()
    {
        String alert = "";
        try
        {
            Long timeRemaining = validateLicense();
            if (timeRemaining <= 0)
            {
                alert = "<font color='red'> " + LicenseTest.EXPIRED.getFailedMessage() + "</font>";
            }
            else
            {
                long days = TimeUnit.MILLISECONDS.toDays(timeRemaining);
                if (days == 0)
                {
                    alert = "<font color='green'> License key will expire today</font>";
                }
                else if (days > 1)
                {
                    alert = "<font color='green'> License key will expire in " + days + " Days</font>";
                }
                else
                {
                    alert = "<font color='green'> License key will expire in 1 Day</font>";
                }
            }
        }
        catch (LicenseValidationException e)
        {
            alert = "<font color='red'>" + e.getMessage().split("-")[0] + ". License is under grace period of " + allowedDaysAfterExpiry
                    + " days </font>";
        }
        finally
        {
            return alert;
        }
    }


    /**
     * Returns the license property.
     * 
     * @param property the property
     * @return the license property
     */
    public String getLicenseProperty(String property)
    {
        String value = GetterUtil.getString(license_.getProperty(property));
        return value.toUpperCase();
    }

    /** The Constant logger. */
    private static final Log logger = LogFactoryUtil.getLog(LicenseValidator.class);
}
