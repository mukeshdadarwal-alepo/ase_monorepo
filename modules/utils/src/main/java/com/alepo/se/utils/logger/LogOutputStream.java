/*
 * Alepo Copyright
 */
package com.alepo.se.utils.logger;

import com.liferay.portal.kernel.log.Log;

import java.io.OutputStream;
import java.util.logging.Level;


/**
 * The class LogOutputStream logs all the bytes written to it as output stream with a
 * specified logging level.
 *
 */
public class LogOutputStream extends OutputStream
{

    /** The logger where to log the written bytes. */
    private Log logger;
    /** The level. */
    private Level level;
    /** The internal memory for the written bytes. */
    StringBuilder stringBuilder;


    /**
     * Creates a new log output stream which logs bytes to specified logger with the
     * specified level.
     *
     * @param logger the logger where to log the written bytes
     * @param level the level
     */
    public LogOutputStream(Log logger, Level level)
    {
        this.logger = logger;
        this.level = level;
        stringBuilder = new StringBuilder();
    }


    /**
     * Sets the logger to log the bytes.
     *
     * @param logger the logger
     */
    public void setLogger(Log logger)
    {
        this.logger = logger;
    }


    /**
     * Returns the logger.
     *
     * @return DOCUMENT ME!
     */
    public Log getLogger()
    {
        return logger;
    }


    /**
     * Sets the logging level.
     *
     * @param level DOCUMENT ME!
     */
    public void setLevel(Level level)
    {
        this.level = level;
    }


    /**
     * Returns the logging level.
     *
     * @return DOCUMENT ME!
     */
    public Level getLevel()
    {
        return level;
    }


    /**
     * Writes a byte to the output stream. This method flushes automatically at the end of
     * a line.
     *
     * @param b DOCUMENT ME!
     */
    public void write(int i)
    {
        char c = (char) i;
        if (c == '\r' || c == '\n')
        {
            if (stringBuilder.length() > 0)
            {
                flush();
                stringBuilder = new StringBuilder();
            }
        }
        else
            stringBuilder.append(c);
    }


    /**
     * Flushes the output stream.
     */
    public void flush()
    {
        // logger.log(level, mem);
        switch (level.intValue())
        {
            case Integer.MIN_VALUE :
            case 800 :
                logger.info(stringBuilder.toString());
                break;
            case 1000 :
                logger.fatal(stringBuilder.toString());
                break;
            case 900 :
                logger.warn(stringBuilder.toString());
                break;
            case 400 :
            case 500 :
                logger.debug(stringBuilder.toString());
                break;
            case Integer.MAX_VALUE :
            default :
                break;
        }
    }
}