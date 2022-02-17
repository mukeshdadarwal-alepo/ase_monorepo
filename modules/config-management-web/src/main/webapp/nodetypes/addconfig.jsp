<%@page import="com.alepo.product.ase.service.ConfFilePathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfFilePath"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.alepo.product.ase.service.ConfNodeTypeLocalService"%>
<%@page import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.alepo.product.ase.model.ConfOperations"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.Junction"%>
<%@page import="com.alepo.product.ase.service.ConfOperationsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@ include file="../init.jsp"%>
<%
	
String allowedExtensions = ConfUtil.getInstance().getKeyValue("ConfigurationManagement", "allowedExtensions",
"admin.conf");

String allowedFileNames = ConfUtil.getInstance().getKeyValue("ConfigurationManagement", "allowedFileNames",
"admin.conf");

	//added ajax specific code
	String strutsActionPath = "/ase/nodetypes_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", ConfFilePath.class.getName());	
	actionURL.setParameter("CMD", "edit");	
	actionURL.setParameter("generatePrimaryKey", "true");	
	
	ConfFilePath record = ConfFilePathLocalServiceUtil.createConfFilePath(0);
	if(request.getParameter("recId")!=null){
		int recId = Integer.parseInt(request.getParameter("recId"));
		record = ConfFilePathLocalServiceUtil.getConfFilePath(recId);
		actionURL.setParameter("CMD", "edit");	
	}else{
		actionURL.setParameter("CMD", "process");	
	}
	
%>	

<script type="text/javascript">	
	jQuery(document).ready(function() {	
			
		$.validator.addMethod("configFile", function(value, element) {
					var param = '<%=allowedExtensions%>'.replace(/,/g, '|');
					var param1 = '<%=allowedFileNames%>'.replace(/,/g, '|');
					return this.optional(element) || value.match(new RegExp("(.(" + param + ")|(" + param1 + "))$", "i"));				
			 }, "<br />Incorect file type");
		jQuery.validator.addClassRules("configFile", {
			configFile: true,
			required:true
		});

		makeAjaxSubmit('node-fm',false,true);		
	});	
	function updateOperations(){
		var opsString ="";
		$("#select2 option").each(function(){
			opsString +=$(this).val()+",";
		});
		opsString = ','+opsString;
		$('input[name=<portlet:namespace/>operationIds]').val(opsString);				
	}
</script> 
<% 
	String isGlobal = GetterUtil.getString(request.getParameter("global"));
	List commands =null;
	if(isGlobal.equals("1")){
	 	// get cluster specific operations...
	 	long nodeTypeId = GetterUtil.getLong(request.getParameter("nodeType"));
	 	DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfOperations.class).add(PropertyFactoryUtil.forName("nodeType").eq(nodeTypeId)).add(PropertyFactoryUtil.forName("isGlobal").eq(1));
		commands = ConfNodeLocalServiceUtil.dynamicQuery(query);		
	 	
	}else{
	    // get cluster specific operations... and node specific operations...
	    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(request.getParameter("nodeType")));
	    
	    DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfOperations.class)
	    .add(RestrictionsFactoryUtil.or(
	            RestrictionsFactoryUtil.and(PropertyFactoryUtil.forName("nodeType").eq(node.getNodeType()),PropertyFactoryUtil.forName("isGlobal").eq(1))
	            ,
	            RestrictionsFactoryUtil.and(PropertyFactoryUtil.forName("nodeType").eq(node.getRecId()),PropertyFactoryUtil.forName("isGlobal").eq(0))
	       ));	    
		commands = ConfNodeLocalServiceUtil.dynamicQuery(query);		 		    
	}
	
	
	
	 	
%>

