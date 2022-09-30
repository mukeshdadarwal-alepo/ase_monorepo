package com.alepo.se.administrator.web.portlet;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.URL;
import java.net.URLClassLoader;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Locale;
import java.util.ResourceBundle;

import org.osgi.framework.Bundle;


public class VersionInfo
{

    String moduleName;
    String version;
    String revision;
    String pluginName;
    String branch;
    String tags;
    String commitId;
    LocalDateTime buildOn;
    LocalDateTime lastModifiedOn;
   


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


    public LocalDateTime getBuildOn()
    {
        return buildOn;
    }


    public void setBuildOn(LocalDateTime buildOn)
    {
        this.buildOn = buildOn;
    }


    public LocalDateTime getLastModifiedOn()
    {
        return lastModifiedOn;
    }


    public void setLastModifiedOn(LocalDateTime lastModifiedOn)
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
        LocalDateTime lastBuildOn = Instant.ofEpochMilli(bundle.getLastModified()).atZone(ZoneId.systemDefault()).toLocalDateTime();
        this.setBuildOn(lastBuildOn);
        this.setLastModifiedOn(lastBuildOn);
        this.setModuleName(GetterUtil.getString(bundle.getHeaders().get("Bundle-Name"), StringPool.BLANK));
        this.setPluginName(GetterUtil.getString(bundle.getSymbolicName(), StringPool.BLANK));
        this.setBranch(GetterUtil.getString(bundle.getHeaders().get("Branch"), StringPool.BLANK));
        this.setRevision(GetterUtil.getString(bundle.getHeaders().get("Revision"), StringPool.BLANK));
        this.setVersion(bundle.getVersion().toString());
        try
        {
            URL[] urls = {bundle.getResource("/")};
            ResourceBundle resourceBundle = ResourceBundle.getBundle("git", Locale.getDefault(), new URLClassLoader(urls));
            this.setVersion(resourceBundle.getString("git.build.version"));
            this.setBranch(resourceBundle.getString("git.branch"));
            this.setRevision(resourceBundle.getString("git.commit.id.abbrev"));
            this.setTags(resourceBundle.getString("git.tags"));
            this.setCommitId(resourceBundle.getString("git.commit.id"));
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
