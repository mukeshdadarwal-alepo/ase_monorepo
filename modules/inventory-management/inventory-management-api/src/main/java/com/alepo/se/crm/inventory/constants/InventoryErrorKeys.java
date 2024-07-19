package com.alepo.se.crm.inventory.constants;

import com.alepo.se.utils.constants.BasicErrorCodes;


/**
 * The InventoryErrorKeys interface extends the BasicErrorCodes to provide a set of error
 * keys specific to inventory operations.
 *
 * This interface defines constants representing error codes that can be used when dealing
 * with inventory related errors, such as stock shortages, item not found, or inventory
 * database access issues. Implementing classes can use these keys to standardize error
 * handling across the inventory management system.
 *
 * @AIGeneratedComment.
 */
public interface InventoryErrorKeys extends BasicErrorCodes
{

    public static final String KEY_INVENTORY_STATUS = "INVENTORY_STATUS";
    public static final String KEY_INVENTORY_STATE_ERROR = "INVENTORY_STATE_ERROR";
    public static final String KEY_INVENTORY_ASSOCIATED_WITH_AFFILIATED = "INVENTORY_ASSOCIATED";
    public static final String KEY_INVENTORY_TYPE_ASSOCIATED_WITH_INVENTORY = "INVENTORY_TYPE_ASSOCIATED_WITH_INVENTORY";
    public static final String KEY_INVENTORY_NOT_AVAILABLE = "INVENTORY_NOT_AVAILABLE";
    public static final String KEY_INVENTORY_TYPES_ASSOCIATED = "INVENTORY_TYPE_ASSOCIATED";
    public static final String KEY_NO_INVENTORY_TYPE_EXIST = "NO_INVENTORY_TYPE_EXIST";
    public static final String KEY_FAILED_TO_TRANSFER_INVENTORY = "FAILED_TO_TRANSFER_INVENTORY";
    public static final String KEY_FAILED_TO_INSERT_TRANSFER_ITEMS = "FAILED_TO_INSERT_TRANSFER_ITEMS";
    public static final String KEY_SUCCESSFULLY_TRANSFERED = "SUCCESSFULLY_TRANSFERED";
    public static final String KEY_FAILED_TO_CREATE_TRANSFER_NOTE = "FAILED_TO_CREATE_TRANSFER_NOTE";
    public static final String KEY_TRANSFER_NOTE_INDEX_NOT_PASSED = "TRANSFER_NOTE_INDEX_NOT_PASSED";
    public static final String KEY_TRANSFER_NOTE_NOT_FOUND = "TRANSFER_NOTE_NOT_FOUND";
    public static final String KEY_FAILED_TO_SEND_TRANSFER_NOTE = "FAILED_TO_SEND_TRANSFER_NOTE";
    public static final String KEY_STN_DEBIT_ACCOUNT_CONF_MISSING = "STN_DEBIT_ACCOUNT_CONF_MISSING";
    public static final String KEY_STN_DEBIT_INVENTORY_COLUMN_CONF_MISSING = "STN_DEBIT_INVENTORY_COLUMN_CONF_MISSING";
    public static final String KEY_CAN_NOT_TRANSFER_TO_SAME_AFFILIATE = "CAN_NOT_TRANSFER_TO_SAME_AFFILIATE";
    public static final String KEY_NOT_AFFILIATE_INVENTORY = "NOT_AFFILIATE_INVENTORY";
    public static final String KEY_ITEM_ADDED_TO_CART = "ITEM_ADDED_TO_CART";
    public static final String KEY_FAILED_TO_ADD_ITEM_TO_CART = "FAILED_TO_ADD_ITEM_TO_CART";
    public static final String KEY_FAILED_TO_DELETE_ITEM_FROM_CART = "FAILED_TO_DELETE_ITEM_FROM_CART";
    public static final String KEY_FAILED_TO_DELETE_CART = "FAILED_TO_DELETE_CART";
    public static final String KEY_NO_SUCH_SALES_ORDER = "NO_SUCH_SALES_ORDER";
    public static final String KEY_ITEM_WITH_SERIAL_NUMBER_ALREADY_EXIST = "ITEM_WITH_SERIAL_NUMBER_ALREADY_EXIST";
    public static final String KEY_FAILED_TO_PROCESS_SALES_RETURN = "FAILED_TO_PROCESS_SALES_RETURN";
    public static final String KEY_FAILED_TO_ACCEPT_TRANSFER = "FAILED_TO_ACCEPT_TRANSFER";
    public static final String KEY_FAILED_TO_REJECT_TRANSFER = "FAILED_TO_REJECT_TRANSFER";
    public static final String KEY_MSISDN_ISSUE = "MSISDN_ISSUE";
    public static final String KEY_INVENTORY_NOT_RESERVED = "INVENTORY_NOT_RESERVED";
    public static final String KEY_INVENTORY_NOT_RESERVED_FOR_SUBSCRIBER = "INVENTORY_NOT_RESERVED_FOR_SUBSCRIBER";
    public static final String KEY_INVENTORY_ACCEPTED_SUCCESSFULLY = "SUCCESSFULLY_ACCEPTED_REJECTED";
    public static final String KEY_INVENTORY_REJECTED_SUCCESSFULLY = "SUCCESSFULLY_ACCEPTED_REJECTED";
    public static final String KEY_FAILED_TO_CREATE_UPDATE_POLICY = "FAILED_TO_CREATE_UPDATE_POLICY";
    public static final String KEY_STOCKTRANSFERPOLICY_DEPENDENT_ENTITY = "StockTransferPolicy_DEPENDENT_ENTITY";
    public static final String KEY_DISPATCH_SALE_INSUFFICIENT_AMOUNT = "DISPATCH_SALE_INSUFFICIENT_AMOUNT";
    public static final String KEY_CAN_NOT_TRANSFER_OUTSIDE_HIERARCHY = "CAN_NOT_TRANSFER_OUTSIDE_HIERARCHY";
    public static final String KEY_TRANSFER_AIRTIME_NOT_FOUND = "TRANSFER_AIRTIME_NOT_FOUND";
    public static final String KEY_FAILED_TO_CREATE_AIRTIME_INVOICE = "FAILED_TO_CREATE_AIRTIME_INVOICE";
    public static final String KEY_AIRTIME_HISTORY_INDEX_NOT_PASSED = "AIRTIME_HISTORY_INDEX_NOT_PASSED";
    public static final String KEY_AIRTIME_TRANSFER_SAME_AFFILIATE = "AIRTIME_TRANSFER_SAME_AFFILIATE";
    public static final String CANNOT_TRANSFER_INVENTORY_ITEMS_WITH_DIFFERENT_AUTOACCEPT_VALUE = "CANNOT_TRANSFER_INVENTORY_ITEMS_WITH_DIFFERENT_AUTOACCEPT_VALUE";
    public static final String KEY_CAN_NOT_TRANSFER_EXTERNAL_TO_INTERNAL = "CAN_NOT_TRANSFER_EXTERNAL_TO_INTERNAL";
    public static final String KEY_CAN_NOT_TRANSFER_UPWARDS_IN_HIERARCHY = "CAN_NOT_TRANSFER_UPWARDS_IN_HIERARCHY";
    public static final String KEY_AIRTIME_REVERSAL_POLICY_NOT_SET = "AIRTIME_REVERSAL_POLICY_NOT_SET";
    public static final String KEY_AIRTIME_REVERSAL_TIME_EXCEEDED = "AIRTIME_REVERSAL_TIME_EXCEEDED";
    public static final String KEY_AIRTIME_REVERSAL_LIMIT_REACHED = "AIRTIME_REVERSAL_LIMIT_REACHED";
    public static final String KEY_AIRTIME_REVERSAL_INSUFFICIENT_AMOUNT = "AIRTIME_REVERSAL_INSUFFICIENT_AMOUNT";
    public static final String KEY_AIRTIME_REVERSE_INDEX_NOT_PASSED = "AIRTIME_REVERSAL_INDEX_NOT_PASSED";
    public static final String KEY_AIRTIME_REVERSE_NOT_FOUND = "AIRTIME_REVERSAL_NOT_FOUND";
    public static final String KEY_FAILED_TO_CREATE_AIRTIME_REVERSE_INVOICE = "FAILED_TO_CREATE_AIRTIME_REVERSAL_INVOICE";
}
