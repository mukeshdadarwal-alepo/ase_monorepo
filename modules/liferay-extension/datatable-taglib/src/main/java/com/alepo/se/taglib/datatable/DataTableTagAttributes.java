package com.alepo.se.taglib.datatable;

import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import javax.servlet.jsp.tagext.BodyTagSupport;

import org.apache.commons.lang.StringUtils;


/**
 * Represents the attributes and behaviors of a data table tag in a JSP page.
 *
 * This class serves as a container for various attributes related to a data table, such
 * as column definitions, sorting configurations, and custom rendering functions. It
 * extends BodyTagSupport to facilitate its use as a custom JSP tag, providing additional
 * functionality for rendering complex data structures in a tabular format on web pages.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataTableTagAttributes extends BodyTagSupport
{

    private static final long serialVersionUID = 1L;
    /**
     * Maps column identifiers to their corresponding data values in a data table. This
     * ordered map ensures that the data for each column is stored and retrieved in a
     * consistent manner, preserving the order of insertion which is important for display
     * purposes.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> columnDataMap = new LinkedHashMap<String, String>();
    protected transient ServiceContext serviceContext;
    /**
     * Identifies columns that are hidden from view in the data table. This set contains
     * the names of columns that should not be displayed to the user, allowing for the
     * customization of the visible data table interface.
     *
     * @AIGeneratedComment.
     */
    protected Set<String> hiddenColumns = new HashSet<String>();
    /**
     * Keeps track of columns that are sorted in the data table. This set is used to
     * maintain the state of column sorting, identifying which columns are currently
     * sorted and the order in which they are sorted.
     *
     * @AIGeneratedComment.
     */
    protected Set<String> sortedColumns = new HashSet<String>();
    /**
     * Contains JavaScript rendering functions for data table columns. This map holds
     * JavaScript functions that are responsible for rendering the content of each column
     * in the data table, allowing for dynamic and custom presentation of data.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> fnRenderFunctions = new HashMap<String, String>();
    /**
     * Maps search criteria to corresponding data table columns. This map is used to
     * define the search criteria for each column, such as matching patterns or specific
     * conditions, to filter the data table results accordingly.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> searchColumnCriterias = new HashMap<String, String>();
    /**
     * Contains preset values for search fields in a data table. This map is utilized to
     * pre-populate search fields with default values, which can be used for filtering
     * data in the table based on predefined criteria.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> searchColumnValues = new HashMap<String, String>();
    /**
     * Holds HTML templates for search fields in a data table. This map is used to store
     * and retrieve custom HTML markup for search fields associated with each column in
     * the data table, allowing for a customizable search interface.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> searchFieldHTML = new HashMap<String, String>();
    protected String actionHTML;
    protected String deleteParameters;
    protected String dataTableAdditionalJs;
    protected String fnServerDataAdditionalJS;
    /**
     * Stores JavaScript functions for row grouping customization in a data table. This
     * map holds the JavaScript snippets that can be used to control how rows are grouped
     * together based on certain criteria or data values.
     *
     * @AIGeneratedComment.
     */
    protected Map<String, String> rowGroupingJS = new HashMap<String, String>();
    protected String defaultDateSetText = "";
    protected String bProcessing = "true";
    protected String bServerSide = "true";
    protected String sAjaxSource;
    protected String sAjaxSourceInternal;
    protected String sPaginationType = "numbers";
    protected String sDom = "<\"alptabletop\"lB>r<\"alptablewrapper\"t>ip<\"alptablebottom\">";
    protected String bAutoWidth = "false";
    protected String aaSorting;
    protected String processorClass = SQLTableAjaxProcessor.class.getName();
    protected String datatableColumns;
    protected String queryId;
    protected String searchColumns;
    protected String tableIdentifier;
    protected String strutsPath;
    protected String addVisible = "true";
    protected String deleteVisible = "true";
    protected String searchVisible = "true";
    protected String addCMD = "form";
    protected String deleteCMD = "delete";
    protected String updateCMD = "edit";
    protected String entityClass;
    protected String languageKeyPrefix;
    protected String hiddenColumnsIndex;
    protected String sortedColumnIndex;
    protected boolean sTaglibTable = true;
    protected int searchColumnCount = 3;
    protected String beforecallbackfunction;
    protected String afterCallBackFunction;
    protected String initCallBackFunction;
    protected String pushVariables;
    protected String defaultDate;
    protected String dataColumnToAddDefaultDateSearch;
    protected boolean addUpdateWithPopup = true;
    protected boolean showUpdateLink = false;
    protected boolean autoAlignDates = true;
    protected User user;
    protected String enableImportExport = null;
    protected String addMvcPath = null;
    protected String updateMvcPath = null;
    protected String linkColumnIndex = "1";
    private String usePostMethod = "false";
    private String dateRangeRestriction = StringPool.BLANK;
    private String deleteKeyColumnIndex = "0";
    private String popupWidthHeight = "450,630";
    private boolean externalSearchEnabled = false;
    private boolean showSearchColumnPreferences = true;
    protected boolean showListCard = true;


    /**
     * Retrieves the unique identifier for the data table. This method returns the
     * identifier that has been assigned to the table. If no identifier has been set, it
     * may return a default value or null.
     *
     * @return The unique identifier for the table as a string.
     *
     * @AIGeneratedComment.
     */
    public String getTableIdentifier()
    {
        return tableIdentifier;
    }


    /**
     * Sets the unique identifier for the data table. This method assigns a unique
     * identifier to the table which can be used to distinguish it from other tables,
     * especially when storing or retrieving configuration settings.
     *
     * @param tableIdentifier The unique identifier to be assigned to the table.
     *
     * @AIGeneratedComment.
     */
    public void setTableIdentifier(String tableIdentifier)
    {
        this.tableIdentifier = tableIdentifier;
    }

    /**
     * Checks if the list card view is set to be shown.
     *
     * @return True if the list card view should be shown, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isShowListCard() {
        return showListCard;
    }

    /**
     * Sets the visibility of the list card view.
     *
     * @param showListCard A boolean flag indicating whether the list card view should be shown.
     *
     * @AIGeneratedComment.
     */
    public void setShowListCard(boolean showListCard) {
        this.showListCard = showListCard;
    }


    /**
     * Gets the current processing indicator flag of the data table. This method returns
     * the string that represents whether the processing indicator is enabled. It may
     * return 'true', 'false', or a default value if the flag has not been explicitly set.
     *
     * @return The processing indicator flag as a string.
     *
     * @AIGeneratedComment.
     */
    public String getbProcessing()
    {
        return bProcessing;
    }


    /**
     * Sets the processing indicator flag for the data table. When enabled, this flag
     * indicates that some processing is occurring on the data table, and it may be used
     * to display a loading indicator to the user. The input is expected to be a string
     * that represents a boolean value.
     *
     * @param bProcessing The string that represents the boolean flag to enable or disable
     *            the processing indicator.
     *
     * @AIGeneratedComment.
     */
    public void setbProcessing(String bProcessing)
    {
        this.bProcessing = bProcessing;
    }


    /**
     * Gets the current server-side processing flag of the data table. This method returns
     * the string that represents the current state of server-side processing. It may
     * return 'true', 'false', or a default value if the flag has not been explicitly set.
     *
     * @return The server-side processing flag as a string.
     *
     * @AIGeneratedComment.
     */
    public String getbServerSide()
    {
        return bServerSide;
    }


    /**
     * Sets the server-side processing flag for the data table. This method enables or
     * disables server-side processing mode for the table. The input is expected to be a
     * string that represents a boolean value.
     *
     * @param bServerSide The string that represents the boolean flag to enable or disable
     *            server-side processing.
     *
     * @AIGeneratedComment.
     */
    public void setbServerSide(String bServerSide)
    {
        this.bServerSide = bServerSide;
    }


    /**
     * Gets the current AJAX data source URL of the data table. This method returns the
     * URL that has been set as the AJAX data source for the table. If no URL has been
     * set, it may return a default value or null.
     *
     * @return The AJAX data source URL as a string.
     *
     * @AIGeneratedComment.
     */
    public String getsAjaxSource()
    {
        return sAjaxSource;
    }


    /**
     * Sets the AJAX data source URL for the data table. This method defines the endpoint
     * from which the table should fetch its data asynchronously. The URL provided should
     * return data in a format compatible with the table's requirements.
     *
     * @param sAjaxSource The URL to set as the data source for AJAX calls.
     *
     * @AIGeneratedComment.
     */
    public void setsAjaxSource(String sAjaxSource)
    {
        this.sAjaxSource = sAjaxSource;
    }


    /**
     * Retrieves the current pagination type of the data table. This method returns the
     * string representation of the pagination style that has been set for the table. If
     * no pagination type has been set, it may return a default value or null.
     *
     * @return The current pagination type as a string.
     *
     * @AIGeneratedComment.
     */
    public String getsPaginationType()
    {
        return sPaginationType;
    }


    /**
     * Sets the pagination type for the data table. This method assigns the pagination
     * style that will be used when displaying the table data. The pagination type is a
     * string that should match one of the predefined styles in the system.
     *
     * @param sPaginationType The pagination style to be set.
     *
     * @AIGeneratedComment.
     */
    public void setsPaginationType(String sPaginationType)
    {
        this.sPaginationType = sPaginationType;
    }


    /**
     * Retrieves the current DOM positioning for table controls. This method returns the
     * DOM positioning string that defines the layout of table controls. The return value
     * follows the DataTables DOM positioning syntax.
     *
     * @return The current DOM positioning string.
     *
     * @AIGeneratedComment.
     */
    public String getsDom()
    {
        return sDom;
    }


    /**
     * Sets the DOM positioning for table controls. This method defines the placement of
     * various table elements such as pagination controls and filtering input. The
     * parameter should be a string that follows the DataTables DOM positioning syntax.
     *
     * @param sDom The DOM positioning string.
     *
     * @AIGeneratedComment.
     */
    public void setsDom(String sDom)
    {
        this.sDom = sDom;
    }


    /**
     * Gets the current state of the auto width feature for table columns. This method
     * returns the state of the auto width feature as a string. The return value is 'true'
     * or 'false' indicating whether auto width is enabled.
     *
     * @return The string indicating the state of auto width feature.
     *
     * @AIGeneratedComment.
     */
    public String getbAutoWidth()
    {
        return bAutoWidth;
    }


    /**
     * Sets the auto width feature state for table columns. This method allows enabling or
     * disabling the automatic width calculation for table columns. The input is a string
     * that should be 'true' or 'false' to indicate the desired state.
     *
     * @param bAutoWidth The string indicating whether to enable or disable auto width.
     *
     * @AIGeneratedComment.
     */
    public void setbAutoWidth(String bAutoWidth)
    {
        this.bAutoWidth = bAutoWidth;
    }


    /**
     * Retrieves the current sorting configuration for a table. This method returns the
     * string that represents the initial sorting state of a table as previously set. The
     * return value should match the expected sorting configuration syntax.
     *
     * @return The current sorting configuration string.
     *
     * @AIGeneratedComment.
     */
    public String getAaSorting()
    {
        return aaSorting;
    }


    /**
     * Checks if the import/export feature is enabled. This method returns the current
     * state of the import/export feature as a string. The return value is typically
     * 'true' or 'false' indicating if the feature is enabled.
     *
     * @return The string indicating whether import/export is enabled.
     *
     * @AIGeneratedComment.
     */
    public String getEnableImportExport()
    {
        return enableImportExport;
    }


    /**
     * Enables or disables the import/export feature. This method sets the flag that
     * determines whether the import/export functionality is available. The string
     * parameter should typically be 'true' or 'false' to indicate the state.
     *
     * @param enableImportExport The string indicating whether to enable or disable
     *            import/export.
     *
     * @AIGeneratedComment.
     */
    public void setEnableImportExport(String enableImportExport)
    {
        this.enableImportExport = enableImportExport;
    }


    /**
     * Sets the sorting configuration for a table. This method accepts a string that
     * defines the initial sorting state of a table. The format of the string should match
     * the expected sorting configuration syntax.
     *
     * @param aaSorting The sorting configuration string.
     *
     * @AIGeneratedComment.
     */
    public void setAaSorting(String aaSorting)
    {
        this.aaSorting = aaSorting;
    }


    /**
     * Retrieves the class name of the processor. This method returns the name of the
     * processor class that has been set to handle tasks. The class name is expected to be
     * fully qualified to allow for instantiation.
     *
     * @return The fully qualified class name of the processor.
     *
     * @AIGeneratedComment.
     */
    public String getProcessorClass()
    {
        return processorClass;
    }


    /**
     * Sets the class name of the processor. This method is used to dynamically define the
     * processor class that will handle specific tasks. The class name should be a fully
     * qualified name that can be instantiated at runtime.
     *
     * @param processorClass The fully qualified class name of the processor.
     *
     * @AIGeneratedComment.
     */
    public void setProcessorClass(String processorClass)
    {
        this.processorClass = processorClass;
    }


    /**
     * Retrieves the current column configuration of a data table. This method returns a
     * string representing the columns that are displayed in the data table, including
     * their properties such as order, visibility, and formatting.
     *
     * @return A string representing the data table's column configuration.
     *
     * @AIGeneratedComment.
     */
    public String getDatatableColumns()
    {
        return datatableColumns.replaceAll("[\\n\\r\\t]", StringPool.BLANK);
    }


    /**
     * Sets the column configuration for a data table. This method defines which columns
     * are to be displayed in the data table and their properties, such as order,
     * visibility, and formatting.
     *
     * @param datatableColumns A string representing the column configuration, often in a
     *            JSON-like format or delimited string.
     *
     * @AIGeneratedComment.
     */
    public void setDatatableColumns(String datatableColumns)
    {
        this.datatableColumns = datatableColumns;
    }


    /**
     * Retrieves the query identifier associated with the current context. This method
     * returns the query ID that can be used to execute database queries or access
     * predefined queries within the system.
     *
     * @return The query identifier as a string.
     *
     * @AIGeneratedComment.
     */
    public String getQueryId()
    {
        return queryId;
    }


    /**
     * Assigns a query identifier to the current context. This method is used to set a
     * specific query ID which can be used to execute database queries or retrieve
     * predefined queries from a configuration.
     *
     * @param queryId The identifier for the query to be set.
     *
     * @AIGeneratedComment.
     */
    public void setQueryId(String queryId)
    {
        this.queryId = queryId;
    }


    /**
     * Retrieves the configuration of searchable columns in a data table. This method
     * returns the currently set searchable columns, which determines what columns are
     * included when performing search operations in a table.
     *
     * @return A string containing the searchable columns, typically delimited by a
     *         character such as a comma.
     *
     * @AIGeneratedComment.
     */
    public String getSearchColumns()
    {
        return GetterUtil.getString(searchColumns).replaceAll("[\\n\\r\\t\\s]", "");
    }


    /**
     * Configures the columns that are searchable in a data table. This method defines
     * which columns should be included in search operations when filtering the data
     * displayed in a table.
     *
     * @param searchColumns A string containing the columns to be searchable, typically
     *            delimited by a character such as a comma.
     *
     * @AIGeneratedComment.
     */
    public void setSearchColumns(String searchColumns)
    {
        this.searchColumns = searchColumns;
    }


    /**
     * Sets the Struts framework path for this action or form. This method is used to
     * define the mapping of a request to a particular Struts action, which determines the
     * flow of control in a Struts application.
     *
     * @param strutsPath The Struts path to set.
     *
     * @AIGeneratedComment.
     */
    public void setStrutsPath(String strutsPath)
    {
        this.strutsPath = strutsPath;
    }


    /**
     * Obtains the Struts framework path that corresponds to this action or form. This
     * method is typically used to resolve the mapping of a request to a specific Struts
     * action.
     *
     * @return The Struts path as a string.
     *
     * @AIGeneratedComment.
     */
    public String getStrutsPath()
    {
        return strutsPath;
    }


    /**
     * Sets the visibility status of the 'add' functionality within a user interface. This
     * method allows enabling or disabling the visibility of the 'add' option for users,
     * which can be used to control access to creation features.
     *
     * @param addVisible A string representing the desired visibility status, typically
     *            'visible' or 'hidden'.
     *
     * @AIGeneratedComment.
     */
    public void setAddVisible(String addVisible)
    {
        this.addVisible = addVisible;
    }


    /**
     * Retrieves the visibility status of the 'add' functionality within a user interface.
     * This method checks if the 'add' option should be visible to the user based on their
     * permissions or the system's state.
     *
     * @return A string representing the visibility status, typically 'visible' or
     *         'hidden'.
     *
     * @AIGeneratedComment.
     */
    public String getAddVisible()
    {
        return addVisible;
    }


    /**
     * Retrieves the mapping between column names and their corresponding data values for
     * the entity. This map is essential for constructing SQL queries dynamically based on
     * the entity's properties.
     *
     * @return A map containing column names as keys and their corresponding data values
     *         as values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getColumnDataMap()
    {
        return columnDataMap;
    }


    /**
     * Sets the mapping between column names and their corresponding data values for the
     * entity. This map is used to dynamically construct SQL queries based on the entity's
     * properties.
     *
     * @param columnDataMap A map containing column names as keys and their corresponding
     *            data values as values.
     *
     * @AIGeneratedComment.
     */
    public void setColumnDataMap(Map<String, String> columnDataMap)
    {
        this.columnDataMap = columnDataMap;
    }


    /**
     * Retrieves the add command string that is used for adding new entities to the
     * database. This command is a pre-defined SQL statement used to insert new data.
     *
     * @return The SQL add command as a String.
     *
     * @AIGeneratedComment.
     */
    public String getAddCMD()
    {
        return addCMD;
    }


    /**
     * Assigns the add command string used for inserting new entities into the database.
     * This command should be a valid SQL statement that is executed to add new records.
     *
     * @param addCMD The SQL add command as a String.
     *
     * @AIGeneratedComment.
     */
    public void setAddCMD(String addCMD)
    {
        this.addCMD = addCMD;
    }


    /**
     * Retrieves the delete command string that is used for removing entities from the
     * database. This command is a pre-defined SQL statement that facilitates the delete
     * operation.
     *
     * @return The SQL delete command as a String.
     *
     * @AIGeneratedComment.
     */
    public String getDeleteCMD()
    {
        return deleteCMD;
    }


    /**
     * Sets the delete command string used to remove entities from the database. This
     * command should be a valid SQL statement that is executed to delete records.
     *
     * @param deleteCMD The SQL delete command as a String.
     *
     * @AIGeneratedComment.
     */
    public void setDeleteCMD(String deleteCMD)
    {
        this.deleteCMD = deleteCMD;
    }


    /**
     * Retrieves the update command string that is used for updating entities in the
     * database. This command is a pre-defined SQL statement that performs the update
     * operation.
     *
     * @return The SQL update command as a String.
     *
     * @AIGeneratedComment.
     */
    public String getUpdateCMD()
    {
        return updateCMD;
    }


    /**
     * Assigns the update command string used to update entities in the database. This
     * command should be a valid SQL statement that is executed to update records.
     *
     * @param updateCMD The SQL update command as a String.
     *
     * @AIGeneratedComment.
     */
    public void setUpdateCMD(String updateCMD)
    {
        this.updateCMD = updateCMD;
    }


    /**
     * Sets the fully qualified name of the entity class for this context. This name is
     * used to reference the specific type of entity that is being managed.
     *
     * @param entityClass The fully qualified name of the entity class to set.
     *
     * @AIGeneratedComment.
     */
    public void setEntityClass(String entityClass)
    {
        this.entityClass = entityClass;
    }


    /**
     * Retrieves the fully qualified name of the entity class associated with this
     * context. The entity class name is used to identify the type of entity being
     * managed.
     *
     * @return The fully qualified name of the entity class.
     *
     * @AIGeneratedComment.
     */
    public String getEntityClass()
    {
        return entityClass;
    }


    /**
     * Sets the prefix used for language keys in localization.
     *
     * @param languageKeyPrefix The prefix to be used for language keys in UI element
     *            localization.
     *
     * @AIGeneratedComment.
     */
    public void setLanguageKeyPrefix(String languageKeyPrefix)
    {
        this.languageKeyPrefix = languageKeyPrefix;
    }


    /**
     * Retrieves the prefix used for language keys in localization.
     *
     * @return A string representing the prefix for language keys used in UI element
     *         localization.
     *
     * @AIGeneratedComment.
     */
    public String getLanguageKeyPrefix()
    {
        return languageKeyPrefix;
    }


    /**
     * Sets the visibility of the delete functionality on the UI.
     *
     * @param deleteVisible A string representing the desired visibility state ('true' for
     *            visible, 'false' for hidden).
     *
     * @AIGeneratedComment.
     */
    public void setDeleteVisible(String deleteVisible)
    {
        this.deleteVisible = deleteVisible;
    }


    /**
     * Checks if the delete functionality is visible on the UI.
     *
     * @return A string value indicating the visibility state of the delete functionality
     *         ('true' for visible, 'false' for hidden).
     *
     * @AIGeneratedComment.
     */
    public String getDeleteVisible()
    {
        return deleteVisible;
    }


    /**
     * Sets the visibility of the search functionality on the UI.
     *
     * @param searchVisible A string representing the desired visibility state ('true' for
     *            visible, 'false' for hidden).
     *
     * @AIGeneratedComment.
     */
    public void setSearchVisible(String searchVisible)
    {
        this.searchVisible = searchVisible;
    }


    /**
     * Checks if the search functionality is visible on the UI.
     *
     * @return A string value indicating the visibility state of the search functionality
     *         ('true' for visible, 'false' for hidden).
     *
     * @AIGeneratedComment.
     */
    public String getSearchVisible()
    {
        return searchVisible;
    }


    /**
     * Retrieves the indices of columns that are hidden from the view.
     *
     * @return A string representing the indices of hidden columns, typically formatted as
     *         a comma-separated list.
     *
     * @AIGeneratedComment.
     */
    public String getHiddenColumnsIndex()
    {
        return hiddenColumnsIndex;
    }


    /**
     * Retrieves the index of the column that is currently sorted.
     *
     * @return A string representing the index of the currently sorted column.
     *
     * @AIGeneratedComment.
     */
    public String getSortedColumnIndex()
    {
        return sortedColumnIndex;
    }


    /**
     * Sets the indices of columns that should be hidden from the view.
     *
     * @param hiddenColumnsIndex A string representing the indices of columns to hide,
     *            typically formatted as a comma-separated list.
     *
     * @AIGeneratedComment.
     */
    public void setHiddenColumnsIndex(String hiddenColumnsIndex)
    {
        this.hiddenColumnsIndex = hiddenColumnsIndex;
    }


    /**
     * Sets the index of the column that is currently sorted.
     *
     * @param sortedColumnIndex The index of the column to be marked as sorted.
     *
     * @AIGeneratedComment.
     */
    public void setSortedColumnIndex(String sortedColumnIndex)
    {
        this.sortedColumnIndex = sortedColumnIndex;
    }


    /**
     * Sets the count of columns that are searchable in a table. This count affects how
     * many columns will be considered when performing search operations on a table.
     *
     * @param searchColumnCount The number of columns to be set as searchable.
     *
     * @AIGeneratedComment.
     */
    public void setSearchColumnCount(int searchColumnCount)
    {
        this.searchColumnCount = searchColumnCount;
    }


    /**
     * Retrieves the count of columns that are searchable in a table. This count is used
     * to determine how many columns in a table can be included in search operations.
     *
     * @return The number of searchable columns.
     *
     * @AIGeneratedComment.
     */
    public int getSearchColumnCount()
    {
        return searchColumnCount;
    }


    /**
     * Enables or disables the sTaglibTable feature. When enabled, this feature may
     * trigger special processing for tag libraries used within tables.
     *
     * @param sTaglibTable The boolean value to enable or disable the sTaglibTable
     *            feature.
     *
     * @AIGeneratedComment.
     */
    public void setsTaglibTable(boolean sTaglibTable)
    {
        this.sTaglibTable = sTaglibTable;
    }


    /**
     * Checks if the current context is using the sTaglibTable feature. This method
     * typically returns true if the sTaglibTable feature is enabled, indicating special
     * processing for tag libraries in tables.
     *
     * @return true if sTaglibTable is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean issTaglibTable()
    {
        return sTaglibTable;
    }


    /**
     * Sets the name of the callback function to be called before a specific event or
     * operation. The provided function name is stored for later invocation before the
     * event or operation starts.
     *
     * @param beforecallbackfunction The name of the callback function to set for
     *            before-event execution.
     *
     * @AIGeneratedComment.
     */
    public void setBeforecallbackfunction(String beforecallbackfunction)
    {
        this.beforecallbackfunction = beforecallbackfunction;
    }


    /**
     * Retrieves the name of the callback function to be called before a specific event or
     * operation. This callback function is intended to be invoked before the start of an
     * event or operation.
     *
     * @return The name of the before-event callback function, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getBeforecallbackfunction()
    {
        return beforecallbackfunction;
    }


    /**
     * Sets the name of the callback function to be called after a specific event or
     * operation. The provided function name is stored for later invocation after the
     * event or operation completes.
     *
     * @param afterCallBackFunction The name of the callback function to set for
     *            after-event execution.
     *
     * @AIGeneratedComment.
     */
    public void setAfterCallBackFunction(String afterCallBackFunction)
    {
        this.afterCallBackFunction = afterCallBackFunction;
    }


    /**
     * Retrieves the name of the callback function to be called after a specific event or
     * operation. This callback function is intended to be invoked after the completion of
     * an event or operation.
     *
     * @return The name of the after-event callback function, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getAfterCallBackFunction()
    {
        return afterCallBackFunction;
    }


    /**
     * Sets the name of the initialization callback function. This function name is stored
     * to be called during the initialization phase of a component or process.
     *
     * @param initCallBackFunction The name of the callback function to set for
     *            initialization.
     *
     * @AIGeneratedComment.
     */
    public void setInitCallBackFunction(String initCallBackFunction)
    {
        this.initCallBackFunction = initCallBackFunction;
    }


    /**
     * Retrieves the name of the initialization callback function to be called. This
     * callback function is intended to be invoked during the initialization phase of a
     * component or process.
     *
     * @return The name of the initialization callback function, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getInitCallBackFunction()
    {
        return initCallBackFunction;
    }


    /**
     * Retrieves the variables that have been set for pushing. This method is used to
     * access the variables that have been configured for transmission or availability to
     * other system components.
     *
     * @return A string containing the push variables.
     *
     * @AIGeneratedComment.
     */
    public String getPushVariables()
    {
        return pushVariables;
    }


    /**
     * Sets the variables that are to be pushed for further processing or use. This method
     * is used to configure the variables that will be transmitted or made available to
     * other parts of the system.
     *
     * @param pushVariables A string representation of the variables to be pushed.
     *
     * @AIGeneratedComment.
     */
    public void setPushVariables(String pushVariables)
    {
        this.pushVariables = pushVariables;
    }


    /**
     * Retrieves the currently set default date value. This method is called to obtain the
     * default date that has been set as a placeholder or initial value in date inputs.
     *
     * @return The default date value, formatted as a string.
     *
     * @AIGeneratedComment.
     */
    public String getDefaultDate()
    {
        if (StringUtils.isEmpty(defaultDate))
        {
            return "1";
        }
        return defaultDate;
    }


    /**
     * Sets the default date value that will be used across date fields. This method
     * allows for a uniform default date to be set, which can be used as a placeholder or
     * initial value in date inputs.
     *
     * @param defaultDate The default date to be set, typically in a format recognized by
     *            the system (e.g., 'YYYY-MM-DD').
     *
     * @AIGeneratedComment.
     */
    public void setDefaultDate(String defaultDate)
    {
        this.defaultDate = defaultDate;
    }


    /**
     * Gets the name of the data column associated with the default date search text. This
     * method retrieves the data column name that has been configured for the default date
     * search text display.
     *
     * @return The name of the data column associated with the default date search text.
     *
     * @AIGeneratedComment.
     */
    public String getDataColumnToAddDefaultDateSearch()
    {
        return dataColumnToAddDefaultDateSearch;
    }


    /**
     * Specifies the data column to which the default date search text will be added. This
     * method configures the mapping between the default date search text and the
     * corresponding data column in the UI.
     *
     * @param dataColumnToAddDefaultDateSearch The name of the data column for the default
     *            date search association.
     *
     * @AIGeneratedComment.
     */
    public void setDataColumnToAddDefaultDateSearch(String dataColumnToAddDefaultDateSearch)
    {
        this.dataColumnToAddDefaultDateSearch = dataColumnToAddDefaultDateSearch;
    }


    /**
     * Sets the default text to be displayed for date fields when no date is set. This
     * method allows the configuration of placeholder or default text in date input fields
     * within the UI.
     *
     * @param defaultDateSetText The text to be used as the default for unset date fields.
     *
     * @AIGeneratedComment.
     */
    public void setDefaultDateSetText(String defaultDateSetText)
    {
        this.defaultDateSetText = defaultDateSetText;
    }


    /**
     * Retrieves the default text to be displayed for date fields when no date is set.
     * This method is useful for UI elements that require a placeholder or default text in
     * date input fields.
     *
     * @return The default text to display when no date is set or the field is empty.
     *
     * @AIGeneratedComment.
     */
    public String getDefaultDateSetText()
    {
        return defaultDateSetText;
    }


    /**
     * Sets the flag that determines whether an 'add or update' action is accompanied by a
     * popup. This method allows the configuration of the UI behavior for 'add or update'
     * operations.
     *
     * @param addUpdateWithPopup the flag to set, true to show a popup, false to not show
     *            a popup.
     *
     * @AIGeneratedComment.
     */
    public void setAddUpdateWithPopup(boolean addUpdateWithPopup)
    {
        this.addUpdateWithPopup = addUpdateWithPopup;
    }


    /**
     * Checks if the 'add or update' action should be accompanied by a popup. This method
     * is typically used in UI logic to determine whether a popup dialog needs to be shown
     * to the user when an 'add or update' operation is initiated.
     *
     * @return true if a popup should be shown during the add or update action, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAddUpdateWithPopup()
    {
        return addUpdateWithPopup;
    }


    /**
     * Sets the visibility of the update link. This method enables or disables the display
     * of the update link based on the provided parameter.
     * 
     * @param showUpdateLink The visibility state to set for the update link.
     *
     * @AIGeneratedComment.
     */
    public void setShowUpdateLink(boolean showUpdateLink)
    {
        this.showUpdateLink = showUpdateLink;
    }


    /**
     * Checks if the update link is configured to be shown. This method returns a boolean
     * indicating whether the update link is set to be displayed to the user.
     * 
     * @return True if the update link is shown, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isShowUpdateLink()
    {
        return showUpdateLink;
    }


    /**
     * Retrieves the parameters for the delete operation. This method returns the
     * configured parameters that are used during the delete operation.
     * 
     * @return The parameters used for delete operations.
     *
     * @AIGeneratedComment.
     */
    public String getDeleteParameters()
    {
        return deleteParameters;
    }


    /**
     * Sets the parameters for the delete operation. This method allows the configuration
     * of parameters that will be used during the delete operation.
     * 
     * @param deleteParameters The parameters to set for the delete operation.
     *
     * @AIGeneratedComment.
     */
    public void setDeleteParameters(String deleteParameters)
    {
        this.deleteParameters = deleteParameters;
    }


    /**
     * Sets the state of the auto-align dates feature. This method enables or disables the
     * auto-align dates feature based on the provided parameter.
     * 
     * @param autoAlignDates The new state to set for the auto-align dates feature.
     *
     * @AIGeneratedComment.
     */
    public void setAutoAlignDates(boolean autoAlignDates)
    {
        this.autoAlignDates = autoAlignDates;
    }


    /**
     * Checks if the auto-align dates feature is enabled. This method returns a boolean
     * indicating whether the auto-align dates feature is active, which automatically
     * aligns date inputs to a certain criteria.
     * 
     * @return True if auto-align dates feature is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isAutoAlignDates()
    {
        return autoAlignDates;
    }


    /**
     * Retrieves the MVC path for the add operation. This method returns the configured
     * path that is used for processing add operations.
     * 
     * @return The MVC path used for add operations.
     *
     * @AIGeneratedComment.
     */
    public String getAddMvcPath()
    {
        return addMvcPath;
    }


    /**
     * Sets the MVC path for the add operation. This method allows the configuration of
     * the path where the add operation will be processed.
     * 
     * @param addMvcPath The path to set for the add operation.
     *
     * @AIGeneratedComment.
     */
    public void setAddMvcPath(String addMvcPath)
    {
        this.addMvcPath = addMvcPath;
    }


    /**
     * Retrieves the MVC path for the update operation. This method returns the configured
     * path that is used for processing update operations.
     * 
     * @return The MVC path used for update operations.
     *
     * @AIGeneratedComment.
     */
    public String getUpdateMvcPath()
    {
        return updateMvcPath;
    }


    /**
     * Sets the MVC path for the update operation. This method allows the configuration of
     * the path where the update operation will be processed.
     * 
     * @param updateMvcPath The path to set for the update operation.
     *
     * @AIGeneratedComment.
     */
    public void setUpdateMvcPath(String updateMvcPath)
    {
        this.updateMvcPath = updateMvcPath;
    }


    /**
     * Retrieves the index of the column that is designated to contain hyperlinks. This
     * information is used when rendering the data set to create clickable links.
     *
     * @return The index of the column containing hyperlinks as a String, or null if not
     *         set.
     *
     * @AIGeneratedComment.
     */
    public String getLinkColumnIndex()
    {
        return linkColumnIndex;
    }


    /**
     * Assigns the index of the column that contains hyperlink information within a data
     * set. This index is used to identify which column's data should be treated as a
     * link.
     *
     * @param linkColumnIndex The index of the column containing links as a String.
     *
     * @AIGeneratedComment.
     */
    public void setLinkColumnIndex(String linkColumnIndex)
    {
        this.linkColumnIndex = linkColumnIndex;
    }


    /**
     * Checks if the POST method is used for HTTP requests in data transmission. This
     * method is crucial for determining the type of request to be made.
     *
     * @return The String value 'true' if POST method is used, 'false' otherwise.
     *
     * @AIGeneratedComment.
     */
    public String getUsePostMethod()
    {
        return usePostMethod;
    }


    /**
     * Configures the method of HTTP request (POST or not) for data transmission. Accepts
     * a String value which typically would be 'true' or 'false'.
     *
     * @param usePostMethod The String value indicating whether to use POST method
     *            ('true') or not ('false').
     *
     * @AIGeneratedComment.
     */
    public void setUsePostMethod(String usePostMethod)
    {
        this.usePostMethod = usePostMethod;
    }


    /**
     * Retrieves the name of the column that represents the 'from' boundary for the date
     * range restriction. This column is used to define the starting point of the date
     * range in the data set.
     *
     * @return The name of the 'from' column for date range restriction as a String, or
     *         null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getDateRangeRestrictionFromColumn()
    {
        String searchColumnFromId = StringPool.BLANK;
        try
        {
            String searchColumnName = dateRangeRestriction.split(":")[0];
            searchColumnFromId = searchColumnName.substring(searchColumnName.lastIndexOf(StringPool.PERIOD) + 1) + "FromCheck";
        }
        catch (RuntimeException e)
        {
            // return StringPool.BLANK;
        }
        return searchColumnFromId;
    }


    /**
     * Obtains the name of the column that represents the 'to' boundary for the date range
     * restriction. This is used to identify the end point of the date range in the data
     * set.
     *
     * @return The name of the 'to' column for date range restriction as a String, or null
     *         if not set.
     *
     * @AIGeneratedComment.
     */
    public String getDateRangeRestrictionToColumn()
    {
        String searchColumnToId = StringPool.BLANK;
        try
        {
            String searchColumnName = dateRangeRestriction.split(":")[0];
            searchColumnToId = searchColumnName.substring(searchColumnName.lastIndexOf(StringPool.PERIOD) + 1) + "ToCheck";
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }
        return searchColumnToId;
    }


    /**
     * Retrieves the limit value for the date range restriction. This limit often
     * represents the maximum date allowed in the range for the data set.
     *
     * @return The limit of the date range restriction as a String, or null if no limit is
     *         set.
     *
     * @AIGeneratedComment.
     */
    public String getDateRangeRestrictionLimit()
    {
        try
        {
            return dateRangeRestriction.split(":")[1];
        }
        catch (Exception e)
        {
            return "10";
        }
    }


    /**
     * Gets the current date range restriction that is applied to the data set. This
     * restriction helps in filtering records that fall within a specific date range.
     *
     * @return The current date range restriction as a String, or null if no restriction
     *         is set.
     *
     * @AIGeneratedComment.
     */
    public String getDateRangeRestriction()
    {
        return dateRangeRestriction;
    }


    /**
     * Sets the date range restriction for querying data. The restriction is applied as a
     * filter on the data set to limit the records based on specified date range.
     *
     * @param dateRangeRestriction The date range restriction to apply.
     *
     * @AIGeneratedComment.
     */
    public void setDateRangeRestriction(String dateRangeRestriction)
    {
        this.dateRangeRestriction = dateRangeRestriction;
    }


    /**
     * Retrieves the index of the column that serves as the delete key in a data set. This
     * index is used to identify which column to use when deleting records.
     *
     * @return The index of the delete key column as a String, or null if not set.
     *
     * @AIGeneratedComment.
     */
    public String getDeleteKeyColumnIndex()
    {
        return deleteKeyColumnIndex;
    }


    /**
     * Sets the index of the column used as a key for delete operations.
     *
     * @param deleteKeyColumnIndex A string representing the index of the key column.
     *
     * @AIGeneratedComment.
     */
    public void setDeleteKeyColumnIndex(String deleteKeyColumnIndex)
    {
        this.deleteKeyColumnIndex = deleteKeyColumnIndex;
    }


    /**
     * Gets the width and height of the popup window as a string.
     *
     * @return A string representing the width and height of the popup, usually in the
     *         format 'widthxheight'.
     *
     * @AIGeneratedComment.
     */
    public String getPopupWidthHeight()
    {
        return popupWidthHeight;
    }


    /**
     * Sets the width and height of the popup window.
     *
     * @param popupWidthHeight A string value that specifies the width and height of the
     *            popup, typically in the format 'widthxheight'.
     *
     * @AIGeneratedComment.
     */
    public void setPopupWidthHeight(String popupWidthHeight)
    {
        this.popupWidthHeight = popupWidthHeight;
    }


    /**
     * Retrieves the width of the popup window.
     *
     * @return The width of the popup as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getPopupWidth()
    {
        return GetterUtil.getInteger(popupWidthHeight.split(",")[0], 450);
    }


    /**
     * Retrieves the height of the popup window.
     *
     * @return The height of the popup as an integer.
     *
     * @AIGeneratedComment.
     */
    public int getPopupHeight()
    {
        return GetterUtil.getInteger(popupWidthHeight.split(",")[1], 630);
    }


    /**
     * Provides a string representation of the current object state.
     *
     * @return A string that represents the object's current state, typically used for
     *         debugging purposes.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "DataTableTagAttributes [columnDataMap=" + columnDataMap + ", hiddenColumns=" + hiddenColumns + ", sortedColumns=" + sortedColumns
                + ", fnRenderFunctions=" + fnRenderFunctions + ", searchColumnCriterias=" + searchColumnCriterias + ", searchColumnValues="
                + searchColumnValues + ", searchFieldHTML=" + searchFieldHTML + ", actionHTML=" + actionHTML + ", deleteParameters="
                + deleteParameters + ", dataTableAdditionalJs=" + dataTableAdditionalJs + ", fnServerDataAdditionalJS=" + fnServerDataAdditionalJS
                + ", rowGroupingJS=" + rowGroupingJS + ", defaultDateSetText=" + defaultDateSetText + ", bProcessing=" + bProcessing
                + ", bServerSide=" + bServerSide + ", sAjaxSource=" + sAjaxSource + ", sAjaxSourceInternal=" + sAjaxSourceInternal
                + ", sPaginationType=" + sPaginationType + ", sDom=" + sDom + ", bAutoWidth=" + bAutoWidth + ", aaSorting=" + aaSorting
                + ", processorClass=" + processorClass + ", datatableColumns=" + datatableColumns + ", queryId=" + queryId + ", searchColumns="
                + searchColumns + ", tableIdentifier=" + tableIdentifier + ", strutsPath=" + strutsPath + ", addVisible=" + addVisible
                + ", deleteVisible=" + deleteVisible + ", searchVisible=" + searchVisible + ", addCMD=" + addCMD + ", deleteCMD=" + deleteCMD
                + ", updateCMD=" + updateCMD + ", entityClass=" + entityClass + ", languageKeyPrefix=" + languageKeyPrefix + ", hiddenColumnsIndex="
                + hiddenColumnsIndex + ", sortedColumnIndex=" + sortedColumnIndex + ", sTaglibTable=" + sTaglibTable + ", searchColumnCount="
                + searchColumnCount + ", beforecallbackfunction=" + beforecallbackfunction + ", afterCallBackFunction=" + afterCallBackFunction + ", pushVariables=" + pushVariables + ", defaultDate="
                + defaultDate + ", showListCard=" + showListCard + ", dataColumnToAddDefaultDateSearch=" + dataColumnToAddDefaultDateSearch + ", addUpdateWithPopup="
                + addUpdateWithPopup + ", showUpdateLink=" + showUpdateLink + ", autoAlignDates=" + autoAlignDates + "]";
    }


    /**
     * Determines whether the external search functionality is enabled.
     *
     * @return A boolean value indicating the status of the external search feature.
     *
     * @AIGeneratedComment.
     */
    public boolean isExternalSearchEnabled()
    {
        return externalSearchEnabled;
    }


    /**
     * Enables or disables the external search functionality.
     *
     * @param externalSearchEnabled A boolean value, when set to true, enables the
     *            external search feature.
     *
     * @AIGeneratedComment.
     */
    public void setExternalSearchEnabled(boolean externalSearchEnabled)
    {
        this.externalSearchEnabled = externalSearchEnabled;
    }


    /**
     * Checks if the search column preferences are set to be shown.
     *
     * @return A boolean value indicating if search column preferences are currently
     *         enabled.
     *
     * @AIGeneratedComment.
     */
    public boolean showSearchColumnPreferences()
    {
        return showSearchColumnPreferences;
    }


    /**
     * Sets the flag indicating whether search column preferences should be shown.
     *
     * @param showSearchColumnPreferences A boolean flag, when set to true, enables the
     *            display of search column preferences.
     *
     * @AIGeneratedComment.
     */
    public void setShowSearchColumnPreferences(boolean showSearchColumnPreferences)
    {
        this.showSearchColumnPreferences = showSearchColumnPreferences;
    }
}
