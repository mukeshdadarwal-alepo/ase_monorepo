package com.alepo.se.crm.provisioning.web;

import java.util.StringTokenizer;
import java.util.Vector;


public class Commandline implements Cloneable
{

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
