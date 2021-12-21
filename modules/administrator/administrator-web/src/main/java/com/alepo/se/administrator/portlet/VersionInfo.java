package com.alepo.se.administrator.portlet;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.osgi.framework.Bundle;


public class VersionInfo
{

    String moduleName;
    String version;
    String revision;
    String pluginName;
    String repositoryBranch;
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


    public String getRepositoryBranch()
    {
        return repositoryBranch;
    }


    public void setRepositoryBranch(String repositoryBranch)
    {
        this.repositoryBranch = repositoryBranch;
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


    public VersionInfo build(Bundle bundle)
    {
        LocalDateTime lastBuildOn = Instant.ofEpochMilli(bundle.getLastModified()).atZone(ZoneId.systemDefault()).toLocalDateTime();
        this.setBuildOn(lastBuildOn);
        this.setLastModifiedOn(lastBuildOn);
        this.setModuleName(GetterUtil.getString(bundle.getHeaders().get("Bundle-Name"), StringPool.BLANK));
        this.setPluginName(GetterUtil.getString(bundle.getSymbolicName(), StringPool.BLANK));
        this.setRepositoryBranch(GetterUtil.getString(bundle.getHeaders().get("RepositoryBranch"), StringPool.BLANK));
        this.setRevision(GetterUtil.getString(bundle.getHeaders().get("Revision"), StringPool.BLANK));
        this.setVersion(bundle.getVersion().toString());
        return this;
    }


    @Override
    public String toString()
    {
        return moduleName+":"+
                version+":"+
                revision+":"+
                pluginName+":"+
                repositoryBranch+":"+
                buildOn + ":" +
                lastModifiedOn;
    }
}
