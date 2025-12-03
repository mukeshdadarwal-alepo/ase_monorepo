package com.alepo.se.crm.provisioning.web;

import java.util.StringTokenizer;
import java.util.Vector;


/**
 * The Commandline class encapsulates the details of a system command line. It provides
 * functionality to parse and build command line strings for execution. This class also
 * implements the Cloneable interface, allowing command lines to be cloned, which is
 * useful for templating or when similar command lines need to be executed multiple times
 * with minor modifications.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class Commandline implements Cloneable
{

    /**
     * Parses a command line string into an array of individual arguments in a way that
     * preserves quoted substrings and handles escaped characters. This method is
     * typically used to tokenize a command line string into a format that can be
     * understood by executors or processors that require an array of arguments, such as
     * Runtime.exec.
     *
     * @param toProcess The command line string to be parsed.
     * @return An array of strings, each representing an individual argument.
     * @throws BuildException If the command line string cannot be correctly parsed.
     *
     * @AIGeneratedComment.
     */
    public static String[] translateCommandline(String toProcess) throws BuildException
    {
        if (toProcess == null || toProcess.length() == 0)
            return new String[0];
        int state = 0;
        StringTokenizer tok = new StringTokenizer(toProcess, "\"' ", true);
        Vector v = new Vector();
        StringBuffer current = new StringBuffer();
        boolean lastTokenHasBeenQuoted = false;
        while (tok.hasMoreTokens())
        {
            String nextTok = tok.nextToken();
            switch (state)
            {
                case 1 :
                    if ("'".equals(nextTok))
                    {
                        lastTokenHasBeenQuoted = true;
                        state = 0;
                        continue;
                    }
                    current.append(nextTok);
                    continue;
                case 2 :
                    if ("\"".equals(nextTok))
                    {
                        lastTokenHasBeenQuoted = true;
                        state = 0;
                        continue;
                    }
                    current.append(nextTok);
                    continue;
            }
            if ("'".equals(nextTok))
            {
                state = 1;
            }
            else if ("\"".equals(nextTok))
            {
                state = 2;
            }
            else if (" ".equals(nextTok))
            {
                if (lastTokenHasBeenQuoted || current.length() != 0)
                {
                    v.addElement(current.toString());
                    current = new StringBuffer();
                }
            }
            else
            {
                current.append(nextTok);
            }
            lastTokenHasBeenQuoted = false;
        }
        if (lastTokenHasBeenQuoted || current.length() != 0)
            v.addElement(current.toString());
        if (state == 1 || state == 2)
            throw new BuildException("unbalanced quotes in " + toProcess);
        String[] args = new String[v.size()];
        v.copyInto((Object[]) args);
        return args;
    }
}
