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
<div class="container-fluid container-fluid-max-xl">
<fieldset>
	<legend></legend>
	
	<% 
	List<PluginPackage> packages = PluginPackageUtil.getInstalledPluginPackages();
	File mainPropertiesFile = new File(PrefsPropsUtil.getString("auto.deploy." + "tomcat" + ".dest.dir")
            + File.separator + "ROOT" + "/WEB-INF/classes/version.properties");
	if (mainPropertiesFile.exists())
	{
	    String propertiesString = FileUtil.read(mainPropertiesFile);
	    Properties props = PropertiesUtil.load(propertiesString);
	%>
	<H3 ><%=props.getProperty("module.description") %></H3>
	<Table class="taglib-search-iterator">
		<tr>
			<td>
				<Table class="taglib-search-iterator" width="100%">
					<tr>
						<td width="25%"><label><liferay-ui:message key="VERSION"/></label></td>
						<td><H4><%=props.getProperty("module.label") %></H4></td>
					</tr>
					<tr>
						<td width="25%"><label><liferay-ui:message key="REVISION"/></label></td>
						<td><H4><%=props.getProperty("module.revision") %></H4></td>
					</tr>
					<tr>
						<td width="25%"><label><liferay-ui:message key="REPOSITORY_BRANCH"/></label></td>
						<td><H4><%=props.getProperty("module.branch") %></H4></td>
					</tr>
					<tr>
						<td width="25%"><label><liferay-ui:message key="NUMBER_OF_SUB_MODULES"/></label></td>
						<td><H4><%=packages.size() %></H4></td>
					</tr>
					<tr>
						<td width="25%"><label ><liferay-ui:message key="BUILD_DATE"/></label></td>
						<td><H4><%=props.getProperty("build.date") %><H4></td>
					</tr>
				</table>
			</td>
		</tr>
	</Table>
	<%} %>
	<br />
	<hr/>
	<label><liferay-ui:message key="SUB_MODULES"/></label>
	<table
		id="versioninfo-table"
		class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="MODULE_NAME"/></th>
				<th><liferay-ui:message key="VERSION"/></th>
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
				<td><%=versionInfo.getVersion() %></td>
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
</fieldset>
</div>