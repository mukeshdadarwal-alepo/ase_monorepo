package com.alepo.se.jmx.helper;

public class TailReturn
{

    private String data;
    private long currentPosition;
    private long endOfFile;


    public String getData()
    {
        String tempData = data.replace("\n", "<br/>");
        return tempData;
    }


    public void setData(String data)
    {
        this.data = data;
    }


    public long getCurrentPosition()
    {
        return currentPosition;
    }


    public void setCurrentPosition(long currentPosition)
    {
        this.currentPosition = currentPosition;
    }


    public String toString()
    {
        return "data: " + data + "\n currentPosition:" + currentPosition;
    }


    public void setEndOfFile(long endOfFile)
    {
        this.endOfFile = endOfFile;
    }


    public long getEndOfFile()
    {
        return endOfFile;
    }
}
