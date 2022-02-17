package com.alepo.se.jmx.main;

import com.alepo.se.jmx.beans.AlepoConfiguration;
import com.alepo.se.jmx.beans.AlepoConfigurationMBean;
import com.alepo.se.jmx.helper.ConfigFileHelper;
import com.alepo.se.jmx.helper.ConfigPollingHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.management.ManagementFactory;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.rmi.registry.LocateRegistry;
import java.util.Enumeration;
import java.util.HashMap;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.management.remote.JMXConnectorServer;
import javax.management.remote.JMXConnectorServerFactory;
import javax.management.remote.JMXServiceURL;

import org.apache.commons.configuration.Configuration;


public class ListenerServer
{

    private static Log log = LogFactoryUtil.getLog(ListenerServer.class);


    public void start()
    {
        Configuration config = ConfigFileHelper.getConfigObj();
        int namingPort = config.getInt("cm.namingPort");
        String hostIP = config.getString("cm.host.ip");
        int port = config.getInt("cm.port");;
        log.debug("CM Naming port " + namingPort);
        log.debug("CM port " + port);
        if (namingPort == 0 || port == 0)
            return;
        try
        {
            // String host = getIPAddress();
            String host = hostIP;
            log.debug("Host IP address " + port);
            String jmxUrl = "";
            // naming
            LocateRegistry.createRegistry(namingPort);
            MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
            HashMap<String, String> env = new HashMap<String, String>();
            jmxUrl = "service:jmx:rmi://" + host + ":" + port + "/jndi/rmi://" + host + ":" + namingPort + "/server";
            final JMXServiceURL url = new JMXServiceURL(jmxUrl);
            JMXConnectorServer connectorServer = JMXConnectorServerFactory.newJMXConnectorServer(url, env, mbs);
            // start jmx adaptor
            try
            {
                connectorServer.start();
                log.info("..Starting JMXConnectorServer....");
                log.info("JMXConnectorServer started on " + jmxUrl);
                ObjectName listenerName = null;
                AlepoConfigurationMBean configurationBean = new AlepoConfiguration();
                listenerName = new ObjectName("ConfigurationManagementAgent:name=AlepoConfigurationManagement");
                mbs.registerMBean(configurationBean, listenerName);
                ConfigPollingHelper.getInstance().start();
            }
            catch (Exception e)
            {
                log.error("Error while starting JMXConnectorServer " + e.getMessage());
                System.exit(-1);
            }
        }
        catch (Exception ex)
        {
            log.error("Error while setting up remote JMX connector" + ex.getMessage());
            System.exit(-1);
        }
    }


    public static String getIPAddress()
    {
        Enumeration<NetworkInterface> nicList;
        NetworkInterface nic;
        Enumeration<InetAddress> nicAddrList;
        InetAddress nicAddr;
        try
        {
            nicList = NetworkInterface.getNetworkInterfaces();
            while (nicList.hasMoreElements())
            {
                nic = nicList.nextElement();
                if (!nic.isLoopback() && nic.isUp())
                {
                    nicAddrList = nic.getInetAddresses();
                    while (nicAddrList.hasMoreElements())
                    {
                        nicAddr = nicAddrList.nextElement();
                        try
                        {
                            Inet4Address nicAddrIPv4 = (Inet4Address) nicAddr;
                            log.info("Returning IP address of HOST " + nicAddr.getHostAddress());
                            return nicAddr.getHostAddress();
                        }
                        catch (Exception e)
                        {
                            log.error("Error while getting the HOST IP: " + e.getMessage());
                        }
                    }
                }
            }
        }
        catch (SocketException e1)
        {
            log.error("SocketException handled in Networking.getIPAddress!." + e1.getMessage());
        }
        return "";
    }


    public static void main(String[] arg)
    {
        new ListenerServer().start();
    }
}
