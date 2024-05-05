/*
 * Alepo Copyright
 */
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
 * The class DataTableTagAttributes allows to create custom data table tag which performs
 * data table operation and returns the data.
 */
public class DataTableTagAttributes extends BodyTagSupport
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    /** The column data map. */
    protected Map<String, String> columnDataMap = new LinkedHashMap<String, String>();
    /** The service context. */
    protected transient ServiceContext serviceContext;
    /** The hidden columns. */
    protected Set<String> hiddenColumns = new HashSet<String>();
    /** The sorted columns. */
    protected Set<String> sortedColumns = new HashSet<String>();
    /** The fn render functions. */
    protected Map<String, String> fnRenderFunctions = new HashMap<String, String>();
    /** The search column criterias. */
    protected Map<String, String> searchColumnCriterias = new HashMap<String, String>();
    /** The search column values. */
    protected Map<String, String> searchColumnValues = new HashMap<String, String>();
    /** The search field html. */
    protected Map<String, String> searchFieldHTML = new HashMap<String, String>();
    /** The action html. */
    protected String actionHTML;
    /** The delete parameters. */
    protected String deleteParameters;
    /** The data table additional js. */
    protected String dataTableAdditionalJs;
    /** The fn server data additional js. */
    protected String fnServerDataAdditionalJS;
    /** The row grouping js. */
    protected Map<String, String> rowGroupingJS = new HashMap<String, String>();
    /** The default date set text. */
    protected String defaultDateSetText = "";
    /** The b processing. */
    protected String bProcessing = "true";
    /** The b server side. */
    protected String bServerSide = "true";
    /** The s ajax source. */
    protected String sAjaxSource;
    /** The s ajax source internal. */
    protected String sAjaxSourceInternal;
    /** The s pagination type. */
    protected String sPaginationType = "full_numbers";
    /** The s dom. */
    protected String sDom = "<\"alptabletop\"lB>r<\"alptablewrapper\"t>ip<\"alptablebottom\">";
    /** The b auto width. */
    protected String bAutoWidth = "false";
    /** The aa sorting. */
    protected String aaSorting = "[[ 2, \"asc\" ]]";
    /** The processor class. */
    protected String processorClass = SQLTableAjaxProcessor.class.getName();
    /** The datatable columns. */
    protected String datatableColumns;
    /** The query id. */
    protected String queryId;
    /** The search columns. */
    protected String searchColumns;
    /** The table identifier. */
    protected String tableIdentifier;
    /** The struts path. */
    protected String strutsPath;
    /** The add visible. */
    protected String addVisible = "true";
    /** The delete visible. */
    protected String deleteVisible = "true";
    /** The search visible. */
    protected String searchVisible = "true";
    /** The add cmd. */
    protected String addCMD = "form";
    /** The delete cmd. */
    protected String deleteCMD = "delete";
    /** The update cmd. */
    protected String updateCMD = "edit";
    /** The entity class. */
    protected String entityClass;
    /** The language key prefix. */
    protected String languageKeyPrefix;
    /** The hiddden columns index. */
    protected String hidddenColumnsIndex;
    /** The sorted column index. */
    protected String sortedColumnIndex;
    /** The s taglib table. */
    protected boolean sTaglibTable = true;
    /** The search column count. */
    protected int searchColumnCount = 3;
    /** The beforecallbackfunction. */
    protected String beforecallbackfunction;
    /** The afterCallBackFunction. */
    protected String afterCallBackFunction;
    /** The initCallBackFunction. */
    protected String initCallBackFunction;
    /** The push variables. */
    protected String pushVariables;
    /** The default date. */
    protected String defaultDate;
    /** The data column to add default date serach. */
    protected String dataColumnToAddDefaultDateSerach;
    /** The add update with popup. */
    protected boolean addUpdateWithPopup = true;
    /** The show update link. */
    protected boolean showUpdateLink = false;
    /** The auto align dates. */
    protected boolean autoAlignDates = true;
    protected User user;
    /**
     * Enable export import and takes the tpl file name to import
     */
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


    /**
     * Returns the table identifier.
     *
     * @return the table identifier
     */
    public String getTableIdentifier()
    {
        return tableIdentifier;
    }


    /**
     * Sets the table identifier.
     *
     * @param tableIdentifier the new table identifier
     */
    public void setTableIdentifier(String tableIdentifier)
    {
        this.tableIdentifier = tableIdentifier;
    }


    /**
     * Returns the b processing.
     *
     * @return the b processing
     */
    public String getbProcessing()
    {
        return bProcessing;
    }


    /**
     * Sets the b processing.
     *
     * @param bProcessing the new b processing
     */
    public void setbProcessing(String bProcessing)
    {
        this.bProcessing = bProcessing;
    }


    /**
     * Returns the b server side.
     *
     * @return the b server side
     */
    public String getbServerSide()
    {
        return bServerSide;
    }


    /**
     * Sets the b server side.
     *
     * @param bServerSide the new b server side
     */
    public void setbServerSide(String bServerSide)
    {
        this.bServerSide = bServerSide;
    }


    /**
     * Returns the s AJAX source.
     *
     * @return the s ajax source
     */
    public String getsAjaxSource()
    {
        return sAjaxSource;
    }


    /**
     * Sets the s AJAX source.
     *
     * @param sAjaxSource the new s ajax source
     */
    public void setsAjaxSource(String sAjaxSource)
    {
        this.sAjaxSource = sAjaxSource;
    }


    /**
     * Returns the s pagination type.
     *
     * @return the s pagination type
     */
    public String getsPaginationType()
    {
        return sPaginationType;
    }


    /**
     * Sets the s pagination type.
     *
     * @param sPaginationType the new s pagination type
     */
    public void setsPaginationType(String sPaginationType)
    {
        this.sPaginationType = sPaginationType;
    }


    /**
     * Returns the s dom.
     *
     * @return the s dom
     */
    public String getsDom()
    {
        return sDom;
    }


    /**
     * Sets the s dom.
     *
     * @param sDom the new s dom
     */
    public void setsDom(String sDom)
    {
        this.sDom = sDom;
    }


    /**
     * Returns the b auto width.
     *
     * @return the b auto width
     */
    public String getbAutoWidth()
    {
        return bAutoWidth;
    }


    /**
     * Sets the b auto width.
     *
     * @param bAutoWidth the new b auto width
     */
    public void setbAutoWidth(String bAutoWidth)
    {
        this.bAutoWidth = bAutoWidth;
    }


    /**
     * Returns the aa sorting.
     *
     * @return the aa sorting
     */
    public String getAaSorting()
    {
        return aaSorting;
    }


    public String getEnableImportExport()
    {
        return enableImportExport;
    }


    public void setEnableImportExport(String enableImportExport)
    {
        this.enableImportExport = enableImportExport;
    }


    /**
     * Sets the aa sorting.
     *
     * @param aaSorting the new aa sorting
     */
    public void setAaSorting(String aaSorting)
    {
        this.aaSorting = aaSorting;
    }


    /**
     * Returns the processor class.
     *
     * @return the processor class
     */
    public String getProcessorClass()
    {
        return processorClass;
    }


    /**
     * Sets the processor class.
     *
     * @param processorClass the new processor class
     */
    public void setProcessorClass(String processorClass)
    {
        this.processorClass = processorClass;
    }


    /**
     * Returns the data table column.
     *
     * @return the datatable columns
     */
    public String getDatatableColumns()
    {
        return datatableColumns.replaceAll("[\\n\\r\\t]", StringPool.BLANK);
    }


    /**
     * Sets the data table column.
     *
     * @param datatableColumns the new datatable columns
     */
    public void setDatatableColumns(String datatableColumns)
    {
        this.datatableColumns = datatableColumns;
    }


    /**
     * Returns the query id.
     *
     * @return the query id
     */
    public String getQueryId()
    {
        return queryId;
    }


    /**
     * Sets the query id.
     *
     * @param queryId the new query id
     */
    public void setQueryId(String queryId)
    {
        this.queryId = queryId;
    }


    /**
     * Returns the search column.
     *
     * @return the search columns
     */
    public String getSearchColumns()
    {
        return GetterUtil.getString(searchColumns).replaceAll("[\\n\\r\\t\\s]", "");
    }


    /**
     * Sets the search column.
     *
     * @param searchColumns the new search columns
     */
    public void setSearchColumns(String searchColumns)
    {
        this.searchColumns = searchColumns;
    }


    /**
     * Sets the strut path.
     *
     * @param strutsPath the new struts path
     */
    public void setStrutsPath(String strutsPath)
    {
        this.strutsPath = strutsPath;
    }


    /**
     * Returns the strut path.
     *
     * @return the struts path
     */
    public String getStrutsPath()
    {
        return strutsPath;
    }


    /**
     * Sets the add visible.
     *
     * @param addVisible the new adds the visible
     */
    public void setAddVisible(String addVisible)
    {
        this.addVisible = addVisible;
    }


    /**
     * Returns the add visible.
     *
     * @return the adds the visible
     */
    public String getAddVisible()
    {
        return addVisible;
    }


    /**
     * Returns the column data map.
     *
     * @return the column data map
     */
    public Map<String, String> getColumnDataMap()
    {
        return columnDataMap;
    }


    /**
     * Sets the column data map.
     *
     * @param columnDataMap the column data map
     */
    public void setColumnDataMap(Map<String, String> columnDataMap)
    {
        this.columnDataMap = columnDataMap;
    }


    /**
     * Returns the add cmd.
     *
     * @return the adds the cmd
     */
    public String getAddCMD()
    {
        return addCMD;
    }


    /**
     * Sets the add cmd.
     *
     * @param addCMD the new adds the cmd
     */
    public void setAddCMD(String addCMD)
    {
        this.addCMD = addCMD;
    }


    /**
     * Returns the delete cmd.
     *
     * @return the delete cmd
     */
    public String getDeleteCMD()
    {
        return deleteCMD;
    }


    /**
     * Sets the delete cmd.
     *
     * @param deleteCMD the new delete cmd
     */
    public void setDeleteCMD(String deleteCMD)
    {
        this.deleteCMD = deleteCMD;
    }


    /**
     * Returns the updated cmd.
     *
     * @return the update cmd
     */
    public String getUpdateCMD()
    {
        return updateCMD;
    }


    /**
     * Sets the updated cmd.
     *
     * @param updateCMD the new update cmd
     */
    public void setUpdateCMD(String updateCMD)
    {
        this.updateCMD = updateCMD;
    }


    /**
     * Sets the entity class.
     *
     * @param entityClass the new entity class
     */
    public void setEntityClass(String entityClass)
    {
        this.entityClass = entityClass;
    }


    /**
     * Returns the entity class.
     *
     * @return the entity class
     */
    public String getEntityClass()
    {
        return entityClass;
    }


    /**
     * Sets the language key prefix.
     *
     * @param languageKeyPrefix the new language key prefix
     */
    public void setLanguageKeyPrefix(String languageKeyPrefix)
    {
        this.languageKeyPrefix = languageKeyPrefix;
    }


    /**
     * Returns the language key prefix.
     *
     * @return the language key prefix
     */
    public String getLanguageKeyPrefix()
    {
        return languageKeyPrefix;
    }


    /**
     * Sets the delete visible.
     *
     * @param deleteVisible the new delete visible
     */
    public void setDeleteVisible(String deleteVisible)
    {
        this.deleteVisible = deleteVisible;
    }


    /**
     * Returns the delete visible.
     *
     * @return the delete visible
     */
    public String getDeleteVisible()
    {
        return deleteVisible;
    }


    /**
     * Sets the search visible.
     *
     * @param searchVisible the new search visible
     */
    public void setSearchVisible(String searchVisible)
    {
        this.searchVisible = searchVisible;
    }


    /**
     * Returns the search visible.
     *
     * @return the search visible
     */
    public String getSearchVisible()
    {
        return searchVisible;
    }


    /**
     * Returns the hidden column index.
     *
     * @return the hidden columns index
     */
    public String getHidddenColumnsIndex()
    {
        return hidddenColumnsIndex;
    }


    /**
     * Returns the sorted column index.
     *
     * @return the sorted column index
     */
    public String getSortedColumnIndex()
    {
        return sortedColumnIndex;
    }


    /**
     * Sets the hidden column index.
     *
     * @param hiddenColumnsIndex the new hidden columns index
     */
    public void setHidddenColumnsIndex(String hidddenColumnsIndex)
    {
        this.hidddenColumnsIndex = hidddenColumnsIndex;
    }


    /**
     * Sets the sorted column index.
     *
     * @param sortedColumnIndex the new sorted column index
     */
    public void setSortedColumnIndex(String sortedColumnIndex)
    {
        this.sortedColumnIndex = sortedColumnIndex;
    }


    /**
     * Sets the search column count.
     *
     * @param searchColumnCount the new search column count
     */
    public void setSearchColumnCount(int searchColumnCount)
    {
        this.searchColumnCount = searchColumnCount;
    }


    /**
     * Returns the search column count.
     *
     * @return the search column count
     */
    public int getSearchColumnCount()
    {
        return searchColumnCount;
    }


    /**
     * Sets the s taglib table.
     *
     * @param sTaglibTable the new s taglib table
     */
    public void setsTaglibTable(boolean sTaglibTable)
    {
        this.sTaglibTable = sTaglibTable;
    }


    /**
     * Checks whether its a s taglib table.
     *
     * @return true, if is s taglib table
     */
    public boolean issTaglibTable()
    {
        return sTaglibTable;
    }


    /**
     * Sets the before call back function.
     *
     * @param beforecallbackfunction the new beforecallbackfunction
     */
    public void setBeforecallbackfunction(String beforecallbackfunction)
    {
        this.beforecallbackfunction = beforecallbackfunction;
    }


    /**
     * Returns the before call back function.
     *
     * @return the beforecallbackfunction
     */
    public String getBeforecallbackfunction()
    {
        return beforecallbackfunction;
    }


    /**
     * Sets the after call back function.
     *
     * @param afterCallBackFunction the new afterCallBackFunction
     */
    public void setAfterCallBackFunction(String afterCallBackFunction)
    {
        this.afterCallBackFunction = afterCallBackFunction;
    }


    /**
     * Returns the after call back function.
     *
     * @return the afterCallBackFunction
     */
    public String getAfterCallBackFunction()
    {
        return afterCallBackFunction;
    }


    /**
     * Sets the initialization call back function.
     *
     * @param initCallBackFunction the new initCallBackFunction
     */
    public void setInitCallBackFunction(String initCallBackFunction)
    {
        this.initCallBackFunction = initCallBackFunction;
    }


    /**
     * Returns the initialization call back function.
     *
     * @return the initCallBackFunction
     */
    public String getInitCallBackFunction()
    {
        return initCallBackFunction;
    }


    /**
     * Returns the push variable.
     *
     * @return the push variables
     */
    public String getPushVariables()
    {
        return pushVariables;
    }


    /**
     * Sets the push variable.
     *
     * @param pushVariables the new push variables
     */
    public void setPushVariables(String pushVariables)
    {
        this.pushVariables = pushVariables;
    }


    /**
     * Returns the default date.
     *
     * @return the default date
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
     * Sets the default date.
     *
     * @param defaultDate the new default date
     */
    public void setDefaultDate(String defaultDate)
    {
        this.defaultDate = defaultDate;
    }


    /**
     * Returns the data column to add default date search.
     *
     * @return the data column to add default date serach
     */
    public String getDataColumnToAddDefaultDateSerach()
    {
        return dataColumnToAddDefaultDateSerach;
    }


    /**
     * Sets the data column to add default date search.
     *
     * @param dataColumnToAddDefaultDateSerach the new data column to add default date
     *            serach
     */
    public void setDataColumnToAddDefaultDateSerach(String dataColumnToAddDefaultDateSerach)
    {
        this.dataColumnToAddDefaultDateSerach = dataColumnToAddDefaultDateSerach;
    }


    /**
     * Sets the default date set text.
     *
     * @param defaultDateSetText the new default date set text
     */
    public void setDefaultDateSetText(String defaultDateSetText)
    {
        this.defaultDateSetText = defaultDateSetText;
    }


    /**
     * Returns the default date set text.
     *
     * @return the default date set text
     */
    public String getDefaultDateSetText()
    {
        return defaultDateSetText;
    }


    /**
     * Sets the add/update with pop-up.
     *
     * @param addUpdateWithPopup the new adds the update with popup
     */
    public void setAddUpdateWithPopup(boolean addUpdateWithPopup)
    {
        this.addUpdateWithPopup = addUpdateWithPopup;
    }


    /**
     * Checks whether its add/update with pop-up.
     *
     * @return true, if is adds the update with popup
     */
    public boolean isAddUpdateWithPopup()
    {
        return addUpdateWithPopup;
    }


    /**
     * Sets the show update link.
     *
     * @param showUpdateLink the new show update link
     */
    public void setShowUpdateLink(boolean showUpdateLink)
    {
        this.showUpdateLink = showUpdateLink;
    }


    /**
     * Checks whether its show update link.
     *
     * @return true, if is show update link
     */
    public boolean isShowUpdateLink()
    {
        return showUpdateLink;
    }


    /**
     * Returns the delete parameters.
     *
     * @return the delete parameters
     */
    public String getDeleteParameters()
    {
        return deleteParameters;
    }


    /**
     * Sets the delete parameters.
     *
     * @param deleteParameters the new delete parameters
     */
    public void setDeleteParameters(String deleteParameters)
    {
        this.deleteParameters = deleteParameters;
    }


    /**
     * Sets and auto aligns the date.
     *
     * @param autoAlignDates the new auto align dates
     */
    public void setAutoAlignDates(boolean autoAlignDates)
    {
        this.autoAlignDates = autoAlignDates;
    }


    /**
     * Checks whether its auto align date.
     *
     * @return true, if is auto align dates
     */
    public boolean isAutoAlignDates()
    {
        return autoAlignDates;
    }


    public String getAddMvcPath()
    {
        return addMvcPath;
    }


    public void setAddMvcPath(String addMvcPath)
    {
        this.addMvcPath = addMvcPath;
    }


    public String getUpdateMvcPath()
    {
        return updateMvcPath;
    }


    public void setUpdateMvcPath(String updateMvcPath)
    {
        this.updateMvcPath = updateMvcPath;
    }


    public String getLinkColumnIndex()
    {
        return linkColumnIndex;
    }


    public void setLinkColumnIndex(String linkColumnIndex)
    {
        this.linkColumnIndex = linkColumnIndex;
    }


    public String getUsePostMethod()
    {
        return usePostMethod;
    }


    public void setUsePostMethod(String usePostMethod)
    {
        this.usePostMethod = usePostMethod;
    }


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


    public String getDateRangeRestriction()
    {
        return dateRangeRestriction;
    }


    public void setDateRangeRestriction(String dateRangeRestriction)
    {
        this.dateRangeRestriction = dateRangeRestriction;
    }


    public String getDeleteKeyColumnIndex()
    {
        return deleteKeyColumnIndex;
    }


    public void setDeleteKeyColumnIndex(String deleteKeyColumnIndex)
    {
        this.deleteKeyColumnIndex = deleteKeyColumnIndex;
    }


    public String getPopupWidthHeight()
    {
        return popupWidthHeight;
    }


    public void setPopupWidthHeight(String popupWidthHeight)
    {
        this.popupWidthHeight = popupWidthHeight;
    }


    public int getPopupWidth()
    {
        return GetterUtil.getInteger(popupWidthHeight.split(",")[0], 450);
    }


    public int getPopupHeight()
    {
        return GetterUtil.getInteger(popupWidthHeight.split(",")[1], 630);
    }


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
                + ", updateCMD=" + updateCMD + ", entityClass=" + entityClass + ", languageKeyPrefix=" + languageKeyPrefix + ", hidddenColumnsIndex="
                + hidddenColumnsIndex + ", sortedColumnIndex=" + sortedColumnIndex + ", sTaglibTable=" + sTaglibTable + ", searchColumnCount="
                + searchColumnCount + ", beforecallbackfunction=" + beforecallbackfunction + ", pushVariables=" + pushVariables + ", defaultDate="
                + defaultDate + ", dataColumnToAddDefaultDateSerach=" + dataColumnToAddDefaultDateSerach + ", addUpdateWithPopup="
                + addUpdateWithPopup + ", showUpdateLink=" + showUpdateLink + ", autoAlignDates=" + autoAlignDates + "]";
    }


    public boolean isExternalSearchEnabled()
    {
        return externalSearchEnabled;
    }


    public void setExternalSearchEnabled(boolean externalSearchEnabled)
    {
        this.externalSearchEnabled = externalSearchEnabled;
    }


    public boolean showSearchColumnPreferences()
    {
        return showSearchColumnPreferences;
    }


    public void setShowSearchColumnPreferences(boolean showSearchColumnPreferences)
    {
        this.showSearchColumnPreferences = showSearchColumnPreferences;
    }
}
