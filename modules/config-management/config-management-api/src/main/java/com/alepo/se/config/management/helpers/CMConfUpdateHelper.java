/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.helpers;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.config.management.factory.CMProcessingFactory;
import com.alepo.se.config.management.model.ConfNode;
import com.alepo.se.config.management.model.ConfigurationNodes;
import com.alepo.se.config.management.model.Configurations;
import com.alepo.se.config.management.service.ConfNodeLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationNodesLocalServiceUtil;
import com.alepo.se.config.management.service.ConfigurationsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;


/**
 * The class CMConfUpdateHelper provides helper to update the CM configuration request.
 *
 */
public final class CMConfUpdateHelper extends Thread
{

    /** The instance. */
    private static CMConfUpdateHelper instance = new CMConfUpdateHelper();
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(CMConfUpdateHelper.class);
    /** The factory. */
    CMProcessingFactory factory = CMProcessingFactory.getInstance();


    /**
     * Instantiates a new CM configuration update helper.
     */
    private CMConfUpdateHelper()
    {
    }


    /**
     * Returns the single instance of CM conf update helper.
     *
     * @return single instance of CMConfUpdateHelper
     */
    public static CMConfUpdateHelper getInstance()
    {
        return instance;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Thread#run()
     */
    @Override
    /**
     * 
     */
    public void run()
    {
        int scheduleTime = 5;
        try
        {
            scheduleTime = GetterUtil.getInteger(
                    ConfUtil.getInstance().getKeyValue("[ConfigurationManagement]", "failedConfigurationProcessTimeInMin", "admin.conf"), 5);
        }
        catch (Exception e)
        {
            _log.error("failed to read schedule time from admin.conf", e);
        }
        while (true)
        {
            try
            {
                _log.info("configuration loop called...");
                String query = "SELECT MAX(CN.CONFIGID), CN.NODEID, C.CONFPATHID,C.CONFIGTYPE FROM CONFIGURATIONNODES CN,"
                        + "CONFIGURATIONS C WHERE  CN.COMPANYID = C.COMPANYID and C.COMPANYID=${CompanyId} and CN.CONFIGID = C.CONFIGID AND CN.ISPROCESSED = 0 "
                        + "GROUP BY CN.NODEID, C.CONFPATHID,C.CONFIGTYPE";
                _log.debug("configuration Query = " + query);
                List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
                for (Object item : items)
                {
                    Object[] columns = (Object[]) item;
                    String configId = String.valueOf(columns[0]);
                    String nodeId = String.valueOf(columns[1]);
                    _log.info("configurations pending for  node = " + nodeId + ", Config Id = " + configId);
                    ConfNode node = null;
                    try
                    {
                        node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(nodeId));
                    }
                    catch (Exception e)
                    {
                        ConfigurationsLocalServiceUtil.deleteConfigurations(GetterUtil.getLong(configId));
                    }
                    if (node != null)
                    {
                        Configurations conf = ConfigurationsLocalServiceUtil.getConfigurations(GetterUtil.getLong(configId));
                        // check if configuration is updated....
                        if (!factory.isConfigurationUpdated(node, conf))
                        {
                            if (conf.getUpdatingHost().equals(factory.getHostAddress()))
                            {
                                factory.applyConfiguration(node, conf);
                            }
                        }
                        else
                        {
                            String query1 = "SELECT CN.RECID FROM CONFIGURATIONNODES CN, "
                                    + "CONFIGURATIONS C WHERE  CN.CONFIGID = C.CONFIGID AND CN.ISPROCESSED = 0 " + "and CN.NODEID = "
                                    + node.getRecId() + " and CN.CONFIGID <= " + conf.getConfigId() + " and C.CONFIGTYPE = '" + conf.getConfigType()
                                    + "'";
                            _log.info("configuration Query = " + query1);
                            List<Object> itemtoupdate = CustomQueryLocalServiceUtil.queryResultSet(query1, null, null, null);
                            for (Object itemupdate : itemtoupdate)
                            {
                                String dec = null;
                                if (itemupdate instanceof Object[])
                                {
                                    Object[] itemupdates = (Object[]) itemupdate;
                                    dec = String.valueOf(itemupdates[0]);
                                }
                                else
                                {
                                    dec = String.valueOf(itemupdate);
                                }
                                ConfigurationNodes confnode = ConfigurationNodesLocalServiceUtil.getConfigurationNodes(GetterUtil.getLong(dec));
                                confnode.setUpdatedDate(new Date());
                                confnode.setIsProcessed(1);
                                ConfigurationNodesLocalServiceUtil.updateConfigurationNodes(confnode);
                            }
                        }
                    }
                }
            }
            catch (Throwable t)
            {
                _log.error(t);
            }
            _log.info("configuration loop ended...");
            try
            {
                sleep(scheduleTime * (1000L * 60));
            }
            catch (InterruptedException e)
            {
                _log.error(e);
            }
        }
    }
}