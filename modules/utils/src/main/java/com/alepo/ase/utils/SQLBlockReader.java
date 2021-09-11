/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class SQLBlockReader is used as a access point to read a SQL block. 
 * 
 *
 * @SuppressWarnings(PMD.TooManyMethods)
 */
public final class SQLBlockReader
{

    /** The reader. */
    private final LineNumberReader fReader;
    /** The config file name. */
    private final String fConfigFileName;
    /** The is reading block body. */
    private boolean fIsReadingBlockBody;
    /** The is reading constants. */
    private boolean fIsReadingConstants;
    /** The key. */
    private String fKey;
    /** The block start line number. */
    private int fBlockStartLineNumber;
    /** The constants. */
    private final Properties fConstants;
    /** The Constant KEY_NAME_PATTERN. */
    private static final Pattern KEY_NAME_PATTERN = Pattern.compile("(?:[a-zA-Z_]+(?:\\d)*\\.)?(?:[a-zA-Z_]+(?:\\d)*)");
    /** The Constant SUBSTITUTION_PATTERN. */
    private static final Pattern SUBSTITUTION_PATTERN = Pattern.compile("(?:\\$\\{)([a-zA-Z_]+(?:\\d)*)(?:\\})");
    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(SQLBlockReader.class);
    /** The Constant NEW_LINE. */
    private static final String NEW_LINE = System.getProperty("line.separator");


    /**
     * Instantiates a new SQL block reader based on input stream and string.
     *
     * @param inputstream the inputstream
     * @param stringRef the s
     */
    public SQLBlockReader(InputStream inputstream, String stringRef)
    {
        fReader = new LineNumberReader(new InputStreamReader(inputstream, Charset.defaultCharset()));
        fConfigFileName = stringRef;
        fConstants = new Properties();
    }


    /**
     * Instantiates a new SQL block reader based on string.
     *
     * @param stringRef the s
     */
    public SQLBlockReader(String stringRef)
    {
        fReader = new LineNumberReader(new StringReader(stringRef));
        fConfigFileName = "<file name unspecified>";
        fConstants = new Properties();
    }


    /**
     * Reads and returns the properties.
     *
     * @return the properties
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public Properties read() throws IOException
    {
        logger.info(new StringBuilder().append("Reading text block file : ").append(quote(fConfigFileName)).toString());
        Properties properties = new Properties();
        StringBuilder fileBlockBody = new StringBuilder();
        do
        {
            String lineString = fReader.readLine();
            if (lineString == null)
            {
                break;
            }
            if (!isIgnorable(lineString))
            {
                if (isInBlock())
                {
                    addLine(fileBlockBody, lineString);
                }
                else if (isEndOfBlock(lineString))
                {
                    endBlock(fileBlockBody, properties);
                }
                else
                {
                    startBlock(lineString);
                }
            }
        }
        while (true);
        closeReader(fReader);
        return properties;
    }


    /**
     * Closes the reader.
     *
     * @param lineNumberReader the line number reader
     */
    private void closeReader(LineNumberReader lineNumberReader)
    {
        try
        {
            lineNumberReader.close();
        }
        catch (IOException ex)
        {
            logger.error("Failed to close reader");
        }
    }


    /**
     * Checks whether the parameter is ignorable.
     *
     * @param stringRef the s
     * @return true, if is ignorable
     */
    private boolean isIgnorable(String stringRef)
    {
        boolean flag;
        if (isInBlock())
        {
            flag = isComment(stringRef);
        }
        else
        {
            flag = !textHasContent(stringRef) || isComment(stringRef);
        }
        return flag;
    }


    /**
     * Checks the value in block.
     *
     * @return true, if is in block
     */
    private boolean isInBlock()
    {
        return fIsReadingBlockBody || fIsReadingConstants;
    }


    /**
     * Checks whether the value is comment.
     *
     * @param stringRef the s
     * @return true, if is comment
     */
    private boolean isComment(String stringRef)
    {
        return stringRef.trim().startsWith("--");
    }


    /**
     * Starts the block.
     *
     * @param stringRef the s
     */
    private void startBlock(String stringRef)
    {
        fBlockStartLineNumber = fReader.getLineNumber();
        fKey = getBlockName(stringRef);
        if ("constants".equalsIgnoreCase(fKey))
        {
            fIsReadingConstants = true;
            fIsReadingBlockBody = false;
        }
        else
        {
            fIsReadingBlockBody = true;
            fIsReadingConstants = false;
        }
    }


    /**
     * Returns the block name.
     *
     * @param stringRef the s
     * @return the block name
     */
    private String getBlockName(String stringRef)
    {
        int index = stringRef.indexOf('{');
        if (index == -1)
        {
            throw new IllegalArgumentException(
                    new StringBuilder().append(reportLineNumber()).append("Expecting to find line defining a block, containing a trailing ")
                            .append(quote("{")).append(". Found this line instead : ").append(quote(stringRef)).toString());
        }
        else
        {
            String stringRef1 = stringRef.substring(0, index).trim();
            return verifiedKeyName(stringRef1);
        }
    }


    /**
     * Verifies the key name.
     *
     * @param stringRef the s
     * @return the string
     */
    private String verifiedKeyName(String stringRef)
    {
        if (matches(KEY_NAME_PATTERN, stringRef))
        {
            return stringRef;
        }
        else
        {
            String s1 = new StringBuilder().append(reportLineNumber()).append("The name ").append(quote(stringRef))
                    .append(" is not in the expected syntax. ").append("It does not match the regular expression ").append(KEY_NAME_PATTERN.pattern())
                    .toString();
            throw new IllegalArgumentException(s1);
        }
    }


