/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.license;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.security.SecurityHelper;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.File;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;

import org.json.JSONObject;

import net.padlocksoftware.padlock.DefaultMacAddressProvider;
import net.padlocksoftware.padlock.MacAddresses;
import net.padlocksoftware.padlock.license.ImportException;
import net.padlocksoftware.padlock.license.License;
import net.padlocksoftware.padlock.license.LicenseIO;
import net.padlocksoftware.padlock.license.LicenseState;
import net.padlocksoftware.padlock.license.LicenseTest;
import net.padlocksoftware.padlock.license.TestResult;
import net.padlocksoftware.padlock.validator.Validator;
import net.padlocksoftware.padlock.validator.ValidatorException;


/**
 * The class LicenseValidator is used to check and validate the user license.
 */
public final class LicenseValidator implements Runnable
{

    private Instant lastValidationTime = Instant.MIN; // Initialize to a default value
    private static boolean isExternalLicenseServer = GetterUtil.getBoolean(PropsUtil.get("license.server.enabled"), false);
    private JSONObject licenseobj = null;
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
        logger.info("Scheduling license reload ");
        while (true)
        {
            try
            {
                long timeInSecs = 86400;// 1day(time in seconds)
                synchronized (this)
                {// AAA-777 : As a business user I should be able to configure AAA EMS
                 // to request license info from license server at a regular interval.
                    TreeMap<String, String> systemConfiguration = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Periodic");
                    String LicenseReqFreq = systemConfiguration.get("LicenseReqFreq");
                    if (LicenseReqFreq != null && !LicenseReqFreq.isEmpty() && CommonUtils.getInstance().isVallidNumber(LicenseReqFreq))
                        timeInSecs = Long.valueOf(LicenseReqFreq);
                    if (timeInSecs > 86400)
                        timeInSecs = 86400; // maximum value is 1 day = 24hrs = 24*60*60
                                            // seconds = 86400 seconds.
                    if (timeInSecs < 300)
                        timeInSecs = 300; // minimum value is 5 minutes = 5*60 seconds =
                                          // 300 seconds.
                    wait(timeInSecs * 1000);
                }
                reload();
                logger.info("Next scheduled license reload time is after " + timeInSecs + " seconds! Current Time"
                        + Calendar.getInstance().get(Calendar.SECOND));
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
            logger.info("Scheduled license reloading ");
            if (isExternalLicenseServer)
            {
                loadExternalLicense();
            }
            else
            {
                loadLocalLicense();
            }
        }
        catch (Exception e)
        {
            logger.error("Error while reloading License: " + e.getMessage());
            logger.trace(e);
            license_ = null;
            totalActiveUsers_ = Long.MAX_VALUE;
        }
    }


