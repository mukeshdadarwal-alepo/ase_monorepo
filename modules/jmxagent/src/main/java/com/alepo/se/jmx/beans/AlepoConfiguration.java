package com.alepo.se.jmx.beans;

import com.alepo.se.jmx.helper.CommandHelper;
import com.alepo.se.jmx.helper.FilePaginator;
import com.alepo.se.jmx.helper.TailReturn;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AlepoConfiguration implements AlepoConfigurationMBean
{

    private static Log log = LogFactoryUtil.getLog(AlepoConfiguration.class);
    private CommandHelper helper = CommandHelper.getInstance();


    @Override
    public String readLogs(String filePath) throws Exception
    {
        StringBuilder contents = new StringBuilder();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String c = null;
        try
        {
            while ((c = reader.readLine()) != null)
            {
                contents.append(c);
                contents.append("\r\n");
            }
        }
        finally
        {
            reader.close();
        }
        return contents.toString();
    }


    @Override
    public Map<String, String> executeCommand(Map<String, Object> map)
    {
        log.debug("Input map values for execute command: " + map);
        if (map.containsKey("async") && map.get("async").equals("true"))
        {
            log.info("Executing async command");
            map.put("CMD", "Operation");
            helper.queueConfiguration(map, null);
            Map<String, String> resultMap = new HashMap<String, String>();
            resultMap.put("statusCode", "0");
            resultMap.put("STATUS", "Operation Queued For Execution");
            resultMap.put("statusText", "Operation Queued For Execution");
            return resultMap;
        }
        else
        {
            log.info("Executing sync command");
            return helper.executeCommand(map);
        }
    }


    public boolean queueConfiguration(Map<String, Object> map, String contents)
    {
        map.put("CMD", "Configuration");
        return helper.queueConfiguration(map, contents);
    }


    public boolean uploadLicenseFile(String filePath, String configFileContents)
    {
        log.info("---In alepo Configuration---");
        log.info((new StringBuilder()).append("Filepath :").append(filePath).toString());
        log.info((new StringBuilder()).append("configFileContents :").append(configFileContents).toString());
        return helper.uploadLicenseFile(filePath, configFileContents, true);
    }


    @Override
    public boolean isConfigurationUpdated(long configId)
    {
        return helper.isConfigurationUpdated(configId);
    }


    @Override
    public Map<String, Object> getApplicationVersion(Map<String, String> map)
    {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        if (map != null && map.size() > 0)
        {
            if (map.containsKey("NODETYPE_INSTALLATIONPATH"))
            {
                resultMap = helper.getApplicationVersions(map);
            }
        }
        return resultMap;
    }


    @Override
    public boolean importLincense(Map<String, Object> map, String file)
    {
        try
        {
            return helper.importLicenseKey(map, file);
        }
        catch (Exception e)
        {
            log.error("Exception " + e.getMessage());
            return false;
        }
    }


    @Override
    public String viewLicenseInfo(Map<String, Object> map)
    {
        return helper.getLicenseInfo(map);
    }


    @Override
    public List<String> getFileList(String folderPath) throws Exception
    {
        return helper.getFilesList(folderPath);
    }


    @Override
    public Map<String, String> readTailLogs(Map<String, String> reqMap)
    {
        Map<String, String> responseMap = new HashMap<String, String>();
        try
        {
            String filePath = reqMap.get("filePath");
            int startCount = Integer.parseInt(reqMap.get("startIndex"));
            int chunkSize = Integer.parseInt(reqMap.get("chunkSize"));
            TailReturn returnData = FilePaginator.getReverseChunk(filePath, chunkSize, startCount);
            responseMap.put("contents", returnData.getData());
            responseMap.put("currentPosition", String.valueOf(returnData.getCurrentPosition()));
            responseMap.put("endOfFile", String.valueOf(returnData.getEndOfFile()));
        }
        catch (Exception e)
        {
            responseMap.put("contents", e.getMessage());
        }
        return responseMap;
    }
}
