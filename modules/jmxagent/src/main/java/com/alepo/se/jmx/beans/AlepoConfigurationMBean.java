package com.alepo.se.jmx.beans;

import java.util.List;
import java.util.Map;


public interface AlepoConfigurationMBean
{

    // operations
    public String readLogs(String filePath) throws Exception;


    // operations
    public Map<String, String> readTailLogs(Map<String, String> req);


    public Map<String, String> executeCommand(Map<String, Object> map);


    public Map<String, Object> getApplicationVersion(Map<String, String> map);


    public boolean queueConfiguration(Map<String, Object> map, String file);


    public boolean isConfigurationUpdated(long configId);


    public boolean importLincense(Map<String, Object> map, String file);


    public List<String> getFileList(String folderPath) throws Exception;


    public String viewLicenseInfo(Map<String, Object> map);
    // public Map<String, String> updateConfigFile(RemoteInputStream file,Map<String,
    // String> map);


    public boolean uploadLicenseFile(String filePath, String configFileContents);
}
