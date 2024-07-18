package com.alepo.se.crm.inventory.util;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


/**
 * The InventoryTransferTaskData class holds the data relevant to inventory transfer
 * tasks. It includes locks for managing concurrency, counters for success and failure
 * metrics, and a log list for recording task execution details. This class plays a
 * critical role in ensuring that inventory transfer operations are performed safely and
 * reliably in a multi-threaded environment.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InventoryTransferTaskData
{

    private long successCount = 0l, failedCount = 0l, noteIndex;
    private String transferTo;
    private Map<String, String> statusMap;
    /**
     * A lock to synchronize access to a counter that keeps track of successful inventory
     * transfer tasks. This lock is used when incrementing the success count to ensure
     * that the count is updated atomically and consistently across threads.
     *
     * @AIGeneratedComment.
     */
    private Lock successCountLock = new ReentrantLock();
    /**
     * A lock to synchronize access to a counter that keeps track of failed inventory
     * transfer tasks. This lock is used when incrementing the failure count to ensure
     * accuracy and prevent data races in a multi-threaded environment.
     *
     * @AIGeneratedComment.
     */
    private Lock failedCountLock = new ReentrantLock();
    /**
     * A lock to control the concurrent access to the log writers. This lock is used to
     * ensure that log entries are written in a thread-safe manner, avoiding conflicts
     * between multiple threads attempting to write logs simultaneously.
     *
     * @AIGeneratedComment.
     */
    private Lock logWriterLock = new ReentrantLock();
    /**
     * A lock to control the concurrent access to the inventory repository list. This lock
     * ensures that only one thread can modify the list at a time, preventing race
     * conditions and data corruption.
     *
     * @AIGeneratedComment.
     */
    private Lock InventoryRepositoryListLock = new ReentrantLock();
    /**
     * Holds a list of LogWriterVO objects that represent the logging information for
     * inventory transfer tasks. This list is used to accumulate log entries that will be
     * processed or written out by a separate logging mechanism.
     *
     * @AIGeneratedComment.
     */
    private List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
    private DelegateContext context;
    private final String InventoryitemInUse = "Inventory item is in use by the subscriber : ";
    private final String InventoryitemNotTransfer = "Inventory item can't be transfered : ";
    private final String InventoryitemInUseErrorDetail = "Inventory item is in use by the subscriber >> UserIndex : ";
    private final String InventoryitemNotTransferErrorDetail = "Inventory item is in status : ";
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private Map<Long, InventoryTransferData> InventoryTransferDataMap;
    private List<String> inventoryTypeIndexArray;
    private String[] discounts;
    private String[] discountType;
    private String[] taxTypeIndex;
    private boolean throwCustomException = false;
    /**
     * A list of InventoryRepository objects representing the old state of the inventory
     * before any transfer tasks.
     *
     * @AIGeneratedComment.
     */
    private List<InventoryRepository> Old_InventoryRepositoryList = new ArrayList<>();
<<<<<<< HEAD
    private boolean throwCustomException = false;
