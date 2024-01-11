/*
 * Alepo Copyright
 */
package com.alepo.report.birt.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.logging.Level;

import org.eclipse.birt.core.exception.BirtException;
import org.eclipse.birt.core.framework.Platform;
import org.eclipse.birt.report.engine.api.EngineConfig;
import org.eclipse.birt.report.engine.api.HTMLActionHandler;
import org.eclipse.birt.report.engine.api.HTMLRenderOption;
import org.eclipse.birt.report.engine.api.HTMLServerImageHandler;
import org.eclipse.birt.report.engine.api.IReportEngine;
import org.eclipse.birt.report.engine.api.IReportEngineFactory;




// TODO: Auto-generated Javadoc
/**
 * The class ReportBirtEngine initializes the birt engine to create reports.
 */
public class ReportBirtEngine
{

    /** The catalina home. */
    private static final String CATALINA_HOME = System.getProperty("catalina.base");
    /** The Constant MUTEX. */
    private static final Object MUTEX = new Object();
    /** The birt engine. */
    private static volatile IReportEngine birtEngine = null;
    /** The report props. */
    private static Properties reportProps = new Properties();
    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(ReportBirtEngine.class);
    private static Properties configProps = new Properties();
    private final static String configFile = "BirtConfig.properties";
    static Map<String, String> confMap = ConfUtil.getInstance().getKeyValues("[BirtReport]", "Message.properties");


    /** The key map. */
    /**
     * Initializes the birt config.
     */
    public static synchronized void initBirtConfig()
    {
    }


    public ReportBirtEngine()
    {
    }


    /**
     * Returns the birt engine.
     * 
     * @param CALALINA_HOME_ the calalina home
     * @return the birt engine
     */
    public static IReportEngine getBirtEngine()
    {
        if (birtEngine == null)
        {
            synchronized (MUTEX)
            {
                if (birtEngine == null)
                {
                    EngineConfig config = new EngineConfig();
                    ReadConfigProperties();
                    Log log = LogFactoryUtil.getLog("com.alepo");
                    Level level = Level.OFF;
                    if (log.isFatalEnabled())
                        level = Level.SEVERE;
                    if (log.isWarnEnabled())
                        level = Level.WARNING;
                    if (log.isInfoEnabled())
                        level = Level.FINER;
                    if (log.isDebugEnabled())
                        level = Level.INFO;
                    if (log.isTraceEnabled())
                        level = Level.ALL;
                    config.setLogConfig(CATALINA_HOME+"/logs/", level);
                    config.setEngineHome("");
                    config.setEngineHome(CATALINA_HOME+"/webapps/ROOT/platform");
                    HTMLRenderOption emitterConfig = new HTMLRenderOption();
                    emitterConfig.setActionHandler(new HTMLActionHandler());
                    HTMLServerImageHandler imageHandler = new HTMLServerImageHandler();
                    emitterConfig.setImageHandler(imageHandler);
                    config.setEmitterConfiguration("html", emitterConfig);
                    try
                    {
                        Platform.startup(config);
                        IReportEngineFactory factory = (IReportEngineFactory) Platform
                                .createFactoryObject(IReportEngineFactory.EXTENSION_REPORT_ENGINE_FACTORY);
                        birtEngine = factory.createReportEngine(config);
                    }
                    catch (BirtException e)
                    {
                        logger.error("Failed to start BIRT engine:: " + e);
                        return null; //Return null if BIRT engine startup fails
                    }
                }
            }
        }
        return birtEngine;
    }


    /**
     * Destroys the birt engine.
     */
    public static synchronized void destroyBirtEngine()
    {
        if (birtEngine == null)
        {
            return;
        }
        birtEngine.destroy();
        Platform.shutdown();
        birtEngine = null;
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#clone()
     */
    public Object clone() throws CloneNotSupportedException
    {
        throw new CloneNotSupportedException();
    }


    /**
     * Reads the config properties.
     */
    private static void ReadConfigProperties()
    {
        reportProps.setProperty("ALEPO_DS_DriverClass", PropsUtil.get("jdbc.read.driverClassName"));
        reportProps.setProperty("ALEPO_DS_DBURL", PropsUtil.get("jdbc.read.url"));
        reportProps.setProperty("ALEPO_DS_USERID", PropsUtil.get("jdbc.read.username"));
        reportProps.setProperty("ALEPO_DS_PASSWORD", PropsUtil.get("jdbc.read.password"));
    }


    /**
     * Returns all the report property as query string.
     * 
     * @return the string
     */
    public static String getAllReportPropertyAsQueryString()
    {
        StringBuffer sQueryStringBuffer = new StringBuffer();
        boolean bFirst = true;
        for (Entry<Object, Object> entry : reportProps.entrySet())
        {
            if (!bFirst)
            {
                sQueryStringBuffer.append("&");
            }
            bFirst = false;
            sQueryStringBuffer.append(entry.getKey().toString());
            sQueryStringBuffer.append("=");
            sQueryStringBuffer.append(entry.getValue());
        }
        return sQueryStringBuffer.toString();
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
        String[] valueArray = {parameter};
        return valueArray;
    }
}
