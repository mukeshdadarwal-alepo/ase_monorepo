package com.alepo.se.workflow.license;

import net.padlocksoftware.padlock.license.LicenseTest;


/**
 * The LicenseConstants interface defines a collection of constant values used for license
 * management. It serves as a central point of reference for various license-related keys
 * and values that are used across the application to ensure consistency and
 * maintainability.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface LicenseConstants
{

    public static final String MAX_AGENTS = "maxAgents";
    public static final String MAX_AFFILIATES = "maxAffiliates";
    public static final String MAX_INVENTORYTYPE = "maxInventoriesType";
    public static final String MAX_ACTIVEUSERS = "maxActiveUsers";
    public static final LicenseTest NOTFOUND = new LicenseTest("net.padlocksoftware.notfound", "License Test", "License Found",
            "License Not Found - License file could not be found");
    public static final LicenseTest ERROR_USERLIMIT = new LicenseTest("net.padlocksoftware.userLimit", "License Property", "Valid Property",
            "License Invalid - Total active users exceeds the allowed Limit");
    public static final LicenseTest ERROR_TOTALUSERLIMIT = new LicenseTest("net.padlocksoftware.userLimit", "License Property", "Valid Property",
            "License Invalid - Total users exceeds the allowed Limit");
    public static final LicenseTest ERROR_AGENTLIMIT = new LicenseTest("net.padlocksoftware.agentsLimit", "License Property", "Valid Property",
            "License Invalid - Total agents exceeds the allowed Limit");
    public static final LicenseTest ERROR_INVENTORIESLIMIT = new LicenseTest("net.padlocksoftware.inventoriesLimit", "License Property",
            "Valid Property", "License Invalid - Total inventories exceeds the allowed Limit");
    public static final LicenseTest ERROR_AFFILIATELIMIT = new LicenseTest("net.padlocksoftware.affiliateLimit", "License Property", "Valid Property",
            "License Invalid - Total affiliates exceeds the allowed Limit");
}
