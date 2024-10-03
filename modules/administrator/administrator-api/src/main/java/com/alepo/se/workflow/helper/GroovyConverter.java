package com.alepo.se.workflow.helper;

import java.io.StringReader;
import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;
import org.codehaus.groovy.antlr.SourceBuffer;
import org.codehaus.groovy.antlr.UnicodeEscapingReader;
import org.codehaus.groovy.antlr.UnicodeLexerSharedInputState;
import org.codehaus.groovy.antlr.parser.GroovyLexer;
import org.codehaus.groovy.antlr.parser.GroovyRecognizer;
import org.codehaus.groovy.antlr.parser.GroovyTokenTypes;
import org.codehaus.groovy.syntax.SyntaxException;

import groovyjarjarantlr.ASTFactory;
import groovyjarjarantlr.CommonAST;
import groovyjarjarantlr.RecognitionException;
import groovyjarjarantlr.TokenStreamException;
import groovyjarjarantlr.TokenStreamRecognitionException;
import groovyjarjarantlr.collections.AST;


/**
 * The GroovyConverter class, responsible for converting Groovy code to a different
 * format.
 *
 * This class implements the GroovyTokenTypes interface and provides functionality to
 * parse Groovy code, extract import statements, and manipulate the code structure. It is
 * designed to be used in scenarios where Groovy code needs to be converted or processed
 * in a way that requires understanding and modifying its syntax and structure.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
// TODO: compilations to be resolved
public class GroovyConverter implements GroovyTokenTypes
{

    /**
     * Extracts import statements from the provided content string. This method identifies
     * and extracts all import statements from the given content, returning them as an
     * ArrayList of strings. This is typically the first step in processing the contents
     * of a file that is being converted.
     *
     * @param contents The content from which to extract import statements.
     * @return An ArrayList containing the extracted import statements.
     *
     * @AIGeneratedComment.
     */
    public static ArrayList<String> extractImports(String contents)
    {
        /**
         * A buffer to hold source code data for processing. The SourceBuffer is used to
         * store the contents of the source code as it is being read and manipulated by
         * the converter. It provides a mechanism to access and modify the code during the
         * conversion process.
         *
         * @AIGeneratedComment.
         */
        final SourceBuffer sourceBuffer = new SourceBuffer();
        UnicodeEscapingReader unicodeReader = new UnicodeEscapingReader(new StringReader(contents), sourceBuffer);
        UnicodeLexerSharedInputState inputState = new UnicodeLexerSharedInputState(unicodeReader);
        GroovyLexer lexer = new GroovyLexer(inputState);
        unicodeReader.setLexer(lexer);
        GroovyRecognizer parser = GroovyRecognizer.make(lexer);
        parser.setSourceBuffer(sourceBuffer);
        // start parsing at the compilationUnit rule
        try
        {
            parser.compilationUnit();
        }
        catch (TokenStreamRecognitionException tsre)
        {
            RecognitionException exception = tsre.recog;
            SyntaxException se = new SyntaxException(exception.getMessage(), exception, exception.getLine(), exception.getColumn());
            se.setFatal(true);
        }
        catch (RecognitionException e)
        {
            SyntaxException se = new SyntaxException(e.getMessage(), e, e.getLine(), e.getColumn());
            se.setFatal(true);
        }
        catch (TokenStreamException e)
        {
        }
        return parseTree(parser.getAST(), parser.getTokenNames());
    }


    /**
     * Parses the given abstract syntax tree (AST) and extracts token names. This method
     * walks through the AST and collects the names of the tokens it encounters, storing
     * them in an ArrayList for further processing.
     *
     * @param t The AST to be parsed.
     * @param tokenNames An array of token names used for parsing the AST.
     * @return An ArrayList containing the names of the tokens found in the AST.
     *
     * @AIGeneratedComment.
     */
    private static ArrayList<String> parseTree(AST t, String[] tokenNames)
    {
        String packageName = "";
        String className = "";
        ((CommonAST) t).setVerboseStringConversion(true, tokenNames);
        ASTFactory factory = new ASTFactory();
        AST r = factory.create(0, "AST ROOT");
        r.setFirstChild(t);
        // displayFrame(r);
        AST c = r.getFirstChild();
        // for each child...
        ArrayList<String> imports = new ArrayList<String>();
        while (c != null)
        {
            int type = c.getType();
            switch (type)
            {
                case PACKAGE_DEF :
                    packageName = getFormattedImport(c);
                    break;
                case IMPORT :
                    // get the import in the format "java.io.File"
                    String importText = getFormattedImport(c);
                    // add this import
                    imports.add(importText);
                    break;
                default :
                    break;
            }
            c = c.getNextSibling();
        } // end for each child
        return imports;
    }


    /**
     * Retrieves a formatted import statement from the abstract syntax tree (AST) root
     * node. This utility method formats a single import statement based on the structure
     * of the AST provided.
     *
     * @param root The root node of the AST representing the import statement to format.
     * @return A formatted import statement as a String.
     *
     * @AIGeneratedComment.
     */
    private static String getFormattedImport(AST root)
    {
        // get the import in the format "java.io.File."
        String importText = parseImport(root);
        // trim off the last character making it "java.io.File"
        importText = importText.substring(0, importText.length() - 1);
        return importText;
    }


    /**
     * Parses the import statements from the abstract syntax tree (AST) root node. This
     * method traverses the AST to extract import statements and formats them into a
     * single string.
     *
     * @param root The root node of the AST from which to extract import statements.
     * @return A string containing all the parsed import statements.
     *
     * @AIGeneratedComment.
     */
    private static String parseImport(AST root)
    {
        String returner = "";
        AST c = root.getFirstChild();
        // for each child...
        while (c != null)
        {
            int type = c.getType();
            if (type == DOT)
            {
                returner = parseImport(c);
            }
            else
            {
                if (!c.getText().equals(""))
                {
                    returner += c.getText() + ".";
                }
            }
            c = c.getNextSibling();
        } // end for each child
        return returner;
    }


    /**
     * Converts the contents of a given string by extracting and reformatting imports
     * while preserving the method definition and return statement. This method is a
     * high-level function that orchestrates the extraction of import statements, their
     * removal, and their subsequent addition in a specific format to the content.
     *
     * @param contents The original content to be converted.
     * @param methodDefinition The method definition that should not be altered.
     * @param returnStatement The return statement that should not be altered.
     * @return The converted content with formatted imports and unaltered method
     *         definition and return statement.
     *
     * @AIGeneratedComment.
     */
    public static String convertContents(String contents, String methodDefinition, String returnStatement)
    {
        ArrayList<String> extractImports = extractImports(contents);
        StringBuilder importAppend = new StringBuilder();
        return removeAndCreateAppendImports(extractImports, contents, importAppend, methodDefinition, returnStatement);
    }


    /**
     * Removes the imports from the content and appends them to the importAppend
     * StringBuilder. This method processes the extracted imports, removes them from the
     * original content, and then appends them in a formatted way to the importAppend
     * StringBuilder. It also ensures that the method definition and return statement are
     * preserved during this process.
     *
     * @param extractImports The list of extracted import statements to be processed.
     * @param _contents The original content from which imports are to be removed.
     * @param importAppend The StringBuilder to which the formatted imports will be
     *            appended.
     * @param methodDefinition The method definition that needs to be kept intact.
     * @param returnStatement The return statement that needs to be kept intact.
     * @return The modified content with imports removed and appended to the importAppend.
     *
     * @AIGeneratedComment.
     */
    private static String removeAndCreateAppendImports(ArrayList<String> extractImports, String _contents, StringBuilder importAppend,
            String methodDefinition, String returnStatement)
    {
        String contents = _contents;
        for (String importLine : extractImports)
        {
            String pattern = "import[ ]+" + importLine + ";";
            importAppend.append("import " + importLine + "; \n");
            contents = contents.replaceAll(pattern, "");
        }
        StringBuilder contentsBuilder = new StringBuilder();
        contentsBuilder.append(importAppend);
        contentsBuilder.append(methodDefinition + "{ " + " \n");
        contentsBuilder.append(contents + " \n");
        if (StringUtils.isNotBlank(returnStatement))
        {
            contentsBuilder.append(returnStatement + " \n");
        }
        contentsBuilder.append("}");
        return contentsBuilder.toString();
    }
}