/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.helper;

/**
 * The class LanguageLoaderUtil contains the utility methods to load the language
 * resources related to language key and value.
 */
@Deprecated
public class LanguageLoaderUtil
{
    /*
    
    *//** The LOG. */
    /*
     * private static final Log LOG = LogFactoryUtil.getLog(LanguageLoaderUtil.class);
     *//** The message resources. */
    /*
     * private com.liferay.portal.language.LanguageResources messageResources;
     *//** The default lang id. */
    /*
     * private String defaultLangId;
     *//** The locales. */
    /*
     * private Locale[] locales;
     * 
     *//**
        * Instantiates a new language loader util.
        * 
        * @param messageResources the message resources
        */
    /*
     * public LanguageLoaderUtil(LanguageResources messageResources) {
     * this.messageResources = messageResources; defaultLangId =
     * LocaleUtil.toLanguageId(LocaleUtil.getDefault()); locales =
     * LanguageUtil.getAvailableLocales(); }
     * 
     *//**
        * Loads the language resource.
        */
    /*
     * public void loadLanguageResources() { LOG.info("Locale ID array is: " +
     * Arrays.toString(locales)); try { loadDefaultResource(locales);
     * LOG.info("loading Language-ext.properties completed");
     * loadOverriddenResources(locales); executor.shutdown(); } catch (Throwable t) {
     * LOG.error(t); } }
     * 
     *//**
        * Loads the overridden resource.
        * 
        * @param locales the locales
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private void loadOverriddenResources(Locale[] locales) throws IOException {
     * Properties pro = new Properties(); getResourceFilePropertiesAndDeleteResource(
     * "content/Language-ext-overridden.properties", pro);
     * getResourceFilePropertiesAndDeleteResource("content/Language-ext-overridden_" +
     * defaultLangId + ".properties", pro); Map<String, Properties>
     * loadLocaleOverriddenProperties = loadLocaleOverriddenFiles(locales);
     * updateOverriddenResourcesInDB(pro, loadLocaleOverriddenProperties); }
     * 
     *//**
        * Updates the overridden resource in DB.
        * 
        * @param pro the pro
        * @param localePropertiesMap the locale properties map
        */
    /*
     * private void updateOverriddenResourcesInDB(Properties pro, Map<String, Properties>
     * localePropertiesMap) { Iterator<Entry<Object, Object>> itr =
     * pro.entrySet().iterator(); while (itr.hasNext()) { Entry<Object, Object> entry =
     * itr.next(); // update default here... LanguageResourcesPK pk = new
     * LanguageResourcesPK(String.valueOf(entry.getKey()), defaultLangId);
     * com.alepo.se.administrator.model.LanguageResources records = null; String
     * recordValue = ""; try { records =
     * LanguageResourcesLocalServiceUtil.getLanguageResources(pk); recordValue =
     * GetterUtil.getString(records.getContent()); } catch (Exception e) { } if (records
     * == null) { records = new LanguageResourcesImpl(); } records.setPrimaryKey(pk);
     * records.setLocale(defaultLangId);
     * records.setLanguageKey(String.valueOf(entry.getKey()));
     * records.setContent(String.valueOf(entry.getValue())); try { if
     * (!recordValue.equals(String.valueOf(entry.getValue()))) {
     * LanguageResourcesLocalServiceUtil.updateLanguageResources(records, true); } } catch
     * (Throwable th) { LogFactoryUtil.getLog(this.getClass()).error(th); } for (Locale
     * locale : locales) { String languageId = LocaleUtil.toLanguageId(locale); if
     * (!languageId.equals(defaultLangId)) { String languageValue = null; if
     * (localePropertiesMap.containsKey(locale.getLanguage()) && localePropertiesMap
     * .get(locale.getLanguage()).containsKey(String.valueOf(entry.getKey()))) {
     * languageValue = localePropertiesMap.get(locale.getLanguage())
     * .getProperty(String.valueOf(entry.getKey())); LOG.trace("Langauge file " +
     * locale.getLanguage() + " contains " + String.valueOf(entry.getKey())); } else {
     * LOG.trace("Langauge file " + locale.getLanguage() + " file doen't have " +
     * String.valueOf(entry.getKey())); languageValue = String.valueOf(entry.getValue());
     * } // update localized here... pk = new
     * LanguageResourcesPK(String.valueOf(entry.getKey()), languageId); records = null;
     * recordValue = ""; try { records =
     * LanguageResourcesLocalServiceUtil.getLanguageResources(pk); recordValue =
     * GetterUtil.getString(records.getContent()); } catch (Exception e) { } if (records
     * == null) { records = new LanguageResourcesImpl(); records.setLocale(languageId);
     * records.setLanguageKey(String.valueOf(entry.getKey()));
     * records.setContent(languageValue); if (!recordValue.equals(languageValue)) {
     * executor.execute(new LanguageResourceUpdateThread(records)); } } } } } }
     * 
     *//**
        * Loads the locale overridden files.
        * 
        * @param locales the locales
        * @return the map
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Map<String, Properties> loadLocaleOverriddenFiles(Locale[] locales) throws
     * IOException { Map<String, Properties> localePropertiesMap = new HashMap<String,
     * Properties>(); for (Locale locale : locales) { String languageId =
     * LocaleUtil.toLanguageId(locale); if (!languageId.equals(defaultLangId) &&
     * !localePropertiesMap.containsKey(locale.getLanguage())) { String resourceName =
     * "content/Language-ext-overridden_" + locale.getLanguage() + ".properties";
     * Properties languagePro = getResourceFilePropertiesAndDeleteResource(resourceName);
     * localePropertiesMap.put(locale.getLanguage(), languagePro); } } return
     * localePropertiesMap; }
     * 
     *//**
        * Returns the resource file properties and deletes resource.
        * 
        * @param resourcePath the resource path
        * @param pro the pro
        * @return the resource file properties and delete resource
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Properties getResourceFilePropertiesAndDeleteResource(String resourcePath,
     * Properties pro) throws IOException { return getResourceFileProperties(resourcePath,
     * pro, true); }
     * 
     *//**
        * Returns the resource file properties and deletes resource.
        * 
        * @param resourcePath the resource path
        * @return the resource file properties and delete resource
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Properties getResourceFilePropertiesAndDeleteResource(String resourcePath)
     * throws IOException { return getResourceFileProperties(resourcePath, true); }
     * 
     *//**
        * Reloads the message resource bundle.
        */
    /*
     * public void reloadMessageResourceBundle() { messageResources.reload(); }
     * 
     *//**
        * Loads the default resource.
        * 
        * @param locales the locales
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private void loadDefaultResource(Locale[] locales) throws IOException { String
     * resourceFile = "content/Language-ext.properties"; Properties languageProperty =
     * getResourceFileProperties(resourceFile); for (Locale locale : locales) { String
     * languageId = LocaleUtil.toLanguageId(locale); Iterator<Entry<Object, Object>> itr =
     * languageProperty.entrySet().iterator(); LanguageResourcesPK pk = new
     * LanguageResourcesPK(); while (itr.hasNext()) { Entry<Object, Object> entry =
     * itr.next(); String localizedLang = messageResources.getMessage(locale,
     * String.valueOf(entry.getKey()), true); String defaultLocalizedLang =
     * messageResources.getMessage(LocaleUtil.getDefault(),
     * String.valueOf(entry.getKey()), true); if (!languageId.equals(defaultLangId) &&
     * localizedLang.equalsIgnoreCase(defaultLocalizedLang)) {
     * LOG.trace("Localized Language defined for key [" + entry.getKey() +
     * "] for Locale [" + languageId + "].. Skiping to store in DB"); } else {
     * pk.setLanguageKey(String.valueOf(entry.getKey())); pk.setLocale(languageId);
     * com.alepo.se.administrator.model.LanguageResources records = null; try { records =
     * LanguageResourcesLocalServiceUtil.getLanguageResources(pk); } catch (Exception e) {
     * } if (records == null) { records = new LanguageResourcesImpl();
     * records.setLocale(languageId);
     * records.setLanguageKey(String.valueOf(entry.getKey()));
     * records.setContent(localizedLang); executor.execute(new
     * LanguageResourceAddThread(records)); } } } } }
     * 
     *//**
        * Returns the resource file properties.
        * 
        * @param resourceFile the resource file
        * @return the resource file properties
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Properties getResourceFileProperties(String resourceFile) throws
     * IOException { return getResourceFileProperties(resourceFile, false); }
     * 
     *//**
        * Returns the resource file properties.
        * 
        * @param resourceFile the resource file
        * @param deleteAfterReading the delete after reading
        * @return the resource file properties
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Properties getResourceFileProperties(String resourceFile, boolean
     * deleteAfterReading) throws IOException { Properties languageProperty = new
     * Properties(); return getResourceFileProperties(resourceFile, languageProperty,
     * deleteAfterReading); }
     * 
     *//**
        * Returns the resource file properties.
        * 
        * @param resourceFile the resource file
        * @param languageProperty the language property
        * @param deleteAfterReading the delete after reading
        * @return the resource file properties
        * @throws IOException Signals that an I/O exception has occurred.
        */
    /*
     * private Properties getResourceFileProperties(String resourceFile, Properties
     * languageProperty, boolean deleteAfterReading) throws IOException { ClassLoader
     * classLoader = getClass().getClassLoader(); URL url =
     * classLoader.getResource(resourceFile); if (url != null) { InputStream is =
     * url.openStream(); Reader reader = new InputStreamReader(is,
     * Charset.forName("UTF-8")); languageProperty.load(reader); is.close(); if
     * (deleteAfterReading) { if (!deleteAfterReading(url.getFile())) {
     * LOG.info("Failed to delete resource file, please delete it manually [" +
     * url.getFile() + "]"); } } } return languageProperty; }
     * 
     *//**
        * Deletes the file after reading.
        *
        * @param file the file
        * @return true, if successful
        */
    /*
     * private boolean deleteAfterReading(String file) { try { File mainFile = new
     * File(file); return mainFile.delete(); } catch (Exception e) {
     * LOG.error(e.getMessage()); LOG.debug(e); return false; } }
     * 
     *//**
        * Decrements and checks for reload resource.
        */
    /*
     * private void decrementAndCheckForReloadResource() { int decrementAndGet =
     * tasksSubmitted.decrementAndGet(); if (decrementAndGet <= 0) {
     * LOG.info("Language loading completed, reloading message resources");
     * reloadMessageResourceBundle(); } }
     * 
     *//** The thread count. */
    /*
     * private static int threadCount = GetterUtil
     * .getInteger(ConfUtil.getInstance().getKeyValue("Misc", "LanguageThreadCount",
     * "admin.conf"), 20);
     *//** The executor. */
    /*
     * private static ExecutorService executor = Executors.newFixedThreadPool(threadCount,
     * new LanguageLoaderThreadFactory());
     *//** The tasks submitted. */
    /*
     * private final AtomicInteger tasksSubmitted = new AtomicInteger(0);
     * 
     *//**
        * The class LanguageResourceUpdateThread.
        */
    /*
     * private class LanguageResourceUpdateThread implements Runnable {
     * 
     *//** The records. */
    /*
     * private com.alepo.se.administrator.model.LanguageResources records;
     * 
     *//**
        * Instantiates a new language resource update thread.
        * 
        * @param records the records
        */
    /*
     * public
     * LanguageResourceUpdateThread(com.alepo.se.administrator.model.LanguageResources
     * records) { this.records = records; tasksSubmitted.incrementAndGet(); }
     * 
     * 
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     * 
     * @Override public void run() { try {
     * LanguageResourcesLocalServiceUtil.updateLanguageResources(records, true); } catch
     * (Exception ex) { LOG.trace("Failed to update language key for " +
     * records.getLanguageKey() + " because " + ex.getMessage()); }
     * decrementAndCheckForReloadResource(); } }
     * 
     *//**
        * The class LanguageResourceAddThread.
        */
    /*
     * private class LanguageResourceAddThread implements Runnable {
     * 
     *//** The records. */
    /*
     * private com.alepo.se.administrator.model.LanguageResources records;
     * 
     *//**
        * Instantiates a new language resource add thread.
        * 
        * @param records the records
        */
    /*
     * public LanguageResourceAddThread(com.alepo.se.administrator.model.LanguageResources
     * records) { this.records = records; tasksSubmitted.incrementAndGet(); }
     * 
     * 
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     * 
     * @Override public void run() { try {
     * LanguageResourcesLocalServiceUtil.addLanguageResources(records); } catch (Exception
     * ex) { LOG.trace("Failed to add language key for " + records.getLanguageKey() +
     * " because " + ex.getMessage()); } decrementAndCheckForReloadResource(); } }
     * 
     *//**
        * A factory for creating LanguageLoaderThread objects.
        */
    /*
     * private static class LanguageLoaderThreadFactory implements ThreadFactory {
     * 
     *//** The integer. */
    /*
     * private final AtomicInteger integer = new AtomicInteger(1);
     * 
     *//**
        * Instantiates a new language loader thread factory.
        */
    /*
     * public LanguageLoaderThreadFactory() {
     * LOG.info("Initialized Language Loader ExecutorService with [" + threadCount +
     * "] threads"); }
     * 
     * 
     * (non-Javadoc)
     * 
     * @see java.util.concurrent.ThreadFactory#newThread(java.lang.Runnable)
     * 
     * @Override public Thread newThread(Runnable run) { return new Thread(run,
     * "LanguageLoaderThreadFactory-Thread-" + integer.getAndIncrement()); } }
     */}
