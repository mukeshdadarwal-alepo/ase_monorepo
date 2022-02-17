package com.alepo.se.jmx.helper;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.RandomAccessFile;


public class FilePaginator
{

    /**
     * @param args
     */
    static Log _logger = LogFactoryUtil.getLog(FilePaginator.class);


    public static TailReturn getReverseChunk(String fileName, int chunkSize, long cursorPosition) throws Exception
    {
        byte[] bytearray = null;
        long fromPos = 0;
        long eof = 0;
        RandomAccessFile raf = new RandomAccessFile(fileName, "r");
        try
        {
            _logger.info("cursorPosition: " + cursorPosition);
            eof = raf.length();
            _logger.info("file length : " + eof);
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
            _logger.info("tailReturn set to : " + tailReturn);
            return tailReturn;
        }
        catch (Exception e)
        {
            _logger.error(e);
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
            _logger.info("cursorPosition: " + cursorPosition);
            eof = raf.length();
            _logger.info("file length : " + raf.length());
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
            _logger.info("tailReturn set to : " + tailReturn);
            return tailReturn;
        }
        catch (Exception e)
        {
            _logger.error(e);
            throw new Exception(e);
        }
        finally
        {
            if (raf != null)
                raf.close();
        }
    }
}