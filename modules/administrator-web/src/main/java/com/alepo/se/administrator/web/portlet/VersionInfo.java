package com.alepo.se.administrator.web.portlet;

import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.URL;
import java.net.URLClassLoader;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

import org.osgi.framework.Bundle;


public class VersionInfo
{

    String moduleName = StringPool.BLANK;
    String version = StringPool.BLANK;
    String revision = StringPool.BLANK;
    String pluginName = StringPool.BLANK;
    String branch = StringPool.BLANK;
    String tags = StringPool.BLANK;
    String commitId = StringPool.BLANK;
    String buildOn;
    String lastModifiedOn;


    public String getModuleName()
    {
        return moduleName;
    }


    public void setModuleName(String moduleName)
    {
        this.moduleName = moduleName;
    }


    public String getVersion()
    {
        return version;
    }


    public void setVersion(String version)
    {
        this.version = version;
    }


    public String getRevision()
    {
        return revision;
    }


    public void setRevision(String revision)
    {
        this.revision = revision;
    }


    public String getPluginName()
    {
        return pluginName;
    }


    public void setPluginName(String pluginName)
    {
        this.pluginName = pluginName;
    }


    public String getBranch()
    {
        return branch;
    }


    public void setBranch(String repositoryBranch)
    {
        this.branch = repositoryBranch;
    }


    public String getBuildOn()
    {
        return buildOn;
    }


    public void setBuildOn(String buildOn)
    {
        this.buildOn = buildOn;
    }


    public String getLastModifiedOn()
    {
        return lastModifiedOn;
    }


    public void setLastModifiedOn(String lastModifiedOn)
    {
        this.lastModifiedOn = lastModifiedOn;
    }


    public void setTags(String tags)
    {
        this.tags = tags;
    }


    public String getTags()
    {
        return tags;
    }


    public void setCommitId(String commitId)
    {
        this.commitId = commitId;
    }


    public String getCommitId()
    {
        return commitId;
    }


    public VersionInfo build(Bundle bundle)
    {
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
        catch (Exception e)
        {
            // TODO: handle exception
        }
        return this;
    }


    @Override
    public String toString()
    {
        return moduleName + ":" + version + ":" + revision + ":" + pluginName + ":" + branch + ":" + buildOn + ":" + lastModifiedOn;
    }
}
