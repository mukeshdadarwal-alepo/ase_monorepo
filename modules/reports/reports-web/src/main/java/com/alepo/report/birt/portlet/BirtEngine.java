package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;

import javax.portlet.PortletContext;

import org.eclipse.birt.core.exception.BirtException;
import org.eclipse.birt.core.framework.Platform;
import org.eclipse.birt.report.engine.api.EngineConfig;
import org.eclipse.birt.report.engine.api.HTMLActionHandler;
import org.eclipse.birt.report.engine.api.HTMLEmitterConfig;
import org.eclipse.birt.report.engine.api.HTMLServerImageHandler;
import org.eclipse.birt.report.engine.api.IReportEngine;
import org.eclipse.birt.report.engine.api.IReportEngineFactory;





public class BirtEngine
{

    private static IReportEngine birtEngine = null;
    private static Properties configProps = new Properties();
    private static Properties reportProps = new Properties();
    private final static String configFile = "BirtConfig.properties";
    protected static Log logger = LogFactoryUtil.getLog(BirtEngine.class);
    static Map<String, String> confMap = ConfUtil.getInstance().getKeyValues("[BirtReport]", "Message.properties");


    public static synchronized void initBirtConfig(Properties props)
    {
    }


    public static synchronized void initBirtConfig()
    {
        loadEngineProps();
    }


    public static synchronized IReportEngine getBirtEngine(PortletContext pc)
    {
        if (birtEngine == null)
        {
            EngineConfig config = new EngineConfig();
            ReadConfigProperties(pc.getRealPath("/WEB-INF/conf"));
            if (reportProps != null)
            {
                Log log = LogFactoryUtil.getLog("org.eclipse.birt");
                Level level = Level.OFF;
                if (log.isFatalEnabled())
                    level = Level.SEVERE;
                if (log.isWarnEnabled())
                    level = Level.WARNING;
                if (log.isInfoEnabled())
                    level = Level.INFO;
                if (log.isDebugEnabled())
                    level = Level.FINER;
                if (log.isTraceEnabled())
                    level = Level.ALL;
                config.setLogConfig(System.getProperty("catalina.base") + File.separator + "logs" + File.separator
                        + "reports", level);
            }
            config.setEngineHome("");
            config.setEngineHome(System.getProperty("catalina.base") + "/webapps/ROOT/platform");
            // IPlatformContext context = new PlatformServletContext( sc );
            // config.setPlatformContext( context );
            HTMLEmitterConfig emitterConfig = new HTMLEmitterConfig();
            emitterConfig.setActionHandler(new HTMLActionHandler());
            HTMLServerImageHandler imageHandler = new HTMLServerImageHandler();
            emitterConfig.setImageHandler(imageHandler);
            config.getEmitterConfigs().put("html", emitterConfig);
            try
            {
                Platform.startup(config);
            }
            catch (BirtException e)
            {
                e.printStackTrace();
            }
            IReportEngineFactory factory = (IReportEngineFactory) Platform
                    .createFactoryObject(IReportEngineFactory.EXTENSION_REPORT_ENGINE_FACTORY);
            birtEngine = factory.createReportEngine(config);
        }
        return birtEngine;
    }


    public static synchronized void destroyBirtEngine()
    {
        if (birtEngine == null)
        {
            return;
        }
        birtEngine.shutdown();
        Platform.shutdown();
        birtEngine = null;
    }


    public Object clone() throws CloneNotSupportedException
    {
        throw new CloneNotSupportedException();
    }


    private static void loadEngineProps()
    {
        try
        {
            // Config File must be in classpath
            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            InputStream in = null;
            in = cl.getResourceAsStream(configFile);
            configProps.load(in);
            in.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }


    private static void ReadConfigProperties(String sConfigFilePath)
    {
        reportProps.setProperty("ALEPO_DS_DriverClass", confMap.get("DB_DRIVER_CLASS"));
        reportProps.setProperty("ALEPO_DS_DBURL", confMap.get("DB_URL"));
        reportProps.setProperty("ALEPO_DS_USERID", confMap.get("DB_USER_NAME"));
        reportProps.setProperty("ALEPO_DS_PASSWORD", confMap.get("DB_PASSWORD"));
    }


    public String GetReportProperty(String sPropertyName)
    {
        String sPropertyValue = reportProps.getProperty(sPropertyName);
        return sPropertyValue;
    }


    public static synchronized String GetAllReportPropertyAsQueryString()
    {
        String sQueryString = "";
        boolean bFirst = true;
        Enumeration keys = reportProps.keys();
        for (Enumeration e = reportProps.elements(); e.hasMoreElements();)
        {
            if (bFirst == false)
                sQueryString = sQueryString + "&";
            bFirst = false;
            sQueryString = sQueryString + keys.nextElement().toString() + "=" + e.nextElement().toString();
        }
        return sQueryString;
    }


    public static synchronized Map<String, String[]> GetAllReportPropertyMap()
    {
        Map<String, String[]> repostPropertyMap = new HashMap<String, String[]>();
        Enumeration keys = reportProps.keys();
        for (Enumeration e = reportProps.elements(); e.hasMoreElements();)
        {
            repostPropertyMap.put(keys.nextElement().toString(), toArray(e.nextElement().toString()));
        }
        return repostPropertyMap;
    }


    // To get the database specific report design file location
    public static String getRptLocation()
    {
        return confMap.get("DB_VENDOR");
    }


    private static String[] toArray(String parameter)
    {
        String[] valueArray =
            {parameter};
        return valueArray;
    }
}
