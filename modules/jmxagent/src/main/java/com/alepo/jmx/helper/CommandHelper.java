package com.alepo.jmx.helper;

import com.alepo.jmx.beans.AlepoConfiguration;
import com.alepo.jmx.process.BeanShellExecuter;

import java.util.logging.Level;
import java.util.logging.Logger;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Queue;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.apache.commons.configuration.PropertiesConfiguration;


public class CommandHelper
{

    private static CommandHelper commandHelper;
    private Queue<Map<String, Object>> queue = new ConcurrentLinkedQueue<Map<String, Object>>();
    PropertiesConfiguration config;
    private String operationFileFolder;
    private static  Logger log = Logger.getLogger(CommandHelper.class.getName());


    private CommandHelper()
    {
        try
        {
            config = new PropertiesConfiguration("confprocessing.properties");
        }
        catch (Exception e)
        {
            log.severe(e.getMessage());
        }
        try
        {
            String environmentVariable = System.getenv("JMX_HOME");
            operationFileFolder = environmentVariable + System.getProperty("file.separator") + "operationFiles"
                    + System.getProperty("file.separator");
            log.info("initializing operation files at ***  =>" + operationFileFolder);
        }
        catch (Exception e)
        {
            log.severe(e.getMessage());
        }
    }


    public static CommandHelper getInstance()
    {
        if (commandHelper == null)
        {
            commandHelper = new CommandHelper();
        }
        return commandHelper;
    }


    public Map<String, String> executeCommand(Map<String, Object> map)
    {
        Map<String, String> resultMap = new HashMap<String, String>();
        Object status = "COMMAND EXECUTION FAILED";
        if (map != null && map.size() > 0)
        {
            String filePath = operationFileFolder + (String) map.get("OPERATION_FILEPATH");
            String operationName = (String) map.get("OPERATION_OPERATIONNAME");
            String operationType = (String) map.get("OPERATION_OPERATIONTYPE");
            log.fine("Operation file path: " + filePath);
            log.fine("Operation type : " + operationType);
            log.fine("Operation name : " + operationName);
            if (operationType.trim().equalsIgnoreCase("shell"))
            {
                try
                {
                    status = BeanShellExecuter.getInstance().executeShell(filePath);
                    if (status.toString().contains("<statuscode>1</statuscode>"))
                    {
                        log.fine("Return statusCode=1 as failure occured");
                        resultMap.put("statusCode", "1");
                    }
                    else
                    {
                        resultMap.put("statusCode", "0");
                    }
                }
                catch (IOException e)
                {
                    resultMap.put("statusCode", "99999");
                    resultMap.put("statusText", e.getMessage());
                    log.severe("Exception occured while executing the command " + e.getMessage());
                }
            }
            else if (operationType.trim().equalsIgnoreCase("java"))
            {
                try
                {
                    status = BeanShellExecuter.getInstance().executeBash(filePath, resultMap);
                    resultMap.put("statusCode", "0");
                }
                catch (IOException e)
                {
                    resultMap.put("statusCode", "99999");
                    resultMap.put("statusText", e.getMessage());
                    log.severe("Exception occured while executing the command " + e.getMessage());
                }
            }
        }
        if (status == null || String.valueOf(status).isEmpty())
        {
            status = "<font color='red'>COULD NOT RECEIVE RESPONSE</font>";
        }
        resultMap.put("STATUS", status.toString());
        log.fine("command execution result map : " + resultMap);
        return resultMap;
    }


