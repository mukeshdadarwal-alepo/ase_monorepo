<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/nodetypes_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", ConfNodeType.class.getName());	
		
	ConfNodeType record = null;
	if(request.getParameter("recId")!=null){
		long recId = GetterUtil.getLong(request.getParameter("recId"));
		record = ConfNodeTypeLocalServiceUtil.getConfNodeType(recId);
		actionURL.setParameter("CMD", "edit");	
	
	
%>	
<script type="text/javascript">
	// Ajax function for duplicacy check
	
	jQuery(document).ready(function() {		
		makeAjaxSubmit('node-fm',false,true);		
	});	
	
</script> 
	
<div style="width:600px;">
<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">		
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td width="100"><label><liferay-ui:message key="NODETYPES_CLUSTERNAME" /><font color="red">*</font></label> </td>
			<td><input type="text" name="<portlet:namespace/>typeName" value ="<%=record.getTypeName() %>" size="40" class="required"></td>
		</tr>	
		<tr>
			<td><liferay-ui:message key="NODETYPES_INSTALLATION_PATH" /></label> <font color="red">*</font><label></td>
			<td><input type="text" name="<portlet:namespace/>installationPath" size="40"  value ="<%=record.getInstallationPath() %>" class="required"></td>
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_PARAMS" /></label></td>
			<td><textarea name="<portlet:namespace/>params"><%=record.getParams() %></textarea></td>
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_DESC" /></label></td>
			<td><textarea name="<portlet:namespace/>description"><%=record.getDescription() %></textarea></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="save-button" type="submit" value="Save" />
	<input id="cancel-button" type="button" value="Cancel"  onclick="javascript:  Liferay.Popup.close(this);" />
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	<input id="reset-button" type="reset" value="Reset">			
</form>
</div>
<% } %>
