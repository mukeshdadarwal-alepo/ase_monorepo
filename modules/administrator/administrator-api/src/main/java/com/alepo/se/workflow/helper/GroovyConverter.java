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


// TODO: compilations to be resolved
public class GroovyConverter implements GroovyTokenTypes
{

    public static ArrayList<String> extractImports(String contents)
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
     * Parses the AST root node for a Java class. The AST root node contains the following
     * nodes: PACKAGE_DEF, IMPORT, CLASS_DEF.
     * 
     * @param t AST
     * @param tokenNames String[]
     * @param imports ArrayList
     * @param is_a ArrayList
     * @param realizes ArrayList
     * @param has_a ArrayList
     * @return String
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
     * Parses an import node and returns the full name of the package.
     * 
     * @param root AST
     * @return String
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
     * Recursively parses an import node for the full name of the package.
     * 
     * @param root AST
     * @return String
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


    public static String convertContents(String contents, String methodDefinition, String returnStatement)
    {
        ArrayList<String> extractImports = extractImports(contents);
        StringBuilder importAppend = new StringBuilder();
        return removeAndCreateAppendImports(extractImports, contents, importAppend, methodDefinition, returnStatement);
    }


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