<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_PATH_IDENTIFIER" /> <font color="red">*</font></label></td>
			<td> <%=(record.getIsSpecial()==1)?record.getPathName():"" %> <input type="<%=(record.getIsSpecial()==1)?"hidden":"text" %>" name="<portlet:namespace/>pathName" value ="<%=record.getPathName() %>" class="required">
				<%=(record.getIsSpecial()==1)?" (File Name modification not allowed)":"" %> 
				
			</td>
		</tr>	
		
		<tr>
			<td valign="top"><label><liferay-ui:message key="NODETYPES_PATH" /> <font color="red">*</font></label></td>
			<td>
			
			<input type="text" name="<portlet:namespace/>path"  value ="<%=record.getPath() %>" size="80"  class="configFile">
			<div style="padding-top:5px;font-weight:bold;color:#ff7d00"><liferay-ui:message key="NODETYPES_ALLOWED_EXT" /> <%=allowedExtensions %> </div>
			<div style="padding-top:5px;font-weight:bold;color:#ff7d00"><liferay-ui:message key="NODETYPES_ALLOWED_FILENAME" /> <%=allowedFileNames %> </div>	
				
			</td>
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_OPERATIONS" /></label></td>
			<td>
			
				<table><tr>
				<td>
				<select id="select1" size="7" multiple="multiple" style="width:200px;">					
					<%
						for(Object cmd :commands){ 
						ConfOperations ops =(ConfOperations) cmd;
						String appendString ="Cluster";
						if(ops.getIsGlobal()==0)appendString ="Node";
						%>
						<option value="<%=ops.getRecId() %>"><%=ops.getOperationName() %>(<%=appendString %>)</option>						
					<% }%>
					
				</select>
				</td>
				<td>
					<a href="javascript: addselect('select1','select2')"><img border="0" height="16" hspace="0" src="<%= themeDisplay.getPathThemeImages() %>/arrows/02_right.png" vspace="2" width="16" /></a><br />					
					
					
				</td>
				<td>
				<select multiple="multiple"  id="select2" size="7"  style="width:200px;">	
								
					<% 
					String oplist = GetterUtil.getString(record.getOperationIds());
					if(!oplist.equals("")){
					String [] confOps = oplist.split(",");
					for(String opsId : confOps){ 
						if(opsId.equals("-99")){	
					%>
						<option value="-99" style="color:red;">Configuration Update</option>
					<%}else{ 
					    String appendString ="";
					    ConfOperations ops = null;
					    try{
						 ops = ConfOperationsLocalServiceUtil.getConfOperations(GetterUtil.getInteger(opsId));						
							if(ops.getIsGlobal()==0)appendString ="Node";
							else appendString ="Cluster";
					    }catch(Exception ex){}
					    if(ops!=null){
					%>
							<option value="<%=ops.getRecId() %>"><%=ops.getOperationName() %>(<%=appendString %>)</option>			
					<% }}}}else{ %>
						<option value="-99" style="color:red;">Configuration Update</option>
					<% } %>
				</select>
				
				</td>
				<td>						
				<a href="javascript: upselect('select2')"><img border="0" height="16" hspace="0" src="<%= themeDisplay.getPathThemeImages() %>/arrows/02_up.png" vspace="2" width="16" /></a><br />
				<a href="javascript: downselect('select2')"><img style="margin-top:5px;"  border="0" height="16" hspace="0" src="<%= themeDisplay.getPathThemeImages() %>/arrows/02_down.png" vspace="2" width="16" /></a><br />
				<a href="javascript: removeselect('select1','select2')"><img style="margin-top:5px;"  border="0" height="16" hspace="0" src="<%= themeDisplay.getPathThemeImages() %>/arrows/02_x.png" vspace="2" width="16" /></a><br />
				</td>
				</tr>
				
				</table>	
				<div style="font-weight:bold;color:green">Add Operations To Right Side Box, Arrange Them In Execution Sequence. </div>
			</td>
		</tr>		
		<tr>
				<td><label><liferay-ui:message key="NODETYPES_ISHIDDEN" /></label></td>
				<td>			
					<input type="radio" value="1" name="<portlet:namespace/>isHidden" <%=(record.getIsHidden()==1)?"checked":"" %>/> Yes
					<input type="radio" value="0" name="<portlet:namespace/>isHidden" <%=(record.getIsHidden()==0)?"checked":"" %>/> No
				</td>
			</tr>
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="save-button" type="submit" value="Save" onClick="return updateOperations()"/>
	<input id="cancel-button" type="button" value="Cancel"  onclick="javascript:  Liferay.Popup.close(this);" />
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	<input type="hidden" name="<portlet:namespace/>nodeType" value="<%=request.getParameter("nodeType") %>" />
	<input type="hidden" name="<portlet:namespace/>operationIds" value="<%=record.getOperationIds() %>" />
	<input type="hidden" name="<portlet:namespace/>isGlobal" value="<%=request.getParameter("global") %>" />
	<input id="reset-button" type="reset" value="Reset">			
</form>
