package com.alepo.se.administrator.datatable.list;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;


/**
 * The PaginationCriteria class, used to encapsulate pagination parameters.
 *
 * This class provides methods to set and get pagination details such as page number and
 * page size. It is commonly used in services that require pagination functionality to
 * handle large sets of data efficiently.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PaginationCriteria
{

    private Integer pageNumber;
    private Integer pageSize;
    private Integer totalRecords;
    private SortBy sortBy;
    private FilterBy filterBy;


    /**
     * Retrieves the current page number. This method returns the page number that is
     * currently being viewed in a paginated list.
     *
     * @return The current page number.
     *
     * @AIGeneratedComment.
     */
    public Integer getPageNumber()
    {
        return (null == pageNumber) ? 0 : pageNumber;
    }


    /**
     * Sets the current page number to the specified value. This method is used in
     * pagination to navigate to a particular page in a list of items.
     *
     * @param pageNumber The page number to navigate to.
     *
     * @AIGeneratedComment.
     */
    public void setPageNumber(Integer pageNumber)
    {
        this.pageNumber = pageNumber;
    }


    /**
     * Retrieves the current page size. This method returns the number of items that are
     * set to be displayed on a single page of a paginated list.
     *
     * @return The number of items per page.
     *
     * @AIGeneratedComment.
     */
    public Integer getPageSize()
    {
        return (null == pageSize) ? 10 : pageSize;
    }


    /**
     * Sets the size of the page to the specified number of items. This method is used to
     * define how many records should be displayed on a single page of a paginated list.
     *
     * @param pageSize The number of items that should be displayed on one page.
     *
     * @AIGeneratedComment.
     */
    public void setPageSize(Integer pageSize)
    {
        this.pageSize = pageSize;
    }


    /**
     * Retrieves the total number of records. This method is used to obtain the total
     * record count which is utilized for paginating query results.
     *
     * @return The total number of records as an Integer, which may be null if not set.
     *
     * @AIGeneratedComment.
     */
    public Integer getTotalRecords()
    {
        return totalRecords;
    }


    /**
     * Sets the total number of records for pagination purposes. This method is used to
     * define the total record count which is often used in conjunction with limit and
     * offset parameters for paginating query results.
     *
     * @param totalRecords The total number of records as an Integer.
     *
     * @AIGeneratedComment.
     */
    public void setTotalRecords(Integer totalRecords)
    {
        this.totalRecords = totalRecords;
    }


    /**
     * Retrieves the current sorting criteria. This method returns the SortBy object which
     * contains the sort parameters currently set for the SQL query.
     *
     * @return The current SortBy object, which may be null if no sort criteria are set.
     *
     * @AIGeneratedComment.
     */
    public SortBy getSortBy()
    {
        return sortBy;
    }


    /**
     * Sets the sorting criteria for the query. This method allows setting the sort
     * parameters which will be used to construct the ORDER BY clause of an SQL query.
     *
     * @param sortBy The SortBy object containing the sort criteria.
     *
     * @AIGeneratedComment.
     */
    public void setSortBy(SortBy sortBy)
    {
        this.sortBy = sortBy;
    }


    /**
     * Retrieves the current filter criteria. This method returns the FilterBy object
     * which contains the filter parameters currently set for the SQL query.
     *
     * @return The current FilterBy object, which may be null if no filter criteria are
     *         set.
     *
     * @AIGeneratedComment.
     */
    public FilterBy getFilterBy()
    {
        return filterBy;
    }


    /**
     * Sets the filter criteria for the query. This method allows setting the filter
     * parameters which will be used to construct the WHERE clause of an SQL query.
     *
     * @param filterBy The FilterBy object containing the filter criteria.
     *
     * @AIGeneratedComment.
     */
    public void setFilterBy(FilterBy filterBy)
    {
        this.filterBy = filterBy;
    }


    /**
     * Checks if the filter criteria are empty. This method is used to determine whether
     * any filter parameters have been set before constructing the WHERE clause.
     *
     * @return true if no filter criteria have been set, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isFilterByEmpty()
    {
        if (null == filterBy || null == filterBy.getMapOfFilters() || filterBy.getMapOfFilters().size() == 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Checks if the sorting criteria are empty. This method is used to determine whether
     * any sort parameters have been set before constructing the ORDER BY clause.
     *
     * @return true if no sorting criteria have been set, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isSortByEmpty()
    {
        if (null == sortBy || null == sortBy.getSortBys() || sortBy.getSortBys().size() == 0)
        {
            return true;
        }
        return false;
    }


    /**
     * Constructs the WHERE clause for SQL queries based on the current filter
     * configuration. This method generates the necessary SQL query part to filter the
     * results according to the specified filter criteria. If no filters are defined, an
     * empty string is returned.
     *
     * @return The WHERE clause of an SQL query, or an empty string if filter criteria are
     *         not set.
     *
     * @AIGeneratedComment.
     */
    public String getFilterByClause()
    {
        StringBuilder fbsb = null;
        if (!isFilterByEmpty())
        {
            Iterator<Entry<String, String>> fbit = filterBy.getMapOfFilters().entrySet().iterator();
            while (fbit.hasNext())
            {
                Map.Entry<String, String> pair = fbit.next();
                if (null == fbsb)
                {
                    fbsb = new StringBuilder();
                    fbsb.append(BRKT_OPN);
                    fbsb.append(SPACE).append(BRKT_OPN).append(pair.getKey()).append(LIKE_PREFIX).append(pair.getValue()).append(LIKE_SUFFIX)
                            .append(BRKT_CLS);
                }
                else
                {
                    fbsb.append(filterBy.isGlobalSearch() ? OR : AND).append(BRKT_OPN).append(pair.getKey()).append(LIKE_PREFIX)
                            .append(pair.getValue()).append(LIKE_SUFFIX).append(BRKT_CLS);
                }
            }
            fbsb.append(BRKT_CLS);
        }
        return (null == fbsb) ? BLANK : fbsb.toString();
    }


    /**
     * Retrieves the ORDER BY clause for SQL queries based on the current sorting
     * configuration. The method constructs a part of the SQL query that orders the
     * results according to the specified sort criteria. If no sorting is defined, an
     * empty string is returned.
     *
     * @return The ORDER BY clause of an SQL query, or an empty string if sorting criteria
     *         are not set.
     *
     * @AIGeneratedComment.
     */
    public String getOrderByClause()
    {
        StringBuilder sbsb = null;
        if (!isSortByEmpty())
        {
            Iterator<Entry<String, SortOrder>> sbit = sortBy.getSortBys().entrySet().iterator();
            while (sbit.hasNext())
            {
                Map.Entry<String, SortOrder> pair = sbit.next();
                if (null == sbsb)
                {
                    sbsb = new StringBuilder();
                    sbsb.append(ORDER_BY).append(pair.getKey()).append(SPACE).append(pair.getValue());
                }
                else
                {
                    sbsb.append(COMMA).append(pair.getKey()).append(SPACE).append(pair.getValue());
                }
            }
        }
        return (null == sbsb) ? BLANK : sbsb.toString();
    }

    private static final String BLANK = "";
    private static final String SPACE = " ";
    private static final String LIKE_PREFIX = " LIKE '%";
    private static final String LIKE_SUFFIX = "%' ";
    private static final String AND = " AND ";
    private static final String OR = " OR ";
    private static final String ORDER_BY = " ORDER BY ";
    private static final String BRKT_OPN = " ( ";
    private static final String BRKT_CLS = " ) ";
    private static final String COMMA = " , ";
    public static final String PAGE_NO = "start";
    public static final String PAGE_SIZE = "length";
    public static final String DRAW = "draw";
}