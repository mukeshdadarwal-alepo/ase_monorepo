<%@page import="java.util.regex.Matcher"%>
<%@page import="java.util.regex.Pattern"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.jmx.beans.AlepoConfiguration"%>

<%@page import="com.alepo.product.factory.CMProcessingFactory"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@ include file="../init.jsp"%>
<%
   	PortletURL nodeUrl = renderResponse.createRenderURL();
	nodeUrl.setParameter("p_p_state","exclusive");
	nodeUrl.setParameter("CMD", "nodeview");
    nodeUrl.setParameter("nodeId",""+request.getParameter("nodeId"));
    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(Integer.parseInt(request.getParameter("nodeId")));
    ConfNodeType nodeType = ConfNodeTypeLocalServiceUtil.getConfNodeType(node.getNodeType());
    String installPath = nodeType.getInstallationPath();
    
    String probeParamString = nodeType.getParams();
    Matcher mat = Pattern.compile("NODESERVER\\[(.*?)\\]").matcher(probeParamString);
    String serverType = "";
    if (mat.find())
    {
        //Pattern pat1 = Pattern.compile("(.*?)=(.*?),");
        Matcher mat1 = Pattern.compile("type=(.*?),").matcher(mat.group(1));
        if (mat1.find())
        {
            serverType = mat1.group(1);
            serverType = serverType.replace("HOST", node.getHost());

%>
<%
    }
  }
	
	Map<String, Object> finalMap = CMProcessingFactory.getInstance().getApplicationVersion(serverType, installPath,node);
	Map<String, Object> rootMap =  (Map<String, Object>)finalMap.get("ROOT");
	Map<String, Object> moduleMap = (Map<String, Object>)finalMap.get("SUBMODULES");
	
	
%>

<script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#versioninfo-table').dataTable({
			"bAutoWidth": false,
			"aaSorting": [[ 5, "asc" ]],
			"iDisplayLength": 5,
			"sDom": 'fCRtp',
			"sPaginationType": "full_numbers"
		});
	});
</script>

<input style="margin:0 0 5px" type="button" value="Back To Node View" onClick="return loadContents('<%=nodeUrl%>')" id="back-button"/>
<% if(finalMap.containsKey("ERROR")){%>
<span class='response portlet-msg-error'><%=finalMap.get("ERROR") %></span>
<%}else if(rootMap.size()< 1){%>
<span class='response portlet-msg-error'><liferay-ui:message key='Connection Failure....! Please check JMX Agent is running ' /></span>
<%}else{ %>
<fieldset>
	<legend><liferay-ui:message key="NODETYPES_LOAD_VERSION" /></legend>
	
	<Table class="taglib-search-iterator" width="100%">
		<tr>
			<td>
				<Table class="taglib-search-iterator" width="100%">
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="NODETYPES_VERSION" /></label></a></td>
						<td><%=String.valueOf(rootMap.get("module.label"))%></td>
					</tr>
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="NODETYPES_REV" /></label></a></td>
						<td><%=String.valueOf(rootMap.get("module.revision"))%></td>
					</tr>
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="NODETYPES_REPOSITORY_BRANCH" /></label></a></td>
						<td><%=String.valueOf(rootMap.get("module.branch"))%></td>
					</tr>
					<tr>
						<td width="5%"><a href="javascript:;;"><label><liferay-ui:message key="NODETYPES_NUMBER_OF_SUBMODULES" /></label></a></td>
						<td><%=String.valueOf(rootMap.get("module.branch"))%></td>
					</tr>
				</table>
			</td>
			<td>
				<Table class="taglib-search-iterator" width="100%">
					<tr>
						<td align="right"><a href="javascript:;;"><label style="text-decoration: underline"><liferay-ui:message key="NODETYPES_BUILD_DATE" /></label></a></td>
					</tr>
					<tr>
						<td align="right"><%=String.valueOf(rootMap.get("build.date"))%></td>
					</tr>
				</table>
			</td>
		</tr>
	</Table>
	<%if(!serverType.trim().equalsIgnoreCase("RBSISP") && moduleMap!=null && (!serverType.trim().equalsIgnoreCase("JETTY"))){ %>
	<hr/>
	<br />
	
	<table
		id="versioninfo-table"
		class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="NODETYPES_BUILD_NAME" /></th>
				<th><liferay-ui:message key="NODETYPES_VERSION" /></th>
				<th width="1"><liferay-ui:message key="NODETYPES_REV" /></th>
				<th width="1"><liferay-ui:message key="NODETYPES_PLUGIN_NAME" /></th>
				<th><liferay-ui:message key="NODETYPES_REPOSITORY_BRANCH" /></th>
				<th ><liferay-ui:message key="NODETYPES_BUILD_DATE" /></th>
			</tr>
		</thead>
		<tbody>
			<%
			
			if(moduleMap!=null && moduleMap.size()>0){
				for(int i=1; i<moduleMap.size(); i++){
					Map<String,Object> result = (Map<String,Object>)moduleMap.get(""+i);
					
					%>
				<tr>
					<td><%=result.get("module.name")%></td>
					<td><%=result.get("module.label")%></td>
					<td><%=result.get("module.revision")%></td>
					<td><%=result.get("module.name")%></td>
					<td><%=result.get("module.branch")%></td>
					<td ><%=result.get("build.date")%></td>
				</tr>
					<%
				}
		
			}
			%>
			
		</tbody>
	</table>
	<%} %>
</fieldset>
<%}%>