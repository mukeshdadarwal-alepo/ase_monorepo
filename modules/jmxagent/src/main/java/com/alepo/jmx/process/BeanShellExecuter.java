package com.alepo.jmx.process;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.logging.Logger;

import com.alepo.jmx.main.ListenerServer;

import bsh.Interpreter;


public class BeanShellExecuter
{

    private static  Logger log = Logger.getLogger(BeanShellExecuter.class.getName());
    private static BeanShellExecuter beanShellExecuter;


    public static BeanShellExecuter getInstance()
    {
        if (beanShellExecuter == null)
        {
            beanShellExecuter = new BeanShellExecuter();
        }
        return beanShellExecuter;
    }


    public String executeShell(String filePath) throws IOException
    {
        StringBuffer strBuf = new StringBuffer();
        try
        {
            Process proc = Runtime.getRuntime().exec("sh " + filePath);
            String str = "";
            BufferedReader outCommand = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            while ((str = outCommand.readLine()) != null)
            {
                log.fine("output data is in loop " + str);
                strBuf.append(str);
                if (strBuf.toString().contains("<statuscode>1</statuscode>"))
                {
                    log.info("Stopping execution as failure occured while applying license...");
                    break;
                }
            }
            proc.destroy();
            log.fine("output data is " + strBuf.toString());
        }
        catch (IOException e)
        {
            log.severe("Error executing shell script");
            throw new IOException(e.getMessage(), e);
        }
        catch (RuntimeException e)
        {
            log.severe("Error executing shell script");
            throw new RuntimeException(e.getMessage(), e.getCause());
        }
        return strBuf.toString();
    }


    public String getApplicationVersion(String filePath) throws IOException
    {
        StringBuffer strBuf = new StringBuffer();
        try
        {
            Process proc = Runtime.getRuntime().exec(filePath);
            String str = "";
            BufferedReader outCommand = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            while ((str = outCommand.readLine()) != null)
            {
                log.fine("output data is in loop " + str);
                strBuf.append(str);
            }
            log.fine("output data is " + strBuf.toString());
        }
        catch (IOException e)
        {
            log.severe("Error executing shell script");
            throw new IOException(e.getMessage(), e);
        }
        catch (RuntimeException e)
        {
            log.severe("Error executing shell script");
            throw new RuntimeException(e.getMessage(), e.getCause());
        }
        return strBuf.toString();
    }


    public Object executeBash(String filePath, Map<String, String> map) throws IOException, RuntimeException
    {
        try
        {
            Interpreter interpreter = new Interpreter();
            log.fine("executing bash file" + filePath);
            return interpreter.source(filePath);
        }
        catch (Exception e)
        {
            log.severe("Error executing bash file" + e.getCause());
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
