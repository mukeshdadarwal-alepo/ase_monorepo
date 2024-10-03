package com.alepo.se.utils.logger;

import com.liferay.portal.kernel.log.Log;

import java.io.OutputStream;
import java.util.logging.Level;


/**
 * The LogOutputStream class, extends OutputStream to redirect the output stream to a
 * logger.
 *
 * This class enables the integration of standard output streams with a logging framework,
 * allowing for the output to be logged at a specified level instead of being written
 * directly to the standard output. It is particularly useful in scenarios where legacy
 * code writes to System.out or System.err and there is a need to capture this output in
 * the application's logging system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class LogOutputStream extends OutputStream
{

    private Log logger;
    private Level level;
    StringBuilder stringBuilder;


    /**
     * The constructor for LogOutputStream, creates a new instance with the specified
     * logger and logging level. This allows for immediate logging output at the desired
     * level using the provided logger instance.
     * 
     * @param logger the logger instance for logging output.
     * @param level the initial logging level to be set.
     *
     * @AIGeneratedComment.
     */
    public LogOutputStream(Log logger, Level level)
    {
        this.logger = logger;
        this.level = level;
        stringBuilder = new StringBuilder();
    }


    /**
     * The method setLogger, assigns a new logger instance to this LogOutputStream. This
     * allows for dynamic changes to the logging behavior by switching the logger instance
     * during runtime.
     * 
     * @param logger the new logger to use for logging output.
     *
     * @AIGeneratedComment.
     */
    public void setLogger(Log logger)
    {
        this.logger = logger;
    }


    /**
     * The method getLogger, obtains the logger instance associated with this
     * LogOutputStream. The logger is used to perform actual logging of messages that pass
     * through this stream.
     * 
     * @return The logger instance currently in use.
     *
     * @AIGeneratedComment.
     */
    public Log getLogger()
    {
        return logger;
    }


    /**
     * The method setLevel, sets the logging level for this LogOutputStream. Adjusting the
     * level will filter which types of logging messages are allowed to be written.
     * 
     * @param level the new logging level to set.
     *
     * @AIGeneratedComment.
     */
    public void setLevel(Level level)
    {
        this.level = level;
    }


    /**
     * The method getLevel, retrieves the current logging level of this LogOutputStream.
     * The logging level determines which types of logging messages are permitted to be
     * written.
     * 
     * @return The current logging level.
     *
     * @AIGeneratedComment.
     */
    public Level getLevel()
    {
        return level;
    }


    /**
     * The method write, writes the specified byte to this output stream. This method
     * implements an abstract method from the OutputStream class and is intended for
     * writing a single byte of data.
     * 
     * @param i the byte to be written.
     *
     * @AIGeneratedComment.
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
     * The method flush, ensures that any buffered output data is written out to the
     * underlying output stream. It is typically used to guarantee that all data has been
     * physically written out and is visible for further processing or storage.
     *
     * @AIGeneratedComment.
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