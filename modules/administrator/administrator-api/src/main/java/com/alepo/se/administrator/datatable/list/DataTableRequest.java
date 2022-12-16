package com.alepo.se.administrator.datatable.list;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;


public class DataTableRequest
{

    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(DataTableRequest.class);


    public String getUniqueId()
    {
        return uniqueId;
    }


    public void setUniqueId(String uniqueId)
    {
        this.uniqueId = uniqueId;
    }


    public String getDraw()
    {
        return draw;
    }


    public void setDraw(String draw)
    {
        this.draw = draw;
    }


    public Integer getStart()
    {
        return start;
    }


    public void setStart(Integer start)
    {
        this.start = start;
    }


    public Integer getLength()
    {
        return length;
    }


    public void setLength(Integer length)
    {
        this.length = length;
    }


    public String getSearch()
    {
        return search;
    }


    public void setSearch(String search)
    {
        this.search = search;
    }


    public boolean isRegex()
    {
        return regex;
    }


    public void setRegex(boolean regex)
    {
        this.regex = regex;
    }


    public List<DataTableColumnSpecs> getColumns()
    {
        return columns;
    }


    public void setColumns(List<DataTableColumnSpecs> columns)
    {
        this.columns = columns;
    }


    public DataTableColumnSpecs getOrder()
    {
        return order;
    }


    public void setOrder(DataTableColumnSpecs order)
    {
        this.order = order;
    }


    public boolean isGlobalSearch()
    {
        return isGlobalSearch;
    }


    public void setGlobalSearch(boolean isGlobalSearch)
    {
        this.isGlobalSearch = isGlobalSearch;
    }


    public int getMaxParamsToCheck()
    {
        return maxParamsToCheck;
    }


    public void setMaxParamsToCheck(int maxParamsToCheck)
    {
        this.maxParamsToCheck = maxParamsToCheck;
    }

    /** The unique id. */
    private String uniqueId;
    /** The draw. */
    private String draw;
    /** The start. */
    private Integer start;
    /** The length. */
    private Integer length;
    /** The search. */
    private String search;
    /** The regex. */
    private boolean regex;
    /** The columns. */
    private List<DataTableColumnSpecs> columns;
    /** The order. */
    private DataTableColumnSpecs order;
    /** The is global search. */
    private boolean isGlobalSearch;
    /** The max params to check. */
    private int maxParamsToCheck = 0;


    /**
     * Instantiates a new data table request.
     *
     * @param request the request
     */
    public DataTableRequest(HttpServletRequest request)
    {
        prepareDataTableRequest(request);
    }


    /**
     * Prepare data table request.
     *
     * @param request the request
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
        }
    }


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


    private Map<Integer, String> getSortableColumnsIndex(HttpServletRequest request, int maxParamsToCheck)
    {
        Map<Integer, String> mapOfSorts = new HashMap<>();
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
     * Gets the pagination request.
     *
     * @return the pagination request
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