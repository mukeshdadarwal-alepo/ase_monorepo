<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.plugin.PluginPackageUtil"%>
<%@page import="com.liferay.portal.kernel.plugin.PluginPackage"%>
<%@page import="com.liferay.portal.kernel.util.SystemProperties"%>
<%@page import="org.apache.commons.beanutils.PropertyUtils"%>
<%@page import="com.liferay.portal.util.PrefsPropsUtil"%>
<%@page import="java.io.File"%>
<%@page import="com.liferay.portal.kernel.util.FileUtil"%>
<%@page import="com.liferay.portal.kernel.util.PropertiesUtil"%>
<%@page import="java.util.Properties"%>
<%@page import="java.util.List"%>
<%@page import="com.alepo.se.administrator.web.portlet.VersionInfo"%>
<script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#versioninfo-table').dataTable({
			"bAutoWidth": false,
			"aaSorting": [[ 5, "asc" ]],
			"iDisplayLength": 100,
			"sDom": 'rRti'
		});
	});
</script>

<div class="card">
			<% 
			List<PluginPackage> packages = PluginPackageUtil.getInstalledPluginPackages();
			File mainPropertiesFile = new File(PrefsPropsUtil.getString("liferay.home")	+ File.separator + "git.properties");
			if (mainPropertiesFile.exists())
			{
				String propertiesString = FileUtil.read(mainPropertiesFile);
				Properties props = PropertiesUtil.load(propertiesString);
			%>
  <h4 class="alepo-card-header generic-text-color"><%=PropsUtil.get("alepo.application.name") %></h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label><liferay-ui:message key="VERSION"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<H4><%=props.getProperty("git.closest.tag.name") %></H4>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label><liferay-ui:message key="REVISION"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<H4><%=props.getProperty("git.commit.id.abbrev") %></H4>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label><liferay-ui:message key="REPOSITORY_BRANCH"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<H4><%=props.getProperty("git.branch") %></H4>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label><liferay-ui:message key="TAG"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<H4><%=props.getProperty("git.tags").isEmpty()? props.getProperty("git.closest.tag.name") : props.getProperty("git.tags")  %></H4>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label><liferay-ui:message key="NUMBER_OF_SUB_MODULES"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<H4><%=packages.size() %></H4>
			</div>
		</div>
		<div class="row px-4">
			<div class="col-md-4 pb-2">
				<label ><liferay-ui:message key="BUILD_DATE"/></label>
			</div>
			<div class="col-md-4 pb-2">
				<h4><%=props.getProperty("git.build.time") %></h4>
			</div>
		</div>
		<%
		String versionTag = props.getProperty("version_tag");
		if (versionTag != null && !versionTag.trim().isEmpty()) {
		%>
		<div class="row px-4">
            <div class="col-md-4 pb-2">
                <label ><liferay-ui:message key="PATCH_VERSION"/></label>
            </div>
            <div class="col-md-4 pb-2">
                <h4><%=versionTag %></h4>
            </div>
        </div>
		<% } %>
		<%} %>
		<br />
		<hr/>
		<div class="alptablewrapper">
		<div class="alepo-card-body">
		<h3 class="px-2"><liferay-ui:message key="SUB_MODULES"/></h3>
		<table
		id="versioninfo-table"
		class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="MODULE_NAME"/></th>
				<th><liferay-ui:message key="REVISION"/></th>
				<th><liferay-ui:message key="PLUGIN_NAME"/></th>
				<th><liferay-ui:message key="REPOSITORY_BRANCH"/></th>
				<th><liferay-ui:message key="BUILD_DATE"/></th>
				<th><liferay-ui:message key="TAGS"/></th>
			</tr>
		</thead>
		<tbody>
		
		
			<%
			List<VersionInfo> versionInfoList =  (List<VersionInfo>)request.getAttribute("versionInfoList");

			    for (VersionInfo versionInfo : versionInfoList)
			    {
			        
			%>
			<tr>
				<td><%= versionInfo.getModuleName()%></td>
				<td><%=versionInfo.getRevision()%></td>
				<td><%=versionInfo.getPluginName()%></td>
				<td><%=versionInfo.getBranch()%></td>
				<td><%=versionInfo.getBuildOn()%></td>
				<td><%=versionInfo.getTags()%></td>
			</tr>
			<%
			    }
			%>
		</tbody>
	</table>
	</div>
	</div>
	</div>
</div>	