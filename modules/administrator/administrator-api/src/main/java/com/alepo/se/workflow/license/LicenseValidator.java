package com.alepo.se.workflow.license;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.LicenseValidationException;
import com.alepo.se.administrator.security.SecurityHelper;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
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
 * The LicenseValidator class is responsible for enforcing software licensing constraints.
 * It implements the Runnable interface to allow periodic validation checks as part of a
 * scheduled task or dedicated thread. The class follows the Singleton design pattern to
 * ensure a consistent point of validation throughout the application lifecycle.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class LicenseValidator implements Runnable
{

    private Instant lastValidationTime = Instant.MIN; // Initialize to a default value
    private static boolean isExternalLicenseServer = GetterUtil.getBoolean(PropsUtil.get("license.server.enabled"), false);
    private JSONObject licenseobj = null;
    private long totalActiveUsers_ = Long.MAX_VALUE;
    private int downwardCompatibilityMode = 0;
    private int hitCount_ = 0;
    private boolean hitCountFlag = false;
    private License license_ = null;
    private static volatile LicenseValidator validator_ = null;
    /**
     * The mutex object for synchronizing access to the LicenseValidator instance. This
     * static field is used to control the thread-safe creation and access to the
     * singleton instance of LicenseValidator, preventing race conditions during
     * instantiation.
     *
     * @AIGeneratedComment.
     */
    private final static Object MUTEX = new Object();
    private static final String trialPublicKey = "bdc83eb9d160ead62344ae95197ac984d64ad3153ef3177790eddddbb491"
            + "9661e1ed74e8f09186d7de2ad15fb2f8cec152f70c192e835f970924fa75" + "c4d6437cbf5abe7c9fbb41e23025b7adbc440d5778b50edce957b99e2ae2"
            + "19b38e9b962fc5af8508159b47cd933814fd5f5df6bff14f09026fe0a9f8" + "01676e30360d0b0d3bc99b19ef7ca7b6c1b74055d447fe34f54c5f0c4e2d"
            + "b4c287d5d929b0dc81333e21524e2fc33ee2f2c25f39fef77d5926c68559" + "409f0409f0bbd453f23db9f135b60539ffbabe35739918d09b5ac75269ef"
            + "87cfb7ac575b3e32ff4a60fecbeac7a608b87f6a976b746003a18f7a1570" + "fa3cb5834b86014f4738db352824092769ecdee4c524f906a9037c0d683a"
            + "6ae0a227025f95892f23c820915bf3873183abfbe780c47c4cb925788355" + "7872f92a7384ad4ccbeb8dc12fa59221819ccb67cd7c7a15a39e29701203"
            + "b82e94cd8a78e2ddde8a5a80f31b0f5c602021c5346245362235124981c7" + "d55c6f13502ddcbf72c9694c878b2db04960e9b1e80b73dca1f007b8eae4"
            + "e2f4af42f8e5fb2ab565761fe4117c931b9792aa2481ac9ff5d949553726" + "535f96b811a52f9e0ea33cf64382c0247367d1f027b68af7e8b8bab8";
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

    /**
     * Enumerates the actions that are not permitted by the license. This enum is used to
     * define a set of actions that are restricted based on the license terms. It is
     * utilized by the LicenseValidator to determine if an attempted action is disallowed.
     *
     * @AIGeneratedComment.
     */
    // Set of action not allowed in Grace period
    enum NotAllowedAction {
        validateExpressPay, createHostedPaymentLog, redeemRewardPoints, debitRewardPoints, giftCredit, creditLinePurchase, addSubscriberMigration, updateSubscriberAdditionalInformation, updateSubscriberDetailAdditionalInformation, cancelService, addSubscriber, purchaseService, SwitchProduct, SwitchProductEOP, revokeSwitchProductEOP, refillAccountByOffer, manualRenew, refillAccountByVoucher;

        /**
         * Checks if the given operation is permitted under the current license. This
         * static method verifies whether an operation is allowed by consulting the
         * license constraints. It is used to enforce feature-level access control.
         *
         * @param operation The name of the operation to check.
         * @return true if the operation is allowed; false otherwise.
         *
         * @AIGeneratedComment.
         */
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
     * Provides access to the singleton instance of the LicenseValidator. If no instance
     * exists, one is created and initialized. This method ensures that the same
     * LicenseValidator instance is used throughout the application.
     *
     * @return The singleton instance of the LicenseValidator.
     *
     * @AIGeneratedComment.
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
     * Constructor for LicenseValidator. Initializes the validator with default values and
     * sets up necessary state for subsequent license validation operations. This
     * constructor is private to enforce the singleton pattern, ensuring that only one
     * instance of LicenseValidator exists.
     *
     * @AIGeneratedComment.
     */
    private LicenseValidator()
    {
        Thread t = new Thread(this, "License Validator");
        reload();
        readDownwardCompatibilityMode();
        t.start();
    }


    /**
     * The core method that executes the license validation logic when the class is used
     * as a Runnable. This method is intended to be called periodically or when triggered
     * by specific events to ensure continuous license compliance. It checks the license
     * validity and performs necessary actions if the license is found to be invalid.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        logger.info("Scheduling license reload ");
        while (true)
        {
            try
            {
                long licensetime = getLicenseReqFreq();
                synchronized (this)
                {// AAA-777 : As a business user I should be able to configure AAA EMS
                 // to request license info from license server at a regular interval.
                    long licenseReqFreq = getLicenseReqFreq();
                    wait(licenseReqFreq * 1000);
                }
                reload();
                logger.info("Next scheduled license reload time is after " + licensetime + " seconds!");
            }
            catch (Throwable t)
            {
                logger.error("An error occurred during license reload", t);
            }
        }
    }


    /**
     * Reloads the license information from the source. This method is used to refresh the
     * license details in memory, typically after a change in the license file or
     * configuration. It ensures that the most up-to-date license information is used for
     * validation.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the maximum number of users allowed by the current license. This method
     * reads the license file or configuration and extracts the maximum user limit. If the
     * license details cannot be accessed or are invalid, a default value is returned.
     *
     * @return The maximum number of users permitted, or a default value if license is
     *         invalid.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Loads the license data from a local file. This method reads the license information
     * from a file stored locally on the system. It handles any file reading issues or
     * import exceptions that may occur during the loading process.
     *
     * @throws ImportException if there is a problem importing the license data.
     * @throws IOException if there is an I/O error while reading the license file.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Loads the license data from an external source. This method is responsible for
     * reading the license information from an external file or service. It throws a
     * generic Exception if the loading process encounters any issues.
     *
     * @throws Exception if the external license data cannot be loaded successfully.
     *
     * @AIGeneratedComment.
     */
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
     * Constructs the query to retrieve the count of users from the database. This method
     * generates the SQL query string that will be used to count the number of users
     * currently registered in the system's database.
     *
     * @return A String containing the SQL query to count users.
     *
     * @AIGeneratedComment.
     */
    private String getUsersCountQuery()
    {
        logger.trace("Compatibility Mode (Use for user count) : " + downwardCompatibilityMode);
        String usersQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.LICENSEVALIDATIONUSERCOUNT.GET_USER_COUNT");
        if (downwardCompatibilityMode == 1)
        {
            logger.trace("Count only active user because Compatibility Mode is 1.");
            usersQuery = SqlQueriesUtil.getInstance().getQuery("ADMIN.LICENSEVALIDATIONUSERCOUNT.GET_ACTIVE_USER_COUNT");
        }
        logger.trace("User count query : " + usersQuery);
        return usersQuery;
    }


    /**
     * Reads the system configuration to determine if downward compatibility mode is
     * enabled. This method checks the system settings to identify whether the system
     * should operate in a mode that is compatible with older versions of the software or
     * licensing schema.
     *
     * @AIGeneratedComment.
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
     * Retrieves the current count of active sessions. This method queries the system to
     * determine the number of active sessions currently in use, returning the count as a
     * long value.
     *
     * @return The number of active sessions as a long value.
     *
     * @AIGeneratedComment.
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
     * Validates the current license and returns a status code. This method is the entry
     * point for license validation. It orchestrates the validation process by calling
     * various internal methods to check different aspects of the license. It returns a
     * Long value that represents the result of the validation process.
     *
     * @return A Long value representing the result of the license validation.
     * @throws LicenseValidationException if the validation process fails.
     *
     * @AIGeneratedComment.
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
                        logger.error("Error occurred: " + e.getMessage());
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
     * Checks the validity of the current license and returns its status. This method
     * performs a series of checks on the license, including but not limited to, expiry
     * date and compliance with the license terms. It returns a Long value indicating the
     * license status or throws a LicenseValidationException if the license is invalid.
     *
     * @return The status of the license check as a Long value.
     * @throws LicenseValidationException if the license is not valid or the check cannot
     *             be performed.
     *
     * @AIGeneratedComment.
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


    /**
     * Validates the expiry date of the current license. This method checks if the current
     * date is beyond the expiry date of the license and throws a
     * LicenseValidationException if the license is expired.
     *
     * @throws LicenseValidationException if the current date is past the license expiry
     *             date.
     *
     * @AIGeneratedComment.
     */
    public void validateExpiryDate() throws LicenseValidationException
    {
        Instant currentTime = Instant.now();
        if (currentTime.isAfter(lastValidationTime.plusSeconds(getLicenseReqFreq())))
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
     * Retrieves the frequency at which the license requirements need to be checked. This
     * method reads the configuration or uses a default value to determine the frequency
     * for license checks, returning it as a long value representing the time in
     * milliseconds.
     *
     * @return The frequency in milliseconds at which the license requirements are to be
     *         checked.
     *
     * @AIGeneratedComment.
     */
    private long getLicenseReqFreq()
    {
        // maximum value is 1 day = 24hrs = 24*60*60 seconds = 86400 seconds. Minimum
        // value is 5 minutes = 5*60 seconds = 300 seconds.
        TreeMap<String, String> systemConfiguration = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "Periodic");
        Long licenseReqFreq = GetterUtil.getLong(systemConfiguration.get("LicenseReqFreq"), 86400L);
        licenseReqFreq = licenseReqFreq > 86400L ? 86400L : (licenseReqFreq < 300L ? 300L : licenseReqFreq);
        return licenseReqFreq;
    }


    /**
     * Validates the expiry date of the license in relation to the frequency of license
     * requirements. This method ensures that the license has not expired based on the
     * frequency at which the license needs to be checked. Throws a
     * LicenseValidationException if the validation fails.
     *
     * @throws LicenseValidationException if the license is expired or validation cannot
     *             be completed.
     *
     * @AIGeneratedComment.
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


    /**
     * Verifies if any operation is allowed after the license has expired. This method
     * throws a LicenseValidationException if no operations are permitted post license
     * expiry.
     * 
     * @throws LicenseValidationException if no operations are allowed after the license
     *             has expired.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if a certain operation is allowed after the license has expired. This method
     * returns a boolean indicating whether the specified operation can proceed despite
     * the license being expired.
     * 
     * @param operation The name of the operation to check.
     * @return true if the operation is allowed after license expiry, false otherwise.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates a date based on specific criteria. This private method computes a date
     * value that is used internally for various license-related operations.
     * 
     * @return The calculated Date object.
     *
     * @AIGeneratedComment.
     */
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
     * Determines the validity status of the license. This private method returns a
     * Validator object that can be used to check the overall validity of the license. It
     * may throw an exception if there is an issue determining the validity status.
     * 
     * @return A Validator object representing the validity status of the license.
     * @throws ValidatorException if there is an error in validation process.
     * @throws LicenseValidationException if the license is not valid.
     *
     * @AIGeneratedComment.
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
     * Validates a specific property of the license. This method checks if the given
     * license property meets the required validation criteria. It throws a
     * ValidatorException if the validation fails.
     * 
     * @param licenseProperty The license property to validate.
     * @return true if the property is valid, false otherwise.
     * @throws ValidatorException if the validation fails.
     *
     * @AIGeneratedComment.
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
     * Gets the License object representing the current license. This method returns a
     * License object that encapsulates the details of the current license.
     * 
     * @return The License object representing the current license.
     *
     * @AIGeneratedComment.
     */
    public License getLicenseObject()
    {
        return license_;
    }


    /**
     * Retrieves the external license data as a JSONObject. This method is used to obtain
     * the license data that is stored in an external system in JSON format.
     * 
     * @return A JSONObject representing the external license data.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getExternalLicenseObject()
    {
        return licenseobj;
    }


    /**
     * Obtains the current state of the license. This method returns a string representing
     * the state of the license, such as 'active', 'expired', or 'invalid'.
     * 
     * @return The current state of the license as a String.
     *
     * @AIGeneratedComment.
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
     * Fetches the value of a specific license property. Given a property name, this
     * method returns the corresponding value from the license information.
     * 
     * @param property The name of the license property to retrieve.
     * @return The value of the specified license property, or null if the property does
     *         not exist.
     *
     * @AIGeneratedComment.
     */
    public String getLicenseProperty(String property)
    {
        String value = GetterUtil.getString(license_.getProperty(property));
        return value.toUpperCase();
    }

    private static final Log logger = LogFactoryUtil.getLog(LicenseValidator.class);


    /**
     * Retrieves the expiration date of the license. This method returns the date when the
     * current license is set to expire.
     * 
     * @return The expiration date of the license.
     *
     * @AIGeneratedComment.
     */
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
                    logger.error("Error occurred: " + e.getMessage());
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