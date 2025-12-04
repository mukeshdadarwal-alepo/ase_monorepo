package com.alepo.jmx.helper;

import java.util.logging.Logger;

import com.alepo.jmx.beans.AlepoConfiguration;

import java.io.RandomAccessFile;


public class FilePaginator
{

    /**
     * @param args
     */
    static Logger log = Logger.getLogger(FilePaginator.class.getName());


    public static TailReturn getReverseChunk(String fileName, int chunkSize, long cursorPosition) throws Exception
    {
        byte[] bytearray = null;
        long fromPos = 0;
        long eof = 0;
        RandomAccessFile raf = new RandomAccessFile(fileName, "r");
        try
        {
            log.info("cursorPosition: " + cursorPosition);
            eof = raf.length();
            log.info("file length : " + eof);
            if (cursorPosition <= 0)
            {
                // rotate to EOF
                cursorPosition = eof;
            }
            if (cursorPosition >= eof)
            {
                fromPos = eof - chunkSize;
                if (fromPos < 0)
                    fromPos = 0;
            }
            else
            {
                if ((cursorPosition - chunkSize) > 0)
                {
                    fromPos = (cursorPosition - chunkSize);
                }
                else
                {
                    fromPos = 0;
                }
            }
            if (chunkSize > eof)
                chunkSize = (int) eof;
            raf.seek(fromPos);
            if (chunkSize > 0)
            {
                bytearray = new byte[chunkSize];
                raf.readFully(bytearray);
            }
            TailReturn tailReturn = new TailReturn();
            tailReturn.setCurrentPosition(fromPos);
            if (bytearray != null)
                tailReturn.setData(new String(bytearray));
            else
                tailReturn.setData("");
            tailReturn.setEndOfFile(eof);
            log.info("tailReturn set to : " + tailReturn);
            return tailReturn;
        }
        catch (Exception e)
        {
            log.severe(e.getMessage());
            throw new Exception(e);
        }
        finally
        {
            if (raf != null)
                raf.close();
        }
    }


    public static TailReturn getForwardChunk(String fileName, int chunkSize, long cursorPosition) throws Exception
    {
        byte[] bytearray = new byte[0];
        long fromPos = 0;
        long eof = 0;
        RandomAccessFile raf = new RandomAccessFile(fileName, "r");
        try
        {
            log.info("cursorPosition: " + cursorPosition);
            eof = raf.length();
            log.info("file length : " + raf.length());
            if (cursorPosition >= eof)
            {
                cursorPosition = 0;
            }
            if (cursorPosition <= 0)
            {
                fromPos = 0;
                if (chunkSize > eof)
                {
                    chunkSize = (int) eof;
                }
            }
            else
            {
                fromPos = cursorPosition;
                if (cursorPosition + chunkSize > eof)
                {
                    chunkSize = (int) (eof - cursorPosition);
                }
                raf.seek(fromPos);
            }
            if (chunkSize > 0)
            {
                bytearray = new byte[chunkSize];
                raf.readFully(bytearray);
            }
            TailReturn tailReturn = new TailReturn();
            tailReturn.setCurrentPosition(fromPos + chunkSize);
            tailReturn.setData(new String(bytearray));
            log.info("tailReturn set to : " + tailReturn);
            return tailReturn;
        }
        catch (Exception e)
        {
            log.severe(e.getMessage());
            throw new Exception(e);
        }
        finally
        {
            if (raf != null)
                raf.close();
        }
    }
}