    private long getMaxUsers()
    {
        long maxActiveUsers = 0;
        try
        {
            if (isExternalLicenseServer)
            {
                licenseobj.put("creationDate", "2018-11-26");
                if (licenseobj.has("LicenseValid") && licenseobj.has("maxActiveUsers"))
                {
                    String islicenseValid = licenseobj.get("LicenseValid").toString();
                    if (islicenseValid.equalsIgnoreCase("Yes"))
                        maxActiveUsers = GetterUtil.getLong(licenseobj.get(LicenseConstants.MAX_ACTIVEUSERS).toString());
                }
            }
            else
            {
                maxActiveUsers = GetterUtil.getLong(license_.getProperty(LicenseConstants.MAX_ACTIVEUSERS), 0);
                if (maxActiveUsers == 0)
                {
                    maxActiveUsers = GetterUtil.getLong(license_.getProperty("active-users"), 0);
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Failed to getMaxUsers allowed");
        }
        return maxActiveUsers;
    }


    private void loadLocalLicense() throws ImportException, IOException
    {
        String licenseLocation = System.getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator
                + "Alepo-License.lic";
        logger.trace("Searching License file at location " + licenseLocation);
        DefaultMacAddressProvider newProvider = new DefaultMacAddressProvider();
        newProvider.setPermitVMAddresses(true);
        logger.debug("Allowing Virtual Machine's MAC address to be validated");
        MacAddresses.setMacAddressProvider(newProvider);
        license_ = LicenseIO.importLicense(new File(licenseLocation));
    }


    private void loadExternalLicense() throws Exception
    {
        String licenseServerUrl = PropsUtil.get("license.server.url");
        String licenseServerPort = PropsUtil.get("license.server.port");
        logger.info("External License server enabled");
        // Create SSL socket factory obj.
        String URL = licenseServerUrl + ":" + licenseServerPort;
        logger.debug("License Server URL =" + URL);
        SSLContext sslContext = SecurityHelper.createSSLContext();
        // SA-685: Changes Required in EMS related to AAA Server changes
        String emsIP = PropsUtil.get("ems.ip");
        int timeout = GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000);
        boolean isEmsIpCorrect = false;
        String hostIP = null;
        if (emsIP == null || emsIP.isEmpty())
        {
            logger.error("ems IP is not configured in properties file");
        }
        else
        {
            hostIP = emsIP;
            // Check emsIP is correct IP
            logger.info("checking ems IP [" + emsIP + "] with all network interfaces address");
            try
            {
                Enumeration<NetworkInterface> nInterfaces = NetworkInterface.getNetworkInterfaces();
                while (nInterfaces.hasMoreElements() && !isEmsIpCorrect)
                {
                    NetworkInterface nextNetworkInterface = nInterfaces.nextElement();
                    Enumeration<InetAddress> inetAddresses = nextNetworkInterface.getInetAddresses();
                    while (inetAddresses.hasMoreElements() && !isEmsIpCorrect)
                    {
                        InetAddress nextInetAddress = inetAddresses.nextElement();
                        if (nextInetAddress instanceof Inet4Address)
                        {
                            String address = nextInetAddress.getHostAddress();
                            if (address.equalsIgnoreCase(emsIP))
                            {
                                isEmsIpCorrect = true;
                                logger.info("ems IP [" + emsIP + "] matched successfully");
                            }
                        }
                    }
                }
            }
            catch (SocketException e1)
            {
                logger.error("Error while checking ems IP [" + emsIP + "] :(SocketException) " + e1.getMessage());
            }
            finally
            {
                if (!isEmsIpCorrect)
                {
                    logger.error("ems IP [" + emsIP + "] in properties file is not matched with any network interface address");
                }
            }
        }
        logger.debug("hostIP=" + hostIP);
        JSONObject jsondata = new JSONObject();
        jsondata.put("InstanceType", "AAAEMS");
        jsondata.put("Operation", "Register");
        jsondata.put("HostIp", hostIP);
        //
        HttpClient client = HttpClient.newBuilder().sslContext(sslContext).version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.ofMillis(timeout)).build();
        //
        HttpRequest request = HttpRequest.newBuilder(new URI(URL)).version(HttpClient.Version.HTTP_1_1)
                .PUT(HttpRequest.BodyPublishers.ofString(jsondata.toString())).build();
        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
        //
        if (response.statusCode() == 200)
        {
            logger.info("License details fetched successfully.");
            String responseString = response.body();
            String source = "";
            licenseobj = new JSONObject(responseString);
            for (Object key : licenseobj.keySet())
            {
                // based on you key types
                String keyStr = (String) key;
                Object keyvalue = licenseobj.get(keyStr);
                if (source.length() > 0)
                    source = source + key + "=" + keyvalue + "\n";
                else
                    source = key + "=" + keyvalue + "\n";
            }
        }
        else
        {
            logger.info("Failed to get license details :" + response.body());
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
        if (isExternalLicenseServer)
        {
            downwardCompatibilityMode = GetterUtil.getInteger(licenseobj.get("DownwardCompatibilityMode").toString());
        }
        else
        {
            downwardCompatibilityMode = GetterUtil.getInteger(license_.getProperty("DownwardCompatibilityMode"), 0);
        }
        logger.info("Down word compatibality mode : " + downwardCompatibilityMode);
    }


    /**
     * Returns the active session count.
     * 
     * @return the active session count
     */
    private long getActiveSessionCount()
    {
        logger.info("hitCount_ 1 :" + hitCount_);
        long maxActiveUsers = getMaxUsers();
        if (maxActiveUsers != 0)
        {
            logger.trace("Querying Active Sessions For license Validation [hitCount = " + hitCount_ + ", currentTime = " + System.currentTimeMillis()
                    + "]");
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
        logger.info("hitCount_ 2 :" + hitCount_);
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
        // reload();
        logger.debug("Validating application License");
        LicenseState state;
        Long allowedUsers = 0L;
        Long lremainingTime = 0L;
        Validator v = null;
        Date expirationDate = null;
        Date currentDate = new Date();
        try
        {
            if (isExternalLicenseServer)
            {
                if (licenseobj != null)
                {
                    // Get License invalid test.
                    if (licenseobj.has("LicenseValid"))
                    {
                        String islicenseValid = licenseobj.get("LicenseValid").toString();
                        if (islicenseValid.equalsIgnoreCase("No"))
                        {
                            if (licenseobj.has("Message"))
                            {
                                String message = licenseobj.get("Message").toString();
                                if (message.contains("Max instance count exceeded"))
                                    throw new LicenseValidationException(message);
                            }
                            else
                                throw new LicenseValidationException("License Invalid - The license is not valid");
                        }
                    }
                }
                else
                {
                    throw new LicenseValidationException("Unable to connect License Server");
                }
                // Get Expired License Test.
                String str = licenseobj.get("expirationDate").toString();
                if (str != null)
                {
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                    try
                    {
                        expirationDate = format.parse(str);
                        expirationDate.setHours(23);
                        expirationDate.setMinutes(59);
                        expirationDate.setSeconds(59);
                    }
                    catch (Exception e)
                    {
                        e.printStackTrace();
                    }
                    if ((expirationDate != null) && (currentDate.after(expirationDate)))
                    {
                        logger.info("License Expired - The current date is after the license expiration date");
                        throw new LicenseValidationException("License Expired - The current date is after the license expiration date");
                    }
                }
                allowedUsers = getMaxUsers();
            }
            else
            {
                if (license_ == null)
                {
                    throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.NOTFOUND, false)));
                }
                String licensePublicKey = CommercialPublicKey;
                if ("Alepo Development".equalsIgnoreCase(license_.getLicensedTo()))
                {
                    licensePublicKey = trialPublicKey;
                    logger.info("Licensed to Alepo Development Trial License enabled...");
                }
                licensePublicKey = ConfUtil.get("license.key", licensePublicKey);
                v = new Validator(license_, licensePublicKey);
                v.setCheckClockTurnback(false);
                logger.debug("License: " + license_);
                state = v.validate();
                allowedUsers = getMaxUsers();
            }
            if (getActiveSessionCount() >= allowedUsers)
            {
                logger.error("License Validation Failed: allowedUsers=" + allowedUsers + ", getActiveSessionCount=" + totalActiveUsers_);
                if (downwardCompatibilityMode == 1)
                {
                    if (!isExternalLicenseServer)
                    {
                        throw new LicenseValidationException("License Invalid - Total active users exceeds the allowed Limit");
                    }
                    throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.ERROR_USERLIMIT, false)));
                }
                else
                {
                    if (!isExternalLicenseServer)
                    {
                        throw new LicenseValidationException("License Invalid - Total users exceeds the allowed Limit");
                    }
                    else
                        throw new ValidatorException(new LicenseState(new TestResult(LicenseConstants.ERROR_TOTALUSERLIMIT, false)));
                }
            }
            if (isExternalLicenseServer)
            {
                lremainingTime = expirationDate.getTime() - currentDate.getTime();
                return lremainingTime;
            }
            else
            {
                return v.getTimeRemaining(new Date());
            }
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
            logger.error(e.getMessage());
            if (!isExternalLicenseServer)
                throw new LicenseValidationException(e.getMessage(), e);
            else
                throw new LicenseValidationException("License Validation Failed: " + e.getMessage(), e);
        }
        return null;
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
            Long allowedUsers = getMaxUsers();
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


    public void validateExpiryDate() throws LicenseValidationException
    {
        Instant currentTime = Instant.now();
        TreeMap<String, String> systemConfiguration = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Periodic");
        String LicenseReqFreq = systemConfiguration.get("LicenseReqFreq");
        if (currentTime.isAfter(lastValidationTime.plusSeconds(Long.valueOf(LicenseReqFreq))))
        {
            logger.debug("Validating license expiry date...");
            validateExpiryDateWithFrequency();
            // Update the last validation time
            lastValidationTime = currentTime;
        }
        else
        {
            logger.debug("Validation already performed within 10 minutes. Skipping.");
        }
    }


    /**
     * Validates the license expiry date.
     * 
     * @throws LicenseValidationException the license validation exception
     */
    private void validateExpiryDateWithFrequency() throws LicenseValidationException
    {
        LicenseState state;
        try
        {
            if (isExternalLicenseServer)
            {
                if (licenseobj.has("LicenseValid"))
                {
                    String islicenseValid = licenseobj.get("LicenseValid").toString();
                    Date expirationDate = getExpirationDate();
                    if (!islicenseValid.equalsIgnoreCase("Yes") || expirationDate.before(new Date()))
                    {
                        throw new LicenseValidationException("License Invalid - The license is not valid");
                    }
                }
            }
            else
            {
                Validator validatorObj = getValidityStatus();
                state = validatorObj.validate();
                logger.trace("License state = " + state.isValid());
            }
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
        Date expirationDate = getExpirationDate();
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
            validator.validate();
            logger.debug("License details are validated ");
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
    // This method is not used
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


    public JSONObject getExternalLicenseObject()
    {
        return licenseobj;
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


    public Date getExpirationDate()
    {
        if (isExternalLicenseServer)
        {
            Date expirationDate = null;
            String str = licenseobj.get("expirationDate").toString();
            if (str != null)
            {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                try
                {
                    expirationDate = format.parse(str);
                    expirationDate.setHours(23);
                    expirationDate.setMinutes(59);
                    expirationDate.setSeconds(59);
                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
            }
            return expirationDate;
        }
        else
        {
            return LicenseValidator.getInstance().getLicenseObject().getExpirationDate();
        }
    }
}
