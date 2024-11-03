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


/**
 * The ProvisioningScriptExecuter class, designed to execute provisioning scripts within a
 * telecommunications framework.
 *
 * This class compiles Groovy scripts used for provisioning services and executes them,
 * handling any command-line arguments and script-related I/O. It serves as a bridge
 * between the provisioning system and the Groovy script engine.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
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
    /**
     * A map that stores ExecutionInstance objects indexed by the file path of their
     * respective script files. This static field acts as a cache, allowing for the reuse
     * of compiled scripts without recompiling them, improving performance when scripts
     * are executed multiple times.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, ExecutionInstance> executors = new HashMap<String, ExecutionInstance>();


    /**
     * Constructs a ProvisioningScriptExecuter with the provided script and arguments.
     * This constructor initializes the executer with the script content and command-line
     * arguments that will be used during the execution of the script.
     *
     * @param script The script content to be executed.
     * @param args The command-line arguments to pass to the script.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningScriptExecuter(String script, String[] args)
    {
        logger.debug("Script=[" + script + "]" + "Input Arguments=" + Arrays.toString(args));
        arguments_ = args;
        script_ = script;
    }


    /**
     * The main method that serves as the entry point for the script executer application.
     * This static method parses command-line arguments, sets up the execution
     * environment, and initiates the script execution process.
     *
     * @param args Command-line arguments passed to the application.
     *
     * @AIGeneratedComment.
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


    /**
     * Executes the compiled script and returns the response as a SoapResponse object.
     * This method is the main entry point for executing the script after it has been
     * compiled and loaded. It is responsible for running the script and converting the
     * result into a SoapResponse.
     *
     * @return The response of the executed script encapsulated in a SoapResponse object.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a Script object for execution by compiling the script at the given file
     * path. This private method is a helper that compiles the script file and returns a
     * Script object. It is called internally to compile scripts when creating an
     * ExecutionInstance.
     *
     * @param filePath The path to the script file to compile.
     * @return A compiled Script object ready for execution.
     * @throws CompilationFailedException If the compilation of the script fails.
     * @throws IOException If an I/O error occurs while reading the script file.
     *
     * @AIGeneratedComment.
     */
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

    /**
     * Represents an instance of a compiled script ready for execution. The
     * ExecutionInstance class holds the compiled script and any state necessary to
     * execute the script. It is used internally by the ProvisioningScriptExecuter to
     * manage script executions.
     *
     * @AIGeneratedComment.
     */
    static class ExecutionInstance
    {

        private long lastModified;
        private Script script;


        /**
         * Gets the last modified timestamp of the script file. This method is used to
         * check if the script file has been modified since it was last compiled. It can
         * be used to decide whether the script needs to be recompiled.
         *
         * @return The last modified timestamp of the script file.
         *
         * @AIGeneratedComment.
         */
        public long getLastModified()
        {
            return lastModified;
        }


        /**
         * Retrieves the compiled Script object. This method is typically called to obtain
         * the compiled Groovy script that is ready for execution. It allows external
         * entities to access the script associated with this executer.
         *
         * @return The compiled Script object.
         *
         * @AIGeneratedComment.
         */
        public Script getScript()
        {
            return script;
        }


        /**
         * Creates an ExecutionInstance by compiling and loading the script at the given
         * file path. This method is used to prepare a script for execution by compiling
         * the script file and creating an instance of ExecutionInstance that can be
         * executed later.
         *
         * @param filePath The path to the script file to compile and load.
         * @return An instance of ExecutionInstance representing the compiled script.
         * @throws CompilationFailedException If the compilation of the script fails.
         * @throws IOException If an I/O error occurs while reading the script file.
         *
         * @AIGeneratedComment.
         */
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


    /**
     * Retrieves the username for the target server.
     *
     * This method returns the username that is used for authentication with the target
     * server. It is used in conjunction with a password to secure communications with
     * external systems.
     *
     * @return The username used for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerUser()
    {
        return targetServerUser;
    }


    /**
     * Sets the username for the target server.
     *
     * This method updates the username used in conjunction with a password to
     * authenticate with the target server. It is essential for the system to use the
     * correct credentials for authentication purposes.
     *
     * @param targetServerUser The username to use for authentication with the target
     *            server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerUser(String targetServerUser)
    {
        this.targetServerUser = targetServerUser;
    }


    /**
     * Gets the password for the target server.
     *
     * This method returns the password that is currently set for authenticating with the
     * target server. Keeping this information secure is crucial to prevent unauthorized
     * access.
     *
     * @return The password used for the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerPassword()
    {
        return targetServerPassword;
    }


    /**
     * Sets the password for the target server.
     *
     * This method updates the password used to authenticate with the target server. It is
     * important for maintaining secure communication with external systems that require
     * authentication.
     *
     * @param targetServerPassword The password to use for authentication with the target
     *            server.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerPassword(String targetServerPassword)
    {
        this.targetServerPassword = targetServerPassword;
    }


    /**
     * Retrieves the URL of the target server.
     *
     * This method returns the URL that is currently set for the target server. This URL
     * is where the system will send outgoing requests or data.
     *
     * @return The URL of the target server.
     *
     * @AIGeneratedComment.
     */
    public String getTargetServerURL()
    {
        return targetServerURL;
    }


    /**
     * Sets the URL of the target server.
     *
     * This method updates the URL where the system will send requests or data. It is
     * crucial for the system to have the correct server URL to ensure that interactions
     * with external services are routed to the correct destination.
     *
     * @param targetServerURL The URL of the target server to which requests should be
     *            directed.
     *
     * @AIGeneratedComment.
     */
    public void setTargetServerURL(String targetServerURL)
    {
        this.targetServerURL = targetServerURL;
    }


    /**
     * Gets the name of the current operation.
     *
     * This method returns the name of the operation that was previously set. This can be
     * useful for auditing, logging, or debugging purposes, to understand the context of
     * the operation being performed.
     *
     * @return The name of the operation.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return operationName;
    }


    /**
     * Sets the name of the operation being performed.
     *
     * This method assigns a name to the operation which can be used for logging,
     * monitoring or other operational purposes. It is important to have meaningful
     * operation names to track the behavior of the system effectively.
     *
     * @param operationName The name to assign to the current operation.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        this.operationName = operationName;
    }


    /**
     * Retrieves the index of the subscriber.
     *
     * This method returns the current index value associated with the subscriber. The
     * subscriber index is a unique identifier used within the system to reference the
     * subscriber.
     *
     * @return The index value of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public Long getSubscriberIndex()
    {
        return subscriberIndex;
    }


    /**
     * Sets the index of the subscriber in the system.
     *
     * This method updates the subscriber's index with the provided value. The subscriber
     * index is used to uniquely identify a subscriber within the system.
     *
     * @param subscriberIndex The new index value for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public void setSubscriberIndex(Long subscriberIndex)
    {
        this.subscriberIndex = subscriberIndex;
    }
}
