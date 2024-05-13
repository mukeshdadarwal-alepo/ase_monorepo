package com.alepo.crm.provisioning.client;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.codehaus.groovy.control.CompilationFailedException;

import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import groovy.lang.GroovyShell;
import groovy.lang.Script;


public class ProvisioningScriptExecuter
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningScriptExecuter.class);
    private String[] arguments_;
    private String script_;
    private String targetServerUser;
    private String targetServerPassword;
    private String targetServerURL;
    private String operationName;
    private Long subscriberIndex;
    private static Map<String, ExecutionInstance> executors = new HashMap<String, ExecutionInstance>();


    public ProvisioningScriptExecuter(String script, String[] args)
    {
        logger.debug("Script=[" + script + "]" + "Input Arguments=" + Arrays.toString(args));
        arguments_ = args;
        script_ = script;
    }


    /**
     * @param args
     */
    public static void main(String[] args)
    {
        String script = "";
        logger.debug("Input Arguments=" + Arrays.toString(args));
        String[] arguments = new String[args.length - 1];
        int i = 0;
        for (String argument : args)
        {
            logger.debug("Argument [" + i + "]: " + argument);
            String keyVal[] = argument.split("=");
            if (keyVal[0].toUpperCase().equalsIgnoreCase("SCRIPT"))
            {
                script = keyVal[1];
            }
            else
            {
                arguments[i++] = argument.replace("\\s", " ");
            }
        }
        ProvisioningScriptExecuter executor = new ProvisioningScriptExecuter(script, arguments);
        executor.execute();
    }


    public SoapResponse execute()
    {
        long startTime = System.currentTimeMillis();
        SoapResponse soapResponse = new SoapResponse(9001, "Status Not Set");
        try
        {
            logger.debug("Script Input Arguments: " + Arrays.toString(arguments_));
            Script executionScript = getExecutionScript(script_);
            Object[] arguments = new Object[]{soapResponse, getTargetServerURL(), getTargetServerUser(), getTargetServerPassword(),
                    getOperationName(), getSubscriberIndex(), arguments_};
            soapResponse = (SoapResponse) executionScript.invokeMethod("execute", arguments);
        }
        catch (Exception e)
        {
            logger.fatal(e);
            soapResponse.setStatusCode(9000);
            soapResponse.setStatusMessage(e.getMessage());
        }
        logger.fatal("Processing time - ProvisioningScriptExecuter.execute():" + (System.currentTimeMillis() - startTime) + " mills.");
        return soapResponse;
    }


    private Script getExecutionScript(String filePath) throws CompilationFailedException, IOException
    {
        File file = new File(filePath);
        long lastModified = file.lastModified();
        if (executors.containsKey(filePath))
        {
            ExecutionInstance script = executors.get(filePath);
            if (script.getLastModified() == lastModified)
            {
                return script.getScript();
            }
        }
        ExecutionInstance executionInstance = ExecutionInstance.createExecutionInstance(filePath);
        executors.put(filePath, executionInstance);
        return executionInstance.getScript();
    }

    static class ExecutionInstance
    {

        private long lastModified;
        private Script script;


        public long getLastModified()
        {
            return lastModified;
        }


        public Script getScript()
        {
            return script;
        }


        public static ExecutionInstance createExecutionInstance(String filePath) throws CompilationFailedException, IOException
        {
            File file = new File(filePath);
            ExecutionInstance instance = new ExecutionInstance();
            instance.lastModified = file.lastModified();
            String scriptContents = FileUtils.readFileToString(file);
            String methodDefinition = " def execute(" + SoapResponse.class.getName() + " response," + String.class.getName() + " targetServerURL, "
                    + String.class.getName() + " targetServerUser, " + String.class.getName() + " targetServerPassword, " + String.class.getName()
                    + " operationName, " + Long.class.getName() + " subscriberIndex, String[] arguments)";
            String returnStatement = "return response;";
            String convertContents = GroovyConverter.convertContents(scriptContents, methodDefinition, returnStatement);
            logger.debug("Converted Contents" + convertContents);
            instance.script = new GroovyShell().parse(convertContents);
            instance.script.setProperty("logger", logger);
            instance.script.setProperty("factory", AlepoSoapClientFactory.getInstance());
            instance.script.setProperty("restFactory", AlepoRestClientFactory.getInstance());
            return instance;
        }
    }


    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    public String getOperationName()
    {
        return operationName;
    }


    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    public Long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    public void setSubscriberIndex(Long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }
}
