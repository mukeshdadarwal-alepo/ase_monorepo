<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", ConfNode.class.getName());
	actionURL.setParameter("generatePrimaryKey", "true");	
	
	String cloning = GetterUtil.getString(request.getParameter("clone"));
	
	ConfNode record = ConfNodeLocalServiceUtil.createConfNode(0);
	ConfNode cloneNode = null;
	if(!cloning.equals("1")){	
		if(request.getParameter("recId")!=null){
			int recId = Integer.parseInt(request.getParameter("recId"));
			record = ConfNodeLocalServiceUtil.getConfNode(recId);
			actionURL.setParameter("CMD", "editnode");	
		}else{
			actionURL.setParameter("CMD", "processnode");	
		}
	}else{
	    int recId = Integer.parseInt(request.getParameter("recId"));
	    cloneNode = ConfNodeLocalServiceUtil.getConfNode(recId);
	    actionURL.setParameter("CMD", "cloneNode");	
	}
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfNode.class).add(PropertyFactoryUtil.forName("isMaster").eq(1)).add(PropertyFactoryUtil.forName("nodeType").eq(GetterUtil.getLong(request.getParameter("nodeType")))).add(PropertyFactoryUtil.forName("recId").ne(record.getRecId()));
	List ls = ConfNodeLocalServiceUtil.dynamicQuery(query);
	
	
%>	

<script type="text/javascript">
	// Ajax function for duplicacy check
	
	jQuery(document).ready(function() {		
		makeAjaxSubmit('node-fm',false,true);		
	});	
	
</script> 

<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
<%
	if(cloning.equals("1")){	
%>	
	<div style="border:#333 1px dotted;padding:5px;margin-bottom:5px;">
		<div style="font-weight:bold;color:green;padding-bottom:5px;"><label><liferay-ui:message key="NODETYPES_CLONING_HOST" /></label> <%=cloneNode.getHost() %></div>
		<div style="padding-bottom:5px;">Cloning operation synchronizes the operation and configuration files from selected node.</div>
	</div>
	<input type="hidden" name="<portlet:namespace/>cloneNodeId" value="<%=cloneNode.getRecId() %>" />
<%
	}	
%>	
		
	<table class="taglib-search-iterator" width="90%">
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_HOST_IDENTIFIER" /> <font color="red">*</font></label></td>
			<td><input type="text" name="<portlet:namespace/>host" value ="<%=record.getHost() %>" size="40" class="required"></td>
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_HOST_ADDRESS" /><font color="red">*</font></label> </td>
			<td><input type="text" name="<portlet:namespace/>hostAddress" value ="<%=record.getHostAddress() %>" size="40" class="required"></td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="NODETYPES_JMX_URL" /> <font color="red">*</font></label></td>
			<td><input type="text" name="<portlet:namespace/>jmxUri" value ="<%=record.getJmxUri() %>" size="60"  class="required"></td>
		</tr>
		 <%-- <tr>
			<td>JMX User</td>
			<td><input type="text" name="<portlet:namespace/>jmxUser" value ="<%=record.getJmxUser()%>"></td>
		</tr>
		<tr>
			<td>JMX Password</td>
			<td><input type="text" name="<portlet:namespace/>jmxPassword" value ="<%=record.getJmxPassword() %>"></td>
		</tr> --%> 
		<tr>
			<td>Is Master</td>
			<td>			
				<% if(ls.size() > 0){
					ConfNode node = (ConfNode)ls.get(0);
				 %>
					<span><%=node.getHost() %> Is Marked As Master Node, Mark No To Make This Node As Master Node.</span>
					<input type="hidden" name="<portlet:namespace/>isMaster" value ="0" />
				<% }else{ %>
				<input type="radio" name="<portlet:namespace/>isMaster" value ="1" <% if(record.getIsMaster()==1) {%>checked<%} %>> Yes  &nbsp;&nbsp;
				<input type="radio" name="<portlet:namespace/>isMaster" value ="0" <% if(record.getIsMaster()==0) {%>checked<%} %>>  No
				<% } %> 
			</td>
		</tr>	
		<tr style="display:none">
			<td>Administration Port <font color="red">*</font></td>
			<td><input type="text" name="<portlet:namespace/>port" class="required digits" value ="<%=record.getPort()%>"></td>
		</tr>	
	</table>
	<br/>
	<hr/>
	<br/>
	<input id="save-button" type="submit" value="Save" />
	<input id="cancel-button" type="button" value="Cancel"  onclick="javascript:  Liferay.Popup.close(this);" />
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	<input type="hidden" name="<portlet:namespace/>nodeType" value="<%=request.getParameter("nodeType") %>" />
	<input id="reset-button" type="reset" value="Reset">			
</form>