    /**
     * Checks the parameter is in the end of block.
     *
     * @param stringRef the s
     * @return true, if is end of block
     */
    private boolean isEndOfBlock(String stringRef)
    {
        return "}".equals(stringRef.trim());
    }


    /**
     * Adds the line.
     *
     * @param builder the builder
     * @param stringRef the s
     */
    private void addLine(StringBuilder builder, String stringRef)
    {
        if (fIsReadingBlockBody)
        {
            addToBlockBody(builder, stringRef);
        }
        else if (fIsReadingConstants)
        {
            addConstant(stringRef);
        }
    }


    /**
     * Adds the value to block body.
     *
     * @param fileBlockString the file block string
     * @param stringRef the s
     */
    private void addToBlockBody(StringBuilder fileBlockString, String stringRef)
    {
        fileBlockString.append(stringRef);
        fileBlockString.append(NEW_LINE);
    }


    /**
     * Adds the constant.
     *
     * @param stringRef the s
     */
    private void addConstant(String stringRef)
    {
        int index = stringRef.indexOf('=');
        if (index == -1)
        {
            String stringRef1 = new StringBuilder().append(reportLineNumber()).append("Cannot find expected constants separator character : ")
                    .append(quote("=")).toString();
            throw new IllegalAccessError(stringRef1);
        }
        else
        {
            String stringRef2 = verifiedKeyName(stringRef.substring(0, index).trim());
            String stringRef3 = stringRef.substring(index + 1).trim();
            addToResult(stringRef2, stringRef3, fConstants);
            return;
        }
    }


    /**
     * Adds the value to result.
     *
     * @param stringRef the s
     * @param stringRef1 the s1
     * @param stringMap the map
     */
    private void addToResult(String stringRef, String stringRef1, Map stringMap)
    {
        if (stringMap.containsKey(stringRef))
        {
            logger.info(new StringBuilder().append("DUPLICATE Value found for this Block Name or constant name ").append(quote(stringRef))
                    .append(". This almost always indicates an error.").toString());
        }
        stringMap.put(stringRef, stringRef1);
    }


    /**
     * Ends the block.
     *
     * @param fileBlockString the file block string
     * @param properties the properties
     */
    private void endBlock(StringBuilder fileBlockString, Properties properties)
    {
        if (fIsReadingBlockBody)
        {
            String stringRef = resolveAnySubstitutions(fileBlockString.toString().trim(), properties);
            addToResult(fKey, stringRef, properties);
        }
        fIsReadingBlockBody = false;
        fIsReadingConstants = false;
        fBlockStartLineNumber = 0;
    }


    /**
     * Resolves the substitutions.
     *
     * @param stringRef the s
     * @param properties the properties
     * @return the string
     */
    private String resolveAnySubstitutions(String stringRef, Properties properties)
    {
        StringBuffer stringbuffer = new StringBuffer();
        Matcher matcher;
        for (matcher = SUBSTITUTION_PATTERN.matcher(stringRef); matcher.find(); matcher.appendReplacement(stringbuffer,
                getReplacement(matcher, properties)))
        {
        }
        matcher.appendTail(stringbuffer);
        return stringbuffer.toString();
    }


    /**
     * Gets the replacement.
     *
     * @param matcher the matcher
     * @param properties the properties
     * @return the replacement
     */
    private String getReplacement(Matcher matcher, Properties properties)
    {
        String stringRef = matcher.group(1);
        String stringRef1 = properties.getProperty(stringRef);
        if (!textHasContent(stringRef1))
        {
            stringRef1 = fConstants.getProperty(stringRef);
        }
        if (textHasContent(stringRef1))
        {
            logger.info(new StringBuilder().append("Replacement for ").append(quote(stringRef)).append(" is ").append(quote(stringRef1)).toString());
            return stringRef1;
        }
        else
        {
            throw new IllegalArgumentException(new StringBuilder().append(reportBlockStartLineNumber()).append("The substitution variable ${")
                    .append(stringRef).append("} is not defined. Substitution variables must be defined before they ")
                    .append("are referenced. Please correct the ordering problem.").toString());
        }
    }


    /**
     * Reports the line number.
     *
     * @return the string
     */
    private String reportLineNumber()
    {
        return new StringBuilder().append("[").append(fConfigFileName).append(":").append(Integer.toString(fReader.getLineNumber())).append("] ")
                .toString();
    }


    /**
     * Reports the block starting with line number.
     *
     * @return the string
     */
    private String reportBlockStartLineNumber()
    {
        return new StringBuilder().append("[").append(fConfigFileName).append(":").append(Integer.toString(fBlockStartLineNumber)).append("] ")
                .toString();
    }


    /**
     * Returns the quote.
     *
     * @param object the obj
     * @return the string
     */
    public static String quote(Object object)
    {
        String stringRef = "EXCEPTION OCCURED";
        try
        {
            stringRef = new StringBuilder().append("'").append(String.valueOf(object)).append("'").toString();
        }
        catch (RuntimeException throwable)
        {
            logger.trace(throwable);
        }
        catch (Exception throwable)
        {
            logger.trace(throwable);
        }
        return stringRef;
    }


    /**
     * Returns the text containing content.
     *
     * @param stringRef the s
     * @return true, if successful
     */
    public static boolean textHasContent(String stringRef)
    {
        return !StringUtils.isBlank(stringRef.trim());
    }


    /**
     * Returns the value if it matches the pattern.
     *
     * @param pattern the pattern
     * @param stringRef the s
     * @return true, if successful
     */
    public static boolean matches(Pattern pattern, String stringRef)
    {
        if (stringRef == null)
        {
            return false;
        }
        else
        {
            Matcher matcher = pattern.matcher(stringRef);
            return matcher.matches();
        }
    }
}