=======
>>>>>>> 4680f71c81e2bed66df0cb8eaf2038197553ee64
    /**
     * A mapping from an identifier to an integer representing the automatic acceptance
     * status for inventory transfers.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Integer> autoAcceptMap = new HashMap<String, Integer>();
    private int status = 5;
    private String errorMessageKey = StringPool.BLANK;


    /**
     * Constructor for InventoryTransferTaskData. Initializes a new instance of the task
     * data structure.
     *
     * @AIGeneratedComment.
     */
    public InventoryTransferTaskData()
    {
    }


    /**
     * Retrieves the count of successful inventory transfer attempts.
     *
     * @return The number of successful transfers.
     *
     * @AIGeneratedComment.
     */
    public long getSuccessCount()
    {
        return successCount;
    }


    /**
     * Updates the count of successful inventory transfer attempts.
     *
     * @param successCount The number of successful transfers to be recorded.
     *
     * @AIGeneratedComment.
     */
    public void setSuccessCount(long successCount)
    {
        this.successCount = successCount;
    }


    /**
     * Retrieves the count of failed inventory transfer attempts.
     *
     * @return The number of failed transfer attempts.
     *
     * @AIGeneratedComment.
     */
    public long getFailedCount()
    {
        return failedCount;
    }


    /**
     * Updates the count of failed inventory transfer attempts.
     *
     * @param failedCount The number of failed transfer attempts to be recorded.
     *
     * @AIGeneratedComment.
     */
    public void setFailedCount(long failedCount)
    {
        this.failedCount = failedCount;
    }


    /**
     * Retrieves the index of the note associated with the inventory transfer task.
     *
     * @return The index of the note.
     *
     * @AIGeneratedComment.
     */
    public long getNoteIndex()
    {
        return noteIndex;
    }


    /**
     * Sets the index of the note associated with the inventory transfer task.
     *
     * @param noteIndex The index of the note to be set.
     *
     * @AIGeneratedComment.
     */
    public void setNoteIndex(long noteIndex)
    {
        this.noteIndex = noteIndex;
    }


    /**
     * Retrieves the identifier of the target location or entity to which the inventory is
     * being transferred.
     *
     * @return The identifier of the transfer destination.
     *
     * @AIGeneratedComment.
     */
    public String getTransferTo()
    {
        return transferTo;
    }


    /**
     * Sets the destination to which data is to be transferred. This method defines the
     * target location or entity to which the data should be sent or moved.
     *
     * @param transferTo The identifier representing the destination for data transfer.
     *
     * @AIGeneratedComment.
     */
    public void setTransferTo(String transferTo)
    {
        this.transferTo = transferTo;
    }


    /**
     * Retrieves the current map that stores status information. This map contains
     * key-value pairs where the key is an identifier and the value is the corresponding
     * status.
     *
     * @return The current map holding status information.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getStatusMap()
    {
        return statusMap;
    }


    /**
     * Updates the map that holds status information with a new map. This method allows
     * for the replacement of the current status information with updated values.
     *
     * @param statusMap The new map containing status information to replace the existing
     *            one.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMap(Map<String, String> statusMap)
    {
        this.statusMap = statusMap;
    }


    /**
     * Retrieves the lock object for synchronizing access to the counter for successful
     * operations. This lock provides thread safety for incrementing the success count
     * when multiple threads are involved.
     *
     * @return The Lock object used for protecting the success count.
     *
     * @AIGeneratedComment.
     */
    public Lock getSuccessCountLock()
    {
        return successCountLock;
    }


    /**
     * Sets the lock object used for synchronizing access to the counter for successful
     * operations. Utilizing this lock ensures that increments to the success count are
     * performed in a thread-safe manner.
     *
     * @param successCountLock The Lock object to be used for synchronizing access to the
     *            success count.
     *
     * @AIGeneratedComment.
     */
    public void setSuccessCountLock(Lock successCountLock)
    {
        this.successCountLock = new ReentrantLock();
    }


    /**
     * Retrieves the lock object for synchronizing access to the counter for failed
     * operations. This lock is used to guarantee the atomicity of updates to the failure
     * count in a multithreaded environment.
     *
     * @return The Lock object associated with the failure count.
     *
     * @AIGeneratedComment.
     */
    public Lock getFailedCountLock()
    {
        return failedCountLock;
    }


    /**
     * Assigns the lock object used for synchronizing access to the counter for failed
     * operations. This lock ensures that updates to the failure count are atomic and
     * thread-safe.
     *
     * @param failedCountLock The Lock object to be used for protecting access to the
     *            failure count.
     *
     * @AIGeneratedComment.
     */
    public void setFailedCountLock(Lock failedCountLock)
    {
        this.failedCountLock = failedCountLock;
    }


    /**
     * Retrieves the lock object for synchronizing write operations to the log. This lock
     * is utilized to maintain the integrity of log entries when multiple threads attempt
     * to write to the log concurrently.
     *
     * @return The Lock object used for synchronizing log write operations.
     *
     * @AIGeneratedComment.
     */
    public Lock getLogWriterLock()
    {
        return logWriterLock;
    }


    /**
     * Sets the lock object used for synchronizing write operations to the log. This lock
     * helps to prevent concurrent write conflicts and ensures that log entries are
     * written in a thread-safe manner.
     *
     * @param logWriterLock The Lock object to be used for log writing synchronization.
     *
     * @AIGeneratedComment.
     */
    public void setLogWriterLock(Lock logWriterLock)
    {
        this.logWriterLock = logWriterLock;
    }


    /**
     * Retrieves the lock object for synchronizing access to the inventory repository
     * list. This lock is used to ensure thread-safe operations when multiple threads are
     * accessing or modifying the inventory repository list.
     *
     * @return The Lock object associated with the inventory repository list.
     *
     * @AIGeneratedComment.
     */
    public Lock getInventoryRepositoryListLock()
    {
        return InventoryRepositoryListLock;
    }


    /**
     * Sets the lock mechanism for the inventory repository list. This method is used to
     * define a locking mechanism that controls access to the inventory repository list,
     * ensuring thread-safe operations when multiple threads may be interacting with the
     * inventory data.
     *
     * @param inventoryRepositoryListLock A Lock object used to control access to the
     *            inventory repository list.
     *
     * @AIGeneratedComment.
     */
    public void setInventoryRepositoryListLock(Lock inventoryRepositoryListLock)
    {
        InventoryRepositoryListLock = inventoryRepositoryListLock;
    }


    /**
     * Retrieves the list of LogWriterVO objects used for logging. This method is used to
     * access the collection of LogWriterVO instances that have been set for recording
     * logging information. It allows for retrieval and processing of log entries captured
     * by the system.
     *
     * @return A List of LogWriterVO objects representing the logs to be written.
     *
     * @AIGeneratedComment.
     */
    public List<LogWriterVO> getListLogWriterVO()
    {
        return listLogWriterVO;
    }


    /**
     * Sets the list of LogWriterVO objects for logging purposes. This method is used to
     * define a collection of LogWriterVO instances that will be used to record logging
     * information. The LogWriterVO objects contain details of the logs to be written,
     * including the log level, message, and additional data.
     *
     * @param listLogWriterVO A List of LogWriterVO objects to be used for logging.
     *
     * @AIGeneratedComment.
     */
    public void setListLogWriterVO(List<LogWriterVO> listLogWriterVO)
    {
        this.listLogWriterVO = listLogWriterVO;
    }


    /**
     * Retrieves the delegate context associated with the current operation. This method
     * is used to obtain the context in which the current delegate operation is executed.
     * The returned context will contain essential information needed for the operation
     * such as user session data and environmental settings.
     *
     * @return The DelegateContext object representing the operational context.
     *
     * @AIGeneratedComment.
     */
    public DelegateContext getContext()
    {
        return context;
    }


    /**
     * Sets the delegate context for the current operation. This method is used to define
     * the context in which the current delegate operation is executed. The context
     * typically contains information such as user session data, environmental settings,
     * and other relevant data required for performing the operation.
     *
     * @param context The DelegateContext object representing the context for the
     *            operation.
     *
     * @AIGeneratedComment.
     */
    public void setContext(DelegateContext context)
    {
        this.context = context;
    }


    /**
     * Retrieves the map containing inventory transfer data keyed by unique identifiers.
     * This method is used to access the data for inventory transfer operations, allowing
     * retrieval and manipulation of transfer records based on their unique identifiers.
     *
     * @return A Map with Long keys and InventoryTransferData values representing the
     *         inventory transfer data.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, InventoryTransferData> getInventoryTransferDataMap()
    {
        return InventoryTransferDataMap;
    }


    /**
     * Sets the map containing inventory transfer data keyed by a unique identifier. This
     * method is designed to store the data required for inventory transfer operations,
     * with each entry in the map representing a different transfer record. The keys are
     * unique identifiers that can be used to retrieve specific transfer data.
     *
     * @param inventoryTransferDataMap A Map with Long keys representing unique
     *            identifiers and InventoryTransferData values representing the transfer
     *            data.
     *
     * @AIGeneratedComment.
     */
    public void setInventoryTransferDataMap(Map<Long, InventoryTransferData> inventoryTransferDataMap)
    {
        InventoryTransferDataMap = inventoryTransferDataMap;
    }


    /**
     * Retrieves the inventory type index array associated with the current context. This
     * method is used to obtain the list of inventory type identifiers that have been set,
     * allowing for operations such as filtering or categorizing inventory items based on
     * their type.
     *
     * @return A List of Strings representing the inventory type identifiers.
     *
     * @AIGeneratedComment.
     */
    public List<String> getInventoryTypeIndexArray()
    {
        return inventoryTypeIndexArray;
    }


    /**
     * Sets the inventory type index array for the current context. This method is used to
     * define a list of inventory type identifiers that categorize the inventory according
     * to types or indexes. It is typically used to facilitate the management and
     * retrieval of inventory items based on their type.
     *
     * @param inventoryTypeIndexArray A List of Strings representing the inventory type
     *            identifiers.
     *
     * @AIGeneratedComment.
     */
    public void setInventoryTypeIndexArray(List<String> inventoryTypeIndexArray)
    {
        this.inventoryTypeIndexArray = inventoryTypeIndexArray;
    }


    /**
     * Retrieves an array of discount identifiers applicable to the current context. This
     * method is used to fetch all discount strings that may be applied to an order or a
     * set of products. The discounts are represented as an array of String identifiers,
     * which can be used to look up detailed discount information or calculate the total
     * discount amounts.
     *
     * @return An array of String identifiers representing the applicable discounts.
     *
     * @AIGeneratedComment.
     */
    public String[] getDiscounts()
    {
        return discounts;
    }


    /**
     * Sets the array of discounts, which may represent specific discount values or codes
     * used in pricing calculations.
     *
     * @param discounts An array of strings representing the discounts.
     *
     * @AIGeneratedComment.
     */
    public void setDiscounts(String[] discounts)
    {
        this.discounts = discounts;
    }


    /**
     * Retrieves the array of discount types, which can be used to identify the type of
     * discount being applied in various transactions.
     *
     * @return An array of strings representing the different types of discounts.
     *
     * @AIGeneratedComment.
     */
    public String[] getDiscountType()
    {
        return discountType;
    }


    /**
     * Sets the array of discount types, which may be referenced when applying discounts
     * to transactions.
     *
     * @param discountType An array of strings representing the different types of
     *            discounts.
     *
     * @AIGeneratedComment.
     */
    public void setDiscountType(String[] discountType)
    {
        this.discountType = discountType;
    }


    /**
     * Retrieves the index array for tax types, which can be used to access tax type
     * identifiers.
     *
     * @return An array of strings representing the tax type identifiers.
     *
     * @AIGeneratedComment.
     */
    public String[] getTaxTypeIndex()
    {
        return taxTypeIndex;
    }


    /**
     * Sets the index array for tax types, which may be used to map tax types to their
     * respective identifiers in other parts of the system.
     *
     * @param taxTypeIndex An array of strings representing the tax type identifiers.
     *
     * @AIGeneratedComment.
     */
    public void setTaxTypeIndex(String[] taxTypeIndex)
    {
        this.taxTypeIndex = taxTypeIndex;
    }


    /**
     * Checks if the system is configured to throw custom exceptions during certain
     * operations.
     *
     * @return A boolean value indicating whether custom exceptions are configured to be
     *         thrown.
     *
     * @AIGeneratedComment.
     */
    public boolean isThrowCustomException()
    {
        return throwCustomException;
    }


    /**
     * Configures the behavior of whether to throw a custom exception during certain
     * operations. Setting this to true enables the throwing of custom exceptions, while
     * setting it to false disables it.
     *
     * @param throwCustomException A boolean flag indicating whether to throw custom
     *            exceptions or not.
     *
     * @AIGeneratedComment.
     */
    public void setThrowCustomException(boolean throwCustomException)
    {
        this.throwCustomException = throwCustomException;
    }


    /**
     * Gets the list of old inventory repositories. This list may contain inventory
     * repositories that are no longer in active use but are kept for reference.
     *
     * @return A list of InventoryRepository objects representing the old inventory.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getOld_InventoryRepositoryList()
    {
        return Old_InventoryRepositoryList;
    }


    /**
     * Sets the list of old inventory repositories. This list may be used to track
     * inventory repositories that have been replaced or deprecated.
     *
     * @param old_InventoryRepositoryList A list of InventoryRepository objects
     *            representing the old inventory.
     *
     * @AIGeneratedComment.
     */
    public void setOld_InventoryRepositoryList(List<InventoryRepository> old_InventoryRepositoryList)
    {
        Old_InventoryRepositoryList = old_InventoryRepositoryList;
    }


    /**
     * Retrieves a map of auto-accept settings where the key is a string identifier for
     * the setting and the value is an integer representing the state of the setting
     * (e.g., enabled/disabled).
     *
     * @return A Map representing the auto-accept settings and their corresponding integer
     *         states.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Integer> getAutoAcceptMap()
    {
        return autoAcceptMap;
    }


    /**
     * Sets the map containing auto-acceptance rules for inventory items. This map is used
     * to automatically accept certain conditions during processing.
     *
     * @param autoAcceptMap A map with keys representing conditions and values
     *            representing acceptance rules.
     *
     * @AIGeneratedComment.
     */
    public void setAutoAcceptMap(Map<String, Integer> autoAcceptMap)
    {
        this.autoAcceptMap = autoAcceptMap;
    }


    /**
     * Retrieves the status code of the current operation. This status can indicate the
     * outcome of the operation and can be used for control flow in the application.
     *
     * @return The integer code representing the status of the operation.
     *
     * @AIGeneratedComment.
     */
    public int getStatus()
    {
        return status;
    }


    /**
     * Sets the status code for the current operation. This status can be used to
     * determine the result of an operation such as success, failure, or validation error.
     *
     * @param status The integer code representing the status of the operation.
     *
     * @AIGeneratedComment.
     */
    public void setStatus(int status)
    {
        this.status = status;
    }


    /**
     * Retrieves the key for the error message used in localization. This key can be used
     * to fetch the appropriate localized error message from a resource bundle.
     *
     * @return The key representing the error message in the resource bundle.
     *
     * @AIGeneratedComment.
     */
    public String getErrorMessageKey()
    {
        return errorMessageKey;
    }


    /**
     * Sets the key for the error message to be used in localization. This key is used to
     * retrieve the localized error message for display to the user.
     *
     * @param errorMessageKey The key representing the error message in the resource
     *            bundle.
     *
     * @AIGeneratedComment.
     */
    public void setErrorMessageKey(String errorMessageKey)
    {
        this.errorMessageKey = errorMessageKey;
    }


    /**
     * Gets the error message for inventory items that are currently being used. This
     * message is used to notify the user when an inventory item is unavailable due to
     * current use.
     *
     * @return A string containing the error message for inventory items in use.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryitemInUse()
    {
        return InventoryitemInUse;
    }


    /**
     * Gets the error message for inventory items that are not eligible for transfer. This
     * message is used to notify the user when a transfer request cannot be completed.
     *
     * @return A string containing the error message for non-transferable inventory items.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryitemNotTransfer()
    {
        return InventoryitemNotTransfer;
    }


    /**
     * Gets the detailed error message for inventory items that are currently in use. This
     * message is used to inform the user about the specifics of the usage error.
     *
     * @return A string containing the detailed error message for inventory items in use.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryitemInUseErrorDetail()
    {
        return InventoryitemInUseErrorDetail;
    }


    /**
     * Gets the detailed error message for inventory items that could not be transferred.
     * This message is used to inform the user about the specifics of the transfer error.
     *
     * @return A string containing the detailed error message for non-transferable
     *         inventory items.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryitemNotTransferErrorDetail()
    {
        return InventoryitemNotTransferErrorDetail;
    }


    /**
     * Retrieves the logger instance associated with this class. The logger is used to
     * output debug, info, or error messages.
     *
     * @return The logger instance for logging purpose.
     *
     * @AIGeneratedComment.
     */
    public Log getLogger_()
    {
        return logger_;
    }
}
