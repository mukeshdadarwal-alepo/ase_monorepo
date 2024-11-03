package com.alepo.crm.provisioning.client;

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
 * The GroovyConverter class is responsible for converting Groovy code to a standardized
 * format. It implements the GroovyTokenTypes interface to utilize specific token types
 * during the conversion process. This class provides methods to parse and transform
 * Groovy code, ensuring consistency and adherence to coding standards.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class GroovyConverter implements GroovyTokenTypes
{

    /**
     * Extracts all import statements from the given content string. This static method
     * scans the provided code content and collects all import statements into a list. It
     * is useful for code analysis, refactoring, or reorganizing imports.
     *
     * @param contents The string content of a code file from which to extract import
     *            statements.
     * @return A list of import statements found in the content.
     *
     * @AIGeneratedComment.
     */
    public static ArrayList<String> extractImports(String contents)
    /**
     * A buffer for holding the source code during the conversion process. The
     * SourceBuffer is used to accumulate the text of the source code as it is being
     * processed, allowing for modifications and transformations to be applied.
     *
     * @AIGeneratedComment.
     */
    {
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
            RecognitionException e = tsre.recog;
            SyntaxException se = new SyntaxException(e.getMessage(), e, e.getLine(), e.getColumn());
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
     * Parses the abstract syntax tree (AST) to extract token names. This method traverses
     * the AST and collects the names of the tokens it encounters into a list. It is a
     * utility function used to analyze the structure of the code represented by the AST.
     *
     * @param t The AST to be parsed.
     * @param tokenNames An array of token names used for parsing the AST.
     * @return A list of strings representing the names of the tokens found in the AST.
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
            }
            c = c.getNextSibling();
        } // end for each child
        return imports;
    }


    /**
     * Retrieves a formatted import statement from the abstract syntax tree (AST). This
     * method is used for generating a standardized import statement string based on the
     * structure of the AST.
     *
     * @param root The root node of the AST from which to extract the import statement.
     * @return A string containing the formatted import statement.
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
     * Parses the import statements from the abstract syntax tree (AST) of a file. This
     * method extracts the import statements and formats them into a single string. It is
     * used to analyze and manipulate the import statements of a file programmatically.
     *
     * @param root The root of the abstract syntax tree representing the file's contents.
     * @return A string representing the formatted import statements extracted from the
     *         AST.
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
                returner = parseImport(c);
            else
            {
                if (!c.getText().equals(""))
                    returner += c.getText() + ".";
            }
            c = c.getNextSibling();
        } // end for each child
        return returner;
    }


    /**
     * Converts the contents of a file by updating method definitions and return
     * statements. This method is responsible for transforming the code to match a
     * specific format or set of coding standards. It may adjust method signatures and
     * return statements to ensure consistency throughout the codebase.
     *
     * @param contents The original content of the file.
     * @param methodDefinition The new method definition to replace the existing one.
     * @param returnStatement The new return statement to replace the existing one.
     * @return The transformed content with updated method definitions and return
     *         statements.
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
     * Removes the existing imports from the contents and appends new imports at the
     * beginning. This method is used to organize imports in a way that removes unused
     * imports and appends necessary ones, ensuring that the code has all and only the
     * required imports.
     *
     * @param extractImports The list of import statements to be appended.
     * @param contents The entire content of the file as a String.
     * @param importAppend The StringBuilder to which the new imports will be appended.
     * @param methodDefinition The definition of the method for which the imports are
     *            managed.
     * @param returnStatement The return statement of the method, if any.
     * @return The updated content with unnecessary imports removed and new imports
     *         appended.
     *
     * @AIGeneratedComment.
     */
    private static String removeAndCreateAppendImports(ArrayList<String> extractImports, String contents, StringBuilder importAppend,
            String methodDefinition, String returnStatement)
    {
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