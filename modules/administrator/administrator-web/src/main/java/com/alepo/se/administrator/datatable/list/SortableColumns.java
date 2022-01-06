package com.alepo.se.administrator.datatable.list;

public class SortableColumns
{

    private int index;
    private int name;
    private SortOrder sortDir;


    public int getIndex()
    {
        return index;
    }


    public void setIndex(int index)
    {
        this.index = index;
    }


    public int getName()
    {
        return name;
    }


    public void setName(int name)
    {
        this.name = name;
    }


    public SortOrder getSortDir()
    {
        return sortDir;
    }


    public void setSortDir(SortOrder sortDir)
    {
        this.sortDir = sortDir;
    }
}
