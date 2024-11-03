package com.alepo.se.administrator.datatable.list;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The DataTableRequest class represents a request for data in a format suitable for
 * processing by a DataTable.
 *
 * It encapsulates parameters such as pagination start index, length of the data segment,
 * unique identifier, and draw counter. These parameters help in managing and
 * synchronizing the data presented in a DataTable component.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataTableRequest
{

    protected static final Log logger = LogFactoryUtil.getLog(DataTableRequest.class);


    /**
     * Retrieves the unique identifier assigned to the DataTable request. This identifier
     * can be used for various purposes such as tracking or referencing the request.
     *
     * @return the unique identifier for the DataTable request.
     *
     * @AIGeneratedComment.
     */
    public String getUniqueId()
    {
        return uniqueId;
    }


    /**
     * Assigns a unique identifier to the DataTable request. This identifier can be used
     * for tracking or referencing the specific DataTable request.
     *
     * @param uniqueId the unique identifier for the DataTable request.
     *
     * @AIGeneratedComment.
     */
    public void setUniqueId(String uniqueId)
    {
        this.uniqueId = uniqueId;
    }


    /**
     * Retrieves the current draw counter value for the DataTable. This value is used to
     * synchronize the data when the table is redrawn.
     *
     * @return the current draw counter as a string.
     *
     * @AIGeneratedComment.
     */
    public String getDraw()
    {
        return draw;
    }


    /**
     * Sets the draw counter for the DataTable, which is used for ensuring data
     * synchronization. This counter is auto-incremented every time the table is drawn on
     * the page.
     *
     * @param draw the string representation of the draw counter.
     *
     * @AIGeneratedComment.
     */
    public void setDraw(String draw)
    {
        this.draw = draw;
    }


    /**
     * Retrieves the starting index for the data displayed in the DataTable. This index
     * helps in navigating through pages of data in the DataTable.
     *
     * @return the starting index of the records.
     *
     * @AIGeneratedComment.
     */
    public Integer getStart()
    {
        return start;
    }


    /**
     * Sets the starting point for the data to be displayed in the DataTable. This is used
     * in conjunction with pagination; it indicates the starting index of the records to
     * show.
     *
     * @param start the starting index for the records to display.
     *
     * @AIGeneratedComment.
     */
    public void setStart(Integer start)
    {
        this.start = start;
    }


    /**
     * Retrieves the current length setting of the DataTable. This value is used to
     * determine the number of records to be displayed per page for pagination.
     *
     * @return the number of records to display per page.
     *
     * @AIGeneratedComment.
     */
    public Integer getLength()
    {
        return length;
    }


    /**
     * Sets the length of the data to be displayed in the DataTable. This length is
     * typically used for pagination, indicating how many records to show per page.
     *
     * @param length the number of records to display per page.
     *
     * @AIGeneratedComment.
     */
    public void setLength(Integer length)
    {
        this.length = length;
    }


    /**
     * Retrieves the current search query used for filtering data in the data table. This
     * query corresponds to the user's input for searching the table data.
     *
     * @return The current search string used for filtering the data table.
     *
     * @AIGeneratedComment.
     */
    public String getSearch()
    {
        return search;
    }


    /**
     * Sets the search query for the data table. This query is used to filter the data
     * based on the input string provided.
     *
     * @param search The search string to filter the data table results.
     *
     * @AIGeneratedComment.
     */
    public void setSearch(String search)
    {
        this.search = search;
    }


    /**
     * Checks if regular expression search is enabled for the data table. If enabled,
     * search queries can be processed as regular expressions.
     *
     * @return true if regex search is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isRegex()
    {
        return regex;
    }


    /**
     * Enables or disables the use of regular expressions in search queries for the data
     * table. When enabled, search inputs can be interpreted as regular expressions for
     * more complex search patterns.
     *
     * @param regex A boolean that enables (true) or disables (false) regex search
     *            functionality.
     *
     * @AIGeneratedComment.
     */
    public void setRegex(boolean regex)
    {
        this.regex = regex;
    }


    /**
     * Retrieves the list of column specifications for the data table. These
     * specifications include details about each column's configuration.
     *
     * @return A list of DataTableColumnSpecs objects representing the current column
     *         specifications.
     *
     * @AIGeneratedComment.
     */
    public List<DataTableColumnSpecs> getColumns()
    {
        return columns;
    }


    /**
     * Assigns a list of column specifications to the data table. Each column
     * specification contains details such as column name, type, and other settings.
     *
     * @param columns A list of DataTableColumnSpecs objects to define the columns of the
     *            data table.
     *
     * @AIGeneratedComment.
     */
    public void setColumns(List<DataTableColumnSpecs> columns)
    {
        this.columns = columns;
    }


    /**
     * Retrieves the current ordering specification for the data table columns. This
     * information is used to determine the order in which data is displayed in the table.
     *
     * @return The DataTableColumnSpecs object representing the current column order
     *         specification.
     *
     * @AIGeneratedComment.
     */
    public DataTableColumnSpecs getOrder()
    {
        return order;
    }


    /**
     * Sets the ordering specification for the data table columns. This defines how the
     * data should be ordered in the table when displayed.
     *
     * @param order The DataTableColumnSpecs object that specifies the ordering of
     *            columns.
     *
     * @AIGeneratedComment.
     */
    public void setOrder(DataTableColumnSpecs order)
    {
        this.order = order;
    }


    /**
     * Checks if the global search is enabled for the data table. Global search allows the
     * search functionality to operate across all columns.
     *
     * @return true if global search is enabled, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isGlobalSearch()
    {
        return isGlobalSearch;
    }


    /**
     * Sets the global search flag for the data table. This flag indicates whether the
     * search should be applied globally across all columns.
     *
     * @param isGlobalSearch The boolean value to enable or disable global search.
     *
     * @AIGeneratedComment.
     */
    public void setGlobalSearch(boolean isGlobalSearch)
    {
        this.isGlobalSearch = isGlobalSearch;
    }


    /**
     * Retrieves the maximum number of parameters that will be checked when parsing
     * sortable column information.
     *
     * @return The maximum number of sortable parameters that will be evaluated.
     *
     * @AIGeneratedComment.
     */
    public int getMaxParamsToCheck()
    {
        return maxParamsToCheck;
    }


    /**
     * Sets the maximum number of parameters to check when parsing sortable column
     * information from the request.
     *
     * @param maxParamsToCheck The maximum number of sortable parameters to evaluate.
     *
     * @AIGeneratedComment.
     */
    public void setMaxParamsToCheck(int maxParamsToCheck)
    {
        this.maxParamsToCheck = maxParamsToCheck;
    }


    /**
     * Sets the column ordering based on a provided map. The input map should contain
     * column names as keys and their respective ordering ('asc' or 'desc') as values.
     *
     * @param columnOrdering A map with column names and ordering directions to set.
     *
     * @AIGeneratedComment.
     */
    public void setColumnOrdering(Map<String, String> columnOrdering)
    {
        this.columnOrdering = columnOrdering;
    }


    /**
     * Retrieves the current column ordering mapping. The map contains column names as
     * keys and their respective ordering ('asc' or 'desc') as values.
     *
     * @return The current map of column names to ordering directions.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getColumnOrdering()
    {
        return columnOrdering;
    }

    private String uniqueId;
    private String draw;
    private Integer start;
    private Integer length;
    private String search;
    private boolean regex;
    private List<DataTableColumnSpecs> columns;
    private DataTableColumnSpecs order;
    private boolean isGlobalSearch;
    private int maxParamsToCheck = 0;
    private Map<String, String> columnOrdering;


    /**
     * Constructs a new DataTableRequest object by parsing an HTTP request. The
     * constructor extracts parameters necessary for data table operations such as
     * pagination, sorting, and search.
     *
     * @param request The HTTP request with data table parameters.
     *
     * @AIGeneratedComment.
     */
    public DataTableRequest(HttpServletRequest request)
    {
        prepareDataTableRequest(request);
    }


    /**
     * Prepares the data table request by parsing the HTTP request and setting internal
     * variables. This includes sorting, pagination, and search criteria used for data
     * table operations.
     *
     * @param request The HTTP request with parameters for the data table.
     *
     * @AIGeneratedComment.
     */
    private void prepareDataTableRequest(HttpServletRequest request)
    {
        Enumeration<String> parameterNames = request.getParameterNames();
        if (parameterNames.hasMoreElements())
        {
            this.setStart(Integer.parseInt(request.getParameter(PaginationCriteria.PAGE_NO)));
            this.setLength(Integer.parseInt(request.getParameter(PaginationCriteria.PAGE_SIZE)));
            this.setUniqueId(request.getParameter("_"));
            this.setDraw(request.getParameter(PaginationCriteria.DRAW));
            this.setSearch(request.getParameter("search[value]"));
            this.setRegex(Boolean.valueOf(request.getParameter("search[regex]")));
            List<DataTableColumnSpecs> columns = new ArrayList<DataTableColumnSpecs>();
            if (!DatatableUtil.isObjectEmpty(this.getSearch()))
            {
                this.setGlobalSearch(true);
            }
            maxParamsToCheck = getNumberOfColumns(request);
            Map<Integer, String> mapOfSortOrder = getSortableColumnsIndex(request, maxParamsToCheck);
            Map<String, String> mapOfColumnOrdering = createColumnOrdering(request, mapOfSortOrder);
            for (int i = 0; i < maxParamsToCheck; i++)
            {
                if (null != request.getParameter("columns[" + i + "][data]")
                        && !"null".equalsIgnoreCase(request.getParameter("columns[" + i + "][data]"))
                        && !DatatableUtil.isObjectEmpty(request.getParameter("columns[" + i + "][data]")))
                {
                    DataTableColumnSpecs colSpec = new DataTableColumnSpecs(request, mapOfSortOrder, i);
                    columns.add(colSpec);
                    if (!DatatableUtil.isObjectEmpty(colSpec.getSearch()))
                    {
                        this.setGlobalSearch(false);
                    }
                }
            }
            if (!DatatableUtil.isObjectEmpty(columns))
            {
                this.setColumns(columns);
            }
            if (!DatatableUtil.isObjectEmpty(mapOfColumnOrdering))
            {
                this.setColumnOrdering(mapOfColumnOrdering);
            }
        }
    }


    /**
     * Determines the number of columns present in the data table request. This method
     * parses the request to extract the parameter indicating the number of columns.
     *
     * @param request The HTTP request containing the data table information.
     * @return The number of columns in the data table request.
     *
     * @AIGeneratedComment.
     */
    private int getNumberOfColumns(HttpServletRequest request)
    {
        Pattern p = Pattern.compile("columns\\[[0-9]+\\]\\[data\\]");
        @SuppressWarnings("rawtypes")
        Enumeration params = request.getParameterNames();
        List<String> lstOfParams = new ArrayList<String>();
        while (params.hasMoreElements())
        {
            String paramName = (String) params.nextElement();
            Matcher m = p.matcher(paramName);
            if (m.matches())
            {
                lstOfParams.add(paramName);
            }
        }
        return lstOfParams.size();
    }


    /**
     * Extracts a map of sortable column indexes and their corresponding names from the
     * request. It checks up to a maximum number of parameters specified by
     * maxParamsToCheck.
     *
     * @param request The HTTP request containing the sortable columns information.
     * @param maxParamsToCheck The maximum number of sortable parameters to evaluate.
     * @return A map with column indexes as keys and column names as values.
     *
     * @AIGeneratedComment.
     */
    private Map<Integer, String> getSortableColumnsIndex(HttpServletRequest request, int maxParamsToCheck)
    {
        Map<Integer, String> mapOfSorts = new LinkedHashMap<>();
        for (int i = 0; i < maxParamsToCheck; i++)
        {
            if (null != request.getParameter("order[" + i + "][column]") && !"null".equalsIgnoreCase(request.getParameter("order[" + i + "][column]"))
                    && !DatatableUtil.isObjectEmpty(request.getParameter("order[" + i + "][column]")))
            {
                Integer columnIndex = Integer.parseInt(request.getParameter("order[" + i + "][column]"));
                String sortOrder = request.getParameter("order[" + i + "][dir]");
                logger.trace(" columnIndex :" + columnIndex + " sortOrder :" + sortOrder);
                mapOfSorts.put(columnIndex, sortOrder);
            }
        }
        return mapOfSorts;
    }


    /**
     * Creates a mapping of column names to their respective ordering direction ('asc' or
     * 'desc'). This method reads the sorting parameters from the request and correlates
     * them with the index-to-name mapping.
     *
     * @param request The HTTP request containing sorting parameters.
     * @param mapOfSortOrder A map correlating column indexes to column names.
     * @return A map where the keys are column names and the values are the ordering
     *         directions.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> createColumnOrdering(HttpServletRequest request, Map<Integer, String> mapOfSortOrder)
    {
        String columnName = StringUtils.EMPTY;
        Map<String, String> mapOfColumnOrdering = new LinkedHashMap<>();
        for (Map.Entry<Integer, String> entry : mapOfSortOrder.entrySet())
        {
            Integer key = entry.getKey();
            String value = entry.getValue();
            columnName = request.getParameter("columns[" + key + "][name]");
            if (columnName != null)
            {
                mapOfColumnOrdering.put(columnName, value);
            }
        }
        return mapOfColumnOrdering;
    }


    /**
     * Retrieves the pagination criteria from the HTTP request. This method parses request
     * parameters such as page index, page size, and search criteria to construct a
     * PaginationCriteria object.
     *
     * @return PaginationCriteria object containing the pagination settings extracted from
     *         the request.
     *
     * @AIGeneratedComment.
     */
    public PaginationCriteria getPaginationRequest()
    {
        PaginationCriteria pagination = new PaginationCriteria();
        pagination.setPageNumber(this.getStart());
        pagination.setPageSize(this.getLength());
        SortBy sortBy = null;
        if (!DatatableUtil.isObjectEmpty(this.getOrder()))
        {
            sortBy = new SortBy();
            sortBy.addSort(this.getOrder().getData(), SortOrder.fromValue(this.getOrder().getSortDir()));
        }
        FilterBy filterBy = new FilterBy();
        filterBy.setGlobalSearch(this.isGlobalSearch());
        for (DataTableColumnSpecs colSpec : this.getColumns())
        {
            if (colSpec.isSearchable())
            {
                if (!DatatableUtil.isObjectEmpty(this.getSearch()) || !DatatableUtil.isObjectEmpty(colSpec.getSearch()))
                {
                    filterBy.addFilter(colSpec.getData(), (this.isGlobalSearch()) ? this.getSearch() : colSpec.getSearch());
                }
            }
        }
        pagination.setSortBy(sortBy);
        pagination.setFilterBy(filterBy);
        return pagination;
    }
}