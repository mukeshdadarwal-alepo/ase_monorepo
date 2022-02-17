package com.alepo.se.jmx.process;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;

import bsh.Interpreter;


public class BeanShellExecuter
{

    private static Log log = LogFactoryUtil.getLog(BeanShellExecuter.class);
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
                log.debug("output data is in loop " + str);
                strBuf.append(str);
                if (strBuf.toString().contains("<statuscode>1</statuscode>"))
                {
                    log.info("Stopping execution as failure occured while applying license...");
                    break;
                }
            }
            proc.destroy();
            log.debug("output data is " + strBuf.toString());
        }
        catch (IOException e)
        {
            log.error("Error executing shell script");
            throw new IOException(e.getMessage(), e);
        }
        catch (RuntimeException e)
        {
            log.error("Error executing shell script");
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
                log.debug("output data is in loop " + str);
                strBuf.append(str);
            }
            log.debug("output data is " + strBuf.toString());
        }
        catch (IOException e)
        {
            log.error("Error executing shell script");
            throw new IOException(e.getMessage(), e);
        }
        catch (RuntimeException e)
        {
            log.error("Error executing shell script");
            throw new RuntimeException(e.getMessage(), e.getCause());
        }
        return strBuf.toString();
    }


    public Object executeBash(String filePath, Map<String, String> map) throws IOException, RuntimeException
    {
        try
        {
            Interpreter interpreter = new Interpreter();
            log.debug("executing bash file" + filePath);
            return interpreter.source(filePath);
        }
        catch (Exception e)
        {
            log.error("Error executing bash file" + e.getCause());
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