    /*
     * Returns the versions of all web applications deployed on a node.
     * 
     * @return Map<String, Map<String,Object>>
     */
    public Map<String, Object> getApplicationVersions(Map<String, String> map)
    {
        int count = 0;
        Map<String, Object> resultMap = new HashMap<String, Object>();
        String installPath = map.get("NODETYPE_INSTALLATIONPATH");
        String serverType = map.get("NODE_SERVERTYPE");
        log.fine("NODETYPE_INSTALLATIONPATH : " + installPath);
        log.fine("NODE_SERVERTYPE : " + installPath);
        File installedPath = new File(installPath);
        if (!installedPath.exists())
        {
            resultMap.put("ERROR", "Invalid Installed Path `" + installedPath.getAbsolutePath() + "`");
        }
        else
        {
            String status = "";
            if (serverType != null && serverType.trim().equalsIgnoreCase("RBSISP"))
            {
                try
                {
                    log.fine("Executing comand = " + installPath + "/rbsserver --version");
                    status = BeanShellExecuter.getInstance().getApplicationVersion(installPath + "/rbsserver --version");
                    // status = "RBS 8.10 (Build 0.0.1700.04)";
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    log.fine("output of comand = " + status);
                    if (status != null && !status.isEmpty() && !status.contains("Error"))
                    {
                        StringTokenizer token = new StringTokenizer(status.trim());
                        log.fine("String token count " + token.countTokens());
                        log.fine("RBS Name==  " + status.substring(0, 3));
                        log.fine("RBS Version==  " + status.substring(4, status.indexOf("(")));
                        log.fine("RBS Build==  " + status.substring(status.indexOf("(") + 1, status.length() - 1));
                        dataMap.put("module.name", checkIfNull(status.substring(0, 3)));
                        dataMap.put("module.label", checkIfNull(status.substring(4, status.indexOf("("))));
                        dataMap.put("module.revision", checkIfNull(status.substring(status.indexOf("(") + 1, status.length() - 1)));
                        dataMap.put("module.branch", "N/A");
                        dataMap.put("build.date", "Not Available");
                    }
                    resultMap.put("1", dataMap);
                    // resultMap.put("2", dataMap);
                }
                catch (IOException e)
                {
                    log.severe("Exception occured while executing the command " + e.getMessage());
                }
            }
            else
            {
                if (installPath != null && !installPath.isEmpty())
                {
                    log.fine("Instance installation path : " + installPath);
                    File dir = new File(installPath, "webapps");
                    String[] children = dir.list();
                    if (children == null)
                    {
                        log.severe("Error with " + installPath);
                        log.severe("Either directory does not exist or is not a directory");
                    }
                    else
                    {
                        for (int i = 0; i < children.length; i++)
                        {
                            // Get filename of file or directory
                            String filename = children[i];
                            String newInstallationPath = installPath + System.getProperty("file.separator") + "webapps";
                            if ((new File(newInstallationPath, filename)).isDirectory())
                            {
                                log.fine("Directories : " + newInstallationPath + System.getProperty("file.separator") + filename
                                        + System.getProperty("file.separator") + "WEB-INF" + System.getProperty("file.separator"));
                                log.fine(newInstallationPath + System.getProperty("file.separator") + filename);
                                String filePath = newInstallationPath + System.getProperty("file.separator") + filename
                                        + System.getProperty("file.separator") + "WEB-INF" + System.getProperty("file.separator");
                                File versionFile = new File(filePath + "version.properties");
                                if (versionFile.exists())
                                {
                                    Map<String, Object> dataMap = null;
                                    filePath = filePath + "version.properties";
                                    if (serverType != null && serverType.trim().equalsIgnoreCase("JETTY"))
                                        dataMap = getAppDetails("ROOT", filePath);
                                    else
                                        dataMap = getAppDetails(filename, filePath);
                                    count++;
                                    resultMap.put(count + "", dataMap);
                                }
                                if (filename.equalsIgnoreCase("ROOT"))
                                {
                                    log.fine("Reading ROOT module's version: " + filename);
                                    filePath = filePath + "classes";
                                    // System.getProperty("file.separator") + "classes";
                                    File rootVersionFile = new File(filePath, "version.properties");
                                    if (rootVersionFile.exists())
                                    {
                                        Map<String, Object> dataMap = getAppDetails(filename, rootVersionFile.getAbsolutePath());
                                        count++;
                                        resultMap.put(count + "", dataMap);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return resultMap;
    }


    public static String checkIfNull(Object obj)
    {
        if (obj == null)
        {
            return "";
        }
        else
        {
            return obj.toString();
        }
    }


    public boolean uploadLicenseFile(String filePath, String contents, boolean changePermissions)
    {
        File localfile = new File(filePath);
        File backupFile = new File(localfile.getParent(), localfile.getName() + "_" + System.currentTimeMillis() + "_backup");
        try
        {
            if (localfile.exists())
            {
                this.copyFile(localfile, backupFile);
            }
            else
            {
                localfile.createNewFile();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(localfile));
            writer.write(contents);
            writer.close();
            try
            {
                if (changePermissions)
                {
                    // log.info((Object) "Assigning all permissions to file");
                    Runtime.getRuntime().exec("chmod o+rwx " + localfile.getAbsolutePath()).destroy();
                    Runtime.getRuntime().exec("dos2unix " + localfile.getAbsolutePath()).destroy();
                }
            }
            catch (Exception ex)
            {
                log.log(Level.SEVERE,"Error while assigning permissions to file", ex);

            }
            return true;
        }
        catch (Exception e)
        {
            if (localfile.exists())
            {
                localfile.delete();
            }
            backupFile.renameTo(localfile);
            log.severe("Error in Saving the file " + e.getMessage());
            return false;
        }
    }


    public Map<String, Object> getAppDetails(String fileName, String filePath)
    {
        Map<String, Object> dataMap = new HashMap<String, Object>();
        try
        {
            Properties propertiesFile = new Properties();
            propertiesFile.load(new FileInputStream(filePath));
            dataMap.put("module.name", checkIfNull(fileName));
            log.fine("Value for module.name is : " + checkIfNull(fileName));
            dataMap.put("module.name", checkIfNull(fileName));
            String lable = propertiesFile.getProperty("module.label");
            log.fine("Value for module.label is : " + checkIfNull(lable));
            dataMap.put("module.label", checkIfNull(lable));
            String revision = propertiesFile.getProperty("module.revision");
            log.fine("Value for module.revision is : " + checkIfNull(revision));
            dataMap.put("module.revision", checkIfNull(revision));
            String branch = propertiesFile.getProperty("module.branch");
            log.fine("Value for module.branch is : " + checkIfNull(branch));
            dataMap.put("module.branch", checkIfNull(branch));
            String buildDate = propertiesFile.getProperty("build.date");
            log.fine("Value for build.date is : " + checkIfNull(buildDate));
            dataMap.put("build.date", checkIfNull(buildDate));
        }
        catch (FileNotFoundException fnf)
        {
            log.severe("Cannot find the target file " + fnf.getMessage());
        }
        catch (IOException io)
        {
            log.severe("Cannot find the target file " + io.getMessage());
        }
        return dataMap;
    }


    public boolean saveConfigFile(String contents, String filePath, boolean changePermissions)
    {
        contents = contents.trim();
        // backup old file and
        File localfile = new File(filePath);
        File backupFile = new File(localfile.getParent(), localfile.getName() + "_" + System.currentTimeMillis() + "_backup");
        log.fine("Input contents are : " + contents);
        log.fine("Input file: " + localfile);
        try
        {
            if (localfile.exists())
            {
                copyFile(localfile, backupFile);
            }
            else
            {
                localfile.createNewFile();
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(localfile));
            writer.write(contents);
            writer.close();
            try
            {
                if (changePermissions)
                {
                    log.info("Assigning all permissions to file");
                    Runtime.getRuntime().exec("chmod o+rwx " + localfile.getAbsolutePath()).destroy();
                    Runtime.getRuntime().exec("dos2unix " + localfile.getAbsolutePath()).destroy();
                }
            }
            catch (Exception ex)
            {
                log.severe("Error while assinging permissions to file"+ex.getMessage());
            }
            return true;
        }
        catch (Exception e)
        {
            if (localfile.exists())
                localfile.delete();
            backupFile.renameTo(localfile);
            log.severe("Error in Saving the file " + e.getMessage());
            return false;
        }
    }


    public boolean queueConfiguration(Map<String, Object> map, String fileContents)
    {
        boolean dontHavePermission = false;
        try
        {
            if (map.containsKey("CMD"))
            {
                String cmd = (String) map.get("CMD");
                if (cmd.equals("Configuration"))
                {
                    String operationIds[] = ((String) map.get("CONFIGURATION_OPERATIONIDS")).split(",");
                    for (String opsId : operationIds)
                    {
                        if (opsId.equals("-99"))
                        {
                            log.info("File Update Operation");
                            String type = (String) map.get("CONFIGURATION_CONFIGTYPE");
                            String filePath = null;
                            if (type.equalsIgnoreCase("operation"))
                            {
                                filePath = operationFileFolder + (String) map.get("OPERATION_FILEPATH");
                            }
                            else
                            {
                                filePath = (String) map.get("FILEPATH_PATH");
                            }
                            File file = new File(filePath);
                            if (file.exists() && !file.canWrite())
                            {
                                dontHavePermission = true;
                            }
                        }
                    }
                }
            }
            if (!dontHavePermission)
            {
                // if file read contents and add staring to map object
                log.fine("Configuration to be queued is : " + fileContents);
                map.put("OPERATION_FILE_CONTENTS", fileContents);
                getQueue().offer(map);
            }
            else
            {
                log.info("User don't have permission to update this file, please change file permissions");
                return false;
            }
        }
        catch (Exception e)
        {
            log.severe("Error while Queuing the configuration " + e.getMessage());
            return false;
        }
        return true;
    }


    public void setQueue(Queue<Map<String, Object>> queue)
    {
        this.queue = queue;
    }


    public Queue<Map<String, Object>> getQueue()
    {
        return queue;
    }


    public void processOperation(Map<String, Object> confObj)
    {
        if (confObj.containsKey("CMD"))
        {
            String cmd = (String) confObj.get("CMD");
            if (cmd.equals("Operation"))
            {
                Map<String, String> resp = this.executeCommand(confObj);
                log.fine("Command execution response " + resp);
            }
            else if (cmd.equals("Configuration"))
            {
                boolean operationUpdate = true;
                try
                {
                    String operationIds[] = ((String) confObj.get("CONFIGURATION_OPERATIONIDS")).split(",");
                    for (String opsId : operationIds)
                    {
                        if (opsId.equals("-99"))
                        {
                            log.info("File Update Operation");
                            String fileContents = (String) confObj.get("OPERATION_FILE_CONTENTS");
                            String type = (String) confObj.get("CONFIGURATION_CONFIGTYPE");
                            String filePath = null;
                            boolean changePermissions = false;
                            if (type.equalsIgnoreCase("operation"))
                            {
                                changePermissions = true;
                                filePath = operationFileFolder + (String) confObj.get("OPERATION_FILEPATH");
                            }
                            else
                            {
                                filePath = (String) confObj.get("FILEPATH_PATH");
                            }
                            operationUpdate = saveConfigFile(fileContents, filePath, changePermissions);
                        }
                        else
                        {
                            log.info("Command Execution Opereation");
                            Map<String, Object> opsMap = (Map<String, Object>) confObj.get("OPERATIONS_" + opsId);
                            Map<String, String> resp = this.executeCommand(opsMap);
                            log.fine("Command execution response " + resp);
                        }
                        Thread.sleep(1000 * 20);
                    }
                    // write operation status here....
                    if (operationUpdate)
                    {
                        // write operation status here....
                        config.setProperty("conf." + confObj.get("CONFIGURATION_PRIMARYKEY"), operationUpdate);
                        config.save();
                    }
                }
                catch (Exception e)
                {
                    log.severe(e.getMessage());
                }
            }
            else
            {
                log.info("Unknown Operation...");
            }
        }
        else
        {
            log.info("Unknown Operation...");
        }
    }


    public boolean isConfigurationUpdated(long configId)
    {
        log.fine("Checking isupdated flag for configuration id: " + configId);
        try
        {
            boolean updated = config.getBoolean("conf." + configId);
            config.clearProperty("conf." + configId);
            config.save();
            return updated;
        }
        catch (Exception e)
        {
            log.severe("Error while checking isupdated flag for configuration id: " + configId);
            return false;
        }
    }


    public String getLicenseInfo(Map<String, Object> map)
    {
        StringBuilder contents = new StringBuilder();
        String licenseInfoPath = ConfigFileHelper.getConfigObj().getString("cm.license.infopath");
        String installPath = (String) map.get("NODETYPE_INSTALLATIONPATH");
        File licenceInfo = new File(installPath, licenseInfoPath);
        if (licenceInfo.exists())
        {
            try
            {
                BufferedReader reader = new BufferedReader(new FileReader(licenceInfo));
                String line = null;
                while ((line = reader.readLine()) != null)
                {
                    contents.append(line + "<br />");
                }
            }
            catch (Exception e)
            {
                log.severe(e.getMessage());
                contents.append(e.toString());
            }
        }
        else
        {
            contents.append("License file not present at " + licenceInfo.getAbsolutePath());
        }
        return contents.toString();
    }


    public boolean importLicenseKey(Map<String, Object> map, String stream) throws Exception
    {
        boolean statusCode = true;
        String licenseInfoPath = ConfigFileHelper.getConfigObj().getString("cm.license.infopath");
        String installPath = (String) map.get("NODETYPE_INSTALLATIONPATH");
        String line = null;
        log.fine("Installation Path: " + installPath);
        BufferedReader reader = new BufferedReader(new StringReader(stream));
        FileWriter foutstream = new FileWriter(installPath + System.getProperty("file.separator") + licenseInfoPath);
        BufferedWriter out = new BufferedWriter(foutstream);
        FileWriter foutstreamsh = new FileWriter(installPath + System.getProperty("file.separator") + "updateLicense.sh");
        File commandFile = new File(installPath + System.getProperty("file.separator") + "updateLicense.sh");
        foutstreamsh.write("#!bin/bash \n");
        String rbsfile = ConfigFileHelper.getConfigObj().getString("cm.license.rbsconffile");;
        try
        {
            int i = 0;
            log.fine("Reading and dividing the licence files");
            while ((line = reader.readLine()) != null)
            {
                line = line.replaceAll("#", "");
                line = line.replaceAll("\"", "");
                // line = line.replaceAll("\n", "");
                if (line != null && !line.trim().equals("") && !line.contains("RegKey"))
                {
                    if (line.contains("REGEDIT"))
                        line = "";
                    if (line.contains("["))
                        line = "";
                    out.write(line.trim(), 0, line.trim().length());
                    out.write("\n");
                }
                else if (line != null && line.contains("RegKey"))
                {
                    i++;
                    foutstreamsh.write("sed -i 's/.*" + "RegKey" + i + ".*/" + line + "/g' " + installPath + System.getProperty("file.separator")
                            + rbsfile + " \n");
                    log.fine("Adding command to file updateLicense.sh : " + "sed -i 's/.*" + "RegKey" + i + ".*/" + line + "/g' " + installPath
                            + System.getProperty("file.separator") + rbsfile);
                }
            }
            if (i < 2)
            {
                statusCode = false;
                log.severe("Not a valid License file.");
            }
            out.close();
            foutstreamsh.close();
            if (statusCode && commandFile.exists())
            {
                BeanShellExecuter.getInstance().executeShell(installPath + System.getProperty("file.separator") + "updateLicense.sh");
                log.fine("Deleting file : " + installPath + System.getProperty("file.separator") + "updateLicense.sh");
                commandFile.delete();
            }
            log.info("Calling RBS merge operation after updating the RBS conf file licence key");
            log.fine("Executing the file 14MergeRBSConf.sh located at " + operationFileFolder + "14MergeRBSConf.sh");
            BeanShellExecuter.getInstance().executeShell(operationFileFolder + "14MergeRBSConf.sh");
            log.info("Calling RBS STOP Operation");
            BeanShellExecuter.getInstance().executeShell(installPath + System.getProperty("file.separator") + "rbsisp stopone rbsserver");
            log.info("Calling RBS START Operation");
            BeanShellExecuter.getInstance().executeShell(installPath + System.getProperty("file.separator") + "rbsisp startone rbsserver");
        }
        catch (IOException ex)
        {
            log.severe(ex.getMessage());
            statusCode = false;
            throw ex;
        }
        finally
        {
            try
            {
                if (reader != null)
                    reader.close();
                if (out != null)
                    out.close();
                if (foutstreamsh != null)
                    foutstreamsh.close();
                if (commandFile.exists())
                    commandFile.delete();
            }
            catch (IOException ignore)
            {
                log.severe(ignore.getMessage());
                statusCode = false;
            }
        }
        return statusCode;
    }


    public List<String> getFilesList(String folderPath) throws Exception
    {
        List<String> respMap = new ArrayList<String>();
        File folder = new File(folderPath);
        if (folder.exists())
        {
            File[] listOfFiles = folder.listFiles();
            for (int i = 0; i < listOfFiles.length; i++)
            {
                if (listOfFiles[i].isFile())
                {
                    File f = listOfFiles[i];
                    respMap.add(f.getName() + "," + f.getAbsolutePath() + "," + f.length());
                }
            }
        }
        else
        {
            throw new Exception("Folder " + folderPath + " doesn't exist");
        }
        return respMap;
    }


    public void copyFile(File source, File destination)
    {
        if (!source.exists())
        {
            return;
        }
        try
        {
            FileChannel srcChannel = new FileInputStream(source).getChannel();
            FileChannel dstChannel = new FileOutputStream(destination).getChannel();
            dstChannel.transferFrom(srcChannel, 0, srcChannel.size());
            srcChannel.close();
            dstChannel.close();
        }
        catch (IOException ioe)
        {
            log.severe(ioe.getMessage());
        }
    }
}
