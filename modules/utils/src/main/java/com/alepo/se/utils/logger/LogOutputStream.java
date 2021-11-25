/*
 * Alepo Copyright
 */
package com.alepo.se.utils.logger;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/**
 * The class LogOutputStream logs all the bytes written to it as output stream
 * with a specified logging level.
 *
 */
public class LogOutputStream extends OutputStream {

	/** The logger where to log the written bytes. */
	private Logger logger;
	/** The level. */
	private Level level;
	/** The internal memory for the written bytes. */
	private String mem;

	/**
	 * Creates a new log output stream which logs bytes to specified logger with the
	 * specified level.
	 *
	 * @param logger the logger where to log the written bytes
	 * @param level  the level
	 */
	public LogOutputStream(Logger logger, Level level) {
		this.logger = logger;
		this.level = level;
		mem = "";
	}

	/**
	 * Sets the logger to log the bytes.
	 *
	 * @param logger the logger
	 */
	public void setLogger(Logger logger) {
		this.logger = logger;
	}

	/**
	 * Returns the logger.
	 *
	 * @return DOCUMENT ME!
	 */
	public Logger getLogger() {
		return logger;
	}

	/**
	 * Sets the logging level.
	 *
	 * @param level DOCUMENT ME!
	 */
	public void setLevel(Level level) {
		this.level = level;
	}

	/**
	 * Returns the logging level.
	 *
	 * @return DOCUMENT ME!
	 */
	public Level getLevel() {
		return level;
	}

	/**
	 * Writes a byte to the output stream. This method flushes automatically at the
	 * end of a line.
	 *
	 * @param b DOCUMENT ME!
	 */
	public void write(int b) {
		try {
			byte[] bytes = new byte[1];
			bytes[0] = (byte) (b & 0xff);
			mem = mem + new String(bytes, "UTF-8");
			if (mem.endsWith("\n")) {
				mem = mem.substring(0, mem.length() - 1);
				flush();
			}
		} catch (UnsupportedEncodingException ex) {
			logger.error(ex);
		}
	}

	/**
	 * Flushes the output stream.
	 */
	public void flush() {
		logger.log(level, mem);
		mem = "";
	}
}