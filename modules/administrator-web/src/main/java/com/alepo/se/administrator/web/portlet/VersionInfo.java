package com.alepo.se.administrator.web.portlet;

import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.ResourceBundle;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;


/**
 * The VersionInfo class is a utility class that provides access to version details of the
 * application.
 *
 * This class includes methods to retrieve the version number, build date, and other
 * relevant metadata related to the application's current release. It is typically used
 * for display in the application's about page or for logging purposes during startup or
 * troubleshooting.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class VersionInfo
{
    private static final Log LOGGER = LogFactoryUtil.getLog(VersionInfo.class);
    private final BundleContext bundleContext;

    String moduleName = StringPool.BLANK;
    String version = StringPool.BLANK;
    String revision = StringPool.BLANK;
    String pluginName = StringPool.BLANK;
    String branch = StringPool.BLANK;
    String tags = StringPool.BLANK;
    String commitId = StringPool.BLANK;
    String buildOn;
    String lastModifiedOn;

    /**
     * Default constructor that initializes the BundleContext
     */
    public VersionInfo() {
        this.bundleContext = FrameworkUtil.getBundle(VersionInfo.class).getBundleContext();
    }

    /**
     * Retrieves the name of the module.
     *
     * This method returns the name of the module, which is used to identify and reference
     * the module within the system. It is useful for display, configuration, and when
     * referencing the module in dependencies or documentation.
     *
     * @return The name of the module.
     *
     * @AIGeneratedComment.
     */
    public String getModuleName()
    {
        return moduleName;
    }


    /**
     * Assigns a new name to the module.
     *
     * This method is used to change the module's name to the specified string. It is used
     * when the module is being initialized or when renaming is required due to changes in
     * functionality or scope.
     *
     * @param moduleName the new name to assign to the module.
     *
     * @AIGeneratedComment.
     */
    public void setModuleName(String moduleName)
    {
        this.moduleName = moduleName;
    }


    /**
     * Gets the current version number of the software or module.
     *
     * This method returns the version number, which is used for identifying the release
     * state of the software or module. It is critical for ensuring the correct version is
     * being used or deployed.
     *
     * @return The current version number.
     *
     * @AIGeneratedComment.
     */
    public String getVersion()
    {
        return version;
    }


    /**
     * Sets the version number of the software or module.
     *
     * This method is used to update the version property to a new value, indicating a new
     * version of the software or module. It is important for version tracking, update
     * management, and compatibility checks.
     *
     * @param version the new version number to set.
     *
     * @AIGeneratedComment.
     */
    public void setVersion(String version)
    {
        this.version = version;
    }


    /**
     * Retrieves the revision identifier of the current working state.
     *
     * This method returns the revision identifier which can be used to refer to a
     * specific state or version in the version control history. It is useful for
     * operations that require knowledge of the current revision, such as updates or
     * rollbacks.
     *
     * @return The current revision identifier.
     *
     * @AIGeneratedComment.
     */
    public String getRevision()
    {
        return revision;
    }


    /**
     * Updates the revision identifier of the current working state.
     *
     * This method sets the revision property to the specified string, which represents a
     * specific state or version of the content. It is typically used in version control
     * scenarios to mark a specific point in the repository's history.
     *
     * @param revision the new revision identifier to set.
     *
     * @AIGeneratedComment.
     */
    public void setRevision(String revision)
    {
        this.revision = revision;
    }


    /**
     * Gets the name of the plugin.
     *
     * This method returns the current name of the plugin. The name is used to identify
     * the plugin within the system and can be used for display or retrieval purposes.
     *
     * @return The name of the plugin.
     *
     * @AIGeneratedComment.
     */
    public String getPluginName()
    {
        return pluginName;
    }


    /**
     * Assigns a new name to the plugin.
     *
     * This method is used to update the name of the plugin to the given string. It can be
     * used when initializing the plugin or changing its identity within the system.
     *
     * @param pluginName the new name to assign to the plugin.
     *
     * @AIGeneratedComment.
     */
    public void setPluginName(String pluginName)
    {
        this.pluginName = pluginName;
    }


    /**
     * Retrieves the current branch name of the repository.
     *
     * This method returns the name of the branch that is currently being used or worked
     * upon. It is useful for display purposes or when performing operations that are
     * branch-specific.
     *
     * @return The current branch name of the repository.
     *
     * @AIGeneratedComment.
     */
    public String getBranch()
    {
        return branch;
    }


    /**
     * Sets the branch name for the repository.
     *
     * This method updates the branch name property of the repository to the specified
     * value. It is typically used to switch the working branch or to update the branch
     * information.
     *
     * @param repositoryBranch the new branch name to set for the repository.
     *
     * @AIGeneratedComment.
     */
    public void setBranch(String repositoryBranch)
    {
        this.branch = repositoryBranch;
    }


    /**
     * Retrieves the build date of the version. The build date is the date when the
     * version was actually compiled or packaged.
     *
     * @return A string representing the build date of the version.
     *
     * @AIGeneratedComment.
     */
    public String getBuildOn()
    {
        return buildOn;
    }


    /**
     * Sets the build date for the version. This method records the date when the version
     * was built, which can be used for tracking and version control purposes.
     *
     * @param buildOn The date string to set as the build date for the version.
     *
     * @AIGeneratedComment.
     */
    public void setBuildOn(String buildOn)
    {
        this.buildOn = buildOn;
    }


    /**
     * Retrieves the last modified date of the version. This date indicates the most
     * recent point in time at which the version was altered or updated.
     *
     * @return A string representing the last modified date of the version.
     *
     * @AIGeneratedComment.
     */
    public String getLastModifiedOn()
    {
        return lastModifiedOn;
    }


    /**
     * Sets the last modified date for the version. This method updates the last modified
     * date property of the VersionInfo, reflecting the most recent changes made to the
     * version.
     *
     * @param lastModifiedOn The date string to set as the last modified date.
     *
     * @AIGeneratedComment.
     */
    public void setLastModifiedOn(String lastModifiedOn)
    {
        this.lastModifiedOn = lastModifiedOn;
    }


    /**
     * Assigns tags to the version. This method allows for the addition of descriptive
     * tags to the VersionInfo object, which can be used for marking or categorization
     * purposes.
     *
     * @param tags The tags to be set for the version.
     *
     * @AIGeneratedComment.
     */
    public void setTags(String tags)
    {
        this.tags = tags;
    }


    /**
     * Retrieves the tags associated with the version. Tags are typically used to mark
     * specific points in the version history or to highlight certain features or fixes.
     *
     * @return A string containing the tags associated with the version.
     *
     * @AIGeneratedComment.
     */
    public String getTags()
    {
        return tags;
    }


    /**
     * Sets the commit identifier (commit ID) for the version. This method updates the
     * commit ID property of the VersionInfo object to reflect a new state of the source
     * code.
     *
     * @param commitId The new commit ID to be set for the version.
     *
     * @AIGeneratedComment.
     */
    public void setCommitId(String commitId)
    {
        this.commitId = commitId;
    }


    /**
     * Retrieves the commit identifier (commit ID) of the version. The commit ID is a
     * unique identifier for the state of the source code from which the version was
     * built.
     *
     * @return The commit ID of the version.
     *
     * @AIGeneratedComment.
     */
    public String getCommitId()
    {
        return commitId;
    }


    /**
     * Constructs a VersionInfo object using the data provided in the Bundle parameter.
     * This method extracts necessary version details from the bundle and initializes a
     * new VersionInfo instance with these values.
     *
     * @param bundle The Bundle containing version information to build the VersionInfo
     *            object.
     * @return A newly created VersionInfo instance with values extracted from the
     *         provided bundle.
     *
     * @AIGeneratedComment.
     */
    public VersionInfo build(Bundle bundle) throws IOException {
        try
        {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime lastBuildOn = Instant.ofEpochMilli(bundle.getLastModified()).atZone(ZoneId.systemDefault()).toLocalDateTime();
            this.setBuildOn(lastBuildOn.format(formatter));
            this.setLastModifiedOn(lastBuildOn.format(formatter));
            this.setModuleName(GetterUtil.getString(bundle.getHeaders().get("Bundle-Name"), StringPool.BLANK));
            this.setPluginName(GetterUtil.getString(bundle.getSymbolicName(), StringPool.BLANK));
            this.setBranch(GetterUtil.getString(bundle.getHeaders().get("Branch"), StringPool.BLANK));
            this.setRevision(GetterUtil.getString(bundle.getHeaders().get("Revision"), StringPool.BLANK));
            this.setVersion(bundle.getVersion().toString());
            //
            URL[] urls = {bundle.getResource("/")};
            ResourceBundle resourceBundle = ResourceBundle.getBundle("git", Locale.getDefault(), new URLClassLoader(urls));
            if (resourceBundle != null)
            {
                this.setVersion(bundle.getHeaders().get("Bundle-Version"));
                this.setBranch(resourceBundle.getString("git.branch"));
                this.setRevision(resourceBundle.getString("git.commit.id.abbrev"));
                this.setTags(Objects.requireNonNullElse(resourceBundle.getString("git.tags"),
                        Objects.requireNonNullElse(resourceBundle.getString("git.closest.tag.name"), StringPool.BLANK)));
                this.setCommitId(resourceBundle.getString("git.commit.id"));
            }
        }
        catch (Exception e) {
            LOGGER.error("Error loading ResourceBundle, attempting alternative approaches", e);
            String[] commonLocations = {
                    "git.properties",
                    "META-INF/git.properties",
                    "WEB-INF/classes/git.properties",
                    "OSGI-INF/git.properties",
                    "git/git.properties"
            };
            if (!tryDirectPathLookup(bundle, commonLocations)) {
                tryFragmentHostBundle(bundle, commonLocations);
            }
        }
        return this;
    }


    /**
     * Converts the VersionInfo object to its string representation, typically for logging
     * or debugging purposes. This method provides a human-readable format that includes
     * all the relevant information about the version.
     *
     * @return A string representation of the VersionInfo object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return moduleName + ":" + version + ":" + revision + ":" + pluginName + ":" + branch + ":" + buildOn + ":" + lastModifiedOn;
    }

    // Helper method to load git properties from a URL
    private boolean loadGitProperties(Bundle bundle, URL gitPropertiesUrl) {
        Properties gitProps = new Properties();
        try (InputStream input = gitPropertiesUrl.openStream()) {
            gitProps.load(input);

            this.setVersion(bundle.getHeaders().get("Bundle-Version"));
            this.setBranch(gitProps.getProperty("git.branch"));
            this.setRevision(gitProps.getProperty("git.commit.id.abbrev"));
            this.setTags(Objects.requireNonNullElse(gitProps.getProperty("git.tags"),
                    Objects.requireNonNullElse(gitProps.getProperty("git.closest.tag.name"), StringPool.BLANK)));
            this.setCommitId(gitProps.getProperty("git.commit.id"));
            return true;
        } catch (Exception e) {
            LOGGER.warn("Failed to load git properties from URL: " + gitPropertiesUrl, e);
            return false;
        }
    }

    // Try direct path lookup for git.properties
    private boolean tryDirectPathLookup(Bundle bundle, String[] locations) {
        for (String location : locations) {
            URL gitPropertiesUrl = bundle.getEntry(location);
            if (gitPropertiesUrl != null) {
                return loadGitProperties(bundle, gitPropertiesUrl);
            }
        }
        LOGGER.debug("Could not find git.properties in common locations for bundle: " + bundle.getSymbolicName());
        return false;
    }

    // Try to get git.properties from host bundle if this is a fragment
    private boolean tryFragmentHostBundle(Bundle bundle, String[] locations) {
        Optional<String> fragmentHostOpt = Optional.ofNullable(bundle.getHeaders().get("Fragment-Host"))
                .map(Object::toString);

        if (!fragmentHostOpt.isPresent()) {
            return false;
        }

        String fragmentHost = fragmentHostOpt.get();
        // Extract host bundle symbolic name (remove version if present)
        String hostSymbolicName = fragmentHost.contains(";") ?
                fragmentHost.substring(0, fragmentHost.indexOf(";")).trim() :
                fragmentHost.trim();

        Optional<Bundle> hostBundleOpt = findBundleByName(hostSymbolicName);
        return hostBundleOpt.map(hostBundle -> tryDirectPathLookup(hostBundle, locations))
                .orElse(false);
    }

    // Helper to find a bundle by its symbolic name
    private Optional<Bundle> findBundleByName(String symbolicName) {
        Bundle[] allBundles = bundleContext.getBundles();
        if (allBundles == null || allBundles.length == 0) {
            LOGGER.warn("No bundles found in BundleContext");
            return Optional.empty();
        }

        for (Bundle b : allBundles) {
            if (b.getSymbolicName().equals(symbolicName)) {
                return Optional.of(b);
            }
        }

        LOGGER.debug("Could not find bundle with symbolic name: " + symbolicName);
        return Optional.empty();
    }
}