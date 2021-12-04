/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.license;

import net.padlocksoftware.padlock.license.LicenseTest;


// TODO: Auto-generated Javadoc
/**
 * This is the interface for LicenseConstants.
 */
public interface LicenseConstants
{

    /** The Constant MAX_AGENTS. */
    public static final String MAX_AGENTS = "maxAgents";
    
    /** The Constant MAX_AFFILIATES. */
    public static final String MAX_AFFILIATES = "maxAffiliates";
    
    /** The Constant MAX_INVENTORYTYPE. */
    public static final String MAX_INVENTORYTYPE = "maxInventoriesType";
    
    /** The Constant MAX_ACTIVEUSERS. */
    public static final String MAX_ACTIVEUSERS = "maxActiveUsers";
    
    /** The Constant NOTFOUND. */
    public static final LicenseTest NOTFOUND = new LicenseTest("net.padlocksoftware.notfound", "License Test",
            "License Found", "License Not Found - License file could not be found");
    
    /** The Constant ERROR_USERLIMIT. */
    public static final LicenseTest ERROR_USERLIMIT = new LicenseTest("net.padlocksoftware.userLimit",
            "License Property", "Valid Property", "License Invalid - Total active users exceeds the allowed Limit");
    
    /** The Constant ERROR_TOTALUSERLIMIT. */
    public static final LicenseTest ERROR_TOTALUSERLIMIT = new LicenseTest("net.padlocksoftware.userLimit",
            "License Property", "Valid Property", "License Invalid - Total users exceeds the allowed Limit");
    
    /** The Constant ERROR_AGENTLIMIT. */
    public static final LicenseTest ERROR_AGENTLIMIT = new LicenseTest("net.padlocksoftware.agentsLimit",
            "License Property", "Valid Property", "License Invalid - Total agents exceeds the allowed Limit");
    
    /** The Constant ERROR_INVENTORIESLIMIT. */
    public static final LicenseTest ERROR_INVENTORIESLIMIT = new LicenseTest("net.padlocksoftware.inventoriesLimit",
            "License Property", "Valid Property", "License Invalid - Total inventories exceeds the allowed Limit");
    
    /** The Constant ERROR_AFFILIATELIMIT. */
    public static final LicenseTest ERROR_AFFILIATELIMIT = new LicenseTest("net.padlocksoftware.affiliateLimit",
            "License Property", "Valid Property", "License Invalid - Total affiliates exceeds the allowed Limit");
}
