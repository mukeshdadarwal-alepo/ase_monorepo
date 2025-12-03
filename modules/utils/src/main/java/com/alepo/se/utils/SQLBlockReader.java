package com.alepo.se.utils;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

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


/**
 * The SQLBlockReader class is responsible for reading SQL blocks from an input source and
 * processing them into a Properties object. It handles the parsing of SQL script files,
 * identifying separate blocks, handling comments, and resolving any placeholders or
 * substitutions. This class is typically used to read and process SQL scripts for
 * execution in a database environment.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class SQLBlockReader
{

    private final LineNumberReader fReader;
    private final String fConfigFileName;
    private boolean fIsReadingBlockBody;
    private boolean fIsReadingConstants;
    private String fKey;
    private int fBlockStartLineNumber;
    private final Properties fConstants;
    private static final Pattern KEY_NAME_PATTERN = Pattern.compile("(?:[a-zA-Z_]+(?:\\d)*\\.)?(?:[a-zA-Z_]+(?:\\d)*)");
    private static final Pattern SUBSTITUTION_PATTERN = Pattern.compile("(?:\\$\\{)([a-zA-Z_]+(?:\\d)*)(?:\\})");
    private static Log logger = LogFactoryUtil.getLog(SQLBlockReader.class);
    private static final String NEW_LINE = System.getProperty("line.separator");


    /**
     * Constructs a new SQLBlockReader with an InputStream and a reference string. This
     * constructor allows for reading from a provided InputStream, using the reference
     * string for logging or identification purposes.
     *
     * @param inputstream The InputStream from which to read the SQL blocks.
     * @param stringRef The reference string for this reader instance.
     *
     * @AIGeneratedComment.
     */
    public SQLBlockReader(InputStream inputstream, String stringRef)
    {
        fReader = new LineNumberReader(new InputStreamReader(inputstream, Charset.defaultCharset()));
        fConfigFileName = stringRef;
        fConstants = new Properties();
    }


    /**
     * Constructs a new SQLBlockReader with a reference to a file or resource. This
     * constructor initializes the reader with a reference that can be used to locate and
     * process the input.
     *
     * @param stringRef The reference to the file or resource to be read.
     *
     * @AIGeneratedComment.
     */
    public SQLBlockReader(String stringRef)
    {
        fReader = new LineNumberReader(new StringReader(stringRef));
        fConfigFileName = "<file name unspecified>";
        fConstants = new Properties();
    }


    /**
     * Reads and processes the input stream into a set of properties. This method is the
     * main entry point for converting an input stream into a structured Properties
     * object.
     *
     * @return The processed properties.
     * @throws IOException If an I/O error occurs during reading the input stream.
     *
     * @AIGeneratedComment.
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
     * Closes the LineNumberReader resource. This method ensures that the reader resource
     * is properly closed to avoid resource leaks.
     *
     * @param lineNumberReader The LineNumberReader to be closed.
     *
     * @AIGeneratedComment.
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
     * Determines if the given string should be ignored during processing. This method is
     * used to filter out lines that should not be considered for further processing, such
     * as comments or empty lines.
     *
     * @param stringRef The string to be evaluated.
     * @return true if the string is ignorable, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Determines if the current processing context is within a block. This method is used
     * to maintain state during text processing, indicating whether the parser is inside a
     * block of text.
     *
     * @return true if currently processing within a block, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isInBlock()
    {
        return fIsReadingBlockBody || fIsReadingConstants;
    }


    /**
     * Checks if the given string is a comment line. This method is used to determine if a
     * line of text should be ignored during processing because it is a comment.
     *
     * @param stringRef The string to be checked.
     * @return true if the string is a comment, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isComment(String stringRef)
    {
        return stringRef.trim().startsWith("--");
    }


    /**
     * Initiates the processing of a new block of text. This method is called when the
     * start of a new block is identified, setting up any necessary state or storage.
     *
     * @param stringRef The identifier for the new block.
     *
     * @AIGeneratedComment.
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
     * Extracts the block name from the given string. This method is used to identify the
     * name of a block from a line of text, which might be used for processing or
     * categorization.
     *
     * @param stringRef The string containing the block name.
     * @return The extracted block name.
     *
     * @AIGeneratedComment.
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
     * Verifies and returns a valid key name from the provided string. This method might
     * perform checks to ensure that the key name adheres to certain formatting rules.
     *
     * @param stringRef The string to be verified as a key name.
     * @return The verified key name.
     *
     * @AIGeneratedComment.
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
     * Determines if the given string signifies the end of a block of text. This method is
     * used to identify the termination point of a text block during processing.
     *
     * @param stringRef The string to be checked.
     * @return true if the string represents the end of a block, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isEndOfBlock(String stringRef)
    {
        return "}".equals(stringRef.trim());
    }


    /**
     * Adds a single line of text to the provided StringBuilder. This method is a utility
     * function used throughout the class to build up text content incrementally.
     *
     * @param builder The StringBuilder to which the line will be added.
     * @param stringRef The line of text to add.
     *
     * @AIGeneratedComment.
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
     * Appends a line of text to the current block body being constructed. This method is
     * used while building up the content of a block before it is processed or outputted.
     *
     * @param fileBlockString The StringBuilder representing the current block body.
     * @param stringRef The line of text to be appended.
     *
     * @AIGeneratedComment.
     */
    private void addToBlockBody(StringBuilder fileBlockString, String stringRef)
    {
        fileBlockString.append(stringRef);
        fileBlockString.append(NEW_LINE);
    }


    /**
     * Adds a constant value to a collection or storage mechanism within the class. This
     * method is intended to store constants that are used throughout the processing of
     * the blocks.
     *
     * @param stringRef The constant to be added.
     *
     * @AIGeneratedComment.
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
     * Adds a processed string to the result map with a corresponding key. This method is
     * used to store the results of processing, associating them with unique keys for
     * later retrieval.
     *
     * @param stringRef The key under which the result is stored.
     * @param stringRef1 The processed string to be added to the result.
     * @param stringMap The map that stores the results.
     *
     * @AIGeneratedComment.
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
     * Marks the end of a block of text and processes any final adjustments. This method
     * might be used to append any closing statements or perform cleanup after a block has
     * been processed.
     *
     * @param fileBlockString The StringBuilder containing the block of text.
     * @param properties The properties that might influence the block's ending.
     *
     * @AIGeneratedComment.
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
     * Resolves any substitutions in the provided string using the given properties. This
     * method replaces placeholders in the stringRef with actual values from the
     * properties.
     *
     * @param stringRef The string with potential placeholders.
     * @param properties The properties with substitution values.
     * @return The string after substitutions have been applied.
     *
     * @AIGeneratedComment.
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
     * Retrieves the replacement string for a given match found in the text. This method
     * uses the provided properties to resolve the replacement string for a regex match.
     *
     * @param matcher The regex matcher containing the current match.
     * @param properties The properties containing replacement values.
     * @return The replacement string.
     *
     * @AIGeneratedComment.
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
     * Reports the current line number being processed. This method is used for logging
     * and error reporting to help identify the location of issues in the source file.
     *
     * @return The current line number as a string.
     *
     * @AIGeneratedComment.
     */
    private String reportLineNumber()
    {
        return new StringBuilder().append("[").append(fConfigFileName).append(":").append(Integer.toString(fReader.getLineNumber())).append("] ")
                .toString();
    }


    /**
     * Provides the starting line number of the current block being processed. This method
     * is used for reporting and debugging purposes to indicate where a block of code
     * starts in a file.
     *
     * @return The starting line number as a string.
     *
     * @AIGeneratedComment.
     */
    private String reportBlockStartLineNumber()
    {
        return new StringBuilder().append("[").append(fConfigFileName).append(":").append(Integer.toString(fBlockStartLineNumber)).append("] ")
                .toString();
    }


    /**
     * Converts the given object to a string and surrounds it with quotes. This is
     * typically used for formatting output for logging or debugging purposes.
     *
     * @param object The object to be quoted.
     * @return A string representation of the object enclosed in quotes.
     *
     * @AIGeneratedComment.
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
     * Determines if the provided string has actual text content. This method checks for
     * non-null, non-empty strings that are not just whitespace.
     *
     * @param stringRef The string to be evaluated.
     * @return true if the string has content, false if it's null, empty, or only
     *         whitespace.
     *
     * @AIGeneratedComment.
     */
    public static boolean textHasContent(String stringRef)
    {
        return !StringUtils.isBlank(stringRef.trim());
    }


    /**
     * Checks if the given string matches the pattern provided. This method is a utility
     * function to simplify regex pattern matching.
     *
     * @param pattern The compiled regex pattern.
     * @param stringRef The string to be checked against the pattern.
     * @return true if the string matches the pattern, false otherwise.
     *
     * @AIGeneratedComment.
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